package javax.microedition.lcdui;
import hx.Trace;
public class Graphics {
    public static final int HCENTER = 1, VCENTER = 2, LEFT = 4, RIGHT = 8, TOP = 16, BOTTOM = 32, BASELINE = 64;
    private int cx, cy, cw = Displayable.W, ch = Displayable.H;
    public void setColor(int c) { Trace.log("setColor " + c); }
    public void setColor(int r, int g, int b) { Trace.log("setColor3 " + r + " " + g + " " + b); }
    public void setFont(Font f) { Trace.log("setFont " + f); }
    public void setClip(int x, int y, int w, int h) { cx = x; cy = y; cw = w; ch = h; Trace.log("setClip " + x + " " + y + " " + w + " " + h); }
    public int getClipX() { return cx; }
    public int getClipY() { return cy; }
    public int getClipWidth() { return cw; }
    public int getClipHeight() { return ch; }
    public void drawString(String s, int x, int y, int a) { Trace.log("drawString [" + s + "] " + x + " " + y + " " + a); }
    public void drawImage(Image i, int x, int y, int a) { Trace.log("drawImage " + i + " " + x + " " + y + " " + a); }
    public void drawRegion(Image i, int sx, int sy, int w, int h, int t, int x, int y, int a) {
        Trace.log("drawRegion " + i + " " + sx + " " + sy + " " + w + " " + h + " " + t + " " + x + " " + y + " " + a); }
    public void fillRect(int x, int y, int w, int h) { Trace.log("fillRect " + x + " " + y + " " + w + " " + h); }
    public void drawRect(int x, int y, int w, int h) { Trace.log("drawRect " + x + " " + y + " " + w + " " + h); }
    public void drawLine(int a, int b, int c, int d) { Trace.log("drawLine " + a + " " + b + " " + c + " " + d); }
}
