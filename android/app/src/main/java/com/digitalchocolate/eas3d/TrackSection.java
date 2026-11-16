package com.digitalchocolate.eas3d;

import java.io.DataInputStream;

public class TrackSection
extends TrackObject {
    protected int f_g_0;
    protected int[] f_g_1;

    public void read(DataInputStream dataInputStream) {
        super.read(dataInputStream);
        try {
            this.f_g_0 = dataInputStream.readByte();
            this.f_g_1 = new int[this.f_g_0];
            int n = 0;
            while (n < this.f_g_0) {
                this.f_g_1[n] = dataInputStream.readShort();
                ++n;
            }
        }
        catch (Exception exception) {}
    }
}

