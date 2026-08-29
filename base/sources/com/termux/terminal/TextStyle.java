package com.termux.terminal;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextStyle {
    public static final long NORMAL = encode(256, 257, 0);

    public static int decodeBackColor(long j) {
        return (1024 & j) == 0 ? (int) ((j >>> 16) & 511) : ((int) ((j >>> 16) & 16777215)) | (-16777216);
    }

    public static int decodeForeColor(long j) {
        return (512 & j) == 0 ? (int) ((j >>> 40) & 511) : ((int) ((j >>> 40) & 16777215)) | (-16777216);
    }

    public static long encode(int i, int i2, int i3) {
        return ((i2 & (-16777216)) == -16777216 ? ((((long) i2) & 16777215) << 16) | 1024 : (((long) i2) & 511) << 16) | ((long) (i3 & 511)) | ((i & (-16777216)) == -16777216 ? ((((long) i) & 16777215) << 40) | 512 : (((long) i) & 511) << 40);
    }
}
