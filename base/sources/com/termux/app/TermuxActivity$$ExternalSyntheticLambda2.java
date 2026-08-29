package com.termux.app;

import android.content.DialogInterface;
import com.termux.terminal.TerminalSession;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxActivity$$ExternalSyntheticLambda2 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TermuxActivity$$ExternalSyntheticLambda2(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                int i3 = TermuxActivity.$r8$clinit;
                dialogInterface.dismiss();
                ((TerminalSession) obj).finishIfRunning();
                break;
            default:
                int i4 = TermuxFileReceiverActivity.$r8$clinit;
                ((TermuxFileReceiverActivity) obj).finish();
                break;
        }
    }
}
