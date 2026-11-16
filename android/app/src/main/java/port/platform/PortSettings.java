package port.platform;

/**
 * Settings that belong to the port, shown inside the game's own settings menu.
 * Currently one: "Old mode" (handset screen and keypad) versus the modern full-screen controls.
 */
public final class PortSettings {
    private PortSettings() {}

    /** Implemented by the Android host. */
    public interface Host {
        boolean isOldMode();
        /** Stores the choice and restarts the game (the screen size is fixed at start-up). */
        void setOldMode(boolean on);
    }

    private static volatile Host host;

    public static void setHost(Host h) { host = h; }

    /** How many items the port adds to the game's settings list. */
    public static int extraItems() { return host != null ? 1 : 0; }

    /** Label in the style of the game's own toggles ("Sound On"). */
    public static String oldModeLabel() {
        Host h = host;
        return "Old mode " + (h != null && h.isOldMode() ? "On" : "Off");
    }

    /** Called by the menu (game thread) when the item is selected. */
    public static void toggleOldMode() {
        Host h = host;
        if (h != null) h.setOldMode(!h.isOldMode());
    }
}
