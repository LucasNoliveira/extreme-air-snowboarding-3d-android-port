package com.digitalchocolate.eas3d;

import port.platform.KeyNames;
import java.io.DataOutputStream;

public class Missions {
    private static int f_h_0;
    private static int f_h_1;
    private static int f_h_2;
    private static boolean[] f_h_3;
    private static boolean f_h_4;
    private static boolean f_h_5;
    private static String[] f_h_6;
    private static boolean f_h_7;
    private static boolean f_h_8;
    private static boolean f_h_9;
    private static int f_h_10;
    private static boolean f_h_11;
    private static int f_h_12;
    private static int f_h_13;
    private static int f_h_14;
    private static int f_h_15;
    private static int[] f_h_16;
    private static int f_h_17;
    private static int f_h_18;
    private static int f_h_19;
    private static int f_h_20;
    private static int f_h_21;
    private static int[] f_h_22;
    private static String[] f_h_23;
    private static byte[] f_h_24;
    private static HighScoreService f_h_25;
    private static boolean f_h_26;
    private static int f_h_27;
    private static int[] f_h_28;
    private static int[] f_h_29;

    public static void init(byte[] byArray, HighScoreService highScoreService) {
        f_h_24 = byArray;
        f_h_25 = highScoreService;
    }

    public static void startMission(int n) {
        Missions.resetRun();
        f_h_14 = 0;
        f_h_4 = false;
        f_h_5 = false;
        f_h_16 = new int[5];
        f_h_17 = 0;
        f_h_7 = false;
        f_h_8 = false;
        f_h_20 = 0;
        f_h_10 = 0;
        f_h_11 = false;
        f_h_9 = false;
        f_h_22 = null;
        f_h_23 = null;
        f_h_6 = null;
        f_h_3 = null;
        f_h_29 = null;
        f_h_2 = n;
        f_h_22 = new int[2];
        f_h_23 = new String[2];
        if (f_h_2 == 20 || f_h_2 == 21 || f_h_2 == 22 || f_h_2 == 23) {
            f_h_29 = new int[]{1, 2, 3, 4};
            f_h_26 = false;
            f_h_27 = f_h_2 - 19;
        }
        Missions.buildObjectiveTexts();
        f_h_3 = new boolean[f_h_6.length];
    }

    public static void buildObjectiveTexts() {
        switch (f_h_2) {
            case 1: {
                f_h_6 = new String[]{Resources.getStringWithArgs(39, new String[]{KeyNames.of("4"), KeyNames.of("6")})};
                break;
            }
            case 2: {
                f_h_6 = new String[]{Resources.getStringWithArgs(41, new String[]{KeyNames.of("1"), KeyNames.of("2"), KeyNames.of("3")})};
                break;
            }
            case 3: {
                f_h_6 = new String[]{Resources.getStringWithArgs(43, new String[]{KeyNames.of("7"), KeyNames.of("9")})};
                break;
            }
            case 4: {
                f_h_6 = new String[]{Resources.getStringWithArgs(45, new String[]{KeyNames.of("5"), KeyNames.of("4"), KeyNames.of("6")})};
                break;
            }
            case 5: {
                f_h_6 = new String[]{Resources.getStringWithArgs(47, new String[]{KeyNames.of("5")})};
                break;
            }
            case 6: {
                f_h_6 = new String[]{Resources.getStringWithArgs(49, new String[]{KeyNames.of("5"), KeyNames.of("1"), KeyNames.of("2"), KeyNames.of("3")})};
                break;
            }
            case 7: {
                f_h_6 = new String[]{Resources.getStringWithArgs(50, new String[]{"2", KeyNames.of("5")})};
                break;
            }
            case 8: {
                f_h_6 = new String[]{Resources.getStringWithArgs(16, new String[]{"10"}), Resources.getString(17), Resources.getString(18), Resources.getStringWithArgs(19, new String[]{"1000"})};
                break;
            }
            case 9: {
                f_h_6 = new String[]{Resources.getString(20), Resources.getString(21), Resources.getString(22), Resources.getStringWithArgs(19, new String[]{"2000"})};
                break;
            }
            case 10: {
                f_h_6 = new String[]{Resources.getStringWithArgs(23, new String[]{"3"}), Resources.getStringWithArgs(24, new String[]{"2"}), Resources.getString(25), Resources.getStringWithArgs(19, new String[]{"3000"})};
                break;
            }
            case 11: {
                f_h_6 = new String[]{Resources.getStringWithArgs(23, new String[]{"4"}), Resources.getStringWithArgs(24, new String[]{"2"}), Resources.getString(26), Resources.getStringWithArgs(19, new String[]{"5000"})};
                break;
            }
            case 12: {
                f_h_6 = new String[]{Resources.getStringWithArgs(23, new String[]{"5"}), Resources.getString(31), Resources.getStringWithArgs(19, new String[]{"8000"})};
                break;
            }
            case 13: {
                f_h_6 = new String[]{Resources.getString(29), Resources.getStringWithArgs(23, new String[]{"6"}), Resources.getStringWithArgs(19, new String[]{"9000"})};
                break;
            }
            case 14: {
                f_h_6 = new String[]{Resources.getString(30), Resources.getStringWithArgs(23, new String[]{"7"}), Resources.getStringWithArgs(19, new String[]{"10000"})};
                break;
            }
            case 15: {
                f_h_6 = new String[]{Resources.getStringWithArgs(23, new String[]{"8"}), Resources.getString(27), Resources.getStringWithArgs(19, new String[]{"12000"})};
                break;
            }
            case 16: {
                f_h_6 = new String[]{Resources.getStringWithArgs(23, new String[]{"9"}), Resources.getString(32), Resources.getStringWithArgs(19, new String[]{"13000"})};
                break;
            }
            case 17: {
                f_h_6 = new String[]{Resources.getStringWithArgs(24, new String[]{"3"}), Resources.getStringWithArgs(23, new String[]{"10"}), Resources.getString(28), Resources.getStringWithArgs(19, new String[]{"15000"})};
                break;
            }
            case 18: {
                f_h_6 = new String[]{Resources.getString(33)};
                break;
            }
            case 19: {
                f_h_6 = new String[]{Resources.getStringWithArgs(36, new String[]{"1"})};
                break;
            }
            case 20: 
            case 21: 
            case 22: 
            case 23: {
                f_h_6 = new String[]{Resources.getStringWithArgs(36, new String[]{"" + f_h_27})};
            }
        }
    }

    public static void onPlayerAction(int n) {
        int n2 = f_h_13;
        switch (n) {
            case 7: {
                Missions.showHudMessage(Resources.getString(3), 0);
                break;
            }
            case 8: {
                Missions.showHudMessage(Resources.getString(4), 0);
                break;
            }
            case 9: {
                Missions.showHudMessage(Resources.getString(5), 0);
                break;
            }
            case 10: {
                Missions.showHudMessage(Resources.getString(1), 0);
                break;
            }
            case 11: {
                Missions.showHudMessage(Resources.getString(2), 0);
            }
        }
        switch (n) {
            case 1: {
                f_h_7 = true;
                Missions.checkObjectives();
                break;
            }
            case 2: {
                f_h_8 = true;
                Missions.checkObjectives();
                break;
            }
            case 12: {
                f_h_14 += 12800;
                if (f_h_12 != 0) break;
                f_h_12 = 16384;
                break;
            }
            case 7: 
            case 8: 
            case 9: {
                f_h_1 = n;
                if (f_h_1 == f_h_0) break;
                f_h_12 += 10000;
                ++f_h_13;
                break;
            }
            case 10: 
            case 11: {
                f_h_1 = n;
                if (f_h_1 == f_h_0) break;
                f_h_12 += 16384;
                ++f_h_13;
                break;
            }
            case 14: {
                f_h_1 = n;
                if (f_h_19 == f_h_18) break;
                if (++f_h_21 == 2) {
                    Missions.showHudMessage(Resources.getString(57), 1);
                    f_h_12 = 65536;
                }
                if (f_h_21 != 3) break;
                f_h_12 = 65536;
                Missions.showHudMessage(Resources.getString(58), 1);
                break;
            }
            case 13: {
                f_h_1 = n;
                if (f_h_0 == 14) {
                    f_h_14 += 400;
                    Missions.showHudMessage(Resources.getString(60), 1);
                }
                Missions.checkObjectives();
                break;
            }
            case 15: {
                ++f_h_10;
                Missions.checkObjectives();
                break;
            }
            case 16: {
                f_h_9 = true;
                Missions.checkObjectives();
                break;
            }
        }
        if (n2 != f_h_13) {
            switch (f_h_13) {
                case 4: {
                    Missions.showHudMessage(Resources.getString(54), 1);
                    break;
                }
                case 5: {
                    Missions.showHudMessage(Resources.getString(55), 1);
                    break;
                }
                case 6: {
                    Missions.showHudMessage(Resources.getString(59), 1);
                    break;
                }
                case 7: {
                    Missions.showHudMessage(Resources.getString(61), 1);
                }
            }
        }
        f_h_12 = Math.min(f_h_12, 65536);
    }

    public static void resetCombo() {
        f_h_21 = 0;
        f_h_18 = -1;
        f_h_19 = -1;
        f_h_0 = -1;
        f_h_1 = -1;
    }

    public static void resetRun() {
        f_h_11 = true;
        Missions.resetCombo();
        f_h_15 = 0;
        f_h_13 = 0;
        f_h_12 = 0;
    }

    public static void onActionFinished() {
        switch (f_h_1) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                int n = f_h_1 - 7;
                f_h_16[n] = f_h_16[n] + 1;
                ++f_h_17;
            }
        }
        Missions.checkObjectives();
        f_h_0 = f_h_2 == 15 && f_h_0 == 10 && f_h_0 == f_h_1 ? 17 : f_h_1;
        f_h_1 = -1;
    }

    public static void update(int n) {
        Missions.f_h_22[0] = Math.max(f_h_22[0] - n, 0);
        Missions.f_h_22[1] = Math.max(f_h_22[1] - n, 0);
        switch (f_h_1) {
            case 14: {
                f_h_14 += n * 10;
                f_h_20 += n;
                break;
            }
            case 10: 
            case 11: {
                f_h_15 += n * 33;
                break;
            }
            case 7: 
            case 8: 
            case 9: {
                f_h_15 += n * 20;
                break;
            }
            case -1: {
                if (f_h_12 <= 0 || (f_h_12 -= n * 8) >= 0) break;
                f_h_14 += f_h_13 * f_h_15;
                f_h_12 = 0;
                f_h_1 = -1;
                if (f_h_13 > 1) {
                    Missions.showHudMessage(Resources.getStringWithArgs(56, new String[]{"" + f_h_13}), 0);
                }
                Missions.checkObjectives();
                f_h_13 = 0;
                f_h_15 = 0;
                break;
            }
        }
    }

    public static String getHudMessage(int n) {
        if (f_h_22[n] != 0) {
            return f_h_23[n];
        }
        return null;
    }

    public static int getComboScore() {
        return f_h_15 >> 8;
    }

    public static int getScore() {
        return f_h_14 >> 8;
    }

    public static int m_h_11() {
        int n = f_h_2 - 8;
        int n2 = (int)((0.1f + 0.0f * (float)n) * (float)f_h_14);
        return n2 >> 8;
    }

    public static int m_h_8() {
        int n;
        int n2 = f_h_14;
        int n3 = 4;
        while (n3 >= 0) {
            n = 0;
            while (n < n3) {
                if (f_h_16[n] > f_h_16[n3]) {
                    int n4 = n;
                    f_h_16[n4] = f_h_16[n4] ^ f_h_16[n3];
                    int n5 = n3;
                    f_h_16[n5] = f_h_16[n5] ^ f_h_16[n];
                    int n6 = n;
                    f_h_16[n6] = f_h_16[n6] ^ f_h_16[n3];
                }
                ++n;
            }
            --n3;
        }
        n = f_h_16[0] + f_h_16[1] >> 1;
        if (n >= 1 && n < 5) {
            n2 = (int)(1.05f * (float)f_h_14);
        } else if (n >= 5 && n < 8) {
            n2 = (int)(1.1f * (float)f_h_14);
        } else if (n >= 8 && n < 14) {
            n2 = (int)(1.15f * (float)f_h_14);
        } else if (n >= 14 && n < 19) {
            n2 = (int)(1.2f * (float)f_h_14);
        } else if (n >= 19) {
            n2 = (int)(1.25f * (float)f_h_14);
        }
        return n2 - f_h_14 >> 8;
    }

    public static void m_h_19(int n) {
        f_h_19 = f_h_18;
        f_h_18 = n;
    }

    public static void m_h_15() {
        int n = 0;
        while (n < f_h_3.length) {
            Missions.f_h_3[n] = true;
            ++n;
        }
        Missions.f_h_3[0] = false;
        f_h_6 = new String[]{Resources.getString(111)};
    }

    public static void bankCombo() {
        block7: {
            if (f_h_12 > 0) {
                f_h_14 += f_h_13 * f_h_15;
                f_h_12 = 0;
                Missions.checkObjectives();
            }
            f_h_4 = true;
            if (f_h_2 < 8) {
                f_h_14 = 0;
            }
            if (f_h_2 == 17 && !f_h_11) {
                Missions.f_h_3[2] = true;
            }
            if (f_h_2 >= 18) {
                Missions.f_h_3[0] = true;
            }
            if (f_h_2 < 8 || f_h_2 > 17 || f_h_24[f_h_2 - 8] != 2 || !Missions.isCompleted()) break block7;
            Missions.f_h_24[Missions.f_h_2 - 8] = 0;
            Settings.setFlag(27 + (f_h_2 - 8), 0);
            try {
                DataOutputStream dataOutputStream = Settings.openRecordForWrite("OpenLevels", 1);
                int n = 0;
                while (n < f_h_24.length) {
                    dataOutputStream.writeByte(f_h_24[n]);
                    ++n;
                }
                Settings.closeRecord();
            }
            catch (Exception exception) {}
        }
    }

    public static boolean isCompleted() {
        f_h_5 = true;
        int n = 0;
        while (n < f_h_3.length) {
            if (!f_h_3[n]) {
                f_h_5 = false;
            }
            ++n;
        }
        return f_h_5;
    }

    public static String buildSummaryText() {
        StringBuffer stringBuffer = new StringBuffer();
        if (f_h_2 == 0) {
            stringBuffer.append(Resources.getString(105));
        } else if (f_h_2 >= 20 && f_h_26) {
            int n;
            stringBuffer.append(Resources.getString(37));
            int n2 = f_h_27 - 1;
            while (n2 >= 0) {
                n = 0;
                while (n < n2) {
                    if (f_h_28[n] < f_h_28[n2]) {
                        int n3 = n;
                        f_h_28[n3] = f_h_28[n3] ^ f_h_28[n2];
                        int n4 = n2;
                        f_h_28[n4] = f_h_28[n4] ^ f_h_28[n];
                        int n5 = n;
                        f_h_28[n5] = f_h_28[n5] ^ f_h_28[n2];
                        int n6 = n;
                        f_h_29[n6] = f_h_29[n6] ^ f_h_29[n2];
                        int n7 = n2;
                        f_h_29[n7] = f_h_29[n7] ^ f_h_29[n];
                        int n8 = n;
                        f_h_29[n8] = f_h_29[n8] ^ f_h_29[n2];
                    }
                    ++n;
                }
                --n2;
            }
            n = 0;
            while (n < f_h_27) {
                stringBuffer.append("\\n" + Resources.getStringWithArgs(110, new String[]{"" + f_h_29[n]}) + ": " + f_h_28[n]);
                ++n;
            }
        } else {
            int n;
            int n9;
            if (f_h_4) {
                n9 = -1;
                if (f_h_5) {
                    if (f_h_2 != 18) {
                        switch (f_h_2) {
                            case 1: {
                                n9 = 48;
                                break;
                            }
                            case 2: {
                                n9 = 42;
                                break;
                            }
                            case 3: {
                                n9 = 44;
                                break;
                            }
                            case 4: {
                                n9 = 46;
                                break;
                            }
                            case 5: {
                                n9 = 102;
                                break;
                            }
                            case 6: {
                                n9 = 103;
                                break;
                            }
                            case 7: {
                                n9 = 51;
                                break;
                            }
                            default: {
                                n9 = 15;
                            }
                        }
                        stringBuffer.append(Resources.getString(n9));
                    }
                } else if (f_h_2 > 7 && f_h_2 <= 18) {
                    stringBuffer.append(Resources.getString(14));
                } else if (f_h_2 < 8) {
                    stringBuffer.append(Resources.getString(52) + "\\n");
                    f_h_2 = 0;
                } else if (f_h_2 >= 20) {
                    stringBuffer.append(Resources.getStringWithArgs(110, new String[]{"" + f_h_27}) + "\\n");
                }
            } else if (f_h_2 > 7 && f_h_2 <= 18) {
                stringBuffer.append(Resources.getStringWithArgs(0, new String[]{"" + (f_h_2 - 7)}));
            }
            if (!f_h_4 || f_h_2 >= 8 && f_h_2 != 18) {
                n9 = 1;
                n = 0;
                while (n < f_h_3.length) {
                    if (!f_h_3[n]) {
                        if (f_h_2 > 7) {
                            stringBuffer.append("\\n");
                            if (f_h_2 < 19) {
                                stringBuffer.append("-");
                            }
                        }
                        stringBuffer.append(f_h_6[n]);
                        n9 = 0;
                    }
                    ++n;
                }
                if (n9 != 0 && f_h_2 > 7 && f_h_2 <= 18 && !f_h_4) {
                    stringBuffer.append("\\n" + Resources.getString(106));
                }
            }
            if (f_h_4 && f_h_2 > 7) {
                n9 = Missions.getScore();
                n = Missions.m_h_8();
                stringBuffer.append("\\n" + Resources.getStringWithArgs(10, new String[]{"" + n9}));
                stringBuffer.append("\\n" + Resources.getStringWithArgs(11, new String[]{"" + n}));
                int n10 = 0;
                if (f_h_5 && f_h_2 <= 18) {
                    n10 = Missions.m_h_11();
                    stringBuffer.append("\\n" + Resources.getStringWithArgs(12, new String[]{"" + n10}));
                }
                stringBuffer.append("\\n" + Resources.getStringWithArgs(13, new String[]{"" + (n9 + n + n10)}));
                int n11 = f_h_25.submitScore(0, n9 + n + n10);
                if (n11 == 1) {
                    stringBuffer.append("\\n" + Resources.getString(34));
                } else if (n11 <= 8) {
                    stringBuffer.append("\\n" + Resources.getStringWithArgs(104, new String[]{"" + n11}));
                }
                if (f_h_2 >= 20) {
                    f_h_26 = true;
                    Missions.f_h_28[Missions.f_h_27 - 1] = n9 + n;
                }
            }
        }
        return stringBuffer.toString();
    }

    public static int getComboMeter() {
        return f_h_12;
    }

    private static void showHudMessage(String string, int n) {
        Missions.f_h_22[n] = 1500;
        Missions.f_h_23[n] = string;
    }

    private static void completeObjective(int n) {
        if (!f_h_3[n]) {
            Missions.f_h_3[n] = true;
            Missions.showHudMessage(Resources.getString(40), 1);
        }
    }

    private static void checkObjectives() {
        switch (f_h_2) {
            case 1: {
                if (!f_h_7 || !f_h_8) break;
                Missions.completeObjective(0);
                break;
            }
            case 2: {
                if (f_h_1 != 7 && f_h_1 != 8 && f_h_1 != 9) break;
                Missions.completeObjective(0);
                break;
            }
            case 3: {
                if (f_h_1 != 10 && f_h_1 != 11) break;
                Missions.completeObjective(0);
                break;
            }
            case 4: {
                if (f_h_20 < 2000) break;
                Missions.completeObjective(0);
                break;
            }
            case 5: {
                if (f_h_1 != 13) break;
                Missions.completeObjective(0);
                break;
            }
            case 6: {
                if (f_h_0 != 14 || f_h_1 < 7 || f_h_1 > 11) break;
                Missions.completeObjective(0);
                break;
            }
            case 7: {
                if (f_h_12 != 0 || f_h_13 < 2) break;
                Missions.completeObjective(0);
                break;
            }
            case 8: {
                if (f_h_17 >= 10) {
                    Missions.completeObjective(0);
                }
                if (f_h_20 > 0) {
                    Missions.completeObjective(1);
                }
                if (f_h_9) {
                    Missions.completeObjective(2);
                }
                if (f_h_14 < 256000) break;
                Missions.completeObjective(3);
                break;
            }
            case 9: {
                if (f_h_0 == 11 && f_h_1 == 7) {
                    Missions.completeObjective(0);
                }
                if (f_h_1 == 13) {
                    Missions.completeObjective(1);
                }
                if (f_h_10 >= 1) {
                    Missions.completeObjective(2);
                }
                if (f_h_14 < 512000) break;
                Missions.completeObjective(3);
                break;
            }
            case 10: {
                if (f_h_12 == 0 && f_h_13 >= 3) {
                    Missions.completeObjective(0);
                }
                if (f_h_10 == 2) {
                    Missions.completeObjective(1);
                }
                if (f_h_21 >= 2) {
                    Missions.completeObjective(2);
                }
                if (f_h_14 < 768000) break;
                Missions.completeObjective(3);
                break;
            }
            case 11: {
                if (f_h_12 == 0 && f_h_13 >= 4) {
                    Missions.completeObjective(0);
                }
                if (f_h_10 >= 2) {
                    Missions.completeObjective(1);
                }
                if (f_h_0 == 14 && f_h_1 == 13) {
                    Missions.completeObjective(2);
                }
                if (f_h_14 < 1280000) break;
                Missions.completeObjective(3);
                break;
            }
            case 12: {
                if (f_h_12 == 0 && f_h_13 >= 5) {
                    Missions.completeObjective(0);
                }
                if (f_h_0 == 13 && f_h_1 == 14) {
                    Missions.completeObjective(1);
                }
                if (f_h_14 < 2048000) break;
                Missions.completeObjective(2);
                break;
            }
            case 13: {
                if (f_h_0 == 11 && f_h_1 == 11) {
                    Missions.completeObjective(0);
                }
                if (f_h_12 == 0 && f_h_13 >= 6) {
                    Missions.completeObjective(1);
                }
                if (f_h_14 < 2304000) break;
                Missions.completeObjective(2);
                break;
            }
            case 14: {
                if (f_h_0 == 11 && f_h_1 == 10) {
                    Missions.completeObjective(0);
                }
                if (f_h_12 == 0 && f_h_13 >= 7) {
                    Missions.completeObjective(1);
                }
                if (f_h_14 < 2560000) break;
                Missions.completeObjective(2);
                break;
            }
            case 15: {
                if (f_h_12 == 0 && f_h_13 >= 8) {
                    Missions.completeObjective(0);
                }
                if (f_h_21 >= 2 && f_h_1 == 13) {
                    Missions.completeObjective(1);
                }
                if (f_h_14 < 0x2EE000) break;
                Missions.completeObjective(2);
                break;
            }
            case 16: {
                if (f_h_12 == 0 && f_h_13 >= 7) {
                    Missions.completeObjective(0);
                }
                if (f_h_0 == 14 && f_h_1 == 11) {
                    Missions.completeObjective(1);
                }
                if (f_h_14 < 3328000) break;
                Missions.completeObjective(2);
                break;
            }
            case 17: {
                if (f_h_10 >= 3) {
                    Missions.completeObjective(0);
                }
                if (f_h_12 == 0 && f_h_13 >= 10) {
                    Missions.completeObjective(1);
                }
                if (f_h_14 < 3328000) break;
                Missions.completeObjective(3);
            }
        }
    }

    static {
        f_h_7 = false;
        f_h_8 = false;
        f_h_9 = false;
        f_h_22 = new int[2];
        f_h_23 = new String[2];
        f_h_26 = false;
        f_h_28 = new int[4];
    }
}

