package javax.microedition.lcdui;

import javax.microedition.midlet.MIDlet;

public class Display {
    /** Implemented by the host view that shows the current Canvas. */
    public interface Host {
        void onCurrentChanged(Displayable d);
        void present(android.graphics.Bitmap frame);
    }

    private static final Display INSTANCE = new Display();
    private static volatile Host host;
    private volatile Displayable current;

    public static Display getDisplay(MIDlet m) { return INSTANCE; }
    public static Display getInstance() { return INSTANCE; }
    public static void setHost(Host h) { host = h; }
    static Host host() { return host; }

    public void setCurrent(Displayable d) {
        current = d;
        Host h = host;
        if (h != null) h.onCurrentChanged(d);
    }
    public Displayable getCurrent() { return current; }
    public boolean vibrate(int ms) { return false; }
}
