package com.termux.app.api;

import android.media.MediaScannerConnection;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MediaScannerAPI$$ExternalSyntheticLambda1 implements MediaScannerConnection.OnScanCompletedListener {
    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        String str2;
        StringBuilder sb = new StringBuilder("'");
        sb.append(str);
        sb.append("'");
        if (uri != null) {
            str2 = " -> '" + uri + "'";
        } else {
            str2 = "";
        }
        sb.append(str2);
        Log.i("MediaScannerAPI", sb.toString());
    }
}
