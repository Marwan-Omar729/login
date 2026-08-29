package androidx.core.view;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import androidx.core.graphics.Insets;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import com.termux.app.TermuxService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsAnimationCompat$Impl30$ProxyCallback extends WindowInsetsAnimation.Callback {
    public final HashMap mAnimations;
    public final Trace mCompat;
    public List mRORunningAnimations;
    public ArrayList mTmpRunningAnimations;

    public WindowInsetsAnimationCompat$Impl30$ProxyCallback(Trace trace) {
        super(0);
        this.mAnimations = new HashMap();
        this.mCompat = trace;
    }

    public final WindowInsetsAnimationCompat getWindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.mAnimations;
        WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) map.get(windowInsetsAnimation);
        if (windowInsetsAnimationCompat != null) {
            return windowInsetsAnimationCompat;
        }
        WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = new WindowInsetsAnimationCompat();
        new WindowInsetsAnimation(0, null, 0L);
        windowInsetsAnimationCompat2.mImpl = new TermuxService.AnonymousClass1(11, windowInsetsAnimation);
        map.put(windowInsetsAnimation, windowInsetsAnimationCompat2);
        return windowInsetsAnimationCompat2;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.mCompat.onEnd(getWindowInsetsAnimationCompat(windowInsetsAnimation));
        this.mAnimations.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.mCompat.onPrepare(getWindowInsetsAnimationCompat(windowInsetsAnimation));
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.mTmpRunningAnimations;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.mTmpRunningAnimations = arrayList2;
            this.mRORunningAnimations = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = getWindowInsetsAnimationCompat(windowInsetsAnimation);
            ((WindowInsetsAnimation) windowInsetsAnimationCompat.mImpl.this$0).setFraction(windowInsetsAnimation.getFraction());
            this.mTmpRunningAnimations.add(windowInsetsAnimationCompat);
        }
        return this.mCompat.onProgress(WindowInsetsCompat.toWindowInsetsCompat(null, windowInsets), this.mRORunningAnimations).toWindowInsets();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ViewPager.AnonymousClass4 anonymousClass4OnStart = this.mCompat.onStart(getWindowInsetsAnimationCompat(windowInsetsAnimation), new ViewPager.AnonymousClass4(bounds));
        anonymousClass4OnStart.getClass();
        return new WindowInsetsAnimation.Bounds(((Insets) anonymousClass4OnStart.mTempRect).toPlatformInsets(), ((Insets) anonymousClass4OnStart.this$0).toPlatformInsets());
    }
}
