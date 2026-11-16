package javax.microedition.rms;
import java.util.*;
public class RecordStore {
    private static final Map<String, RecordStore> ALL = new HashMap<>();
    private final List<byte[]> recs = new ArrayList<>();
    private final String name;
    private RecordStore(String n) { name = n; }
    /** harness: optional persistence between runs (file named by -Dhx.rms=...) */
    @SuppressWarnings("unchecked")
    public static void load() throws Exception {
        String f = System.getProperty("hx.rms");
        if (f == null || !new java.io.File(f).exists()) return;
        try (java.io.ObjectInputStream in = new java.io.ObjectInputStream(new java.io.FileInputStream(f))) {
            Map<String, List<byte[]>> m = (Map<String, List<byte[]>>) in.readObject();
            for (Map.Entry<String, List<byte[]>> e : m.entrySet()) { RecordStore r = new RecordStore(e.getKey()); r.recs.addAll(e.getValue()); ALL.put(e.getKey(), r); }
        }
    }
    public static void save() throws Exception {
        String f = System.getProperty("hx.rms");
        if (f == null) return;
        Map<String, List<byte[]>> m = new TreeMap<>();
        for (RecordStore r : ALL.values()) m.put(r.name, new ArrayList<>(r.recs));
        try (java.io.ObjectOutputStream out = new java.io.ObjectOutputStream(new java.io.FileOutputStream(f))) { out.writeObject(m); }
    }
    public static RecordStore openRecordStore(String n, boolean create) throws RecordStoreException {
        RecordStore r = ALL.get(n);
        if (r == null) { if (!create) throw new RecordStoreException("not found"); r = new RecordStore(n); ALL.put(n, r); }
        return r;
    }
    public int getNumRecords() { return recs.size(); }
    public int getNextRecordID() { return recs.size() + 1; }
    public void closeRecordStore() {}
    public byte[] getRecord(int id) throws RecordStoreException {
        if (id < 1 || id > recs.size()) throw new RecordStoreException("bad id");
        return recs.get(id - 1).clone();
    }
    public void setRecord(int id, byte[] d, int o, int l) throws RecordStoreException {
        if (id < 1 || id > recs.size()) throw new RecordStoreException("bad id");
        recs.set(id - 1, Arrays.copyOfRange(d, o, o + l));
        hx.Trace.log("rms.set " + name + " " + id + " " + Arrays.hashCode(recs.get(id - 1)));
    }
    public int addRecord(byte[] d, int o, int l) {
        recs.add(Arrays.copyOfRange(d, o, o + l));
        hx.Trace.log("rms.add " + name + " " + Arrays.hashCode(recs.get(recs.size() - 1)));
        return recs.size();
    }
}
