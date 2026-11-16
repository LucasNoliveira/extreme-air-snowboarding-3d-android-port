package port.android;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

import port.platform.Config;
import port.platform.MenuTouch;

/**
 * Fills the screen, shows the game's virtual screen scaled inside it (portrait or landscape), and
 * turns touches on the picture into keys (the only way to operate menus in the modern mode):
 * bottom corners = soft keys (where the game draws their labels), vertical drag = UP/DOWN, tap = FIRE.
 */
public class GameView extends SurfaceView implements SurfaceHolder.Callback, Display.Host {
    /** Portrait: largest share of the screen height the picture may take (the rest is for the controls). */
    private static final float MAX_HEIGHT_SHARE = 0.62f;

    private final GameActivity activity;
    private final Paint paint = new Paint();
    private final RectF dst = new RectF();
    private volatile boolean surfaceReady;
    private final android.graphics.Rect srcCol = new android.graphics.Rect();
    private final RectF dstCol = new RectF();
    /** Modern mode: device pixels per virtual pixel (0 until the activity has sized the virtual screen). */
    private int wideScale;
    private float downX, downY, stepY;
    private boolean swiped;
    private boolean menuBusy;          // a tap-to-select key sequence is still being delivered
    private int heldSoftKey;

    public GameView(GameActivity activity) {
        super((Context) activity);
        this.activity = activity;
        paint.setFilterBitmap(Config.SMOOTH_SCALING);
        getHolder().addCallback(this);
        setFocusable(true);
    }

    /**
     * Where the game picture goes inside a w x h screen: top-centred in portrait (controls below),
     * centred and as tall as the screen in landscape (controls at both sides).
     */
    RectF pictureRect(int w, int h) {
        if (Config.widescreen) {
            // whole-number scale chosen by the activity; the picture is centred between the safe margins
            float scale = wideScale > 0 ? wideScale : Math.min(w / (float) Config.screenWidth, h / (float) Config.screenHeight);
            float pw = Config.screenWidth * scale, ph = Config.screenHeight * scale;
            float left = (w - pw) / 2f, top = (h - ph) / 2f;
            return new RectF(left, top, left + pw, top + ph);
        }
        boolean landscape = w > h;
        float maxH = landscape ? h : h * MAX_HEIGHT_SHARE;
        float scale = Math.min(w / (float) Config.screenWidth, maxH / (float) Config.screenHeight);
        if (!Config.SMOOTH_SCALING && scale >= 2f) scale = (float) Math.floor(scale);   // whole pixels stay crisp
        float pw = Config.screenWidth * scale, ph = Config.screenHeight * scale;
        float left = (w - pw) / 2f;
        float top = landscape ? (h - ph) / 2f : 0f;
        return new RectF(left, top, left + pw, top + ph);
    }

    void setWideScale(int scale) {
        wideScale = scale;
        if (getWidth() > 0) layoutPicture(getWidth(), getHeight());
    }

    private void layoutPicture(int w, int h) {
        dst.set(pictureRect(w, h));
    }

    // ---- Display.Host (called from the game thread) -----------------------------------------
    @Override
    public void onCurrentChanged(Displayable d) {
        activity.onCurrentChanged(d);
    }

    @Override
    public void present(Bitmap frame) {
        if (!surfaceReady) return;
        SurfaceHolder holder = getHolder();
        Canvas c = null;
        try {
            c = holder.lockCanvas();
            if (c == null) return;
            c.drawColor(0xFF000000);
            c.drawBitmap(frame, null, dst, paint);
            if (Config.widescreen && dst.left >= 1f) {
                // safe margins (camera cut-out, rounded corners): continue the outermost pixel columns
                // so the picture still reaches the edges, while everything the game draws stays visible
                int fw = frame.getWidth(), fh = frame.getHeight();
                srcCol.set(0, 0, 1, fh);
                dstCol.set(0, dst.top, dst.left, dst.bottom);
                c.drawBitmap(frame, srcCol, dstCol, paint);
                srcCol.set(fw - 1, 0, fw, fh);
                dstCol.set(dst.right, dst.top, c.getWidth(), dst.bottom);
                c.drawBitmap(frame, srcCol, dstCol, paint);
            }
        } catch (RuntimeException e) {
            // the surface can disappear between the check and the lock while the app is being hidden
        } finally {
            if (c != null) {
                try { holder.unlockCanvasAndPost(c); } catch (RuntimeException ignored) { }
            }
        }
    }

    // ---- surface -------------------------------------------------------------------------------
    @Override public void surfaceCreated(SurfaceHolder holder) { }
    @Override public void surfaceChanged(SurfaceHolder holder, int format, int w, int h) {
        activity.onSurfaceSize(w, h);        // may size the virtual screen and start the game (first time)
        layoutPicture(w, h);
        surfaceReady = true;
        activity.onSurfaceReady();
        activity.onPictureLayoutChanged();
    }
    @Override public void surfaceDestroyed(SurfaceHolder holder) { surfaceReady = false; }

    // ---- touch on the picture ----------------------------------------------------------------
    @Override
    public boolean onTouchEvent(MotionEvent e) {
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN: {
                downX = e.getX(); downY = e.getY();
                if (!dst.contains(downX, downY)) return false;      // only touches on the picture itself
                stepY = downY;
                swiped = false;
                heldSoftKey = softKeyAt(downX, downY);
                if (heldSoftKey != 0) activity.key(heldSoftKey, true);
                return true;
            }
            case MotionEvent.ACTION_MOVE: {
                if (heldSoftKey != 0) return true;
                // dragging up or down moves the selection one item per step, for as long as the finger moves
                float step = dst.height() * 0.07f;
                while (e.getY() - stepY <= -step) {
                    stepY -= step; swiped = true;
                    activity.tapKey(javax.microedition.lcdui.Canvas.KEY_UP);
                }
                while (e.getY() - stepY >= step) {
                    stepY += step; swiped = true;
                    activity.tapKey(javax.microedition.lcdui.Canvas.KEY_DOWN);
                }
                return true;
            }
            case MotionEvent.ACTION_UP: {
                if (heldSoftKey != 0) {
                    activity.key(heldSoftKey, false);
                    heldSoftKey = 0;
                    return true;
                }
                float slop = dst.height() * 0.04f;
                if (!swiped && Math.abs(e.getX() - downX) <= slop && Math.abs(e.getY() - downY) <= slop) {
                    onTap(e.getY());
                }
                return true;
            }
            case MotionEvent.ACTION_CANCEL: {
                if (heldSoftKey != 0) { activity.key(heldSoftKey, false); heldSoftKey = 0; }
                return true;
            }
            default:
                return true;
        }
    }

    /**
     * Tap on the picture. With a menu list on screen (modern mode): the item under the finger is
     * chosen, by sending the game the UP/DOWN presses that lead to it and then FIRE, one per frame.
     * Otherwise a tap is FIRE (continue a text page, close a dialog, jump).
     */
    private void onTap(float y) {
        if (Config.widescreen && MenuTouch.active()) {
            if (menuBusy) return;
            int row = (int) ((y - dst.top) * Config.screenHeight / dst.height());
            int target = MenuTouch.itemAt(row);
            if (target < 0) return;                         // empty part of the list: nothing happens
            int steps = target - MenuTouch.selected();
            final int key = steps < 0 ? javax.microedition.lcdui.Canvas.KEY_UP : javax.microedition.lcdui.Canvas.KEY_DOWN;
            final int stepDelay = Config.TARGET_FRAME_MS * 2 + 10;   // the menu takes one move per frame
            menuBusy = true;
            long at = 0;
            for (int i = 0; i < Math.abs(steps); i++, at += stepDelay) {
                postDelayed(new Runnable() { public void run() { activity.tapKey(key); } }, at);
            }
            postDelayed(new Runnable() {
                public void run() {
                    activity.tapKey(javax.microedition.lcdui.Canvas.KEY_FIRE);
                    menuBusy = false;
                }
            }, at);
            return;
        }
        activity.tapKey(javax.microedition.lcdui.Canvas.KEY_FIRE);
    }

    /** The game draws soft-key labels in the bottom corners of its screen. */
    private int softKeyAt(float x, float y) {
        if (y < dst.bottom - dst.height() * 0.14f || y > dst.bottom) return 0;
        if (x >= dst.left && x < dst.left + dst.width() * 0.38f) return javax.microedition.lcdui.Canvas.KEY_SOFT_LEFT;
        if (x <= dst.right && x > dst.right - dst.width() * 0.38f) return javax.microedition.lcdui.Canvas.KEY_SOFT_RIGHT;
        return 0;
    }
}
