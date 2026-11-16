package com.mascotcapsule.micro3d.v3;
import hx.Trace;
public class Figure {
    final int id;
    public Figure(byte[] b) { id = java.util.Arrays.hashCode(b); Trace.log("Figure " + this); }
    public final void setPosture(ActionTable t, int action, int frame) { Trace.log("setPosture " + this + " " + t + " " + action + " " + frame); }
    public final void setTexture(Texture t) { Trace.log("setTexture " + this + " " + t); }
    public String toString() { return "fig#" + Integer.toHexString(id); }
}
