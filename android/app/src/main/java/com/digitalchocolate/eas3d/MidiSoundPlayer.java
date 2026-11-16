package com.digitalchocolate.eas3d;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

public class MidiSoundPlayer
implements PlayerListener,
SoundPlayer {
    private Player player = null;
    private boolean enabled = true;
    private boolean playing = false;

    public void preload(int n) {
    }

    public void setEnabled(boolean bl) {
        this.enabled = bl;
        if (!this.enabled) {
            this.stopAll();
        }
    }

    public void play(int n, int n2) {
        if (this.enabled && n != -1) {
            this.stopCurrent();
            this.playing = true;
            this.startPlayer(n, n2);
        }
    }

    public void stopBackground() {
        if (this.player != null && !this.playing) {
            this.closePlayer();
        }
    }

    public void stopCurrent() {
        if (this.player != null && this.playing) {
            this.closePlayer();
        }
        this.playing = false;
    }

    public void stopAll() {
        this.stopCurrent();
        this.stopBackground();
    }

    public void playerUpdate(Player player, String string, Object object) {
    }

    private void startPlayer(int n, int n2) {
        try {
            this.player = Manager.createPlayer((InputStream)new ByteArrayInputStream(Resources.loadBytes(n, "r")), (String)"audio/midi");
            this.player.addPlayerListener((PlayerListener)this);
            this.player.prefetch();
            VolumeControl volumeControl = (VolumeControl)this.player.getControl("VolumeControl");
            if (volumeControl != null) {
                volumeControl.setLevel(90);
            }
            this.player.setLoopCount(n2);
            this.player.start();
        }
        catch (Exception exception) {}
    }

    private void closePlayer() {
        this.player.close();
        this.player = null;
    }
}

