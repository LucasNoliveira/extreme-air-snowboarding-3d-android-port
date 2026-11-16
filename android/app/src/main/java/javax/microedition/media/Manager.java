package javax.microedition.media;

import android.media.MediaPlayer;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.microedition.media.control.VolumeControl;

import port.platform.AndroidPlatform;

/** MMAPI subset: MIDI (and any format MediaPlayer accepts) played through android.media.MediaPlayer. */
public final class Manager {
    private Manager() {}
    private static int counter;

    public static Player createPlayer(InputStream stream, String type) throws IOException, MediaException {
        if (stream == null) throw new IllegalArgumentException("stream is null");
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int n;
        while ((n = stream.read(buf)) > 0) bytes.write(buf, 0, n);
        String ext = type != null && type.contains("mid") ? ".mid" : ".bin";
        File f;
        synchronized (Manager.class) {
            f = new File(AndroidPlatform.context().getCacheDir(), "snd" + (counter++ & 3) + ext);
        }
        try (FileOutputStream out = new FileOutputStream(f)) {
            bytes.writeTo(out);
        }
        return new AndroidPlayer(f);
    }

    private static final class AndroidPlayer implements Player, VolumeControl {
        private final File file;
        private MediaPlayer mp;
        private PlayerListener listener;
        private int loops = 1, level = 100;
        private boolean prepared;

        AndroidPlayer(File f) { file = f; }

        public synchronized void prefetch() throws MediaException {
            if (prepared) return;
            try {
                mp = new MediaPlayer();
                mp.setDataSource(file.getAbsolutePath());
                mp.prepare();
                applyVolume();
                prepared = true;
            } catch (Exception e) {
                close();
                throw new MediaException(String.valueOf(e));
            }
        }

        public synchronized void start() throws MediaException {
            prefetch();
            final int[] remaining = {loops};
            mp.setLooping(loops < 0);
            mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                public void onCompletion(MediaPlayer p) {
                    if (remaining[0] > 1) {
                        remaining[0]--;
                        try { p.seekTo(0); p.start(); } catch (IllegalStateException ignored) { }
                    } else if (listener != null) {
                        listener.playerUpdate(AndroidPlayer.this, PlayerListener.END_OF_MEDIA, null);
                    }
                }
            });
            try {
                mp.start();
            } catch (IllegalStateException e) {
                throw new MediaException(String.valueOf(e));
            }
        }

        public synchronized void stop() {
            try { if (mp != null && mp.isPlaying()) mp.pause(); } catch (IllegalStateException ignored) { }
        }

        public synchronized void close() {
            if (mp != null) {
                try { mp.release(); } catch (Exception ignored) { }
                mp = null;
            }
            prepared = false;
        }

        public void setLoopCount(int count) { loops = count == 0 ? 1 : count; }
        public void addPlayerListener(PlayerListener l) { listener = l; }
        public Control getControl(String controlType) {
            return controlType != null && controlType.endsWith("VolumeControl") ? this : null;
        }

        public synchronized int setLevel(int l) {
            level = Math.max(0, Math.min(100, l));
            applyVolume();
            return level;
        }
        public int getLevel() { return level; }
        private void applyVolume() {
            if (mp != null) { float v = level / 100f; mp.setVolume(v, v); }
        }
    }
}
