package port.platform;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * The two full-screen pictures of the game were drawn for a 128-pixel-wide handset and anchored to
 * a corner. On the wide virtual screen of the modern mode they are laid out to cover it; in old mode
 * the original draw calls are issued unchanged.
 */
public final class Widescreen {
    private Widescreen() {}

    private static Image blurSource;
    private static Image blurred;

    /** Title art (128x160). Original: top-left corner on a black screen. */
    public static void drawSplash(Graphics g, Image splash) {
        if (!Config.widescreen) {
            g.drawImage(splash, 0, 0, Graphics.TOP | Graphics.LEFT);
            return;
        }
        int sw = Config.screenWidth, sh = Config.screenHeight;
        int iw = splash.getWidth(), ih = splash.getHeight();
        // backdrop: a heavily blurred copy of the art covering the whole screen
        // (shrinking to a few pixels and stretching back smoothly is the blur)
        final int bw = 16, bh = 20;
        if (blurSource != splash) {
            blurred = Image.createImage(bw, bh);
            blurred.getGraphics().drawScaled(splash, 0, 0, iw, ih, 0, 0, bw, bh, true);
            blurSource = splash;
        }
        int band = Math.max(1, Math.min(bh, Math.round(bw * (sh / (float) sw))));
        g.drawScaled(blurred, 0, (bh - band) / 2, bw, band, 0, 0, sw, sh, true);
        // the art itself: as tall as the screen, centred
        int dw = Math.round(iw * (sh / (float) ih));
        g.drawScaled(splash, 0, 0, iw, ih, (sw - dw) / 2, 0, dw, sh, true);
    }

    /** Ice ridge behind the menus (128x68). Original: once, in the bottom-left corner. */
    public static void drawMenuBackdrop(Graphics g, Image art, int screenHeight) {
        if (!Config.widescreen) {
            g.drawImage(art, 0, screenHeight, Graphics.BOTTOM | Graphics.LEFT);
            return;
        }
        // repeated across the whole width, every other copy mirrored so the copies join seamlessly
        int w = art.getWidth(), h = art.getHeight();
        boolean mirrored = false;
        for (int x = 0; x < Config.screenWidth; x += w) {
            g.drawRegion(art, 0, 0, w, h, mirrored ? 2 /* TRANS_MIRROR */ : 0, x, screenHeight, Graphics.BOTTOM | Graphics.LEFT);
            mirrored = !mirrored;
        }
    }
}
