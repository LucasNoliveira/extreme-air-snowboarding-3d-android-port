package port.platform;

/**
 * Where the game last painted each item of its current menu list, in virtual-screen coordinates.
 * The game's list painter reports the rows; the touch layer uses them so a tap on an item selects
 * that item. Written on the game thread, read on the UI thread.
 */
public final class MenuTouch {
    private MenuTouch() {}

    private static int count, selected, clipTop, clipBottom;
    private static int[] tops = new int[16], bottoms = new int[16];

    /** No list on screen (text page, dialog, ride). */
    public static synchronized void clear() { count = 0; }

    public static synchronized void beginList(int itemCount, int selectedItem, int visibleTop, int visibleBottom) {
        if (itemCount > tops.length) { tops = new int[itemCount]; bottoms = new int[itemCount]; }
        count = itemCount;
        selected = selectedItem;
        clipTop = visibleTop;
        clipBottom = visibleBottom;
    }

    public static synchronized void item(int index, int top, int bottom) {
        if (index >= 0 && index < count) { tops[index] = top; bottoms[index] = bottom; }
    }

    /** True while a list is on screen. */
    public static synchronized boolean active() { return count > 0; }

    public static synchronized int selected() { return selected; }

    /** Index of the visible item at virtual row y, or -1. */
    public static synchronized int itemAt(int y) {
        if (y < clipTop || y >= clipBottom) return -1;
        for (int i = 0; i < count; i++) {
            if (y >= tops[i] && y < bottoms[i] && tops[i] >= clipTop && bottoms[i] <= clipBottom + 1) return i;
        }
        return -1;
    }
}
