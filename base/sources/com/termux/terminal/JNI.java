package com.termux.terminal;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
abstract class JNI {
    static {
        System.loadLibrary("termux");
    }

    public static native void close(int i);

    public static native int createSubprocess(String str, String str2, String[] strArr, String[] strArr2, int[] iArr, int i, int i2, int i3, int i4);

    public static native void setPtyWindowSize(int i, int i2, int i3, int i4, int i5);

    public static native int waitFor(int i);
}
