package port.android;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;

import com.digitalchocolate.eas3d.Settings;

import static javax.microedition.lcdui.Canvas.*;

/**
 * Touch controls drawn over the whole screen, in the space the game picture leaves free
 * (below it in portrait, at both sides in landscape).
 *
 * Two schemes, switchable at any time from the gear button:
 *  - modern (default): contextual. In menus: up / down / OK. While riding: steer with the left thumb,
 *    jump and named tricks with the right thumb. No handset key numbers.
 *  - old mode: the handset keypad of the first version of the port (4/6, 5, 1 2 3 7 9, 0).
 *
 * Both schemes only send the key events the original game already understands, so game logic,
 * physics and menus are exactly the same in either mode.
 */
public class ControlsView extends View {
    /** Pseudo key: opens the port settings instead of going to the game. */
    static final int ACTION_SETTINGS = 1000;
    /** Settings.getAppState() value while the ride itself is the active game state. */
    private static final int APP_STATE_RIDING = 1;
    private static final long CONTEXT_POLL_MS = 150;

    private static final class Button {
        final String label; final int key; final boolean accent;
        final RectF rect = new RectF();
        int fingers;
        Button(String label, int key, boolean accent) { this.label = label; this.key = key; this.accent = accent; }
    }

    private final GameActivity activity;
    private final GameView gameView;
    private final ArrayList<Button> buttons = new ArrayList<>();
    private final SparseArray<Button> held = new SparseArray<>();
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG);
    private boolean oldMode;
    private boolean riding;
    private float gap, radius;

    private final Runnable contextPoll = new Runnable() {
        public void run() {
            boolean now = isRiding();
            if (now != riding) {
                riding = now;
                rebuild();
            }
            postDelayed(this, CONTEXT_POLL_MS);
        }
    };

    public ControlsView(GameActivity activity, GameView gameView, boolean oldMode) {
        super((Context) activity);
        this.activity = activity;
        this.gameView = gameView;
        this.oldMode = oldMode;
        text.setColor(0xFFFFFFFF);
        text.setTextAlign(Paint.Align.CENTER);
        text.setFakeBoldText(true);
    }

    public void setOldMode(boolean on) {
        if (oldMode != on) {
            oldMode = on;
            rebuild();
        }
    }

    /** Read-only peek at the game: are we in a ride (as opposed to menus, prompts, score tables)? */
    private static boolean isRiding() {
        try {
            return Settings.getAppState() == APP_STATE_RIDING;
        } catch (Throwable t) {
            return false;
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(contextPoll);
    }

    @Override
    protected void onDetachedFromWindow() {
        removeCallbacks(contextPoll);
        super.onDetachedFromWindow();
    }

    @Override
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        rebuild();
    }

    /** Called by the activity when the picture rectangle changes (rotation, first layout). */
    public void rebuild() {
        releaseAll();
        buttons.clear();
        int w = getWidth(), h = getHeight();
        if (w == 0 || h == 0) return;
        gap = Math.max(3f, Math.min(w, h) * 0.008f);
        radius = Math.min(w, h) * 0.03f;
        RectF pic = gameView.pictureRect(w, h);
        if (w > h) {
            RectF left = new RectF(0, 0, pic.left, h);
            RectF right = new RectF(pic.right, 0, w, h);
            if (oldMode) buildOldLandscape(left, right);
            else if (riding) buildRideLandscape(left, right);
            else buildMenuLandscape(left, right);
        } else {
            RectF zone = new RectF(0, pic.bottom, w, h);
            if (oldMode) buildOldPortrait(zone);
            else if (riding) buildRidePortrait(zone);
            else buildMenuPortrait(zone);
        }
        invalidate();
    }

    // ---- button sets ----------------------------------------------------------------------------
    private static Button b(String label, int key) { return new Button(label, key, false); }
    private static Button big(String label, int key) { return new Button(label, key, true); }
    private static Button gear() { return b("⚙", ACTION_SETTINGS); }
    private static Button pause() { return b("II", KEY_SOFT_RIGHT); }
    private static Button info() { return b("i", KEY_NUM0); }
    private static Button[] grabs() { return new Button[]{b("NOSE", KEY_NUM1), b("TAIL", KEY_NUM2), b("INDY", KEY_NUM3)}; }
    private static Button[] spins() { return new Button[]{b("FLIP", KEY_NUM7), b("SPIN", KEY_NUM9)}; }

    private void buildRidePortrait(RectF z) {
        float[] rows = split(z.top, z.bottom, 0.15f, 0.30f, 0.55f);
        row(z.left, z.right, rows[0], rows[1], gear(), info(), pause());
        Button[] g = grabs(), s = spins();
        row(z.left, z.right, rows[1], rows[2], g[0], g[1], g[2], s[0], s[1]);
        row(z.left, z.right, rows[2], rows[3], big("◀", KEY_LEFT), big("JUMP", KEY_FIRE), big("▶", KEY_RIGHT));
    }

    private void buildRideLandscape(RectF l, RectF r) {
        float[] lr = split(l.top, l.bottom, 0.20f, 0.30f, 0.50f);
        row(l.left, l.right, lr[0], lr[1], gear(), info(), pause());
        row(l.left, l.right, lr[2], lr[3], big("◀", KEY_LEFT), big("▶", KEY_RIGHT));
        float[] rr = split(r.top, r.bottom, 0.25f, 0.25f, 0.50f);
        row(r.left, r.right, rr[0], rr[1], grabs());
        row(r.left, r.right, rr[1], rr[2], spins());
        row(r.left, r.right, rr[2], rr[3], big("JUMP", KEY_FIRE));
    }

    private void buildMenuPortrait(RectF z) {
        float[] rows = split(z.top, z.bottom, 0.15f, 0.85f);
        row(z.left, z.left + z.width() / 3f, rows[0], rows[1], gear());
        row(z.left, z.right, rows[1], rows[2], big("▲", KEY_UP), big("▼", KEY_DOWN), big("OK", KEY_FIRE));
    }

    private void buildMenuLandscape(RectF l, RectF r) {
        float[] lr = split(l.top, l.bottom, 0.20f, 0.40f, 0.40f);
        row(l.left, l.left + l.width() / 3f, lr[0], lr[1], gear());
        row(l.left, l.right, lr[1], lr[2], big("▲", KEY_UP));
        row(l.left, l.right, lr[2], lr[3], big("▼", KEY_DOWN));
        float[] rr = split(r.top, r.bottom, 0.50f, 0.50f);
        row(r.left, r.right, rr[1], rr[2], big("OK", KEY_FIRE));
    }

    private void buildOldPortrait(RectF z) {
        float[] rows = split(z.top, z.bottom, 0.12f, 0.18f, 0.24f, 0.46f);
        row(z.left, z.left + z.width() / 4f, rows[0], rows[1], gear());
        row(z.left, z.right, rows[1], rows[2], b("▲", KEY_UP), b("▼", KEY_DOWN), b("OK", KEY_FIRE), b("0", KEY_NUM0));
        row(z.left, z.right, rows[2], rows[3], b("1", KEY_NUM1), b("2", KEY_NUM2), b("3", KEY_NUM3), b("7", KEY_NUM7), b("9", KEY_NUM9));
        row(z.left, z.right, rows[3], rows[4], b("◀ 4", KEY_LEFT), b("5", KEY_FIRE), b("6 ▶", KEY_RIGHT));
    }

    private void buildOldLandscape(RectF l, RectF r) {
        float[] lr = split(l.top, l.bottom, 0.18f, 0.24f, 0.24f, 0.34f);
        row(l.left, l.left + l.width() / 3f, lr[0], lr[1], gear());
        row(l.left, l.right, lr[1], lr[2], b("▲", KEY_UP), b("▼", KEY_DOWN), b("OK", KEY_FIRE));
        row(l.left, l.right, lr[2], lr[3], b("1", KEY_NUM1), b("2", KEY_NUM2), b("3", KEY_NUM3));
        row(l.left, l.right, lr[3], lr[4], b("◀ 4", KEY_LEFT));
        float[] rr = split(r.top, r.bottom, 0.18f, 0.24f, 0.24f, 0.34f);
        row(r.left + r.width() * 2f / 3f, r.right, rr[0], rr[1], b("0", KEY_NUM0));
        row(r.left, r.right, rr[2], rr[3], b("7", KEY_NUM7), b("9", KEY_NUM9));
        row(r.left, r.right, rr[3], rr[4], b("5", KEY_FIRE), b("6 ▶", KEY_RIGHT));
    }

    /** Row boundaries for the given relative heights (they are normalised to the span). */
    private static float[] split(float top, float bottom, float... weights) {
        float sum = 0;
        for (float x : weights) sum += x;
        float[] out = new float[weights.length + 1];
        out[0] = top;
        float acc = 0;
        for (int i = 0; i < weights.length; i++) {
            acc += weights[i];
            out[i + 1] = top + (bottom - top) * acc / sum;
        }
        return out;
    }

    /** Lays the buttons side by side, equally wide, between left and right. */
    private void row(float left, float right, float top, float bottom, Button... row) {
        if (right - left < 8 || bottom - top < 8) return;       // no room (e.g. a nearly square screen)
        float bw = (right - left) / row.length;
        for (int i = 0; i < row.length; i++) {
            row[i].rect.set(left + i * bw + gap, top + gap, left + (i + 1) * bw - gap, bottom - gap);
            buttons.add(row[i]);
        }
    }

    // ---- drawing --------------------------------------------------------------------------------
    @Override
    protected void onDraw(Canvas c) {
        for (int i = 0; i < buttons.size(); i++) {
            Button bt = buttons.get(i);
            fill.setColor(bt.fingers > 0 ? 0xFF3D7BD9 : bt.accent ? 0xFF34404E : 0xFF262D36);
            c.drawRoundRect(bt.rect, radius, radius, fill);
            float size = Math.min(bt.rect.height() * 0.40f, bt.rect.width() / Math.max(2.2f, bt.label.length() * 0.75f));
            text.setTextSize(size);
            c.drawText(bt.label, bt.rect.centerX(), bt.rect.centerY() - (text.ascent() + text.descent()) / 2f, text);
        }
    }

    // ---- touch ----------------------------------------------------------------------------------
    private Button at(float x, float y) {
        for (int i = 0; i < buttons.size(); i++) {
            RectF r = buttons.get(i).rect;
            if (x >= r.left - gap && x < r.right + gap && y >= r.top - gap && y < r.bottom + gap) return buttons.get(i);
        }
        return null;
    }

    private void hold(int pointerId, Button target) {
        Button old = held.get(pointerId);
        if (old == target) return;
        if (old != null) {
            held.remove(pointerId);
            if (--old.fingers == 0 && old.key != ACTION_SETTINGS) activity.key(old.key, false);
        }
        if (target != null) {
            held.put(pointerId, target);
            if (target.fingers++ == 0) {
                if (target.key == ACTION_SETTINGS) activity.showPortSettings();
                else activity.key(target.key, true);
            }
        }
        invalidate();
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        int index = e.getActionIndex();
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN: {
                Button target = at(e.getX(), e.getY());
                if (target == null) return false;            // not ours: let the game picture handle it
                hold(e.getPointerId(0), target);
                return true;
            }
            case MotionEvent.ACTION_POINTER_DOWN:
                hold(e.getPointerId(index), at(e.getX(index), e.getY(index)));
                return true;
            case MotionEvent.ACTION_MOVE:
                // sliding from one button to another releases the first and presses the second
                for (int i = 0; i < e.getPointerCount(); i++) {
                    Button target = at(e.getX(i), e.getY(i));
                    Button current = held.get(e.getPointerId(i));
                    if (target != null && target.key == ACTION_SETTINGS && current != target) target = null;
                    hold(e.getPointerId(i), target);
                }
                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP:
                hold(e.getPointerId(index), null);
                return true;
            case MotionEvent.ACTION_CANCEL:
                releaseAll();
                return true;
            default:
                return true;
        }
    }

    /** Releases every held key (focus loss, layout change) so nothing stays stuck in the game. */
    public void releaseAll() {
        for (int i = held.size() - 1; i >= 0; i--) {
            hold(held.keyAt(i), null);
        }
    }
}
