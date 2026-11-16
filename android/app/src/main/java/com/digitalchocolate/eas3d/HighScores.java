package com.digitalchocolate.eas3d;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

public class HighScores
implements HighScoreService,
CommandListener {
    private Display f_o_0;
    private String[][] names = null;
    private int[][] scores = null;
    private String f_o_3;
    private int f_o_4;
    private int f_o_5;
    private int f_o_6;
    private GameMIDlet f_o_7;
    private MenuState f_o_8;
    private int f_o_9;
    private int f_o_10;
    private int f_o_11;
    private boolean f_o_12;
    private Command[] f_o_13;
    private int f_o_14 = 0;
    private static Screen f_o_15;
    private static boolean f_o_16;
    private static boolean f_o_17;
    private static int[] f_o_18;
    private static Command f_o_19;
    private static Command f_o_20;
    private static Command f_o_21;

    public void init(GameMIDlet gameMIDlet, MenuState menuState, Screen screen) {
        block5: {
            f_o_15 = screen;
            this.f_o_7 = gameMIDlet;
            this.f_o_8 = menuState;
            this.f_o_0 = Display.getDisplay((MIDlet)gameMIDlet);
            f_o_18 = this.f_o_7.getHighScoreTableTitles();
            this.names = new String[9][f_o_18.length];
            this.scores = new int[9][f_o_18.length];
            try {
                DataInputStream dataInputStream = Settings.openRecordForRead("HoF", 1);
                if (dataInputStream != null) {
                    dataInputStream.close();
                    dataInputStream = null;
                    Settings.closeRecord();
                    this.load();
                    break block5;
                }
                Settings.closeRecord();
                this.f_o_3 = " ";
                int n = 0;
                int n2 = 0;
                while (n2 < f_o_18.length) {
                    int n3 = 0;
                    while (n3 < 8) {
                        this.names[n3][n2] = " ";
                        this.scores[n3][n2] = n;
                        ++n3;
                    }
                    ++n2;
                }
                this.save();
            }
            catch (Exception exception) {}
        }
    }

    private void save() {
        try {
            DataOutputStream dataOutputStream = Settings.openRecordForWrite("HoF", 1);
            dataOutputStream.writeUTF(this.f_o_3);
            int n = 0;
            while (n < f_o_18.length) {
                int n2 = 0;
                while (n2 < 8) {
                    dataOutputStream.writeUTF(this.names[n2][n]);
                    dataOutputStream.writeInt(this.scores[n2][n]);
                    ++n2;
                }
                ++n;
            }
            dataOutputStream.close();
            dataOutputStream = null;
            Settings.closeRecord();
        }
        catch (Exception exception) {}
    }

    public void showTables() {
        f_o_16 = false;
        this.f_o_9 = 5;
    }

    public int submitScore(int n, int n2) {
        f_o_16 = true;
        this.f_o_6 = 9;
        this.f_o_4 = n2;
        this.f_o_5 = n;
        if (this.f_o_4 > this.scores[7][n]) {
            this.insertScore(this.f_o_4, " ");
            this.f_o_9 = 4;
        } else {
            this.f_o_9 = 4;
        }
        return this.f_o_6;
    }

    public void dispose() {
    }

    private void buildScreen() {
        int n;
        if (this.f_o_13 != null) {
            n = 0;
            while (n < this.f_o_13.length) {
                f_o_15.removeSoftKey(this.f_o_13[n]);
                ++n;
            }
            this.f_o_13 = null;
        }
        if (this.f_o_9 == 5) {
            if (f_o_18.length != 1) {
                n = f_o_18.length;
                this.f_o_8.setExternalPage(0, n);
                Ui.openList(n, null, 124, 0, 0, 0, -1, -1);
                int n2 = 0;
                while (n2 < f_o_18.length) {
                    Ui.setListItem(n2, null, Resources.getString(f_o_18[n2]), 0);
                    ++n2;
                }
                this.f_o_11 = -2;
                f_o_19 = new Command(Resources.getString(70), 4, 1);
                f_o_20 = new Command(Resources.getString(71), 2, 1);
                this.f_o_13 = new Command[]{f_o_19, f_o_20};
            } else {
                this.f_o_5 = 0;
                this.f_o_9 = 2;
                this.buildScreen();
            }
        } else if (this.f_o_9 == 2) {
            this.f_o_11 = -2;
            this.f_o_8.setExternalPage(1, 1);
            Ui.openTextPage(null, f_o_18[this.f_o_5], 0, 0, 0, -1, -1);
            Ui.setText(this.tableText());
            f_o_21 = new Command(Resources.getString(123), 4, 1);
            f_o_20 = new Command(Resources.getString(71), 2, 1);
            this.f_o_13 = new Command[]{f_o_20};
        } else if (this.f_o_9 == 4) {
            this.f_o_11 = -2;
            this.f_o_8.setExternalPage(1, 1);
            Ui.openTextPage(null, f_o_18[this.f_o_5], 0, 0, 0, -1, -1);
            Ui.setText(this.tableText());
            f_o_21 = new Command(Resources.getString(123), 4, 1);
            f_o_19 = new Command(Resources.getString(70), 2, 1);
            this.f_o_13 = new Command[]{f_o_19};
        }
        if (this.f_o_9 == 2) {
            this.f_o_11 = f_o_18.length != 1 ? 5 : -2;
        }
        if (this.f_o_9 == -2) {
            this.f_o_14 = 2;
        }
        if (this.f_o_9 == -1) {
            this.f_o_14 = 1;
        }
        this.f_o_10 = this.f_o_9;
        if (this.f_o_13 != null) {
            n = 0;
            while (n < this.f_o_13.length) {
                f_o_15.addSoftKey(this.f_o_13[n], null);
                ++n;
            }
        }
    }

    public void onSelect() {
        int n = Settings.menuSelection;
        switch (this.f_o_10) {
            case 5: {
                this.f_o_5 = n;
                this.f_o_9 = 2;
                break;
            }
            case 2: 
            case 4: {
                this.f_o_9 = 1;
                break;
            }
        }
    }

    private void load() {
        try {
            DataInputStream dataInputStream = Settings.openRecordForRead("HoF", 1);
            this.f_o_3 = dataInputStream.readUTF();
            int n = 0;
            while (n < f_o_18.length) {
                int n2 = 0;
                while (n2 < 8) {
                    this.names[n2][n] = dataInputStream.readUTF();
                    this.scores[n2][n] = dataInputStream.readInt();
                    ++n2;
                }
                ++n;
            }
            dataInputStream.close();
            dataInputStream = null;
            Settings.closeRecord();
        }
        catch (Exception exception) {}
    }

    private String tableText() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f_o_6 <= 8 && f_o_16) {
            stringBuffer.append(Resources.getString(119) + this.f_o_6 + "\\n");
        } else if (f_o_16) {
            stringBuffer.append(Resources.getString(120) + 8 + "\\n");
        }
        int n = 0;
        while (n < 8) {
            stringBuffer.append(n + 1 + ". " + this.names[n][this.f_o_5] + " " + HighScores.formatScore(this.scores[n][this.f_o_5]));
            if (n < 7) {
                stringBuffer.append("\\n");
            }
            ++n;
        }
        f_o_16 = false;
        return stringBuffer.toString();
    }

    private static String formatScore(int n) {
        char[] cArray = "S".toCharArray();
        int n2 = 0;
        String string = Integer.toString(n);
        StringBuffer stringBuffer = new StringBuffer(string);
        int n3 = cArray.length - 1;
        while (n3 >= 0) {
            if (!(cArray[n3] >= 'a' && cArray[n3] <= 'z' || cArray[n3] >= 'A' && cArray[n3] <= 'Z')) {
                ++n2;
                stringBuffer.insert(string.length() - (cArray.length - n3 - 1), cArray[n3]);
            } else if (cArray.length - n3 - 1 > stringBuffer.length()) {
                stringBuffer.insert(0, "0");
                ++n2;
            }
            --n3;
        }
        return stringBuffer.toString();
    }

    private void insertScore(int n, String string) {
        System.out.println("Player score = " + n);
        boolean bl = false;
        int n2 = 7;
        while (n2 >= 0) {
            if (n > this.scores[n2][this.f_o_5] && !bl) {
                this.scores[n2 + 1][this.f_o_5] = this.scores[n2][this.f_o_5];
                this.names[n2 + 1][this.f_o_5] = this.names[n2][this.f_o_5];
                --this.f_o_6;
                if (n2 == 0) {
                    this.scores[n2][this.f_o_5] = n;
                    this.names[n2][this.f_o_5] = string;
                    bl = true;
                }
            }
            if (n <= this.scores[n2][this.f_o_5] && !bl) {
                this.scores[n2 + 1][this.f_o_5] = n;
                this.names[n2 + 1][this.f_o_5] = string;
                bl = true;
            }
            --n2;
        }
        this.save();
    }

    public void commandAction(Command command, Displayable displayable) {
    }

    public void applyPendingStateChange() {
        if (this.f_o_14 != 0) {
            this.f_o_8.leaveSubState(this.f_o_14);
            this.f_o_14 = 0;
        }
    }

    public void onEnter() {
    }

    public void update(int n, int n2) {
        if (this.f_o_9 != 0) {
            this.buildScreen();
            this.f_o_9 = 0;
        }
        if (this.f_o_12) {
            this.onSelect();
            this.f_o_12 = false;
        } else {
            this.f_o_8.update(n, n2);
        }
    }

    public void paint(Graphics graphics, boolean bl) {
        Ui.paint(graphics);
    }

    public void keyPressed(int n, int n2) {
        if (n == 53 || n2 == 8) {
            if (this.f_o_10 == 5) {
                this.f_o_12 = true;
            }
        } else {
            this.f_o_8.keyPressed(n, n2);
        }
    }

    public void keyRepeated(int n, int n2) {
    }

    public void keyReleased(int n, int n2) {
    }

    public void commandAction(Command command) {
        int n = 0;
        while (n < this.f_o_13.length) {
            if (command == this.f_o_13[n]) {
                switch (command.getCommandType()) {
                    case 4: {
                        this.f_o_12 = true;
                        break;
                    }
                    case 2: 
                    case 3: {
                        this.f_o_9 = this.f_o_11;
                        break;
                    }
                }
            }
            ++n;
        }
    }

    static {
        f_o_16 = false;
        f_o_17 = false;
        f_o_19 = null;
        f_o_20 = null;
        f_o_21 = null;
    }
}

