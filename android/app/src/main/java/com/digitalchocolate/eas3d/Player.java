package com.digitalchocolate.eas3d;

import com.mascotcapsule.micro3d.v3.ActionTable;
import com.mascotcapsule.micro3d.v3.AffineTrans;
import com.mascotcapsule.micro3d.v3.Figure;
import com.mascotcapsule.micro3d.v3.Texture;
import com.mascotcapsule.micro3d.v3.Util3D;

public class Player
extends Entity {
    private int state;
    private int steerInput;
    protected Figure bodyFigure;
    protected Figure secondaryFigure;
    private ActionTable[] animations;
    private int animation;
    private float animFrame;
    private boolean animLoops;
    private Vec3f smoothedNormal;
    public Vec3f groundNormal;
    private Vec3f f_n_10;
    private Vec3f f_n_11;
    private Vec3f f_n_12;
    private Vec3f f_n_13;
    private Vec3f tmpVec;
    private Vec3f f_n_15;
    private Vec3f f_n_16;
    private Vec3f f_n_17;
    private Vec3f velocity;
    private Vec3f f_n_19;
    private Vec3f acceleration;
    private float maxSpeed;
    public float boost = 0.0f;
    private AffineTrans secondaryTransform;
    private AffineTrans trickRotation;
    private AffineTrans renderTransform;
    private float trickProgress;
    private int railBalance;
    private int railDrift;
    private float railDriftTimer;
    private float crashTimer;
    private World world;
    private boolean grabReleased;
    private boolean spinMirrored;
    private AffineTrans savedTransform = new AffineTrans();
    private AffineTrans savedTrickRotation = new AffineTrans();
    private float savedAnimFrame;
    private int f_n_37;
    private int savedPosX;
    private int savedPosY;
    private int savedPosZ;

    public Player(World world) {
        this.f_n_11 = new Vec3f();
        this.f_n_12 = new Vec3f();
        this.f_n_13 = new Vec3f();
        this.f_n_10 = new Vec3f();
        this.velocity = new Vec3f(700.0f, 0.0f, 0.0f);
        this.f_n_19 = new Vec3f(700.0f, 0.0f, 0.0f);
        this.acceleration = new Vec3f(0.0f, 0.0f, 0.0f);
        this.groundNormal = new Vec3f(0.0f, 0.0f, 1.0f);
        this.smoothedNormal = new Vec3f(0.0f, 0.0f, 1.0f);
        this.tmpVec = new Vec3f();
        this.f_n_15 = new Vec3f();
        this.f_n_16 = new Vec3f();
        this.f_n_17 = new Vec3f();
        this.secondaryTransform = new AffineTrans();
        this.secondaryTransform.setIdentity();
        this.trickRotation = new AffineTrans();
        this.renderTransform = new AffineTrans();
        this.trickRotation.setIdentity();
        this.maxSpeed = 700.0f;
        this.world = world;
        this.updateOrientation(1.0f);
    }

    public void loadModels() {
        try {
            this.bodyFigure = new Figure(Resources.loadBytes(-2147483618, "r"));
            this.secondaryFigure = new Figure(Resources.loadBytes(-2147483617, "r"));
            this.animations = new ActionTable[12];
            this.animations[0] = new ActionTable(Resources.loadBytes(-2147483613, "r"));
            this.animations[1] = new ActionTable(Resources.loadBytes(-2147483606, "r"));
            this.animations[2] = new ActionTable(Resources.loadBytes(-2147483605, "r"));
            this.animations[7] = new ActionTable(Resources.loadBytes(-2147483610, "r"));
            this.animations[8] = new ActionTable(Resources.loadBytes(-2147483604, "r"));
            this.animations[9] = new ActionTable(Resources.loadBytes(-2147483607, "r"));
            this.animations[11] = new ActionTable(Resources.loadBytes(-2147483608, "r"));
            this.animations[10] = new ActionTable(Resources.loadBytes(-2147483615, "r"));
            this.animations[3] = new ActionTable(Resources.loadBytes(-2147483612, "r"));
            this.animations[4] = new ActionTable(Resources.loadBytes(-2147483614, "r"));
            this.animations[5] = new ActionTable(Resources.loadBytes(-2147483609, "r"));
            this.animations[6] = new ActionTable(Resources.loadBytes(-2147483611, "r"));
            Texture texture = new Texture(Resources.loadBytes(-2147483640, "r"), true);
            this.bodyFigure.setTexture(texture);
        }
        catch (Exception exception) {}
    }

    public void keyPressed(int n, int n2) {
        if (n2 == 2) {
            this.setSteer(1);
        } else if (n2 == 8) {
            this.jump();
        } else if (n2 == 5) {
            this.setSteer(2);
        } else if (n == 49) {
            this.startTrick(7);
        } else if (n == 50) {
            this.startTrick(8);
        } else if (n == 51) {
            this.startTrick(9);
        } else if (n == 55) {
            this.startTrick(10);
        } else if (n == 57) {
            this.startTrick(11);
        }
    }

    public void keyReleased(int n, int n2) {
        if (n2 == 2) {
            this.setSteer(0);
        } else if (n2 == 5) {
            this.setSteer(0);
        } else if (n == 49) {
            this.releaseGrab();
        } else if (n == 50) {
            this.releaseGrab();
        } else if (n == 51) {
            this.releaseGrab();
        }
    }

    private void releaseAllInput() {
        if (this.steerInput != 0) {
            this.setSteer(0);
        }
        if (this.animation == 7 || this.animation == 8 || this.animation == 9) {
            this.releaseGrab();
        }
    }

    public void setSteer(int n) {
        this.steerInput = n;
        if (this.animation <= 2 && this.state == 0) {
            if (this.steerInput == 1) {
                this.setAnimation(1);
                Missions.onPlayerAction(1);
            } else if (this.steerInput == 2) {
                this.setAnimation(2);
                Missions.onPlayerAction(2);
            } else if (this.steerInput == 0) {
                this.setAnimation(0);
            }
        }
    }

    public synchronized void update(float f) {
        this.maxSpeed = 700.0f + 400.0f * this.boost;
        if (this.state == 0) {
            if (this.steerInput == 1) {
                this.steer(-1000.0f * f);
            } else if (this.steerInput == 2) {
                this.steer(1000.0f * f);
            }
        } else if (this.state == 2) {
            this.updateRailBalance(this.steerInput, f);
        }
        this.boost -= 0.1f * f;
        if (this.boost < 0.0f) {
            this.boost = 0.0f;
        }
        this.velocity.z -= 700.0f * f;
        this.acceleration.scale(f);
        this.velocity.add(this.acceleration);
        this.tmpVec.copyFrom(this.velocity);
        this.tmpVec.scale(f);
        this.transform.m03 += (int)this.tmpVec.x;
        this.transform.m13 += (int)this.tmpVec.y;
        this.transform.m23 += (int)this.tmpVec.z;
        this.updateOrientation(f);
        this.updateAnimation(f);
    }

    private void updateAnimation(float f) {
        int n = (int)((double)this.animFrame * 65536.0);
        this.bodyFigure.setPosture(this.animations[this.animation], 0, n);
        float f2 = (float)this.animations[this.animation].getNumFrames(0) / 65536.0f;
        this.animFrame += 25.0f * f;
        boolean bl = false;
        if (this.animFrame > f2 - 1.0f) {
            if (this.animLoops) {
                this.animFrame = 0.0f;
            } else {
                this.animFrame = f2 - 1.0f;
                bl = true;
            }
        }
        if (this.state == 5) {
            this.updateFinished(f);
        } else if (this.animation >= 7 && this.animation <= 9) {
            this.updateGrab(bl);
        } else if (this.animation == 10) {
            this.updateBackFlip(f);
        } else if (this.animation == 11) {
            this.updateHelicopter(f);
        } else if (this.state == 4) {
            this.updateCrash(f);
        } else if (this.state == 2) {
            this.updateRailLean(f);
        } else if (this.animation <= 2) {
            this.updateRideLean(f);
        }
    }

    private void updateBackFlip(float f) {
        this.trickProgress += f * 0.7f;
        int n = (int)(this.trickProgress * 4096.0f);
        this.trickRotation.rotationX(-n);
        if (this.trickProgress > 1.0f) {
            this.finishTrick();
        }
    }

    private void updateHelicopter(float f) {
        this.trickProgress += f;
        int n = this.spinMirrored ? (int)(-this.trickProgress * 4096.0f) : (int)(this.trickProgress * 4096.0f);
        this.trickRotation.rotationZ(n);
        if (this.trickProgress > 1.0f) {
            this.finishTrick();
        }
    }

    private void updateGrab(boolean bl) {
        if (this.grabReleased && bl) {
            this.finishTrick();
        }
    }

    private void updateCrash(float f) {
        this.brake(f);
        int n = (int)(this.trickProgress * 4096.0f);
        this.trickRotation.rotationY(-n);
        this.trickProgress += f;
        if (this.trickProgress > 0.25f) {
            this.trickProgress = 0.25f;
        }
        this.crashTimer += f;
        if (this.crashTimer > 2.0f) {
            this.world.respawnPlayer();
        }
    }

    private void updateRailLean(float f) {
        this.trickProgress += f;
        if (this.trickProgress > 0.13f) {
            this.trickProgress = 0.13f;
        }
        int n = (int)(this.trickProgress * 4096.0f);
        this.trickRotation.rotationZ(-n);
    }

    private void updateRideLean(float f) {
        this.trickProgress = this.trickProgress > 0.0f ? (this.trickProgress -= f) : 0.0f;
        int n = (int)(this.trickProgress * 4096.0f);
        this.trickRotation.rotationZ(-n);
    }

    private void updateFinished(float f) {
        this.brake(f);
    }

    private void brake(float f) {
        this.tmpVec.copyFrom(this.velocity);
        float f2 = f * 5.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.tmpVec.scale(-f2);
        this.tmpVec.z = 0.0f;
        this.velocity.add(this.tmpVec);
    }

    public AffineTrans getTransform() {
        this.renderTransform.set(this.transform);
        this.renderTransform.mul(this.trickRotation);
        return this.renderTransform;
    }

    public void addBoost() {
        this.boost += 0.2f;
        if (this.boost > 1.0f) {
            this.boost = 1.0f;
        }
    }

    public void fillBoost() {
        this.boost = 1.0f;
    }

    private void steer(float f) {
        int n = (int)f & 0xFFF;
        n = -n;
        float f2 = (float)Util3D.cos((int)n) / 4096.0f;
        float f3 = (float)Util3D.sin((int)n) / 4096.0f;
        float f4 = 1.0f - f2;
        this.groundNormal.normalize();
        float f5 = this.groundNormal.x;
        float f6 = this.groundNormal.y;
        float f7 = this.groundNormal.z;
        float f8 = f4 * f5 * f5 + f2;
        float f9 = f4 * f5 * f6 - f3 * f7;
        float f10 = f4 * f5 * f7 + f3 * f6;
        float f11 = f4 * f5 * f6 + f3 * f7;
        float f12 = f4 * f6 * f6 + f2;
        float f13 = f4 * f6 * f7 - f3 * f5;
        float f14 = f4 * f5 * f7 - f3 * f6;
        float f15 = f4 * f6 * f7 + f3 * f5;
        float f16 = f4 * f7 * f7 + f2;
        float f17 = this.velocity.length();
        this.velocity.normalize();
        f5 = this.velocity.x;
        f6 = this.velocity.y;
        f7 = this.velocity.z;
        float f18 = f5 * f8 + f6 * f9 + f7 * f10;
        float f19 = f5 * f11 + f6 * f12 + f7 * f13;
        float f20 = f5 * f14 + f6 * f15 + f7 * f16;
        this.velocity.set(f18, f19, f20);
        this.velocity.scale(f17);
    }

    public void snapToGround(int[] nArray, float[] fArray) {
        this.setPosition(nArray[0], nArray[1], nArray[2]);
        this.groundNormal.set(fArray[0], fArray[1], fArray[2]);
        this.removeNormalVelocity();
    }

    public void followGround(int[] nArray, float[] fArray) {
        this.setPosition(nArray[0], nArray[1], nArray[2]);
        this.groundNormal.set(fArray[0], fArray[1], fArray[2]);
        float f = this.velocity.length();
        this.tmpVec.copyFrom(this.velocity);
        this.tmpVec.normalizeCoarse();
        this.f_n_15.copyFrom(this.smoothedNormal);
        this.f_n_15.cross(this.tmpVec);
        this.f_n_15.normalizeCoarse();
        this.velocity.copyFrom(this.f_n_12);
        this.velocity.cross(this.groundNormal);
        this.velocity.normalizeCoarse();
        this.velocity.scale(f);
        this.clampSpeed();
    }

    public void m_n_7(Vec3f vec3f, Vec3f vec3f2) {
        this.f_n_17.copyFrom(vec3f);
        this.f_n_16.copyFrom(vec3f2);
        float f = vec3f.dot(this.velocity);
        if (f > 0.0f) {
            this.acceleration.copyFrom(this.velocity);
            this.acceleration.normalizeCoarse();
            this.acceleration.scale(f);
            this.acceleration.add(this.tmpVec);
        } else {
            this.acceleration.set(0.0f, 0.0f, 0.0f);
        }
    }

    private void removeNormalVelocity() {
        float f = -this.groundNormal.dot(this.velocity);
        this.tmpVec.copyFrom(this.groundNormal);
        this.tmpVec.normalize();
        this.tmpVec.scale(f);
        this.velocity.add(this.tmpVec);
    }

    private void clampSpeed() {
        float f = this.velocity.length();
        if (f > this.maxSpeed) {
            f = this.maxSpeed;
        }
        this.velocity.normalizeCoarse();
        this.velocity.scale(f);
    }

    public Vec3f getVelocity() {
        return this.velocity;
    }

    public int getState() {
        return this.state;
    }

    private void updateOrientation(float f) {
        if ((f *= 10.0f) > 1.0f) {
            f = 1.0f;
        }
        this.f_n_10.copyFrom(this.groundNormal);
        this.f_n_10.sub(this.smoothedNormal);
        this.f_n_10.scale(f);
        this.smoothedNormal.add(this.f_n_10);
        this.smoothedNormal.normalizeCoarse();
        if ((this.state == 4 || this.state == 5) && this.velocity.length() < 200.0f) {
            this.tmpVec.copyFrom(this.f_n_19);
        } else {
            this.f_n_19.copyFrom(this.velocity);
            this.tmpVec.copyFrom(this.velocity);
        }
        this.tmpVec.normalizeCoarse();
        this.f_n_12.copyFrom(this.smoothedNormal);
        this.f_n_12.cross(this.tmpVec);
        this.f_n_12.normalizeCoarse();
        this.f_n_13.copyFrom(this.f_n_12);
        this.f_n_13.cross(this.smoothedNormal);
        this.f_n_13.normalizeCoarse();
        this.f_n_11.copyFrom(this.f_n_12);
        this.f_n_11.cross(this.f_n_13);
        this.f_n_11.normalizeCoarse();
        int n = (int)(this.f_n_12.x * 4096.0f);
        int n2 = (int)(this.f_n_12.y * 4096.0f);
        int n3 = (int)(this.f_n_12.z * 4096.0f);
        this.transform.m00 = n;
        this.transform.m10 = n2;
        this.transform.m20 = n3;
        this.secondaryTransform.m00 = n;
        this.secondaryTransform.m10 = n2;
        this.secondaryTransform.m20 = n3;
        n = (int)(this.f_n_13.x * -4096.0f);
        n2 = (int)(this.f_n_13.y * -4096.0f);
        n3 = (int)(this.f_n_13.z * -4096.0f);
        this.transform.m01 = n;
        this.transform.m11 = n2;
        this.transform.m21 = n3;
        this.secondaryTransform.m01 = n;
        this.secondaryTransform.m11 = n2;
        this.secondaryTransform.m21 = n3;
        n = (int)(this.f_n_11.x * -4096.0f);
        n2 = (int)(this.f_n_11.y * -4096.0f);
        n3 = (int)(this.f_n_11.z * -4096.0f);
        this.transform.m02 = n;
        this.transform.m12 = n2;
        this.transform.m22 = n3;
        this.secondaryTransform.m02 = n;
        this.secondaryTransform.m12 = n2;
        this.secondaryTransform.m22 = n3;
    }

    public void setSecondaryPosition(int[] nArray) {
        this.secondaryTransform.m03 = nArray[0];
        this.secondaryTransform.m13 = nArray[1];
        this.secondaryTransform.m23 = nArray[2];
    }

    public AffineTrans getSecondaryTransform() {
        return this.secondaryTransform;
    }

    public void startTrick(int n) {
        if (this.state == 1 && this.animation <= 2) {
            this.grabReleased = false;
            this.setAnimation(n);
            Missions.onPlayerAction(n);
        }
    }

    public void finishTrick() {
        if (this.state != 4) {
            Missions.onActionFinished();
            this.trickProgress = 0.0f;
            this.trickRotation.setIdentity();
            this.setAnimation(0);
        }
    }

    public void releaseGrab() {
        this.grabReleased = true;
    }

    public void launch(Vec3f vec3f) {
        this.state = 1;
        this.setAnimation(0);
        this.groundNormal.set(0.0f, 0.0f, 1.0f);
        this.smoothedNormal.set(0.0f, 0.0f, 1.0f);
        vec3f.normalize();
        vec3f.scale(700.0f);
        this.velocity.copyFrom(vec3f);
        this.f_n_19.copyFrom(vec3f);
        this.updateOrientation(1.0f);
        this.boost = 0.0f;
        this.releaseAllInput();
    }

    public void celebrate() {
        this.state = 5;
        this.trickProgress = 0.0f;
        this.trickRotation.setIdentity();
        this.animFrame = 0.0f;
        this.animation = 6;
        this.animLoops = true;
    }

    public void celebrateTutorial() {
        this.state = 5;
        this.trickProgress = 0.0f;
        this.trickRotation.setIdentity();
        this.animFrame = 0.0f;
        this.animation = 5;
        this.animLoops = true;
    }

    public void showDefeat() {
        this.state = 5;
        this.trickProgress = 0.0f;
        this.trickRotation.setIdentity();
        this.animFrame = 0.0f;
        this.animation = 4;
        this.animLoops = false;
    }

    public void leaveGround() {
        if (this.state != 4 && this.state != 1 && this.state != 5) {
            if (this.state == 2 || this.state == 3) {
                Missions.onActionFinished();
            }
            this.state = 1;
        }
    }

    public void touchGround() {
        if (this.state == 1) {
            if (this.animation >= 7 && this.animation <= 11) {
                this.crash();
            } else {
                Missions.resetCombo();
                this.state = 0;
            }
        }
    }

    public void m_n_37() {
        if (this.state != 3) {
            if (this.animation == 10) {
                this.trickProgress = 0.0f;
                this.trickRotation.setIdentity();
                this.setAnimation(0);
            }
            Missions.onPlayerAction(13);
            this.state = 3;
        }
    }

    public void enterRail(int n) {
        if (this.state != 2) {
            if (this.animation == 10) {
                this.trickProgress = 0.0f;
                this.trickRotation.setIdentity();
                this.setAnimation(0);
            }
            Missions.m_h_19(n);
            Missions.onPlayerAction(14);
            this.state = 2;
            this.railBalance = 0;
            int n2 = this.world.randomBits(1);
            this.railDrift = n2 == 0 ? -70 : 70;
            this.railDriftTimer = 0.0f;
        }
    }

    public void hitObstacle(int[] nArray) {
        this.setPosition(nArray[0], nArray[1], nArray[2]);
        if (this.state != 4) {
            this.velocity.scale(-0.7f);
            this.crash();
        }
    }

    public void crash() {
        if (this.state != 4 && this.state != 5) {
            Missions.resetRun();
            this.setAnimation(3);
            this.state = 4;
            this.trickRotation.setIdentity();
            this.trickProgress = 0.0f;
            this.crashTimer = 0.0f;
            this.boost = 0.0f;
        }
    }

    public void setAnimation(int n) {
        this.trickProgress = 0.0f;
        this.trickRotation.setIdentity();
        this.animFrame = 0.0f;
        this.animation = n;
        boolean bl = this.animLoops = n == 0;
        if (this.animation == 11) {
            this.tmpVec.copyFrom(this.f_n_17);
            this.tmpVec.z = 0.0f;
            float f = (float)this.posX - this.f_n_16.x;
            float f2 = (float)this.posY - this.f_n_16.y;
            this.f_n_15.set(f, f2, 0.0f);
            this.tmpVec.cross(this.f_n_15);
            this.spinMirrored = this.tmpVec.z > 0.0f;
        }
    }

    public void jump() {
        if (this.state == 0 || this.state == 2 || this.state == 3) {
            this.transform.m23 += 20;
            this.velocity.z = this.state == 2 || this.state == 3 ? (this.velocity.z += 500.0f) : (this.velocity.z += 345.0f);
            this.leaveGround();
        }
    }

    private void updateRailBalance(int n, float f) {
        this.railDriftTimer += f;
        if (this.railDriftTimer > 2.0f) {
            this.railDriftTimer = 0.0f;
            int n2 = this.world.randomBits(1);
            this.railDrift = n2 == 0 ? -70 : 70;
        }
        this.railBalance += (int)((float)this.railDrift * f);
        if (n == 1) {
            this.railBalance = (int)((float)this.railBalance - 200.0f * f);
        } else if (n == 2) {
            this.railBalance = (int)((float)this.railBalance + 200.0f * f);
        }
        if (this.railBalance < -100) {
            this.railBalance = -100;
            this.tmpVec.set(-this.velocity.y, this.velocity.x, 0.0f);
            this.tmpVec.scale(0.2f);
            this.velocity.add(this.tmpVec);
            this.jump();
        } else if (this.railBalance > 100) {
            this.railBalance = 100;
            this.tmpVec.set(this.velocity.y, -this.velocity.x, 0.0f);
            this.tmpVec.scale(0.2f);
            this.velocity.add(this.tmpVec);
            this.jump();
        }
    }

    public int getRailBalance() {
        return this.railBalance;
    }

    public void saveSnapshot() {
        this.savedTransform.set(this.transform);
        this.savedTrickRotation.set(this.trickRotation);
        this.savedPosX = this.posX;
        this.savedPosY = this.posY;
        this.savedPosZ = this.posZ;
        this.savedAnimFrame = this.animFrame;
        this.f_n_37 = this.animation;
        this.trickRotation.setIdentity();
        this.transform.setIdentity();
        this.setPosition(-80, 0, -120);
        this.bodyFigure.setPosture(this.animations[0], 0, 0);
    }

    public void restoreSnapshot() {
        this.transform.set(this.savedTransform);
        this.trickRotation.set(this.savedTrickRotation);
        this.posX = this.savedPosX;
        this.posY = this.savedPosY;
        this.posZ = this.savedPosZ;
        this.animFrame = this.savedAnimFrame;
        this.animation = this.f_n_37;
        this.bodyFigure.setPosture(this.animations[this.animation], 0, (int)((double)this.animFrame * 65536.0));
        this.releaseAllInput();
    }
}

