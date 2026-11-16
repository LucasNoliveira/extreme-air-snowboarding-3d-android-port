package com.digitalchocolate.eas3d;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.midlet.MIDlet;

public class ScreenCanvas
extends GameCanvas
implements Screen {
    protected GameMIDlet midlet = null;
    private boolean ignoreNextShow = false;
    private boolean ignoreNextHide = false;
    private Command leftCommand = null;
    private Command rightCommand = null;
    private Image leftIcon = null;
    private Image rightIcon = null;
    private int softKeyColor;
    private Font softKeyFont;
    private int leftLabelY;
    private int rightLabelY;

    public ScreenCanvas() {
        super(false);
        this.setFullScreenMode(true);
        this.setSoftKeyColor(-1);
        this.softKeyFont = Font.getFont((int)32, (int)1, (int)8);
    }

    public void setMidlet(GameMIDlet gameMIDlet) {
        this.midlet = gameMIDlet;
    }

    public void paint(Graphics graphics) {
        try {
            this.midlet.paintFrame(graphics);
            this.paintSoftKeys(graphics);
        }
        catch (Throwable throwable) {}
    }

    protected void keyPressed(int n) {
        block4: {
            try {
                if (n == -6) {
                    if (this.leftCommand == null) break block4;
                    this.midlet.commandAction(this.leftCommand, (Displayable)this);
                    break block4;
                }
                if (n == -7) {
                    if (this.rightCommand == null) break block4;
                    this.midlet.commandAction(this.rightCommand, (Displayable)this);
                    break block4;
                }
                this.midlet.keyPressed(n);
            }
            catch (Throwable throwable) {}
        }
    }

    protected void keyRepeated(int n) {
        try {
            if (n != -6 && n != -7) {
                this.midlet.keyRepeated(n);
            }
        }
        catch (Throwable throwable) {}
    }

    protected void keyReleased(int n) {
        try {
            if (n != -6 && n != -7) {
                this.midlet.keyReleased(n);
            }
        }
        catch (Throwable throwable) {}
    }

    protected void hideNotify() {
        block3: {
            try {
                if (this.ignoreNextHide) {
                    this.ignoreNextHide = false;
                    break block3;
                }
                this.midlet.pauseApp();
            }
            catch (Throwable throwable) {}
        }
    }

    protected void showNotify() {
        block3: {
            try {
                if (this.ignoreNextShow) {
                    this.ignoreNextShow = false;
                    break block3;
                }
                this.midlet.m_GameMIDlet_6();
            }
            catch (Throwable throwable) {}
        }
    }

    public void setVisible(boolean bl) {
        if (bl) {
            this.ignoreNextShow = true;
            Display.getDisplay((MIDlet)this.midlet).setCurrent((Displayable)this);
        } else {
            this.ignoreNextHide = true;
        }
    }

    public void addSoftKey(Command command, Image image) {
        int n = GameMIDlet.screenHeight - 14;
        n = image == null ? (n += 14 - this.softKeyFont.getHeight() >> 1) : (n += 14 - image.getHeight() >> 1);
        switch (command.getCommandType()) {
            case 2: 
            case 3: 
            case 6: 
            case 7: {
                this.rightCommand = command;
                this.rightIcon = image;
                this.rightLabelY = n;
                break;
            }
            case 1: 
            case 4: 
            case 5: 
            case 8: {
                this.leftCommand = command;
                this.leftIcon = image;
                this.leftLabelY = n;
                break;
            }
        }
    }

    public void removeSoftKey(Command command) {
        switch (command.getCommandType()) {
            case 2: 
            case 3: 
            case 6: 
            case 7: {
                this.rightCommand = null;
                this.rightIcon = null;
                break;
            }
            case 1: 
            case 4: 
            case 5: 
            case 8: {
                this.leftCommand = null;
                this.leftIcon = null;
                break;
            }
        }
    }

    public void setSoftKeyColor(int n) {
        this.softKeyColor = n;
    }

    private void paintSoftKeys(Graphics graphics) {
        int n;
        int n2;
        graphics.setFont(this.softKeyFont);
        graphics.setColor(this.softKeyColor);
        if (this.leftCommand != null) {
            if (this.leftIcon != null) {
                graphics.drawImage(this.leftIcon, 2, this.leftLabelY, 20);
            } else {
                n2 = 3;
                n = this.leftLabelY;
                graphics.setColor(0);
                graphics.drawString(this.leftCommand.getLabel(), n2 - 1, n, 20);
                graphics.drawString(this.leftCommand.getLabel(), n2, n - 1, 20);
                graphics.drawString(this.leftCommand.getLabel(), n2 + 1, n, 20);
                graphics.drawString(this.leftCommand.getLabel(), n2, n + 1, 20);
                graphics.setColor(0xFFFFFF);
                graphics.drawString(this.leftCommand.getLabel(), n2, n, 20);
            }
        }
        if (this.rightCommand != null) {
            if (this.rightIcon != null) {
                graphics.drawImage(this.rightIcon, GameMIDlet.screenWidth - 2, this.rightLabelY, 24);
            } else {
                n2 = GameMIDlet.screenWidth - 2;
                n = this.rightLabelY;
                graphics.setColor(0);
                graphics.drawString(this.rightCommand.getLabel(), n2 - 1, n, 24);
                graphics.drawString(this.rightCommand.getLabel(), n2, n - 1, 24);
                graphics.drawString(this.rightCommand.getLabel(), n2 + 1, n, 24);
                graphics.drawString(this.rightCommand.getLabel(), n2, n + 1, 24);
                graphics.setColor(0xFFFFFF);
                graphics.drawString(this.rightCommand.getLabel(), n2, n, 24);
            }
        }
    }
}

