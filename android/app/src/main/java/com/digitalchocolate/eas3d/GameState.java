package com.digitalchocolate.eas3d;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Graphics;

public interface GameState {
    public void applyPendingStateChange();

    public void onEnter();

    public void update(int var1, int var2);

    public void paint(Graphics var1, boolean var2);

    public void keyPressed(int var1, int var2);

    public void keyRepeated(int var1, int var2);

    public void keyReleased(int var1, int var2);

    public void commandAction(Command var1);
}

