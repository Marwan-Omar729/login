package com.termux.app.api;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.text.TextUtils;
import com.termux.R;
import com.termux.app.TermuxService;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ShareAPI$1 extends ResultReturner$WithStringInput {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object val$contentTypeExtra;
    public final /* synthetic */ TermuxService val$context;
    public final /* synthetic */ String val$finalIntentAction;
    public final /* synthetic */ Object val$titleExtra;

    public ShareAPI$1(TermuxService termuxService, Notification.Builder builder, Intent intent, String str) {
        this.val$context = termuxService;
        this.val$titleExtra = builder;
        this.val$contentTypeExtra = intent;
        this.val$finalIntentAction = str;
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public final void writeResult(PrintWriter printWriter) {
        int i = this.$r8$classId;
        String str = this.val$finalIntentAction;
        Object obj = this.val$contentTypeExtra;
        TermuxService termuxService = this.val$context;
        Object obj2 = this.val$titleExtra;
        switch (i) {
            case 0:
                if (!TextUtils.isEmpty(this.inputString)) {
                    Intent intent = new Intent();
                    intent.setAction(str);
                    intent.putExtra("android.intent.extra.TEXT", this.inputString);
                    intent.addFlags(268435456);
                    String str2 = (String) obj2;
                    if (str2 != null) {
                        intent.putExtra("android.intent.extra.SUBJECT", str2);
                    }
                    String str3 = (String) obj;
                    if (str3 == null) {
                        str3 = "text/plain";
                    }
                    intent.setType(str3);
                    termuxService.startActivity(Intent.createChooser(intent, termuxService.getResources().getText(R.string.share_file_chooser_title)).addFlags(268435456));
                } else {
                    printWriter.println("Error: Nothing to share");
                }
                break;
            default:
                Notification.Builder builder = (Notification.Builder) obj2;
                NotificationManager notificationManager = (NotificationManager) termuxService.getSystemService("notification");
                if (!TextUtils.isEmpty(this.inputString)) {
                    if (this.inputString.contains("\n")) {
                        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
                        bigTextStyle.bigText(this.inputString);
                        builder.setStyle(bigTextStyle);
                    } else {
                        builder.setContentText(this.inputString);
                    }
                }
                notificationManager.createNotificationChannel(new NotificationChannel("termux-notification", "Termux API notification channel", SAFAPI.priorityFromIntent((Intent) obj)));
                notificationManager.notify(str, 0, builder.build());
                break;
        }
    }

    public ShareAPI$1(String str, String str2, String str3, TermuxService termuxService) {
        this.val$finalIntentAction = str;
        this.val$titleExtra = str2;
        this.val$contentTypeExtra = str3;
        this.val$context = termuxService;
    }
}
