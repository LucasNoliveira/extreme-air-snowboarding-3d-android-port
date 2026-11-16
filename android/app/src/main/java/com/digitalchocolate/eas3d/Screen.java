package com.digitalchocolate.eas3d;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;

public interface Screen {
    public void setMidlet(GameMIDlet var1);

    public void setVisible(boolean var1);

    public void addSoftKey(Command var1, Image var2);

    public void removeSoftKey(Command var1);

    public void setSoftKeyColor(int var1);

    public int getGameAction(int var1);
}

