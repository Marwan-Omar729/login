package androidx.lifecycle;

import androidx.lifecycle.ClassesInfoCache;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {
    public final ClassesInfoCache.CallbackInfo mInfo;
    public final LifecycleObserver mWrapped;

    public ReflectiveGenericLifecycleObserver(LifecycleObserver lifecycleObserver) {
        this.mWrapped = lifecycleObserver;
        ClassesInfoCache classesInfoCache = ClassesInfoCache.sInstance;
        Class<?> cls = lifecycleObserver.getClass();
        ClassesInfoCache.CallbackInfo callbackInfo = (ClassesInfoCache.CallbackInfo) classesInfoCache.mCallbackMap.get(cls);
        this.mInfo = callbackInfo == null ? classesInfoCache.createInfo(cls, null) : callbackInfo;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        HashMap map = this.mInfo.mEventToHandlers;
        List list = (List) map.get(lifecycle$Event);
        LifecycleObserver lifecycleObserver = this.mWrapped;
        ClassesInfoCache.CallbackInfo.invokeMethodsForEvent(list, lifecycleOwner, lifecycle$Event, lifecycleObserver);
        ClassesInfoCache.CallbackInfo.invokeMethodsForEvent((List) map.get(Lifecycle$Event.ON_ANY), lifecycleOwner, lifecycle$Event, lifecycleObserver);
    }
}
