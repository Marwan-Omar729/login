package com.termux.terminal;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalColors {
    public static final TerminalColorScheme COLOR_SCHEME = new TerminalColorScheme();
    public final int[] mCurrentColors = new int[259];

    public TerminalColors() {
        reset();
    }

    public static int parse(String str) {
        int i;
        int i2;
        try {
            i = 1;
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
        }
        if (str.charAt(0) != '#') {
            if (str.startsWith("rgb:")) {
                i = 4;
                i2 = 1;
            }
            return 0;
        }
        i2 = 0;
        int length = (str.length() - i) - (i2 * 2);
        if (length % 3 != 0) {
            return 0;
        }
        int i3 = length / 3;
        double dPow = 255.0d / (Math.pow(2.0d, i3 * 4) - 1.0d);
        String strSubstring = str.substring(i, i + i3);
        int i4 = i2 + i3;
        int i5 = i + i4;
        String strSubstring2 = str.substring(i5, i5 + i3);
        int i6 = i5 + i4;
        return ((int) (((double) Integer.parseInt(str.substring(i6, i3 + i6), 16)) * dPow)) | (-16777216) | (((int) (((double) Integer.parseInt(strSubstring, 16)) * dPow)) << 16) | (((int) (((double) Integer.parseInt(strSubstring2, 16)) * dPow)) << 8);
        return 0;
    }

    public final void reset() {
        System.arraycopy(COLOR_SCHEME.mDefaultColors, 0, this.mCurrentColors, 0, 259);
    }
}
