package androidx.dynamicanimation.animation;

import androidx.collection.SimpleArrayMap;
import androidx.viewpager.widget.ViewPager;
import com.termux.app.TermuxService;
import com.termux.view.TerminalView$$ExternalSyntheticLambda0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationHandler {
    public static final ThreadLocal sAnimatorHandler = new ThreadLocal();
    public ViewPager.AnonymousClass4 mDurationScaleChangeListener;
    public final ViewPager.AnonymousClass4 mScheduler;
    public final SimpleArrayMap mDelayedCallbackStartTime = new SimpleArrayMap(0);
    public final ArrayList mAnimationCallbacks = new ArrayList();
    public final TermuxService.AnonymousClass1 mCallbackDispatcher = new TermuxService.AnonymousClass1(16, this);
    public final TerminalView$$ExternalSyntheticLambda0 mRunnable = new TerminalView$$ExternalSyntheticLambda0(7, this);
    public boolean mListDirty = false;
    public float mDurationScale = 1.0f;

    public AnimationHandler(ViewPager.AnonymousClass4 anonymousClass4) {
        this.mScheduler = anonymousClass4;
    }
}
