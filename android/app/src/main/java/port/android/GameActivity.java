package port.android;

import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.widget.FrameLayout;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

import port.platform.AndroidPlatform;
import port.platform.Config;
import port.platform.KeyNames;

/** Hosts the MIDlet: owns the views, forwards input and maps the Android lifecycle to MIDP. */
public class GameActivity extends Activity {
    private static final String TAG = "eas3d";
    private static final String PREFS = "port";
    private static final String PREF_OLD_MODE = "old_mode";

    private GameView gameView;
    private ControlsView controls;
    private SharedPreferences prefs;
    private MIDlet midlet;
    private volatile Canvas canvas;
    private boolean shownOnce;     // first showNotify after setCurrent has been delivered
    private boolean hidden;        // hideNotify delivered, showNotify pending
    private boolean startFailed;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        AndroidPlatform.init(this);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setVolumeControlStream(AudioManager.STREAM_MUSIC);

        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        gameView = new GameView(this);
        boolean oldMode = prefs.getBoolean(PREF_OLD_MODE, false);
        KeyNames.setModern(!oldMode);
        configureScreen(oldMode);
        controls = new ControlsView(this, gameView, oldMode);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF000000);
        root.addView(gameView, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        root.addView(controls, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);
        hideSystemBars();

        Display.setHost(gameView);
        MIDlet.onDestroyed = new Runnable() {
            public void run() {
                runOnUiThread(new Runnable() { public void run() { finish(); } });
            }
        };
        if (oldMode) startGame();       // modern mode starts once the real landscape surface size is known
    }

    /**
     * Old mode: the handset's 176x220 screen, any orientation, keypad around the picture.
     * Modern: landscape only, and a virtual screen as wide as the display so the game fills it.
     * Must run before the MIDlet exists: the game reads its screen size once, at start-up.
     */
    private void configureScreen(boolean oldMode) {
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams lp = getWindow().getAttributes();
            lp.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            getWindow().setAttributes(lp);
        }
        if (oldMode) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_FULL_USER);
            Config.widescreen = false;
            Config.screenWidth = Config.BASE_WIDTH;
            Config.screenHeight = Config.BASE_HEIGHT;
            return;
        }
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);
        Config.widescreen = true;
    }

    /**
     * Modern mode, first landscape surface: size the virtual screen from the pixels the game can
     * really use, then start the game. Using the actual surface (not the nominal display size) and
     * keeping clear of the camera cut-out and the rounded corners is what keeps the game's own
     * corner labels ("Yes", "No", "Select", "Back") fully visible.
     */
    void onSurfaceSize(int w, int h) {
        if (midlet != null || startFailed || !Config.widescreen) return;
        if (w <= h) return;                                   // still rotating to landscape
        int margin = safeSideMargin(h);
        int usable = Math.max(1, w - 2 * margin);
        int scale = Math.max(1, Math.round(h / (float) Config.BASE_HEIGHT));
        Config.screenHeight = Math.max(1, h / scale);         // never larger than the surface: nothing is cropped
        Config.screenWidth = Math.max(Config.BASE_WIDTH, usable / scale);
        gameView.setWideScale(scale);
        controls.setSideMargin(margin);
        startGame();
    }

    /** Pixels to keep free at the left and right edges: cut-out, rounded corners, and a small minimum. */
    private int safeSideMargin(int h) {
        int margin = Math.round(h * 0.025f);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowInsets insets = getWindow().getDecorView().getRootWindowInsets();
            if (insets != null) {
                DisplayCutout cutout = insets.getDisplayCutout();
                if (cutout != null) margin = Math.max(margin, Math.max(cutout.getSafeInsetLeft(), cutout.getSafeInsetRight()));
                if (Build.VERSION.SDK_INT >= 31) {
                    int[] corners = {RoundedCorner.POSITION_TOP_LEFT, RoundedCorner.POSITION_TOP_RIGHT,
                            RoundedCorner.POSITION_BOTTOM_LEFT, RoundedCorner.POSITION_BOTTOM_RIGHT};
                    for (int pos : corners) {
                        RoundedCorner rc = insets.getRoundedCorner(pos);
                        // a corner of radius r hides about 0.3 r measured along each edge
                        if (rc != null) margin = Math.max(margin, Math.round(rc.getRadius() * 0.3f));
                    }
                }
            }
        }
        return margin;
    }

    private void startGame() {
        try {
            midlet = (MIDlet) Class.forName(Config.MIDLET_CLASS).getDeclaredConstructor().newInstance();
            midlet.hostStart();
        } catch (Throwable t) {
            startFailed = true;
            Log.e(TAG, "Cannot start the game", t);
            finish();
        }
    }

    /** The control scheme changes the game's screen size, which the game only reads at start-up. */
    private void restartApp() {
        Intent launch = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launch != null) startActivity(Intent.makeRestartActivityTask(launch.getComponent()));
        if (midlet != null) midlet.hostDestroy();          // lets the game save, as on a normal exit
        System.exit(0);
    }

    private void hideSystemBars() {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideSystemBars();
    }

    // ---- called by GameView ---------------------------------------------------------------------
    void onCurrentChanged(Displayable d) {
        canvas = d instanceof Canvas ? (Canvas) d : null;
    }

    /** MIDP calls showNotify once the Canvas becomes visible; the game relies on that first call. */
    void onSurfaceReady() {
        Canvas c = canvas;
        if (c != null && !shownOnce) {
            shownOnce = true;
            c.hostShowNotify();
        }
    }

    /** The picture moved or resized (rotation): the controls re-fit themselves around it. */
    void onPictureLayoutChanged() {
        runOnUiThread(new Runnable() { public void run() { controls.rebuild(); } });
    }

    /** Port-level settings (not part of the original game): control scheme. */
    void showPortSettings() {
        final boolean[] oldMode = {prefs.getBoolean(PREF_OLD_MODE, false)};
        new AlertDialog.Builder(this)
                .setTitle("Controls")
                .setMultiChoiceItems(new CharSequence[]{"Old mode (classic phone keypad)"}, new boolean[]{oldMode[0]},
                        new DialogInterface.OnMultiChoiceClickListener() {
                            public void onClick(DialogInterface d, int which, boolean checked) { oldMode[0] = checked; }
                        })
                .setPositiveButton("Apply and restart", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int which) {
                        if (oldMode[0] == prefs.getBoolean(PREF_OLD_MODE, false)) return;
                        prefs.edit().putBoolean(PREF_OLD_MODE, oldMode[0]).commit();
                        restartApp();
                    }
                })
                .setNegativeButton("Cancel", null)
                .setOnDismissListener(new DialogInterface.OnDismissListener() {
                    public void onDismiss(DialogInterface d) { hideSystemBars(); }
                })
                .show();
    }

    // ---- input ----------------------------------------------------------------------------------
    void key(int keyCode, boolean down) {
        Canvas c = canvas;
        if (c == null) return;
        if (down) c.hostKeyPressed(keyCode); else c.hostKeyReleased(keyCode);
    }

    void tapKey(int keyCode) {
        key(keyCode, true);
        key(keyCode, false);
    }

    /** Hardware keyboard / gamepad / Android TV remote. Returns 0 when the key is not used by the game. */
    private static int mapKey(int androidKey) {
        switch (androidKey) {
            case KeyEvent.KEYCODE_DPAD_UP: return Canvas.KEY_UP;
            case KeyEvent.KEYCODE_DPAD_DOWN: return Canvas.KEY_DOWN;
            case KeyEvent.KEYCODE_DPAD_LEFT: return Canvas.KEY_LEFT;
            case KeyEvent.KEYCODE_DPAD_RIGHT: return Canvas.KEY_RIGHT;
            case KeyEvent.KEYCODE_DPAD_CENTER: case KeyEvent.KEYCODE_ENTER: case KeyEvent.KEYCODE_SPACE:
            case KeyEvent.KEYCODE_BUTTON_A: return Canvas.KEY_FIRE;
            case KeyEvent.KEYCODE_SOFT_LEFT: case KeyEvent.KEYCODE_F1: case KeyEvent.KEYCODE_BUTTON_START: return Canvas.KEY_SOFT_LEFT;
            case KeyEvent.KEYCODE_SOFT_RIGHT: case KeyEvent.KEYCODE_F2: case KeyEvent.KEYCODE_BACK:
            case KeyEvent.KEYCODE_BUTTON_B: return Canvas.KEY_SOFT_RIGHT;
            case KeyEvent.KEYCODE_STAR: return Canvas.KEY_STAR;
            case KeyEvent.KEYCODE_POUND: return Canvas.KEY_POUND;
            default:
                if (androidKey >= KeyEvent.KEYCODE_0 && androidKey <= KeyEvent.KEYCODE_9) return Canvas.KEY_NUM0 + (androidKey - KeyEvent.KEYCODE_0);
                if (androidKey >= KeyEvent.KEYCODE_NUMPAD_0 && androidKey <= KeyEvent.KEYCODE_NUMPAD_9) return Canvas.KEY_NUM0 + (androidKey - KeyEvent.KEYCODE_NUMPAD_0);
                return 0;
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        int k = mapKey(keyCode);
        if (k == 0) return super.onKeyDown(keyCode, event);
        Canvas c = canvas;
        if (c != null) {
            if (event.getRepeatCount() == 0) c.hostKeyPressed(k); else c.hostKeyRepeated(k);
        }
        return true;
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        int k = mapKey(keyCode);
        if (k == 0) return super.onKeyUp(keyCode, event);
        key(k, false);
        return true;
    }

    // ---- lifecycle ------------------------------------------------------------------------------
    @Override
    protected void onPause() {
        super.onPause();
        controls.releaseAll();
        Canvas c = canvas;
        if (c != null && shownOnce && !hidden && !isFinishing()) {
            hidden = true;
            c.hostHideNotify();          // the game pauses itself (stops its loop and the music)
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        hideSystemBars();
        Canvas c = canvas;
        if (c != null && hidden) {
            hidden = false;
            c.hostShowNotify();          // the game restarts its loop
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            if (midlet != null) midlet.hostDestroy();
            // The game keeps its whole state in static fields, exactly like on a handset where every
            // launch is a fresh VM. Ending the process gives the next launch that same clean start.
            System.exit(0);
        }
    }
}
