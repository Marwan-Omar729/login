package androidx.fragment.app;

import androidx.collection.SimpleArrayMap;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManager$3 {
    public static final SimpleArrayMap sClassCacheMap = new SimpleArrayMap(0);
    public final /* synthetic */ FragmentManagerImpl this$0;

    public FragmentManager$3(FragmentManagerImpl fragmentManagerImpl) {
        this.this$0 = fragmentManagerImpl;
    }

    public static Class loadClass(ClassLoader classLoader, String str) throws ClassNotFoundException {
        SimpleArrayMap simpleArrayMap = sClassCacheMap;
        SimpleArrayMap simpleArrayMap2 = (SimpleArrayMap) simpleArrayMap.get(classLoader);
        if (simpleArrayMap2 == null) {
            simpleArrayMap2 = new SimpleArrayMap(0);
            simpleArrayMap.put(classLoader, simpleArrayMap2);
        }
        Class cls = (Class) simpleArrayMap2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        simpleArrayMap2.put(str, cls2);
        return cls2;
    }

    public static Class loadFragmentClass(ClassLoader classLoader, String str) {
        try {
            return loadClass(classLoader, str);
        } catch (ClassCastException e) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m((Object) str, (Object) ": make sure class is a valid subclass of Fragment", (Throwable) e);
            return null;
        } catch (ClassNotFoundException e2) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m((Object) str, (Object) ": make sure class name exists", (Throwable) e2);
            return null;
        }
    }

    public final Fragment instantiate(String str) {
        try {
            return (Fragment) loadFragmentClass(this.this$0.mHost.mContext.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m((Object) str, (Object) ": make sure class name exists, is public, and has an empty constructor that is public", (Throwable) e);
            return null;
        } catch (InstantiationException e2) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m((Object) str, (Object) ": make sure class name exists, is public, and has an empty constructor that is public", (Throwable) e2);
            return null;
        } catch (NoSuchMethodException e3) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m((Object) str, (Object) ": could not find Fragment constructor", (Throwable) e3);
            return null;
        } catch (InvocationTargetException e4) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m((Object) str, (Object) ": calling Fragment constructor caused an exception", (Throwable) e4);
            return null;
        }
    }
}
