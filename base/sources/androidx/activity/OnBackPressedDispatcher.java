package androidx.activity;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar$Api33Impl$$ExternalSyntheticLambda0;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1;
import androidx.lifecycle.SavedStateHandlesVM;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.lifecycle.viewmodel.ViewModelInitializer;
import com.termux.app.TermuxActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PackageReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public boolean backInvokedCallbackRegistered;
    public final Runnable fallbackOnBackPressed;
    public boolean hasEnabledCallbacks;
    public TermuxActivity.AnonymousClass2 inProgressCallback;
    public OnBackInvokedDispatcher invokedDispatcher;
    public final OnBackInvokedCallback onBackInvokedCallback;
    public final ArrayDeque onBackPressedCallbacks = new ArrayDeque();

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass3 extends Lambda implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass3(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objPrevious;
            int i = this.$r8$classId;
            SavedStateHandlesVM savedStateHandlesVM = null;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    ((OnBackPressedDispatcher) obj).onBackPressed();
                    return Unit.INSTANCE;
                case 1:
                    OnBackPressedDispatcher onBackPressedDispatcher = (OnBackPressedDispatcher) obj;
                    ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                    ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                            if (((TermuxActivity.AnonymousClass2) objPrevious).isEnabled) {
                            }
                        } else {
                            objPrevious = null;
                        }
                    }
                    onBackPressedDispatcher.inProgressCallback = null;
                    return Unit.INSTANCE;
                case 2:
                    ((OnBackPressedDispatcher) obj).onBackPressed();
                    return Unit.INSTANCE;
                default:
                    ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) obj;
                    ArrayList arrayList = new ArrayList();
                    Reflection.factory.getClass();
                    Class jClass = new ClassReference(SavedStateHandlesVM.class).getJClass();
                    jClass.getClass();
                    arrayList.add(new ViewModelInitializer(jClass));
                    ViewModelInitializer[] viewModelInitializerArr = (ViewModelInitializer[]) arrayList.toArray(new ViewModelInitializer[0]);
                    ViewModelInitializer[] viewModelInitializerArr2 = (ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length);
                    ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                    MutableCreationExtras defaultViewModelCreationExtras = ((HasDefaultViewModelProviderFactory) viewModelStoreOwner).getDefaultViewModelCreationExtras();
                    viewModelStore.getClass();
                    LinkedHashMap linkedHashMap = viewModelStore.map;
                    ViewModel viewModel = (ViewModel) linkedHashMap.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                    if (SavedStateHandlesVM.class.isInstance(viewModel)) {
                        viewModel.getClass();
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.putAll(defaultViewModelCreationExtras.map);
                        linkedHashMap2.put(SavedStateHandleSupport$DEFAULT_ARGS_KEY$1.INSTANCE$1, "androidx.lifecycle.internal.SavedStateHandlesVM");
                        try {
                            for (ViewModelInitializer viewModelInitializer : viewModelInitializerArr2) {
                                if (viewModelInitializer.clazz.equals(SavedStateHandlesVM.class)) {
                                    savedStateHandlesVM = new SavedStateHandlesVM();
                                }
                            }
                            if (savedStateHandlesVM == null) {
                                throw new IllegalArgumentException("No initializer set for given class ".concat(SavedStateHandlesVM.class.getName()));
                            }
                            ViewModel viewModel2 = (ViewModel) linkedHashMap.put("androidx.lifecycle.internal.SavedStateHandlesVM", savedStateHandlesVM);
                            if (viewModel2 != null) {
                                viewModel2.onCleared();
                            }
                            viewModel = savedStateHandlesVM;
                        } catch (AbstractMethodError unused) {
                            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                        }
                    }
                    return (SavedStateHandlesVM) viewModel;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class Api33Impl {
        public static final Api33Impl INSTANCE = new Api33Impl();

        public final OnBackInvokedCallback createOnBackInvokedCallback(Function0 function0) {
            function0.getClass();
            return new Toolbar$Api33Impl$$ExternalSyntheticLambda0(1, function0);
        }

        public final void registerOnBackInvokedCallback(Object obj, int i, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public final void unregisterOnBackInvokedCallback(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class Api34Impl {
        public static final Api34Impl INSTANCE = new Api34Impl();

        public final OnBackInvokedCallback createOnBackAnimationCallback(final Function1 function1, final Function1 function12, final Function0 function0, final Function0 function02) {
            function1.getClass();
            function12.getClass();
            function0.getClass();
            function02.getClass();
            return new OnBackAnimationCallback() { // from class: androidx.activity.OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1
                public final void onBackCancelled() {
                    function02.invoke();
                }

                public final void onBackInvoked() {
                    function0.invoke();
                }

                public final void onBackProgressed(BackEvent backEvent) {
                    backEvent.getClass();
                    function12.invoke(new BackEventCompat(backEvent));
                }

                public final void onBackStarted(BackEvent backEvent) {
                    backEvent.getClass();
                    function1.invoke(new BackEventCompat(backEvent));
                }
            };
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    final class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {
        public OnBackPressedCancellable currentCancellable;
        public final LifecycleRegistry lifecycle;
        public final TermuxActivity.AnonymousClass2 onBackPressedCallback;
        public final /* synthetic */ OnBackPressedDispatcher this$0;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleRegistry lifecycleRegistry, TermuxActivity.AnonymousClass2 anonymousClass2) {
            anonymousClass2.getClass();
            this.this$0 = onBackPressedDispatcher;
            this.lifecycle = lifecycleRegistry;
            this.onBackPressedCallback = anonymousClass2;
            lifecycleRegistry.addObserver(this);
        }

        @Override // androidx.activity.Cancellable
        public final void cancel() {
            this.lifecycle.removeObserver(this);
            TermuxActivity.AnonymousClass2 anonymousClass2 = this.onBackPressedCallback;
            anonymousClass2.getClass();
            anonymousClass2.cancellables.remove(this);
            OnBackPressedCancellable onBackPressedCancellable = this.currentCancellable;
            if (onBackPressedCancellable != null) {
                onBackPressedCancellable.cancel();
            }
            this.currentCancellable = null;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
            if (lifecycle$Event != Lifecycle$Event.ON_START) {
                if (lifecycle$Event != Lifecycle$Event.ON_STOP) {
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        cancel();
                        return;
                    }
                    return;
                } else {
                    OnBackPressedCancellable onBackPressedCancellable = this.currentCancellable;
                    if (onBackPressedCancellable != null) {
                        onBackPressedCancellable.cancel();
                        return;
                    }
                    return;
                }
            }
            OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
            onBackPressedDispatcher.getClass();
            TermuxActivity.AnonymousClass2 anonymousClass2 = this.onBackPressedCallback;
            anonymousClass2.getClass();
            onBackPressedDispatcher.onBackPressedCallbacks.addLast(anonymousClass2);
            OnBackPressedCancellable onBackPressedCancellable2 = new OnBackPressedCancellable(onBackPressedDispatcher, anonymousClass2);
            anonymousClass2.cancellables.add(onBackPressedCancellable2);
            onBackPressedDispatcher.updateEnabledCallbacks();
            anonymousClass2.enabledChangedCallback = new C00011(1, onBackPressedDispatcher);
            this.currentCancellable = onBackPressedCancellable2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class OnBackPressedCancellable implements Cancellable {
        public final TermuxActivity.AnonymousClass2 onBackPressedCallback;
        public final /* synthetic */ OnBackPressedDispatcher this$0;

        public OnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, TermuxActivity.AnonymousClass2 anonymousClass2) {
            anonymousClass2.getClass();
            this.this$0 = onBackPressedDispatcher;
            this.onBackPressedCallback = anonymousClass2;
        }

        @Override // androidx.activity.Cancellable
        public final void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
            ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
            TermuxActivity.AnonymousClass2 anonymousClass2 = this.onBackPressedCallback;
            arrayDeque.remove(anonymousClass2);
            if (Intrinsics.areEqual(onBackPressedDispatcher.inProgressCallback, anonymousClass2)) {
                anonymousClass2.getClass();
                onBackPressedDispatcher.inProgressCallback = null;
            }
            anonymousClass2.getClass();
            anonymousClass2.cancellables.remove(this);
            Function0 function0 = anonymousClass2.enabledChangedCallback;
            if (function0 != null) {
                function0.invoke();
            }
            anonymousClass2.enabledChangedCallback = null;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$addCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final /* synthetic */ class C00011 implements Function0, Serializable {
        public final /* synthetic */ int $r8$classId;
        public final Object receiver;
        public transient C00011 reflected;
        public final boolean isTopLevel = false;
        public final int flags = 0;

        public C00011(int i, Object obj) {
            this.$r8$classId = i;
            this.receiver = obj;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof C00011) {
                C00011 c00011 = (C00011) obj;
                return this.flags == c00011.flags && Intrinsics.areEqual(this.receiver, c00011.receiver) && getOwner().equals(c00011.getOwner());
            }
            if (!(obj instanceof C00011)) {
                return false;
            }
            C00011 c000112 = this.reflected;
            if (c000112 == null) {
                Reflection.factory.getClass();
                this.reflected = this;
            } else {
                this = c000112;
            }
            return obj.equals(this);
        }

        public final ClassBasedDeclarationContainer getOwner() {
            if (this.isTopLevel) {
                Reflection.factory.getClass();
                return new PackageReference();
            }
            Reflection.factory.getClass();
            return new ClassReference(OnBackPressedDispatcher.class);
        }

        public final int hashCode() {
            getOwner();
            return (((getOwner().hashCode() * 31) + 986734966) * 31) + 1065238079;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = this.$r8$classId;
            Object obj = this.receiver;
            switch (i) {
                case 0:
                    ((OnBackPressedDispatcher) obj).updateEnabledCallbacks();
                    break;
                default:
                    ((OnBackPressedDispatcher) obj).updateEnabledCallbacks();
                    break;
            }
            return Unit.INSTANCE;
        }

        public final String toString() {
            C00011 c00011 = this.reflected;
            if (c00011 == null) {
                Reflection.factory.getClass();
                this.reflected = this;
                c00011 = this;
            }
            return c00011 != this ? c00011.toString() : "function updateEnabledCallbacks (Kotlin reflection is not available)";
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackCreateOnBackInvokedCallback;
        this.fallbackOnBackPressed = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                final int i2 = 0;
                final int i3 = 1;
                onBackInvokedCallbackCreateOnBackInvokedCallback = Api34Impl.INSTANCE.createOnBackAnimationCallback(new Function1(this) { // from class: androidx.activity.OnBackPressedDispatcher.1
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = i2;
                        Object obj2 = null;
                        OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                        switch (i4) {
                            case 0:
                                ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size);
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        Object objPrevious = listIterator.previous();
                                        if (((TermuxActivity.AnonymousClass2) objPrevious).isEnabled) {
                                            obj2 = objPrevious;
                                        }
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = (TermuxActivity.AnonymousClass2) obj2;
                                break;
                            default:
                                ArrayDeque arrayDeque2 = onBackPressedDispatcher.onBackPressedCallbacks;
                                ListIterator listIterator2 = arrayDeque2.listIterator(arrayDeque2.size);
                                while (true) {
                                    if (listIterator2.hasPrevious()) {
                                        Object objPrevious2 = listIterator2.previous();
                                        if (((TermuxActivity.AnonymousClass2) objPrevious2).isEnabled) {
                                            obj2 = objPrevious2;
                                        }
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, new Function1(this) { // from class: androidx.activity.OnBackPressedDispatcher.1
                    public final /* synthetic */ OnBackPressedDispatcher this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = i3;
                        Object obj2 = null;
                        OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
                        switch (i4) {
                            case 0:
                                ArrayDeque arrayDeque = onBackPressedDispatcher.onBackPressedCallbacks;
                                ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size);
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        Object objPrevious = listIterator.previous();
                                        if (((TermuxActivity.AnonymousClass2) objPrevious).isEnabled) {
                                            obj2 = objPrevious;
                                        }
                                    }
                                }
                                onBackPressedDispatcher.inProgressCallback = (TermuxActivity.AnonymousClass2) obj2;
                                break;
                            default:
                                ArrayDeque arrayDeque2 = onBackPressedDispatcher.onBackPressedCallbacks;
                                ListIterator listIterator2 = arrayDeque2.listIterator(arrayDeque2.size);
                                while (true) {
                                    if (listIterator2.hasPrevious()) {
                                        Object objPrevious2 = listIterator2.previous();
                                        if (((TermuxActivity.AnonymousClass2) objPrevious2).isEnabled) {
                                            obj2 = objPrevious2;
                                        }
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, new AnonymousClass3(i2, this), new AnonymousClass3(i3, this));
            } else {
                onBackInvokedCallbackCreateOnBackInvokedCallback = Api33Impl.INSTANCE.createOnBackInvokedCallback(new AnonymousClass3(2, this));
            }
            this.onBackInvokedCallback = onBackInvokedCallbackCreateOnBackInvokedCallback;
        }
    }

    public final void addCallback(LifecycleOwner lifecycleOwner, TermuxActivity.AnonymousClass2 anonymousClass2) {
        anonymousClass2.getClass();
        LifecycleRegistry lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.state == Lifecycle$State.DESTROYED) {
            return;
        }
        anonymousClass2.cancellables.add(new LifecycleOnBackPressedCancellable(this, lifecycle, anonymousClass2));
        updateEnabledCallbacks();
        anonymousClass2.enabledChangedCallback = new C00011(0, this);
    }

    public final void onBackPressed() {
        Object objPrevious;
        ArrayDeque arrayDeque = this.onBackPressedCallbacks;
        ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size);
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((TermuxActivity.AnonymousClass2) objPrevious).isEnabled) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        TermuxActivity.AnonymousClass2 anonymousClass2 = (TermuxActivity.AnonymousClass2) objPrevious;
        this.inProgressCallback = null;
        if (anonymousClass2 == null) {
            this.fallbackOnBackPressed.run();
            return;
        }
        switch (anonymousClass2.$r8$classId) {
            case 0:
                TermuxActivity termuxActivity = (TermuxActivity) anonymousClass2.this$0;
                if (!termuxActivity.mTerminalView.isSelectingText()) {
                    View viewFindDrawerWithGravity = termuxActivity.getDrawer().findDrawerWithGravity(3);
                    if (!(viewFindDrawerWithGravity != null ? DrawerLayout.isDrawerOpen(viewFindDrawerWithGravity) : false)) {
                        termuxActivity.getDrawer().openDrawer$1();
                    } else {
                        termuxActivity.getDrawer().closeDrawers(false);
                    }
                } else {
                    termuxActivity.mTerminalView.stopTextSelectionMode();
                }
                break;
            default:
                FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) anonymousClass2.this$0;
                fragmentManagerImpl.execPendingActions(true);
                if (!fragmentManagerImpl.mOnBackPressedCallback.isEnabled) {
                    fragmentManagerImpl.mOnBackPressedDispatcher.onBackPressed();
                } else {
                    fragmentManagerImpl.popBackStackImmediate();
                }
                break;
        }
    }

    public final void updateBackInvokedCallbackState(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.invokedDispatcher;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.onBackInvokedCallback) == null) {
            return;
        }
        Api33Impl api33Impl = Api33Impl.INSTANCE;
        if (z && !this.backInvokedCallbackRegistered) {
            api33Impl.registerOnBackInvokedCallback(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (z || !this.backInvokedCallbackRegistered) {
                return;
            }
            api33Impl.unregisterOnBackInvokedCallback(onBackInvokedDispatcher, onBackInvokedCallback);
            this.backInvokedCallbackRegistered = false;
        }
    }

    public final void updateEnabledCallbacks() {
        boolean z = this.hasEnabledCallbacks;
        boolean z2 = false;
        ArrayDeque arrayDeque = this.onBackPressedCallbacks;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<E> it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((TermuxActivity.AnonymousClass2) it.next()).isEnabled) {
                    z2 = true;
                    break;
                }
            }
        }
        this.hasEnabledCallbacks = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        updateBackInvokedCallbackState(z2);
    }
}
