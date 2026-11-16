#!/usr/bin/env python3
"""Rename obfuscated classes/fields/methods at bytecode level so every member
gets a globally unique name. Only the constant pool and member tables change;
code attributes are untouched (they only hold cp indexes)."""
import struct, sys, os, json, re

KEEP_CLASSES = {"ExtremeAirSnowboarding3D", "GameMIDlet"}


class ClassFile:
    def __init__(self, data):
        self.data = data
        p = 8
        (n,) = struct.unpack_from(">H", data, p); p += 2
        self.cp = [None]
        i = 1
        while i < n:
            t = data[p]
            if t == 1:
                (l,) = struct.unpack_from(">H", data, p + 1)
                self.cp.append([1, data[p + 3:p + 3 + l]]); p += 3 + l
            elif t in (3, 4):
                self.cp.append([t, data[p + 1:p + 5]]); p += 5
            elif t in (5, 6):
                self.cp.append([t, data[p + 1:p + 9]]); self.cp.append(None); p += 9; i += 1
            elif t in (7, 8):
                self.cp.append([t, struct.unpack_from(">H", data, p + 1)[0]]); p += 3
            elif t in (9, 10, 11, 12):
                a, b = struct.unpack_from(">HH", data, p + 1)
                self.cp.append([t, a, b]); p += 5
            else:
                raise ValueError("cp tag %d" % t)
            i += 1
        self.access, self.this, self.super = struct.unpack_from(">HHH", data, p); p += 6
        (ni,) = struct.unpack_from(">H", data, p); p += 2
        self.interfaces = list(struct.unpack_from(">%dH" % ni, data, p)); p += 2 * ni
        self.fields, p = self._members(p)
        self.methods, p = self._members(p)
        self.tail = data[p:]

    def _members(self, p):
        d = self.data
        (n,) = struct.unpack_from(">H", d, p); p += 2
        out = []
        for _ in range(n):
            acc, ni, di, na = struct.unpack_from(">HHHH", d, p); p += 8
            start = p
            for _ in range(na):
                (l,) = struct.unpack_from(">I", d, p + 2); p += 6 + l
            out.append([acc, ni, di, na, d[start:p]])
        return out, p

    def utf(self, i):
        return self.cp[i][1].decode("utf-8")

    def cls(self, i):
        return self.utf(self.cp[i][1])

    def add_utf(self, s):
        self.cp.append([1, s.encode("utf-8")]); return len(self.cp) - 1

    def add_nat(self, n, d):
        self.cp.append([12, self.add_utf(n), self.add_utf(d)]); return len(self.cp) - 1

    def dump(self):
        o = bytearray(self.data[:8])
        o += struct.pack(">H", len(self.cp))
        for e in self.cp[1:]:
            if e is None:
                continue
            t = e[0]
            if t == 1:
                o += bytes([1]) + struct.pack(">H", len(e[1])) + e[1]
            elif t in (3, 4, 5, 6):
                o += bytes([t]) + e[1]
            elif t in (7, 8):
                o += bytes([t]) + struct.pack(">H", e[1])
            else:
                o += bytes([t]) + struct.pack(">HH", e[1], e[2])
        o += struct.pack(">HHH", self.access, self.this, self.super)
        o += struct.pack(">H", len(self.interfaces))
        for i in self.interfaces:
            o += struct.pack(">H", i)
        for mem in (self.fields, self.methods):
            o += struct.pack(">H", len(mem))
            for acc, ni, di, na, raw in mem:
                o += struct.pack(">HHHH", acc, ni, di, na) + raw
        o += self.tail
        return bytes(o)


def main(indir, outdir, mapfile):
    classes = {}
    for f in sorted(os.listdir(indir)):
        if f.endswith(".class"):
            cf = ClassFile(open(os.path.join(indir, f), "rb").read())
            classes[cf.cls(cf.this)] = cf
    cmap = {n: (n if n in KEEP_CLASSES else "Cls_" + n) for n in classes}

    def supers(n):
        return SUP[n] if n in SUP else []

    def _supers(n, acc=None):
        acc = acc if acc is not None else []
        cf = classes.get(n)
        if cf is None:
            return acc
        for s in [cf.cls(cf.super)] + [cf.cls(i) for i in cf.interfaces]:
            if s in classes and s not in acc:
                acc.append(s); _supers(s, acc)
        return acc

    SUP = {}
    SUP.update({n: _supers(n) for n in classes})

    def obf(name):
        return len(name) <= 2 and not name.startswith("<")

    # ---- fields: unique per defining class
    fmap = {}
    for cn, cf in classes.items():
        k = 0
        for acc, ni, di, na, raw in cf.fields:
            nm = cf.utf(ni)
            if obf(nm):
                fmap[(cn, nm, cf.utf(di))] = "f_%s_%d" % (cn, k); k += 1
    # ---- methods: families through the hierarchy
    parent = {}

    def find(x):
        while parent.get(x, x) != x:
            x = parent[x]
        return x

    defs = {}
    for cn, cf in classes.items():
        for acc, ni, di, na, raw in cf.methods:
            nm = cf.utf(ni)
            if obf(nm):
                defs[(cn, nm, cf.utf(di))] = acc
    for cn in classes:
        chain = [cn] + supers(cn)
        seen = {}
        for c in chain:
            for (dc, nm, ds), acc in defs.items():
                if dc != c or acc & 0x000A:  # private or static: no family
                    continue
                key = (nm, ds)
                if key in seen:
                    parent[find((dc, nm, ds))] = find(seen[key])
                else:
                    seen[key] = (dc, nm, ds)
    mmap, counters = {}, {}
    for key in sorted(defs):
        root = find(key)
        if root not in mmap:
            k = counters.get(root[0], 0); counters[root[0]] = k + 1
            mmap[root] = "m_%s_%d" % (root[0], k)
        mmap[key] = mmap[root]

    def resolve(table, owner, nm, ds):
        for c in [owner] + supers(owner):
            if (c, nm, ds) in table:
                return table[(c, nm, ds)]
        return None

    def fixdesc(d):
        return re.sub(r"L([^;/]+);", lambda m: "L%s;" % cmap.get(m.group(1), m.group(1)), d)

    os.makedirs(outdir, exist_ok=True)
    for cn, cf in classes.items():
        ncp = len(cf.cp)
        for i in range(1, ncp):
            e = cf.cp[i]
            if e is None:
                continue
            if e[0] in (9, 10, 11):
                owner = cf.cls(e[1])
                nm, ds = cf.utf(cf.cp[e[2]][1]), cf.utf(cf.cp[e[2]][2])
                new = None
                if owner in classes and obf(nm):
                    new = resolve(fmap if e[0] == 9 else mmap, owner, nm, ds)
                    if new is None:
                        raise SystemExit("unresolved %s.%s%s in %s" % (owner, nm, ds, cn))
                e.append(cf.add_nat(new or nm, fixdesc(ds)))  # stash, apply later
        for i in range(1, ncp):
            e = cf.cp[i]
            if e is None:
                continue
            if e[0] in (9, 10, 11):
                e[2] = e.pop()
            elif e[0] == 7:
                nm = cf.utf(e[1])
                if nm.startswith("["):
                    e[1] = cf.add_utf(fixdesc(nm))
                elif nm in cmap:
                    e[1] = cf.add_utf(cmap[nm])
        for table, mem in ((fmap, cf.fields), (mmap, cf.methods)):
            for m in mem:
                nm, ds = cf.utf(m[1]), cf.utf(m[2])
                if (cn, nm, ds) in table:
                    m[1] = cf.add_utf(table[(cn, nm, ds)])
                m[2] = cf.add_utf(fixdesc(ds))
        open(os.path.join(outdir, cmap[cn] + ".class"), "wb").write(cf.dump())
    json.dump({"classes": cmap,
               "fields": {"%s.%s %s" % k: v for k, v in fmap.items()},
               "methods": {"%s.%s%s" % k: v for k, v in mmap.items()}},
              open(mapfile, "w"), indent=1, sort_keys=True)
    print("classes", len(cmap), "fields", len(fmap), "methods", len(set(mmap.values())))


if __name__ == "__main__":
    main(*sys.argv[1:4])
