package com.termux.app;

import android.content.DialogInterface;
import androidx.appcompat.widget.TintInfo;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxInstaller$$ExternalSyntheticLambda6 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ TermuxInstaller$$ExternalSyntheticLambda6(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                dialogInterface.dismiss();
                TermuxInstaller.deleteDir(new File("/data/data/com.termux/files/usr"));
                TermuxInstaller.setupBootstrapIfNeeded((TermuxActivity) obj2, (TermuxActivity$$ExternalSyntheticLambda0) obj);
                break;
            default:
                String str = (String) ((CharSequence[]) obj)[i];
                TermuxActivity termuxActivity = (TermuxActivity) ((TintInfo) obj2).mTintList;
                SAFAPI.copyTextToClipboard(termuxActivity, str, termuxActivity.getString(R.string.msg_select_url_copied_to_clipboard));
                break;
        }
    }
}
