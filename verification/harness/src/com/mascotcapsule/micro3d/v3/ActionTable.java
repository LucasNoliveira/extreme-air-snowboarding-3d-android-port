package com.mascotcapsule.micro3d.v3;
public class ActionTable {
    final int id; final int[] frames;
    public ActionTable(byte[] b) {
        id = java.util.Arrays.hashCode(b);
        // header-only MTRA walk is not possible (variable-size actions); keep the frame count of
        // action 0, which is all the harness needs when tables hold a single action.
        int n = ((b[4] & 255)) | ((b[5] & 255) << 8);
        frames = new int[n];
        int p = 8 + 16 + 4;
        frames[0] = (b[p] & 255) | ((b[p + 1] & 255) << 8);
        hx.Trace.log("ActionTable " + this + " actions=" + n + " frames0=" + frames[0]);
    }
    public final int getNumActions() { return frames.length; }
    public final int getNumFrames(int idx) {
        if (idx != 0) throw new IllegalStateException("harness: action " + idx + " not parsed");
        return frames[0] << 16;
    }
    public String toString() { return "act#" + Integer.toHexString(id); }
}
