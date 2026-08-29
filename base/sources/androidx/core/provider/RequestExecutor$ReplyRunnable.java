package androidx.core.provider;

import android.os.Handler;
import androidx.core.provider.FontRequestWorker;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class RequestExecutor$ReplyRunnable implements Runnable {
    public FontRequestWorker.AnonymousClass1 mCallable;
    public FontRequestWorker.AnonymousClass2 mConsumer;
    public Handler mHandler;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.mCallable.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.mHandler.post(new CallbackWrapper$1(this.mConsumer, 1, objCall));
    }
}
