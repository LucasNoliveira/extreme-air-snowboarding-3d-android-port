package com.mascotcapsule.micro3d.v3;
public class Light {
    Vector3D dir; int di, ai;
    public Light(Vector3D d, int dirI, int ambI) { dir = d; di = dirI; ai = ambI; }
    public final void setDirection(Vector3D v) { dir = v; }
    public String toString() { return "light(" + dir.x + "," + dir.y + "," + dir.z + "," + di + "," + ai + ")"; }
}
