package androidx.core.view;

import android.view.WindowInsetsController;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsControllerCompat$Impl35 extends ViewPager.AnonymousClass4 {
    @Override // androidx.viewpager.widget.ViewPager.AnonymousClass4
    public final boolean isAppearanceLightStatusBars() {
        return (((WindowInsetsController) this.mTempRect).getSystemBarsAppearance() & 8) != 0;
    }

    @Override // androidx.viewpager.widget.ViewPager.AnonymousClass4
    public final void setAppearanceLightStatusBars(boolean z) {
        ((WindowInsetsController) this.mTempRect).setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // androidx.viewpager.widget.ViewPager.AnonymousClass4
    public final void setSystemBarsBehavior() {
        ((WindowInsetsController) this.mTempRect).setSystemBarsBehavior(2);
    }
}
