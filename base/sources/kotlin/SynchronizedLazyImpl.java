package kotlin;

import androidx.activity.OnBackPressedDispatcher;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class SynchronizedLazyImpl implements Serializable {
    public OnBackPressedDispatcher.AnonymousClass3 initializer;
    public volatile Object _value = Unit.INSTANCE$1;
    public final Object lock = this;

    public SynchronizedLazyImpl(OnBackPressedDispatcher.AnonymousClass3 anonymousClass3) {
        this.initializer = anonymousClass3;
    }

    public final Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        Unit unit = Unit.INSTANCE$1;
        if (obj != unit) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == unit) {
                OnBackPressedDispatcher.AnonymousClass3 anonymousClass3 = this.initializer;
                anonymousClass3.getClass();
                objInvoke = anonymousClass3.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this._value != Unit.INSTANCE$1 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
