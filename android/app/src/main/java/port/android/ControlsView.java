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
 * Touch controls.
 *
 *  - Modern (default): the game fills the whole landscape screen and the controls are translucent
 *    round buttons floating over it, as in current mobile games. While riding: a floating steering
 *    stick under the left thumb, JUMP with the tricks in an arc around it under the right thumb,
 *    and small pause / info / settings buttons at the top. In menus: up, down and OK.
 *  - Old mode: the handset keypad of the first version of the port, drawn beside/below the picture.
 *
 * Both only send the key events the original game already understands, so game logic, physics and
 * menus are exactly the same in either mode.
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
        boolean round;                    // modern style: translucent circle
        int fingers;
        Button(String label, int key, boolean accent) { this.label = label; this.key = key; this.accent = accent; }
    }

    private final GameActivity activity;
    private final GameView gameView;
    private final ArrayList<Button> buttons = new ArrayList<>();
    private final SparseArray<Button> held = new SparseArray<>();
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint ring = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final android.graphics.Path path = new android.graphics.Path();
    private final boolean oldMode;
    private boolean riding;
    private float gap, radius;
    private float sideMargin;             // modern: pixels kept free at the left/right edges

    // floating steering stick (modern, while riding)
    private boolean stickEnabled;
    private int stickPointer = -1;
    private int stickDir;                 // -1 left, 0 centre, +1 right
    private float stickBaseX, stickBaseY, stickKnobX, stickRadius, stickDead;
    private float stickHomeX, stickHomeY;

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
        ring.setStyle(Paint.Style.STROKE);
        ring.setColor(0xD0FFFFFF);
    }

    public void setSideMargin(float px) {
        sideMargin = px;
        rebuild();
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
        stickEnabled = false;
        int w = getWidth(), h = getHeight();
        if (w == 0 || h == 0) return;
        gap = Math.max(3f, Math.min(w, h) * 0.008f);
        radius = Math.min(w, h) * 0.03f;
        if (!oldMode) {
            if (riding) buildModernRide(w, h); else buildModernMenu(w, h);
            invalidate();
            return;
        }
        RectF pic = gameView.pictureRect(w, h);
        if (w > h) {
            buildOldLandscape(new RectF(0, 0, pic.left, h), new RectF(pic.right, 0, w, h));
        } else {
            buildOldPortrait(new RectF(0, pic.bottom, w, h));
        }
        invalidate();
    }

    // ---- modern: translucent round buttons over the full-screen picture -------------------------
    private void circle(String label, int key, boolean accent, float cx, float cy, float r) {
        Button bt = new Button(label, key, accent);
        bt.round = true;
        bt.rect.set(cx - r, cy - r, cx + r, cy + r);
        buttons.add(bt);
    }

    /** Small buttons at the top centre, clear of the game's HUD in the top corners. */
    private void topBar(int w, float u, boolean ride) {
        float r = u * 0.055f, y = u * 0.10f, step = u * 0.15f;
        if (ride) {
            circle("\u2699", ACTION_SETTINGS, false, w / 2f - step, y, r);
            circle("i", KEY_NUM0, false, w / 2f, y, r);
            circle("II", KEY_SOFT_RIGHT, false, w / 2f + step, y, r);
        } else {
            circle("\u2699", ACTION_SETTINGS, false, w / 2f, y, r);
        }
    }

    private void buildModernRide(int w, int h) {
        float u = Math.min(w, h);
        topBar(w, u, true);
        // right thumb: JUMP, tricks on an arc around it
        float jx = w - sideMargin - u * 0.20f, jy = h - u * 0.25f;
        circle("JUMP", KEY_FIRE, true, jx, jy, u * 0.15f);
        String[] names = {"NOSE", "TAIL", "INDY", "FLIP", "SPIN"};
        int[] keys = {KEY_NUM1, KEY_NUM2, KEY_NUM3, KEY_NUM7, KEY_NUM9};
        float arc = u * 0.37f;
        for (int i = 0; i < names.length; i++) {
            double a = Math.toRadians(195 - i * 27.5);           // from the left of JUMP round to above it
            circle(names[i], keys[i], false, jx + (float) Math.cos(a) * arc, jy - (float) Math.sin(a) * arc, u * 0.078f);
        }
        // left thumb: floating stick
        stickEnabled = true;
        stickRadius = u * 0.16f;
        stickDead = u * 0.035f;
        stickHomeX = sideMargin + u * 0.25f;
        stickHomeY = h - u * 0.28f;
        stickBaseX = stickHomeX; stickBaseY = stickHomeY; stickKnobX = stickHomeX;
    }

    private void buildModernMenu(int w, int h) {
        float u = Math.min(w, h);
        topBar(w, u, false);
        circle("\u25B2", KEY_UP, true, sideMargin + u * 0.15f, h * 0.44f, u * 0.095f);
        circle("\u25BC", KEY_DOWN, true, sideMargin + u * 0.15f, h * 0.70f, u * 0.095f);
        circle("OK", KEY_FIRE, true, w - sideMargin - u * 0.19f, h - u * 0.30f, u * 0.13f);
    }

    // ---- button sets ----------------------------------------------------------------------------
    private static Button b(String label, int key) { return new Button(label, key, false); }
    private static Button gear() { return b("⚙", ACTION_SETTINGS); }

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
        float u = Math.min(getWidth(), getHeight());
        ring.setStrokeWidth(Math.max(2f, u * 0.006f));
        for (int i = 0; i < buttons.size(); i++) {
            Button bt = buttons.get(i);
            if (bt.round) drawRound(c, bt); else drawKey(c, bt);
        }
        if (stickEnabled) drawStick(c, u);
    }

    /** Old mode: opaque keypad key. */
    private void drawKey(Canvas c, Button bt) {
        text.clearShadowLayer();
        fill.setColor(bt.fingers > 0 ? 0xFF3D7BD9 : bt.accent ? 0xFF34404E : 0xFF262D36);
        c.drawRoundRect(bt.rect, radius, radius, fill);
        float size = Math.min(bt.rect.height() * 0.40f, bt.rect.width() / Math.max(2.2f, bt.label.length() * 0.75f));
        text.setTextSize(size);
        c.drawText(bt.label, bt.rect.centerX(), bt.rect.centerY() - (text.ascent() + text.descent()) / 2f, text);
    }

    /** Modern: dark translucent disc with a light ring, readable over snow and over sky. */
    private void drawRound(Canvas c, Button bt) {
        float cx = bt.rect.centerX(), cy = bt.rect.centerY(), r = bt.rect.width() / 2f;
        fill.setColor(bt.fingers > 0 ? 0xB03D7BD9 : bt.accent ? 0x66000000 : 0x4D000000);
        c.drawCircle(cx, cy, r, fill);
        ring.setAlpha(bt.fingers > 0 ? 255 : 190);
        c.drawCircle(cx, cy, r, ring);
        if (bt.key == KEY_UP || bt.key == KEY_DOWN) {
            float s = bt.key == KEY_UP ? -1f : 1f, a = r * 0.42f;
            path.rewind();
            path.moveTo(cx, cy + s * a);
            path.lineTo(cx - a, cy - s * a * 0.6f);
            path.lineTo(cx + a, cy - s * a * 0.6f);
            path.close();
            fill.setColor(0xF0FFFFFF);
            c.drawPath(path, fill);
            return;
        }
        if (bt.key == KEY_SOFT_RIGHT) {                       // pause bars
            fill.setColor(0xF0FFFFFF);
            c.drawRect(cx - r * 0.34f, cy - r * 0.40f, cx - r * 0.10f, cy + r * 0.40f, fill);
            c.drawRect(cx + r * 0.10f, cy - r * 0.40f, cx + r * 0.34f, cy + r * 0.40f, fill);
            return;
        }
        text.setShadowLayer(r * 0.12f, 0, 0, 0xC0000000);
        text.setTextSize(Math.min(r * 1.0f, r * 2f / Math.max(1.9f, bt.label.length() * 0.72f)));
        c.drawText(bt.label, cx, cy - (text.ascent() + text.descent()) / 2f, text);
    }

    private void drawStick(Canvas c, float u) {
        boolean active = stickPointer != -1;
        fill.setColor(active ? 0x40000000 : 0x26000000);
        c.drawCircle(stickBaseX, stickBaseY, stickRadius, fill);
        ring.setAlpha(active ? 200 : 110);
        c.drawCircle(stickBaseX, stickBaseY, stickRadius, ring);
        // direction hints
        float a = stickRadius * 0.16f;
        fill.setColor(active && stickDir < 0 ? 0xFFFFFFFF : 0x90FFFFFF);
        path.rewind();
        path.moveTo(stickBaseX - stickRadius * 0.78f, stickBaseY);
        path.lineTo(stickBaseX - stickRadius * 0.78f + a, stickBaseY - a);
        path.lineTo(stickBaseX - stickRadius * 0.78f + a, stickBaseY + a);
        path.close();
        c.drawPath(path, fill);
        fill.setColor(active && stickDir > 0 ? 0xFFFFFFFF : 0x90FFFFFF);
        path.rewind();
        path.moveTo(stickBaseX + stickRadius * 0.78f, stickBaseY);
        path.lineTo(stickBaseX + stickRadius * 0.78f - a, stickBaseY - a);
        path.lineTo(stickBaseX + stickRadius * 0.78f - a, stickBaseY + a);
        path.close();
        c.drawPath(path, fill);
        // knob
        fill.setColor(stickDir != 0 ? 0xC03D7BD9 : 0x80FFFFFF);
        c.drawCircle(stickKnobX, stickBaseY, stickRadius * 0.42f, fill);
        ring.setAlpha(230);
        c.drawCircle(stickKnobX, stickBaseY, stickRadius * 0.42f, ring);
    }

    // ---- touch ----------------------------------------------------------------------------------
    private Button at(float x, float y) {
        for (int i = 0; i < buttons.size(); i++) {
            Button bt = buttons.get(i);
            RectF r = bt.rect;
            if (bt.round) {
                float dx = x - r.centerX(), dy = y - r.centerY(), rr = r.width() / 2f + gap * 2f;
                if (dx * dx + dy * dy <= rr * rr) return bt;
            } else if (x >= r.left - gap && x < r.right + gap && y >= r.top - gap && y < r.bottom + gap) {
                return bt;
            }
        }
        return null;
    }

    /** The left part of the screen, below the top bar, is the steering area. */
    private boolean inStickArea(float x, float y) {
        return stickEnabled && stickPointer == -1 && x < getWidth() * 0.45f && y > getHeight() * 0.20f;
    }

    private void stickStart(int pointerId, float x, float y) {
        stickPointer = pointerId;
        stickBaseX = Math.max(sideMargin + stickRadius * 0.6f, x);
        stickBaseY = Math.min(getHeight() - stickRadius * 0.6f, y);
        stickMove(x);
    }

    private void stickMove(float x) {
        float dx = x - stickBaseX;
        if (dx > stickRadius) { stickBaseX += dx - stickRadius; dx = stickRadius; }       // the base follows a long drag
        if (dx < -stickRadius) { stickBaseX += dx + stickRadius; dx = -stickRadius; }
        stickKnobX = stickBaseX + dx;
        setStickDir(dx < -stickDead ? -1 : dx > stickDead ? 1 : 0);
        invalidate();
    }

    private void stickEnd() {
        stickPointer = -1;
        setStickDir(0);
        stickBaseX = stickHomeX; stickBaseY = stickHomeY; stickKnobX = stickHomeX;
        invalidate();
    }

    private void setStickDir(int dir) {
        if (dir == stickDir) return;
        if (stickDir != 0) activity.key(stickDir < 0 ? KEY_LEFT : KEY_RIGHT, false);
        stickDir = dir;
        if (dir != 0) activity.key(dir < 0 ? KEY_LEFT : KEY_RIGHT, true);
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
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN: {
                float x = e.getX(index), y = e.getY(index);
                int id = e.getPointerId(index);
                Button target = at(x, y);
                if (target != null) {
                    hold(id, target);
                    return true;
                }
                if (inStickArea(x, y)) {
                    stickStart(id, x, y);
                    return true;
                }
                // not ours: on a first touch let the game picture handle it (soft-key corners, swipes)
                return e.getActionMasked() != MotionEvent.ACTION_DOWN;
            }
            case MotionEvent.ACTION_MOVE:
                for (int i = 0; i < e.getPointerCount(); i++) {
                    int id = e.getPointerId(i);
                    if (id == stickPointer) {
                        stickMove(e.getX(i));
                        continue;
                    }
                    Button current = held.get(id);
                    if (current == null) continue;                 // this finger started outside any button
                    if (!oldMode) {
                        // modern: a button stays held while the finger stays near it
                        float dx = e.getX(i) - current.rect.centerX(), dy = e.getY(i) - current.rect.centerY();
                        float rr = current.rect.width() * 0.9f;
                        if (dx * dx + dy * dy > rr * rr) hold(id, null);
                    } else {
                        // old keypad: sliding from one key to the next releases the first and presses the second
                        Button target = at(e.getX(i), e.getY(i));
                        if (target != null && target.key == ACTION_SETTINGS && current != target) target = null;
                        hold(id, target);
                    }
                }
                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP: {
                int id = e.getPointerId(index);
                if (id == stickPointer) stickEnd(); else hold(id, null);
                return true;
            }
            case MotionEvent.ACTION_CANCEL:
                releaseAll();
                return true;
            default:
                return true;
        }
    }

    /** Releases every held key (focus loss, layout change) so nothing stays stuck in the game. */
    public void releaseAll() {
        if (stickPointer != -1) stickEnd();
        for (int i = held.size() - 1; i >= 0; i--) {
            hold(held.keyAt(i), null);
        }
    }
}
