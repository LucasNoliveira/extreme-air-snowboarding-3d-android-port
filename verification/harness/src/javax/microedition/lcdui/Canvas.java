package javax.microedition.lcdui;
import hx.*;
public abstract class Canvas extends Displayable {
    public static final int UP = 1, DOWN = 6, LEFT = 2, RIGHT = 5, FIRE = 8, GAME_A = 9, GAME_B = 10, GAME_C = 11, GAME_D = 12;
    public static final int KEY_NUM0 = 48, KEY_NUM5 = 53, KEY_STAR = 42, KEY_POUND = 35;
    /** harness hooks */
    public static int maxFrames = 100;
    public static java.util.List<int[]> script = new java.util.ArrayList<>(); // {frame, kind(0 press,1 release), key}
    public static int[] dts = {40};
    public static boolean paused;
    /** harness: system brings the canvas back to the foreground */
    public final void harnessShow() { paused = false; showNotify(); }
    protected abstract void paint(Graphics g);
    protected void keyPressed(int k) {}
    protected void keyReleased(int k) {}
    protected void keyRepeated(int k) {}
    protected void hideNotify() {}
    protected void showNotify() {}
    public void setFullScreenMode(boolean b) {}
    public int getGameAction(int k) {
        switch (k) {
            case -1: case 50: return UP;
            case -2: case 56: return DOWN;
            case -3: case 52: return LEFT;
            case -4: case 54: return RIGHT;
            case -5: case 53: return FIRE;
        }
        return 0;
    }
    public final void repaint() {
        if (Trace.frame >= maxFrames) throw new Stop();
    }
    public final void serviceRepaints() {
        paint(new Graphics());
        for (int[] e : script) if (e[0] == Trace.frame) {
            Trace.log("key " + e[1] + " " + e[2]);
            if (e[1] == 0) keyPressed(e[2]); else if (e[1] == 1) keyReleased(e[2]);
            else { paused = true; hideNotify(); }
        }
        Sys.now += dts[Trace.frame % dts.length];
        Trace.frame++;
    }
}
