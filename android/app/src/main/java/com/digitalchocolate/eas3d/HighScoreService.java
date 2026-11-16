package com.digitalchocolate.eas3d;

public interface HighScoreService
extends GameState {
    public void init(GameMIDlet var1, MenuState var2, Screen var3);

    public void showTables();

    public int submitScore(int var1, int var2);

    public void dispose();
}

