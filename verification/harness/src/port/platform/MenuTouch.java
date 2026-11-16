package port.platform;

/** Desktop (test harness) implementation: nothing to record, there is no touch. */
public final class MenuTouch {
    private MenuTouch() {}
    public static void clear() {}
    public static void beginList(int itemCount, int selectedItem, int visibleTop, int visibleBottom) {}
    public static void item(int index, int top, int bottom) {}
}
