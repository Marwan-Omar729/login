package androidx.core.view.insets;

import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ProtectionGroup {
    public int mAnimationCount;
    public boolean mDisposed;
    public final SystemBarStateMonitor mMonitor;
    public final ArrayList mProtections;

    public ProtectionGroup(SystemBarStateMonitor systemBarStateMonitor, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.mProtections = arrayList2;
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
            throw null;
        }
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
            throw null;
        }
        ArrayList arrayList3 = systemBarStateMonitor.mCallbacks;
        if (!arrayList3.contains(this)) {
            arrayList3.add(this);
            int size = arrayList2.size() - 1;
            if (size >= 0) {
                arrayList2.get(size).getClass();
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                throw null;
            }
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                arrayList2.get(size2).getClass();
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                throw null;
            }
        }
        this.mMonitor = systemBarStateMonitor;
    }
}
