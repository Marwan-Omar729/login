package androidx.core.view;

import android.content.Context;
import android.view.VelocityTracker;
import com.termux.app.TermuxService;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class DifferentialMotionFlingController {
    public final Context mContext;
    public float mLastFlingVelocity;
    public final TermuxService.AnonymousClass1 mTarget;
    public VelocityTracker mVelocityTracker;
    public int mLastProcessedAxis = -1;
    public int mLastProcessedSource = -1;
    public int mLastProcessedDeviceId = -1;
    public final int[] mFlingVelocityThresholds = {Integer.MAX_VALUE, 0};

    public DifferentialMotionFlingController(Context context, TermuxService.AnonymousClass1 anonymousClass1) {
        this.mContext = context;
        this.mTarget = anonymousClass1;
    }
}
