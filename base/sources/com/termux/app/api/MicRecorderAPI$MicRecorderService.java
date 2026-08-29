package com.termux.app.api;

import android.app.Service;
import android.content.Intent;
import android.media.MediaRecorder;
import android.os.IBinder;
import android.util.Log;
import androidx.collection.internal.Lock;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class MicRecorderAPI$MicRecorderService extends Service implements MediaRecorder.OnInfoListener, MediaRecorder.OnErrorListener {
    public static File file;
    public static final Lock infoHandler = new Lock(28);
    public static boolean isRecording;
    public static MediaRecorder mediaRecorder;
    public static final AnonymousClass3 quitHandler;
    public static final AnonymousClass3 recordHandler;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.termux.app.api.MicRecorderAPI$MicRecorderService$3] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.termux.app.api.MicRecorderAPI$MicRecorderService$3] */
    static {
        final int i = 1;
        recordHandler = new MicRecorderAPI$RecorderCommandHandler() { // from class: com.termux.app.api.MicRecorderAPI$MicRecorderService.3
            /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
            @Override // com.termux.app.api.MicRecorderAPI$RecorderCommandHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.termux.app.api.MediaPlayerAPI$MediaCommandResult handle(android.content.Context r14, android.content.Intent r15) {
                /*
                    Method dump skipped, instruction units count: 444
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.MicRecorderAPI$MicRecorderService.AnonymousClass3.handle(android.content.Context, android.content.Intent):com.termux.app.api.MediaPlayerAPI$MediaCommandResult");
            }
        };
        final int i2 = 0;
        quitHandler = new MicRecorderAPI$RecorderCommandHandler() { // from class: com.termux.app.api.MicRecorderAPI$MicRecorderService.3
            /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
            @Override // com.termux.app.api.MicRecorderAPI$RecorderCommandHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.termux.app.api.MediaPlayerAPI$MediaCommandResult handle(android.content.Context r14, android.content.Intent r15) {
                /*
                    Method dump skipped, instruction units count: 444
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.MicRecorderAPI$MicRecorderService.AnonymousClass3.handle(android.content.Context, android.content.Intent):com.termux.app.api.MediaPlayerAPI$MediaCommandResult");
            }
        };
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        MediaRecorder mediaRecorder2 = new MediaRecorder();
        mediaRecorder = mediaRecorder2;
        mediaRecorder2.setOnErrorListener(this);
        mediaRecorder.setOnInfoListener(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (isRecording) {
            mediaRecorder.stop();
            isRecording = false;
        }
        mediaRecorder.reset();
        mediaRecorder.release();
        Log.e("MicRecorderService", "onDestroy");
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public final void onError(MediaRecorder mediaRecorder2, int i, int i2) {
        isRecording = false;
        stopSelf();
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder2, int i, int i2) {
        if (i == 800 || i == 801) {
            stopSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(android.content.Intent r2, int r3, int r4) {
        /*
            r1 = this;
            java.lang.String r3 = r2.getAction()
            android.content.Context r1 = r1.getApplicationContext()
            r4 = 0
            r0 = 4
            java.util.Objects.checkIndex(r4, r0)
            if (r3 != 0) goto L10
            goto L31
        L10:
            java.lang.String r4 = "info"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L1b
            androidx.collection.internal.Lock r3 = com.termux.app.api.MicRecorderAPI$MicRecorderService.infoHandler
            goto L38
        L1b:
            java.lang.String r4 = "record"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L26
            com.termux.app.api.MicRecorderAPI$MicRecorderService$3 r3 = com.termux.app.api.MicRecorderAPI$MicRecorderService.recordHandler
            goto L38
        L26:
            java.lang.String r4 = "quit"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L31
            com.termux.app.api.MicRecorderAPI$MicRecorderService$3 r3 = com.termux.app.api.MicRecorderAPI$MicRecorderService.quitHandler
            goto L38
        L31:
            com.termux.app.api.VolumeAPI$$ExternalSyntheticLambda0 r4 = new com.termux.app.api.VolumeAPI$$ExternalSyntheticLambda0
            r0 = 3
            r4.<init>(r3, r0)
            r3 = r4
        L38:
            com.termux.app.api.MediaPlayerAPI$MediaCommandResult r1 = r3.handle(r1, r2)
            androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0 r3 = new androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0
            r4 = 9
            r3.<init>(r4, r1)
            com.termux.app.api.SAFAPI.returnData(r2, r3)
            r1 = 2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.MicRecorderAPI$MicRecorderService.onStartCommand(android.content.Intent, int, int):int");
    }
}
