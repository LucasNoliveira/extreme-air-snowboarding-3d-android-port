package javax.microedition.media;
public interface Player {
    void start() throws MediaException;
    void prefetch() throws MediaException;
    void close();
    void setLoopCount(int n);
    void addPlayerListener(PlayerListener l);
    Control getControl(String type);
}
