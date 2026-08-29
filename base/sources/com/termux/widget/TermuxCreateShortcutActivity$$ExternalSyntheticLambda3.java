package com.termux.widget;

import android.content.DialogInterface;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.api.DialogAPI$DialogActivity;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxCreateShortcutActivity$$ExternalSyntheticLambda3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TermuxCreateShortcutActivity$$ExternalSyntheticLambda3(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                int i2 = TermuxCreateShortcutActivity.$r8$clinit;
                ((TermuxCreateShortcutActivity) obj).finish();
                break;
            default:
                DialogAPI$DialogActivity.InputDialog inputDialog = (DialogAPI$DialogActivity.InputDialog) obj;
                inputDialog.activity.onBackPressed();
                TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = inputDialog.inputResult;
                termuxTerminalSessionActivityClient.mBellSoundId = -2;
                inputDialog.resultListener.onResult(termuxTerminalSessionActivityClient);
                break;
        }
    }
}
