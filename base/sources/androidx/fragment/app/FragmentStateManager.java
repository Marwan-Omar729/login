package androidx.fragment.app;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData$ObserverWrapper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.loader.app.LoaderManagerImpl$LoaderViewModel;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import com.termux.R;
import com.termux.app.TermuxService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentStateManager {
    public final ViewPager.AnonymousClass4 mDispatcher;
    public final Fragment mFragment;
    public final MetadataRepo mFragmentStore;
    public boolean mMovingToState = false;
    public int mFragmentManagerState = -1;

    public FragmentStateManager(ViewPager.AnonymousClass4 anonymousClass4, MetadataRepo metadataRepo, ClassLoader classLoader, FragmentManager$3 fragmentManager$3, FragmentState fragmentState) {
        this.mDispatcher = anonymousClass4;
        this.mFragmentStore = metadataRepo;
        Fragment fragmentInstantiate = fragmentManager$3.instantiate(fragmentState.mClassName);
        Bundle bundle = fragmentState.mArguments;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        FragmentManagerImpl fragmentManagerImpl = fragmentInstantiate.mFragmentManager;
        if (fragmentManagerImpl != null && (fragmentManagerImpl.mStateSaved || fragmentManagerImpl.mStopped)) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Fragment already added and state has been saved");
            throw null;
        }
        fragmentInstantiate.mArguments = bundle;
        fragmentInstantiate.mWho = fragmentState.mWho;
        fragmentInstantiate.mFromLayout = fragmentState.mFromLayout;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = fragmentState.mFragmentId;
        fragmentInstantiate.mContainerId = fragmentState.mContainerId;
        fragmentInstantiate.mTag = fragmentState.mTag;
        fragmentInstantiate.mRetainInstance = fragmentState.mRetainInstance;
        fragmentInstantiate.mRemoving = fragmentState.mRemoving;
        fragmentInstantiate.mDetached = fragmentState.mDetached;
        fragmentInstantiate.mHidden = fragmentState.mHidden;
        fragmentInstantiate.mMaxState = Lifecycle$State.values()[fragmentState.mMaxLifecycleState];
        Bundle bundle2 = fragmentState.mSavedFragmentState;
        if (bundle2 != null) {
            fragmentInstantiate.mSavedFragmentState = bundle2;
        } else {
            fragmentInstantiate.mSavedFragmentState = new Bundle();
        }
        this.mFragment = fragmentInstantiate;
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentInstantiate);
        }
    }

    public final void activityCreated() {
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mState = 3;
        fragment.mCalled = false;
        ((DialogFragment) fragment).mCalled = true;
        if (!fragment.mCalled) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onActivityCreated()");
            return;
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fragment);
        }
        fragment.mSavedFragmentState = null;
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStateSaved = false;
        fragmentManagerImpl.mStopped = false;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl.dispatchStateChange(4);
        this.mDispatcher.dispatchOnFragmentActivityCreated(false);
    }

    public final void attach() {
        FragmentStateManager fragmentStateManager;
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        MetadataRepo metadataRepo = this.mFragmentStore;
        if (fragment2 != null) {
            fragmentStateManager = (FragmentStateManager) ((HashMap) metadataRepo.mEmojiCharArray).get(fragment2.mWho);
            if (fragmentStateManager == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                Fragment fragment3 = fragment.mTarget;
                sb.append(" declared target fragment ");
                sb.append(fragment3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
        } else {
            String str = fragment.mTargetWho;
            if (str != null) {
                fragmentStateManager = (FragmentStateManager) ((HashMap) metadataRepo.mEmojiCharArray).get(str);
                if (fragmentStateManager == null) {
                    StringBuilder sb2 = new StringBuilder("Fragment ");
                    sb2.append(fragment);
                    String str2 = fragment.mTargetWho;
                    sb2.append(" declared target fragment ");
                    sb2.append(str2);
                    sb2.append(" that does not belong to this FragmentManager!");
                    throw new IllegalStateException(sb2.toString());
                }
            } else {
                fragmentStateManager = null;
            }
        }
        if (fragmentStateManager != null) {
            fragmentStateManager.moveToExpectedState();
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
        fragment.mHost = fragmentManagerImpl.mHost;
        fragment.mParentFragment = fragmentManagerImpl.mParent;
        ViewPager.AnonymousClass4 anonymousClass4 = this.mDispatcher;
        anonymousClass4.dispatchOnFragmentPreAttached(false);
        ArrayList arrayList = fragment.mOnPreAttachedListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            DialogFragment dialogFragment = ((Fragment.AnonymousClass2) obj).this$0;
            dialogFragment.mSavedStateRegistryController.performAttach();
            SavedStateHandleSupport.enableSavedStateHandles(dialogFragment);
        }
        arrayList.clear();
        FragmentManagerImpl fragmentManagerImpl2 = fragment.mChildFragmentManager;
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = fragment.mHost;
        final DialogFragment dialogFragment2 = (DialogFragment) fragment;
        final Fragment.AnonymousClass5 anonymousClass5 = new Fragment.AnonymousClass5();
        fragmentManagerImpl2.attachController(fragmentActivity$HostCallbacks, new Trace() { // from class: androidx.fragment.app.DialogFragment.5
            public final /* synthetic */ Fragment.AnonymousClass5 val$fragmentContainer;

            public AnonymousClass5(final Fragment.AnonymousClass5 anonymousClass52) {
                anonymousClass5 = anonymousClass52;
            }

            @Override // androidx.tracing.Trace
            public final View onFindViewById(int i2) {
                anonymousClass5.onHasView();
                Dialog dialog = DialogFragment.this.mDialog;
                if (dialog != null) {
                    return dialog.findViewById(i2);
                }
                return null;
            }

            @Override // androidx.tracing.Trace
            public final boolean onHasView() {
                anonymousClass5.onHasView();
                return DialogFragment.this.mDialogCreated;
            }
        }, fragment);
        fragment.mState = 0;
        fragment.mCalled = false;
        AppCompatActivity appCompatActivity = fragment.mHost.mContext;
        dialogFragment2.mCalled = true;
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks2 = dialogFragment2.mHost;
        if ((fragmentActivity$HostCallbacks2 != null ? fragmentActivity$HostCallbacks2.mActivity : null) != null) {
            dialogFragment2.mCalled = true;
        }
        dialogFragment2.mViewLifecycleOwnerLiveData.observeForever(dialogFragment2.mObserver);
        if (!dialogFragment2.mShownByMe) {
            dialogFragment2.mDismissed = false;
        }
        if (!fragment.mCalled) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = fragment.mFragmentManager.mOnAttachListeners.iterator();
        while (it.hasNext()) {
            ((FragmentOnAttachListener) it.next()).onAttachFragment$1();
        }
        FragmentManagerImpl fragmentManagerImpl3 = fragment.mChildFragmentManager;
        fragmentManagerImpl3.mStateSaved = false;
        fragmentManagerImpl3.mStopped = false;
        fragmentManagerImpl3.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl3.dispatchStateChange(0);
        anonymousClass4.dispatchOnFragmentAttached(false);
    }

    public final int computeExpectedState() {
        Fragment fragment = this.mFragment;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.mFragmentManagerState;
        int iOrdinal = fragment.mMaxState.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.mFromLayout) {
            boolean z = fragment.mInLayout;
            int i = this.mFragmentManagerState;
            iMin = z ? Math.max(i, 2) : i < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            DefaultSpecialEffectsController orCreateController = DefaultSpecialEffectsController.getOrCreateController(viewGroup, fragment.getParentFragmentManager().getSpecialEffectsControllerFactory());
            ArrayList arrayList = orCreateController.mPendingOperations;
            if (arrayList.size() > 0) {
                ((SpecialEffectsController$FragmentStateManagerOperation) arrayList.get(0)).getClass();
                throw null;
            }
            ArrayList arrayList2 = orCreateController.mRunningOperations;
            if (arrayList2.size() > 0) {
                ((SpecialEffectsController$FragmentStateManagerOperation) arrayList2.get(0)).getClass();
                throw null;
            }
        }
        if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void create() {
        Parcelable parcelable;
        Parcelable parcelable2;
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        boolean z = fragment.mIsCreated;
        Bundle bundle = fragment.mSavedFragmentState;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                fragment.mChildFragmentManager.restoreSaveStateInternal(parcelable);
                FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
                fragmentManagerImpl.mStateSaved = false;
                fragmentManagerImpl.mStopped = false;
                fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
                fragmentManagerImpl.dispatchStateChange(1);
            }
            fragment.mState = 1;
            return;
        }
        ViewPager.AnonymousClass4 anonymousClass4 = this.mDispatcher;
        anonymousClass4.dispatchOnFragmentPreCreated(false);
        Bundle bundle2 = fragment.mSavedFragmentState;
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mState = 1;
        fragment.mCalled = false;
        fragment.mLifecycleRegistry.addObserver(new LifecycleEventObserver() { // from class: androidx.fragment.app.Fragment.6
            public AnonymousClass6() {
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle$Event lifecycle$Event) {
                if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    Fragment.this.getClass();
                }
            }
        });
        fragment.mSavedStateRegistryController.performRestore(bundle2);
        DialogFragment dialogFragment = (DialogFragment) fragment;
        dialogFragment.mCalled = true;
        if (bundle2 != null && (parcelable2 = bundle2.getParcelable("android:support:fragments")) != null) {
            dialogFragment.mChildFragmentManager.restoreSaveStateInternal(parcelable2);
            FragmentManagerImpl fragmentManagerImpl2 = dialogFragment.mChildFragmentManager;
            fragmentManagerImpl2.mStateSaved = false;
            fragmentManagerImpl2.mStopped = false;
            fragmentManagerImpl2.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl2.dispatchStateChange(1);
        }
        FragmentManagerImpl fragmentManagerImpl3 = dialogFragment.mChildFragmentManager;
        if (fragmentManagerImpl3.mCurState < 1) {
            fragmentManagerImpl3.mStateSaved = false;
            fragmentManagerImpl3.mStopped = false;
            fragmentManagerImpl3.mNonConfig.mIsStateSaved = false;
            fragmentManagerImpl3.dispatchStateChange(1);
        }
        new Handler();
        dialogFragment.mShowsDialog = dialogFragment.mContainerId == 0;
        if (bundle2 != null) {
            dialogFragment.mStyle = bundle2.getInt("android:style", 0);
            dialogFragment.mTheme = bundle2.getInt("android:theme", 0);
            dialogFragment.mCancelable = bundle2.getBoolean("android:cancelable", true);
            dialogFragment.mShowsDialog = bundle2.getBoolean("android:showsDialog", dialogFragment.mShowsDialog);
            dialogFragment.mBackStackId = bundle2.getInt("android:backStackId", -1);
        }
        fragment.mIsCreated = true;
        if (!fragment.mCalled) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onCreate()");
        } else {
            fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_CREATE);
            anonymousClass4.dispatchOnFragmentCreated(false);
        }
    }

    public final void createView() {
        String resourceName;
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout) {
            return;
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i = fragment.mContainerId;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Cannot create fragment ", fragment, " for a container view with no id");
                    return;
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.mContainer.onFindViewById(i);
                if (viewGroup == null) {
                    if (!fragment.mRestored) {
                        try {
                            resourceName = fragment.requireContext().getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
                    FragmentStrictMode.logIfDebuggingEnabled(new FragmentReuseViolation(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    FragmentStrictMode.getNearestPolicy(fragment).getClass();
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(fragment.mSavedFragmentState);
        fragment.mState = 2;
    }

    public final void destroy() {
        boolean z;
        Fragment fragmentFindActiveFragment;
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        int i = 0;
        boolean z2 = fragment.mRemoving && !fragment.isInBackStack();
        MetadataRepo metadataRepo = this.mFragmentStore;
        if (z2) {
        }
        if (!z2) {
            FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) metadataRepo.mTypeface;
            if (!((fragmentManagerViewModel.mRetainedFragments.containsKey(fragment.mWho) && fragmentManagerViewModel.mStateAutomaticallySaved) ? fragmentManagerViewModel.mHasBeenCleared : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentFindActiveFragment = metadataRepo.findActiveFragment(str)) != null && fragmentFindActiveFragment.mRetainInstance) {
                    fragment.mTarget = fragmentFindActiveFragment;
                }
                fragment.mState = 0;
                return;
            }
        }
        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = fragment.mHost;
        if (fragmentActivity$HostCallbacks != null) {
            z = ((FragmentManagerViewModel) metadataRepo.mTypeface).mHasBeenCleared;
        } else {
            z = fragmentActivity$HostCallbacks.mContext != null ? !r5.isChangingConfigurations() : true;
        }
        if (z2 || z) {
            ((FragmentManagerViewModel) metadataRepo.mTypeface).clearNonConfigState(fragment);
        }
        fragment.mChildFragmentManager.dispatchDestroy();
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_DESTROY);
        fragment.mState = 0;
        fragment.mIsCreated = false;
        fragment.mCalled = true;
        this.mDispatcher.dispatchOnFragmentDestroyed(false);
        ArrayList activeFragmentStateManagers = metadataRepo.getActiveFragmentStateManagers();
        int size = activeFragmentStateManagers.size();
        while (i < size) {
            Object obj = activeFragmentStateManagers.get(i);
            i++;
            FragmentStateManager fragmentStateManager = (FragmentStateManager) obj;
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = metadataRepo.findActiveFragment(str2);
        }
        metadataRepo.makeInactive(this);
    }

    public final void destroyFragmentView() {
        LoaderManagerImpl$LoaderViewModel loaderManagerImpl$LoaderViewModel;
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        fragment.mChildFragmentManager.dispatchStateChange(1);
        fragment.mState = 1;
        fragment.mCalled = false;
        DialogFragment dialogFragment = (DialogFragment) fragment;
        dialogFragment.mCalled = true;
        Dialog dialog = dialogFragment.mDialog;
        if (dialog != null) {
            dialogFragment.mViewDestroyed = true;
            dialog.setOnDismissListener(null);
            dialogFragment.mDialog.dismiss();
            if (!dialogFragment.mDismissed) {
                dialogFragment.onDismiss(dialogFragment.mDialog);
            }
            dialogFragment.mDialog = null;
            dialogFragment.mDialogCreated = false;
        }
        if (!fragment.mCalled) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onDestroyView()");
            return;
        }
        ViewModelStore viewModelStore = fragment.getViewModelStore();
        viewModelStore.getClass();
        CreationExtras.Empty empty = CreationExtras.Empty.INSTANCE;
        empty.getClass();
        String canonicalName = LoaderManagerImpl$LoaderViewModel.class.getCanonicalName();
        if (canonicalName == null) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Local and anonymous classes can not be ViewModels");
            return;
        }
        String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
        LinkedHashMap linkedHashMap = viewModelStore.map;
        ViewModel viewModel = (ViewModel) linkedHashMap.get(strConcat);
        if (LoaderManagerImpl$LoaderViewModel.class.isInstance(viewModel)) {
            viewModel.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(empty.map);
            linkedHashMap2.put(SavedStateHandleSupport$DEFAULT_ARGS_KEY$1.INSTANCE$1, strConcat);
            try {
                loaderManagerImpl$LoaderViewModel = new LoaderManagerImpl$LoaderViewModel();
            } catch (AbstractMethodError unused) {
                loaderManagerImpl$LoaderViewModel = new LoaderManagerImpl$LoaderViewModel();
            }
            viewModel = loaderManagerImpl$LoaderViewModel;
            ViewModel viewModel2 = (ViewModel) linkedHashMap.put(strConcat, viewModel);
            if (viewModel2 != null) {
                viewModel2.onCleared();
            }
        }
        SparseArrayCompat sparseArrayCompat = ((LoaderManagerImpl$LoaderViewModel) viewModel).mLoaders;
        if (sparseArrayCompat.size > 0) {
            sparseArrayCompat.values[0].getClass();
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
            return;
        }
        fragment.mPerformedCreateView = false;
        this.mDispatcher.dispatchOnFragmentViewDestroyed(false);
        fragment.mContainer = null;
        MutableLiveData mutableLiveData = fragment.mViewLifecycleOwnerLiveData;
        mutableLiveData.getClass();
        MutableLiveData.assertMainThread("setValue");
        mutableLiveData.mVersion++;
        mutableLiveData.mData = null;
        mutableLiveData.dispatchingValue(null);
        fragment.mInLayout = false;
    }

    public final void detach() {
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.mState = -1;
        fragment.mCalled = false;
        DialogFragment dialogFragment = (DialogFragment) fragment;
        boolean z = true;
        dialogFragment.mCalled = true;
        if (!dialogFragment.mShownByMe && !dialogFragment.mDismissed) {
            dialogFragment.mDismissed = true;
        }
        MutableLiveData mutableLiveData = dialogFragment.mViewLifecycleOwnerLiveData;
        TermuxService.AnonymousClass1 anonymousClass1 = dialogFragment.mObserver;
        mutableLiveData.getClass();
        MutableLiveData.assertMainThread("removeObserver");
        LiveData$ObserverWrapper liveData$ObserverWrapper = (LiveData$ObserverWrapper) mutableLiveData.mObservers.remove(anonymousClass1);
        if (liveData$ObserverWrapper != null) {
            liveData$ObserverWrapper.detachObserver();
            liveData$ObserverWrapper.activeStateChanged(false);
        }
        if (!fragment.mCalled) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onDetach()");
            return;
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        if (!fragmentManagerImpl.mDestroyed) {
            fragmentManagerImpl.dispatchDestroy();
            fragment.mChildFragmentManager = new FragmentManagerImpl();
        }
        this.mDispatcher.dispatchOnFragmentDetached(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) this.mFragmentStore.mTypeface;
            if (fragmentManagerViewModel.mRetainedFragments.containsKey(fragment.mWho) && fragmentManagerViewModel.mStateAutomaticallySaved) {
                z = fragmentManagerViewModel.mHasBeenCleared;
            }
            if (!z) {
                return;
            }
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void ensureInflatedView() {
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
            fragment.performCreateView(fragment.mSavedFragmentState);
        }
    }

    public final void moveToExpectedState() {
        MetadataRepo metadataRepo = this.mFragmentStore;
        boolean z = this.mMovingToState;
        Fragment fragment = this.mFragment;
        if (z) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.mMovingToState = true;
            boolean z2 = false;
            while (true) {
                int iComputeExpectedState = computeExpectedState();
                int i = fragment.mState;
                if (iComputeExpectedState == i) {
                    if (!z2 && i == -1 && fragment.mRemoving && !fragment.isInBackStack()) {
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        ((FragmentManagerViewModel) metadataRepo.mTypeface).clearNonConfigState(fragment);
                        metadataRepo.makeInactive(this);
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
                        if (fragmentManagerImpl != null && fragment.mAdded && FragmentManagerImpl.isMenuAvailable(fragment)) {
                            fragmentManagerImpl.mNeedMenuInvalidate = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.mChildFragmentManager.dispatchOnHiddenChanged();
                    }
                    this.mMovingToState = false;
                    return;
                }
                if (iComputeExpectedState <= i) {
                    switch (i - 1) {
                        case -1:
                            detach();
                            break;
                        case 0:
                            destroy();
                            break;
                        case 1:
                            destroyFragmentView();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            stop();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            pause();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            attach();
                            break;
                        case 1:
                            create();
                            break;
                        case 2:
                            ensureInflatedView();
                            createView();
                            break;
                        case 3:
                            activityCreated();
                            break;
                        case 4:
                            fragment.mState = 4;
                            break;
                        case 5:
                            start();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            resume();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.mMovingToState = false;
            throw th;
        }
    }

    public final void pause() {
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.mChildFragmentManager.dispatchStateChange(5);
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_PAUSE);
        fragment.mState = 6;
        fragment.mCalled = true;
        this.mDispatcher.dispatchOnFragmentPaused(false);
    }

    public final void restoreState(ClassLoader classLoader) {
        Fragment fragment = this.mFragment;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("android:view_registry_state");
        String string = fragment.mSavedFragmentState.getString("android:target_state");
        fragment.mTargetWho = string;
        if (string != null) {
            fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        boolean z = fragment.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        fragment.mUserVisibleHint = z;
        if (z) {
            return;
        }
        fragment.mDeferStart = true;
    }

    public final void resume() {
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
        View view = animationInfo == null ? null : animationInfo.mFocusedView;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        fragment.ensureAnimationInfo().mFocusedView = null;
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mChildFragmentManager.execPendingActions(true);
        fragment.mState = 7;
        fragment.mCalled = true;
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_RESUME);
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStateSaved = false;
        fragmentManagerImpl.mStopped = false;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl.dispatchStateChange(7);
        this.mDispatcher.dispatchOnFragmentResumed(false);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final void start() {
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mChildFragmentManager.execPendingActions(true);
        fragment.mState = 5;
        fragment.mCalled = false;
        DialogFragment dialogFragment = (DialogFragment) fragment;
        dialogFragment.mCalled = true;
        Dialog dialog = dialogFragment.mDialog;
        if (dialog != null) {
            dialogFragment.mViewDestroyed = false;
            dialog.show();
            View decorView = dialogFragment.mDialog.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, dialogFragment);
            decorView.setTag(R.id.view_tree_view_model_store_owner, dialogFragment);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, dialogFragment);
        }
        if (!fragment.mCalled) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onStart()");
            return;
        }
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_START);
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStateSaved = false;
        fragmentManagerImpl.mStopped = false;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl.dispatchStateChange(5);
        this.mDispatcher.dispatchOnFragmentStarted(false);
    }

    public final void stop() {
        boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
        Fragment fragment = this.mFragment;
        if (zIsLoggingEnabled) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStopped = true;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = true;
        fragmentManagerImpl.dispatchStateChange(4);
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle$Event.ON_STOP);
        fragment.mState = 4;
        fragment.mCalled = false;
        DialogFragment dialogFragment = (DialogFragment) fragment;
        dialogFragment.mCalled = true;
        Dialog dialog = dialogFragment.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
        if (fragment.mCalled) {
            this.mDispatcher.dispatchOnFragmentStopped(false);
        } else {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(fragment, " did not call through to super.onStop()");
        }
    }

    public FragmentStateManager(ViewPager.AnonymousClass4 anonymousClass4, MetadataRepo metadataRepo, Fragment fragment) {
        this.mDispatcher = anonymousClass4;
        this.mFragmentStore = metadataRepo;
        this.mFragment = fragment;
    }

    public FragmentStateManager(ViewPager.AnonymousClass4 anonymousClass4, MetadataRepo metadataRepo, Fragment fragment, FragmentState fragmentState) {
        this.mDispatcher = anonymousClass4;
        this.mFragmentStore = metadataRepo;
        this.mFragment = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.mSavedFragmentState;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }
}
