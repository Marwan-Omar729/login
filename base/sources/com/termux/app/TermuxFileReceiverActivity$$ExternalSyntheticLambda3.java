package com.termux.app;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxFileReceiverActivity$$ExternalSyntheticLambda3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TermuxFileReceiverActivity f$0;

    public /* synthetic */ TermuxFileReceiverActivity$$ExternalSyntheticLambda3(TermuxFileReceiverActivity termuxFileReceiverActivity, int i) {
        this.$r8$classId = i;
        this.f$0 = termuxFileReceiverActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.$r8$classId;
        TermuxFileReceiverActivity termuxFileReceiverActivity = this.f$0;
        switch (i) {
            case 0:
                if (termuxFileReceiverActivity.mFinishOnDismissNameDialog) {
                    termuxFileReceiverActivity.finish();
                }
                break;
            default:
                int i2 = TermuxFileReceiverActivity.$r8$clinit;
                termuxFileReceiverActivity.finish();
                break;
        }
    }
}
