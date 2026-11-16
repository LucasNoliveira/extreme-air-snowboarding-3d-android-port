package com.digitalchocolate.eas3d;

import com.mascotcapsule.micro3d.v3.AffineTrans;
import com.mascotcapsule.micro3d.v3.Effect3D;
import com.mascotcapsule.micro3d.v3.Figure;
import com.mascotcapsule.micro3d.v3.FigureLayout;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import com.mascotcapsule.micro3d.v3.Light;
import com.mascotcapsule.micro3d.v3.Texture;
import com.mascotcapsule.micro3d.v3.Util3D;
import com.mascotcapsule.micro3d.v3.Vector3D;
import java.io.DataInputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class World {
    private static int f_l_0 = 4096;
    private TrackSection[] sections;
    private TrackObject[] objects;
    private Camera[] cameras;
    private Figure[] figures;
    private Texture worldTexture;
    private Player player;
    private Entity cameraTarget = new Entity();
    private Light light;
    private Image skyImage;
    private FigureLayout layout;
    private Effect3D effect;
    private Effect3D particleEffect;
    private Graphics3D g3d;
    private Camera chaseCamera;
    private Camera activeCamera;
    private TerrainMesh terrain;
    private int currentSection;
    private int cameraPathIndex;
    private int[] f_l_19 = new int[3];
    private int[] f_l_20 = new int[3];
    private int[] f_l_21 = new int[3];
    private float[] f_l_22 = new float[4];
    private int f_l_23;
    private int[] f_l_24 = new int[3];
    private int[] f_l_25 = new int[3];
    private Vec3f f_l_26 = new Vec3f();
    private Vec3f f_l_27 = new Vec3f();
    private AffineTrans f_l_28 = new AffineTrans();
    private AffineTrans f_l_29 = new AffineTrans();
    private DataInputStream levelStream;
    private Vector3D lightDirection;
    private Vector3D lightDirectionView;
    private Rail[] rails;
    private int[] f_l_34;
    private Camera menuCamera;
    private AffineTrans menuSpin;
    private int menuSpinAngle;
    public Random random = new Random();
    private int particleCursor;
    private int[] particleVertices;
    private int[] particleTexCoords;

    public World() {
        this.g3d = new Graphics3D();
        this.layout = new FigureLayout();
        this.layout.setCenter(GameMIDlet.screenWidth >> 1, GameMIDlet.screenHeight >> 1);
        this.lightDirection = new Vector3D(300, 50, -1000);
        this.lightDirection.unit();
        this.lightDirectionView = new Vector3D(0, 0, -f_l_0);
        this.lightDirectionView.unit();
        this.light = new Light(this.lightDirectionView, 4095, 2400);
        this.effect = new Effect3D(this.light, 0, false, null);
        this.particleEffect = new Effect3D(this.light, 0, true, null);
        this.f_l_29.setIdentity();
    }

    public int loadStepCount() {
        return 9;
    }

    public void loadStep(int n) {
        if (n == 0) {
            try {
                this.skyImage = Resources.loadImage(9, "r");
                this.levelStream = Resources.openStream(-2147483622, "r");
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.readLevelChunk(n, this.levelStream);
    }

    private void readLevelChunk(int n, DataInputStream dataInputStream) {
        try {
            int n2;
            int n3;
            if (n == 0) {
                this.readFigures(dataInputStream);
            }
            if (n == 1) {
                n3 = dataInputStream.readShort();
                this.sections = new TrackSection[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.sections[n2] = new TrackSection();
                    this.sections[n2].read(dataInputStream);
                    ++n2;
                }
            }
            if (n == 3) {
                n3 = dataInputStream.readShort();
                this.objects = new TrackObject[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.objects[n2] = new TrackObject();
                    this.objects[n2].read(dataInputStream);
                    this.objects[n2].f_v_3 = dataInputStream.readByte();
                    ++n2;
                }
            }
            if (n == 4) {
                n3 = dataInputStream.readShort();
                this.cameras = new Camera[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.cameras[n2] = new Camera();
                    this.cameras[n2].read(dataInputStream);
                    this.cameras[n2].setPerspective(20, 3500, 50);
                    ++n2;
                }
                int n4 = dataInputStream.readShort();
                this.rails = new Rail[n4];
                int n5 = 0;
                while (n5 < n4) {
                    this.rails[n5] = new Rail(dataInputStream);
                    ++n5;
                }
                short s = dataInputStream.readShort();
                this.f_l_34 = new int[s * 3];
                int n6 = 0;
                while (n6 < s * 3) {
                    this.f_l_34[n6++] = dataInputStream.readShort();
                    this.f_l_34[n6++] = dataInputStream.readShort();
                    this.f_l_34[n6++] = dataInputStream.readShort();
                }
                dataInputStream.close();
            }
            if (n == 5) {
                this.terrain = new TerrainMesh();
                this.terrain.load();
            }
            if (n == 6) {
                this.chaseCamera = new Camera();
                DataInputStream dataInputStream2 = Resources.openStream(-2147483619, "r");
                this.chaseCamera.readPath(dataInputStream2);
                this.chaseCamera.setPerspective(20, 3500, 50);
            }
            if (n == 7) {
                this.player = new Player(this);
                this.player.loadModels();
                this.selectCamera(0);
                this.placePlayerAt(0);
                this.initParticles();
            }
            if (n == 8) {
                this.player.saveSnapshot();
                this.menuCamera = new Camera();
                Entity entity = new Entity();
                this.menuCamera.setPerspective(20, 3500, 50);
                this.menuCamera.setPosition(0, 270, 60);
                this.menuCamera.lookAt(entity, 0, 0, 4096);
                this.player.setPosition(-80, 0, -120);
                this.menuSpin = new AffineTrans();
            }
        }
        catch (Exception exception) {}
    }

    public void resetLevel() {
        int n = 0;
        while (n < this.sections.length) {
            TrackSection trackSection = this.sections[n];
            int n2 = trackSection.f_g_0;
            int[] nArray = trackSection.f_g_1;
            int n3 = 0;
            while (n3 < n2) {
                int n4 = nArray[n3];
                TrackObject trackObject = this.objects[n4];
                trackObject.f_v_3 &= 0xFFF;
                ++n3;
            }
            ++n;
        }
    }

    private void readFigures(DataInputStream dataInputStream) {
        try {
            int n = dataInputStream.readShort();
            this.figures = new Figure[n];
            this.worldTexture = new Texture(Resources.loadBytes(-2147483641, "r"), true);
            int n2 = 0;
            while (n2 < n) {
                int n3 = dataInputStream.readInt();
                byte[] byArray = new byte[n3];
                int n4 = 0;
                while (n4 < n3) {
                    byArray[n4] = dataInputStream.readByte();
                    ++n4;
                }
                this.figures[n2] = new Figure(byArray);
                this.figures[n2].setTexture(this.worldTexture);
                ++n2;
            }
        }
        catch (Exception exception) {}
    }

    public void selectCamera(int n) {
        this.activeCamera = n == 0 ? this.chaseCamera : this.cameras[n - 1];
        this.layout.setPerspective(this.activeCamera.nearPlane, this.activeCamera.farPlane, this.activeCamera.fieldOfView);
    }

    public Player getPlayer() {
        return this.player;
    }

    public int randomBits(int n) {
        return this.random.nextInt() & n;
    }

    public void update(int n) {
        float f = (float)n / 1000.0f;
        Missions.update(n);
        this.player.getPosition(this.f_l_20);
        this.player.update(f);
        this.player.getPosition(this.f_l_19);
        boolean bl = false;
        if (this.player.getState() == 4 || this.player.getState() == 5) {
            bl = true;
        }
        this.f_l_24[0] = this.f_l_19[0] + this.f_l_20[0] >> 1;
        this.f_l_24[1] = this.f_l_19[1] + this.f_l_20[1] >> 1;
        this.f_l_24[2] = this.f_l_19[2] + this.f_l_20[2] >> 1;
        int n2 = this.terrain.findTriangle(this.f_l_24);
        boolean bl2 = false;
        if (n2 != -1) {
            this.f_l_23 = this.terrain.sampleSurface(n2, this.f_l_21, this.f_l_22);
            if (this.f_l_23 >= 20 && this.f_l_23 <= 30 && this.f_l_24[2] < this.f_l_21[2] - 60) {
                this.player.hitObstacle(this.f_l_20);
            }
        }
        if (!bl2 && (n2 = this.terrain.findTriangle(this.f_l_19)) != -1) {
            this.f_l_23 = this.terrain.sampleSurface(n2, this.f_l_21, this.f_l_22);
            if (this.f_l_23 == 1) {
                if (this.f_l_19[2] < this.f_l_21[2] + 20) {
                    this.player.touchGround();
                    this.player.followGround(this.f_l_21, this.f_l_22);
                    this.m_l_16(this.f_l_26, this.f_l_27);
                    this.player.m_n_7(this.f_l_26, this.f_l_27);
                } else {
                    this.player.leaveGround();
                }
            } else if (this.f_l_23 == 2) {
                this.player.leaveGround();
                if (this.f_l_19[2] < this.f_l_21[2]) {
                    this.player.snapToGround(this.f_l_21, this.f_l_22);
                }
            } else if (this.f_l_23 >= 30) {
                if (this.f_l_19[2] < this.f_l_21[2] - 70 || bl) {
                    this.player.hitObstacle(this.f_l_20);
                } else if (this.f_l_19[2] < this.f_l_21[2]) {
                    this.player.m_n_37();
                    this.player.followGround(this.f_l_21, this.f_l_22);
                }
            } else if (this.f_l_23 >= 20) {
                if (this.f_l_19[2] < this.f_l_21[2] - 60 || bl) {
                    this.player.hitObstacle(this.f_l_20);
                } else if (this.f_l_19[2] < this.f_l_21[2]) {
                    this.player.followGround(this.f_l_21, this.f_l_22);
                    this.player.enterRail(this.f_l_23);
                    Rail rail = this.rails[this.f_l_23 - 20];
                    rail.projectOnto(this.f_l_21, this.player.getVelocity());
                    this.player.setPosition(this.f_l_21[0], this.f_l_21[1], this.f_l_21[2]);
                }
            }
        }
        this.player.setSecondaryPosition(this.f_l_21);
        this.m_l_25(this.currentSection);
    }

    public void respawnPlayer() {
        int n = this.nearestSection(this.player);
        this.placePlayerAt((n >> 1) - 1);
    }

    public void placePlayerAt(int n) {
        int n2 = n * 3;
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 > this.f_l_34.length - 3) {
            n2 = this.f_l_34.length - 3;
        }
        this.player.setPosition(this.f_l_34[n2], this.f_l_34[n2 + 1], this.f_l_34[n2 + 2] - 100);
        this.f_l_20[0] = this.f_l_34[n2];
        this.f_l_20[1] = this.f_l_34[n2 + 1];
        this.f_l_20[2] = this.f_l_34[n2 + 2] - 100;
        this.cameraPathIndex = this.nearestPathPoint(this.chaseCamera, this.player);
        this.cameraPathIndex = this.updateChaseCamera(this.chaseCamera, this.player, this.cameraPathIndex);
        this.currentSection = this.nearestSection(this.chaseCamera);
        this.m_l_16(this.f_l_26, this.f_l_27);
        this.player.launch(this.f_l_26);
    }

    private void m_l_16(Vec3f vec3f, Vec3f vec3f2) {
        this.chaseCamera.getPathPoint(this.cameraPathIndex, this.f_l_24);
        vec3f2.x = this.f_l_24[0];
        vec3f2.y = this.f_l_24[1];
        vec3f2.z = this.f_l_24[2];
        this.chaseCamera.getPathPoint(this.cameraPathIndex + 3, this.f_l_25);
        vec3f.x = this.f_l_25[0] - this.f_l_24[0];
        vec3f.y = this.f_l_25[1] - this.f_l_24[1];
        vec3f.z = this.f_l_25[2] - this.f_l_24[2];
        vec3f.normalizeCoarse();
    }

    private void m_l_25(int n) {
        if (this.player.getState() == 4) {
            return;
        }
        int n2 = n + 2;
        if (n2 > this.sections.length) {
            n2 = this.sections.length;
        }
        int n3 = n;
        while (n3 < n2) {
            TrackSection trackSection = this.sections[n3];
            int n4 = trackSection.f_g_0;
            int[] nArray = trackSection.f_g_1;
            int n5 = 0;
            while (n5 < n4) {
                int n6 = nArray[n5];
                TrackObject trackObject = this.objects[n6];
                if (trackObject.f_v_3 == 1) {
                    if (trackObject.distanceTo(this.player) < 200) {
                        trackObject.f_v_3 |= 0x1000;
                        Missions.onPlayerAction(16);
                        this.player.addBoost();
                    }
                } else if (trackObject.f_v_3 == 2 && trackObject.distanceTo(this.player) < 250) {
                    trackObject.f_v_3 |= 0x1000;
                    Missions.onPlayerAction(15);
                    this.player.fillBoost();
                }
                ++n5;
            }
            ++n3;
        }
    }

    public boolean reachedFinish() {
        return this.currentSection == this.sections.length - 2;
    }

    public void paint(Graphics graphics) {
        int n;
        this.paintSky(graphics);
        this.g3d.bind(graphics);
        if (this.activeCamera == this.chaseCamera) {
            if (this.activeCamera.distanceTo2D(this.player) > 5000) {
                this.cameraPathIndex = this.nearestPathPoint(this.chaseCamera, this.player);
                this.currentSection = this.nearestSection(this.chaseCamera);
            }
            this.cameraPathIndex = this.updateChaseCamera(this.chaseCamera, this.player, this.cameraPathIndex);
            this.currentSection = this.nearestSectionAround(this.chaseCamera, this.currentSection);
        }
        if ((n = this.currentSection + 4) > this.sections.length) {
            n = this.sections.length;
        }
        AffineTrans affineTrans = this.activeCamera.getTransform();
        int n2 = this.lightDirection.x;
        int n3 = this.lightDirection.y;
        int n4 = this.lightDirection.z;
        this.lightDirectionView.x = (n2 * affineTrans.m00 >> 12) + (n3 * affineTrans.m01 >> 12) + (n4 * affineTrans.m02 >> 12);
        this.lightDirectionView.y = (n2 * affineTrans.m01 >> 12) + (n3 * affineTrans.m11 >> 12) + (n4 * affineTrans.m12 >> 12);
        this.lightDirectionView.z = (n2 * affineTrans.m02 >> 12) + (n3 * affineTrans.m21 >> 12) + (n4 * affineTrans.m22 >> 12);
        this.light.setDirection(this.lightDirectionView);
        int n5 = n - 1;
        while (n5 >= this.currentSection) {
            TrackSection trackSection = this.sections[n5];
            int n6 = this.activeCamera.distanceTo(trackSection);
            int n7 = trackSection.m_v_0(n6);
            this.f_l_28.set(affineTrans);
            this.f_l_28.mul(trackSection.getTransform());
            this.layout.setAffineTrans(this.f_l_28);
            this.g3d.renderFigure(this.figures[n7], 0, 0, this.layout, this.effect);
            int n8 = trackSection.f_g_0;
            int[] nArray = trackSection.f_g_1;
            int n9 = 0;
            while (n9 < n8) {
                int n10 = nArray[n9];
                TrackObject trackObject = this.objects[n10];
                if (trackObject.f_v_3 < 4096) {
                    n7 = trackObject.m_v_0(n6);
                    this.f_l_28.set(affineTrans);
                    this.f_l_28.mul(trackObject.getTransform());
                    this.layout.setAffineTrans(this.f_l_28);
                    this.g3d.renderFigure(this.figures[n7], 0, 0, this.layout, this.particleEffect);
                }
                ++n9;
            }
            --n5;
        }
        if (this.f_l_23 == 1) {
            this.f_l_28.set(affineTrans);
            this.f_l_28.mul(this.player.getSecondaryTransform());
            this.layout.setAffineTrans(this.f_l_28);
            this.g3d.renderFigure(this.player.secondaryFigure, 0, 0, this.layout, this.particleEffect);
        }
        this.f_l_28.set(affineTrans);
        this.f_l_28.mul(this.player.getTransform());
        this.layout.setAffineTrans(this.f_l_28);
        this.g3d.renderFigure(this.player.bodyFigure, 0, 0, this.layout, this.effect);
        this.paintParticles(affineTrans);
        this.g3d.flush();
        this.g3d.release(graphics);
    }

    private void paintParticles(AffineTrans affineTrans) {
        this.player.getPosition(this.f_l_24);
        int n = this.f_l_24[0] - 1024;
        int n2 = this.f_l_24[1] - 1024;
        int n3 = this.f_l_24[2];
        int n4 = this.particleCursor * 3;
        int n5 = 0;
        while (n5 < 10) {
            this.particleVertices[n4++] = n + this.randomBits(2047);
            this.particleVertices[n4++] = n2 + this.randomBits(2047);
            this.particleVertices[n4++] = n3 + this.randomBits(2047);
            ++n5;
        }
        this.particleCursor += 10;
        if (this.particleCursor >= 190) {
            this.particleCursor = 0;
        }
        n4 = 0;
        int n6 = 2;
        while (n6 < 600) {
            int n7 = n6;
            this.particleVertices[n7] = this.particleVertices[n7] - 20;
            n6 += 3;
        }
        this.f_l_28.set(affineTrans);
        this.f_l_28.mul(this.f_l_29);
        this.layout.setAffineTrans(this.f_l_28);
        this.g3d.renderPrimitives(this.worldTexture, 0, 0, this.layout, this.particleEffect, 83898432, 200, this.particleVertices, this.particleVertices, this.particleTexCoords, this.particleVertices);
    }

    private void initParticles() {
        int n = 0;
        this.particleVertices = new int[600];
        int n2 = 0;
        while (n2 < 200) {
            this.particleVertices[n++] = this.randomBits(2047) - 1024;
            this.particleVertices[n++] = this.randomBits(2047) - 1024;
            this.particleVertices[n++] = this.randomBits(2047) - 1024;
            ++n2;
        }
        this.particleTexCoords = new int[1600];
        n = 0;
        int n3 = 0;
        while (n3 < 200) {
            this.particleTexCoords[n++] = 20;
            this.particleTexCoords[n++] = 20;
            this.particleTexCoords[n++] = 0;
            this.particleTexCoords[n++] = 114;
            this.particleTexCoords[n++] = 243;
            this.particleTexCoords[n++] = 126;
            this.particleTexCoords[n++] = 255;
            this.particleTexCoords[n++] = 0;
            ++n3;
        }
    }

    public void updateMenuScene(int n) {
        this.menuSpinAngle = this.menuSpinAngle + n & 0x1FFE;
        this.menuSpin.setRotationZ(this.menuSpinAngle >> 1);
        boolean bl = false;
        int n2 = this.player.posX;
        n2 = Settings.menuPage == 4 || Settings.menuPage == 3 ? Math.max(n2 - (n >> 3), -(80 + GameMIDlet.screenWidth)) : Math.min(n2 + (n >> 3), -80);
        this.player.setPosition(n2, this.player.posY, this.player.posZ);
    }

    public void paintMenuScene(Graphics graphics) {
        this.g3d.bind(graphics);
        AffineTrans affineTrans = this.menuCamera.getTransform();
        int n = this.lightDirection.x;
        int n2 = this.lightDirection.y;
        int n3 = this.lightDirection.z;
        this.lightDirectionView.x = (n * affineTrans.m00 >> 12) + (n2 * affineTrans.m01 >> 12) + (n3 * affineTrans.m02 >> 12);
        this.lightDirectionView.y = (n * affineTrans.m01 >> 12) + (n2 * affineTrans.m11 >> 12) + (n3 * affineTrans.m12 >> 12);
        this.lightDirectionView.z = (n * affineTrans.m02 >> 12) + (n2 * affineTrans.m21 >> 12) + (n3 * affineTrans.m22 >> 12);
        this.light.setDirection(this.lightDirectionView);
        this.f_l_28.set(affineTrans);
        AffineTrans affineTrans2 = this.player.getTransform();
        affineTrans2.mul(this.menuSpin);
        this.f_l_28.mul(affineTrans2);
        this.layout.setAffineTrans(this.f_l_28);
        this.g3d.renderFigure(this.player.bodyFigure, 0, 0, this.layout, this.effect);
        this.paintParticles(affineTrans);
        this.g3d.flush();
        this.g3d.release(graphics);
    }

    private void paintSky(Graphics graphics) {
        AffineTrans affineTrans = this.activeCamera.getTransform();
        this.f_l_26.set((float)affineTrans.m20 / 4096.0f, (float)affineTrans.m21 / 4096.0f, (float)affineTrans.m22 / 4096.0f);
        int n = 20 + (int)(this.f_l_26.z * 40.0f);
        if (n < 0) {
            n = 0;
        }
        this.f_l_27.set(1.0f, 0.0f, 0.0f);
        float f = this.f_l_26.dot(this.f_l_27);
        this.f_l_26.cross(this.f_l_27);
        int n2 = this.skyImage.getWidth();
        int n3 = this.skyImage.getHeight();
        int n4 = (int)this.skyOffset(f, this.f_l_26);
        int n5 = n4 & 0x7F;
        if (n5 > 0) {
            n5 -= n2;
        }
        graphics.setColor(43, 136, 230);
        graphics.fillRect(0, 0, GameMIDlet.screenWidth, n);
        while (n5 < GameMIDlet.screenWidth) {
            graphics.drawImage(this.skyImage, n5, n, 20);
            n5 += n2;
        }
        graphics.setColor(253, 253, 253);
        int n6 = n + n3;
        int n7 = GameMIDlet.screenHeight - n6;
        if (n7 > 0) {
            graphics.fillRect(0, n6, GameMIDlet.screenWidth, n7);
        }
    }

    private float skyOffset(float f, Vec3f vec3f) {
        float f2 = 256.0f * this.acosApprox(f) / (float)Math.PI;
        if (vec3f.z > 0.0f) {
            f2 = 512.0f - f2;
        }
        return f2;
    }

    private float acosApprox(float f) {
        if (f >= 0.9f) {
            return 4.510268f * (1.0f - f);
        }
        if (f <= -0.9f) {
            return (float)Math.PI - 4.510268f * (1.0f + f);
        }
        float f2 = f * f;
        float f3 = f * f2;
        float f4 = f2 * f3;
        float f5 = f2 * f4;
        float f6 = f2 * f5;
        float f7 = f2 * f6;
        float f8 = f2 * f7;
        float f9 = f2 * f8;
        float f10 = f2 * f9;
        float f11 = f + 0.16666667f * f3 + 0.075f * f4 + 0.04464286f * f5 + 0.030381944f * f6 + 0.022372158f * f7 + 0.017352764f * f8 + 0.013964844f * f9 + 0.011551801f * f10;
        return 1.5707964f - f11;
    }

    private int updateChaseCamera(Camera camera, Entity entity, int n) {
        camera.moveToPathPoint(n);
        int n2 = camera.distanceTo(entity);
        int n3 = n;
        int n4 = n + 5;
        int n5 = n - 5;
        while (n5 < n4) {
            camera.moveToPathPoint(n5);
            int n6 = camera.distanceTo(entity);
            if (n6 < n2) {
                n3 = n5;
                n2 = n6;
            }
            ++n5;
        }
        this.player.getPosition(this.f_l_24);
        float f = this.f_l_24[0];
        float f2 = this.f_l_24[1];
        float f3 = this.f_l_24[2];
        camera.getPathPoint(n3, this.f_l_24);
        float f4 = this.f_l_24[0];
        float f5 = this.f_l_24[1];
        float f6 = this.f_l_24[2];
        camera.getPathPoint(n3 + 1, this.f_l_24);
        float f7 = this.f_l_24[0];
        float f8 = this.f_l_24[1];
        float f9 = this.f_l_24[2];
        float f10 = f7 - f4;
        float f11 = f8 - f5;
        float f12 = f9 - f6;
        float f13 = Util3D.sqrt((int)((int)(f10 * f10 + f11 * f11 + f12 * f12)));
        float f14 = ((f - f4) * (f7 - f4) + (f2 - f5) * (f8 - f5) + (f3 - f6) * (f9 - f6)) / (f13 * f13);
        if (n3 > camera.pathLength() - 20) {
            n3 = camera.pathLength() - 20;
        }
        camera.getPathPointLerp(n3 - 10, f14, this.f_l_24);
        camera.setPosition(this.f_l_24[0], this.f_l_24[1], this.f_l_24[2]);
        camera.getPathPointLerp(n3 + 10, f14, this.f_l_25);
        float f15 = 0.6f;
        float f16 = 0.4f;
        float f17 = 0.8f;
        float f18 = 0.2f;
        float f19 = f * f15 + f16 * (float)this.f_l_25[0];
        float f20 = f2 * f15 + f16 * (float)this.f_l_25[1];
        float f21 = f3 * f17 + f18 * (float)(this.f_l_25[2] - 150);
        this.cameraTarget.setPosition((int)f19, (int)f20, (int)f21);
        this.chaseCamera.lookAt(this.cameraTarget, 0, 0, 4096);
        return n3;
    }

    private int nearestPathPoint(Camera camera, Entity entity) {
        int n = Integer.MAX_VALUE;
        int n2 = 0;
        int n3 = 0;
        while (n3 < camera.pathLength()) {
            camera.moveToPathPoint(n3);
            int n4 = camera.distanceTo(entity);
            if (n4 < n) {
                n2 = n3;
                n = n4;
            }
            ++n3;
        }
        return n2;
    }

    private int nearestSectionAround(Entity entity, int n) {
        TrackSection trackSection = this.sections[n];
        int n2 = entity.distanceTo2D(trackSection);
        int n3 = n + 1;
        if (n3 > this.sections.length - 1) {
            n3 = this.sections.length - 1;
        }
        trackSection = this.sections[n3];
        int n4 = entity.distanceTo2D(trackSection);
        int n5 = n - 1;
        if (n5 < 0) {
            n5 = 0;
        }
        trackSection = this.sections[n5];
        int n6 = entity.distanceTo2D(trackSection);
        int n7 = n;
        if (n4 < n2) {
            n7 = n3;
            n2 = n4;
        }
        if (n6 < n2) {
            n7 = n5;
        }
        return n7;
    }

    private int nearestSection(Entity entity) {
        int n = Integer.MAX_VALUE;
        int n2 = 0;
        int n3 = 0;
        while (n3 < this.sections.length) {
            TrackSection trackSection = this.sections[n3];
            int n4 = entity.distanceTo2D(trackSection);
            if (n4 < n) {
                n = n4;
                n2 = n3;
            }
            ++n3;
        }
        return n2;
    }
}

