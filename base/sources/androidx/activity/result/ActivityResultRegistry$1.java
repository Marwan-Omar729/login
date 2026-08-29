package androidx.activity.result;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
class ActivityResultRegistry$1 implements LifecycleEventObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        if (Lifecycle$Event.ON_START.equals(lifecycle$Event) || Lifecycle$Event.ON_STOP.equals(lifecycle$Event) || Lifecycle$Event.ON_DESTROY.equals(lifecycle$Event)) {
            throw null;
        }
    }
}
