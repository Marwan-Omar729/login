package androidx.lifecycle;

import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewModel {
    public final HashMap mBagOfTags = new HashMap();
    public final LinkedHashSet mCloseables = new LinkedHashSet();

    public void onCleared() {
    }
}
