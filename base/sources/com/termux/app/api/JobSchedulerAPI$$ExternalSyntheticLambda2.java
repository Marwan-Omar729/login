package com.termux.app.api;

import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class JobSchedulerAPI$$ExternalSyntheticLambda2 implements ResultReturner$ResultWriter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ String f$1;

    public /* synthetic */ JobSchedulerAPI$$ExternalSyntheticLambda2(String str, String str2, int i) {
        this.$r8$classId = i;
        this.f$0 = str;
        this.f$1 = str2;
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public final void writeResult(PrintWriter printWriter) {
        int i = this.$r8$classId;
        String str = this.f$1;
        String str2 = this.f$0;
        switch (i) {
            case 0:
                printWriter.println(String.format(str2, str));
                break;
            default:
                printWriter.println("Created channel with id \"" + str2 + "\" and name \"" + str + "\".");
                break;
        }
    }
}
