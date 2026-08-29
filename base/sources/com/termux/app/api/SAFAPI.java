package com.termux.app.api;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Path;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaScannerConnection;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.FileUtils;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.DocumentsContract;
import android.text.Selection;
import android.text.TextUtils;
import android.util.JsonWriter;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.PathParser$PathDataNode;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.profileinstaller.FileSectionType$EnumUnboxingLocalUtility;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.shape.CutCornerTreatment;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapePath;
import com.termux.R;
import com.termux.app.TermuxActivity$$ExternalSyntheticLambda2;
import com.termux.app.TermuxAppShell$$ExternalSyntheticLambda1;
import com.termux.app.TermuxFileReceiverActivity$$ExternalSyntheticLambda3;
import com.termux.app.TermuxMessageDialogUtils$TextSetListener;
import com.termux.app.TermuxService;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.api.DialogAPI$DialogActivity;
import com.termux.app.api.VolumeAPI;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import kotlin.jvm.internal.ClassReference;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SAFAPI implements ResultReturner$ResultWriter {
    public static Pattern URL_MATCH_REGEX;

    /* JADX INFO: renamed from: com.termux.app.api.SAFAPI$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends SAFAPI {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ TermuxService val$context;

        public /* synthetic */ AnonymousClass1(TermuxService termuxService, int i) {
            this.$r8$classId = i;
            this.val$context = termuxService;
        }

        /* JADX WARN: Removed duplicated region for block: B:136:0x0373  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x0378  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x0382  */
        @Override // com.termux.app.api.SAFAPI
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void writeJson(android.util.JsonWriter r26) throws android.hardware.camera2.CameraAccessException, java.io.IOException {
            /*
                Method dump skipped, instruction units count: 1070
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.SAFAPI.AnonymousClass1.writeJson(android.util.JsonWriter):void");
        }
    }

    /* JADX INFO: renamed from: com.termux.app.api.SAFAPI$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass4 implements ResultReturner$ResultWriter {
        public OutputStream out;
        public final /* synthetic */ TermuxService val$context;
        public final /* synthetic */ Uri val$uri;

        public AnonymousClass4(TermuxService termuxService, Uri uri) {
            this.val$context = termuxService;
            this.val$uri = uri;
        }

        @Override // com.termux.app.api.ResultReturner$ResultWriter
        public final void writeResult(PrintWriter printWriter) throws IOException {
            OutputStream outputStream = this.out;
            InputStream inputStreamOpenInputStream = this.val$context.getContentResolver().openInputStream(this.val$uri);
            try {
                FileUtils.copy(inputStreamOpenInputStream, outputStream);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                this.out.flush();
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public class SAFActivity extends AppCompatActivity {
        public static final /* synthetic */ int $r8$clinit = 0;
        public boolean resultReturned = false;

        @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
        public final void onActivityResult(int i, int i2, Intent intent) {
            Uri data;
            super.onActivityResult(i, i2, intent);
            if (intent != null && (data = intent.getData()) != null) {
                getContentResolver().takePersistableUriPermission(data, 3);
                this.resultReturned = true;
                SAFAPI.returnData(getIntent(), new KeystoreAPI$$ExternalSyntheticLambda0(2, intent));
            }
            finish();
        }

        @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            intent.setFlags(195);
            startActivityForResult(intent, 0);
        }

        @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
        public final void onDestroy() {
            super.onDestroy();
            finishAndRemoveTask();
            if (this.resultReturned) {
                return;
            }
            SAFAPI.returnData(getIntent(), new DifferentialMotionFlingController$$ExternalSyntheticLambda0(15));
            this.resultReturned = true;
        }
    }

    /* JADX INFO: renamed from: -$$Nest$smgetIntProperty, reason: not valid java name */
    public static Integer m7$$Nest$smgetIntProperty(BatteryManager batteryManager, int i) {
        int intProperty = batteryManager.getIntProperty(i);
        if (intProperty != Integer.MIN_VALUE) {
            return Integer.valueOf(intProperty);
        }
        return null;
    }

    /* JADX INFO: renamed from: -$$Nest$smstatDocument, reason: not valid java name */
    public static void m8$$Nest$smstatDocument(JsonWriter jsonWriter, TermuxService termuxService, Uri uri) {
        String string;
        int columnIndex;
        Cursor cursorQuery = termuxService.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() != 0) {
                    cursorQuery.moveToNext();
                    jsonWriter.beginObject();
                    int columnIndex2 = cursorQuery.getColumnIndex("_display_name");
                    if (columnIndex2 >= 0) {
                        jsonWriter.name("name").value(cursorQuery.getString(columnIndex2));
                    }
                    int columnIndex3 = cursorQuery.getColumnIndex("mime_type");
                    if (columnIndex3 >= 0) {
                        string = cursorQuery.getString(columnIndex3);
                        jsonWriter.name("type").value(string);
                    } else {
                        string = null;
                    }
                    jsonWriter.name("uri").value(uri.toString());
                    int columnIndex4 = cursorQuery.getColumnIndex("last_modified");
                    if (columnIndex4 >= 0) {
                        jsonWriter.name("last_modified").value(cursorQuery.getLong(columnIndex4));
                    }
                    if (!"vnd.android.document/directory".equals(string) && (columnIndex = cursorQuery.getColumnIndex("_size")) >= 0) {
                        jsonWriter.name("length").value(cursorQuery.getInt(columnIndex));
                    }
                    jsonWriter.endObject();
                    cursorQuery.close();
                    return;
                }
            } finally {
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a6  */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.core.util.Pair buildNotification(com.termux.app.TermuxService r21, android.content.Intent r22) {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.SAFAPI.buildNotification(com.termux.app.TermuxService, android.content.Intent):androidx.core.util.Pair");
    }

    public static char charAt(String str, int i) {
        if (i >= str.length()) {
            return (char) 0;
        }
        return Character.toLowerCase(str.charAt(i));
    }

    public static void copyTextToClipboard(Context context, String str, String str2) {
        ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText(null, str));
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new TermuxAppShell$$ExternalSyntheticLambda1(context, str2, 3));
    }

    public static PendingIntent createAction(TermuxService termuxService, String str) {
        return PendingIntent.getService(termuxService, 0, new Intent("com.termux.service.action.service_execute").setClass(termuxService, TermuxService.class).setData(Uri.fromFile(new File("/data/data/com.termux/files/usr/bin/bash"))).putExtra("com.termux.execute.arguments", new String[]{"-c", str}).putExtra("com.termux.execute.background", true), 67108864);
    }

    public static SAFAPI createCornerTreatment(int i) {
        return i != 0 ? i != 1 ? new RoundedCornerTreatment() : new CutCornerTreatment() : new RoundedCornerTreatment();
    }

    public static void createDocument(final TermuxService termuxService, Intent intent) {
        String stringExtra = intent.getStringExtra("treeuri");
        if (stringExtra == null) {
            Log.e("SAFAPI", "treeuri extra null");
            return;
        }
        final String stringExtra2 = intent.getStringExtra("filename");
        if (stringExtra2 == null) {
            Log.e("SAFAPI", "filename extra null");
            return;
        }
        String stringExtra3 = intent.getStringExtra("mimetype");
        if (stringExtra3 == null) {
            stringExtra3 = "application/octet-stream";
        }
        final String str = stringExtra3;
        final Uri uri = Uri.parse(stringExtra);
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        try {
            treeDocumentId = DocumentsContract.getDocumentId(Uri.parse(stringExtra));
        } catch (IllegalArgumentException unused) {
        }
        final String str2 = treeDocumentId;
        returnData(intent, new ResultReturner$ResultWriter() { // from class: com.termux.app.api.SAFAPI$$ExternalSyntheticLambda0
            @Override // com.termux.app.api.ResultReturner$ResultWriter
            public final void writeResult(PrintWriter printWriter) {
                printWriter.println(DocumentsContract.createDocument(termuxService.getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(uri, str2), str, stringExtra2).toString());
            }
        });
    }

    public static String errorToString(int i) {
        switch (i) {
            case 1:
                return "ERROR_NETWORK_TIMEOUT";
            case 2:
                return "ERROR_NETWORK";
            case 3:
                return "ERROR_AUDIO";
            case 4:
                return "ERROR_SERVER";
            case 5:
                return "ERROR_CLIENT";
            case 6:
                return "ERROR_SPEECH_TIMEOUT";
            case 7:
                return "ERROR_NO_MATCH";
            case 8:
                return "ERROR_RECOGNIZER_BUSY";
            case 9:
                return "ERROR_INSUFFICIENT_PERMISSIONS";
            case 10:
                return "ERROR_TOO_MANY_REQUESTS";
            case 11:
                return "ERROR_SERVER_DISCONNECTED";
            case 12:
                return "ERROR_LANGUAGE_NOT_SUPPORTED";
            case 13:
                return "ERROR_LANGUAGE_UNAVAILABLE";
            case 14:
                return "ERROR_CANNOT_CHECK_SUPPORT";
            case 15:
                return "ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS";
            default:
                return FileSectionType$EnumUnboxingLocalUtility.m("ERROR_UNKNOWN_", i);
        }
    }

    public static String formatJobInfo(JobInfo jobInfo) {
        String string = jobInfo.getExtras().getString("com.termux.api.jobscheduler_script_path");
        ArrayList arrayList = new ArrayList();
        if (jobInfo.isPeriodic()) {
            Locale locale = Locale.ENGLISH;
            arrayList.add("(periodic: " + jobInfo.getIntervalMillis() + "ms)");
        }
        if (jobInfo.isRequireCharging()) {
            arrayList.add("(while charging)");
        }
        if (jobInfo.isRequireDeviceIdle()) {
            arrayList.add("(while idle)");
        }
        if (jobInfo.isPersisted()) {
            arrayList.add("(persisted)");
        }
        if (jobInfo.isRequireBatteryNotLow()) {
            arrayList.add("(battery not low)");
        }
        if (jobInfo.isRequireStorageNotLow()) {
            arrayList.add("(storage not low)");
        }
        NetworkRequest requiredNetwork = jobInfo.getRequiredNetwork();
        if (requiredNetwork != null) {
            Locale locale2 = Locale.ENGLISH;
            arrayList.add("(network: " + requiredNetwork.toString() + ")");
        }
        String strJoin = TextUtils.join(" ", arrayList);
        Locale locale3 = Locale.ENGLISH;
        return "Job " + jobInfo.getId() + ": " + string + "\t" + strJoin;
    }

    public static ColorStateList getColorStateList(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = Trace.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class getJavaObjectType(ClassReference classReference) {
        classReference.getClass();
        Class jClass = classReference.getJClass();
        if (jClass.isPrimitive()) {
            String name = jClass.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return jClass;
    }

    public static float getLegacyControlPoint(String[] strArr, int i) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static int getPid(Process process) {
        try {
            Field declaredField = process.getClass().getDeclaredField("pid");
            declaredField.setAccessible(true);
            try {
                return declaredField.getInt(process);
            } finally {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String getTextStringFromClipboardIfSet(Context context) {
        ClipData primaryClip;
        ClipData.Item itemAt;
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        CharSequence charSequenceCoerceToText = (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || (itemAt = primaryClip.getItemAt(0)) == null) ? null : itemAt.coerceToText(context);
        if (charSequenceCoerceToText != null) {
            String string = charSequenceCoerceToText.toString();
            if (!string.isEmpty()) {
                return string;
            }
        }
        return null;
    }

    public static String getTimeString(int i) {
        int i2 = i / 3600;
        return (i2 > 0 ? String.format(Locale.ENGLISH, "%02d:", Integer.valueOf(i2)) : "").concat(String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf((i % 3600) / 60), Integer.valueOf(i % 60)));
    }

    public static boolean isDigit(char c) {
        return Character.isDigit(c) || c == '.' || c == ',';
    }

    public static boolean isLegacyEasingType(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static void listPaths(Consumer consumer) {
        HashSet hashSet = new HashSet();
        String[] strArr = {"/data/data/com.termux/files/home/.config/termux/shortcuts", "/data/data/com.termux/files/home/.shortcuts"};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            File file = new File(str);
            listPathsInternal(file, hashSet, consumer);
            if (!file.exists() && !file.mkdirs()) {
                Log.w("termux", "Unable to create directory: " + str);
            }
        }
    }

    public static void listPathsInternal(File file, HashSet hashSet, Consumer consumer) {
        try {
            if (!hashSet.add(file.getCanonicalPath())) {
                Log.w("termux", "Avoiding visiting directory again: " + file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    if (!file2.canExecute() && !file2.setExecutable(true)) {
                        Log.e("termux", "Unable to set file to executable: " + file2.getAbsolutePath());
                    }
                    consumer.accept(file2.getAbsolutePath());
                } else if (file2.isDirectory()) {
                    listPathsInternal(file2, hashSet, consumer);
                }
            }
        } catch (IOException e) {
            Log.e("termux", "Exception resolving canonical path for: " + file.getAbsolutePath(), e);
        }
    }

    public static void onReceive(Intent intent) {
        int i;
        String stringExtra = intent.getStringExtra("command");
        stringExtra.getClass();
        i = 1;
        switch (stringExtra) {
            case "delete":
                returnData(intent, new KeystoreAPI$$ExternalSyntheticLambda0(0, intent));
                break;
            case "verify":
                returnData(intent, new KeystoreAPI$2(1, intent));
                break;
            case "list":
                returnData(intent, new VolumeAPI.AnonymousClass1(i, intent));
                break;
            case "sign":
                returnData(intent, new KeystoreAPI$2(0, intent));
                break;
            case "generate":
                returnData(intent, new KeystoreAPI$$ExternalSyntheticLambda0(1, intent));
                break;
        }
    }

    public static void onReceive$1(TermuxService termuxService, Intent intent) {
        String stringExtra = intent.getStringExtra("script");
        final int intExtra = intent.getIntExtra("job_id", 0);
        boolean booleanExtra = intent.getBooleanExtra("pending", false);
        boolean booleanExtra2 = intent.getBooleanExtra("cancel", false);
        boolean booleanExtra3 = intent.getBooleanExtra("cancel_all", false);
        int intExtra2 = intent.getIntExtra("period_ms", 0);
        boolean booleanExtra4 = intent.getBooleanExtra("battery_not_low", false);
        boolean booleanExtra5 = intent.getBooleanExtra("charging", false);
        boolean booleanExtra6 = intent.getBooleanExtra("persisted", false);
        boolean booleanExtra7 = intent.getBooleanExtra("idle", false);
        boolean booleanExtra8 = intent.getBooleanExtra("storage_not_low", false);
        JobScheduler jobScheduler = (JobScheduler) termuxService.getSystemService(JobScheduler.class);
        if (booleanExtra) {
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            if (allPendingJobs.isEmpty()) {
                returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(11));
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (JobInfo jobInfo : allPendingJobs) {
                Locale locale = Locale.ENGLISH;
                sb.append("Pending " + formatJobInfo(jobInfo) + "\n");
            }
            returnData(intent, new InputConnectionCompat$$ExternalSyntheticLambda0(6, sb));
            return;
        }
        if (booleanExtra3) {
            returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(9));
            jobScheduler.cancelAll();
            return;
        }
        if (booleanExtra2) {
            JobInfo pendingJob = jobScheduler.getPendingJob(intExtra);
            if (pendingJob == null) {
                returnData(intent, new ResultReturner$ResultWriter() { // from class: com.termux.app.api.JobSchedulerAPI$$ExternalSyntheticLambda6
                    @Override // com.termux.app.api.ResultReturner$ResultWriter
                    public final void writeResult(PrintWriter printWriter) {
                        Locale locale2 = Locale.ENGLISH;
                        printWriter.println("No job " + intExtra + " found");
                    }
                });
                return;
            } else {
                jobScheduler.cancel(intExtra);
                returnData(intent, new InputConnectionCompat$$ExternalSyntheticLambda0(7, pendingJob));
                return;
            }
        }
        if (stringExtra == null) {
            returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(10));
            return;
        }
        File file = new File(stringExtra);
        String str = !file.isFile() ? "No such file: %s" : !file.canRead() ? "Cannot read file: %s" : !file.canExecute() ? "Cannot execute file: %s" : null;
        if (str != null) {
            returnData(intent, new JobSchedulerAPI$$ExternalSyntheticLambda2(str, stringExtra, 0));
            return;
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("com.termux.api.jobscheduler_script_path", file.getAbsolutePath());
        JobInfo.Builder requiresStorageNotLow = new JobInfo.Builder(intExtra, new ComponentName(termuxService, (Class<?>) JobSchedulerAPI$JobSchedulerService.class)).setExtras(persistableBundle).setRequiresCharging(booleanExtra5).setPersisted(booleanExtra6).setRequiresDeviceIdle(booleanExtra7).setRequiresBatteryNotLow(booleanExtra4).setRequiresStorageNotLow(booleanExtra8);
        if (intExtra2 > 0) {
            requiresStorageNotLow = requiresStorageNotLow.setPeriodic(intExtra2);
        }
        JobInfo jobInfoBuild = requiresStorageNotLow.build();
        int iSchedule = jobScheduler.schedule(jobInfoBuild);
        Locale locale2 = Locale.ENGLISH;
        returnData(intent, new VolumeAPI$$ExternalSyntheticLambda0("Scheduling " + formatJobInfo(jobInfoBuild) + " - response " + iSchedule, 1));
    }

    public static void onReceive$2(final TermuxService termuxService, Intent intent) {
        final String[] stringArrayExtra = intent.getStringArrayExtra("paths");
        final boolean booleanExtra = intent.getBooleanExtra("recursive", false);
        final Integer[] numArr = {0};
        final boolean booleanExtra2 = intent.getBooleanExtra("verbose", false);
        for (int i = 0; i < stringArrayExtra.length; i++) {
            stringArrayExtra[i] = stringArrayExtra[i].replace("\\,", ",");
        }
        returnData(intent, new ResultReturner$ResultWriter() { // from class: com.termux.app.api.MediaScannerAPI$$ExternalSyntheticLambda0
            @Override // com.termux.app.api.ResultReturner$ResultWriter
            public final void writeResult(PrintWriter printWriter) {
                File[] fileArrListFiles;
                boolean z = booleanExtra2;
                Boolean boolValueOf = Boolean.valueOf(z);
                TermuxService termuxService2 = termuxService;
                String[] strArr = stringArrayExtra;
                Integer[] numArr2 = numArr;
                SAFAPI.scanFiles(printWriter, termuxService2, strArr, numArr2, boolValueOf);
                if (booleanExtra) {
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    for (String str : strArr) {
                        Stack stack = new Stack();
                        File file = new File(str);
                        while (file != null && file.isDirectory() && file.canRead()) {
                            File file2 = null;
                            try {
                                fileArrListFiles = file.listFiles();
                            } catch (SecurityException e) {
                                Log.e("MediaScannerAPI", "Failed to open '" + file.toString() + "'", e);
                                fileArrListFiles = null;
                            }
                            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                                String[] strArr2 = new String[fileArrListFiles.length];
                                for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
                                    strArr2[i2] = fileArrListFiles[i2].toString();
                                    if (fileArrListFiles[i2].isDirectory()) {
                                        stack.push(fileArrListFiles[i2]);
                                    }
                                }
                                SAFAPI.scanFiles(printWriter, termuxService2, strArr2, numArr2, boolValueOf2);
                            }
                            if (!stack.isEmpty()) {
                                file2 = new File(((File) stack.pop()).toString());
                            }
                            file = file2;
                        }
                    }
                }
                Locale locale = Locale.ENGLISH;
                printWriter.println("Finished scanning " + numArr2[0] + " file(s)");
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void onReceive$3(final TermuxService termuxService, Intent intent) {
        String stringExtra = intent.getStringExtra("safmethod");
        if (stringExtra == null) {
            Log.e("SAFAPI", "safmethod extra null");
            return;
        }
        try {
            int i = 0;
            switch (stringExtra.hashCode()) {
                case -1897155976:
                    if (stringExtra.equals("statURI")) {
                        String stringExtra2 = intent.getStringExtra("uri");
                        if (stringExtra2 == null) {
                            Log.e("SAFAPI", "uri extra null");
                            return;
                        }
                        Uri uri = Uri.parse(stringExtra2);
                        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
                        try {
                            treeDocumentId = DocumentsContract.getDocumentId(uri);
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                        returnData(intent, new AnonymousClass3(termuxService, DocumentsContract.buildDocumentUriUsingTree(uri, treeDocumentId)));
                        return;
                    }
                    break;
                case -1724293265:
                    if (stringExtra.equals("listDirectory")) {
                        final String stringExtra3 = intent.getStringExtra("treeuri");
                        if (stringExtra3 == null) {
                            Log.e("SAFAPI", "treeuri extra null");
                            return;
                        } else {
                            final Uri uri2 = Uri.parse(stringExtra3);
                            returnData(intent, new SAFAPI() { // from class: com.termux.app.api.SAFAPI.2
                                @Override // com.termux.app.api.SAFAPI
                                public final void writeJson(JsonWriter jsonWriter) throws IOException {
                                    TermuxService termuxService2 = termuxService;
                                    String str = stringExtra3;
                                    jsonWriter.beginArray();
                                    Uri uri3 = uri2;
                                    String treeDocumentId2 = DocumentsContract.getTreeDocumentId(uri3);
                                    try {
                                        treeDocumentId2 = DocumentsContract.getDocumentId(Uri.parse(str));
                                    } catch (IllegalArgumentException unused2) {
                                    }
                                    try {
                                        Cursor cursorQuery = termuxService2.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(Uri.parse(str), treeDocumentId2), new String[]{"document_id"}, null, null, null);
                                        while (cursorQuery.moveToNext()) {
                                            try {
                                                SAFAPI.m8$$Nest$smstatDocument(jsonWriter, termuxService2, DocumentsContract.buildDocumentUriUsingTree(uri3, cursorQuery.getString(0)));
                                            } finally {
                                            }
                                        }
                                        cursorQuery.close();
                                    } catch (UnsupportedOperationException e) {
                                        Log.e("termux", "Error in listDirectory()", e);
                                    }
                                    jsonWriter.endArray();
                                }
                            });
                            return;
                        }
                    }
                    break;
                case -984662502:
                    if (stringExtra.equals("writeDocument")) {
                        String stringExtra4 = intent.getStringExtra("uri");
                        if (stringExtra4 == null) {
                            Log.e("SAFAPI", "uri extra null");
                            return;
                        } else {
                            final Uri uri3 = Uri.parse(stringExtra4);
                            returnData(intent, new ResultReturner$WithInput() { // from class: com.termux.app.api.SAFAPI.5
                                @Override // com.termux.app.api.ResultReturner$ResultWriter
                                public final void writeResult(PrintWriter printWriter) throws IOException {
                                    OutputStream outputStreamOpenOutputStream = termuxService.getContentResolver().openOutputStream(uri3, "rwt");
                                    try {
                                        FileUtils.copy(this.in, outputStreamOpenOutputStream);
                                        if (outputStreamOpenOutputStream != null) {
                                            outputStreamOpenOutputStream.close();
                                        }
                                    } catch (Throwable th) {
                                        if (outputStreamOpenOutputStream != null) {
                                            try {
                                                outputStreamOpenOutputStream.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            });
                            return;
                        }
                    }
                    break;
                case -732730945:
                    if (stringExtra.equals("removeDocument")) {
                        String stringExtra5 = intent.getStringExtra("uri");
                        if (stringExtra5 == null) {
                            Log.e("SAFAPI", "uri extra null");
                            return;
                        } else {
                            returnData(intent, new SAFAPI$$ExternalSyntheticLambda1(termuxService, i, stringExtra5));
                            return;
                        }
                    }
                    break;
                case -585328431:
                    if (stringExtra.equals("readDocument")) {
                        String stringExtra6 = intent.getStringExtra("uri");
                        if (stringExtra6 == null) {
                            Log.e("SAFAPI", "uri extra null");
                            return;
                        } else {
                            returnData(intent, new AnonymousClass4(termuxService, Uri.parse(stringExtra6)));
                            return;
                        }
                    }
                    break;
                case -415976098:
                    if (stringExtra.equals("manageDocumentTree")) {
                        Intent flags = new Intent(termuxService, (Class<?>) SAFActivity.class).setFlags(268435456);
                        flags.putExtra("api_method", intent.getStringExtra("api_method"));
                        flags.putExtra("socket_output", intent.getStringExtra("socket_output"));
                        flags.putExtra("socket_input", intent.getStringExtra("socket_input"));
                        termuxService.startActivity(flags);
                        return;
                    }
                    break;
                case 1069035345:
                    if (stringExtra.equals("getManagedDocumentTrees")) {
                        returnData(intent, new AnonymousClass1(termuxService, i));
                        return;
                    }
                    break;
                case 1784289847:
                    if (stringExtra.equals("createDocument")) {
                        createDocument(termuxService, intent);
                        return;
                    }
                    break;
            }
            Log.e("SAFAPI", "Unrecognized safmethod: '" + stringExtra + "'");
        } catch (Exception e) {
            Log.e("SAFAPI", "Error in SAFAPI", e);
        }
    }

    public static void onReceive$4(final TermuxService termuxService, Intent intent) {
        final String stringExtra = intent.getStringExtra("file");
        final String stringExtra2 = intent.getStringExtra("title");
        final String stringExtra3 = intent.getStringExtra("content-type");
        final boolean booleanExtra = intent.getBooleanExtra("default-receiver", false);
        String stringExtra4 = intent.getStringExtra("action");
        final String str = "android.intent.action.VIEW";
        if (stringExtra4 != null) {
            switch (stringExtra4) {
                case "edit":
                    str = "android.intent.action.EDIT";
                    break;
                case "send":
                    str = "android.intent.action.SEND";
                    break;
                case "view":
                    break;
                default:
                    Log.e("ShareAPI", "Invalid action '" + stringExtra4 + "', using 'view'");
                    str = null;
                    break;
            }
        }
        if (stringExtra == null) {
            returnData(intent, new ShareAPI$1(str, stringExtra2, stringExtra3, termuxService));
        } else {
            returnData(intent, new ResultReturner$ResultWriter() { // from class: com.termux.app.api.ShareAPI$$ExternalSyntheticLambda0
                @Override // com.termux.app.api.ResultReturner$ResultWriter
                public final void writeResult(PrintWriter printWriter) {
                    File file = new File(stringExtra);
                    if (!file.isFile() || !file.canRead()) {
                        printWriter.println("ERROR: Not a readable file: '" + file.getAbsolutePath() + "'");
                        return;
                    }
                    Intent intent2 = new Intent();
                    String str2 = str;
                    intent2.setAction(str2);
                    Uri uriBuild = new Uri.Builder().scheme("content").authority("com.termux.sharedfile").path(file.getAbsolutePath()).build();
                    intent2.addFlags(268435457);
                    String str3 = stringExtra3;
                    if (str3 == null) {
                        String name = file.getName();
                        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(name.lastIndexOf(46) + 1).toLowerCase(Locale.ENGLISH));
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = "application/octet-stream";
                        }
                        str3 = mimeTypeFromExtension;
                    }
                    String str4 = stringExtra2;
                    if (str4 != null) {
                        intent2.putExtra("android.intent.extra.SUBJECT", str4);
                    }
                    if ("android.intent.action.SEND".equals(str2)) {
                        intent2.putExtra("android.intent.extra.STREAM", uriBuild);
                        intent2.setType(str3);
                    } else {
                        intent2.setDataAndType(uriBuild, str3);
                    }
                    boolean z = booleanExtra;
                    TermuxService termuxService2 = termuxService;
                    if (!z) {
                        intent2 = Intent.createChooser(intent2, termuxService2.getResources().getText(R.string.share_file_chooser_title)).addFlags(268435456);
                    }
                    termuxService2.startActivity(intent2);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onReceive$5(com.termux.app.TermuxService r11, final android.content.Intent r12) {
        /*
            java.lang.String r0 = "language"
            java.lang.String r5 = r12.getStringExtra(r0)
            java.lang.String r0 = "region"
            java.lang.String r6 = r12.getStringExtra(r0)
            java.lang.String r0 = "variant"
            java.lang.String r7 = r12.getStringExtra(r0)
            java.lang.String r0 = "engine"
            java.lang.String r3 = r12.getStringExtra(r0)
            java.lang.String r0 = "pitch"
            r1 = 1065353216(0x3f800000, float:1.0)
            float r8 = r12.getFloatExtra(r0, r1)
            java.lang.String r0 = "stream"
            java.lang.String r0 = r12.getStringExtra(r0)
            r1 = 7
            r2 = 0
            java.util.Objects.checkIndex(r2, r1)
            r1 = 1
            r4 = 3
            if (r0 != 0) goto L30
            goto L4d
        L30:
            java.lang.String r9 = "NOTIFICATION"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L3b
            r2 = 5
        L39:
            r10 = r2
            goto L6c
        L3b:
            java.lang.String r9 = "ALARM"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L45
            r2 = 4
            goto L39
        L45:
            java.lang.String r9 = "MUSIC"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L4f
        L4d:
            r10 = r4
            goto L6c
        L4f:
            java.lang.String r9 = "RING"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L59
            r2 = 2
            goto L39
        L59:
            java.lang.String r9 = "SYSTEM"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L63
            r10 = r1
            goto L6c
        L63:
            java.lang.String r9 = "VOICE_CALL"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L4d
            goto L39
        L6c:
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
            r2.<init>(r1)
            android.speech.tts.TextToSpeech r4 = new android.speech.tts.TextToSpeech
            com.termux.app.api.TextToSpeechAPI$$ExternalSyntheticLambda0 r0 = new com.termux.app.api.TextToSpeechAPI$$ExternalSyntheticLambda0
            r0.<init>()
            r4.<init>(r11, r0, r3)
            com.termux.app.api.TextToSpeechAPI$1 r1 = new com.termux.app.api.TextToSpeechAPI$1
            r9 = r12
            r1.<init>()
            returnData(r9, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.SAFAPI.onReceive$5(com.termux.app.TermuxService, android.content.Intent):void");
    }

    public static void onReceive$6(TermuxService termuxService, Intent intent) {
        Vibrator vibrator = (Vibrator) termuxService.getSystemService("vibrator");
        int intExtra = intent.getIntExtra("duration_ms", 1000);
        boolean booleanExtra = intent.getBooleanExtra("force", false);
        if (((AudioManager) termuxService.getSystemService(AudioManager.class)).getRingerMode() != 0 || booleanExtra) {
            try {
                vibrator.vibrate(VibrationEffect.createOneShot(intExtra, -1), new AudioAttributes.Builder().setContentType(4).setUsage(4).build());
            } catch (Exception e) {
                Log.e("VibrateAPI", "Failed to run vibrator", e);
            }
        }
        returnData(intent, null);
    }

    public static void onReceiveChannel(TermuxService termuxService, Intent intent) {
        try {
            NotificationManager notificationManager = (NotificationManager) termuxService.getSystemService("notification");
            String stringExtra = intent.getStringExtra("id");
            String stringExtra2 = intent.getStringExtra("name");
            if (stringExtra != null && !stringExtra.isEmpty()) {
                if (intent.getBooleanExtra("delete", false)) {
                    notificationManager.deleteNotificationChannel(stringExtra);
                    returnData(intent, new VolumeAPI$$ExternalSyntheticLambda0(stringExtra, 4));
                    return;
                }
                if (stringExtra2 == null || stringExtra2.isEmpty()) {
                    returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(13));
                }
                notificationManager.createNotificationChannel(new NotificationChannel(stringExtra, stringExtra2, priorityFromIntent(intent)));
                returnData(intent, new JobSchedulerAPI$$ExternalSyntheticLambda2(stringExtra, stringExtra2, 1));
                return;
            }
            returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(12));
        } catch (Exception e) {
            Log.e("NotificationAPI", "Exception in onReceiveChannel()", e);
            returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(14));
        }
    }

    public static void onReceiveReplyToNotification(TermuxService termuxService, Intent intent) {
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        CharSequence charSequence = resultsFromIntent == null ? null : resultsFromIntent.getCharSequence("TERMUX_TEXT_REPLY");
        String stringExtra = intent.getStringExtra("action");
        if (stringExtra != null && charSequence != null) {
            stringExtra = stringExtra.replace("$REPLY", "\"" + charSequence.toString().replace("\"", "\\\"") + "\"");
        }
        try {
            createAction(termuxService, stringExtra).send();
        } catch (PendingIntent.CanceledException unused) {
            Log.e("NotificationAPI", "CanceledException when performing action: " + stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("id");
        boolean booleanExtra = intent.getBooleanExtra("ongoing", false);
        NotificationManager notificationManager = (NotificationManager) termuxService.getSystemService(NotificationManager.class);
        if (booleanExtra) {
            notificationManager.notify(stringExtra2, 0, buildNotification(termuxService, intent).first.build());
        } else {
            notificationManager.cancel(stringExtra2, 0);
        }
    }

    public static void openSystemAppChooser(Context context, Intent intent, String str) {
        Intent intentAddFlags = new Intent("android.intent.action.CHOOSER").putExtra("android.intent.extra.INTENT", intent).putExtra("android.intent.extra.TITLE", str).addFlags(268435456);
        try {
            context.startActivity(intentAddFlags);
        } catch (Exception e) {
            Log.e("termux", "Failed to open system chooser for: " + intentAddFlags, e);
        }
    }

    public static int priorityFromIntent(Intent intent) {
        String stringExtra = intent.getStringExtra("priority");
        Objects.checkIndex(0, 5);
        if (stringExtra == null) {
            return 3;
        }
        if (stringExtra.equals("high") || stringExtra.equals("max")) {
            return 4;
        }
        if (stringExtra.equals("low")) {
            return 2;
        }
        return stringExtra.equals("min") ? 1 : 3;
    }

    public static void putToEnvIfInSystemEnv(HashMap map, String str) {
        String str2 = System.getenv(str);
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    public static TypedValue resolve(Resources.Theme theme, int i) {
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean resolveBoolean(Resources.Theme theme, int i, boolean z) {
        TypedValue typedValueResolve = resolve(theme, i);
        return (typedValueResolve == null || typedValueResolve.type != 18) ? z : typedValueResolve.data != 0;
    }

    public static int resolveThemeDuration(Context context, int i, int i2) {
        TypedValue typedValueResolve = resolve(context.getTheme(), i);
        return (typedValueResolve == null || typedValueResolve.type != 16) ? i2 : typedValueResolve.data;
    }

    public static TimeInterpolator resolveThemeInterpolator(Context context, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.motionEasingEmphasizedInterpolator, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!isLegacyEasingType(strValueOf, "cubic-bezier") && !isLegacyEasingType(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (isLegacyEasingType(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(getLegacyControlPoint(strArrSplit, 0), getLegacyControlPoint(strArrSplit, 1), getLegacyControlPoint(strArrSplit, 2), getLegacyControlPoint(strArrSplit, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!isLegacyEasingType(strValueOf, "path")) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            PathParser$PathDataNode.nodesToPath(Trace.createNodesFromPathData(strSubstring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing ".concat(strSubstring), e);
        }
    }

    public static void returnData(Intent intent, ResultReturner$ResultWriter resultReturner$ResultWriter) {
        new Thread(new ResultReturner$$ExternalSyntheticLambda0(intent, 0, resultReturner$ResultWriter)).start();
    }

    public static void scanFiles(PrintWriter printWriter, TermuxService termuxService, String[] strArr, Integer[] numArr, Boolean bool) {
        MediaScannerConnection.scanFile(termuxService.getApplicationContext(), strArr, null, new MediaScannerAPI$$ExternalSyntheticLambda1());
        if (bool.booleanValue()) {
            for (String str : strArr) {
                printWriter.println(str);
            }
        }
        numArr[0] = Integer.valueOf(numArr[0].intValue() + strArr.length);
    }

    public static String[] setupEnvironment(boolean z) {
        HashMap map = new HashMap();
        map.put("COLORTERM", "truecolor");
        map.put("PREFIX", "/data/data/com.termux/files/usr");
        map.put("TERM", "xterm-256color");
        map.put("TERMUX_VERSION", "googleplay.2026.06.21");
        putToEnvIfInSystemEnv(map, "ANDROID_ART_ROOT");
        putToEnvIfInSystemEnv(map, "ANDROID_ASSETS");
        putToEnvIfInSystemEnv(map, "ANDROID_DATA");
        putToEnvIfInSystemEnv(map, "ANDROID_I18N_ROOT");
        putToEnvIfInSystemEnv(map, "ANDROID_ROOT");
        putToEnvIfInSystemEnv(map, "ANDROID_RUNTIME_ROOT");
        putToEnvIfInSystemEnv(map, "ANDROID_STORAGE");
        putToEnvIfInSystemEnv(map, "ANDROID_TZDATA_ROOT");
        putToEnvIfInSystemEnv(map, "ASEC_MOUNTPOINT");
        putToEnvIfInSystemEnv(map, "BOOTCLASSPATH");
        putToEnvIfInSystemEnv(map, "DEX2OATBOOTCLASSPATH");
        putToEnvIfInSystemEnv(map, "EXTERNAL_STORAGE");
        putToEnvIfInSystemEnv(map, "LOOP_MOUNTPOINT");
        putToEnvIfInSystemEnv(map, "SYSTEMSERVERCLASSPATH");
        if (!z) {
            map.put("HOME", "/data/data/com.termux/files/home");
            map.put("LANG", "en_US.UTF-8");
            map.put("TMP", "/data/data/com.termux/files/usr/tmp");
            map.put("TMPDIR", "/data/data/com.termux/files/usr/tmp");
            map.put("LD_PRELOAD", "/data/data/com.termux/files/usr/lib/libtermux-exec.so");
            map.put("PATH", "/data/data/com.termux/files/usr/bin:" + System.getenv("PATH"));
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        Collections.sort(arrayList);
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static ViewPager.AnonymousClass4 setupShellCommandArguments(File file, String[] strArr, boolean z) {
        boolean z2 = false;
        String str = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[256];
                int i = fileInputStream.read(bArr);
                if (i > 4) {
                    byte b = bArr[0];
                    int i2 = 2;
                    if (b != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                        if (b == 35 && bArr[1] == 33) {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                if (i2 >= i) {
                                    break;
                                }
                                char c = (char) bArr[i2];
                                if (c != ' ' && c != '\n') {
                                    sb.append(c);
                                } else if (sb.length() != 0) {
                                    String string = sb.toString();
                                    if (string.startsWith("/usr") || string.startsWith("/bin")) {
                                        String[] strArrSplit = string.split("/");
                                        str = "/data/data/com.termux/files/usr/bin/" + strArrSplit[strArrSplit.length - 1];
                                    } else if (string.startsWith("/data/data/com.termux/files")) {
                                        str = string;
                                    }
                                }
                                i2++;
                            }
                        } else {
                            str = "/data/data/com.termux/files/usr/bin/sh";
                        }
                    }
                }
                fileInputStream.close();
            } finally {
            }
        } catch (IOException e) {
            Log.e("termux", "IO exception", e);
        }
        String absolutePath = str == null ? file.getAbsolutePath() : str;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z ? "-" : "");
        sb2.append(file.getName());
        arrayList.add(sb2.toString());
        if (absolutePath.startsWith("/data/data/com.termux/files")) {
            String strConcat = "/system/bin/linker".concat(Process.is64Bit() ? "64" : "");
            arrayList.add(absolutePath);
            absolutePath = strConcat;
        }
        if (str != null) {
            arrayList.add(file.getAbsolutePath());
        }
        Collections.addAll(arrayList, strArr);
        return new ViewPager.AnonymousClass4(absolutePath, (String[]) arrayList.toArray(new String[0]), 13, z2);
    }

    public static void shareText(Context context, String str, String str2, String str3) {
        Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TEXT", str2);
        if (str3 == null) {
            str3 = context.getString(R.string.title_share_with);
        }
        openSystemAppChooser(context, intentPutExtra, str3);
    }

    public static void showMessage(AppCompatActivity appCompatActivity, String str, String str2, TermuxActivity$$ExternalSyntheticLambda2 termuxActivity$$ExternalSyntheticLambda2, DialogInterface.OnDismissListener onDismissListener) {
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(appCompatActivity).setTitle(str).setMessage(str2).setPositiveButton(appCompatActivity.getString(android.R.string.ok), termuxActivity$$ExternalSyntheticLambda2);
        positiveButton.setOnDismissListener(onDismissListener);
        positiveButton.show();
    }

    public static void textInput(Activity activity, int i, int i2, String str, int i3, final TermuxMessageDialogUtils$TextSetListener termuxMessageDialogUtils$TextSetListener, int i4, final TermuxMessageDialogUtils$TextSetListener termuxMessageDialogUtils$TextSetListener2, int i5, final InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0, TermuxFileReceiverActivity$$ExternalSyntheticLambda3 termuxFileReceiverActivity$$ExternalSyntheticLambda3) {
        final EditText editText = new EditText(activity);
        editText.setSingleLine();
        editText.setHint(i2);
        if (str != null) {
            editText.setText(str);
            Selection.setSelection(editText.getText(), str.length());
        }
        final int i6 = 1;
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, activity.getResources().getDisplayMetrics());
        int iRound = Math.round(16.0f * fApplyDimension);
        int iRound2 = Math.round(fApplyDimension * 24.0f);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setPadding(iRound, iRound, iRound, iRound2);
        linearLayout.addView(editText);
        final int i7 = 0;
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setTitle(i).setView(linearLayout).setPositiveButton(i3, new DialogInterface.OnClickListener() { // from class: com.termux.app.TermuxMessageDialogUtils$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                int i9 = i7;
                EditText editText2 = editText;
                TermuxMessageDialogUtils$TextSetListener termuxMessageDialogUtils$TextSetListener3 = termuxMessageDialogUtils$TextSetListener;
                switch (i9) {
                    case 0:
                        termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                        break;
                    case 1:
                        termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                        break;
                    default:
                        termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                        break;
                }
            }
        });
        if (termuxMessageDialogUtils$TextSetListener2 != null) {
            positiveButton.setNeutralButton(i4, new DialogInterface.OnClickListener() { // from class: com.termux.app.TermuxMessageDialogUtils$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    int i9 = i6;
                    EditText editText2 = editText;
                    TermuxMessageDialogUtils$TextSetListener termuxMessageDialogUtils$TextSetListener3 = termuxMessageDialogUtils$TextSetListener2;
                    switch (i9) {
                        case 0:
                            termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                            break;
                        case 1:
                            termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                            break;
                        default:
                            termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                            break;
                    }
                }
            });
        }
        if (inputConnectionCompat$$ExternalSyntheticLambda0 == null) {
            positiveButton.setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        } else {
            final int i8 = 2;
            positiveButton.setNegativeButton(i5, new DialogInterface.OnClickListener() { // from class: com.termux.app.TermuxMessageDialogUtils$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i82) {
                    int i9 = i8;
                    EditText editText2 = editText;
                    TermuxMessageDialogUtils$TextSetListener termuxMessageDialogUtils$TextSetListener3 = inputConnectionCompat$$ExternalSyntheticLambda0;
                    switch (i9) {
                        case 0:
                            termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                            break;
                        case 1:
                            termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                            break;
                        default:
                            termuxMessageDialogUtils$TextSetListener3.onTextSet(editText2.getText().toString());
                            break;
                    }
                }
            });
        }
        if (termuxFileReceiverActivity$$ExternalSyntheticLambda3 != null) {
            positiveButton.setOnDismissListener(termuxFileReceiverActivity$$ExternalSyntheticLambda3);
        }
        final AlertDialog alertDialogCreate = positiveButton.create();
        editText.setImeActionLabel(activity.getResources().getString(i3), 66);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.termux.app.TermuxMessageDialogUtils$$ExternalSyntheticLambda4
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
                termuxMessageDialogUtils$TextSetListener.onTextSet(editText.getText().toString());
                alertDialogCreate.dismiss();
                return true;
            }
        });
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public abstract int calculateInnerMargin(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float calculateSlideOffset(int i);

    public abstract int getCoplanarSiblingAdjacentMargin(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract void getCornerPath(ShapePath shapePath, float f, float f2);

    public abstract int getExpandedOffset();

    public abstract int getHiddenOffset();

    public abstract int getMaxViewPositionHorizontal();

    public abstract int getMinViewPositionHorizontal();

    public abstract int getOuterEdge(View view);

    public abstract int getParentInnerEdge(CoordinatorLayout coordinatorLayout);

    public abstract int getSheetEdge();

    public abstract boolean isExpandingOutwards(float f);

    public abstract boolean isReleasedCloseToInnerEdge(View view);

    public abstract boolean isSwipeSignificant(float f, float f2);

    public abstract boolean shouldHide(View view, float f);

    public abstract void updateCoplanarSiblingAdjacentMargin(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract void updateCoplanarSiblingLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    public abstract void writeJson(JsonWriter jsonWriter);

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public void writeResult(PrintWriter printWriter) {
        JsonWriter jsonWriter = new JsonWriter(printWriter);
        jsonWriter.setIndent("  ");
        writeJson(jsonWriter);
        printWriter.println();
    }

    /* JADX INFO: renamed from: com.termux.app.api.SAFAPI$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass3 extends SAFAPI {
        public final /* synthetic */ int $r8$classId = 0;
        public final /* synthetic */ Object val$context;
        public final /* synthetic */ Object val$docUri;

        public AnonymousClass3(TermuxService termuxService, Uri uri) {
            this.val$context = termuxService;
            this.val$docUri = uri;
        }

        @Override // com.termux.app.api.SAFAPI
        public final void writeJson(JsonWriter jsonWriter) throws IOException {
            switch (this.$r8$classId) {
                case 0:
                    SAFAPI.m8$$Nest$smstatDocument(jsonWriter, (TermuxService) this.val$context, Uri.parse(((Uri) this.val$docUri).toString()));
                    break;
                default:
                    jsonWriter.beginObject();
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = (TermuxTerminalSessionActivityClient) this.val$context;
                    if (termuxTerminalSessionActivityClient == null) {
                        termuxTerminalSessionActivityClient = new TermuxTerminalSessionActivityClient();
                        termuxTerminalSessionActivityClient.mBellSoundId = -2;
                    }
                    jsonWriter.name("code").value(termuxTerminalSessionActivityClient.mBellSoundId);
                    jsonWriter.name("text").value((String) termuxTerminalSessionActivityClient.mActivity);
                    if (TermuxTerminalSessionActivityClient.index > -1) {
                        jsonWriter.name("index").value(TermuxTerminalSessionActivityClient.index);
                    }
                    if (!((ArrayList) termuxTerminalSessionActivityClient.mBellSoundPool).isEmpty()) {
                        jsonWriter.name("values");
                        jsonWriter.beginArray();
                        ArrayList arrayList = (ArrayList) termuxTerminalSessionActivityClient.mBellSoundPool;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            jsonWriter.beginObject();
                            jsonWriter.name("index").value(r6.index);
                            jsonWriter.name("text").value(((DialogAPI$DialogActivity.Value) obj).text);
                            jsonWriter.endObject();
                        }
                        jsonWriter.endArray();
                    }
                    if (!((String) termuxTerminalSessionActivityClient.mBellHandler).isEmpty()) {
                        jsonWriter.name("error").value((String) termuxTerminalSessionActivityClient.mBellHandler);
                    }
                    jsonWriter.endObject();
                    jsonWriter.flush();
                    ((DialogAPI$DialogActivity) this.val$docUri).resultReturned = true;
                    break;
            }
        }

        public AnonymousClass3(DialogAPI$DialogActivity dialogAPI$DialogActivity, TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
            this.val$context = termuxTerminalSessionActivityClient;
            this.val$docUri = dialogAPI$DialogActivity;
        }
    }

    public static void onReceive(TermuxService termuxService, Intent intent) {
        AudioManager audioManager = (AudioManager) termuxService.getSystemService(AudioManager.class);
        final String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        final String property2 = audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        final boolean zIsBluetoothA2dpOn = audioManager.isBluetoothA2dpOn();
        final boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setBufferSizeInBytes(4).build();
        final int sampleRate = audioTrackBuild.getSampleRate();
        final int bufferSizeInFrames = audioTrackBuild.getBufferSizeInFrames();
        audioTrackBuild.release();
        AudioTrack audioTrackBuild2 = new AudioTrack.Builder().setBufferSizeInBytes(4).setPerformanceMode(1).build();
        final int sampleRate2 = audioTrackBuild2.getSampleRate();
        final int bufferSizeInFrames2 = audioTrackBuild2.getBufferSizeInFrames();
        audioTrackBuild2.release();
        AudioTrack audioTrackBuild3 = new AudioTrack.Builder().setBufferSizeInBytes(4).setPerformanceMode(2).build();
        final int sampleRate3 = audioTrackBuild3.getSampleRate();
        final int bufferSizeInFrames3 = audioTrackBuild3.getBufferSizeInFrames();
        audioTrackBuild3.release();
        returnData(intent, new SAFAPI() { // from class: com.termux.app.api.AudioAPI$1
            @Override // com.termux.app.api.SAFAPI
            public final void writeJson(JsonWriter jsonWriter) throws IOException {
                jsonWriter.beginObject();
                jsonWriter.name("PROPERTY_OUTPUT_SAMPLE_RATE").value(property);
                jsonWriter.name("PROPERTY_OUTPUT_FRAMES_PER_BUFFER").value(property2);
                JsonWriter jsonWriterName = jsonWriter.name("AUDIOTRACK_SAMPLE_RATE");
                int i = sampleRate;
                jsonWriterName.value(i);
                JsonWriter jsonWriterName2 = jsonWriter.name("AUDIOTRACK_BUFFER_SIZE_IN_FRAMES");
                int i2 = bufferSizeInFrames;
                jsonWriterName2.value(i2);
                int i3 = bufferSizeInFrames2;
                int i4 = sampleRate2;
                if (i4 != i || i3 != i2) {
                    jsonWriter.name("AUDIOTRACK_SAMPLE_RATE_LOW_LATENCY").value(i4);
                    jsonWriter.name("AUDIOTRACK_BUFFER_SIZE_IN_FRAMES_LOW_LATENCY").value(i3);
                }
                int i5 = bufferSizeInFrames3;
                int i6 = sampleRate3;
                if (i6 != i || i5 != i2) {
                    jsonWriter.name("AUDIOTRACK_SAMPLE_RATE_POWER_SAVING").value(i6);
                    jsonWriter.name("AUDIOTRACK_BUFFER_SIZE_IN_FRAMES_POWER_SAVING").value(i5);
                }
                jsonWriter.name("BLUETOOTH_A2DP_IS_ON").value(zIsBluetoothA2dpOn);
                jsonWriter.name("WIREDHEADSET_IS_CONNECTED").value(zIsWiredHeadsetOn);
                jsonWriter.endObject();
            }
        });
    }
}
