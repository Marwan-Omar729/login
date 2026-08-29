package androidx.lifecycle;

import com.termux.app.TermuxService;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData$ObserverWrapper {
    public boolean mActive;
    public int mLastVersion = -1;
    public final TermuxService.AnonymousClass1 mObserver;
    public final /* synthetic */ MutableLiveData this$0;

    public LiveData$ObserverWrapper(MutableLiveData mutableLiveData, TermuxService.AnonymousClass1 anonymousClass1) {
        this.this$0 = mutableLiveData;
        this.mObserver = anonymousClass1;
    }

    public final void activeStateChanged(boolean z) {
        if (z == this.mActive) {
            return;
        }
        this.mActive = z;
        int i = z ? 1 : -1;
        MutableLiveData mutableLiveData = this.this$0;
        int i2 = mutableLiveData.mActiveCount;
        mutableLiveData.mActiveCount = i + i2;
        if (!mutableLiveData.mChangingActiveState) {
            mutableLiveData.mChangingActiveState = true;
            while (true) {
                try {
                    int i3 = mutableLiveData.mActiveCount;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } finally {
                    mutableLiveData.mChangingActiveState = false;
                }
            }
        }
        if (this.mActive) {
            mutableLiveData.dispatchingValue(this);
        }
    }

    public abstract boolean shouldBeActive();

    public void detachObserver() {
    }
}
