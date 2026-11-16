package port.platform;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/** Desktop (test harness) implementation: always the original draw calls, as in old mode. */
public final class Widescreen {
    private Widescreen() {}
    public static void drawSplash(Graphics g, Image splash) { g.drawImage(splash, 0, 0, 20); }
    public static void drawMenuBackdrop(Graphics g, Image art, int screenHeight) { g.drawImage(art, 0, screenHeight, 36); }
}
