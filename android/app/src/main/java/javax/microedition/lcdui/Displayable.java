package javax.microedition.lcdui;

import port.platform.Config;

public abstract class Displayable {
    public int getWidth() { return Config.screenWidth; }
    public int getHeight() { return Config.screenHeight; }
    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}
}
