package port.platform;

/** Tunables of the port. Nothing here touches game logic. */
public final class Config {
    private Config() {}

    /** Virtual screen the game draws on (it is then scaled to the device). The game layout adapts to it. */
    public static final int SCREEN_WIDTH = 176;
    public static final int SCREEN_HEIGHT = 220;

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
