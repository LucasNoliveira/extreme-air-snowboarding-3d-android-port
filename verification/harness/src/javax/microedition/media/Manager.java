package javax.microedition.media;
import hx.Trace;
public final class Manager {
    public static Player createPlayer(java.io.InputStream in, String type) throws java.io.IOException, MediaException {
        final int n = in.available();
        Trace.log("createPlayer " + type + " " + n);
        return new Player() {
            public void start() { Trace.log("player.start " + n); }
            public void prefetch() {}
            public void close() { Trace.log("player.close " + n); }
            public void setLoopCount(int c) { Trace.log("player.loop " + c); }
            public void addPlayerListener(PlayerListener l) {}
            public Control getControl(String t) { return null; }
        };
    }
}
