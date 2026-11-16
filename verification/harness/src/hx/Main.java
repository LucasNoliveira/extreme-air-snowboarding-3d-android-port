package hx;
import javax.microedition.lcdui.Canvas;
/** Runs the MIDlet headless for N frames with a scripted clock and key input. */
public class Main {
    public static void main(String[] a) throws Throwable {
        Trace.open(a[0]);
        Canvas.maxFrames = Integer.parseInt(a[1]);
        String[] d = a[2].split(",");
        Canvas.dts = new int[d.length];
        for (int i = 0; i < d.length; i++) Canvas.dts[i] = Integer.parseInt(d[i]);
        if (a.length > 3 && a[3].length() > 0) for (String e : a[3].split(";")) {
            String[] p = e.split(",");
            Canvas.script.add(new int[]{Integer.parseInt(p[0]), p[1].equals("p") ? 0 : p[1].equals("r") ? 1 : 2, Integer.parseInt(p[2])});
        }
        javax.microedition.rms.RecordStore.load();
        Object m = Class.forName(System.getProperty("hx.main", "ExtremeAirSnowboarding3D")).getDeclaredConstructor().newInstance();
        java.lang.reflect.Method s = m.getClass().getSuperclass().getDeclaredMethod("startApp");
        s.setAccessible(true);
        s.invoke(m);
        if (Thr.pending == null) { System.err.println("no game thread created"); System.exit(2); }
        ((Canvas) javax.microedition.lcdui.Display.current).harnessShow();   // first showNotify after setCurrent
        while (Thr.pending != null) {
            Runnable r = Thr.pending;
            Thr.pending = null;
            r.run();
            if (Canvas.paused && Trace.frame < Canvas.maxFrames) {              // app was sent to background: resume 3 s later
                Sys.now += 3000;
                Trace.log("resume");
                ((Canvas) javax.microedition.lcdui.Display.current).harnessShow();
            }
        }
        javax.microedition.rms.RecordStore.save();
        Trace.log("END frames=" + Trace.frame);
        Trace.close();
        System.out.println("frames=" + Trace.frame);
    }
}
