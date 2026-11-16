package hx;
import java.io.*; import java.util.*;
/** Test fixture: a save file where every level is unlocked (OpenLevels = 10 x 0). */
public class MkRms {
    public static void main(String[] a) throws Exception {
        Map<String, List<byte[]>> m = new TreeMap<>();
        m.put("OpenLevels", new ArrayList<>(Collections.singletonList(new byte[10])));
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(a[0]))) { o.writeObject(m); }
    }
}
