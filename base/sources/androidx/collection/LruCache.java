package androidx.collection;

import androidx.collection.internal.Lock;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import com.termux.app.TermuxService;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class LruCache {
    public int hitCount;
    public final Lock lock;
    public final TermuxService.AnonymousClass1 map;
    public final int maxSize;
    public int missCount;
    public int size;

    public LruCache(int i) {
        this.maxSize = i;
        if (i <= 0) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("maxSize <= 0");
            throw null;
        }
        this.map = new TermuxService.AnonymousClass1(6);
        this.lock = new Lock(0);
    }

    public final Object get(Object obj) {
        synchronized (this.lock) {
            TermuxService.AnonymousClass1 anonymousClass1 = this.map;
            anonymousClass1.getClass();
            Object obj2 = ((LinkedHashMap) anonymousClass1.this$0).get(obj);
            if (obj2 != null) {
                this.hitCount++;
                return obj2;
            }
            this.missCount++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a8, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object put(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            androidx.collection.internal.Lock r0 = r4.lock
            monitor-enter(r0)
            int r1 = r4.size     // Catch: java.lang.Throwable -> L1c
            int r1 = r1 + 1
            r4.size = r1     // Catch: java.lang.Throwable -> L1c
            com.termux.app.TermuxService$1 r1 = r4.map     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r1.this$0     // Catch: java.lang.Throwable -> L1c
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r5 = r1.put(r5, r6)     // Catch: java.lang.Throwable -> L1c
            if (r5 == 0) goto L1f
            int r6 = r4.size     // Catch: java.lang.Throwable -> L1c
            int r6 = r6 + (-1)
            r4.size = r6     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r4 = move-exception
            goto Lb3
        L1f:
            monitor-exit(r0)
            int r6 = r4.maxSize
        L22:
            androidx.collection.internal.Lock r0 = r4.lock
            monitor-enter(r0)
            int r1 = r4.size     // Catch: java.lang.Throwable -> L3a
            if (r1 < 0) goto La9
            com.termux.app.TermuxService$1 r1 = r4.map     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r1 = r1.this$0     // Catch: java.lang.Throwable -> L3a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L3a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L3d
            int r1 = r4.size     // Catch: java.lang.Throwable -> L3a
            if (r1 != 0) goto La9
            goto L3d
        L3a:
            r4 = move-exception
            goto Lb1
        L3d:
            int r1 = r4.size     // Catch: java.lang.Throwable -> L3a
            if (r1 <= r6) goto La7
            com.termux.app.TermuxService$1 r1 = r4.map     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r1 = r1.this$0     // Catch: java.lang.Throwable -> L3a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L3a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L4e
            goto La7
        L4e:
            com.termux.app.TermuxService$1 r1 = r4.map     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r1 = r1.this$0     // Catch: java.lang.Throwable -> L3a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L3a
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L3a
            r1.getClass()     // Catch: java.lang.Throwable -> L3a
            boolean r2 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> L3a
            r3 = 0
            if (r2 == 0) goto L6f
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L3a
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L69
            goto L7e
        L69:
            r2 = 0
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L3a
            goto L7e
        L6f:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3a
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r2 != 0) goto L7a
            goto L7e
        L7a:
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L3a
        L7e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L3a
            if (r3 != 0) goto L84
            monitor-exit(r0)
            return r5
        L84:
            java.lang.Object r1 = r3.getKey()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r2 = r3.getValue()     // Catch: java.lang.Throwable -> L3a
            com.termux.app.TermuxService$1 r3 = r4.map     // Catch: java.lang.Throwable -> L3a
            r3.getClass()     // Catch: java.lang.Throwable -> L3a
            r1.getClass()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r3 = r3.this$0     // Catch: java.lang.Throwable -> L3a
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L3a
            r3.remove(r1)     // Catch: java.lang.Throwable -> L3a
            int r1 = r4.size     // Catch: java.lang.Throwable -> L3a
            r2.getClass()     // Catch: java.lang.Throwable -> L3a
            int r1 = r1 + (-1)
            r4.size = r1     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r0)
            goto L22
        La7:
            monitor-exit(r0)
            return r5
        La9:
            java.lang.String r4 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3a
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L3a
            throw r5     // Catch: java.lang.Throwable -> L3a
        Lb1:
            monitor-exit(r0)
            throw r4
        Lb3:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LruCache.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i = this.hitCount;
                int i2 = this.missCount + i;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
