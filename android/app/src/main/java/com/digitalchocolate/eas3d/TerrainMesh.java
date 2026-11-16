package com.digitalchocolate.eas3d;

import java.io.DataInputStream;

public class TerrainMesh {
    private int[] vertices;
    private short[] triangles;
    private float[] planes;
    private int lastX;
    private int lastY;
    private int gridCols;
    private int gridRows;
    private int minX;
    private int maxX;
    private int minY;
    private int maxY;
    private int sizeX;
    private int sizeY;
    private int[][] grid;

    public void load() {
        try {
            this.readGeometry();
            this.computePlanes();
            this.readGrid();
        }
        catch (Exception exception) {}
    }

    private void readGeometry() {
        try {
            int n;
            int n2;
            short s;
            DataInputStream dataInputStream = Resources.openStream(-2147483620, "r");
            short s2 = dataInputStream.readShort();
            this.vertices = new int[s2 * 3];
            int n3 = 0;
            while (n3 < s2 * 3) {
                s = dataInputStream.readShort();
                n2 = dataInputStream.readShort();
                n = dataInputStream.readShort();
                this.vertices[n3++] = s;
                this.vertices[n3++] = n2;
                this.vertices[n3++] = n;
                if (s < this.minX) {
                    this.minX = s;
                }
                if (s > this.maxX) {
                    this.maxX = s;
                }
                if (n2 < this.minY) {
                    this.minY = n2;
                }
                if (n2 <= this.maxY) continue;
                this.maxY = n2;
            }
            this.sizeX = this.maxX - this.minX + 1;
            this.sizeY = this.maxY - this.minY + 1;
            s = dataInputStream.readShort();
            this.triangles = new short[s * 4];
            n2 = 0;
            n = 0;
            while (n < s) {
                this.triangles[n2++] = (short)(dataInputStream.readShort() * 3);
                this.triangles[n2++] = (short)(dataInputStream.readShort() * 3);
                this.triangles[n2++] = (short)(dataInputStream.readShort() * 3);
                this.triangles[n2++] = dataInputStream.readByte();
                ++n;
            }
            dataInputStream.close();
        }
        catch (Exception exception) {}
    }

    private void computePlanes() {
        this.planes = new float[this.triangles.length];
        Vec3f vec3f = new Vec3f();
        Vec3f vec3f2 = new Vec3f();
        Vec3f vec3f3 = new Vec3f();
        int n = 0;
        int n2 = 0;
        while (n2 < this.triangles.length) {
            int n3 = this.triangles[n2++];
            int n4 = this.triangles[n2++];
            int n5 = this.triangles[n2++];
            short s = this.triangles[n2++];
            float f = this.vertices[n3++];
            float f2 = this.vertices[n3++];
            float f3 = this.vertices[n3];
            float f4 = this.vertices[n4++];
            float f5 = this.vertices[n4++];
            float f6 = this.vertices[n4];
            float f7 = this.vertices[n5++];
            float f8 = this.vertices[n5++];
            float f9 = this.vertices[n5];
            vec3f.set(f, f2, f3);
            vec3f2.set(f4 - f, f5 - f2, f6 - f3);
            vec3f3.set(f7 - f, f8 - f2, f9 - f3);
            vec3f2.cross(vec3f3);
            vec3f2.normalize();
            this.planes[n++] = vec3f2.x;
            this.planes[n++] = vec3f2.y;
            this.planes[n++] = vec3f2.z;
            this.planes[n++] = -vec3f2.dot(vec3f);
        }
    }

    private void readGrid() {
        try {
            DataInputStream dataInputStream = Resources.openStream(-2147483621, "r");
            this.gridCols = dataInputStream.readShort();
            this.gridRows = dataInputStream.readShort();
            this.grid = new int[this.gridCols * this.gridRows][];
            int n = 0;
            while (n < this.gridCols * this.gridRows) {
                int n2 = dataInputStream.readShort();
                if (n2 > 0) {
                    this.grid[n] = new int[n2];
                    int n3 = 0;
                    while (n3 < n2) {
                        this.grid[n][n3] = dataInputStream.readShort();
                        ++n3;
                    }
                }
                ++n;
            }
        }
        catch (Exception exception) {}
    }

    private int gridCell(int n, int n2) {
        n -= this.minX;
        n2 -= this.minY;
        n = n * this.gridCols / this.sizeX;
        n2 = n2 * this.gridRows / this.sizeY;
        return n2 * this.gridCols + n;
    }

    public int findTriangle(int[] nArray) {
        int n = nArray[0];
        int n2 = nArray[1];
        int[] nArray2 = this.grid[this.gridCell(n, n2)];
        int n3 = nArray2.length;
        int n4 = 0;
        while (n4 < n3) {
            int n7 = nArray2[n4];
            short s3 = this.triangles[n7++];
            short s2 = this.triangles[n7++];
            int ax = this.vertices[s3];
            int ay = this.vertices[s3 + 1];
            int bx = this.vertices[s2];
            int by = this.vertices[s2 + 1];
            if ((n - ax) * (ay - by) + (n2 - ay) * (bx - ax) >= 0) {
                short s = this.triangles[n7];
                ax = this.vertices[s];
                ay = this.vertices[s + 1];
                if ((n - bx) * (by - ay) + (n2 - by) * (ax - bx) >= 0) {
                    bx = this.vertices[s3];
                    by = this.vertices[s3 + 1];
                    if ((n - ax) * (ay - by) + (n2 - ay) * (bx - ax) >= 0) {
                        this.lastX = n;
                        this.lastY = n2;
                        return n7 - 2;
                    }
                }
            }
            ++n4;
        }
        return -1;
    }

    public int sampleSurface(int n, int[] nArray, float[] fArray) {
        if (n != -1) {
            float f;
            fArray[0] = this.planes[n++];
            fArray[1] = this.planes[n++];
            fArray[2] = this.planes[n++];
            short s = this.triangles[n];
            fArray[3] = f = this.planes[n++];
            float f2 = fArray[0];
            float f3 = fArray[1];
            float f4 = fArray[2];
            float f5 = this.lastX;
            float f6 = this.lastY;
            float f7 = f2 * f5;
            float f8 = f3 * f6;
            float f9 = -(f + f7 + f8) / f4;
            nArray[0] = this.lastX;
            nArray[1] = this.lastY;
            nArray[2] = (int)f9;
            return s;
        }
        return -1;
    }
}

