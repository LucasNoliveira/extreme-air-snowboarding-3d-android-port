package port.platform;

/** Tunables of the port. Nothing here touches game logic. */
public final class Config {
    private Config() {}

    /** Virtual screen of the original handset build; used as-is in old mode. */
    public static final int BASE_WIDTH = 176;
    public static final int BASE_HEIGHT = 220;

    /**
     * Virtual screen the game draws on. Set once by the host before the MIDlet is created (the game
     * reads its screen size a single time at start-up); the picture is then scaled to the device.
     */
    public static int screenWidth = BASE_WIDTH;
    public static int screenHeight = BASE_HEIGHT;

    /**
     * True when the virtual screen was widened to fill a landscape device. The 3D projection then
     * keeps the vertical field of view of the original 176x220 screen and shows more at the sides,
     * instead of cropping top and bottom.
     */
    public static boolean widescreen;

    /**
     * Minimum time per frame. The game integrates positions with per-frame integer truncation, so its
     * speed feel depends on frame rate; 40 ms is the nominal frame time the game itself assumes.
     */
    public static final int TARGET_FRAME_MS = 40;

    /** Fully qualified name of the MIDlet class. */
    public static final String MIDLET_CLASS = "com.digitalchocolate.eas3d.ExtremeAirSnowboarding3D";

    /** Folder inside assets/ that holds the original resource files of the JAR. */
    public static final String RESOURCE_DIR = "game/";

    /** Smooth (bilinear) scaling of the virtual screen; false keeps hard pixels. */
    public static final boolean SMOOTH_SCALING = false;
}
