package javax.microedition.lcdui;

import android.graphics.Paint;
import android.graphics.Typeface;

/** MIDP font mapped onto Android typefaces, sized for the small virtual screen. */
public final class Font {
    public static final int FACE_SYSTEM = 0, FACE_MONOSPACE = 32, FACE_PROPORTIONAL = 64;
    public static final int STYLE_PLAIN = 0, STYLE_BOLD = 1, STYLE_ITALIC = 2, STYLE_UNDERLINED = 4;
    public static final int SIZE_MEDIUM = 0, SIZE_SMALL = 8, SIZE_LARGE = 16;

    private static final java.util.HashMap<Integer, Font> CACHE = new java.util.HashMap<>();
    private final int face, style, size;
    final Paint paint = new Paint();
    private final int height, ascent;

    private Font(int face, int style, int size) {
        this.face = face; this.style = style; this.size = size;
        Typeface base = face == FACE_MONOSPACE ? Typeface.MONOSPACE : Typeface.SANS_SERIF;
        int ts = ((style & STYLE_BOLD) != 0 ? Typeface.BOLD : 0) | ((style & STYLE_ITALIC) != 0 ? Typeface.ITALIC : 0);
        paint.setTypeface(Typeface.create(base, ts));
        paint.setTextSize(size == SIZE_SMALL ? 10f : size == SIZE_LARGE ? 14f : 12f);
        paint.setAntiAlias(true);
        paint.setUnderlineText((style & STYLE_UNDERLINED) != 0);
        Paint.FontMetricsInt fm = paint.getFontMetricsInt();
        ascent = -fm.ascent;
        height = fm.descent - fm.ascent;
    }

    public static synchronized Font getFont(int face, int style, int size) {
        int key = face << 16 | style << 8 | size;
        Font f = CACHE.get(key);
        if (f == null) { f = new Font(face, style, size); CACHE.put(key, f); }
        return f;
    }
    public static Font getDefaultFont() { return getFont(FACE_SYSTEM, STYLE_PLAIN, SIZE_MEDIUM); }

    public int getFace() { return face; }
    public int getStyle() { return style; }
    public int getSize() { return size; }
    public int getHeight() { return height; }
    public int getBaselinePosition() { return ascent; }
    public int charWidth(char c) { return Math.round(paint.measureText(String.valueOf(c))); }
    public int stringWidth(String s) { return Math.round(paint.measureText(s)); }
    public int substringWidth(String s, int offset, int len) { return Math.round(paint.measureText(s, offset, offset + len)); }
}
