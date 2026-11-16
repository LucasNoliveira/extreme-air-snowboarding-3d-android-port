package javax.microedition.lcdui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;

/** MIDP Graphics on top of an android.graphics.Canvas that draws into a bitmap. */
public class Graphics {
    public static final int HCENTER = 1, VCENTER = 2, LEFT = 4, RIGHT = 8, TOP = 16, BOTTOM = 32, BASELINE = 64;
    public static final int SOLID = 0, DOTTED = 1;

    private final Bitmap bitmap;
    private final android.graphics.Canvas canvas;
    private final Paint fill = new Paint();
    private final Paint stroke = new Paint();
    private final Paint imagePaint = new Paint();
    private final Paint scaledPaint = new Paint();
    private final Rect clip = new Rect();
    private final int baseSave;
    private int color;
    private Font font = Font.getDefaultFont();
    private int tx, ty;

    public Graphics(Bitmap target) {
        bitmap = target;
        canvas = new android.graphics.Canvas(target);
        fill.setStyle(Paint.Style.FILL);
        stroke.setStyle(Paint.Style.STROKE);
        stroke.setStrokeWidth(0);
        imagePaint.setFilterBitmap(false);
        baseSave = canvas.save();
        clip.set(0, 0, target.getWidth(), target.getHeight());
        setColor(0);
    }

    /** Used by the Micro3D renderer. */
    public android.graphics.Canvas getCanvas() { return canvas; }
    public Bitmap getBitmap() { return bitmap; }

    /** Back to the state MIDP hands to paint(): full clip, no translation, black, default font. */
    void reset() {
        tx = ty = 0;
        setClip(0, 0, bitmap.getWidth(), bitmap.getHeight());
        setColor(0);
        font = Font.getDefaultFont();
    }

    public void setColor(int rgb) {
        color = rgb & 0xFFFFFF;
        fill.setColor(0xFF000000 | color);
        stroke.setColor(0xFF000000 | color);
    }
    public void setColor(int r, int g, int b) { setColor((r & 255) << 16 | (g & 255) << 8 | (b & 255)); }
    public int getColor() { return color; }
    public void setFont(Font f) { font = f == null ? Font.getDefaultFont() : f; }
    public Font getFont() { return font; }
    public void setStrokeStyle(int style) {}
    public void translate(int x, int y) { tx += x; ty += y; }
    public int getTranslateX() { return tx; }
    public int getTranslateY() { return ty; }

    public void setClip(int x, int y, int w, int h) {
        clip.set(x + tx, y + ty, x + tx + Math.max(w, 0), y + ty + Math.max(h, 0));
        canvas.restoreToCount(baseSave);
        canvas.save();
        canvas.clipRect(clip);
    }
    public void clipRect(int x, int y, int w, int h) {
        Rect r = new Rect(x + tx, y + ty, x + tx + w, y + ty + h);
        if (!r.intersect(clip)) r.setEmpty();
        setClip(r.left - tx, r.top - ty, r.width(), r.height());
    }
    public int getClipX() { return clip.left - tx; }
    public int getClipY() { return clip.top - ty; }
    public int getClipWidth() { return clip.width(); }
    public int getClipHeight() { return clip.height(); }

    public void fillRect(int x, int y, int w, int h) {
        if (w <= 0 || h <= 0) return;
        canvas.drawRect(x + tx, y + ty, x + tx + w, y + ty + h, fill);
    }
    /** MIDP outlines cover (w + 1) x (h + 1) pixels. */
    public void drawRect(int x, int y, int w, int h) {
        if (w < 0 || h < 0) return;
        x += tx; y += ty;
        canvas.drawRect(x, y, x + w + 1, y + 1, fill);
        canvas.drawRect(x, y + h, x + w + 1, y + h + 1, fill);
        canvas.drawRect(x, y, x + 1, y + h + 1, fill);
        canvas.drawRect(x + w, y, x + w + 1, y + h + 1, fill);
    }
    public void drawLine(int x1, int y1, int x2, int y2) {
        x1 += tx; x2 += tx; y1 += ty; y2 += ty;
        if (x1 == x2) {
            canvas.drawRect(x1, Math.min(y1, y2), x1 + 1, Math.max(y1, y2) + 1, fill);
        } else if (y1 == y2) {
            canvas.drawRect(Math.min(x1, x2), y1, Math.max(x1, x2) + 1, y1 + 1, fill);
        } else {
            canvas.drawLine(x1 + 0.5f, y1 + 0.5f, x2 + 0.5f, y2 + 0.5f, stroke);
            canvas.drawPoint(x2 + 0.5f, y2 + 0.5f, stroke);
        }
    }

    public void drawString(String s, int x, int y, int anchor) {
        if (s == null) throw new NullPointerException();
        if (anchor == 0) anchor = TOP | LEFT;
        Paint p = font.paint;
        p.setColor(0xFF000000 | color);
        float px = x + tx;
        if ((anchor & RIGHT) != 0) px -= font.stringWidth(s);
        else if ((anchor & HCENTER) != 0) px -= font.stringWidth(s) / 2;
        float py = y + ty;
        if ((anchor & BOTTOM) != 0) py -= font.getHeight() - font.getBaselinePosition();
        else if ((anchor & BASELINE) == 0) py += font.getBaselinePosition();   // TOP
        canvas.drawText(s, px, py, p);
    }
    public void drawSubstring(String s, int offset, int len, int x, int y, int anchor) {
        drawString(s.substring(offset, offset + len), x, y, anchor);
    }
    public void drawChar(char c, int x, int y, int anchor) { drawString(String.valueOf(c), x, y, anchor); }

    public void drawImage(Image img, int x, int y, int anchor) {
        if (img == null) throw new NullPointerException();
        x = anchorX(x, img.getWidth(), anchor);
        y = anchorY(y, img.getHeight(), anchor);
        canvas.drawBitmap(img.getBitmap(), x + tx, y + ty, imagePaint);
    }

    /** Sprite transforms as in javax.microedition.lcdui.game.Sprite (0 = none). */
    public void drawRegion(Image src, int sx, int sy, int w, int h, int transform, int x, int y, int anchor) {
        if (src == null) throw new NullPointerException();
        if (w <= 0 || h <= 0) return;
        boolean swap = transform >= 4;
        int dw = swap ? h : w, dh = swap ? w : h;
        x = anchorX(x, dw, anchor) + tx;
        y = anchorY(y, dh, anchor) + ty;
        if (transform == 0) {
            canvas.drawBitmap(src.getBitmap(), new Rect(sx, sy, sx + w, sy + h), new Rect(x, y, x + w, y + h), imagePaint);
            return;
        }
        Matrix m = new Matrix();
        switch (transform) {
            case 1: m.setScale(1, -1); m.postRotate(180); break;          // TRANS_MIRROR_ROT180
            case 2: m.setScale(-1, 1); break;                            // TRANS_MIRROR
            case 3: m.setRotate(180); break;                             // TRANS_ROT180
            case 4: m.setScale(-1, 1); m.postRotate(270); break;         // TRANS_MIRROR_ROT270
            case 5: m.setRotate(90); break;                              // TRANS_ROT90
            case 6: m.setRotate(270); break;                             // TRANS_ROT270
            case 7: m.setScale(-1, 1); m.postRotate(90); break;          // TRANS_MIRROR_ROT90
            default: throw new IllegalArgumentException("transform " + transform);
        }
        Bitmap part = Bitmap.createBitmap(src.getBitmap(), sx, sy, w, h, m, false);
        canvas.drawBitmap(part, x, y, imagePaint);
    }

    /**
     * Port extension (not MIDP): draws a region of an image stretched into a destination rectangle.
     * Used only by port.platform.Widescreen.
     */
    public void drawScaled(Image src, int sx, int sy, int sw, int sh, int dx, int dy, int dw, int dh, boolean smooth) {
        if (sw <= 0 || sh <= 0 || dw <= 0 || dh <= 0) return;
        scaledPaint.setFilterBitmap(smooth);
        canvas.drawBitmap(src.getBitmap(), new Rect(sx, sy, sx + sw, sy + sh),
                new Rect(dx + tx, dy + ty, dx + tx + dw, dy + ty + dh), scaledPaint);
    }

    private static int anchorX(int x, int w, int anchor) {
        if ((anchor & RIGHT) != 0) return x - w;
        if ((anchor & HCENTER) != 0) return x - w / 2;
        return x;
    }
    private static int anchorY(int y, int h, int anchor) {
        if ((anchor & BOTTOM) != 0) return y - h;
        if ((anchor & VCENTER) != 0) return y - h / 2;
        return y;
    }
}
