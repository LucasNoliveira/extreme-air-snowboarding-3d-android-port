package com.digitalchocolate.eas3d;

import com.mascotcapsule.micro3d.v3.Util3D;

public class Vec3f {
    public float x;
    public float y;
    public float z;

    public Vec3f() {
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = 0.0f;
    }

    public Vec3f(float f, float f2, float f3) {
        this.set(f, f2, f3);
    }

    public void set(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.z = f3;
    }

    public void copyFrom(Vec3f vec3f) {
        this.x = vec3f.x;
        this.y = vec3f.y;
        this.z = vec3f.z;
    }

    public void cross(Vec3f vec3f) {
        float f = this.y * vec3f.z - this.z * vec3f.y;
        float f2 = this.z * vec3f.x - this.x * vec3f.z;
        float f3 = this.x * vec3f.y - this.y * vec3f.x;
        this.x = f;
        this.y = f2;
        this.z = f3;
    }

    public float dot(Vec3f vec3f) {
        return this.x * vec3f.x + this.y * vec3f.y + this.z * vec3f.z;
    }

    public void add(Vec3f vec3f) {
        this.x += vec3f.x;
        this.y += vec3f.y;
        this.z += vec3f.z;
    }

    public void sub(Vec3f vec3f) {
        this.x -= vec3f.x;
        this.y -= vec3f.y;
        this.z -= vec3f.z;
    }

    public void scale(float f) {
        this.x *= f;
        this.y *= f;
        this.z *= f;
    }

    public void normalizeCoarse() {
        this.x *= 20.0f;
        this.y *= 20.0f;
        this.z *= 20.0f;
        int n = (int)(this.x * this.x + this.y * this.y + this.z * this.z);
        float f = Util3D.sqrt((int)n);
        if (f == 0.0f) {
            f = 1.0f;
        }
        this.x /= f;
        this.y /= f;
        this.z /= f;
    }

    public void normalize() {
        float f = this.x * this.x + this.y * this.y + this.z * this.z;
        if (f == 0.0f) {
            f = 1.0f;
        } else {
            while (f < 4096.0f) {
                this.x *= 2.0f;
                this.y *= 2.0f;
                this.z *= 2.0f;
                f = this.x * this.x + this.y * this.y + this.z * this.z;
            }
        }
        while (f > 1.0E7f) {
            this.x *= 0.5f;
            this.y *= 0.5f;
            this.z *= 0.5f;
            f = this.x * this.x + this.y * this.y + this.z * this.z;
        }
        float f2 = Util3D.sqrt((int)((int)f));
        this.x /= f2;
        this.y /= f2;
        this.z /= f2;
    }

    public float length() {
        int n = (int)(this.x * this.x + this.y * this.y + this.z * this.z);
        return Util3D.sqrt((int)n);
    }
}

