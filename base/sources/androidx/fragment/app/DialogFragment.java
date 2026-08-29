package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import androidx.activity.ComponentDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.profileinstaller.FileSectionType$EnumUnboxingLocalUtility;
import com.termux.app.TermuxService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public int mBackStackId;
    public boolean mCancelable;
    public boolean mCreatingDialog;
    public Dialog mDialog;
    public boolean mDialogCreated;
    public boolean mDismissed;
    public final TermuxService.AnonymousClass1 mObserver;
    public final AnonymousClass2 mOnCancelListener;
    public final AnonymousClass3 mOnDismissListener;
    public boolean mShownByMe;
    public boolean mShowsDialog;
    public int mStyle;
    public int mTheme;
    public boolean mViewDestroyed;

    /* JADX INFO: renamed from: androidx.fragment.app.DialogFragment$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass3 implements DialogInterface.OnDismissListener {
        public AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            DialogFragment dialogFragment = DialogFragment.this;
            Dialog dialog = dialogFragment.mDialog;
            if (dialog != null) {
                dialogFragment.onDismiss(dialog);
            }
        }
    }

    public DialogFragment() {
        new Toolbar.AnonymousClass2(6, this);
        this.mOnCancelListener = new AnonymousClass2();
        this.mOnDismissListener = new AnonymousClass3();
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new TermuxService.AnonymousClass1(21, this);
        this.mDialogCreated = false;
    }

    public final Dialog getDialog() {
        return this.mDialog;
    }

    public Dialog onCreateDialog() {
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new ComponentDialog(requireContext(), this.mTheme);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.mViewDestroyed) {
            return;
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
        }
        this.mViewDestroyed = true;
        if (this.mBackStackId >= 0) {
            final FragmentManagerImpl parentFragmentManager = getParentFragmentManager();
            final int i = this.mBackStackId;
            if (i < 0) {
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(FileSectionType$EnumUnboxingLocalUtility.m("Bad id: ", i));
                return;
            } else {
                parentFragmentManager.enqueueAction(new FragmentManager$OpGenerator(i) { // from class: androidx.fragment.app.FragmentManager$PopBackStackState
                    public final int mId;

                    {
                        this.mId = i;
                    }

                    @Override // androidx.fragment.app.FragmentManager$OpGenerator
                    public final boolean generateOps(ArrayList arrayList, ArrayList arrayList2) {
                        FragmentManagerImpl fragmentManagerImpl = this.this$0;
                        Fragment fragment = fragmentManagerImpl.mPrimaryNav;
                        int i2 = this.mId;
                        if (fragment == null || i2 >= 0 || !fragment.getChildFragmentManager().popBackStackImmediate()) {
                            return fragmentManagerImpl.popBackStackState(arrayList, arrayList2, i2, 1);
                        }
                        return false;
                    }
                }, true);
                this.mBackStackId = -1;
                return;
            }
        }
        BackStackRecord backStackRecord = new BackStackRecord(getParentFragmentManager());
        backStackRecord.mReorderingAllowed = true;
        FragmentManagerImpl fragmentManagerImpl = this.mFragmentManager;
        if (fragmentManagerImpl == null || fragmentManagerImpl == backStackRecord.mManager) {
            backStackRecord.addOp(new FragmentTransaction$Op(3, this));
            backStackRecord.commitInternal(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void performCreateView(Bundle bundle) {
        Bundle bundle2;
        this.mChildFragmentManager.noteStateNotSaved();
        this.mPerformedCreateView = true;
        getViewModelStore();
        if (this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    public void setupDialog(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.DialogFragment$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass2 implements DialogInterface.OnCancelListener {
        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
    }
}
