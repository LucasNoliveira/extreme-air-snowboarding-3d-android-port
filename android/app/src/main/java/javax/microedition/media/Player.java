package javax.microedition.media;

public interface Player {
    void prefetch() throws MediaException;
    void start() throws MediaException;
    void stop() throws MediaException;
    void close();
    void setLoopCount(int count);
    void addPlayerListener(PlayerListener l);
    Control getControl(String controlType);
}
