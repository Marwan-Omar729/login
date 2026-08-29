package com.termux.app.api;

import android.content.DialogInterface;
import com.termux.app.api.DialogAPI$DialogActivity;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ DialogAPI$DialogActivity.InputDialog f$0;
    public final /* synthetic */ DialogAPI$DialogActivity.InputResultListener f$1;

    public /* synthetic */ DialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1(DialogAPI$DialogActivity.InputDialog inputDialog, DialogAPI$DialogActivity.InputResultListener inputResultListener) {
        this.f$0 = inputDialog;
        this.f$1 = inputResultListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f$1.onResult(this.f$0.onDialogClick(i));
    }
}
