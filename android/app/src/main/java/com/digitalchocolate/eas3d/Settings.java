package com.digitalchocolate.eas3d;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.RecordStore;

public final class Settings {
    public static int menuPage = 0;
    public static int appState = 0;
    public static int menuSelection = 0;
    public static int[] menuSelectionPerPage;
    public static boolean uiNeedsRepaint;
    public static boolean backgroundNeedsRepaint;
    public static boolean f_f_6;
    public static int f_f_7;
    public static boolean firstLaunch;
    private static RecordStore recordStore;
    private static ByteArrayOutputStream recordBytes;
    private static DataOutputStream recordOut;
    private static DataInputStream recordIn;
    private static int recordId;
    private static int[][] persistentValues;
    private static int[][] flagValues;

    public static void load() {
        block5: {
            try {
                recordStore = RecordStore.openRecordStore((String)"settings", (boolean)true);
                if (recordStore.getNumRecords() == 0) {
                    firstLaunch = true;
                    DataOutputStream dataOutputStream = Settings.openRecordForWrite("settings", 1);
                    int n = 0;
                    while (n < 4) {
                        dataOutputStream.writeInt(persistentValues[1][n]);
                        ++n;
                    }
                    dataOutputStream = null;
                    Settings.closeRecord();
                    break block5;
                }
                DataInputStream dataInputStream = Settings.openRecordForRead("settings", 1);
                int n = 0;
                while (n < 4) {
                    Settings.persistentValues[1][n] = dataInputStream.readInt();
                    ++n;
                }
                dataInputStream = null;
                Settings.closeRecord();
            }
            catch (Exception exception) {}
        }
    }

    private static int indexOfKey(int n, int[][] nArray) {
        int n2 = -1;
        int n3 = 0;
        while (n3 < nArray[0].length) {
            if (nArray[0][n3] == n) {
                n2 = n3;
            }
            ++n3;
        }
        return n2;
    }

    public static void setPersistent(int n, int n2) {
        block3: {
            int n3 = Settings.indexOfKey(n, persistentValues);
            Settings.persistentValues[1][n3] = n2;
            if (n3 >= 4) break block3;
            try {
                DataOutputStream dataOutputStream = Settings.openRecordForWrite("settings", 1);
                int n4 = 0;
                while (n4 < 4) {
                    dataOutputStream.writeInt(persistentValues[1][n4]);
                    ++n4;
                }
                dataOutputStream = null;
                Settings.closeRecord();
            }
            catch (Exception exception) {}
        }
    }

    public static int getPersistent(int n) {
        int n2 = Settings.indexOfKey(n, persistentValues);
        return persistentValues[1][n2];
    }

    public static void setFlag(int n, int n2) {
        int n3 = Settings.indexOfKey(n, flagValues);
        Settings.flagValues[1][n3] = n2;
    }

    public static int getFlag(int n) {
        int n2 = Settings.indexOfKey(n, flagValues);
        return flagValues[1][n2];
    }

    public static void setAppState(int n) {
        appState = n;
    }

    public static int getAppState() {
        return appState;
    }

    public static DataInputStream openRecordForRead(String string, int n) {
        recordId = -1;
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)string, (boolean)false);
            recordIn = new DataInputStream(new ByteArrayInputStream(recordStore.getRecord(n)));
            recordStore.closeRecordStore();
            recordStore = null;
        }
        catch (Exception exception) {
            recordIn = null;
        }
        return recordIn;
    }

    public static DataOutputStream openRecordForWrite(String string, int n) {
        try {
            recordId = n;
            recordStore = RecordStore.openRecordStore((String)string, (boolean)true);
            recordBytes = new ByteArrayOutputStream();
            recordOut = new DataOutputStream(recordBytes);
        }
        catch (Exception exception) {}
        return recordOut;
    }

    public static void closeRecord() {
        try {
            if (recordBytes != null) {
                Settings.flushRecord();
            }
            if (recordOut != null) {
                recordOut.close();
                recordOut = null;
            }
            if (recordIn != null) {
                recordIn.close();
                recordIn = null;
            }
            if (recordStore != null) {
                recordStore.closeRecordStore();
                recordStore = null;
            }
        }
        catch (Exception exception) {}
    }

    private static void flushRecord() {
        try {
            byte[] byArray = recordBytes.toByteArray();
            recordBytes.close();
            recordBytes = null;
            int n = recordStore.getNextRecordID();
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(recordId, byArray, 0, byArray.length);
            } else {
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            recordId = -1;
        }
        catch (Exception exception) {}
    }

    static {
        f_f_6 = false;
        f_f_7 = 0;
        firstLaunch = false;
        recordStore = null;
        recordBytes = null;
        recordOut = null;
        recordIn = null;
        recordId = -1;
        persistentValues = new int[][]{{13, 12, 11, 14, 18, 21, 26, 38}, {0, 0, 0, 0, 0, 0, 0, 0}};
        flagValues = new int[][]{{11, 12, 13, 14, 17, 15, 14, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};
    }
}

