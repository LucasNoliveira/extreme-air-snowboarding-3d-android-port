package com.mascotcapsule.micro3d.v3;
public class Texture {
    final int id;
    public Texture(byte[] b, boolean forModel) { id = java.util.Arrays.hashCode(b); hx.Trace.log("Texture " + this + " " + forModel); }
    public String toString() { return "tex#" + Integer.toHexString(id); }
}
