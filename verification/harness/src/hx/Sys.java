package hx;
import java.io.PrintStream;
/** Deterministic stand-in for java.lang.System (classes are patched to call this). */
public final class Sys {
    public static long now = 1_000_000L;
    public static PrintStream out = new PrintStream(new java.io.OutputStream() { public void write(int b) {} }) {
        public void println(String s) { Trace.log("println " + s); }
    };
    public static long currentTimeMillis() { return now; }
    public static void gc() {}
    public static String getProperty(String k) { return "microedition.locale".equals(k) ? "en" : null; }
    public static void arraycopy(Object a, int b, Object c, int d, int e) { System.arraycopy(a, b, c, d, e); }
}
