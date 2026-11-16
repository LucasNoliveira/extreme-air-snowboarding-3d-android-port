package javax.microedition.lcdui;
public abstract class Displayable {
    public int getWidth() { return 176; }
    public int getHeight() { return 220; }
    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}
}
