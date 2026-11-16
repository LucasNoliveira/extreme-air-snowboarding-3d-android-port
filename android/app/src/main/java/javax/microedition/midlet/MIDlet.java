package javax.microedition.midlet;

/** MIDP application base class, hosted by port.android.GameActivity. */
public abstract class MIDlet {
    /** Set by the host; invoked when the MIDlet asks to be closed. */
    public static Runnable onDestroyed;

    protected MIDlet() {}
    protected abstract void startApp() throws MIDletStateChangeException;
    protected abstract void pauseApp();
    protected abstract void destroyApp(boolean unconditional) throws MIDletStateChangeException;

    public final void notifyDestroyed() {
        if (onDestroyed != null) onDestroyed.run();
    }
    public final void notifyPaused() {}
    public final void resumeRequest() {}
    public final String getAppProperty(String key) { return null; }

    /** Host entry points (the MIDP lifecycle methods are protected). */
    public final void hostStart() throws MIDletStateChangeException { startApp(); }
    public final void hostDestroy() {
        try { destroyApp(true); } catch (MIDletStateChangeException ignored) { }
    }
}
