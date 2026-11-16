package com.digitalchocolate.eas3d;

import port.platform.PortSettings;
import port.platform.ResourceLoader;
import java.io.DataInputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class MenuState
implements GameState {
    private static final String f_i_0 = new String("m");
    /** port: list index of the "Old mode" item on the current page, or -1 */
    private static int portItem = -1;
    private static int[] f_i_1;
    private static int[][] f_i_2;
    private static String[] f_i_3;
    private static int[] f_i_4;
    private static int f_i_5;
    private static int f_i_6;
    private static int f_i_7;
    private static int pageType;
    private static DataInputStream menuData;
    private static boolean f_i_10;
    private static boolean pendingSelect;
    private static boolean pendingBack;
    private static int pendingScroll;
    private static Screen screen;
    private static Command[] softKeys;
    private static boolean f_i_16;
    private static int f_i_17;

    public MenuState(Screen targetScreen) {
        int n;
        screen = targetScreen;
        menuData = new DataInputStream(ResourceLoader.open(f_i_0));
        f_i_1 = new int[10];
        int n2 = MenuState.readMenuData(2);
        MenuState.readMenuData(-n2 * 2);
        MenuState.f_i_1[0] = n = MenuState.readMenuData(4);
        targetScreen.setSoftKeyColor(n);
        int n3 = 1;
        while (n3 < 10) {
            MenuState.f_i_1[n3] = MenuState.readMenuData(4);
            ++n3;
        }
        Settings.menuSelectionPerPage = new int[n2];
        this.openPage(1);
    }

    public int[] getPalette() {
        return f_i_1;
    }

    public void setExternalPage(int n, int n2) {
        pageType = n;
        f_i_5 = n2;
        Settings.menuSelection = 0;
    }

    public void openPage(int n) {
        int n2;
        menuData = new DataInputStream(ResourceLoader.open(f_i_0));
        int n3 = 2 * n - 1;
        MenuState.readMenuData(-n3);
        int n4 = MenuState.readMenuData(3);
        MenuState.readMenuData(-n4);
        pageType = MenuState.readMenuData(2);
        if (pageType == 6) {
            n2 = MenuState.readMenuData(2);
            int n5 = Settings.getPersistent(n2);
            MenuState.readMenuData(-n5);
            int n6 = MenuState.readMenuData(2);
            this.openPage(n6);
        } else {
            f_i_6 = MenuState.readMenuData(2);
            f_i_7 = MenuState.readMenuData(2);
            switch (pageType) {
                case 4: {
                    f_i_17 = 2;
                    break;
                }
                case 5: {
                    f_i_17 = 3;
                    break;
                }
                case 3: {
                    f_i_17 = 1;
                    break;
                }
                default: {
                    f_i_17 = 0;
                    f_i_10 = true;
                }
            }
            if (Settings.getAppState() != f_i_17) {
                f_i_16 = true;
            }
            Settings.menuPage = n;
        }
        if (softKeys != null) {
            n2 = 0;
            while (n2 < softKeys.length) {
                if (softKeys[n2] != null) {
                    screen.removeSoftKey(softKeys[n2]);
                }
                ++n2;
            }
        }
        softKeys = null;
    }

    private void buildPage() {
        portItem = -1;
        int n = MenuState.readMenuData(2);
        int n2 = MenuState.readMenuData(3);
        f_i_2 = new int[1][8];
        if (pageType == 2) {
            Ui.openTextBox(14, 14, 100, 100, 255, n, -1);
            Ui.setText(Resources.getString(n2));
        } else {
            int n3;
            int n4;
            int n5;
            Image image = Resources.loadImage(MenuState.readMenuData(3), "r");
            int n6 = MenuState.readMenuData(2);
            softKeys = new Command[n6];
            int n7 = 0;
            while (n7 < n6) {
                MenuState.softKeys[n7] = new Command(Resources.getString(MenuState.readMenuData(3)), MenuState.readMenuData(2), 1);
                ++n7;
            }
            if (pageType == 1) {
                n5 = MenuState.readMenuData(3);
                MenuState.f_i_2[0][7] = 0;
                MenuState.f_i_2[0][1] = f_i_6;
                MenuState.f_i_2[0][2] = MenuState.readMenuData(2);
                MenuState.f_i_2[0][5] = n4 = MenuState.readMenuData(2);
                f_i_4 = new int[n4 * 2];
                n3 = 0;
                while (n3 < n4) {
                    MenuState.f_i_4[n3] = MenuState.readMenuData(2);
                    ++n3;
                }
                Ui.openTextPage(image, n2, n, 0, 0, -1, -1);
                Ui.setText(Resources.getString(n5));
            } else {
                f_i_5 = 0;
                if (Settings.menuPage == 2) {
                    String[] stringArray = Resources.languageNames();
                    Ui.openList(stringArray.length, image, n2, n, 0, 0, -1, -1);
                    n4 = 0;
                    while (n4 < stringArray.length) {
                        Ui.setListItem(n4, null, stringArray[n4], 0);
                        ++f_i_5;
                        ++n4;
                    }
                    Settings.menuSelection = Settings.getPersistent(14);
                } else {
                    n5 = MenuState.readMenuData(2);
                    Ui.openList(n5 + PortSettings.extraItems(), image, n2, n, 0, 0, -1, -1);
                    f_i_2 = new int[n5 + PortSettings.extraItems()][8];
                    f_i_3 = new String[MenuState.readMenuData(2)];
                    f_i_4 = new int[MenuState.readMenuData(2) * 2];
                    n4 = 0;
                    n3 = 0;
                    int n8 = 0;
                    while (n8 < n5) {
                        int n9 = MenuState.readMenuData(2);
                        int n10 = MenuState.readMenuData(2);
                        if (n10 != 0) {
                            n10 = Settings.getFlag(n9);
                        }
                        MenuState.f_i_2[MenuState.f_i_5][7] = n10;
                        if (n10 != 1) {
                            int n11;
                            int n12;
                            int n13;
                            MenuState.f_i_2[MenuState.f_i_5][0] = n9;
                            String string = Resources.getString(MenuState.readMenuData(3));
                            Image image2 = Resources.loadImage(MenuState.readMenuData(3), "r");
                            MenuState.f_i_2[MenuState.f_i_5][1] = MenuState.readMenuData(2);
                            MenuState.f_i_2[MenuState.f_i_5][2] = MenuState.readMenuData(2);
                            MenuState.f_i_2[MenuState.f_i_5][3] = n13 = MenuState.readMenuData(2);
                            MenuState.f_i_2[MenuState.f_i_5][4] = n4;
                            if (n13 > 0) {
                                n12 = n4 + Settings.getPersistent(n9);
                                n11 = 0;
                                while (n11 < n13) {
                                    MenuState.f_i_3[n4] = string + " " + Resources.getString(MenuState.readMenuData(3));
                                    ++n4;
                                    ++n11;
                                }
                                string = f_i_3[n12];
                            }
                            MenuState.f_i_2[MenuState.f_i_5][5] = n12 = MenuState.readMenuData(2);
                            MenuState.f_i_2[MenuState.f_i_5][6] = n3;
                            if (n12 > 0) {
                                n11 = 0;
                                while (n11 < n12) {
                                    MenuState.f_i_4[n3] = MenuState.readMenuData(2);
                                    ++n3;
                                    ++n11;
                                }
                            }
                            Ui.setListItem(f_i_5, image2, string, n10);
                            ++f_i_5;
                            if (n13 > 0 && portItem == -1 && PortSettings.extraItems() > 0) {
                                // port: the control-scheme switch goes right below the game's own on/off setting
                                portItem = f_i_5;
                                Ui.setListItem(f_i_5, null, PortSettings.oldModeLabel(), 0);
                                ++f_i_5;
                            }
                        } else {
                            MenuState.readMenuData(-6);
                            int n14 = MenuState.readMenuData(2);
                            MenuState.readMenuData(-n14 * 2);
                            int n15 = MenuState.readMenuData(2);
                            MenuState.readMenuData(-n15);
                        }
                        ++n8;
                    }
                }
            }
            Settings.menuSelection = Settings.menuSelectionPerPage[Settings.menuPage - 1];
            n5 = 0;
            while (n5 < n6) {
                screen.addSoftKey(softKeys[n5], null);
                ++n5;
            }
            Ui.scroll(0);
        }
    }

    private void runItemActions(int n) {
        int n2 = 7;
        while (n2 >= 0) {
            int n3 = 1;
            int n4 = 0;
            while (n4 < n2) {
                n3 <<= 1;
                ++n4;
            }
            if (n >= n3) {
                switch (n2) {
                    case 0: {
                        int n5 = f_i_2[Settings.menuSelection][1];
                        Settings.menuSelectionPerPage[n5 - 1] = 0;
                        this.openPage(n5);
                        break;
                    }
                    case 1: {
                        f_i_17 = 4;
                        f_i_16 = true;
                        break;
                    }
                    case 2: {
                        int n6 = (Settings.getPersistent(f_i_2[Settings.menuSelection][0]) + 1) % f_i_2[Settings.menuSelection][3];
                        Settings.setPersistent(f_i_2[Settings.menuSelection][0], n6);
                        Ui.setListItem(Settings.menuSelection, null, f_i_3[f_i_2[Settings.menuSelection][4] + n6], 0);
                        Ui.scroll(0);
                        break;
                    }
                    case 5: {
                        int n7 = f_i_2[Settings.menuSelection][5];
                        int n8 = f_i_2[Settings.menuSelection][6];
                        int n9 = 0;
                        while (n9 < n7) {
                            Settings.setPersistent(f_i_4[n8 + n9], f_i_4[n8 + n9 + 1]);
                            n9 += 2;
                        }
                        break;
                    }
                }
                n -= n3;
            }
            --n2;
        }
    }

    public void leaveSubState(int n) {
        Settings.setAppState(0);
        switch (n) {
            case 1: {
                this.openPage(f_i_6);
                break;
            }
            case 2: {
                this.openPage(f_i_7);
                break;
            }
        }
    }

    public void applyPendingStateChange() {
        if (f_i_16) {
            Settings.setAppState(f_i_17);
            f_i_16 = false;
        }
    }

    public void onEnter() {
    }

    public void update(int n, int n2) {
        if (f_i_10) {
            this.buildPage();
            f_i_10 = false;
        }
        if (pendingScroll != 0) {
            if (pageType == 0) {
                if (Settings.menuSelection + pendingScroll >= 0 && Settings.menuSelection + pendingScroll < f_i_5) {
                    Settings.menuSelection += pendingScroll;
                    Ui.scroll(pendingScroll);
                    Settings.menuSelectionPerPage[Settings.menuPage - 1] = Settings.menuSelection;
                }
            } else if (pageType == 2 && pendingScroll == 1 && Ui.isAtEnd()) {
                Ui.close();
                this.openPage(f_i_7);
            } else {
                Ui.scroll(pendingScroll);
            }
            pendingScroll = 0;
        }
        if (pendingSelect) {
            pendingSelect = false;
            if (pageType == 2) {
                Ui.close();
                this.openPage(f_i_7);
            } else if (Settings.menuPage == 2) {
                Resources.setLanguage(Settings.menuSelection);
                Ui.close();
                this.openPage(f_i_6);
            } else if (Settings.menuSelection == portItem) {
                PortSettings.toggleOldMode();
            } else if (f_i_2[Settings.menuSelection][7] == 0) {
                this.runItemActions(f_i_2[Settings.menuSelection][2]);
            }
        }
        if (pendingBack) {
            this.openPage(f_i_7);
            pendingBack = false;
        }
    }

    public void paint(Graphics graphics, boolean bl) {
        Ui.paint(graphics);
    }

    public void keyPressed(int n, int n2) {
        if (n == 50 || n2 == 1) {
            pendingScroll = -1;
        } else if (n == 56 || n2 == 6) {
            pendingScroll = 1;
        } else if (n == 53 || n2 == 8) {
            pendingSelect = true;
        }
    }

    public void keyRepeated(int n, int n2) {
    }

    public void keyReleased(int n, int n2) {
    }

    public void commandAction(Command command) {
        switch (command.getCommandType()) {
            case 4: {
                pendingSelect = true;
                break;
            }
            case 2: 
            case 3: {
                if (pageType != 0 && pageType != 1) break;
                pendingBack = true;
                break;
            }
            case 7: {
                this.runItemActions(2);
                break;
            }
        }
    }

    private static int readMenuData(int n) {
        int n2 = 0;
        try {
            switch (n) {
                case 1: {
                    n2 = menuData.readByte();
                    break;
                }
                case 3: {
                    n2 = menuData.readShort();
                    break;
                }
                case 2: {
                    n2 = menuData.readUnsignedByte();
                    break;
                }
                case 4: {
                    n2 = menuData.readInt();
                    break;
                }
                default: {
                    menuData.skipBytes(-n);
                    break;
                }
            }
        }
        catch (Exception exception) {}
        return n2;
    }

    static {
        f_i_10 = false;
        pendingSelect = false;
        pendingBack = false;
    }
}

