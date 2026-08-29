package androidx.loader.app;

import androidx.collection.SparseArrayCompat;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.lifecycle.ViewModel;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class LoaderManagerImpl$LoaderViewModel extends ViewModel {
    public final SparseArrayCompat mLoaders = new SparseArrayCompat();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        SparseArrayCompat sparseArrayCompat = this.mLoaders;
        int i = sparseArrayCompat.size;
        Object[] objArr = sparseArrayCompat.values;
        if (i > 0) {
            objArr[0].getClass();
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        sparseArrayCompat.size = 0;
    }
}
