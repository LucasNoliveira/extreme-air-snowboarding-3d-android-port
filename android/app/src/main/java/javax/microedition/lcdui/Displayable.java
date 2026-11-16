package javax.microedition.lcdui;

import port.platform.Config;

public abstract class Displayable {
    public int getWidth() { return Config.SCREEN_WIDTH; }
    public int getHeight() { return Config.SCREEN_HEIGHT; }
    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}
}
