package com.digitalchocolate.eas3d;

import port.platform.ResourceLoader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class Resources {
    private static Resources self = null;
    private static int[] packOffsets = null;
    private static int[] stringOffsets = null;
    private static int packCursor = -2;
    private static DataInputStream packStream;
    private static String packName;
    private static int stringCursor;
    private static DataInputStream stringStream;
    private static Image[] f_p_8;
    private static String[] stringCache;
    public static short languageCount;

    private Resources() {
    }

    public static void init() {
        if (self == null) {
            self = new Resources();
        }
        try {
            packName = "r";
            InputStream inputStream = ResourceLoader.open(packName);
            packStream = new DataInputStream(inputStream);
            packOffsets = new int[46];
            int n = 0;
            while (n < packOffsets.length) {
                Resources.packOffsets[n] = packStream.readInt();
                ++n;
            }
            packCursor = 0;
            inputStream = ResourceLoader.open("l");
            stringStream = new DataInputStream(inputStream);
            languageCount = stringStream.readShort();
            stringStream.close();
            stringStream = null;
            stringCursor = -2;
            stringCache = new String[130];
            stringOffsets = new int[130];
            Resources.setLanguage(Settings.getPersistent(14));
        }
        catch (Exception exception) {}
    }

    public static byte[] loadBytes(int n, String string) {
        byte[] byArray;
        block7: {
            byArray = null;
            if (n == -1) break block7;
            try {
                DataInputStream dataInputStream;
                if (packCursor == -2 || n < packCursor || !packName.equals(string) || (n & Integer.MIN_VALUE) != 0) {
                    dataInputStream = Resources.openStream(n, string);
                    if ((n & Integer.MIN_VALUE) == 0 && packStream != null) {
                        packStream.close();
                        packStream = null;
                    }
                } else {
                    int n2 = packCursor;
                    while (packOffsets[n2] < 0) {
                        ++n2;
                    }
                    packStream.skipBytes(packOffsets[n] - packOffsets[n2]);
                    dataInputStream = packStream;
                }
                byArray = new byte[Resources.sizeOf(n, string)];
                dataInputStream.read(byArray);
                if ((n & Integer.MIN_VALUE) == 0) {
                    packCursor = n + 1;
                    packStream = dataInputStream;
                    break block7;
                }
                dataInputStream.close();
                dataInputStream = null;
            }
            catch (Exception exception) {}
        }
        return byArray;
    }

    public static DataInputStream openStream(int n, String string) {
        DataInputStream dataInputStream;
        block3: {
            dataInputStream = null;
            if (n == -1) break block3;
            try {
                String string2 = (n & Integer.MIN_VALUE) != 0 ? "" + (n & Integer.MAX_VALUE) : string;
                InputStream inputStream = ResourceLoader.open(string2);
                dataInputStream = new DataInputStream(inputStream);
                if ((n & Integer.MIN_VALUE) == 0) {
                    dataInputStream.skipBytes(packOffsets[n]);
                }
            }
            catch (Exception exception) {}
        }
        return dataInputStream;
    }

    public static Image loadImage(int n, String string) {
        Image image;
        block2: {
            image = null;
            if (n == -1) break block2;
            byte[] byArray = Resources.loadBytes(n, string);
            try {
                image = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
            }
            catch (Exception exception) {}
        }
        return image;
    }

    public static int sizeOf(int n, String string) {
        int n2 = 0;
        if (n != -1) {
            if ((n & Integer.MIN_VALUE) == 0) {
                int n3 = n + 1;
                while (packOffsets[n3] < 0) {
                    ++n3;
                }
                n2 = packOffsets[n3] - packOffsets[n];
            } else {
                n2 = -packOffsets[n & Integer.MAX_VALUE];
            }
        }
        return n2;
    }

    public static void close() {
        try {
            if (packStream != null) {
                packCursor = -2;
                packStream.close();
                packStream = null;
            }
            if (stringStream != null) {
                stringCursor = -2;
                stringStream.close();
                stringStream = null;
            }
            int n = 0;
            while (n < stringCache.length) {
                Resources.stringCache[n] = null;
                ++n;
            }
        }
        catch (Exception exception) {}
    }

    public static String[] languageNames() {
        String[] stringArray = new String[languageCount];
        try {
            InputStream inputStream = ResourceLoader.open("l");
            stringStream = new DataInputStream(inputStream);
            stringStream.skipBytes(languageCount * 130 * 4 + languageCount * 7 + 2);
            int n = stringStream.readInt();
            stringStream.skipBytes(n);
            int n2 = 0;
            while (n2 < languageCount) {
                stringArray[n2] = stringStream.readUTF();
                ++n2;
            }
            stringStream.close();
            stringStream = null;
            stringCursor = -2;
        }
        catch (IOException iOException) {}
        return stringArray;
    }

    public static int deviceLanguageIndex() {
        int n = -1;
        try {
            InputStream inputStream = ResourceLoader.open("l");
            stringStream = new DataInputStream(inputStream);
            stringStream.skipBytes(2);
            int n2 = 0;
            while (n2 < languageCount) {
                if (stringStream.readUTF().equals(System.getProperty("microedition.locale"))) {
                    n = n2;
                }
                ++n2;
            }
            stringStream.close();
            stringStream = null;
            stringCursor = -2;
        }
        catch (IOException iOException) {}
        return n;
    }

    public static void setLanguage(int n) {
        try {
            Settings.setPersistent(14, n);
            InputStream inputStream = ResourceLoader.open("l");
            stringStream = new DataInputStream(inputStream);
            stringStream.skipBytes(4 * n * 130 + languageCount * 7 + 2);
            int n2 = 0;
            while (n2 < stringOffsets.length) {
                Resources.stringOffsets[n2] = stringStream.readInt();
                ++n2;
            }
            stringStream.skipBytes(stringOffsets[0] - (520 + 4 * n * 130 + languageCount * 7 + 2));
            int n3 = 0;
            while (n3 < stringCache.length) {
                Resources.stringCache[n3] = stringStream.readUTF();
                ++n3;
            }
            stringStream.close();
            stringStream = null;
            stringCursor = -2;
        }
        catch (Exception exception) {}
    }

    private static String replaceFirst(String string, String string2, String string3) {
        int n = string.indexOf(string2);
        return n >= 0 ? string.substring(0, n) + string3 + string.substring(n + string2.length()) : string;
    }

    public static synchronized String getString(int n) {
        return Resources.getStringWithArgs(n, null);
    }

    public static synchronized String getStringWithArgs(int n, String[] stringArray) {
        String string;
        block10: {
            string = null;
            if (n == -1) break block10;
            try {
                string = stringCache[n];
                if (string == null) {
                    if (stringCursor != -2 && n >= stringCursor) {
                        stringStream.skipBytes(stringOffsets[n] - stringOffsets[stringCursor]);
                    } else {
                        if (stringStream != null) {
                            stringStream.close();
                            stringStream = null;
                        }
                        InputStream inputStream = ResourceLoader.open("l");
                        stringStream = new DataInputStream(inputStream);
                        stringStream.skipBytes(stringOffsets[n]);
                    }
                    string = stringStream.readUTF();
                    stringCursor = n < stringOffsets.length - 1 ? n + 1 : -2;
                    Resources.stringCache[n] = string;
                }
                if (stringArray != null) {
                    if (stringArray.length == 1) {
                        string = Resources.replaceFirst(string, "%U", stringArray[0]);
                    } else {
                        int n2 = 0;
                        while (n2 < stringArray.length) {
                            string = Resources.replaceFirst(string, "%" + n2 + "U", stringArray[n2]);
                            ++n2;
                        }
                    }
                }
            }
            catch (IOException iOException) {}
        }
        return string;
    }

    static {
        stringCursor = -2;
        f_p_8 = null;
    }
}

