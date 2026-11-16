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
 * Shows the game's virtual screen scaled to the device, and turns touches on the picture into keys:
 * bottom corners = soft keys (where the game draws their labels), vertical swipe = UP/DOWN, tap = FIRE.
 */
public class GameView extends SurfaceView implements SurfaceHolder.Callback, Display.Host {
    /** Largest share of the available height the picture may take (the rest is for the touch pad). */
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

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int w = MeasureSpec.getSize(widthSpec);
        int available = MeasureSpec.getSize(heightSpec);
        int h = Math.round(w * (float) Config.SCREEN_HEIGHT / Config.SCREEN_WIDTH);
        int max = Math.round(available * MAX_HEIGHT_SHARE);
        setMeasuredDimension(w, available > 0 ? Math.min(h, max) : h);
    }

    private void layoutPicture(int w, int h) {
        float scale = Math.min(w / (float) Config.SCREEN_WIDTH, h / (float) Config.SCREEN_HEIGHT);
        if (!Config.SMOOTH_SCALING && scale >= 2f) scale = (float) Math.floor(scale);   // whole pixels stay crisp
        float pw = Config.SCREEN_WIDTH * scale, ph = Config.SCREEN_HEIGHT * scale;
        float left = (w - pw) / 2f, top = (h - ph) / 2f;
        dst.set(left, top, left + pw, top + ph);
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
    }
    @Override public void surfaceDestroyed(SurfaceHolder holder) { surfaceReady = false; }

    // ---- touch on the picture ----------------------------------------------------------------
    @Override
    public boolean onTouchEvent(MotionEvent e) {
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN: {
                downX = e.getX(); downY = e.getY();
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
