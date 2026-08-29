package com.google.android.material.bottomsheet;

import android.view.View;
import android.view.WindowInsetsAnimation;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.animation.AnimationUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class InsetsAnimationCallback extends Trace {
    public int startTranslationY;
    public int startY;
    public final int[] tmpLocation = new int[2];
    public final View view;

    public InsetsAnimationCallback(View view) {
        this.view = view;
    }

    @Override // androidx.tracing.Trace
    public final void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.view.setTranslationY(0.0f);
    }

    @Override // androidx.tracing.Trace
    public final void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        View view = this.view;
        int[] iArr = this.tmpLocation;
        view.getLocationOnScreen(iArr);
        this.startY = iArr[1];
    }

    @Override // androidx.tracing.Trace
    public final WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((WindowInsetsAnimation) ((WindowInsetsAnimationCompat) it.next()).mImpl.this$0).getTypeMask() & 8) != 0) {
                this.view.setTranslationY(AnimationUtils.lerp(this.startTranslationY, 0, ((WindowInsetsAnimation) r0.mImpl.this$0).getInterpolatedFraction()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.tracing.Trace
    public final ViewPager.AnonymousClass4 onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, ViewPager.AnonymousClass4 anonymousClass4) {
        View view = this.view;
        int[] iArr = this.tmpLocation;
        view.getLocationOnScreen(iArr);
        int i = this.startY - iArr[1];
        this.startTranslationY = i;
        view.setTranslationY(i);
        return anonymousClass4;
    }
}
