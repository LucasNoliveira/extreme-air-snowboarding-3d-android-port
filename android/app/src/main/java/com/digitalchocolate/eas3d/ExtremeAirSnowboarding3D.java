package com.digitalchocolate.eas3d;

import port.platform.Widescreen;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class ExtremeAirSnowboarding3D
extends GameMIDlet
implements GameState {
    static final int[] f_ExtremeAirSnowboarding3D_0 = new int[]{82};
    private int f_ExtremeAirSnowboarding3D_1 = -1;
    private int f_ExtremeAirSnowboarding3D_2 = -1;
    private boolean f_ExtremeAirSnowboarding3D_3 = false;
    private Image f_ExtremeAirSnowboarding3D_4 = null;
    private Image f_ExtremeAirSnowboarding3D_5 = null;
    private Image f_ExtremeAirSnowboarding3D_6 = null;
    private Image f_ExtremeAirSnowboarding3D_7 = null;
    private GameSession f_ExtremeAirSnowboarding3D_8;
    private boolean f_ExtremeAirSnowboarding3D_9 = false;
    private int f_ExtremeAirSnowboarding3D_10 = 0;
    private Command f_ExtremeAirSnowboarding3D_11 = null;
    private Image f_ExtremeAirSnowboarding3D_12 = null;
    private int[] f_ExtremeAirSnowboarding3D_13 = new int[]{255, 255, 255};
    private boolean f_ExtremeAirSnowboarding3D_14 = true;
    private boolean f_ExtremeAirSnowboarding3D_15 = true;
    private boolean f_ExtremeAirSnowboarding3D_16 = true;
    private int f_ExtremeAirSnowboarding3D_17 = 0;
    private static boolean f_ExtremeAirSnowboarding3D_18 = false;

    protected void m_ExtremeAirSnowboarding3D_9() {
    }

    protected void m_ExtremeAirSnowboarding3D_7() {
        Settings.setFlag(17, 1);
        byte[] byArray = new byte[10];
        try {
            DataInputStream dataInputStream = Settings.openRecordForRead("OpenLevels", 1);
            if (dataInputStream != null) {
                int n = 0;
                while (n < 10) {
                    byArray[n] = dataInputStream.readByte();
                    Settings.setFlag(27 + n, byArray[n]);
                    ++n;
                }
            } else {
                DataOutputStream dataOutputStream = Settings.openRecordForWrite("OpenLevels", 1);
                int n = 0;
                while (n < 10) {
                    byArray[n] = 2;
                    dataOutputStream.writeByte(2);
                    Settings.setFlag(27 + n, 2);
                    ++n;
                }
            }
            Settings.closeRecord();
        }
        catch (Exception exception) {
            // empty catch block
        }
        Missions.init(byArray, this.highScores);
    }

    protected void m_ExtremeAirSnowboarding3D_8() {
        GameMIDlet.getInstance().sound.play(23, -1);
    }

    protected void m_ExtremeAirSnowboarding3D_10() {
        if (!f_ExtremeAirSnowboarding3D_18) {
            this.f_ExtremeAirSnowboarding3D_8.saveSnapshot();
            f_ExtremeAirSnowboarding3D_18 = true;
            this.f_ExtremeAirSnowboarding3D_10 = 2;
        } else {
            this.f_ExtremeAirSnowboarding3D_10 = 0;
        }
    }

    protected void m_ExtremeAirSnowboarding3D_13() {
    }

    protected void m_ExtremeAirSnowboarding3D_4() {
    }

    protected void m_ExtremeAirSnowboarding3D_14() {
    }

    protected void m_ExtremeAirSnowboarding3D_11() {
        this.f_ExtremeAirSnowboarding3D_4 = Resources.loadImage(4, "r");
        this.f_ExtremeAirSnowboarding3D_5 = Resources.loadImage(5, "r");
        this.f_ExtremeAirSnowboarding3D_7 = Resources.loadImage(2, "r");
        this.sound.preload(21);
        this.sound.preload(23);
        this.sound.preload(22);
        this.sound.preload(25);
        this.sound.preload(24);
        this.f_ExtremeAirSnowboarding3D_6 = Resources.loadImage(6, "r");
    }

    protected void m_ExtremeAirSnowboarding3D_6() {
        this.f_ExtremeAirSnowboarding3D_7 = null;
    }

    protected boolean m_ExtremeAirSnowboarding3D_1(int n, int n2) {
        boolean bl = true;
        if (this.f_ExtremeAirSnowboarding3D_1 == -1) {
            this.f_ExtremeAirSnowboarding3D_2 = n2 + 2000;
            this.f_ExtremeAirSnowboarding3D_1 = 0;
            this.f_ExtremeAirSnowboarding3D_8 = new GameSession();
        }
        if (this.f_ExtremeAirSnowboarding3D_1 == 0 && (this.f_ExtremeAirSnowboarding3D_2 < n2 || this.f_ExtremeAirSnowboarding3D_3)) {
            this.f_ExtremeAirSnowboarding3D_2 = n2 + 5000;
            this.f_ExtremeAirSnowboarding3D_1 = 1;
            this.f_ExtremeAirSnowboarding3D_3 = false;
            if (Settings.getPersistent(11) == 0) {
                this.sound.play(21, -1);
            }
        }
        if (this.f_ExtremeAirSnowboarding3D_1 == 1) {
            if (this.f_ExtremeAirSnowboarding3D_2 < n2 || this.f_ExtremeAirSnowboarding3D_3) {
                this.f_ExtremeAirSnowboarding3D_1 = 2;
                this.f_ExtremeAirSnowboarding3D_3 = false;
            }
        } else if (this.f_ExtremeAirSnowboarding3D_1 == 2) {
            this.f_ExtremeAirSnowboarding3D_4 = null;
            this.f_ExtremeAirSnowboarding3D_5 = null;
            System.gc();
            if (!this.f_ExtremeAirSnowboarding3D_9) {
                boolean bl2 = this.f_ExtremeAirSnowboarding3D_8.loadStep(this.f_ExtremeAirSnowboarding3D_17);
                if (!bl2) {
                    ++this.f_ExtremeAirSnowboarding3D_17;
                } else {
                    this.f_ExtremeAirSnowboarding3D_9 = true;
                    bl = false;
                    this.f_ExtremeAirSnowboarding3D_3 = false;
                    this.f_ExtremeAirSnowboarding3D_1 = 3;
                }
            }
        }
        return bl;
    }

    protected void m_ExtremeAirSnowboarding3D_2(Graphics graphics) {
        if (this.f_ExtremeAirSnowboarding3D_1 == 0) {
            graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            graphics.setColor(-1);
            graphics.fillRect(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            if (this.f_ExtremeAirSnowboarding3D_4 != null) {
                graphics.drawImage(this.f_ExtremeAirSnowboarding3D_4, GameMIDlet.screenWidth >> 1, GameMIDlet.screenHeight >> 1, 3);
            }
        } else if (this.f_ExtremeAirSnowboarding3D_1 == 1) {
            graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            graphics.setColor(0);
            graphics.fillRect(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            if (this.f_ExtremeAirSnowboarding3D_5 != null) {
                Widescreen.drawSplash(graphics, this.f_ExtremeAirSnowboarding3D_5);
            }
        } else if (this.f_ExtremeAirSnowboarding3D_1 == 2) {
            graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            graphics.setColor(7257558);
            graphics.fillRect(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            if (this.f_ExtremeAirSnowboarding3D_7 != null) {
                graphics.drawImage(this.f_ExtremeAirSnowboarding3D_7, GameMIDlet.screenWidth >> 1, GameMIDlet.screenHeight >> 1, 3);
                int n = this.f_ExtremeAirSnowboarding3D_7.getHeight();
                int n2 = this.f_ExtremeAirSnowboarding3D_7.getWidth();
                graphics.setColor(0xFFFFFF);
                graphics.drawRect((GameMIDlet.screenWidth >> 1) - (n2 >> 1), (GameMIDlet.screenHeight >> 1) + n, n2, 5);
                graphics.fillRect((GameMIDlet.screenWidth >> 1) - (n2 >> 1), (GameMIDlet.screenHeight >> 1) + n, (this.f_ExtremeAirSnowboarding3D_17 + 1) * n2 / 10, 5);
            }
        }
    }

    public void update(int n, int n2) {
        this.f_ExtremeAirSnowboarding3D_8.update(n);
    }

    protected void m_ExtremeAirSnowboarding3D_12() {
        boolean bl = this.f_ExtremeAirSnowboarding3D_14;
        int n = Settings.getPersistent(11);
        this.f_ExtremeAirSnowboarding3D_14 = n == 0;
        this.sound.setEnabled(this.f_ExtremeAirSnowboarding3D_14);
        if (!bl && this.f_ExtremeAirSnowboarding3D_14) {
            this.sound.play(23, -1);
        }
    }

    public void onEnter() {
        if (this.f_ExtremeAirSnowboarding3D_11 == null) {
            this.f_ExtremeAirSnowboarding3D_12 = Resources.loadImage(3, "r");
            this.f_ExtremeAirSnowboarding3D_11 = new Command(Resources.getString(71), 2, 1);
        }
        if (Settings.getPersistent(18) == 1) {
            if (Ui.f_q_4) {
                Ui.openTextBox(Ui.f_q_5, Ui.f_q_6, Ui.f_q_7, Ui.f_q_8, Ui.f_q_9, Ui.f_q_10, Ui.f_q_11);
                Ui.setText(Ui.f_q_12);
            }
        } else {
            this.f_ExtremeAirSnowboarding3D_8.start();
        }
        this.sound.play(22, -1);
        this.f_ExtremeAirSnowboarding3D_8.restoreSnapshot();
        f_ExtremeAirSnowboarding3D_18 = false;
        this.f_ExtremeAirSnowboarding3D_11 = new Command("", 2, 1);
        this.screen.addSoftKey(this.f_ExtremeAirSnowboarding3D_11, this.f_ExtremeAirSnowboarding3D_12);
        Missions.buildObjectiveTexts();
        Settings.setFlag(17, 0);
    }

    public void applyPendingStateChange() {
        if (this.f_ExtremeAirSnowboarding3D_8.isFinished()) {
            Settings.setFlag(17, 1);
            this.f_ExtremeAirSnowboarding3D_10 = 2;
        }
        switch (this.f_ExtremeAirSnowboarding3D_10) {
            case 1: {
                this.screen.removeSoftKey(this.f_ExtremeAirSnowboarding3D_11);
                this.menu.leaveSubState(1);
                break;
            }
            case 2: {
                if (!f_ExtremeAirSnowboarding3D_18) {
                    this.f_ExtremeAirSnowboarding3D_8.saveSnapshot();
                    f_ExtremeAirSnowboarding3D_18 = true;
                }
                this.screen.removeSoftKey(this.f_ExtremeAirSnowboarding3D_11);
                this.menu.leaveSubState(2);
                GameMIDlet.getInstance().sound.play(23, -1);
                break;
            }
            case 0: {
                break;
            }
        }
        this.f_ExtremeAirSnowboarding3D_10 = 0;
    }

    public void paint(Graphics graphics, boolean bl) {
        this.f_ExtremeAirSnowboarding3D_8.paint(graphics);
    }

    public void keyPressed(int n, int n2) {
        if (this.f_ExtremeAirSnowboarding3D_1 == 3) {
            this.f_ExtremeAirSnowboarding3D_8.keyPressed(n, n2);
        } else {
            this.f_ExtremeAirSnowboarding3D_3 = true;
        }
    }

    public void keyRepeated(int n, int n2) {
    }

    public void keyReleased(int n, int n2) {
        if (this.f_ExtremeAirSnowboarding3D_1 == 3) {
            this.f_ExtremeAirSnowboarding3D_8.keyReleased(n, n2);
        }
    }

    public void commandAction(Command command) {
        if (command == this.f_ExtremeAirSnowboarding3D_11) {
            this.f_ExtremeAirSnowboarding3D_10 = 2;
        }
    }

    public int[] getHighScoreTableTitles() {
        return f_ExtremeAirSnowboarding3D_0;
    }

    protected void m_ExtremeAirSnowboarding3D_5(int n, int n2) {
        Settings.backgroundNeedsRepaint = true;
        this.f_ExtremeAirSnowboarding3D_8.updateMenuScene(n);
    }

    protected void m_ExtremeAirSnowboarding3D_3(Graphics graphics) {
        if (Settings.backgroundNeedsRepaint) {
            graphics.setColor(7257558);
            graphics.fillRect(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            Widescreen.drawMenuBackdrop(graphics, this.f_ExtremeAirSnowboarding3D_6, GameMIDlet.screenHeight);
            this.f_ExtremeAirSnowboarding3D_8.paintMenuScene(graphics);
            Settings.backgroundNeedsRepaint = false;
            Settings.uiNeedsRepaint = true;
        }
    }
}

