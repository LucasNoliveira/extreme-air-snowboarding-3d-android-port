package com.digitalchocolate.eas3d;

import com.mascotcapsule.micro3d.v3.AffineTrans;
import com.mascotcapsule.micro3d.v3.Util3D;
import com.mascotcapsule.micro3d.v3.Vector3D;
import java.io.DataInputStream;

public class Entity {
    protected AffineTrans transform = new AffineTrans();
    private Entity lookTarget;
    private Vector3D f_j_2;
    private Vector3D f_j_3;
    private Vector3D f_j_4;
    private int[] pathPoints;
    protected int posX;
    protected int posY;
    protected int posZ;

    public Entity() {
        this.transform.setIdentity();
        this.lookTarget = null;
        this.f_j_2 = new Vector3D();
        this.f_j_3 = new Vector3D();
        this.f_j_4 = new Vector3D();
    }

    public void setPosition(int n, int n2, int n3) {
        this.posX = n;
        this.posY = n2;
        this.posZ = n3;
        this.transform.m03 = n;
        this.transform.m13 = n2;
        this.transform.m23 = n3;
    }

    protected AffineTrans getTransform() {
        return this.transform;
    }

    public void lookAt(Entity entity, int n, int n2, int n3) {
        this.lookTarget = entity;
        this.f_j_2.set(n, n2, n3);
        this.f_j_4.set(this.posX, this.posY, this.posZ);
        AffineTrans affineTrans = entity.getTransform();
        this.f_j_3.set(entity.posX - this.posX, entity.posY - this.posY, entity.posZ - this.posZ);
        this.f_j_3.unit();
        this.transform.lookAt(this.f_j_4, this.f_j_3, this.f_j_2);
    }

    public void setRotation(int n, int n2, int n3, int n4) {
        int n5 = n + n;
        int n6 = n2 + n2;
        int n7 = n3 + n3;
        int n8 = n5 * n4 >> 12;
        int n9 = n6 * n4 >> 12;
        int n10 = n7 * n4 >> 12;
        int n11 = n5 * n >> 12;
        int n12 = n6 * n >> 12;
        int n13 = n7 * n >> 12;
        int n14 = n6 * n2 >> 12;
        int n15 = n7 * n2 >> 12;
        int n16 = n7 * n3 >> 12;
        this.transform.m00 = 4096 - (n14 + n16);
        this.transform.m01 = n12 - n10;
        this.transform.m02 = n13 + n9;
        this.transform.m10 = n12 + n10;
        this.transform.m11 = 4096 - (n11 + n16);
        this.transform.m12 = n15 - n8;
        this.transform.m20 = n13 - n9;
        this.transform.m21 = n15 + n8;
        this.transform.m22 = 4096 - (n11 + n14);
    }

    public int distanceTo(Entity entity) {
        int n = entity.posX - this.posX;
        int n2 = entity.posY - this.posY;
        int n3 = entity.posZ - this.posZ;
        return Util3D.sqrt((int)(n * n + n2 * n2 + n3 * n3));
    }

    public int distanceTo2D(Entity entity) {
        int n = entity.posX - this.posX;
        int n2 = entity.posY - this.posY;
        return Util3D.sqrt((int)(n * n + n2 * n2));
    }

    public void read(DataInputStream dataInputStream) {
        try {
            short s = dataInputStream.readShort();
            short s2 = dataInputStream.readShort();
            short s3 = dataInputStream.readShort();
            this.setPosition(s, s2, s3);
            short s4 = dataInputStream.readShort();
            short s5 = dataInputStream.readShort();
            short s6 = dataInputStream.readShort();
            short s7 = dataInputStream.readShort();
            this.setRotation(s4, s5, s6, s7);
        }
        catch (Exception exception) {}
    }

    public void readPath(DataInputStream dataInputStream) {
        try {
            short s = dataInputStream.readShort();
            this.pathPoints = new int[s * 3];
            int n = 0;
            while (n < this.pathPoints.length) {
                this.pathPoints[n] = dataInputStream.readShort();
                ++n;
            }
            dataInputStream.close();
        }
        catch (Exception exception) {}
    }

    public int pathLength() {
        if (this.pathPoints != null) {
            return this.pathPoints.length / 3;
        }
        return 0;
    }

    public void getPathPoint(int n, int[] nArray) {
        if (this.pathPoints != null) {
            if ((n *= 3) < 0) {
                n = 0;
            } else if (n >= this.pathPoints.length) {
                n = this.pathPoints.length - 3;
            }
            nArray[0] = this.pathPoints[n++];
            nArray[1] = this.pathPoints[n++];
            nArray[2] = this.pathPoints[n];
        } else {
            nArray[0] = 0;
            nArray[1] = 0;
            nArray[2] = 0;
        }
    }

    public void getPathPointLerp(int n, float f, int[] nArray) {
        if (this.pathPoints != null) {
            if ((n *= 3) < 0) {
                n = 0;
            } else if (n > this.pathPoints.length - 9) {
                n = this.pathPoints.length - 9;
            }
            int n2 = n + 3;
            float f2 = this.pathPoints[n++];
            float f3 = ((float)this.pathPoints[n2++] - f2) * f;
            float f4 = this.pathPoints[n++];
            float f5 = ((float)this.pathPoints[n2++] - f4) * f;
            float f6 = this.pathPoints[n];
            float f7 = ((float)this.pathPoints[n2] - f6) * f;
            nArray[0] = (int)(f2 + f3);
            nArray[1] = (int)(f4 + f5);
            nArray[2] = (int)(f6 + f7);
        } else {
            nArray[0] = 0;
            nArray[1] = 0;
            nArray[2] = 0;
        }
    }

    public void moveToPathPoint(int n) {
        if (this.pathPoints != null) {
            if ((n *= 3) < 0) {
                n = 0;
            } else if (n > this.pathPoints.length - 3) {
                n = this.pathPoints.length - 3;
            }
            this.setPosition(this.pathPoints[n++], this.pathPoints[n++], this.pathPoints[n]);
        } else {
            this.setPosition(0, 0, 0);
        }
    }

    public void getPosition(int[] nArray) {
        nArray[0] = this.transform.m03;
        nArray[1] = this.transform.m13;
        nArray[2] = this.transform.m23;
    }
}

