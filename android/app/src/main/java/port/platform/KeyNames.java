package port.platform;

/**
 * Names of the controls as the game's own texts should mention them. The original texts carry
 * placeholders that the game fills with handset key numbers ("press 4 and 6"); with the modern
 * touch controls the same placeholders are filled with the labels of the on-screen buttons.
 */
public final class KeyNames {
    private KeyNames() {}

    /** false = old mode: texts show the original key numbers. */
    private static volatile boolean modern;

    public static void setModern(boolean on) { modern = on; }

    /** @param key the handset key the original text refers to ("4", "5", ...) */
    public static String of(String key) {
        if (!modern) return key;
        switch (key) {
            case "4": return "◀";
            case "6": return "▶";
            case "5": return "JUMP";
            case "1": return "NOSE";
            case "2": return "TAIL";
            case "3": return "INDY";
            case "7": return "FLIP";
            case "9": return "SPIN";
            default: return key;
        }
    }
}
