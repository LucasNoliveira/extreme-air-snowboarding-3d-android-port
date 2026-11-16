package hx;
/** Thread stand-in: the harness runs the game loop on the main thread. */
public class Thr {
    public static Runnable pending;
    public Thr(Runnable r) { pending = r; }
    public void start() {}
    public void join() throws InterruptedException {}
    public static void yield() {}
}
