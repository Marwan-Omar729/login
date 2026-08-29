package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.collection.internal.Lock;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends Trace {
    public final int mOrientation;
    public final Trace mPrimaryOrientation;
    public final Trace mSecondaryOrientation;
    public final int mSpanCount;
    public final Lock[] mSpans;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mSpanCount = -1;
        new Rect();
        RecyclerView$LayoutManager$Properties properties = Trace.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0 && i3 != 1) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("invalid orientation.");
            throw null;
        }
        if (i3 != this.mOrientation) {
            this.mOrientation = i3;
            Trace trace = this.mPrimaryOrientation;
            this.mPrimaryOrientation = this.mSecondaryOrientation;
            this.mSecondaryOrientation = trace;
        }
        int i4 = properties.spanCount;
        if (i4 != this.mSpanCount) {
            this.mSpanCount = i4;
            new BitSet(this.mSpanCount);
            this.mSpans = new Lock[this.mSpanCount];
            for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                Lock[] lockArr = this.mSpans;
                Lock lock = new Lock(21);
                new ArrayList();
                lockArr[i5] = lock;
            }
        }
        this.mPrimaryOrientation = Trace.createOrientationHelper(this, this.mOrientation);
        this.mSecondaryOrientation = Trace.createOrientationHelper(this, 1 - this.mOrientation);
    }
}
