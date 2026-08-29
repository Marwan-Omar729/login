package com.termux.terminal;

import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ByteQueue {
    public final byte[] mBuffer;
    public int mHead;
    public boolean mOpen = true;
    public int mStoredBytes;

    public ByteQueue(int i) {
        this.mBuffer = new byte[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0016, code lost:
    
        if (r8.mOpen != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x001b, code lost:
    
        r10 = r8.mBuffer.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x001e, code lost:
    
        if (r10 != r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0020, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0023, code lost:
    
        r2 = r9.length;
        r3 = 0;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0026, code lost:
    
        if (r2 <= 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0028, code lost:
    
        r5 = r8.mStoredBytes;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002a, code lost:
    
        if (r5 <= 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002c, code lost:
    
        r5 = java.lang.Math.min(r2, java.lang.Math.min(r10 - r8.mHead, r5));
        java.lang.System.arraycopy(r8.mBuffer, r8.mHead, r9, r4, r5);
        r6 = r8.mHead + r5;
        r8.mHead = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0044, code lost:
    
        if (r6 < r10) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        r8.mHead = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0048, code lost:
    
        r8.mStoredBytes -= r5;
        r2 = r2 - r5;
        r4 = r4 + r5;
        r3 = r3 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0051, code lost:
    
        if (r0 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        notify();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int read(byte[] r9, boolean r10) {
        /*
            r8 = this;
            monitor-enter(r8)
        L1:
            int r0 = r8.mStoredBytes     // Catch: java.lang.Throwable -> L10
            r1 = 0
            if (r0 != 0) goto L14
            boolean r2 = r8.mOpen     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L14
            if (r10 == 0) goto L12
            r8.wait()     // Catch: java.lang.InterruptedException -> L1 java.lang.Throwable -> L10
            goto L1
        L10:
            r9 = move-exception
            goto L58
        L12:
            monitor-exit(r8)
            return r1
        L14:
            boolean r10 = r8.mOpen     // Catch: java.lang.Throwable -> L10
            if (r10 != 0) goto L1b
            monitor-exit(r8)
            r8 = -1
            return r8
        L1b:
            byte[] r10 = r8.mBuffer     // Catch: java.lang.Throwable -> L10
            int r10 = r10.length     // Catch: java.lang.Throwable -> L10
            if (r10 != r0) goto L22
            r0 = 1
            goto L23
        L22:
            r0 = r1
        L23:
            int r2 = r9.length     // Catch: java.lang.Throwable -> L10
            r3 = r1
            r4 = r3
        L26:
            if (r2 <= 0) goto L51
            int r5 = r8.mStoredBytes     // Catch: java.lang.Throwable -> L10
            if (r5 <= 0) goto L51
            int r6 = r8.mHead     // Catch: java.lang.Throwable -> L10
            int r6 = r10 - r6
            int r5 = java.lang.Math.min(r6, r5)     // Catch: java.lang.Throwable -> L10
            int r5 = java.lang.Math.min(r2, r5)     // Catch: java.lang.Throwable -> L10
            byte[] r6 = r8.mBuffer     // Catch: java.lang.Throwable -> L10
            int r7 = r8.mHead     // Catch: java.lang.Throwable -> L10
            java.lang.System.arraycopy(r6, r7, r9, r4, r5)     // Catch: java.lang.Throwable -> L10
            int r6 = r8.mHead     // Catch: java.lang.Throwable -> L10
            int r6 = r6 + r5
            r8.mHead = r6     // Catch: java.lang.Throwable -> L10
            if (r6 < r10) goto L48
            r8.mHead = r1     // Catch: java.lang.Throwable -> L10
        L48:
            int r6 = r8.mStoredBytes     // Catch: java.lang.Throwable -> L10
            int r6 = r6 - r5
            r8.mStoredBytes = r6     // Catch: java.lang.Throwable -> L10
            int r2 = r2 - r5
            int r4 = r4 + r5
            int r3 = r3 + r5
            goto L26
        L51:
            if (r0 == 0) goto L56
            r8.notify()     // Catch: java.lang.Throwable -> L10
        L56:
            monitor-exit(r8)
            return r3
        L58:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L10
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.terminal.ByteQueue.read(byte[], boolean):int");
    }

    public final boolean write(byte[] bArr, int i) {
        int i2;
        int i3;
        if (i > bArr.length) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("length + offset > buffer.length");
            return false;
        }
        if (i <= 0) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("length <= 0");
            return false;
        }
        int length = this.mBuffer.length;
        synchronized (this) {
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i <= 0) {
                    return true;
                }
                while (true) {
                    i2 = this.mStoredBytes;
                    if (length != i2 || !this.mOpen) {
                        break;
                    }
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                if (!this.mOpen) {
                    return false;
                }
                if (i2 != 0) {
                    z = false;
                }
                int iMin = Math.min(i, length - i2);
                i -= iMin;
                while (iMin > 0) {
                    int i5 = this.mHead;
                    int i6 = this.mStoredBytes + i5;
                    if (i6 >= length) {
                        i6 -= length;
                        i3 = i5 - i6;
                    } else {
                        i3 = length - i6;
                    }
                    int iMin2 = Math.min(i3, iMin);
                    System.arraycopy(bArr, i4, this.mBuffer, i6, iMin2);
                    i4 += iMin2;
                    iMin -= iMin2;
                    this.mStoredBytes += iMin2;
                }
                if (z) {
                    notify();
                }
            }
        }
    }
}
