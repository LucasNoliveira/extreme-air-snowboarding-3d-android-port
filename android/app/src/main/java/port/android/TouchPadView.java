package port.android;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;

import static javax.microedition.lcdui.Canvas.*;

/**
 * On-screen replacement for the handset keypad. Multi-touch: each finger holds one button, so the
 * player can steer and jump/trick at the same time. Button labels keep the original key numbers
 * because the game's own tutorial and help texts refer to them.
 */
public class TouchPadView extends View {
    private static final class Button {
        final String label; final int key; final float l, t, r, b; final RectF rect = new RectF();
        int fingers;
        Button(String label, int key, float l, float t, float r, float b) {
            this.label = label; this.key = key; this.l = l; this.t = t; this.r = r; this.b = b;
        }
    }

    // fractions of the pad: left, top, right, bottom
    private final Button[] buttons = {
            new Button("▲", KEY_UP, 0.00f, 0.00f, 0.25f, 0.20f),
            new Button("▼", KEY_DOWN, 0.25f, 0.00f, 0.50f, 0.20f),
            new Button("OK", KEY_FIRE, 0.50f, 0.00f, 0.75f, 0.20f),
            new Button("0", KEY_NUM0, 0.75f, 0.00f, 1.00f, 0.20f),
            new Button("1", KEY_NUM1, 0.00f, 0.20f, 0.20f, 0.46f),
            new Button("2", KEY_NUM2, 0.20f, 0.20f, 0.40f, 0.46f),
            new Button("3", KEY_NUM3, 0.40f, 0.20f, 0.60f, 0.46f),
            new Button("7", KEY_NUM7, 0.60f, 0.20f, 0.80f, 0.46f),
            new Button("9", KEY_NUM9, 0.80f, 0.20f, 1.00f, 0.46f),
            new Button("◀ 4", KEY_LEFT, 0.00f, 0.46f, 0.35f, 1.00f),
            new Button("5", KEY_FIRE, 0.35f, 0.46f, 0.65f, 1.00f),
            new Button("6 ▶", KEY_RIGHT, 0.65f, 0.46f, 1.00f, 1.00f),
    };

    private final GameActivity activity;
    private final SparseArray<Button> held = new SparseArray<>();
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG);
    private float gap, radius;

    public TouchPadView(GameActivity activity) {
        super((Context) activity);
        this.activity = activity;
        text.setColor(0xFFFFFFFF);
        text.setTextAlign(Paint.Align.CENTER);
        setBackgroundColor(0xFF101418);
    }

    @Override
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        gap = Math.max(2f, w * 0.008f);
        radius = w * 0.02f;
        for (Button b : buttons) {
            b.rect.set(b.l * w + gap, b.t * h + gap, b.r * w - gap, b.b * h - gap);
        }
    }

    @Override
    protected void onDraw(Canvas c) {
        for (Button b : buttons) {
            fill.setColor(b.fingers > 0 ? 0xFF3D7BD9 : 0xFF2A323C);
            c.drawRoundRect(b.rect, radius, radius, fill);
            text.setTextSize(Math.min(b.rect.height() * 0.42f, b.rect.width() * 0.34f));
            c.drawText(b.label, b.rect.centerX(), b.rect.centerY() - (text.ascent() + text.descent()) / 2f, text);
        }
    }

    private Button at(float x, float y) {
        for (Button b : buttons) {
            if (x >= b.rect.left - gap && x < b.rect.right + gap && y >= b.rect.top - gap && y < b.rect.bottom + gap) return b;
        }
        return null;
    }

    private void hold(int pointerId, Button b) {
        Button old = held.get(pointerId);
        if (old == b) return;
        if (old != null) {
            held.remove(pointerId);
            if (--old.fingers == 0) activity.key(old.key, false);
        }
        if (b != null) {
            held.put(pointerId, b);
            if (b.fingers++ == 0) activity.key(b.key, true);
        }
        invalidate();
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        int action = e.getActionMasked();
        int index = e.getActionIndex();
        switch (action) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN:
                hold(e.getPointerId(index), at(e.getX(index), e.getY(index)));
                break;
            case MotionEvent.ACTION_MOVE:
                // sliding a finger from one button to another releases the first and presses the second
                for (int i = 0; i < e.getPointerCount(); i++) {
                    hold(e.getPointerId(i), at(e.getX(i), e.getY(i)));
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP:
                hold(e.getPointerId(index), null);
                break;
            case MotionEvent.ACTION_CANCEL:
                releaseAll();
                break;
            default:
                break;
        }
        return true;
    }

    /** Called when the app loses focus so no key stays stuck. */
    public void releaseAll() {
        for (int i = held.size() - 1; i >= 0; i--) {
            hold(held.keyAt(i), null);
        }
    }
}
