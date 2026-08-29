package com.termux.app;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import androidx.fragment.app.FragmentActivity$HostCallbacks;
import androidx.fragment.app.FragmentManager$2;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.termux.R;
import com.termux.app.TermuxService;
import com.termux.app.api.SAFAPI;
import com.termux.app.api.TermuxApiHandler;
import com.termux.app.extrakeys.ExtraKeyButton;
import com.termux.app.extrakeys.ExtraKeysConstants;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.terminal.TerminalSession;
import com.termux.terminal.TerminalSessionClient;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Properties;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxService extends Service {
    public TermuxTerminalSessionActivityClient mTerminalSessionClient;
    public PowerManager.WakeLock mWakeLock;
    public WifiManager.WifiLock mWifiLock;
    public final LocalBinder mBinder = new LocalBinder(this);
    public final TermuxApiHandler mTermuxApiHandler = new TermuxApiHandler(this);
    public final ArrayList mTerminalSessions = new ArrayList();
    public final ArrayList mTermuxTasks = new ArrayList();
    public boolean mWantsToStop = false;

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class LocalBinder extends Binder {
        public final TermuxService service;

        public LocalBinder(TermuxService termuxService) {
            this.service = termuxService;
        }
    }

    public final void actionReleaseWakeLock(boolean z) {
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock == null && this.mWifiLock == null) {
            Log.d("TermuxService", "Ignoring releasing WakeLocks since none are already held");
            return;
        }
        if (wakeLock != null) {
            wakeLock.release();
            this.mWakeLock = null;
        }
        WifiManager.WifiLock wifiLock = this.mWifiLock;
        if (wifiLock != null) {
            wifiLock.release();
            this.mWifiLock = null;
        }
        if (z) {
            updateNotification();
        }
    }

    public final Notification buildNotification() {
        Resources resources = getResources();
        Intent intent = new Intent(this, (Class<?>) TermuxActivity.class);
        intent.setFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 67108864);
        int termuxSessionsSize = getTermuxSessionsSize();
        int size = this.mTermuxTasks.size();
        StringBuilder sb = new StringBuilder();
        sb.append(termuxSessionsSize);
        sb.append(" session");
        sb.append(termuxSessionsSize == 1 ? "" : "s");
        String string = sb.toString();
        if (size > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(", ");
            sb2.append(size);
            sb2.append(" task");
            sb2.append(size == 1 ? "" : "s");
            string = sb2.toString();
        }
        boolean z = this.mWakeLock != null;
        if (z) {
            string = string.concat(" (wake lock held)");
        }
        Intent action = new Intent(this, (Class<?>) TermuxService.class).setAction("com.termux.service.action.service_stop");
        Intent action2 = new Intent(this, (Class<?>) TermuxService.class).setAction(z ? "com.termux.service_wake_unlock" : "com.termux.service_wake_lock");
        return new Notification.Builder(this, z ? "com.termux.service.notification_channel_high" : "com.termux.service.notification_channel_low").setContentText(string).setContentIntent(activity).setShowWhen(false).setSmallIcon(R.drawable.ic_service_notification).setColor(-10453621).setOngoing(true).addAction(new Notification.Action.Builder(Icon.createWithResource("", android.R.drawable.ic_delete), resources.getString(R.string.notification_action_exit), PendingIntent.getService(this, 0, action, 67108864)).build()).addAction(new Notification.Action.Builder(Icon.createWithResource("", z ? android.R.drawable.ic_lock_idle_lock : android.R.drawable.ic_lock_lock), resources.getString(z ? R.string.notification_action_wake_unlock : R.string.notification_action_wake_lock), PendingIntent.getService(this, 0, action2, 67108864)).build()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TerminalSession createTermuxSession(File file, String[] strArr, String str, boolean z, String str2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((int) (0 == true ? 1 : 0), (Object) this);
        boolean z2 = file == null;
        if (!z && file == null) {
            File file2 = new File("/data/data/com.termux/files/usr/bin", "login");
            if (file2.isFile()) {
                if (!file2.canExecute() && !file2.setExecutable(true)) {
                    Log.e("termux", "Cannot set executable: " + file2.getAbsolutePath());
                }
                file = file2;
            } else {
                Log.e("termux", "bin/login not found");
            }
        }
        if (file == null) {
            file = new File("/system/bin/sh");
        }
        ViewPager.AnonymousClass4 anonymousClass4 = SAFAPI.setupShellCommandArguments(file, strArr, z2);
        String[] strArr2 = SAFAPI.setupEnvironment(z);
        if (str == null) {
            str = "/data/data/com.termux/files/home";
        }
        TerminalSession terminalSession = new TerminalSession((String) anonymousClass4.mTempRect, str, (String[]) anonymousClass4.this$0, strArr2, anonymousClass1);
        terminalSession.mSessionName = str2;
        this.mTerminalSessions.add(terminalSession);
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.mTerminalSessionClient;
        if (termuxTerminalSessionActivityClient != null) {
            termuxTerminalSessionActivityClient.termuxSessionListNotifyUpdated();
        }
        updateNotification();
        return terminalSession;
    }

    public final synchronized int getIndexOfSession(TerminalSession terminalSession) {
        if (terminalSession == null) {
            return -1;
        }
        for (int i = 0; i < this.mTerminalSessions.size(); i++) {
            if (((TerminalSession) this.mTerminalSessions.get(i)).equals(terminalSession)) {
                return i;
            }
        }
        return -1;
    }

    public final synchronized TerminalSession getTermuxSession(int i) {
        if (i >= 0) {
            if (i < this.mTerminalSessions.size()) {
                return (TerminalSession) this.mTerminalSessions.get(i);
            }
        }
        return null;
    }

    public final synchronized int getTermuxSessionsSize() {
        return this.mTerminalSessions.size();
    }

    public final synchronized void killAllTermuxExecutionCommands() {
        try {
            ArrayList arrayList = this.mTerminalSessions;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((TerminalSession) obj).finishIfRunning();
            }
            ArrayList arrayList2 = this.mTermuxTasks;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((TermuxAppShell) obj2).kill();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.v("TermuxService", "onBind");
        return this.mBinder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        new Thread(new TermuxAppShell$$ExternalSyntheticLambda0(new File("/data/data/com.termux/files/applib"), getApplicationInfo().nativeLibraryDir, this)).start();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        actionReleaseWakeLock(false);
        if (!this.mWantsToStop) {
            killAllTermuxExecutionCommands();
        }
        TermuxApiHandler termuxApiHandler = this.mTermuxApiHandler;
        if (termuxApiHandler.mServiceConnected) {
            termuxApiHandler.mTermuxService.unbindService(termuxApiHandler.mConnection);
            termuxApiHandler.mServiceConnected = false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:108:0x027f A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #1 {Exception -> 0x0071, blocks: (B:13:0x0059, B:17:0x0064, B:19:0x006c, B:22:0x0075, B:24:0x007d, B:25:0x0082, B:27:0x008a, B:28:0x00a2, B:30:0x00aa, B:31:0x00b4, B:33:0x00bc, B:34:0x00d8, B:36:0x00e0, B:37:0x00f4, B:39:0x00fc, B:41:0x0106, B:43:0x011b, B:44:0x011e, B:45:0x0123, B:47:0x012b, B:48:0x0130, B:50:0x0138, B:52:0x014c, B:53:0x0156, B:54:0x0160, B:56:0x0168, B:57:0x0179, B:59:0x0181, B:60:0x0186, B:62:0x018e, B:63:0x0193, B:65:0x019b, B:66:0x01a0, B:68:0x01a8, B:69:0x01b2, B:71:0x01ba, B:73:0x01c5, B:74:0x01d0, B:76:0x01d8, B:77:0x01e2, B:79:0x01ea, B:81:0x01f4, B:83:0x01fa, B:84:0x0203, B:85:0x0213, B:87:0x021b, B:88:0x0220, B:90:0x0228, B:91:0x022d, B:93:0x0235, B:94:0x023f, B:96:0x0247, B:97:0x024c, B:99:0x0254, B:100:0x0259, B:102:0x0261, B:104:0x026d, B:105:0x0272, B:107:0x027a, B:108:0x027f), top: B:170:0x0059 }] */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int onStartCommand(final android.content.Intent r11, int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.TermuxService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.v("TermuxService", "onUnbind");
        if (this.mTerminalSessionClient == null) {
            return false;
        }
        this.mTerminalSessionClient = null;
        return false;
    }

    public final synchronized void updateNotification() {
        try {
            if (this.mWakeLock == null && this.mTerminalSessions.isEmpty() && this.mTermuxTasks.isEmpty()) {
                Log.v("TermuxService", "Requesting to stop service");
                stopForeground(1);
                stopSelf(-1);
            } else {
                ((NotificationManager) getSystemService(NotificationManager.class)).notify(1337, buildNotification());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.termux.app.TermuxService$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 implements MenuItemHoverListener, MenuPresenter.Callback, MenuBuilder.Callback, OnApplyWindowInsetsListener, ContentInfoCompat.BuilderCompat, ContentInfoCompat.Compat, EmojiCompat.MetadataRepoLoader, EmojiProcessor$EmojiProcessCallback, ProfileInstaller$DiagnosticsCallback, AccessibilityViewCommand, TerminalSessionClient {
        public static AnonymousClass1 snackbarManager;
        public final /* synthetic */ int $r8$classId;
        public Object this$0;

        public AnonymousClass1(String str, String str2, ExtraKeysView.AnonymousClass1 anonymousClass1) throws JSONException {
            ExtraKeysView.AnonymousClass1 anonymousClass12;
            this.$r8$classId = 29;
            switch (str2) {
                case "arrows-all":
                    anonymousClass12 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.LOTS_OF_ARROWS_CHAR_DISPLAY;
                    break;
                case "arrows-only":
                    anonymousClass12 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.ARROWS_ONLY_CHAR_DISPLAY;
                    break;
                case "all":
                    anonymousClass12 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.FULL_ISO_CHAR_DISPLAY;
                    break;
                case "none":
                    anonymousClass12 = new ExtraKeysView.AnonymousClass1();
                    break;
                default:
                    anonymousClass12 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.DEFAULT_CHAR_DISPLAY;
                    break;
            }
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            Object[][] objArr = new Object[length][];
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                objArr[i] = new Object[jSONArray2.length()];
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    objArr[i][i2] = jSONArray2.get(i2);
                }
            }
            this.this$0 = new ExtraKeyButton[length][];
            for (int i3 = 0; i3 < length; i3++) {
                ((ExtraKeyButton[][]) this.this$0)[i3] = new ExtraKeyButton[objArr[i3].length];
                int i4 = 0;
                while (true) {
                    Object[] objArr2 = objArr[i3];
                    if (i4 < objArr2.length) {
                        JSONObject jSONObjectNormalizeKeyConfig = normalizeKeyConfig(objArr2[i4]);
                        ((ExtraKeyButton[][]) this.this$0)[i3][i4] = !jSONObjectNormalizeKeyConfig.has("popup") ? new ExtraKeyButton(jSONObjectNormalizeKeyConfig, null, anonymousClass12, anonymousClass1) : new ExtraKeyButton(jSONObjectNormalizeKeyConfig, new ExtraKeyButton(normalizeKeyConfig(jSONObjectNormalizeKeyConfig.get("popup")), null, anonymousClass12, anonymousClass1), anonymousClass12, anonymousClass1);
                        i4++;
                    }
                }
            }
        }

        public static JSONObject normalizeKeyConfig(Object obj) throws JSONException {
            if (obj instanceof String) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", obj);
                return jSONObject;
            }
            if (obj instanceof JSONObject) {
                return (JSONObject) obj;
            }
            throw new JSONException("An key in the extra-key matrix must be a string or an object");
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new AnonymousClass1(((ContentInfo.Builder) this.this$0).build()));
        }

        public File executable() {
            Intent intent = (Intent) this.this$0;
            String path = intent.getData() == null ? null : intent.getData().getPath();
            if (path == null) {
                return null;
            }
            return new File(path);
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public ClipData getClip() {
            return ((ContentInfo) this.this$0).getClip();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getFlags() {
            return ((ContentInfo) this.this$0).getFlags();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getSource() {
            return ((ContentInfo) this.this$0).getSource();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public ContentInfo getWrapped() {
            return (ContentInfo) this.this$0;
        }

        @Override // androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback
        public boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (!TextUtils.equals(charSequence.subSequence(i, i2), (String) this.this$0)) {
                return true;
            }
            typefaceEmojiRasterizer.mCache = (typefaceEmojiRasterizer.mCache & 3) | 4;
            return false;
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public void load(final Trace trace) {
            ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0("EmojiCompatInitializer");
            final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), concurrencyHelpers$$ExternalSyntheticLambda0);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new Runnable() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TermuxService.AnonymousClass1 anonymousClass1 = this.f$0;
                    final Trace trace2 = trace;
                    final ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                    try {
                        FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigCreate = Trace.create((Context) anonymousClass1.this$0);
                        if (fontRequestEmojiCompatConfigCreate == null) {
                            throw new RuntimeException("EmojiCompat font provider not available on this device.");
                        }
                        FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) fontRequestEmojiCompatConfigCreate.mMetadataLoader;
                        synchronized (fontRequestMetadataLoader.mLock) {
                            fontRequestMetadataLoader.mExecutor = threadPoolExecutor2;
                        }
                        fontRequestEmojiCompatConfigCreate.mMetadataLoader.load(new Trace() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1
                            @Override // androidx.tracing.Trace
                            public final void onFailed(Throwable th) {
                                ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor2;
                                try {
                                    trace2.onFailed(th);
                                } finally {
                                    threadPoolExecutor3.shutdown();
                                }
                            }

                            @Override // androidx.tracing.Trace
                            public final void onLoaded(MetadataRepo metadataRepo) {
                                ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor2;
                                try {
                                    trace2.onLoaded(metadataRepo);
                                } finally {
                                    threadPoolExecutor3.shutdown();
                                }
                            }
                        });
                    } catch (Throwable th) {
                        trace2.onFailed(th);
                        threadPoolExecutor2.shutdown();
                    }
                }
            });
        }

        public void noteStateNotSaved() {
            ((FragmentActivity$HostCallbacks) this.this$0).mFragmentManager.noteStateNotSaved();
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            switch (this.$r8$classId) {
                case 7:
                    WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.this$0;
                    if (!Objects.equals(coordinatorLayout.mLastInsets, windowInsetsCompat)) {
                        coordinatorLayout.mLastInsets = windowInsetsCompat;
                        boolean z = windowInsetsCompat.getSystemWindowInsetTop() > 0;
                        coordinatorLayout.mDrawStatusBarBackground = z;
                        coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
                        if (!impl.isConsumed()) {
                            int childCount = coordinatorLayout.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = coordinatorLayout.getChildAt(i);
                                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                if (!childAt.getFitsSystemWindows() || ((CoordinatorLayout.LayoutParams) childAt.getLayoutParams()).mBehavior == null || !impl.isConsumed()) {
                                }
                            }
                        }
                        coordinatorLayout.requestLayout();
                    }
                    break;
                default:
                    BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) this.this$0;
                    BottomSheetDialog.EdgeToEdgeCallback edgeToEdgeCallback = bottomSheetDialog.edgeToEdgeCallback;
                    if (edgeToEdgeCallback != null) {
                        bottomSheetDialog.behavior.callbacks.remove(edgeToEdgeCallback);
                    }
                    BottomSheetDialog.EdgeToEdgeCallback edgeToEdgeCallback2 = new BottomSheetDialog.EdgeToEdgeCallback(bottomSheetDialog.bottomSheet, windowInsetsCompat);
                    bottomSheetDialog.edgeToEdgeCallback = edgeToEdgeCallback2;
                    edgeToEdgeCallback2.setWindow(bottomSheetDialog.getWindow());
                    BottomSheetBehavior bottomSheetBehavior = bottomSheetDialog.behavior;
                    BottomSheetDialog.EdgeToEdgeCallback edgeToEdgeCallback3 = bottomSheetDialog.edgeToEdgeCallback;
                    ArrayList arrayList = bottomSheetBehavior.callbacks;
                    if (!arrayList.contains(edgeToEdgeCallback3)) {
                        arrayList.add(edgeToEdgeCallback3);
                    }
                    break;
            }
            return windowInsetsCompat;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
            if (menuBuilder instanceof SubMenuBuilder) {
                ((SubMenuBuilder) menuBuilder).mParentMenu.getRootMenu().close(false);
            }
            MenuPresenter.Callback callback = ((ActionMenuPresenter) this.this$0).mCallback;
            if (callback != null) {
                callback.onCloseMenu(menuBuilder, z);
            }
        }

        @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
        public void onDiagnosticReceived() {
            Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        public void onItemHoverEnter(final MenuBuilder menuBuilder, final MenuItemImpl menuItemImpl) {
            CascadingMenuPopup cascadingMenuPopup = (CascadingMenuPopup) this.this$0;
            Handler handler = cascadingMenuPopup.mSubMenuHoverHandler;
            handler.removeCallbacksAndMessages(null);
            ArrayList arrayList = cascadingMenuPopup.mShowingMenus;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (menuBuilder == ((CascadingMenuPopup.CascadingMenuInfo) arrayList.get(i)).menu) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            final CascadingMenuPopup.CascadingMenuInfo cascadingMenuInfo = i2 < arrayList.size() ? (CascadingMenuPopup.CascadingMenuInfo) arrayList.get(i2) : null;
            handler.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup$3$1
                @Override // java.lang.Runnable
                public final void run() {
                    CascadingMenuPopup cascadingMenuPopup2 = (CascadingMenuPopup) this.this$1.this$0;
                    CascadingMenuPopup.CascadingMenuInfo cascadingMenuInfo2 = cascadingMenuInfo;
                    if (cascadingMenuInfo2 != null) {
                        cascadingMenuPopup2.mShouldCloseImmediately = true;
                        cascadingMenuInfo2.menu.close(false);
                        cascadingMenuPopup2.mShouldCloseImmediately = false;
                    }
                    MenuItemImpl menuItemImpl2 = menuItemImpl;
                    if (menuItemImpl2.isEnabled() && menuItemImpl2.hasSubMenu()) {
                        menuBuilder.performItemAction(menuItemImpl2, null, 4);
                    }
                }
            }, menuBuilder, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        public void onItemHoverExit(MenuBuilder menuBuilder, MenuItem menuItem) {
            ((CascadingMenuPopup) this.this$0).mSubMenuHoverHandler.removeCallbacksAndMessages(menuBuilder);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            ActionMenuView.OnMenuItemClickListener onMenuItemClickListener = ((ActionMenuView) this.this$0).mOnMenuItemClickListener;
            if (onMenuItemClickListener == null) {
                return false;
            }
            Iterator it = ((CopyOnWriteArrayList) Toolbar.this.mMenuHostHelper.mMenuProviders).iterator();
            while (it.hasNext()) {
                if (((FragmentManager$2) it.next()).this$0.dispatchOptionsItemSelected()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void onMenuModeChange(MenuBuilder menuBuilder) {
            Toolbar.AnonymousClass1 anonymousClass1 = ((ActionMenuView) this.this$0).mMenuBuilderCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.onMenuModeChange(menuBuilder);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean onOpenSubMenu(MenuBuilder menuBuilder) {
            ActionMenuPresenter actionMenuPresenter = (ActionMenuPresenter) this.this$0;
            if (menuBuilder == actionMenuPresenter.mMenu) {
                return false;
            }
            ((SubMenuBuilder) menuBuilder).mItem.getClass();
            MenuPresenter.Callback callback = actionMenuPresenter.mCallback;
            if (callback != null) {
                return callback.onOpenSubMenu(menuBuilder);
            }
            return false;
        }

        @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
        public void onResultReceived(int i, Object obj) {
            String str;
            switch (i) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i == 6 || i == 7 || i == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            } else {
                Log.d("ProfileInstaller", str);
            }
            ((ProfileInstallReceiver) this.this$0).setResultCode(i);
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean perform(View view) {
            SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.this$0;
            if (!swipeDismissBehavior.canSwipeDismissView()) {
                return false;
            }
            boolean z = view.getLayoutDirection() == 1;
            int i = swipeDismissBehavior.swipeDirection;
            int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            view.offsetLeftAndRight(width);
            view.setAlpha(0.0f);
            return true;
        }

        public void reloadProperties(TermuxActivity termuxActivity) {
            Properties properties = (Properties) this.this$0;
            properties.clear();
            try {
                String[] strArr = {".termux/termux.properties", ".config/termux/termux.properties"};
                for (int i = 0; i < 2; i++) {
                    File file = new File("/data/data/com.termux/files/home/" + strArr[i]);
                    if (file.isFile()) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            try {
                                properties.load(fileInputStream);
                            } catch (Exception e) {
                                Log.e("termux", "Error reading termux properties", e);
                                termuxActivity.showTransientMessage("Cannot read termux.properties - check syntax", true);
                            }
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                }
            } catch (IOException e2) {
                Log.e("termux", "Failed to reload properties", e2);
            }
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setExtras(Bundle bundle) {
            ((ContentInfo.Builder) this.this$0).setExtras(bundle);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setFlags(int i) {
            ((ContentInfo.Builder) this.this$0).setFlags(i);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setLinkUri(Uri uri) {
            ((ContentInfo.Builder) this.this$0).setLinkUri(uri);
        }

        public String toString() {
            switch (this.$r8$classId) {
                case 10:
                    return "ContentInfoCompat{" + ((ContentInfo) this.this$0) + "}";
                default:
                    return super.toString();
            }
        }

        @Override // androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback
        public Object getResult() {
            return this;
        }

        @Override // com.termux.terminal.TerminalSessionClient
        public void onTerminalCursorStateChange() {
        }

        public AnonymousClass1(int i) {
            this.$r8$classId = i;
            switch (i) {
                case 8:
                    break;
                case 26:
                    this.this$0 = new Object();
                    new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.SnackbarManager$1
                        @Override // android.os.Handler.Callback
                        public final boolean handleMessage(Message message) {
                            if (message.what != 0) {
                                return false;
                            }
                            TermuxService.AnonymousClass1 anonymousClass1 = this.this$0;
                            if (message.obj != null) {
                                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                                return false;
                            }
                            synchronized (anonymousClass1.this$0) {
                                throw null;
                            }
                        }
                    });
                    break;
                case 28:
                    this.this$0 = new Properties();
                    break;
                default:
                    this.this$0 = new LinkedHashMap(0, 0.75f, true);
                    break;
            }
        }

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        public AnonymousClass1(final TextView textView) {
            this.$r8$classId = 20;
            this.this$0 = new Trace(textView) { // from class: androidx.emoji2.viewsintegration.EmojiTextViewHelper$SkippingHelper19
                public final EmojiTextViewHelper$HelperInternal19 mHelperDelegate;

                {
                    this.mHelperDelegate = new EmojiTextViewHelper$HelperInternal19(textView);
                }

                @Override // androidx.tracing.Trace
                public final InputFilter[] getFilters(InputFilter[] inputFilterArr) {
                    return !(EmojiCompat.sInstance != null) ? inputFilterArr : this.mHelperDelegate.getFilters(inputFilterArr);
                }

                @Override // androidx.tracing.Trace
                public final void setAllCaps(boolean z) {
                    if (EmojiCompat.sInstance != null) {
                        this.mHelperDelegate.setAllCaps(z);
                    }
                }

                @Override // androidx.tracing.Trace
                public final void setEnabled(boolean z) {
                    boolean z2 = EmojiCompat.sInstance != null;
                    EmojiTextViewHelper$HelperInternal19 emojiTextViewHelper$HelperInternal19 = this.mHelperDelegate;
                    if (z2) {
                        emojiTextViewHelper$HelperInternal19.setEnabled(z);
                    } else {
                        emojiTextViewHelper$HelperInternal19.mEnabled = z;
                    }
                }
            };
        }

        public AnonymousClass1(EditText editText) {
            this.$r8$classId = 19;
            this.this$0 = new ViewPager.AnonymousClass4(editText);
        }

        public AnonymousClass1(Context context) {
            this.$r8$classId = 17;
            this.this$0 = context.getApplicationContext();
        }

        public AnonymousClass1(ContentInfo contentInfo) {
            this.$r8$classId = 10;
            contentInfo.getClass();
            this.this$0 = TermuxFullscreen$$ExternalSyntheticApiModelOutline0.m((Object) contentInfo);
        }

        public AnonymousClass1(ClipData clipData, int i) {
            this.$r8$classId = 9;
            this.this$0 = TermuxFullscreen$$ExternalSyntheticApiModelOutline0.m(clipData, i);
        }
    }
}
