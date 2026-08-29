package com.termux.app;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxOpenReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            Log.e("TermuxOpenReceiver", "Called without intent data");
            return;
        }
        Log.v("TermuxOpenReceiver", "uri: \"" + data + "\", path: \"" + data.getPath() + "\", fragment: \"" + data.getFragment() + "\", scheme: \"" + data.getScheme() + "\"");
        String stringExtra = intent.getStringExtra("content-type");
        boolean booleanExtra = intent.getBooleanExtra("chooser", false);
        String action = intent.getAction() == null ? "android.intent.action.VIEW" : intent.getAction();
        action.getClass();
        if (!action.equals("android.intent.action.SEND") && !action.equals("android.intent.action.VIEW")) {
            Log.e("TermuxOpenReceiver", "Invalid action '" + action + "', using 'view'");
        }
        String scheme = data.getScheme();
        if (scheme != null && !"file".equals(scheme)) {
            Intent intent2 = new Intent(action, data);
            if (action.equals("android.intent.action.SEND")) {
                intent2.putExtra("android.intent.extra.TEXT", data.toString());
                intent2.setData(null);
            } else if (stringExtra != null) {
                intent2.setDataAndType(data, stringExtra);
            }
            intent2.addFlags(268435456);
            try {
                context.startActivity(intent2);
                return;
            } catch (ActivityNotFoundException unused) {
                Log.e("TermuxOpenReceiver", "No app handles the url " + data);
                return;
            }
        }
        String path = data.getPath();
        if (path == null || path.isEmpty()) {
            Log.e("TermuxOpenReceiver", "filePath is null or empty");
            return;
        }
        File file = new File(path);
        if (!file.isFile() || !file.canRead()) {
            Log.e("TermuxOpenReceiver", "Not a readable file: '" + file.getAbsolutePath() + "'");
            return;
        }
        Intent intentAddFlags = new Intent().setAction(action).addFlags(268435457);
        if (stringExtra == null) {
            String name = file.getName();
            stringExtra = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(name.lastIndexOf(46) + 1).toLowerCase(Locale.ROOT));
            if (stringExtra == null) {
                stringExtra = "application/octet-stream";
            }
        }
        Uri uriBuild = new Uri.Builder().scheme("content").authority("com.termux.files").path(file.getAbsolutePath()).build();
        if ("android.intent.action.SEND".equals(action)) {
            intentAddFlags.putExtra("android.intent.extra.STREAM", uriBuild);
            intentAddFlags.setType(stringExtra);
        } else {
            intentAddFlags.setDataAndType(uriBuild, stringExtra);
        }
        if (booleanExtra) {
            intentAddFlags = Intent.createChooser(intentAddFlags, null).addFlags(268435456);
        }
        try {
            context.startActivity(intentAddFlags);
        } catch (ActivityNotFoundException unused2) {
            Log.e("TermuxOpenReceiver", "No app handles the url " + data);
        }
    }
}
