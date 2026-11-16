package com.digitalchocolate.eas3d;

import java.io.DataInputStream;

public class TrackObject
extends Entity {
    private int f_v_0;
    private int f_v_1;
    private int f_v_2 = 0;
    public int f_v_3;

    public void read(DataInputStream dataInputStream) {
        super.read(dataInputStream);
        try {
            this.f_v_0 = dataInputStream.readShort();
            this.f_v_1 = dataInputStream.readShort();
        }
        catch (Exception exception) {}
    }

    public int m_v_0(int n) {
        return this.f_v_0;
    }
}

