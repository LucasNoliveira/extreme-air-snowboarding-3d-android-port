package javax.microedition.lcdui;
public class Font {
    public static final int FACE_SYSTEM = 0, FACE_MONOSPACE = 32, FACE_PROPORTIONAL = 64;
    public static final int STYLE_PLAIN = 0, STYLE_BOLD = 1, SIZE_MEDIUM = 0, SIZE_SMALL = 8, SIZE_LARGE = 16;
    private final int face, style, size;
    private Font(int f, int s, int z) { face = f; style = s; size = z; }
    public static Font getFont(int f, int s, int z) { return new Font(f, s, z); }
    public static Font getDefaultFont() { return new Font(0, 0, 0); }
    public int getHeight() { return size == 8 ? 12 : size == 16 ? 18 : 15; }
    private int cw(char c) { return (size == 8 ? 5 : 7) + (c % 3 == 0 && face != 32 ? 1 : 0); }
    public int charWidth(char c) { return cw(c); }
    public int stringWidth(String s) { return substringWidth(s, 0, s.length()); }
    public int substringWidth(String s, int o, int l) { int w = 0; for (int i = o; i < o + l; i++) w += cw(s.charAt(i)); return w; }
    public String toString() { return "font" + face + "/" + style + "/" + size; }
}
