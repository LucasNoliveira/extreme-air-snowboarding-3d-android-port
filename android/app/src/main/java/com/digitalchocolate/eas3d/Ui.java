package com.digitalchocolate.eas3d;

import port.platform.MenuTouch;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Ui {
    private static int mode = -1;
    private static Image f_q_1 = null;
    private static String[] f_q_2 = null;
    private static int[] palette = null;
    public static boolean f_q_4 = false;
    public static int f_q_5;
    public static int f_q_6;
    public static int f_q_7;
    public static int f_q_8;
    public static int f_q_9;
    public static int f_q_10;
    public static int f_q_11;
    public static String f_q_12;
    private static int f_q_13;
    private static boolean f_q_14;
    private static int textPage;
    private static int f_q_16;
    private static Image f_q_17;
    private static boolean atLastPage;
    private static int itemCount;
    private static int selectedItem;
    private static long f_q_21;
    private static Image[] itemIcons;
    private static String[][] itemLines;
    private static int[] itemStates;
    private static int f_q_25;
    private static int f_q_26;
    private static String[][] textPages;
    private static int f_q_28;
    private static int boxX;
    private static int boxY;
    private static int boxWidth;
    private static int boxHeight;
    private static int f_q_33;
    private static int f_q_34;
    private static Font titleFont;
    private static Font textFont;
    private static boolean f_q_37;

    public static void init(int[] nArray) {
        titleFont = Font.getFont((int)32, (int)1, (int)0);
        textFont = Font.getFont((int)32, (int)0, (int)8);
        palette = nArray;
        f_q_17 = Resources.loadImage(1, "r");
        Settings.backgroundNeedsRepaint = true;
    }

    public static void paint(Graphics graphics) {
        switch (mode) {
            case 1: {
                Ui.paintList(graphics);
                break;
            }
            case 2: {
                Ui.paintTextPage(graphics);
                break;
            }
            case 3: {
                Ui.paintTextBox(graphics);
                break;
            }
            case 0: {
                break;
            }
        }
        Settings.uiNeedsRepaint = false;
    }

    public static void openList(int n, Image image, int n2, int n3, int n4, int n5, int n6, int n7) {
        itemCount = 0;
        Ui.reset();
        itemIcons = new Image[n];
        itemLines = new String[n][];
        itemStates = new int[n];
        boxX = n4;
        boxY = n5;
        boxWidth = n6;
        if (boxWidth == -1) {
            boxWidth = GameMIDlet.screenWidth;
        }
        boxWidth = Math.min(boxWidth, GameMIDlet.screenWidth - boxX);
        boxHeight = n7;
        if (boxHeight == -1) {
            boxHeight = GameMIDlet.screenHeight;
        }
        mode = 1;
        f_q_13 = n3;
        Ui.m_q_13(image, n2);
        f_q_21 = 0L;
        Settings.backgroundNeedsRepaint = true;
    }

    public static void openTextPage(Image image, int n, int n2, int n3, int n4, int n5, int n6) {
        Ui.reset();
        mode = 2;
        Ui.m_q_13(image, n);
        int n7 = 20;
        if (f_q_37) {
            n7 = Math.max(n7, f_q_1.getHeight());
        }
        n7 = Math.max(n7, n4);
        if (n6 == -1) {
            n6 = GameMIDlet.screenHeight;
        }
        if (n5 == -1) {
            n5 = GameMIDlet.screenWidth;
        }
        int n8 = GameMIDlet.screenHeight - n7 - 14;
        n8 = Math.min(n8, n6);
        Ui.m_q_3(n3, n7, n5, n8, 255, n2);
        Settings.backgroundNeedsRepaint = true;
    }

    public static void openTextBox(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        Ui.reset();
        mode = 3;
        Ui.m_q_3(n, n2, n3, n4, n5, n6);
        f_q_34 = n7;
        Settings.backgroundNeedsRepaint = true;
        if (Settings.appState == 1) {
            f_q_5 = n;
            f_q_6 = n2;
            f_q_7 = n3;
            f_q_8 = n4;
            f_q_9 = n5;
            f_q_10 = n6;
            f_q_11 = n7;
            f_q_4 = true;
        }
    }

    public static void close() {
        Ui.reset();
        Settings.backgroundNeedsRepaint = true;
    }

    public static void setListItem(int n, Image image, String string, int n2) {
        if (mode == 1) {
            if (image != null) {
                f_q_25 = Math.max(f_q_25, image.getHeight());
                f_q_26 = Math.max(f_q_26, image.getWidth());
            }
            if (n + 1 > itemCount) {
                ++itemCount;
            }
            Ui.itemIcons[n] = image;
            Ui.itemLines[n] = Ui.wrapText(string, boxWidth - 10 - f_q_26, textFont);
            Ui.itemStates[n] = n2;
        }
    }

    public static void setText(String string) {
        int n = boxHeight - 16 - 10;
        int n2 = n / textFont.getHeight();
        textPages = Ui.wrapTextPages(string, n2, f_q_28, textFont);
        int n3 = 0;
        int n4 = 0;
        while (n4 < textPages.length) {
            if (textPages[n4].length > n3) {
                n3 = textPages[n4].length;
            }
            ++n4;
        }
        f_q_16 = n3;
        int n5 = n3 * textFont.getHeight() + 16 + 10;
        if (textPages.length > 1) {
            f_q_14 = true;
            textPage = 0;
        } else {
            atLastPage = true;
        }
        Settings.backgroundNeedsRepaint = true;
        if (Settings.appState == 1) {
            f_q_12 = string;
        }
    }

    public static void scroll(int n) {
        if (f_q_14) {
            textPage += n;
            textPage = Math.max(0, textPage);
            atLastPage = (textPage = Math.min(textPages.length - 1, textPage)) == textPages.length - 1;
        }
        Settings.backgroundNeedsRepaint = true;
        selectedItem = Settings.menuSelection;
    }

    public static boolean isAtEnd() {
        return atLastPage;
    }

    private static void m_q_13(Image image, int n) {
        f_q_1 = image;
        f_q_37 = false;
        if (n == -2) {
            int n2 = GameMIDlet.screenWidth - 18 - 10 - 0;
            f_q_2 = new String[]{""};
            f_q_37 = true;
        } else if (n != -1) {
            int n3 = GameMIDlet.screenWidth - 18 - 10 - 0;
            f_q_2 = Ui.wrapText(Resources.getString(n), n3, titleFont);
        }
        Settings.backgroundNeedsRepaint = true;
    }

    private static void m_q_3(int n, int n2, int n3, int n4, int n5, int n6) {
        boxX = n;
        boxY = n2;
        boxWidth = n3;
        boxHeight = n4;
        f_q_33 = n5;
        f_q_13 = n6;
        boxWidth = Math.min(boxWidth, GameMIDlet.screenWidth - boxX);
        f_q_28 = boxWidth - 10 - 0;
    }

    private static void reset() {
        MenuTouch.clear();
        mode = 0;
        f_q_1 = null;
        f_q_2 = null;
        atLastPage = false;
        textPage = 0;
        itemCount = 0;
        selectedItem = 0;
        itemIcons = null;
        itemLines = null;
        itemStates = null;
        f_q_25 = 0;
        f_q_26 = 0;
        textPages = null;
        f_q_28 = -1;
        boxX = -1;
        boxY = -1;
        boxWidth = -1;
        boxHeight = -1;
        f_q_33 = -1;
        f_q_34 = -1;
        f_q_14 = false;
        if (Settings.appState == 1) {
            f_q_4 = false;
        }
    }

    private static void paintList(Graphics graphics) {
        Ui.paintBackground(graphics);
        if (Settings.uiNeedsRepaint) {
            int n;
            int n2 = Math.max(textFont.getHeight(), f_q_25 + 2);
            graphics.setFont(textFont);
            int n3 = boxX + 10 + f_q_26;
            int n4 = boxX + 5;
            if (f_q_13 == 1) {
                n3 = boxX + (boxWidth >> 1);
            }
            boxY = Math.max(boxY, 20);
            if (f_q_37) {
                boxY = Math.max(boxY, f_q_1.getHeight());
            }
            int n5 = boxY + 8 + 5;
            boxHeight = Math.min(GameMIDlet.screenHeight - (boxY + 14), boxHeight);
            int n6 = (boxHeight - 13 + 2) / (n2 + 2);
            int n7 = n6 - 1 >> 1;
            int n8 = n5;
            int n9 = boxHeight - 16 - 5;
            int n10 = n2 - f_q_25 >> 1;
            int n11 = n2 - textFont.getHeight() >> 1;
            int n12 = n2;
            int n13 = 0;
            int n14 = 0;
            int n15 = 0;
            int n16 = 0;
            while (n16 < itemCount) {
                String[] stringArray = itemLines[n16];
                if (n16 == selectedItem) {
                    n12 = n13;
                }
                if (n16 < selectedItem) {
                    n15 += stringArray.length;
                }
                n14 = n2 + textFont.getHeight() * (stringArray.length - 1);
                n13 += n14;
                ++n16;
            }
            int n17 = n12 - n7 * n2;
            boolean bl = false;
            boolean bl2 = false;
            n17 = Math.min(n17, n13 - n6 * n2);
            n17 = Math.max(0, n17);
            n8 -= n17;
            int n18 = 0;
            MenuTouch.beginList(itemCount, selectedItem, n5, n5 + n9);      // port: where each item is, for touch
            while (n18 < itemCount) {
                int portTop = n8;
                String[] stringArray = itemLines[n18];
                if (n18 == selectedItem) {
                    graphics.setColor(palette[7]);
                    if (GameMIDlet.getInstance().startupPhase == 1) {
                        graphics.setColor(0);
                        graphics.fillRect(5, n8, GameMIDlet.screenWidth - 10, n2 + textFont.getHeight() * (stringArray.length - 1));
                    } else {
                        graphics.drawRect(5, n8, GameMIDlet.screenWidth - 10, n2 + textFont.getHeight() * (stringArray.length - 1));
                    }
                }
                if (itemStates[n18] == 2) {
                    graphics.setColor(palette[6]);
                } else {
                    graphics.setColor(palette[3]);
                    if (GameMIDlet.getInstance().startupPhase == 1) {
                        graphics.setColor(0);
                    }
                    if (n18 == selectedItem) {
                        graphics.setColor(palette[8]);
                        if (GameMIDlet.getInstance().startupPhase == 1) {
                            graphics.setColor(0xFFFFFF);
                        }
                    }
                }
                n = 17;
                if (f_q_13 == 0) {
                    n = 20;
                }
                int n19 = 0;
                while (n19 < stringArray.length) {
                    if (n8 >= n5 && n8 + n2 <= n5 + n9) {
                        if (itemIcons[n18] != null && n19 == 0) {
                            int n20 = 0;
                            if (f_q_13 == 1) {
                                int n21 = 0;
                                int n22 = 0;
                                while (n22 < stringArray.length) {
                                    n21 = Math.max(n21, textFont.stringWidth(stringArray[n22]));
                                    ++n22;
                                }
                                n20 = n3 - (f_q_26 + 5 + (n21 >> 1));
                            }
                            graphics.drawImage(itemIcons[n18], n4 + n20, n8 + n10, 20);
                        }
                        graphics.drawString(stringArray[n19], n3, n8 + n11, n);
                    } else if (n18 < selectedItem) {
                        bl = true;
                    } else {
                        bl2 = true;
                    }
                    if (n19 < stringArray.length - 1) {
                        n8 += textFont.getHeight();
                    }
                    ++n19;
                }
                n8 += n2;
                MenuTouch.item(n18, portTop, n8);
                ++n18;
            }
            if (bl) {
                int n23 = boxX + boxWidth / 2 - 4;
                n = boxY + 5;
                Ui.paintArrowUp(graphics, n23, n, true);
            }
            if (bl2) {
                int n24 = boxX + boxWidth / 2 - 4;
                n = boxY + boxHeight - 8 - 5;
                Ui.paintArrowDown(graphics, n24, n, false);
            }
        }
    }

    private static void paintTextPage(Graphics graphics) {
        Ui.paintBackground(graphics);
        if (Settings.uiNeedsRepaint) {
            Ui.paintTextLines(graphics, false);
        }
    }

    private static void paintTextBox(Graphics graphics) {
        if (Settings.uiNeedsRepaint) {
            int n = boxX + boxWidth;
            int n2 = boxY + boxHeight;
            graphics.setClip(boxX, boxY, n, n2);
            if (f_q_33 != 0) {
                graphics.setColor(palette[5]);
                graphics.fillRect(boxX, boxY, boxWidth, boxHeight);
                graphics.setColor(palette[9]);
                graphics.drawLine(boxX, boxY, n, boxY);
                graphics.drawLine(n, boxY, n, n2);
                graphics.drawLine(boxX, n2, n, n2);
                graphics.drawLine(boxX, boxY, boxX, n2);
            }
            Ui.paintTextLines(graphics, true);
        }
    }

    private static void paintBackground(Graphics graphics) {
        if (GameMIDlet.getInstance().startupPhase == 2 || GameMIDlet.getInstance().startupPhase == 1) {
            if (Settings.uiNeedsRepaint) {
                graphics.setColor(0xFFFFFF);
                graphics.fillRect(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
                if (GameMIDlet.getInstance().startupPhase == 2) {
                    f_q_34 = 0;
                    int n = (GameMIDlet.screenHeight - 14 >> 1) - (textFont.getHeight() * textPages.length >> 1);
                    graphics.drawImage(f_q_1, GameMIDlet.screenWidth >> 1, n, 3);
                    boxY = n + (f_q_1.getHeight() >> 1);
                }
            }
        } else {
            int n;
            int n2 = n = 20 - titleFont.getHeight() >> 1;
            int n3 = 0;
            if (f_q_1 != null) {
                if (f_q_37) {
                    graphics.drawImage(f_q_1, GameMIDlet.screenWidth / 2 - f_q_1.getWidth() / 2, 1, 20);
                } else {
                    graphics.drawImage(f_q_1, 1, 1, 20);
                }
                n2 = 20;
            }
            if (f_q_2 != null) {
                graphics.setColor(palette[0]);
                graphics.setFont(titleFont);
                if (f_q_2.length > 1) {
                    if (f_q_21 == 0L) {
                        f_q_21 = System.currentTimeMillis();
                    }
                    long l = System.currentTimeMillis();
                    int n4 = (int)(l - f_q_21);
                    int n5 = n4 % (1500 * f_q_2.length + 500);
                    int n6 = n5 / 1500;
                    int n7 = n5 % 1500;
                    if (n6 < f_q_2.length) {
                        n7 -= 1000;
                    } else {
                        n6 = -1;
                    }
                    int n8 = GameMIDlet.screenWidth - 21;
                    int n9 = 20;
                    int n10 = graphics.getClipX();
                    int n11 = graphics.getClipY();
                    int n12 = graphics.getClipWidth();
                    int n13 = graphics.getClipHeight();
                    graphics.setClip(n2, n3, n8, n9);
                    String string = null;
                    if (n6 >= 0) {
                        string = f_q_2[n6];
                    }
                    if (n7 < 0) {
                        if (string != null) {
                            graphics.drawString(string, n2, n3 + n, 20);
                        }
                    } else {
                        String string2 = null;
                        if (n6 + 1 < f_q_2.length) {
                            string2 = f_q_2[n6 + 1];
                        }
                        int n14 = n9 * n7 / 500;
                        if (string != null) {
                            graphics.drawString(string, n2, n3 + n - n14, 20);
                        }
                        if (string2 != null) {
                            graphics.drawString(string2, n2, n3 + n + n9 - n14, 20);
                        }
                        Settings.backgroundNeedsRepaint = true;
                        Settings.uiNeedsRepaint = true;
                    }
                    graphics.setClip(n10, n11, n12, n13);
                } else {
                    graphics.drawString(f_q_2[0], n2, n3 + n, 20);
                }
            }
            if (Settings.uiNeedsRepaint) {
                // empty if block
            }
        }
    }

    private static void paintTextLines(Graphics graphics, boolean bl) {
        int n;
        int n2;
        int n3 = boxX;
        int n4 = boxX + boxWidth;
        int n5 = boxX + boxWidth / 2;
        int n6 = boxY;
        int n7 = boxY + boxHeight;
        int n8 = n6 + 5;
        int n9 = textFont.getHeight();
        int n10 = n3 + 5;
        int n11 = n7 - n9;
        if (f_q_34 == -1) {
            graphics.setColor(palette[3]);
        } else {
            graphics.setColor(f_q_34);
        }
        graphics.setFont(textFont);
        if (f_q_14 && textPage > 0) {
            n2 = n5 - 4;
            n = n6 + 2;
            Ui.paintArrowUp(graphics, n2, n, false);
        }
        n8 += 8;
        n11 -= 8;
        graphics.setClip(n3, n6, n4, n7);
        n2 = 0;
        while (n2 < textPages[textPage].length) {
            if (f_q_13 == 1) {
                graphics.drawString(textPages[textPage][n2], n5, n8, 17);
            } else {
                graphics.drawString(textPages[textPage][n2], n10, n8, 20);
            }
            ++n2;
            n8 += n9;
        }
        if (atLastPage) {
            if (bl) {
                n = n5 - 4;
                int n12 = n7 - 8 - 1;
                Ui.paintArrowDown(graphics, n, n12, true);
            }
        } else if (f_q_14) {
            n = n5 - 4;
            int n13 = n7 - 8 - 1;
            Ui.paintArrowDown(graphics, n, n13, false);
        }
        graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
    }

    public static void paintArrowUp(Graphics graphics, int n, int n2, boolean bl) {
        graphics.setClip(n, n2, 8, 8);
        graphics.drawImage(f_q_17, n, n2, 20);
        if (bl) {
            graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
        }
    }

    public static void paintArrowDown(Graphics graphics, int n, int n2, boolean bl) {
        if (bl) {
            int n3 = n2 - 16;
            graphics.setClip(n, n2, 8, 8);
            graphics.drawImage(f_q_17, n, n3, 20);
        } else {
            graphics.setClip(n, n2, 8, 8);
            graphics.drawImage(f_q_17, n, n2 - 8, 20);
        }
        graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
    }

    public static String[] wrapText(String string, int n, Font font) {
        return Ui.wrapTextPages(string, -1, n, font)[0];
    }

    public static String[][] wrapTextPages(String string, int n, int n2, Font font) {
        int n3;
        int n4;
        int n5;
        int n6;
        int n7 = string.length();
        Vector vector = new Vector();
        Vector<String> vector2 = null;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        String string2 = null;
        int n11 = 0;
        int n12 = 0;
        int n13 = 0;
        int n14 = 0;
        do {
            boolean bl = false;
            n5 = 0;
            n6 = n7;
            n4 = 0;
            boolean bl2 = false;
            if (vector2 == null) {
                vector2 = n != -1 ? new Vector(n) : new Vector<String>();
                n9 = 0;
            }
            if (n13 <= n8 && (n13 = string.indexOf("\\n", n8)) == -1) {
                n13 = n7;
            }
            if (n14 <= n8 && (n14 = string.indexOf("\\p", n8)) == -1) {
                n14 = n7;
            }
            if (n14 < n13) {
                n11 = n8;
                n12 = n14;
                n6 = n14 + "\\p".length();
                bl = true;
                n5 = 1;
            } else if (n13 < n14) {
                n11 = n8;
                n12 = n13;
                n6 = n13 + "\\n".length();
                n5 = 1;
            } else {
                n11 = n8;
                n12 = n7;
                n6 = n7;
            }
            int n15 = string.indexOf(32, n11);
            if (n15 == -1) {
                n15 = n7;
            }
            n15 = Math.min(n15, n12);
            n3 = n10 + font.substringWidth(string, n8, n15 - n8);
            int n16 = -1;
            while (n3 < n2 && n15 != -1) {
                n16 = n15;
                if (n16 == n12) break;
                if ((n15 = string.indexOf(32, n15 + 1)) > n12 || n15 == -1) {
                    n15 = n12;
                }
                n3 = n10 + font.substringWidth(string, n8, n15 - n8);
            }
            if (n16 == -1) {
                bl2 = true;
            } else if (n16 < n12) {
                n12 = n16;
                n6 = n16 + 1;
                n5 = 1;
                bl = false;
            }
            n3 = n10 + font.substringWidth(string, n8, n12 - n8);
            string2 = string.substring(n8, n12);
            if (bl2) {
                n6 = n8;
                do {
                    String string3;
                    if (font.stringWidth(string3 = string.substring(n8, ++n6)) >= n2) {
                        --n6;
                        break;
                    }
                    string2 = string3;
                } while (n6 < n7);
                n5 = 1;
            }
            n10 = n3;
            if (n5 != 0) {
                vector2.addElement(string2);
                string2 = null;
                n10 = 0;
                if (n != -1 && ++n9 >= n) {
                    bl = true;
                }
            }
            if (bl) {
                vector.addElement(vector2);
                vector2 = null;
            }
            if (n4 != 0) {
                ++n6;
            }
            n8 = n6;
        } while (n8 < n7);
        if (vector2 != null) {
            if (string2 != null) {
                vector2.addElement(string2);
                string2 = null;
            }
            vector.addElement(vector2);
        }
        String[][] stringArray = new String[vector.size()][];
        n5 = 0;
        while (n5 < vector.size()) {
            Vector vector3 = (Vector)vector.elementAt(n5);
            n3 = vector3.size();
            stringArray[n5] = new String[n3];
            n4 = 0;
            while (n4 < n3) {
                stringArray[n5][n4] = (String)vector3.elementAt(n4);
                ++n4;
            }
            ++n5;
        }
        return stringArray;
    }

    static {
        f_q_13 = 0;
        f_q_14 = false;
        textPage = 0;
        f_q_16 = -1;
        f_q_17 = null;
        atLastPage = false;
        itemCount = 0;
        selectedItem = 0;
        itemIcons = null;
        itemLines = null;
        itemStates = null;
        f_q_25 = 0;
        f_q_26 = 0;
        textPages = null;
        f_q_28 = -1;
        boxX = -1;
        boxY = -1;
        boxWidth = -1;
        boxHeight = -1;
        f_q_33 = -1;
        f_q_34 = -1;
        titleFont = null;
        textFont = null;
        f_q_37 = false;
    }
}

