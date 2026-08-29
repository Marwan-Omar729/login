package androidx.core.view.insets;

import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsAnimation;
import androidx.core.graphics.Insets;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class SystemBarStateMonitor {
    public final ArrayList mCallbacks = new ArrayList();
    public int mColorHint;
    public final AnonymousClass1 mDetector;
    public Insets mInsets;
    public Insets mInsetsIgnoringVisibility;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, androidx.core.view.insets.SystemBarStateMonitor$1] */
    public SystemBarStateMonitor(final ViewGroup viewGroup) {
        View childAt;
        Insets insets = Insets.NONE;
        this.mInsets = insets;
        this.mInsetsIgnoringVisibility = insets;
        Drawable background = viewGroup.getBackground();
        this.mColorHint = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        final ?? r0 = new View(viewGroup.getContext()) { // from class: androidx.core.view.insets.SystemBarStateMonitor.1
            @Override // android.view.View
            public final void onConfigurationChanged(Configuration configuration) {
                SystemBarStateMonitor systemBarStateMonitor = SystemBarStateMonitor.this;
                ArrayList arrayList = systemBarStateMonitor.mCallbacks;
                Drawable background2 = viewGroup.getBackground();
                int color = background2 instanceof ColorDrawable ? ((ColorDrawable) background2).getColor() : 0;
                if (systemBarStateMonitor.mColorHint != color) {
                    systemBarStateMonitor.mColorHint = color;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = ((ProtectionGroup) arrayList.get(size)).mProtections;
                        int size2 = arrayList2.size() - 1;
                        if (size2 >= 0) {
                            arrayList2.get(size2).getClass();
                            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                            return;
                        }
                    }
                }
            }
        };
        this.mDetector = r0;
        r0.setVisibility(8);
        r0.setWillNotDraw(true);
        InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0 = new InputConnectionCompat$$ExternalSyntheticLambda0(1, this);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(r0, inputConnectionCompat$$ExternalSyntheticLambda0);
        r0.setWindowInsetsAnimationCallback(new WindowInsetsAnimationCompat$Impl30$ProxyCallback(new Trace() { // from class: androidx.core.view.insets.SystemBarStateMonitor.2
            public final HashMap mAnimationSidesMap = new HashMap();

            @Override // androidx.tracing.Trace
            public final void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
                ArrayList arrayList = SystemBarStateMonitor.this.mCallbacks;
                if ((((WindowInsetsAnimation) windowInsetsAnimationCompat.mImpl.this$0).getTypeMask() & 519) != 0) {
                    this.mAnimationSidesMap.remove(windowInsetsAnimationCompat);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ProtectionGroup protectionGroup = (ProtectionGroup) arrayList.get(size);
                        int i = protectionGroup.mAnimationCount;
                        boolean z = i > 0;
                        int i2 = i - 1;
                        protectionGroup.mAnimationCount = i2;
                        if (z && i2 == 0) {
                            ArrayList arrayList2 = protectionGroup.mProtections;
                            int size2 = arrayList2.size() - 1;
                            if (size2 >= 0) {
                                arrayList2.get(size2).getClass();
                                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                                return;
                            }
                        }
                    }
                }
            }

            @Override // androidx.tracing.Trace
            public final void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
                ArrayList arrayList = SystemBarStateMonitor.this.mCallbacks;
                if ((((WindowInsetsAnimation) windowInsetsAnimationCompat.mImpl.this$0).getTypeMask() & 519) != 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ((ProtectionGroup) arrayList.get(size)).mAnimationCount++;
                    }
                }
            }

            @Override // androidx.tracing.Trace
            public final WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
                ArrayList arrayList = SystemBarStateMonitor.this.mCallbacks;
                RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) list.get(size);
                    Integer num = (Integer) this.mAnimationSidesMap.get(windowInsetsAnimationCompat);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        float alpha = ((WindowInsetsAnimation) windowInsetsAnimationCompat.mImpl.this$0).getAlpha();
                        if ((iIntValue & 1) != 0) {
                            rectF.left = alpha;
                        }
                        if ((iIntValue & 2) != 0) {
                            rectF.top = alpha;
                        }
                        if ((iIntValue & 4) != 0) {
                            rectF.right = alpha;
                        }
                        if ((iIntValue & 8) != 0) {
                            rectF.bottom = alpha;
                        }
                    }
                }
                WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
                Insets.min(impl.getInsets(519), impl.getInsets(64));
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ArrayList arrayList2 = ((ProtectionGroup) arrayList.get(size2)).mProtections;
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        arrayList2.get(size3).getClass();
                        DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                        return null;
                    }
                }
                return windowInsetsCompat;
            }

            @Override // androidx.tracing.Trace
            public final ViewPager.AnonymousClass4 onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, ViewPager.AnonymousClass4 anonymousClass4) {
                if ((((WindowInsetsAnimation) windowInsetsAnimationCompat.mImpl.this$0).getTypeMask() & 519) != 0) {
                    Insets insets2 = (Insets) anonymousClass4.this$0;
                    Insets insets3 = (Insets) anonymousClass4.mTempRect;
                    int i = insets2.left != insets3.left ? 1 : 0;
                    if (insets2.top != insets3.top) {
                        i |= 2;
                    }
                    if (insets2.right != insets3.right) {
                        i |= 4;
                    }
                    if (insets2.bottom != insets3.bottom) {
                        i |= 8;
                    }
                    this.mAnimationSidesMap.put(windowInsetsAnimationCompat, Integer.valueOf(i));
                }
                return anonymousClass4;
            }
        }));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView((View) r0, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.core.view.insets.SystemBarStateMonitor.3
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    viewGroup.addView(r0, 0);
                    view.removeOnAttachStateChangeListener(this);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    viewGroup.addView(r0, 0);
                    view.removeOnAttachStateChangeListener(this);
                }
            });
        }
    }
}
