package com.mascotcapsule.micro3d.v3;
public class FigureLayout {
    AffineTrans affine; int cx, cy, near, far, angle;
    public FigureLayout() {}
    public final void setAffineTrans(AffineTrans a) { affine = a; }
    public final void setCenter(int x, int y) { cx = x; cy = y; }
    public final void setPerspective(int n, int f, int a) { near = n; far = f; angle = a; }
    public String toString() {
        AffineTrans a = affine;
        return "L(" + cx + "," + cy + "," + near + "," + far + "," + angle + " | " + (a == null ? "null" :
            a.m00 + " " + a.m01 + " " + a.m02 + " " + a.m03 + " " + a.m10 + " " + a.m11 + " " + a.m12 + " " + a.m13 + " " + a.m20 + " " + a.m21 + " " + a.m22 + " " + a.m23) + ")";
    }
}
