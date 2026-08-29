package com.termux.app;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.util.Patterns;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxFileReceiverActivity extends AppCompatActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mFinishOnDismissNameDialog = true;
    public boolean mIsVisible;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleContentUri(android.net.Uri r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "_display_name"
            java.lang.String r1 = "termux"
            java.lang.String r2 = "uri: \""
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L89
            r3.<init>(r2)     // Catch: java.lang.Exception -> L89
            r3.append(r10)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = "\", path: \""
            r3.append(r2)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = r10.getPath()     // Catch: java.lang.Exception -> L89
            r3.append(r2)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = "\", fragment: \""
            r3.append(r2)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = r10.getFragment()     // Catch: java.lang.Exception -> L89
            r3.append(r2)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = "\""
            r3.append(r2)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L89
            android.util.Log.v(r1, r2)     // Catch: java.lang.Exception -> L89
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L89
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Exception -> L89
            r7 = 0
            r8 = 0
            r6 = 0
            r4 = r10
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L61
            if (r10 == 0) goto L64
            boolean r2 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L55
            if (r2 == 0) goto L64
            int r0 = r10.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L55
            if (r0 < 0) goto L64
            java.lang.String r0 = r10.getString(r0)     // Catch: java.lang.Throwable -> L55
            goto L65
        L55:
            r0 = move-exception
            r11 = r0
            r10.close()     // Catch: java.lang.Throwable -> L5b
            goto L60
        L5b:
            r0 = move-exception
            r10 = r0
            r11.addSuppressed(r10)     // Catch: java.lang.Exception -> L61
        L60:
            throw r11     // Catch: java.lang.Exception -> L61
        L61:
            r0 = move-exception
        L62:
            r10 = r0
            goto L8c
        L64:
            r0 = 0
        L65:
            if (r10 == 0) goto L6a
            r10.close()     // Catch: java.lang.Exception -> L61
        L6a:
            if (r0 != 0) goto L6d
            goto L6e
        L6d:
            r11 = r0
        L6e:
            if (r11 != 0) goto L7d
            java.io.File r10 = new java.io.File     // Catch: java.lang.Exception -> L61
            java.lang.String r11 = r4.getPath()     // Catch: java.lang.Exception -> L61
            r10.<init>(r11)     // Catch: java.lang.Exception -> L61
            java.lang.String r11 = r10.getName()     // Catch: java.lang.Exception -> L61
        L7d:
            android.content.ContentResolver r10 = r9.getContentResolver()     // Catch: java.lang.Exception -> L61
            java.io.InputStream r10 = r10.openInputStream(r4)     // Catch: java.lang.Exception -> L61
            r9.promptNameAndSave(r10, r11)     // Catch: java.lang.Exception -> L61
            return
        L89:
            r0 = move-exception
            r4 = r10
            goto L62
        L8c:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to handle shared content:\n\n"
            r11.<init>(r0)
            java.lang.String r0 = r10.getMessage()
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            r9.showErrorDialogAndQuit(r11)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "handleContentUri(uri="
            r9.<init>(r11)
            r9.append(r4)
            java.lang.String r11 = ") failed"
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            android.util.Log.e(r1, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.TermuxFileReceiverActivity.handleContentUri(android.net.Uri, java.lang.String):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.mIsVisible = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.mIsVisible = true;
        Intent intent = getIntent();
        String action = intent.getAction();
        String type = intent.getType();
        String scheme = intent.getScheme();
        String stringExtra = intent.getStringExtra("android.intent.extra.TITLE");
        if ("android.intent.action.SEND".equals(action) && type != null) {
            String stringExtra2 = intent.getStringExtra("android.intent.extra.TEXT");
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
            if (uri != null) {
                handleContentUri(uri, stringExtra);
                return;
            }
            if (stringExtra2 == null) {
                showErrorDialogAndQuit("Send action without content - nothing to save.");
                return;
            }
            if (!Patterns.WEB_URL.matcher(stringExtra2).matches() && !Pattern.matches("magnet:\\?xt=urn:btih:.*?", stringExtra2)) {
                String stringExtra3 = intent.getStringExtra("android.intent.extra.SUBJECT");
                if (stringExtra3 != null) {
                    stringExtra = stringExtra3;
                }
                if (stringExtra != null) {
                    stringExtra = stringExtra.concat(".txt");
                }
                promptNameAndSave(new ByteArrayInputStream(stringExtra2.getBytes(StandardCharsets.UTF_8)), stringExtra);
                return;
            }
            File file = new File("/data/data/com.termux/files/home/bin/termux-url-opener");
            if (!file.isFile()) {
                showErrorDialogAndQuit("The following file does not exist:\n$HOME/bin/termux-url-opener\n\nCreate this file as a script or a symlink - it will be called with the shared URL as the first argument.");
                return;
            }
            file.setExecutable(true);
            startActivity(new Intent("android.intent.action.RUN", new Uri.Builder().scheme("file").path("/data/data/com.termux/files/home/bin/termux-url-opener").build()).setClassName(this, "com.termux.app.TermuxActivityInternal").putExtra("com.termux.execute.arguments", new String[]{stringExtra2}));
            finish();
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            showErrorDialogAndQuit("Data uri not passed.");
            return;
        }
        if ("content".equals(scheme)) {
            handleContentUri(data, stringExtra);
            return;
        }
        if (!"file".equals(scheme)) {
            showErrorDialogAndQuit("Unable to receive any file or URL.");
            return;
        }
        Log.v("termux", "uri: \"" + data + "\", path: \"" + data.getPath() + "\", fragment: \"" + data.getFragment() + "\"");
        String path = data.getPath();
        if (path == null || path.isEmpty()) {
            showErrorDialogAndQuit("File path from data uri is null, empty or invalid.");
            return;
        }
        File file2 = new File(path);
        try {
            promptNameAndSave(new FileInputStream(file2), file2.getName());
        } catch (FileNotFoundException e) {
            showErrorDialogAndQuit("Cannot open file: " + e.getMessage() + ".");
        }
    }

    public final void promptNameAndSave(InputStream inputStream, String str) {
        SAFAPI.textInput(this, R.string.title_file_received, R.string.hint_file_name, str, R.string.action_file_received_edit, new TermuxFileReceiverActivity$$ExternalSyntheticLambda0(this, 0, inputStream), R.string.action_file_received_open_directory, new TermuxFileReceiverActivity$$ExternalSyntheticLambda0(this, 1, inputStream), R.string.cancel, new InputConnectionCompat$$ExternalSyntheticLambda0(4, this), new TermuxFileReceiverActivity$$ExternalSyntheticLambda3(this, 0));
    }

    public final void saveStreamWithName(final InputStream inputStream, final String str, final Consumer consumer) {
        this.mFinishOnDismissNameDialog = false;
        final File file = new File("/data/data/com.termux/files/home/downloads");
        if (str == null || str.isEmpty()) {
            showErrorDialogAndQuit("File name cannot be null or empty");
            try {
                inputStream.close();
                return;
            } catch (IOException e) {
                Log.e("termux", "Error closing stream", e);
                return;
            }
        }
        if (file.isDirectory() || file.mkdirs()) {
            Thread thread = new Thread(new Runnable() { // from class: com.termux.app.TermuxFileReceiverActivity$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    TermuxFileReceiverActivity termuxFileReceiverActivity = this.f$0;
                    File file2 = file;
                    String str2 = str;
                    InputStream inputStream2 = inputStream;
                    Consumer consumer2 = consumer;
                    int i = TermuxFileReceiverActivity.$r8$clinit;
                    try {
                        File file3 = new File(file2, str2);
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = inputStream2.read(bArr);
                                if (i2 <= 0) {
                                    fileOutputStream.close();
                                    termuxFileReceiverActivity.runOnUiThread(new TermuxAppShell$$ExternalSyntheticLambda0(termuxFileReceiverActivity, consumer2, file3, 2));
                                    return;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                            }
                        } finally {
                        }
                    } catch (IOException e2) {
                        Log.e("termux", "Error saving file", e2);
                        termuxFileReceiverActivity.runOnUiThread(new TermuxAppShell$$ExternalSyntheticLambda1(termuxFileReceiverActivity, e2, 1));
                    }
                }
            });
            thread.setName(getClass().getSimpleName().concat("IoThread"));
            thread.start();
            return;
        }
        showErrorDialogAndQuit("Cannot create directory: " + file.getAbsolutePath());
        try {
            inputStream.close();
        } catch (IOException e2) {
            Log.e("termux", "Error closing stream", e2);
        }
    }

    public final void showErrorDialogAndQuit(String str) {
        this.mFinishOnDismissNameDialog = false;
        SAFAPI.showMessage(this, "Termux", str, new TermuxActivity$$ExternalSyntheticLambda2(1, this), new TermuxFileReceiverActivity$$ExternalSyntheticLambda3(this, 1));
    }
}
