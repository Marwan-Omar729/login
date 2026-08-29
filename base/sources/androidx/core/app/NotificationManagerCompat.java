package androidx.core.app;

import android.app.NotificationManager;
import android.content.ContextWrapper;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class NotificationManagerCompat {
    public final NotificationManager mNotificationManager;

    static {
        new HashSet();
    }

    public NotificationManagerCompat(ContextWrapper contextWrapper) {
        this.mNotificationManager = (NotificationManager) contextWrapper.getSystemService("notification");
    }
}
