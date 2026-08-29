package androidx.savedstate;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.lifecycle.LegacySavedStateHandleController$OnRecreation;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class Recreator implements LifecycleEventObserver {
    public final SavedStateRegistryOwner owner;

    public Recreator(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.owner = savedStateRegistryOwner;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
        Object obj;
        boolean z;
        if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
        Bundle bundleConsumeRestoredStateForKey = this.owner.getSavedStateRegistry().consumeRestoredStateForKey("androidx.savedstate.Restarter");
        if (bundleConsumeRestoredStateForKey == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleConsumeRestoredStateForKey.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        int size = stringArrayList.size();
        int i = 0;
        while (i < size) {
            String str = stringArrayList.get(i);
            i++;
            String str2 = str;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str2, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AutoRecreated.class);
                clsAsSubclass.getClass();
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        objNewInstance.getClass();
                        SavedStateRegistryOwner savedStateRegistryOwner = this.owner;
                        if (!(savedStateRegistryOwner instanceof ViewModelStoreOwner)) {
                            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                            return;
                        }
                        ViewModelStore viewModelStore = ((ViewModelStoreOwner) savedStateRegistryOwner).getViewModelStore();
                        SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
                        viewModelStore.getClass();
                        for (String str3 : new HashSet(viewModelStore.map.keySet())) {
                            str3.getClass();
                            ViewModel viewModel = (ViewModel) viewModelStore.map.get(str3);
                            viewModel.getClass();
                            LifecycleRegistry lifecycle = savedStateRegistryOwner.getLifecycle();
                            savedStateRegistry.getClass();
                            lifecycle.getClass();
                            HashMap map = viewModel.mBagOfTags;
                            if (map == null) {
                                obj = null;
                            } else {
                                synchronized (map) {
                                    obj = viewModel.mBagOfTags.get("androidx.lifecycle.savedstate.vm.tag");
                                }
                            }
                            SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                            if (savedStateHandleController != null && !(z = savedStateHandleController.isAttached)) {
                                if (z) {
                                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Already attached to lifecycleOwner");
                                    return;
                                } else {
                                    savedStateHandleController.isAttached = true;
                                    lifecycle.addObserver(savedStateHandleController);
                                    throw null;
                                }
                            }
                        }
                        if (!new HashSet(viewModelStore.map.keySet()).isEmpty()) {
                            if (!savedStateRegistry.isAllowingSavingState) {
                                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Can not perform this action after onSaveInstanceState");
                                return;
                            }
                            AppCompatActivity.AnonymousClass1 anonymousClass1 = (AppCompatActivity.AnonymousClass1) savedStateRegistry.recreatorProvider;
                            if (anonymousClass1 == null) {
                                anonymousClass1 = new AppCompatActivity.AnonymousClass1(savedStateRegistry);
                            }
                            savedStateRegistry.recreatorProvider = anonymousClass1;
                            try {
                                LegacySavedStateHandleController$OnRecreation.class.getDeclaredConstructor(null);
                                AppCompatActivity.AnonymousClass1 anonymousClass12 = (AppCompatActivity.AnonymousClass1) savedStateRegistry.recreatorProvider;
                                if (anonymousClass12 != null) {
                                    ((LinkedHashSet) anonymousClass12.this$0).add(LegacySavedStateHandleController$OnRecreation.class.getName());
                                }
                            } catch (NoSuchMethodException e) {
                                throw new IllegalArgumentException("Class " + LegacySavedStateHandleController$OnRecreation.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
                            }
                        }
                    } catch (Exception e2) {
                        throw new RuntimeException("Failed to instantiate " + str2, e2);
                    }
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                }
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException("Class " + str2 + " wasn't found", e4);
            }
        }
    }
}
