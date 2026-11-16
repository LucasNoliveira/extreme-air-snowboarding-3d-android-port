package com.digitalchocolate.eas3d;

import com.mascotcapsule.micro3d.v3.Util3D;
import java.io.DataInputStream;

public class Rail {
    private float f_u_0;
    private float f_u_1;
    private float f_u_2;
    private float f_u_3;
    private float f_u_4;
    private float f_u_5;
    private Vec3f f_u_6;

    public Rail(DataInputStream dataInputStream) {
        try {
            this.f_u_0 = dataInputStream.readShort();
            this.f_u_1 = dataInputStream.readShort();
            this.f_u_2 = dataInputStream.readShort();
            this.f_u_3 = dataInputStream.readShort();
            this.f_u_4 = dataInputStream.readShort();
            this.f_u_5 = dataInputStream.readShort();
            this.f_u_6 = new Vec3f(this.f_u_3 - this.f_u_0, this.f_u_4 - this.f_u_1, this.f_u_5 - this.f_u_2);
        }
        catch (Exception exception) {}
    }

    public void projectOnto(int[] nArray, Vec3f vec3f) {
        float f = vec3f.length();
        vec3f.copyFrom(this.f_u_6);
        vec3f.normalize();
        vec3f.scale(f);
        float f2 = this.f_u_3 - this.f_u_0;
        float f3 = this.f_u_4 - this.f_u_1;
        float f4 = Util3D.sqrt((int)((int)(f2 * f2 + f3 * f3)));
        float f5 = nArray[0];
        float f6 = nArray[1];
        float f7 = ((f5 - this.f_u_0) * (this.f_u_3 - this.f_u_0) + (f6 - this.f_u_1) * (this.f_u_4 - this.f_u_1)) / (f4 * f4);
        nArray[0] = (int)(this.f_u_0 + f7 * f2);
        nArray[1] = (int)(this.f_u_1 + f7 * f3);
    }
}

