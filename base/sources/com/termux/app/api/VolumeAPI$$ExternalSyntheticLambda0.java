package com.termux.app.api;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VolumeAPI$$ExternalSyntheticLambda0 implements ResultReturner$ResultWriter, MediaPlayerAPI$MediaCommandHandler, MicRecorderAPI$RecorderCommandHandler {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ VolumeAPI$$ExternalSyntheticLambda0(String str, int i) {
        this.$r8$classId = i;
        this.f$0 = str;
    }

    @Override // com.termux.app.api.MicRecorderAPI$RecorderCommandHandler
    public MediaPlayerAPI$MediaCommandResult handle(Context context, Intent intent) {
        MediaRecorder mediaRecorder = MicRecorderAPI$MicRecorderService.mediaRecorder;
        MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult = new MediaPlayerAPI$MediaCommandResult();
        mediaPlayerAPI$MediaCommandResult.error = "Unknown command: " + this.f$0;
        if (!MicRecorderAPI$MicRecorderService.isRecording) {
            context.stopService(intent);
        }
        return mediaPlayerAPI$MediaCommandResult;
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public void writeResult(PrintWriter printWriter) {
        int i = this.$r8$classId;
        String str = this.f$0;
        switch (i) {
            case 0:
                printWriter.append((CharSequence) str).append("\n");
                printWriter.flush();
                printWriter.close();
                break;
            case 1:
                printWriter.println(str);
                break;
            default:
                printWriter.println("Deleted channel with id \"" + str + "\".");
                break;
        }
    }

    @Override // com.termux.app.api.MediaPlayerAPI$MediaCommandHandler
    public MediaPlayerAPI$MediaCommandResult handle(MediaPlayer mediaPlayer, Intent intent) {
        MediaPlayer mediaPlayer2 = MediaPlayerAPI$MediaPlayerService.mediaPlayer;
        MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult = new MediaPlayerAPI$MediaCommandResult();
        mediaPlayerAPI$MediaCommandResult.error = "Unknown command: " + this.f$0;
        return mediaPlayerAPI$MediaCommandResult;
    }
}
