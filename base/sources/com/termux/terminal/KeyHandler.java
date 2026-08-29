package com.termux.terminal;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyHandler {
    public static final HashMap TERMCAP_TO_KEYCODE;

    static {
        HashMap map = new HashMap();
        TERMCAP_TO_KEYCODE = map;
        map.put("%i", 536870934);
        map.put("#2", 536871034);
        map.put("#4", 536870933);
        map.put("*7", 536871035);
        map.put("k1", 131);
        map.put("k2", 132);
        map.put("k3", 133);
        map.put("k4", 134);
        map.put("k5", 135);
        map.put("k6", 136);
        map.put("k7", 137);
        map.put("k8", 138);
        map.put("k9", 139);
        map.put("k;", 140);
        map.put("F1", 141);
        map.put("F2", 142);
        map.put("F3", 536871043);
        map.put("F4", 536871044);
        map.put("F5", 536871045);
        map.put("F6", 536871046);
        map.put("F7", 536871047);
        map.put("F8", 536871048);
        map.put("F9", 536871049);
        map.put("FA", 536871050);
        map.put("FB", 536871051);
        map.put("FC", 536871052);
        map.put("FD", 536871053);
        map.put("FE", 536871054);
        map.put("kb", 67);
        map.put("kd", 20);
        map.put("kh", 122);
        map.put("kl", 21);
        map.put("kr", 22);
        map.put("K1", 122);
        map.put("K3", 92);
        map.put("K4", 123);
        map.put("K5", 93);
        map.put("ku", 19);
        map.put("kB", 536870973);
        map.put("kD", 112);
        map.put("kDN", 536870932);
        map.put("kF", 536870932);
        map.put("kI", 124);
        map.put("kP", 92);
        map.put("kN", 93);
        map.put("kR", 536870931);
        map.put("kUP", 536870931);
        map.put("@7", 123);
        map.put("@8", 160);
    }

    public static String getCode(int i, int i2, boolean z, boolean z2) {
        boolean z3 = (i2 & 268435456) != 0;
        int i3 = i2 & (-268435457);
        if (i != 4) {
            if (i == 61) {
                return (i2 & 536870912) == 0 ? "\t" : "\u001b[Z";
            }
            if (i == 62) {
                if ((i2 & 1073741824) == 0) {
                    return null;
                }
                return "\u0000";
            }
            if (i == 66) {
                return (i2 & Integer.MIN_VALUE) == 0 ? "\r" : "\u001b\r";
            }
            if (i == 67) {
                return ((i2 & Integer.MIN_VALUE) == 0 ? "" : "\u001b").concat((i2 & 1073741824) == 0 ? "\u007f" : "\b");
            }
            if (i == 92) {
                return transformForModifiers("\u001b[5", i3, '~');
            }
            if (i == 93) {
                return transformForModifiers("\u001b[6", i3, '~');
            }
            if (i != 111) {
                if (i == 112) {
                    return transformForModifiers("\u001b[3", i3, '~');
                }
                switch (i) {
                    case 19:
                        return i3 == 0 ? z ? "\u001bOA" : "\u001b[A" : transformForModifiers("\u001b[1", i3, 'A');
                    case 20:
                        return i3 == 0 ? z ? "\u001bOB" : "\u001b[B" : transformForModifiers("\u001b[1", i3, 'B');
                    case 21:
                        return i3 == 0 ? z ? "\u001bOD" : "\u001b[D" : transformForModifiers("\u001b[1", i3, 'D');
                    case 22:
                        return i3 == 0 ? z ? "\u001bOC" : "\u001b[C" : transformForModifiers("\u001b[1", i3, 'C');
                    case 23:
                        return "\r";
                    default:
                        switch (i) {
                            case 120:
                                return "\u001b[32~";
                            case 121:
                                return "\u001b[34~";
                            case 122:
                                return i3 == 0 ? z ? "\u001bOH" : "\u001b[H" : transformForModifiers("\u001b[1", i3, 'H');
                            case 123:
                                return i3 == 0 ? z ? "\u001bOF" : "\u001b[F" : transformForModifiers("\u001b[1", i3, 'F');
                            case 124:
                                return transformForModifiers("\u001b[2", i3, '~');
                            default:
                                switch (i) {
                                    case 131:
                                        return i3 == 0 ? "\u001bOP" : transformForModifiers("\u001b[1", i3, 'P');
                                    case 132:
                                        return i3 == 0 ? "\u001bOQ" : transformForModifiers("\u001b[1", i3, 'Q');
                                    case 133:
                                        return i3 == 0 ? "\u001bOR" : transformForModifiers("\u001b[1", i3, 'R');
                                    case 134:
                                        return i3 == 0 ? "\u001bOS" : transformForModifiers("\u001b[1", i3, 'S');
                                    case 135:
                                        return transformForModifiers("\u001b[15", i3, '~');
                                    case 136:
                                        return transformForModifiers("\u001b[17", i3, '~');
                                    case 137:
                                        return transformForModifiers("\u001b[18", i3, '~');
                                    case 138:
                                        return transformForModifiers("\u001b[19", i3, '~');
                                    case 139:
                                        return transformForModifiers("\u001b[20", i3, '~');
                                    case 140:
                                        return transformForModifiers("\u001b[21", i3, '~');
                                    case 141:
                                        return transformForModifiers("\u001b[23", i3, '~');
                                    case 142:
                                        return transformForModifiers("\u001b[24", i3, '~');
                                    case 143:
                                        if (z2) {
                                            return "\u001bOP";
                                        }
                                        return null;
                                    case 144:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'p') : "0" : transformForModifiers("\u001b[2", i3, '~');
                                    case 145:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'q') : "1" : i3 == 0 ? z ? "\u001bOF" : "\u001b[F" : transformForModifiers("\u001b[1", i3, 'F');
                                    case 146:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'r') : "2" : i3 == 0 ? z ? "\u001bOB" : "\u001b[B" : transformForModifiers("\u001b[1", i3, 'B');
                                    case 147:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 's') : "3" : "\u001b[6~";
                                    case 148:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 't') : "4" : i3 == 0 ? z ? "\u001bOD" : "\u001b[D" : transformForModifiers("\u001b[1", i3, 'D');
                                    case 149:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'u') : "5";
                                    case 150:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'v') : "6" : i3 == 0 ? z ? "\u001bOC" : "\u001b[C" : transformForModifiers("\u001b[1", i3, 'C');
                                    case 151:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'w') : "7" : i3 == 0 ? z ? "\u001bOH" : "\u001b[H" : transformForModifiers("\u001b[1", i3, 'H');
                                    case 152:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'x') : "8" : i3 == 0 ? z ? "\u001bOA" : "\u001b[A" : transformForModifiers("\u001b[1", i3, 'A');
                                    case 153:
                                        return z3 ? z2 ? transformForModifiers("\u001bO", i3, 'y') : "9" : "\u001b[5~";
                                    case 154:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'o') : "/";
                                    case 155:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'j') : "*";
                                    case 156:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'm') : "-";
                                    case 157:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'k') : "+";
                                    case 158:
                                        return z3 ? z2 ? "\u001bOn" : "." : transformForModifiers("\u001b[3", i3, '~');
                                    case 159:
                                        return ",";
                                    case 160:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'M') : "\n";
                                    case 161:
                                        return z2 ? transformForModifiers("\u001bO", i3, 'X') : "=";
                                    default:
                                        return null;
                                }
                        }
                }
            }
        }
        return "\u001b";
    }

    public static String transformForModifiers(String str, int i, char c) {
        int i2;
        if (i == Integer.MIN_VALUE) {
            i2 = 3;
        } else if (i == -1610612736) {
            i2 = 4;
        } else if (i == -1073741824) {
            i2 = 7;
        } else if (i == -536870912) {
            i2 = 8;
        } else if (i == 536870912) {
            i2 = 2;
        } else if (i == 1073741824) {
            i2 = 5;
        } else {
            if (i != 1610612736) {
                return str + c;
            }
            i2 = 6;
        }
        return str + ";" + i2 + c;
    }
}
