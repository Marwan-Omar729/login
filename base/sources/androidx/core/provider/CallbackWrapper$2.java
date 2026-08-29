package androidx.core.provider;

import android.os.Trace;
import androidx.emoji2.text.EmojiCompat;
import com.termux.app.TermuxService;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class CallbackWrapper$2 implements Runnable {
    public final /* synthetic */ int $r8$classId = 1;

    public /* synthetic */ CallbackWrapper$2() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                return;
            default:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (EmojiCompat.sInstance != null) {
                        EmojiCompat.get().load();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public CallbackWrapper$2(TermuxService.AnonymousClass1 anonymousClass1, int i) {
    }

    private final void run$androidx$core$provider$CallbackWrapper$2() {
    }
}
