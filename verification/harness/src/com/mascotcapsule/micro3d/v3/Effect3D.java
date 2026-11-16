package com.mascotcapsule.micro3d.v3;
public class Effect3D {
    Light light; int shading; boolean trans; Texture sphere;
    public Effect3D(Light l, int s, boolean t, Texture tex) { light = l; shading = s; trans = t; sphere = tex; }
    public String toString() { return "fx(" + light + "," + shading + "," + trans + "," + sphere + ")"; }
}
