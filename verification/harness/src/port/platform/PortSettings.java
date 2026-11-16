package port.platform;

/** Desktop (test harness) implementation: no port items, so the menus are exactly the original ones. */
public final class PortSettings {
    private PortSettings() {}
    public static int extraItems() { return 0; }
    public static String oldModeLabel() { return ""; }
    public static void toggleOldMode() {}
}
