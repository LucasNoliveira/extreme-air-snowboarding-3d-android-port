package com.digitalchocolate.eas3d;

public final class PlatformFactory {
    public static Screen createScreen() {
        return new ScreenCanvas();
    }

    public static SoundPlayer createSoundPlayer() {
        return new MidiSoundPlayer();
    }

    public static HighScoreService createHighScores() {
        return new HighScores();
    }
}

