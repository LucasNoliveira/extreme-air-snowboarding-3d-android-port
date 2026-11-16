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

/**
 * Fills the screen, shows the game's virtual screen scaled inside it (portrait or landscape), and
 * turns touches on the picture into keys:
 * bottom corners = soft keys (where the game draws their labels), vertical swipe = UP/DOWN, tap = FIRE.
 */
public class GameView extends SurfaceView implements SurfaceHolder.Callback, Display.Host {
    /** Portrait: largest share of the screen height the picture may take (the rest is for the controls). */
    private static final float MAX_HEIGHT_SHARE = 0.62f;

    private final GameActivity activity;
    private final Paint paint = new Paint();
    private final RectF dst = new RectF();
    private volatile boolean surfaceReady;
    private float downX, downY;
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
            // full screen: the virtual screen was sized so that an integer scale covers the display
            float scale = Math.max(w / (float) Config.screenWidth, h / (float) Config.screenHeight);
            if (Math.abs(scale - Math.round(scale)) < 0.08f) scale = Math.round(scale);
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
                heldSoftKey = softKeyAt(downX, downY);
                if (heldSoftKey != 0) activity.key(heldSoftKey, true);
                return true;
            }
            case MotionEvent.ACTION_UP: {
                if (heldSoftKey != 0) {
                    activity.key(heldSoftKey, false);
                    heldSoftKey = 0;
                    return true;
                }
                float dy = e.getY() - downY, dx = e.getX() - downX;
                float threshold = dst.height() * 0.06f;
                if (Math.abs(dy) > threshold && Math.abs(dy) > Math.abs(dx)) {
                    activity.tapKey(dy < 0 ? javax.microedition.lcdui.Canvas.KEY_UP : javax.microedition.lcdui.Canvas.KEY_DOWN);
                } else if (Math.abs(dx) <= threshold) {
                    activity.tapKey(javax.microedition.lcdui.Canvas.KEY_FIRE);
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

    /** The game draws soft-key labels in the bottom corners of its screen. */
    private int softKeyAt(float x, float y) {
        if (y < dst.bottom - dst.height() * 0.14f || y > dst.bottom) return 0;
        if (x >= dst.left && x < dst.left + dst.width() * 0.38f) return javax.microedition.lcdui.Canvas.KEY_SOFT_LEFT;
        if (x <= dst.right && x > dst.right - dst.width() * 0.38f) return javax.microedition.lcdui.Canvas.KEY_SOFT_RIGHT;
        return 0;
    }
}
