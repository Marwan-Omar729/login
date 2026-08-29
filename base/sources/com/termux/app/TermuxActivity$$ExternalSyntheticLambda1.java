package com.termux.app;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxActivity$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TermuxActivity f$0;

    public /* synthetic */ TermuxActivity$$ExternalSyntheticLambda1(TermuxActivity termuxActivity, int i) {
        this.$r8$classId = i;
        this.f$0 = termuxActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        TermuxActivity termuxActivity = this.f$0;
        switch (i2) {
            case 0:
                int i3 = TermuxActivity.$r8$clinit;
                termuxActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.termux.styling")));
                break;
            default:
                dialogInterface.dismiss();
                termuxActivity.finish();
                break;
        }
    }
}
