package javax.microedition.lcdui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class Image {
    private final Bitmap bitmap;

    private Image(Bitmap b) { bitmap = b; }

    public static Image createImage(byte[] data, int offset, int length) {
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inScaled = false;
        o.inPreferredConfig = Bitmap.Config.ARGB_8888;
        Bitmap b = BitmapFactory.decodeByteArray(data, offset, length, o);
        if (b == null) throw new IllegalArgumentException("Image data cannot be decoded");
        return new Image(b);
    }

    public static Image createImage(int width, int height) {
        Bitmap b = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        b.eraseColor(0xFFFFFFFF);
        return new Image(b);
    }

    public int getWidth() { return bitmap.getWidth(); }
    public int getHeight() { return bitmap.getHeight(); }
    public boolean isMutable() { return bitmap.isMutable(); }
    public Bitmap getBitmap() { return bitmap; }
    public Graphics getGraphics() { return new Graphics(bitmap); }
    public void getRGB(int[] rgb, int offset, int scanlength, int x, int y, int width, int height) {
        bitmap.getPixels(rgb, offset, scanlength, x, y, width, height);
    }
}
