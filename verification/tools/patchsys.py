#!/usr/bin/env python3
"""Test-only: redirect System/Random/Thread references of compiled classes to
deterministic harness stand-ins (hx.Sys / hx.Rnd / hx.Thr)."""
import sys, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from remap import ClassFile
SUB = [(b"java/lang/System", b"hx/Sys"), (b"java/util/Random", b"hx/Rnd"), (b"java/lang/Thread", b"hx/Thr")]
src, dst = sys.argv[1:3]
for root, _, files in os.walk(src):
    out = os.path.join(dst, os.path.relpath(root, src))
    os.makedirs(out, exist_ok=True)
    for f in files:
        if f.endswith(".class"):
            cf = ClassFile(open(os.path.join(root, f), "rb").read())
            for e in cf.cp:
                if e and e[0] == 1:
                    for a, b in SUB:
                        e[1] = e[1].replace(a, b)
            open(os.path.join(out, f), "wb").write(cf.dump())
