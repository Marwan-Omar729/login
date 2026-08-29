package androidx.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.profileinstaller.FileSectionType$EnumUnboxingLocalUtility;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends Trace {
    public final int mOrientation;
    public final Trace mOrientationHelper;
    public final boolean mReverseLayout;
    public boolean mStackFromEnd = false;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        RecyclerView$LayoutManager$Properties properties = Trace.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0 && i3 != 1) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(FileSectionType$EnumUnboxingLocalUtility.m("invalid orientation:", i3));
            throw null;
        }
        if (i3 != this.mOrientation || this.mOrientationHelper == null) {
            this.mOrientationHelper = Trace.createOrientationHelper(this, i3);
            this.mOrientation = i3;
        }
        boolean z = properties.reverseLayout;
        if (z != this.mReverseLayout) {
            this.mReverseLayout = z;
        }
        setStackFromEnd(properties.stackFromEnd);
    }

    public void setStackFromEnd(boolean z) {
        if (this.mStackFromEnd == z) {
            return;
        }
        this.mStackFromEnd = z;
    }
}
