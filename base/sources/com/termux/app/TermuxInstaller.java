package com.termux.app;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
abstract class TermuxInstaller {
    public static boolean deleteDir(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!deleteDir(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static native byte[] getZip();

    public static void setupBootstrapIfNeeded(TermuxActivity termuxActivity, TermuxActivity$$ExternalSyntheticLambda0 termuxActivity$$ExternalSyntheticLambda0) {
        new File(termuxActivity.getFilesDir(), "home").mkdir();
        if (((UserManager) termuxActivity.getSystemService("user")).getSerialNumberForUser(UserHandle.getUserHandleForUid(termuxActivity.getApplicationInfo().uid)) != 0) {
            SAFAPI.showMessage(termuxActivity, termuxActivity.getString(R.string.bootstrap_error_title), termuxActivity.getString(R.string.bootstrap_error_not_primary_user_message), null, new TermuxMessageDialogUtils$$ExternalSyntheticLambda5());
        } else if ((termuxActivity.getApplicationInfo().flags & 262144) != 0) {
            new AlertDialog.Builder(termuxActivity).setTitle(R.string.bootstrap_error_installed_on_portable_sd).show();
        } else if (new File("/data/data/com.termux/files/usr").exists()) {
            termuxActivity$$ExternalSyntheticLambda0.run();
        } else {
            new Thread(new TermuxAppShell$$ExternalSyntheticLambda0(termuxActivity, termuxActivity$$ExternalSyntheticLambda0, ProgressDialog.show(termuxActivity, null, termuxActivity.getString(R.string.bootstrap_installer_body), true, false), 1)).start();
        }
    }

    public static void showBootstrapErrorDialog(TermuxActivity termuxActivity, TermuxActivity$$ExternalSyntheticLambda0 termuxActivity$$ExternalSyntheticLambda0, String str) {
        Log.e("termux", "Bootstrap Error: ".concat(str));
        termuxActivity.runOnUiThread(new TermuxAppShell$$ExternalSyntheticLambda1(termuxActivity, termuxActivity$$ExternalSyntheticLambda0, 2));
    }
}
