package javax.microedition.midlet;
public abstract class MIDlet {
    protected abstract void startApp() throws MIDletStateChangeException;
    protected abstract void pauseApp();
    protected abstract void destroyApp(boolean u) throws MIDletStateChangeException;
    public final void notifyDestroyed() { hx.Trace.log("notifyDestroyed"); }
    public final void notifyPaused() {}
    public final String getAppProperty(String k) { return null; }
}
