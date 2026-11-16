package com.digitalchocolate.eas3d;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public abstract class GameMIDlet
extends MIDlet
implements Runnable,
CommandListener,
GameState {
    private int clockMs = -1;
    private long lastFrameTimeMs = -1L;
    private int frameTimeIndex = -1;
    private int[] frameTimes = null;
    private int frameTimeSum = -1;
    private GameState activeState = null;
    protected Screen screen = null;
    protected SoundPlayer sound = null;
    protected Object vibra = null; // SumeaVibra (vibration helper) is absent from this build
    protected MenuState menu = null;
    protected HighScoreService highScores = null;
    private boolean f_GameMIDlet_11 = false;
    private boolean f_GameMIDlet_12 = false;
    private boolean f_GameMIDlet_13 = false;
    private boolean f_GameMIDlet_14 = false;
    private boolean f_GameMIDlet_15 = false;
    private boolean f_GameMIDlet_16 = false;
    private boolean f_GameMIDlet_17 = false;
    private boolean f_GameMIDlet_18 = false;
    private boolean f_GameMIDlet_19 = false;
    public int startupPhase = -1;
    private Command f_GameMIDlet_21 = null;
    private boolean f_GameMIDlet_22 = false;
    private Command f_GameMIDlet_23 = null;
    private Command f_GameMIDlet_24 = null;
    private int f_GameMIDlet_25;
    private int f_GameMIDlet_26;
    private boolean f_GameMIDlet_27 = false;
    private Thread gameThread = null;
    public static int screenWidth;
    public static int screenHeight;
    private static GameMIDlet instance;

    public GameMIDlet() {
        instance = this;
        try {
            this.frameTimes = new int[8];
            this.m_GameMIDlet_14();
            this.screen = PlatformFactory.createScreen();
            screenWidth = ((Canvas)this.screen).getWidth();
            screenHeight = ((Canvas)this.screen).getHeight();
            this.sound = PlatformFactory.createSoundPlayer();
            Settings.setFlag(12, 1);
            this.menu = new MenuState(this.screen);
            Settings.load();
            Resources.init();
            if (Resources.languageNames().length == 1) {
                Settings.setFlag(14, 1);
            }
            Ui.init(this.menu.getPalette());
            Settings.setFlag(15, 1);
            this.highScores = PlatformFactory.createHighScores();
            this.highScores.init(this, this.menu, this.screen);
        }
        catch (Throwable throwable) {}
    }

    public static GameMIDlet getInstance() {
        return instance;
    }

    private void m_GameMIDlet_12() {
        if (!this.f_GameMIDlet_15) {
            this.m_ExtremeAirSnowboarding3D_9();
            Resources.close();
            this.f_GameMIDlet_15 = true;
        }
    }

    protected void startApp() {
        block4: {
            try {
                if (this.f_GameMIDlet_12) {
                    this.m_GameMIDlet_6();
                    break block4;
                }
                this.f_GameMIDlet_19 = true;
                Settings.setFlag(13, 1);
                this.m_ExtremeAirSnowboarding3D_7();
                this.m_ExtremeAirSnowboarding3D_4();
                this.screen.setMidlet(this);
                this.screen.setVisible(true);
                if (this.gameThread == null) {
                    this.gameThread = new Thread(this);
                    this.gameThread.start();
                }
                this.f_GameMIDlet_12 = true;
            }
            catch (Throwable throwable) {}
        }
    }

    protected void pauseApp() {
        try {
            this.f_GameMIDlet_14 = true;
            this.sound.stopAll();
            if (this.gameThread != null) {
                try {
                    this.gameThread.join();
                    this.gameThread = null;
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
            }
            this.m_ExtremeAirSnowboarding3D_10();
        }
        catch (Throwable throwable) {}
    }

    protected void m_GameMIDlet_6() {
        try {
            this.m_ExtremeAirSnowboarding3D_8();
            this.lastFrameTimeMs = System.currentTimeMillis();
            this.f_GameMIDlet_14 = false;
            if (this.gameThread == null) {
                this.gameThread = new Thread(this);
                this.gameThread.start();
            }
            if (this.startupPhase != -1) {
                Ui.scroll(0);
            }
        }
        catch (Throwable throwable) {}
    }

    protected void destroyApp(boolean bl) {
        try {
            this.f_GameMIDlet_13 = true;
            this.f_GameMIDlet_11 = true;
            this.sound.stopAll();
            if (this.gameThread != null) {
                try {
                    this.gameThread.join();
                    this.gameThread = null;
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
            }
            this.m_ExtremeAirSnowboarding3D_14();
            this.m_ExtremeAirSnowboarding3D_13();
            this.highScores.dispose();
            this.m_GameMIDlet_12();
        }
        catch (Throwable throwable) {}
    }

    public void run() {
        try {
            while (!this.f_GameMIDlet_11 && !this.f_GameMIDlet_14) {
                int n = this.smoothedFrameTime();
                this.activeState = this.currentState();
                if (this.activeState != null) {
                    this.activeState.applyPendingStateChange();
                    GameState gameState = this.currentState();
                    if (this.activeState != gameState) {
                        if (gameState != null) {
                            gameState.onEnter();
                            this.m_GameMIDlet_14();
                            if (gameState == this.highScores && this.activeState == this.menu) {
                                this.highScores.showTables();
                            }
                        }
                        this.activeState = gameState;
                    } else if (this.activeState == this.menu) {
                        this.m_ExtremeAirSnowboarding3D_12();
                    }
                    if (!this.f_GameMIDlet_11 && !this.f_GameMIDlet_14) {
                        if (this.activeState != this) {
                            this.m_ExtremeAirSnowboarding3D_5(n, this.clockMs);
                        }
                        if (this.f_GameMIDlet_18) {
                            this.activeState.update(n, this.clockMs);
                            this.f_GameMIDlet_18 = false;
                        }
                        this.m_GameMIDlet_10();
                    }
                } else if (this.f_GameMIDlet_19) {
                    boolean bl = this.updateStartup(n, this.clockMs);
                    if (!this.f_GameMIDlet_11 && !this.f_GameMIDlet_14 && bl) {
                        this.m_GameMIDlet_10();
                    }
                }
                GameMIDlet gameMIDlet = this;
                gameMIDlet.gameThread.yield();
            }
            if (this.f_GameMIDlet_11 && !this.f_GameMIDlet_13) {
                this.notifyDestroyed();
            }
        }
        catch (Throwable throwable) {}
    }

    public void m_GameMIDlet_10() {
        this.f_GameMIDlet_17 = true;
        Canvas canvas = (Canvas)this.screen;
        canvas.repaint();
        canvas.serviceRepaints();
        this.f_GameMIDlet_17 = false;
    }

    public void paintFrame(Graphics graphics) {
        if (!this.f_GameMIDlet_17) {
            return;
        }
        if (this.activeState != null) {
            if (this.activeState != this && Settings.backgroundNeedsRepaint) {
                this.m_ExtremeAirSnowboarding3D_3(graphics);
                Settings.backgroundNeedsRepaint = false;
                Settings.uiNeedsRepaint = true;
            }
            this.activeState.paint(graphics, this.f_GameMIDlet_16);
        } else if (this.f_GameMIDlet_19) {
            this.paintStartup(graphics);
        }
        this.f_GameMIDlet_18 = true;
    }

    public void keyPressed(int n) {
        if (this.activeState != null) {
            this.activeState.keyPressed(n, this.screen.getGameAction(n));
        } else if (this.f_GameMIDlet_19) {
            this.startupKeyPressed(n, this.screen.getGameAction(n));
        }
    }

    public void keyRepeated(int n) {
        if (this.activeState != null) {
            this.activeState.keyRepeated(n, this.screen.getGameAction(n));
        } else if (this.f_GameMIDlet_19) {
            // empty if block
        }
    }

    public void keyReleased(int n) {
        if (this.activeState != null) {
            this.activeState.keyReleased(n, this.screen.getGameAction(n));
        } else if (this.f_GameMIDlet_19) {
            // empty if block
        }
    }

    public void commandAction(Command command, Displayable displayable) {
        if (this.activeState != null) {
            this.activeState.commandAction(command);
        } else if (this.f_GameMIDlet_19) {
            this.f_GameMIDlet_21 = command;
        }
    }

    protected abstract void m_ExtremeAirSnowboarding3D_9();

    protected abstract void m_ExtremeAirSnowboarding3D_7();

    protected abstract void m_ExtremeAirSnowboarding3D_8();

    protected abstract void m_ExtremeAirSnowboarding3D_10();

    protected abstract void m_ExtremeAirSnowboarding3D_13();

    protected abstract void m_ExtremeAirSnowboarding3D_4();

    protected abstract void m_ExtremeAirSnowboarding3D_14();

    protected abstract void m_ExtremeAirSnowboarding3D_11();

    protected abstract void m_ExtremeAirSnowboarding3D_6();

    protected abstract boolean m_ExtremeAirSnowboarding3D_1(int var1, int var2);

    protected abstract void m_ExtremeAirSnowboarding3D_2(Graphics var1);

    protected abstract void m_ExtremeAirSnowboarding3D_3(Graphics var1);

    protected abstract void m_ExtremeAirSnowboarding3D_5(int var1, int var2);

    protected abstract void m_ExtremeAirSnowboarding3D_12();

    public abstract int[] getHighScoreTableTitles();

    public abstract void keyPressed(int var1, int var2);

    private void m_GameMIDlet_13() {
        this.m_ExtremeAirSnowboarding3D_11();
    }

    private void m_GameMIDlet_15() {
        this.m_ExtremeAirSnowboarding3D_6();
    }

    private void startupKeyPressed(int n, int n2) {
        switch (this.startupPhase) {
            case -1: {
                break;
            }
            case 0: {
                break;
            }
            case 1: {
                if (n == 56 || n2 == 6) {
                    if (this.f_GameMIDlet_25 >= this.f_GameMIDlet_26 - 1) break;
                    ++Settings.menuSelection;
                    Ui.scroll(1);
                    ++this.f_GameMIDlet_25;
                    break;
                }
                if (n == 50 || n2 == 1) {
                    if (this.f_GameMIDlet_25 <= 0) break;
                    --Settings.menuSelection;
                    Ui.scroll(-1);
                    --this.f_GameMIDlet_25;
                    break;
                }
                if (n != 53 && n2 != 8) break;
                this.f_GameMIDlet_21 = this.f_GameMIDlet_23;
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                this.keyPressed(n, n2);
                break;
            }
        }
    }

    private boolean updateStartup(int n, int n2) {
        boolean bl = true;
        switch (this.startupPhase) {
            case -1: {
                this.m_GameMIDlet_13();
                this.startupPhase = 1;
                bl = this.updateStartup(n, n2);
                break;
            }
            case 0: {
                break;
            }
            case 1: {
                if (!Settings.firstLaunch) {
                    this.startupPhase = 2;
                    break;
                }
                if (!this.f_GameMIDlet_27) {
                    String[] stringArray = Resources.languageNames();
                    this.f_GameMIDlet_26 = stringArray.length;
                    this.f_GameMIDlet_25 = Resources.deviceLanguageIndex();
                    this.f_GameMIDlet_23 = new Command(Resources.getString(69), 4, 1);
                    this.screen.addSoftKey(this.f_GameMIDlet_23, null);
                    Ui.openList(stringArray.length, null, -1, 1, 0, 0, screenWidth, screenHeight);
                    int n3 = 0;
                    while (n3 < stringArray.length) {
                        Ui.setListItem(n3, null, stringArray[n3], 0);
                        ++n3;
                    }
                    if (this.f_GameMIDlet_25 == -1) {
                        this.f_GameMIDlet_25 = 0;
                    }
                    Settings.menuSelection = this.f_GameMIDlet_25;
                    this.f_GameMIDlet_27 = true;
                    break;
                }
                if (this.f_GameMIDlet_21 == null) break;
                if (this.f_GameMIDlet_21 == this.f_GameMIDlet_23) {
                    Resources.setLanguage(this.f_GameMIDlet_25);
                    Ui.close();
                    this.screen.removeSoftKey(this.f_GameMIDlet_23);
                    this.f_GameMIDlet_23 = null;
                    this.startupPhase = 2;
                }
                this.f_GameMIDlet_21 = null;
                break;
            }
            case 2: {
                if (!this.f_GameMIDlet_22) {
                    this.f_GameMIDlet_23 = new Command(Resources.getString(73), 4, 1);
                    this.f_GameMIDlet_24 = new Command(Resources.getString(74), 3, 1);
                    this.screen.addSoftKey(this.f_GameMIDlet_23, null);
                    this.screen.addSoftKey(this.f_GameMIDlet_24, null);
                    Image image = null;
                    image = Resources.loadImage(0, "r");
                    Ui.openTextPage(image, -1, 1, 0, 0, screenWidth, screenHeight);
                    Ui.setText(Resources.getString(75));
                    Settings.uiNeedsRepaint = true;
                    this.f_GameMIDlet_22 = true;
                    break;
                }
                if (this.f_GameMIDlet_21 == null) break;
                if (this.f_GameMIDlet_21 == this.f_GameMIDlet_23) {
                    Settings.setPersistent(11, 0);
                    if (this.sound != null) {
                        this.sound.setEnabled(true);
                    }
                } else if (this.f_GameMIDlet_21 == this.f_GameMIDlet_24) {
                    Settings.setPersistent(11, 1);
                    if (this.sound != null) {
                        this.sound.setEnabled(false);
                    }
                }
                Ui.close();
                this.screen.removeSoftKey(this.f_GameMIDlet_23);
                this.screen.removeSoftKey(this.f_GameMIDlet_24);
                this.f_GameMIDlet_23 = null;
                this.f_GameMIDlet_24 = null;
                this.startupPhase = 3;
                Settings.firstLaunch = false;
                break;
            }
            case 3: {
                boolean bl2 = this.m_ExtremeAirSnowboarding3D_1(n, n2);
                if (bl2) break;
                this.m_GameMIDlet_15();
                this.startupPhase = -1;
                this.f_GameMIDlet_19 = false;
                bl = false;
                break;
            }
        }
        return bl;
    }

    private void paintStartup(Graphics graphics) {
        switch (this.startupPhase) {
            case 0: {
                break;
            }
            case 1: {
                Settings.backgroundNeedsRepaint = true;
                Settings.uiNeedsRepaint = true;
                Ui.paint(graphics);
                break;
            }
            case 2: {
                Ui.paint(graphics);
                break;
            }
            case 3: {
                this.m_ExtremeAirSnowboarding3D_2(graphics);
                break;
            }
        }
    }

    protected void m_GameMIDlet_14() {
        this.clockMs = 0;
        this.lastFrameTimeMs = System.currentTimeMillis();
        this.frameTimeIndex = 0;
        int n = 0;
        while (n < 8) {
            this.frameTimes[n] = 40;
            ++n;
        }
        this.frameTimeSum = 320;
    }

    private int smoothedFrameTime() {
        long l = System.currentTimeMillis();
        int n = (int)(l - this.lastFrameTimeMs);
        this.clockMs += n;
        this.lastFrameTimeMs = l;
        if (n > 500) {
            n = 500;
        }
        this.frameTimeSum -= this.frameTimes[this.frameTimeIndex];
        this.frameTimeSum += n;
        this.frameTimes[this.frameTimeIndex] = n;
        this.frameTimeIndex = this.frameTimeIndex + 1 & 7;
        return this.frameTimeSum >> 3;
    }

    private GameState currentState() {
        if (this.f_GameMIDlet_19) {
            return null;
        }
        switch (Settings.getAppState()) {
            case 1: {
                return this;
            }
            case 0: {
                return this.menu;
            }
            case 2: {
                return this.highScores;
            }
            case 3: {
                return this.activeState;
            }
            case 4: {
                this.f_GameMIDlet_11 = true;
                return null;
            }
        }
        return this.activeState;
    }
}

