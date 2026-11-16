package javax.microedition.lcdui;
public class Image {
    private final int w, h, id;
    private Image(int w, int h, int id) { this.w = w; this.h = h; this.id = id; }
    public static Image createImage(byte[] d, int off, int len) {
        int w = ((d[off + 16] & 255) << 24) | ((d[off + 17] & 255) << 16) | ((d[off + 18] & 255) << 8) | (d[off + 19] & 255);
        int h = ((d[off + 20] & 255) << 24) | ((d[off + 21] & 255) << 16) | ((d[off + 22] & 255) << 8) | (d[off + 23] & 255);
        Image i = new Image(w, h, java.util.Arrays.hashCode(java.util.Arrays.copyOfRange(d, off, off + len)));
        hx.Trace.log("createImage " + i);
        return i;
    }
    public int getWidth() { return w; }
    public int getHeight() { return h; }
    public String toString() { return "img" + w + "x" + h + "#" + Integer.toHexString(id); }
}
