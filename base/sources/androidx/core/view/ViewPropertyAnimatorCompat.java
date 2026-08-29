package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.motion.MaterialBottomContainerBackHelper;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {
    public final WeakReference mView;

    public ViewPropertyAnimatorCompat(View view) {
        this.mView = new WeakReference(view);
    }

    public final void alpha(float f) {
        View view = (View) this.mView.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void cancel() {
        View view = (View) this.mView.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void setDuration(long j) {
        View view = (View) this.mView.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void setListener(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        View view = (View) this.mView.get();
        if (view != null) {
            if (viewPropertyAnimatorListener != null) {
                view.animate().setListener(new AnonymousClass1(viewPropertyAnimatorListener, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void translationY(float f) {
        View view = (View) this.mView.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.ViewPropertyAnimatorCompat$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object val$listener;

        public AnonymousClass1(ViewPropertyAnimatorListener viewPropertyAnimatorListener, View view) {
            this.$r8$classId = 0;
            this.val$listener = viewPropertyAnimatorListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            int i = this.$r8$classId;
            Object obj = this.val$listener;
            switch (i) {
                case 0:
                    ((ViewPropertyAnimatorListener) obj).onAnimationCancel();
                    break;
                case 1:
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                    actionBarOverlayLayout.mCurrentActionBarTopAnimator = null;
                    actionBarOverlayLayout.mAnimatingForFling = false;
                    break;
                case 2:
                case 3:
                default:
                    super.onAnimationCancel(animator);
                    break;
                case 4:
                    super.onAnimationCancel(animator);
                    FocusRingDrawable focusRingDrawable = (FocusRingDrawable) obj;
                    focusRingDrawable.interpolation = 1.0f;
                    focusRingDrawable.invalidateSelf();
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i = this.$r8$classId;
            Object obj = this.val$listener;
            switch (i) {
                case 0:
                    ((ViewPropertyAnimatorListener) obj).onAnimationEnd();
                    break;
                case 1:
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                    actionBarOverlayLayout.mCurrentActionBarTopAnimator = null;
                    actionBarOverlayLayout.mAnimatingForFling = false;
                    break;
                case 2:
                    AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) obj;
                    ArrayList arrayList = new ArrayList(animatedVectorDrawableCompat.mAnimationCallbacks);
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ColorStateList colorStateList = ((MaterialCheckBox.AnonymousClass1) arrayList.get(i2)).this$0.buttonTintList;
                        if (colorStateList != null) {
                            animatedVectorDrawableCompat.setTintList(colorStateList);
                        }
                    }
                    break;
                case 3:
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                    bottomSheetBehavior.setStateInternal(5);
                    WeakReference weakReference = bottomSheetBehavior.viewRef;
                    if (weakReference != null && weakReference.get() != null) {
                        ((View) bottomSheetBehavior.viewRef.get()).requestLayout();
                        break;
                    }
                    break;
                case 4:
                default:
                    super.onAnimationEnd(animator);
                    break;
                case 5:
                    MaterialBottomContainerBackHelper materialBottomContainerBackHelper = (MaterialBottomContainerBackHelper) obj;
                    materialBottomContainerBackHelper.view.setTranslationY(0.0f);
                    materialBottomContainerBackHelper.updateBackProgress(0.0f);
                    break;
                case 6:
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                    sideSheetBehavior.setStateInternal(5);
                    WeakReference weakReference2 = sideSheetBehavior.viewRef;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        ((View) sideSheetBehavior.viewRef.get()).requestLayout();
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            int i = this.$r8$classId;
            Object obj = this.val$listener;
            switch (i) {
                case 0:
                    ((ViewPropertyAnimatorListener) obj).onAnimationStart();
                    break;
                case 1:
                default:
                    super.onAnimationStart(animator);
                    break;
                case 2:
                    AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) obj;
                    ArrayList arrayList = new ArrayList(animatedVectorDrawableCompat.mAnimationCallbacks);
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        MaterialCheckBox materialCheckBox = ((MaterialCheckBox.AnonymousClass1) arrayList.get(i2)).this$0;
                        ColorStateList colorStateList = materialCheckBox.buttonTintList;
                        if (colorStateList != null) {
                            animatedVectorDrawableCompat.setTint(colorStateList.getColorForState(materialCheckBox.currentStateChecked, colorStateList.getDefaultColor()));
                        }
                    }
                    break;
            }
        }

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.val$listener = obj;
        }
    }
}
