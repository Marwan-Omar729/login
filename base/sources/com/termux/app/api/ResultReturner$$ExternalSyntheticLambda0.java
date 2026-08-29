package com.termux.app.api;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.AppCompatTextHelper;
import com.google.android.material.button.MaterialButton;
import com.termux.app.api.SAFAPI;
import com.termux.app.api.UsbAPI;
import com.termux.app.extrakeys.ExtraKeyButton;
import com.termux.app.extrakeys.ExtraKeysView;
import java.io.IOException;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResultReturner$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ResultReturner$$ExternalSyntheticLambda0(ExtraKeysView extraKeysView, View view, ExtraKeyButton extraKeyButton, MaterialButton materialButton) {
        this.$r8$classId = 3;
        this.f$0 = extraKeysView;
        this.f$1 = extraKeyButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LocalSocket localSocket;
        String stringExtra;
        ParcelFileDescriptor parcelFileDescriptor;
        int i = this.$r8$classId;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Intent intent = (Intent) obj2;
                ResultReturner$ResultWriter resultReturner$ResultWriter = (ResultReturner$ResultWriter) obj;
                PrintWriter printWriter = null;
                try {
                    try {
                        localSocket = new LocalSocket();
                        try {
                            stringExtra = intent.getStringExtra("socket_output");
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Exception e) {
                        Log.e("ResultReturner", "Failed to close", e);
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    localSocket = null;
                }
                if (stringExtra == null || stringExtra.isEmpty()) {
                    throw new IOException("Missing 'socket_output' extra");
                }
                localSocket.connect(new LocalSocketAddress(stringExtra));
                PrintWriter printWriter2 = new PrintWriter(localSocket.getOutputStream());
                if (resultReturner$ResultWriter != null) {
                    try {
                        if (resultReturner$ResultWriter instanceof UsbAPI.AnonymousClass2) {
                            ((UsbAPI.AnonymousClass2) resultReturner$ResultWriter).outputSocket = localSocket;
                        }
                        if (resultReturner$ResultWriter instanceof SAFAPI.AnonymousClass4) {
                            ((SAFAPI.AnonymousClass4) resultReturner$ResultWriter).out = localSocket.getOutputStream();
                        }
                        if (resultReturner$ResultWriter instanceof ResultReturner$WithInput) {
                            LocalSocket localSocket2 = new LocalSocket();
                            try {
                                String stringExtra2 = intent.getStringExtra("socket_input");
                                if (stringExtra2 == null || stringExtra2.isEmpty()) {
                                    throw new IOException("Missing 'socket_input' extra");
                                }
                                localSocket2.connect(new LocalSocketAddress(stringExtra2));
                                ((ResultReturner$WithInput) resultReturner$ResultWriter).setInput(localSocket2.getInputStream());
                                resultReturner$ResultWriter.writeResult(printWriter2);
                                localSocket2.close();
                            } finally {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                }
                            }
                        } else {
                            resultReturner$ResultWriter.writeResult(printWriter2);
                        }
                        if ((resultReturner$ResultWriter instanceof UsbAPI.AnonymousClass2) && (parcelFileDescriptor = ((UsbAPI.AnonymousClass2) resultReturner$ResultWriter).pfds[0]) != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException e2) {
                                Log.e("ResultReturner", "Failed to close file descriptor", e2);
                            }
                        }
                        break;
                    } catch (Throwable th4) {
                        th = th4;
                        printWriter = printWriter2;
                        try {
                            Log.e("ResultReturner", "Error in ResultReturner", th);
                            if (printWriter != null) {
                                printWriter.close();
                            }
                            if (localSocket == null) {
                                return;
                            }
                            localSocket.close();
                            return;
                        } catch (Throwable th5) {
                            if (printWriter != null) {
                                try {
                                    printWriter.close();
                                } catch (Exception e3) {
                                    Log.e("ResultReturner", "Failed to close", e3);
                                    throw th5;
                                }
                            }
                            if (localSocket != null) {
                                localSocket.close();
                                break;
                            }
                            throw th5;
                        }
                    }
                }
                printWriter2.close();
                localSocket.close();
                return;
            case 1:
                AppCompatDelegate.SerialExecutor serialExecutor = (AppCompatDelegate.SerialExecutor) obj2;
                try {
                    ((Runnable) obj).run();
                    return;
                } finally {
                    serialExecutor.scheduleNext();
                }
            case 2:
                ((AppCompatTextHelper.AnonymousClass1) obj2).onFontRetrieved((Typeface) obj);
                return;
            default:
                ExtraKeysView extraKeysView = (ExtraKeysView) obj2;
                extraKeysView.mLongPressCount++;
                extraKeysView.onExtraKeyButtonClick((ExtraKeyButton) obj);
                return;
        }
    }

    public /* synthetic */ ResultReturner$$ExternalSyntheticLambda0(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }
}
