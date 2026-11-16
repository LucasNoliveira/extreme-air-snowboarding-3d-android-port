package port.platform;

/** Desktop (test harness) implementation: always the original key numbers, as in old mode. */
public final class KeyNames {
    private KeyNames() {}
    public static void setModern(boolean on) {}
    public static String of(String key) { return key; }
}
