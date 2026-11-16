package javax.microedition.lcdui;

import android.graphics.Bitmap;

import port.platform.Config;

/**
 * MIDP Canvas drawing into an off-screen bitmap of the virtual screen size.
 * repaint()/serviceRepaints() paint synchronously on the caller (game) thread, as the game expects,
 * and then hand the finished frame to the host view.
 */
public abstract class Canvas extends Displayable {
    public static final int UP = 1, DOWN = 6, LEFT = 2, RIGHT = 5, FIRE = 8;
    public static final int GAME_A = 9, GAME_B = 10, GAME_C = 11, GAME_D = 12;
    public static final int KEY_NUM0 = 48, KEY_NUM1 = 49, KEY_NUM2 = 50, KEY_NUM3 = 51, KEY_NUM4 = 52,
            KEY_NUM5 = 53, KEY_NUM6 = 54, KEY_NUM7 = 55, KEY_NUM8 = 56, KEY_NUM9 = 57, KEY_STAR = 42, KEY_POUND = 35;
    /** Key codes of this virtual handset (Sony Ericsson / Nokia convention, the one the game checks). */
    public static final int KEY_UP = -1, KEY_DOWN = -2, KEY_LEFT = -3, KEY_RIGHT = -4, KEY_FIRE = -5,
            KEY_SOFT_LEFT = -6, KEY_SOFT_RIGHT = -7;

    private final Bitmap frame = Bitmap.createBitmap(Config.SCREEN_WIDTH, Config.SCREEN_HEIGHT, Bitmap.Config.ARGB_8888);
    private final Graphics graphics = new Graphics(frame);
    private boolean repaintPending;
    private long lastFrameAt;

    protected Canvas() {
        frame.eraseColor(0xFF000000);
    }

    protected abstract void paint(Graphics g);
    protected void keyPressed(int keyCode) {}
    protected void keyReleased(int keyCode) {}
    protected void keyRepeated(int keyCode) {}
    protected void pointerPressed(int x, int y) {}
    protected void pointerReleased(int x, int y) {}
    protected void pointerDragged(int x, int y) {}
    protected void hideNotify() {}
    protected void showNotify() {}
    public void setFullScreenMode(boolean mode) {}
    public boolean hasPointerEvents() { return false; }
    public boolean isShown() { return Display.getInstance().getCurrent() == this; }

    public int getGameAction(int keyCode) {
        switch (keyCode) {
            case KEY_UP: case KEY_NUM2: return UP;
            case KEY_DOWN: case KEY_NUM8: return DOWN;
            case KEY_LEFT: case KEY_NUM4: return LEFT;
            case KEY_RIGHT: case KEY_NUM6: return RIGHT;
            case KEY_FIRE: case KEY_NUM5: return FIRE;
            default: return 0;
        }
    }

    public final void repaint() { repaintPending = true; }
    public final void repaint(int x, int y, int w, int h) { repaintPending = true; }

    public final void serviceRepaints() {
        if (!repaintPending) return;
        repaintPending = false;
        graphics.reset();
        paint(graphics);
        Display.Host host = Display.host();
        if (host != null) host.present(frame);
        // frame limiter (see Config.TARGET_FRAME_MS)
        long now = System.currentTimeMillis();
        long wait = Config.TARGET_FRAME_MS - (now - lastFrameAt);
        if (wait > 0 && wait <= Config.TARGET_FRAME_MS) {
            try { Thread.sleep(wait); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        lastFrameAt = System.currentTimeMillis();
    }

    // ---- host entry points (MIDP event methods are protected) ------------------------------
    public final void hostKeyPressed(int keyCode) { keyPressed(keyCode); }
    public final void hostKeyReleased(int keyCode) { keyReleased(keyCode); }
    public final void hostKeyRepeated(int keyCode) { keyRepeated(keyCode); }
    public final void hostShowNotify() { showNotify(); }
    public final void hostHideNotify() { hideNotify(); }
}
