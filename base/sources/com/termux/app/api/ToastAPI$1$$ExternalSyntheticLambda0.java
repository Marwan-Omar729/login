package com.termux.app.api;

import android.widget.Toast;
import androidx.profileinstaller.DeviceProfileWriter;
import com.termux.app.TermuxService;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ToastAPI$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ ToastAPI$1$$ExternalSyntheticLambda0(DeviceProfileWriter deviceProfileWriter, int i, Object obj) {
        this.f$0 = deviceProfileWriter;
        this.f$2 = i;
        this.f$1 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$1;
        int i2 = this.f$2;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Toast.makeText((TermuxService) obj, ((ToastAPI$1) obj2).inputString, i2).show();
                break;
            default:
                ((DeviceProfileWriter) obj2).mDiagnostics.onResultReceived(i2, obj);
                break;
        }
    }

    public /* synthetic */ ToastAPI$1$$ExternalSyntheticLambda0(ToastAPI$1 toastAPI$1, TermuxService termuxService, int i) {
        this.f$0 = toastAPI$1;
        this.f$1 = termuxService;
        this.f$2 = i;
    }
}
