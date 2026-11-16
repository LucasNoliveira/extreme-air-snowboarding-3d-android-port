package com.digitalchocolate.eas3d;

import java.io.DataInputStream;

public class Camera
extends Entity {
    protected int farPlane;
    protected int nearPlane;
    protected int fieldOfView;

    public void setPerspective(int n, int n2, int n3) {
        this.farPlane = n2;
        this.nearPlane = n;
        this.fieldOfView = n3 * 4096 / 360;
    }

    public void read(DataInputStream dataInputStream) {
        super.read(dataInputStream);
        try {
            byte by = dataInputStream.readByte();
        }
        catch (Exception exception) {}
    }
}

