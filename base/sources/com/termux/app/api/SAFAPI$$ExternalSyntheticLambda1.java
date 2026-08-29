package com.termux.app.api;

import android.content.ClipData;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import com.termux.app.TermuxService;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.api.DialogAPI$DialogActivity;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SAFAPI$$ExternalSyntheticLambda1 implements ResultReturner$ResultWriter, DialogAPI$DialogActivity.InputResultListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SAFAPI$$ExternalSyntheticLambda1(ClipData clipData, TermuxService termuxService) {
        this.$r8$classId = 1;
        this.f$1 = clipData;
        this.f$0 = termuxService;
    }

    @Override // com.termux.app.api.DialogAPI$DialogActivity.InputResultListener
    public void onResult(TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
        SpeechRecognizer speechRecognizer = (SpeechRecognizer) this.f$0;
        InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0 = (InputConnectionCompat$$ExternalSyntheticLambda0) this.f$1;
        speechRecognizer.stopListening();
        inputConnectionCompat$$ExternalSyntheticLambda0.onResult(termuxTerminalSessionActivityClient);
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public void writeResult(PrintWriter printWriter) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        Object obj2 = this.f$1;
        switch (i) {
            case 0:
                try {
                    if (DocumentsContract.deleteDocument(((TermuxService) obj).getContentResolver(), Uri.parse((String) obj2))) {
                        printWriter.println(0);
                    } else {
                        printWriter.println(1);
                    }
                } catch (FileNotFoundException | IllegalArgumentException unused) {
                    printWriter.println(2);
                    return;
                }
                break;
            default:
                ClipData clipData = (ClipData) obj2;
                TermuxService termuxService = (TermuxService) obj;
                if (clipData == null) {
                    printWriter.print("");
                } else {
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        CharSequence charSequenceCoerceToText = clipData.getItemAt(i2).coerceToText(termuxService);
                        if (!TextUtils.isEmpty(charSequenceCoerceToText)) {
                            printWriter.print(charSequenceCoerceToText);
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ SAFAPI$$ExternalSyntheticLambda1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }
}
