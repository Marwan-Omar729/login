package androidx.activity.result;

import androidx.fragment.app.FragmentManager$8;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultRegistry$CallbackAndContract {
    public final FragmentManager$8 mCallback;
    public final Trace mContract;

    public ActivityResultRegistry$CallbackAndContract(FragmentManager$8 fragmentManager$8, Trace trace) {
        this.mCallback = fragmentManager$8;
        this.mContract = trace;
    }
}
