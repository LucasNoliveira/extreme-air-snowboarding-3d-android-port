package hx;
import java.io.*;
/** Records every observable platform call so two builds can be diffed. */
public final class Trace {
    private static PrintWriter out;
    public static int frame;
    public static void open(String path) throws IOException { out = new PrintWriter(new BufferedWriter(new FileWriter(path))); }
    public static void log(String s) { if (out != null) out.println(frame + " " + s); }
    public static void close() { if (out != null) out.close(); }
}
