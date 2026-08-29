package com.termux.app;

import android.content.Intent;
import android.net.Uri;
import com.termux.terminal.TerminalSession;
import java.io.File;
import java.io.InputStream;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxFileReceiverActivity$$ExternalSyntheticLambda0 implements TermuxMessageDialogUtils$TextSetListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ TermuxFileReceiverActivity$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // com.termux.app.TermuxMessageDialogUtils$TextSetListener
    public final void onTextSet(String str) {
        int i = this.$r8$classId;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                final TermuxFileReceiverActivity termuxFileReceiverActivity = (TermuxFileReceiverActivity) obj2;
                int i2 = TermuxFileReceiverActivity.$r8$clinit;
                final int i3 = 1;
                termuxFileReceiverActivity.saveStreamWithName((InputStream) obj, str, new Consumer() { // from class: com.termux.app.TermuxFileReceiverActivity$$ExternalSyntheticLambda6
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        int i4 = i3;
                        TermuxFileReceiverActivity termuxFileReceiverActivity2 = termuxFileReceiverActivity;
                        File file = (File) obj3;
                        switch (i4) {
                            case 0:
                                int i5 = TermuxFileReceiverActivity.$r8$clinit;
                                termuxFileReceiverActivity2.startActivity(new Intent("android.intent.action.RUN").putExtra("com.termux.execute.workdir", "/data/data/com.termux/files/home/downloads").setClassName(termuxFileReceiverActivity2, "com.termux.app.TermuxActivityInternal"));
                                termuxFileReceiverActivity2.finish();
                                break;
                            default:
                                int i6 = TermuxFileReceiverActivity.$r8$clinit;
                                File file2 = new File("/data/data/com.termux/files/home/bin/termux-file-editor");
                                if (!file2.isFile()) {
                                    termuxFileReceiverActivity2.showErrorDialogAndQuit("The following file does not exist:\n$HOME/bin/termux-file-editor\n\nCreate this file as a script or a symlink - it will be called with the received file as only argument.");
                                } else {
                                    file2.setExecutable(true);
                                    termuxFileReceiverActivity2.startActivity(new Intent("android.intent.action.RUN", new Uri.Builder().scheme("file").path("/data/data/com.termux/files/home/bin/termux-file-editor").build()).setClassName(termuxFileReceiverActivity2, "com.termux.app.TermuxActivityInternal").putExtra("com.termux.execute.arguments", new String[]{file.getAbsolutePath()}));
                                    termuxFileReceiverActivity2.finish();
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TermuxFileReceiverActivity termuxFileReceiverActivity2 = (TermuxFileReceiverActivity) obj2;
                int i4 = TermuxFileReceiverActivity.$r8$clinit;
                final int i5 = 0;
                termuxFileReceiverActivity2.saveStreamWithName((InputStream) obj, str, new Consumer() { // from class: com.termux.app.TermuxFileReceiverActivity$$ExternalSyntheticLambda6
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        int i42 = i5;
                        TermuxFileReceiverActivity termuxFileReceiverActivity22 = termuxFileReceiverActivity2;
                        File file = (File) obj3;
                        switch (i42) {
                            case 0:
                                int i52 = TermuxFileReceiverActivity.$r8$clinit;
                                termuxFileReceiverActivity22.startActivity(new Intent("android.intent.action.RUN").putExtra("com.termux.execute.workdir", "/data/data/com.termux/files/home/downloads").setClassName(termuxFileReceiverActivity22, "com.termux.app.TermuxActivityInternal"));
                                termuxFileReceiverActivity22.finish();
                                break;
                            default:
                                int i6 = TermuxFileReceiverActivity.$r8$clinit;
                                File file2 = new File("/data/data/com.termux/files/home/bin/termux-file-editor");
                                if (!file2.isFile()) {
                                    termuxFileReceiverActivity22.showErrorDialogAndQuit("The following file does not exist:\n$HOME/bin/termux-file-editor\n\nCreate this file as a script or a symlink - it will be called with the received file as only argument.");
                                } else {
                                    file2.setExecutable(true);
                                    termuxFileReceiverActivity22.startActivity(new Intent("android.intent.action.RUN", new Uri.Builder().scheme("file").path("/data/data/com.termux/files/home/bin/termux-file-editor").build()).setClassName(termuxFileReceiverActivity22, "com.termux.app.TermuxActivityInternal").putExtra("com.termux.execute.arguments", new String[]{file.getAbsolutePath()}));
                                    termuxFileReceiverActivity22.finish();
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = (TermuxTerminalSessionActivityClient) obj2;
                TerminalSession terminalSession = (TerminalSession) obj;
                if (terminalSession != null) {
                    terminalSession.mSessionName = str;
                }
                termuxTerminalSessionActivityClient.termuxSessionListNotifyUpdated();
                break;
        }
    }
}
