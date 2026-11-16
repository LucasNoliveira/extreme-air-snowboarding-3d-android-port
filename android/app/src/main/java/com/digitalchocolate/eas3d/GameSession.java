package com.digitalchocolate.eas3d;

import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class GameSession {
    private static int multiplayerTurn;
    private int phase = 0;
    private int phaseTimeMs;
    private int countdownStep;
    private int countdownMs;
    private int mission;
    private boolean dialogOpen = false;
    private World world = new World();
    private Player player;
    private Image tutorialIcon;
    private Image digitsImage;
    private Image balanceMarker;
    private Image countdownImage;
    private Font hudFont;
    private boolean finished;

    public boolean loadStep(int n) {
        int n2 = this.world.loadStepCount();
        this.world.loadStep(n);
        if (n >= n2) {
            this.player = this.world.getPlayer();
            this.tutorialIcon = Resources.loadImage(20, "r");
            this.digitsImage = Resources.loadImage(10, "r");
            this.balanceMarker = Resources.loadImage(12, "r");
            this.countdownImage = Resources.loadImage(11, "r");
            this.hudFont = Font.getFont((int)64, (int)1, (int)0);
            return true;
        }
        return false;
    }

    public void start() {
        this.finished = false;
        switch (Settings.getPersistent(21)) {
            case 2: {
                this.phase = 10;
                break;
            }
            case 3: {
                this.phase = 20;
                break;
            }
            case 4: {
                this.phase = 30;
                break;
            }
            case 5: {
                multiplayerTurn = 1;
                this.phase = 30;
            }
        }
    }

    public void update(int n) {
        this.phaseTimeMs += n;
        switch (Settings.getPersistent(21)) {
            case 2: {
                this.updateTutorial(n);
                break;
            }
            case 3: {
                this.updateCareer(n);
                break;
            }
            case 4: {
                this.updateFreeRide(n);
                break;
            }
            case 5: {
                this.updateMultiplayer(n);
            }
        }
        if (!this.dialogOpen && this.phase != 23 && this.phase != 33 && this.phase != 33) {
            this.world.update(n);
        }
    }

    public void paint(Graphics graphics) {
        this.world.paint(graphics);
        this.paintHud(graphics);
        if (this.dialogOpen) {
            Settings.uiNeedsRepaint = true;
            Ui.paint(graphics);
            if (this.phase > 10 && this.phase < 20) {
                graphics.drawImage(this.tutorialIcon, 16, 28, 20);
            }
        }
    }

    private void paintCountdown(Graphics graphics, int n, int n2) {
        int n3 = GameMIDlet.screenWidth >> 1;
        int n4 = (GameMIDlet.screenHeight >> 2) + (n2 >> 5);
        if (n >= 1 && n < 4) {
            n = 3 - n;
            graphics.setClip(n3 -= 10, n4 -= 9, 21, 18);
            graphics.drawImage(this.countdownImage, n3 - n * 21, n4, 20);
        } else if (n == 4) {
            graphics.setClip(n3 -= 24, n4 -= 9, 49, 18);
            graphics.drawImage(this.countdownImage, n3 - 63, n4, 20);
        }
    }

    private void paintHud(Graphics graphics) {
        int n;
        int n2;
        graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
        int n3 = 60 * GameMIDlet.screenWidth / 176;
        float f = this.player.getVelocity().length();
        float f2 = 700.0f;
        int n4 = (int)(f * 65536.0f / f2);
        if (n4 > 65536) {
            n4 = 65536;
        }
        this.paintBar(graphics, 5, 10, n3, 8, 16726786, n4, false, true);
        if (this.player.boost > 0.0f) {
            n4 = (int)(this.player.boost * 65536.0f);
            this.paintBar(graphics, 5, 10, n3, 8, 7536384, n4, false, false);
        }
        if ((n2 = Missions.getComboMeter()) > 0) {
            this.paintBar(graphics, GameMIDlet.screenWidth - (n3 + 5), 10, n3, 8, 16702496, n2, true, true);
            n = Missions.getComboScore();
            this.paintScore(graphics, GameMIDlet.screenWidth - 5, 20, n, 0);
        } else {
            n = Missions.getScore();
            this.paintScore(graphics, GameMIDlet.screenWidth - 5, 10, n, n3);
        }
        String string = Missions.getHudMessage(0);
        if (string != null) {
            graphics.setFont(this.hudFont);
            graphics.setColor(0);
            graphics.drawString(string, 5, 20, 20);
        }
        if ((string = Missions.getHudMessage(1)) != null) {
            graphics.setFont(this.hudFont);
            graphics.setColor(0);
            graphics.drawString(string, GameMIDlet.screenWidth >> 1, GameMIDlet.screenHeight - 10, 33);
        }
        if (this.player.getState() == 2) {
            int n5 = GameMIDlet.screenWidth - n3 >> 1;
            int n6 = GameMIDlet.screenHeight - 8 >> 1;
            int n7 = this.player.getRailBalance() * n3 / 200 + (GameMIDlet.screenWidth >> 1);
            graphics.setColor(9944530);
            graphics.fillRect(n5, n6, n3, 8);
            graphics.setClip(n5, n6, n3, 8);
            graphics.drawImage(this.balanceMarker, n7, n6 + 1, 17);
            graphics.setClip(0, 0, GameMIDlet.screenWidth, GameMIDlet.screenHeight);
            graphics.setColor(0);
            graphics.drawRect(n5, n6, n3, 8);
        }
        if (this.phase == 23 || this.phase == 33 || this.phase == 33) {
            this.paintCountdown(graphics, this.countdownStep, this.countdownMs);
        }
    }

    private void paintScore(Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.setColor(0);
        if (n4 > 0) {
            graphics.fillRect(n - n4, n2, n4, 9);
            n -= 37;
        } else {
            graphics.fillRect(n -= 36, n2, 37, 9);
        }
        ++n;
        ++n2;
        int n5 = 100000;
        int n6 = 0;
        while (n6 < 6) {
            int n7 = n3 / n5;
            n3 -= n7 * n5;
            if (n7 > 9) {
                n7 = 9;
            }
            graphics.drawRegion(this.digitsImage, 5 * n7, 0, 5, 7, 0, n, n2, 20);
            n += 6;
            n5 /= 10;
            ++n6;
        }
    }

    private void paintBar(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, boolean bl, boolean bl2) {
        int n7;
        if (bl2) {
            graphics.setColor(9944530);
            graphics.fillRect(n, n2, n3, n4);
        }
        int n8 = n6 * n3 >> 16;
        int n9 = n2 + n4;
        int n10 = (n5 & 0xFF0000) >> 16;
        int n11 = (n5 & 0xFF00) >> 8;
        int n12 = n5 & 0xFF;
        int n13 = n4;
        if (bl) {
            n7 = n2;
            while (n7 < n9) {
                int n14 = n10 * n13 / n4 << 16;
                int n15 = n11 * n13 / n4 << 8;
                int n16 = n12 * n13 / n4;
                graphics.setColor(n14 | n15 | n16);
                graphics.fillRect(n + n3 - n8, n7, n8, 2);
                --n13;
                n7 += 2;
            }
        } else {
            n7 = n2;
            while (n7 < n9) {
                int n17 = n10 * n13 / n4 << 16;
                int n18 = n11 * n13 / n4 << 8;
                int n19 = n12 * n13 / n4;
                graphics.setColor(n17 | n18 | n19);
                graphics.fillRect(n, n7, n8, 2);
                --n13;
                n7 += 2;
            }
        }
        graphics.setColor(0);
        graphics.drawRect(n, n2, n3, n4);
        if (!bl) {
            n7 = n2 + n4;
            graphics.drawLine(n + (n3 * 2 >> 4), n2, n + (n3 * 2 >> 4), n7);
            graphics.drawLine(n + (n3 * 5 >> 4), n2, n + (n3 * 5 >> 4), n7);
            graphics.drawLine(n + (n3 * 9 >> 4), n2, n + (n3 * 9 >> 4), n7);
        }
    }

    private void updateCareer(int n) {
        if (this.phase == 20) {
            this.mission = Settings.getPersistent(26) + 7;
            this.dialogOpen = false;
            this.phaseTimeMs = 0;
            this.phase = 21;
            this.world.placePlayerAt(0);
        } else if (this.phase == 21) {
            if (this.phaseTimeMs > 0) {
                this.world.resetLevel();
                Missions.startMission(this.mission);
                this.showDialog(Missions.buildSummaryText(), true);
                this.phase = 22;
            }
        } else if (this.phase == 22) {
            if (!this.dialogOpen) {
                this.phaseTimeMs = 0;
                this.phase = 23;
            }
        } else if (this.phase == 23) {
            this.countdownStep = this.phaseTimeMs * 5 / 5000;
            this.countdownMs = this.phaseTimeMs % 1000;
            if (this.phaseTimeMs > 5000) {
                this.phaseTimeMs = 0;
                this.phase = 24;
            }
        } else if (this.phase == 24) {
            if (this.world.reachedFinish() || this.phaseTimeMs > 240000) {
                if (this.phaseTimeMs > 240000) {
                    Missions.m_h_15();
                }
                this.phaseTimeMs = 0;
                Missions.bankCombo();
                if (Missions.isCompleted()) {
                    GameMIDlet.getInstance().sound.play(24, 1);
                    this.player.celebrate();
                    this.phase = 25;
                } else {
                    GameMIDlet.getInstance().sound.play(25, 1);
                    this.player.showDefeat();
                    this.phase = 27;
                }
            }
        } else if (this.phase == 25) {
            if (this.phaseTimeMs > 3000) {
                this.showDialog(Missions.buildSummaryText(), true);
                this.phaseTimeMs = 0;
                this.phase = 26;
            }
        } else if (this.phase == 26) {
            if (!this.dialogOpen) {
                ++this.mission;
                this.phaseTimeMs = 0;
                this.world.placePlayerAt(0);
                if (this.mission > 18) {
                    this.finished = true;
                } else {
                    this.world.resetLevel();
                    Missions.startMission(this.mission);
                    GameMIDlet.getInstance().sound.play(22, -1);
                    this.phase = 21;
                }
            }
        } else if (this.phase == 27) {
            if (this.phaseTimeMs > 3000) {
                this.showDialog(Missions.buildSummaryText(), true);
                this.phaseTimeMs = 0;
                this.phase = 28;
            }
        } else if (this.phase == 28 && !this.dialogOpen) {
            this.phaseTimeMs = 0;
            this.world.placePlayerAt(0);
            this.world.resetLevel();
            Missions.startMission(this.mission);
            GameMIDlet.getInstance().sound.play(22, -1);
            this.phase = 21;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void updateTutorial(int n) {
        if (this.phase == 10) {
            this.mission = 1;
            this.dialogOpen = false;
            this.phaseTimeMs = 0;
            this.phase = 11;
            this.world.placePlayerAt(0);
            return;
        }
        if (this.phase == 11) {
            if (this.phaseTimeMs <= 1000) return;
            this.world.resetLevel();
            Missions.startMission(this.mission);
            this.showDialog(Missions.buildSummaryText(), false);
            this.phase = 12;
            return;
        }
        if (this.phase == 12) {
            if (this.dialogOpen) return;
            this.phaseTimeMs = 0;
            this.phase = 13;
            return;
        }
        if (this.phase == 13) {
            if (Missions.isCompleted()) {
                if (this.player.getState() == 0) {
                    Missions.bankCombo();
                    this.player.celebrateTutorial();
                    this.phaseTimeMs = 0;
                    this.phase = 14;
                    return;
                }
            }
            if (this.phaseTimeMs <= 30000) return;
            if (this.player.getState() != 0) return;
            this.player.showDefeat();
            this.phaseTimeMs = 0;
            this.phase = 16;
            return;
        }
        if (this.phase == 14) {
            if (this.phaseTimeMs <= 3000) return;
            this.showDialog(Missions.buildSummaryText(), false);
            this.phaseTimeMs = 0;
            this.phase = 15;
            return;
        }
        if (this.phase == 15) {
            if (this.dialogOpen) return;
            ++this.mission;
            this.phaseTimeMs = 0;
            if (this.mission > 7) {
                this.finished = true;
                return;
            }
            this.phase = 11;
            this.world.placePlayerAt(0);
            return;
        }
        if (this.phase == 16) {
            if (this.phaseTimeMs <= 3000) return;
            Missions.bankCombo();
            this.showDialog(Missions.buildSummaryText(), false);
            this.phaseTimeMs = 0;
            this.phase = 17;
            return;
        }
        if (this.phase != 17) return;
        if (this.dialogOpen) return;
        this.phaseTimeMs = 0;
        this.world.resetLevel();
        this.world.placePlayerAt(0);
        this.phase = 11;
    }

    private void updateMultiplayer(int n) {
        if (this.phase == 30) {
            this.mission = 19 + multiplayerTurn;
            this.dialogOpen = false;
            this.phaseTimeMs = 0;
            this.phase = 31;
            this.world.placePlayerAt(0);
        } else if (this.phase == 31) {
            if (this.phaseTimeMs > 0) {
                this.world.resetLevel();
                Missions.startMission(this.mission);
                this.showDialog(Missions.buildSummaryText(), true);
                this.phase = 32;
            }
        } else if (this.phase == 32) {
            if (!this.dialogOpen) {
                this.phaseTimeMs = 0;
                this.phase = 33;
            }
        } else if (this.phase == 33) {
            this.countdownStep = this.phaseTimeMs * 5 / 5000;
            this.countdownMs = this.phaseTimeMs % 1000;
            if (this.phaseTimeMs > 5000) {
                this.phaseTimeMs = 0;
                this.phase = 34;
            }
        } else if (this.phase == 34) {
            if (this.world.reachedFinish() || this.phaseTimeMs > 240000) {
                if (this.phaseTimeMs > 240000) {
                    Missions.m_h_15();
                }
                this.phaseTimeMs = 0;
                Missions.bankCombo();
                this.player.celebrate();
                this.phase = 35;
            }
        } else if (this.phase == 35) {
            if (this.phaseTimeMs > 3000) {
                this.showDialog(Missions.buildSummaryText(), true);
                this.phaseTimeMs = 0;
                this.phase = 36;
            }
        } else if (this.phase == 36) {
            if (!this.dialogOpen) {
                this.phaseTimeMs = 0;
                if (++multiplayerTurn > Settings.getPersistent(38)) {
                    this.showDialog(Missions.buildSummaryText(), true);
                    this.phase = 37;
                } else {
                    this.world.resetLevel();
                    this.phase = 30;
                }
            }
        } else if (this.phase == 37 && !this.dialogOpen) {
            this.phaseTimeMs = 0;
            this.finished = true;
        }
    }

    private void updateFreeRide(int n) {
        if (this.phase == 30) {
            this.mission = 19;
            this.dialogOpen = false;
            this.phaseTimeMs = 0;
            this.phase = 31;
            this.world.placePlayerAt(0);
        } else if (this.phase == 31) {
            if (this.phaseTimeMs > 0) {
                this.world.resetLevel();
                Missions.startMission(this.mission);
                this.showDialog(Missions.buildSummaryText(), true);
                this.phase = 32;
            }
        } else if (this.phase == 32) {
            if (!this.dialogOpen) {
                this.phaseTimeMs = 0;
                this.phase = 33;
            }
        } else if (this.phase == 33) {
            this.countdownStep = this.phaseTimeMs * 5 / 5000;
            this.countdownMs = this.phaseTimeMs % 1000;
            if (this.phaseTimeMs > 5000) {
                this.phaseTimeMs = 0;
                this.phase = 34;
            }
        } else if (this.phase == 34) {
            if (this.world.reachedFinish() || this.phaseTimeMs > 240000) {
                if (this.phaseTimeMs > 240000) {
                    Missions.m_h_15();
                }
                this.phaseTimeMs = 0;
                Missions.bankCombo();
                this.player.celebrate();
                this.phase = 35;
            }
        } else if (this.phase == 35) {
            if (this.phaseTimeMs > 3000) {
                this.showDialog(Missions.buildSummaryText(), true);
                this.phaseTimeMs = 0;
                this.phase = 36;
            }
        } else if (this.phase == 36 && !this.dialogOpen) {
            this.phaseTimeMs = 0;
            this.phaseTimeMs = 0;
            this.finished = true;
        }
    }

    private void showDialog(String string, boolean bl) {
        int n = GameMIDlet.screenWidth - 16;
        int n2 = 0;
        if (bl) {
            n2 = GameMIDlet.screenHeight - 50;
            Ui.openTextBox(8, 32, n, n2, 255, 0, 0);
            Ui.setText(string);
        } else {
            n2 = GameMIDlet.screenHeight - 87;
            Ui.openTextBox(8, 69, n, n2, 255, 1, 0);
            Ui.setText(string);
        }
        this.dialogOpen = true;
    }

    public void keyPressed(int n, int n2) {
        if (this.dialogOpen) {
            if (n2 == 1) {
                Ui.scroll(-1);
            } else if (n2 == 6) {
                if (Ui.isAtEnd()) {
                    Ui.close();
                    this.dialogOpen = false;
                } else {
                    Ui.scroll(1);
                }
            } else if (n2 == 8) {
                if (Ui.isAtEnd()) {
                    Ui.close();
                    this.dialogOpen = false;
                } else {
                    Ui.scroll(1);
                }
            }
        } else if (this.phase == 24 || this.phase == 34 || this.phase == 34 || this.phase == 13) {
            if (n == 48) {
                if (Settings.getPersistent(21) == 3) {
                    this.showDialog(Missions.buildSummaryText(), true);
                } else if (Settings.getPersistent(21) == 2) {
                    this.showDialog(Missions.buildSummaryText(), false);
                }
            } else {
                this.player.keyPressed(n, n2);
            }
        }
    }

    public void keyReleased(int n, int n2) {
        if (!this.dialogOpen) {
            this.player.keyReleased(n, n2);
        }
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void updateMenuScene(int n) {
        this.world.updateMenuScene(n);
    }

    public void paintMenuScene(Graphics graphics) {
        this.world.paintMenuScene(graphics);
    }

    public void saveSnapshot() {
        this.player.saveSnapshot();
    }

    public void restoreSnapshot() {
        this.player.restoreSnapshot();
    }
}

