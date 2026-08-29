package androidx.core.util;

import android.app.Notification;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class Pair {
    public final Notification.Builder first;
    public final Object second;

    public Pair(Notification.Builder builder, String str) {
        this.first = builder;
        this.second = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return pair.first.equals(this.first) && Objects.equals(pair.second, this.second);
    }

    public final int hashCode() {
        int iHashCode = this.first.hashCode();
        Object obj = this.second;
        return (obj == null ? 0 : obj.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.first + " " + this.second + "}";
    }
}
