package javax.microedition.lcdui;
public abstract class Displayable {
    /** harness: virtual screen size, overridable with -Dhx.w / -Dhx.h */
    public static final int W = Integer.getInteger("hx.w", 176), H = Integer.getInteger("hx.h", 220);
    public int getWidth() { return W; }
    public int getHeight() { return H; }
    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}
}
