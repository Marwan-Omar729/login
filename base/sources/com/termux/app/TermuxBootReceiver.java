package com.termux.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxBootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!"android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            Log.e("termux", "Unexpected intent: " + intent.getAction());
            return;
        }
        Log.i("termux", "Received BOOT_COMPLETED on boot");
        String[] strArr = {"/.config/termux/boot", "/.termux/boot"};
        for (int i = 0; i < 2; i++) {
            String str = "/data/data/com.termux/files/home" + strArr[i];
            File[] fileArrListFiles = new File(str).listFiles();
            Log.i("termux", "Boot scripts in " + str + ": " + Arrays.toString(fileArrListFiles));
            if (fileArrListFiles != null) {
                Arrays.sort(fileArrListFiles, Comparator.comparing(new TermuxBootReceiver$$ExternalSyntheticLambda0(0)));
                for (File file : fileArrListFiles) {
                    if (!file.canRead() && !file.setReadable(true)) {
                        Log.e("termux", "Cannot set file readable: " + file.getAbsolutePath());
                    } else if (file.canExecute() || file.setExecutable(true)) {
                        context.startForegroundService(new Intent("com.termux.service.action.service_execute").setData(Uri.fromFile(file)).setClass(context, TermuxService.class).putExtra("com.termux.execute.background", true));
                    } else {
                        Log.e("termux", "Cannot set file executable: " + file.getAbsolutePath());
                    }
                }
            }
        }
    }
}
