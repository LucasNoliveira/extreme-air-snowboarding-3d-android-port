package com.mascotcapsule.micro3d.v3;
import hx.Trace;
import javax.microedition.lcdui.Graphics;
public class Graphics3D {
    public Graphics3D() {}
    public final void bind(Graphics g) { Trace.log("g3d.bind"); }
    public final void release(Graphics g) { Trace.log("g3d.release"); }
    public final void flush() { Trace.log("g3d.flush"); }
    public final void renderFigure(Figure f, int x, int y, FigureLayout l, Effect3D e) {
        Trace.log("renderFigure " + f + " " + x + " " + y + " " + l + " " + e); }
    public final void renderPrimitives(Texture t, int x, int y, FigureLayout l, Effect3D e, int cmd, int n, int[] v, int[] nr, int[] tx, int[] c) {
        Trace.log("renderPrimitives " + t + " " + x + " " + y + " " + l + " " + e + " " + cmd + " " + n + " "
            + java.util.Arrays.hashCode(v) + " " + java.util.Arrays.hashCode(nr) + " " + java.util.Arrays.hashCode(tx) + " " + java.util.Arrays.hashCode(c)); }
}
