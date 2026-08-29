package com.termux.app.api;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;
import androidx.collection.internal.Lock;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class MediaPlayerAPI$MediaPlayerService extends Service implements MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener {
    public static boolean hasTrack;
    public static MediaPlayer mediaPlayer;
    public static String trackName;
    public static final Lock infoHandler = new Lock(23);
    public static final Lock playHandler = new Lock(24);
    public static final Lock pauseHandler = new Lock(25);
    public static final Lock resumeHandler = new Lock(26);
    public static final Lock stopHandler = new Lock(27);

    public static String getPlaybackPositionString(MediaPlayer mediaPlayer2) {
        int duration = mediaPlayer2.getDuration() / 1000;
        return SAFAPI.getTimeString(mediaPlayer2.getCurrentPosition() / 1000) + " / " + SAFAPI.getTimeString(duration);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer2) {
        hasTrack = false;
        mediaPlayer2.reset();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer2 = mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
        Log.e("MediaPlayerService", "onError: what: " + i + ", extra: " + i2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r3, int r4, int r5) {
        /*
            r2 = this;
            java.lang.String r4 = r3.getAction()
            android.media.MediaPlayer r5 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.mediaPlayer
            if (r5 != 0) goto L28
            android.media.MediaPlayer r5 = new android.media.MediaPlayer
            r5.<init>()
            com.termux.app.api.MediaPlayerAPI$MediaPlayerService.mediaPlayer = r5
            r5.setOnCompletionListener(r2)
            android.media.MediaPlayer r5 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.mediaPlayer
            r5.setOnErrorListener(r2)
            android.media.MediaPlayer r5 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.mediaPlayer
            android.content.Context r0 = r2.getApplicationContext()
            r1 = 1
            r5.setWakeMode(r0, r1)
            android.media.MediaPlayer r5 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.mediaPlayer
            r0 = 1065353216(0x3f800000, float:1.0)
            r5.setVolume(r0, r0)
        L28:
            android.media.MediaPlayer r5 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.mediaPlayer
            r2.getApplicationContext()
            r2 = 0
            r0 = 6
            java.util.Objects.checkIndex(r2, r0)
            r2 = 2
            if (r4 != 0) goto L36
            goto L6d
        L36:
            java.lang.String r0 = "info"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L41
            androidx.collection.internal.Lock r4 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.infoHandler
            goto L73
        L41:
            java.lang.String r0 = "play"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L4c
            androidx.collection.internal.Lock r4 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.playHandler
            goto L73
        L4c:
            java.lang.String r0 = "pause"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
            androidx.collection.internal.Lock r4 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.pauseHandler
            goto L73
        L57:
            java.lang.String r0 = "resume"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L62
            androidx.collection.internal.Lock r4 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.resumeHandler
            goto L73
        L62:
            java.lang.String r0 = "stop"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6d
            androidx.collection.internal.Lock r4 = com.termux.app.api.MediaPlayerAPI$MediaPlayerService.stopHandler
            goto L73
        L6d:
            com.termux.app.api.VolumeAPI$$ExternalSyntheticLambda0 r0 = new com.termux.app.api.VolumeAPI$$ExternalSyntheticLambda0
            r0.<init>(r4, r2)
            r4 = r0
        L73:
            com.termux.app.api.MediaPlayerAPI$MediaCommandResult r4 = r4.handle(r5, r3)
            androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0 r5 = new androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0
            r0 = 8
            r5.<init>(r0, r4)
            com.termux.app.api.SAFAPI.returnData(r3, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.MediaPlayerAPI$MediaPlayerService.onStartCommand(android.content.Intent, int, int):int");
    }
}
