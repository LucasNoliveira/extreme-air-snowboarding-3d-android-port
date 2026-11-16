package javax.microedition.rms;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import port.platform.AndroidPlatform;

/**
 * MIDP record store kept in memory and written through to one file per store in the app's private
 * storage (files/rms/). Record ids start at 1; records are never deleted by this game.
 */
public class RecordStore {
    private static final HashMap<String, RecordStore> OPEN = new HashMap<>();
    private final String name;
    private final File file;
    private final ArrayList<byte[]> records = new ArrayList<>();

    private RecordStore(String name, File file) throws RecordStoreException {
        this.name = name;
        this.file = file;
        if (file.exists()) {
            try (DataInputStream in = new DataInputStream(new FileInputStream(file))) {
                int n = in.readInt();
                for (int i = 0; i < n; i++) {
                    byte[] r = new byte[in.readInt()];
                    in.readFully(r);
                    records.add(r);
                }
            } catch (IOException e) {
                throw new RecordStoreException("Corrupt store " + name + ": " + e);
            }
        }
    }

    private static File fileFor(String name) {
        File dir = new File(AndroidPlatform.context().getFilesDir(), "rms");
        dir.mkdirs();
        return new File(dir, name.replaceAll("[^A-Za-z0-9_.-]", "_") + ".bin");
    }

    public static synchronized RecordStore openRecordStore(String name, boolean createIfNecessary) throws RecordStoreException {
        RecordStore rs = OPEN.get(name);
        if (rs == null) {
            File f = fileFor(name);
            if (!f.exists() && !createIfNecessary) throw new RecordStoreNotFoundException(name);
            rs = new RecordStore(name, f);
            if (!f.exists()) rs.flush();
            OPEN.put(name, rs);
        }
        return rs;
    }

    public static synchronized void deleteRecordStore(String name) {
        OPEN.remove(name);
        fileFor(name).delete();
    }

    public synchronized void closeRecordStore() {}
    public String getName() { return name; }
    public synchronized int getNumRecords() { return records.size(); }
    public synchronized int getNextRecordID() { return records.size() + 1; }

    public synchronized int addRecord(byte[] data, int offset, int numBytes) throws RecordStoreException {
        records.add(copy(data, offset, numBytes));
        flush();
        return records.size();
    }

    public synchronized void setRecord(int recordId, byte[] data, int offset, int numBytes) throws RecordStoreException {
        check(recordId);
        records.set(recordId - 1, copy(data, offset, numBytes));
        flush();
    }

    public synchronized byte[] getRecord(int recordId) throws RecordStoreException {
        check(recordId);
        return records.get(recordId - 1).clone();
    }

    public synchronized int getRecordSize(int recordId) throws RecordStoreException {
        check(recordId);
        return records.get(recordId - 1).length;
    }

    private void check(int id) throws InvalidRecordIDException {
        if (id < 1 || id > records.size()) throw new InvalidRecordIDException("id " + id);
    }

    private static byte[] copy(byte[] data, int offset, int n) {
        byte[] r = new byte[n];
        if (data != null) System.arraycopy(data, offset, r, 0, n);
        return r;
    }

    private void flush() throws RecordStoreException {
        File tmp = new File(file.getPath() + ".tmp");
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(tmp))) {
            out.writeInt(records.size());
            for (byte[] r : records) { out.writeInt(r.length); out.write(r); }
        } catch (IOException e) {
            throw new RecordStoreException("Cannot write store " + name + ": " + e);
        }
        if (!tmp.renameTo(file)) {
            file.delete();
            if (!tmp.renameTo(file)) throw new RecordStoreException("Cannot replace store " + name);
        }
    }
}
