package com.termux.app;

import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
import android.view.WindowManager;
import android.widget.Toast;
import com.termux.R;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxAppShell$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ TermuxAppShell$$ExternalSyntheticLambda1(TermuxService termuxService, TermuxAppShell termuxAppShell, int i) {
        this.$r8$classId = 0;
        this.f$0 = termuxService;
        this.f$1 = termuxAppShell;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$1;
        Context context = this.f$0;
        switch (i) {
            case 0:
                TermuxService termuxService = (TermuxService) context;
                Log.i("TermuxService", "The onTermuxTaskExited() callback called for TermuxTask command");
                termuxService.mTermuxTasks.remove((TermuxAppShell) obj);
                termuxService.updateNotification();
                break;
            case 1:
                TermuxFileReceiverActivity termuxFileReceiverActivity = (TermuxFileReceiverActivity) context;
                IOException iOException = (IOException) obj;
                if (termuxFileReceiverActivity.mIsVisible) {
                    termuxFileReceiverActivity.showErrorDialogAndQuit("Error saving file:\n\n" + iOException);
                }
                break;
            case 2:
                TermuxActivity termuxActivity = (TermuxActivity) context;
                try {
                    new AlertDialog.Builder(termuxActivity).setTitle(R.string.bootstrap_error_title).setMessage(R.string.bootstrap_error_body).setNegativeButton(R.string.bootstrap_error_abort, new TermuxActivity$$ExternalSyntheticLambda1(termuxActivity, 1)).setPositiveButton(R.string.bootstrap_error_try_again, new TermuxInstaller$$ExternalSyntheticLambda6(termuxActivity, 0, (TermuxActivity$$ExternalSyntheticLambda0) obj)).show();
                } catch (WindowManager.BadTokenException unused) {
                    return;
                }
                break;
            default:
                Toast.makeText(context, (String) obj, 1).show();
                break;
        }
    }

    public /* synthetic */ TermuxAppShell$$ExternalSyntheticLambda1(Context context, Object obj, int i) {
        this.$r8$classId = i;
        this.f$0 = context;
        this.f$1 = obj;
    }
}
