package com.termux.app;

import android.content.Intent;
import android.view.WindowManager;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxActivity$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ TermuxActivity f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ File f$3;
    public final /* synthetic */ Intent f$4;

    public /* synthetic */ TermuxActivity$$ExternalSyntheticLambda0(TermuxActivity termuxActivity, boolean z, String str, File file, Intent intent) {
        this.f$0 = termuxActivity;
        this.f$1 = z;
        this.f$2 = str;
        this.f$3 = file;
        this.f$4 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f$1;
        String str = this.f$2;
        File file = this.f$3;
        Intent intent = this.f$4;
        TermuxActivity termuxActivity = this.f$0;
        if (termuxActivity.mTermuxService == null) {
            return;
        }
        try {
            termuxActivity.mTermuxTerminalSessionActivityClient.addNewSession(z, str, file, intent);
        } catch (WindowManager.BadTokenException unused) {
        }
    }
}
