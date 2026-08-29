package com.termux.app;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.Vibrator;
import android.util.Log;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.appcompat.widget.TintInfo;
import androidx.collection.internal.Lock;
import androidx.core.app.NavUtils;
import androidx.core.view.WindowInsetsControllerCompat$Impl35;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.viewpager.widget.ViewPager;
import com.termux.R;
import com.termux.app.TermuxService;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.api.SAFAPI;
import com.termux.app.extrakeys.ExtraKeyButton;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.app.extrakeys.TerminalToolbarViewPager$OnPageChangeListener;
import com.termux.app.extrakeys.TerminalToolbarViewPager$PageAdapter;
import com.termux.app.extrakeys.TermuxTerminalExtraKeys;
import com.termux.terminal.TerminalBuffer;
import com.termux.terminal.TerminalEmulator;
import com.termux.terminal.TerminalSession;
import com.termux.view.TerminalView;
import com.termux.view.TextSelectionCursorController;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxActivity extends AppCompatActivity implements ServiceConnection {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ExtraKeysView mExtraKeysView;
    public boolean mIsVisible;
    public Toast mLastToast;
    public TermuxPreferences mPreferences;
    public final TermuxService.AnonymousClass1 mProperties;
    public float mTerminalToolbarDefaultHeight;
    public TerminalView mTerminalView;
    public final AnonymousClass1 mTermuxActivityBroadcastReceiver;
    public TermuxService mTermuxService;
    public TermuxSessionsListViewController mTermuxSessionListViewController;
    public TermuxTerminalExtraKeys mTermuxTerminalExtraKeys;
    public final TermuxTerminalSessionActivityClient mTermuxTerminalSessionActivityClient;
    public TintInfo mTermuxTerminalViewClient;

    /* JADX INFO: renamed from: com.termux.app.TermuxActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends BroadcastReceiver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    TermuxActivity termuxActivity = (TermuxActivity) obj;
                    if (termuxActivity.mIsVisible && "com.termux.app.reload_style".equals(intent.getAction())) {
                        if (!"storage".equals(intent.getStringExtra("com.termux.app.reload_style"))) {
                            termuxActivity.mProperties.reloadProperties(termuxActivity);
                            if (termuxActivity.mExtraKeysView != null) {
                                termuxActivity.mTermuxTerminalExtraKeys.loadExtraKeysFromProperties();
                                termuxActivity.mExtraKeysView.reload(termuxActivity.mTermuxTerminalExtraKeys.mExtraKeysInfo);
                            }
                            termuxActivity.setTerminalToolbarHeight();
                            termuxActivity.mTermuxTerminalSessionActivityClient.onReloadActivityStyling();
                        } else {
                            Log.i("termux", "Setting up storage symlinks.");
                            if (!Environment.isExternalStorageManager()) {
                                termuxActivity.startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
                            }
                            new Thread(new TermuxInstaller$$ExternalSyntheticLambda2(termuxActivity, 0)).start();
                        }
                        break;
                    }
                    break;
                default:
                    ((BaseMenuWrapper) obj).onChange();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.termux.app.TermuxActivity$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass3 implements DrawerLayout.DrawerListener {
        public AnonymousClass3() {
        }
    }

    public TermuxActivity() {
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = new TermuxTerminalSessionActivityClient();
        termuxTerminalSessionActivityClient.mActivity = this;
        this.mTermuxTerminalSessionActivityClient = termuxTerminalSessionActivityClient;
        this.mTermuxActivityBroadcastReceiver = new AnonymousClass1(0, this);
        this.mProperties = new TermuxService.AnonymousClass1(28);
    }

    public static TermuxService.AnonymousClass1 executableFromIntent(Intent intent) {
        if (intent != null && intent.getComponent() != null && "com.termux.app.TermuxActivityInternal".equals(intent.getComponent().getClassName()) && "android.intent.action.RUN".equals(intent.getAction())) {
            return new TermuxService.AnonymousClass1(27, intent);
        }
        return null;
    }

    public final void applyFullscreenSetting(boolean z) {
        View viewFindViewById = findViewById(R.id.activity_termux_root_relative_layout);
        Window window = getWindow();
        Lock lock = new Lock(viewFindViewById);
        ViewPager.AnonymousClass4 windowInsetsControllerCompat$Impl35 = Build.VERSION.SDK_INT >= 35 ? new WindowInsetsControllerCompat$Impl35(window, lock) : new ViewPager.AnonymousClass4(window, lock);
        WindowInsetsController windowInsetsController = (WindowInsetsController) windowInsetsControllerCompat$Impl35.mTempRect;
        if (!z) {
            viewFindViewById.setFitsSystemWindows(true);
            getWindow().clearFlags(512);
            windowInsetsController.show(519);
        } else {
            ((InputMethodManager) getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(viewFindViewById.getWindowToken(), 0);
            getWindow().setFlags(512, 512);
            viewFindViewById.setFitsSystemWindows(false);
            windowInsetsController.hide(519);
            windowInsetsControllerCompat$Impl35.setSystemBarsBehavior();
        }
    }

    public final TerminalSession getCurrentSession() {
        TerminalView terminalView = this.mTerminalView;
        if (terminalView == null) {
            return null;
        }
        return terminalView.getCurrentSession();
    }

    public final DrawerLayout getDrawer() {
        return (DrawerLayout) findViewById(R.id.drawer_layout);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Log.i("termux", "onActivityResult(request=" + i + ", result=" + i2 + ")");
        if (i2 != -1) {
            Log.e("termux", "Failed activity result - request=" + i + ", result=" + i2);
            return;
        }
        if (i == 1) {
            try {
                ClipData clipData = intent.getClipData();
                if (clipData == null || clipData.getItemCount() != 1) {
                    return;
                }
                Uri uri = clipData.getItemAt(0).getUri();
                InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8196];
                    if (inputStreamOpenInputStream != null) {
                        while (true) {
                            int i3 = inputStreamOpenInputStream.read(bArr);
                            if (i3 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i3);
                            }
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    File file = new File(uri.getPath().startsWith("/colors/") ? "/data/data/com.termux/files/home/.termux/colors.properties" : "/data/data/com.termux/files/home/.termux/font.ttf");
                    File parentFile = file.getParentFile();
                    if (parentFile == null || !(parentFile.isDirectory() || parentFile.mkdirs())) {
                        showTransientMessage("Cannot create ~/.termux/ directory - check permissions in $HOME", true);
                        if (inputStreamOpenInputStream == null) {
                            return;
                        }
                    } else {
                        if (byteArray.length != 0) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(byteArray);
                                fileOutputStream.close();
                            } finally {
                            }
                        } else if (!file.delete()) {
                            Log.e("termux", "Unable to delete file: " + file.getAbsolutePath());
                        }
                        this.mTermuxTerminalSessionActivityClient.onReloadActivityStyling();
                        if (inputStreamOpenInputStream == null) {
                            return;
                        }
                    }
                    inputStreamOpenInputStream.close();
                } finally {
                }
            } catch (IOException e) {
                Log.e("termux", "Error updating files", e);
                showTransientMessage("Error updating files - check file permissions in $HOME", true);
            }
        }
    }

    @Override // android.app.Activity
    public final boolean onContextItemSelected(MenuItem menuItem) {
        TerminalEmulator terminalEmulator;
        TerminalBuffer terminalBuffer;
        TerminalSession currentSession = getCurrentSession();
        int i = 0;
        switch (menuItem.getItemId()) {
            case 0:
                this.mTermuxTerminalViewClient.showUrlSelection();
                return true;
            case 1:
                TermuxActivity termuxActivity = (TermuxActivity) this.mTermuxTerminalViewClient.mTintList;
                TerminalSession currentSession2 = termuxActivity.getCurrentSession();
                if (currentSession2 != null && (terminalEmulator = currentSession2.mEmulator) != null && (terminalBuffer = terminalEmulator.mScreen) != null) {
                    SAFAPI.shareText(termuxActivity, termuxActivity.getString(R.string.title_share_transcript), terminalBuffer.getSelectedText(0, -terminalBuffer.mActiveTranscriptRows, terminalBuffer.mColumns, terminalBuffer.mScreenRows, false, false).trim().trim(), termuxActivity.getString(R.string.title_share_transcript_with));
                    return true;
                }
                return true;
            case 2:
                TermuxActivity termuxActivity2 = (TermuxActivity) this.mTermuxTerminalViewClient.mTintList;
                String storedSelectedText = termuxActivity2.mTerminalView.getStoredSelectedText();
                if (storedSelectedText != null && !storedSelectedText.isEmpty()) {
                    SAFAPI.shareText(termuxActivity2, termuxActivity2.getString(R.string.title_share_selected_text), storedSelectedText, termuxActivity2.getString(R.string.title_share_selected_text_with));
                    return true;
                }
                return true;
            case 3:
                TerminalView terminalView = this.mTerminalView;
                AutofillManager autofillManager = (AutofillManager) terminalView.getContext().getSystemService(AutofillManager.class);
                if (autofillManager != null && autofillManager.isEnabled()) {
                    terminalView.mAutoFillHint = "username";
                    autofillManager.requestAutofill(terminalView);
                    return true;
                }
                return true;
            case 4:
                TerminalView terminalView2 = this.mTerminalView;
                AutofillManager autofillManager2 = (AutofillManager) terminalView2.getContext().getSystemService(AutofillManager.class);
                if (autofillManager2 != null && autofillManager2.isEnabled()) {
                    terminalView2.mAutoFillHint = "password";
                    autofillManager2.requestAutofill(terminalView2);
                    return true;
                }
                return true;
            case 5:
                if (currentSession != null) {
                    currentSession.mEmulator.reset();
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = ((TermuxService) currentSession.mClient.this$0).mTerminalSessionClient;
                    if (termuxTerminalSessionActivityClient != null) {
                        termuxTerminalSessionActivityClient.onTextChanged(currentSession);
                    }
                    showTransientMessage(getResources().getString(R.string.msg_terminal_reset), true);
                    return true;
                }
                return true;
            case 6:
                if (currentSession != null) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setIcon(android.R.drawable.ic_dialog_alert);
                    builder.setMessage(R.string.title_confirm_kill_process);
                    builder.setPositiveButton(android.R.string.ok, new TermuxActivity$$ExternalSyntheticLambda2(i, currentSession));
                    builder.setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null);
                    builder.show();
                    return true;
                }
                return true;
            case 7:
                try {
                    startActivityForResult(new Intent().setClassName("com.termux.styling", "com.termux.styling.TermuxStyleActivity"), 1);
                    return true;
                } catch (ActivityNotFoundException | IllegalArgumentException | SecurityException e) {
                    Log.i("termux", "Error starting Termux:Style - app needs to be installed", e);
                    new AlertDialog.Builder(this).setMessage(getString(R.string.error_styling_not_installed)).setPositiveButton(R.string.action_styling_install, new TermuxActivity$$ExternalSyntheticLambda1(this, 0)).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
                    return true;
                }
            case 8:
                boolean z = !this.mTerminalView.getKeepScreenOn();
                this.mTerminalView.setKeepScreenOn(z);
                this.mPreferences.prefs.edit().putBoolean("screen_on", z).apply();
                return true;
            case 9:
                this.mPreferences.prefs.edit().putBoolean("fullscreen", !r14.isFullscreen()).apply();
                applyFullscreenSetting(this.mPreferences.isFullscreen());
                return true;
            default:
                return super.onContextItemSelected(menuItem);
        }
    }

    @Override // android.app.Activity
    public final void onContextMenuClosed(Menu menu) {
        super.onContextMenuClosed(menu);
        TextSelectionCursorController textSelectionCursorController = this.mTerminalView.mTextSelectionCursorController;
        if (textSelectionCursorController != null) {
            textSelectionCursorController.mStoredSelectedText = null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mProperties.reloadProperties(this);
        this.mPreferences = new TermuxPreferences(this);
        setContentView(R.layout.activity_termux);
        TintInfo tintInfo = new TintInfo();
        tintInfo.mTintList = this;
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.mTermuxTerminalSessionActivityClient;
        tintInfo.mTintMode = termuxTerminalSessionActivityClient;
        this.mTermuxTerminalViewClient = tintInfo;
        TerminalView terminalView = (TerminalView) findViewById(R.id.terminal_view);
        this.mTerminalView = terminalView;
        terminalView.setTerminalViewClient(this.mTermuxTerminalViewClient);
        TerminalView terminalView2 = this.mTerminalView;
        TermuxPreferences termuxPreferences = this.mPreferences;
        terminalView2.setTextSize(termuxPreferences.prefs.getInt(termuxPreferences.fontSizePrefName(), termuxPreferences.defaultFontSize));
        termuxTerminalSessionActivityClient.onReloadActivityStyling();
        termuxTerminalSessionActivityClient.mBellHandler = new TermuxTerminalSessionActivityClient.BellHandler((Vibrator) ((TermuxActivity) termuxTerminalSessionActivityClient.mActivity).getSystemService(Vibrator.class));
        this.mTermuxTerminalExtraKeys = new TermuxTerminalExtraKeys(this, this.mTermuxTerminalViewClient, termuxTerminalSessionActivityClient);
        ViewPager viewPager = (ViewPager) findViewById(R.id.terminal_toolbar_view_pager);
        final int i = 1;
        final int i2 = 0;
        if (this.mPreferences.prefs.getBoolean("show_toolbar", true)) {
            viewPager.setVisibility(0);
        }
        this.mTerminalToolbarDefaultHeight = viewPager.getLayoutParams().height;
        setTerminalToolbarHeight();
        viewPager.setAdapter(new TerminalToolbarViewPager$PageAdapter(this, bundle == null ? null : bundle.getString("terminal_toolbar_text_input")));
        TerminalToolbarViewPager$OnPageChangeListener terminalToolbarViewPager$OnPageChangeListener = new TerminalToolbarViewPager$OnPageChangeListener(this, viewPager);
        if (viewPager.mOnPageChangeListeners == null) {
            viewPager.mOnPageChangeListeners = new ArrayList();
        }
        viewPager.mOnPageChangeListeners.add(terminalToolbarViewPager$OnPageChangeListener);
        View viewFindViewById = findViewById(R.id.new_session_button);
        viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ TermuxActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                TermuxActivity termuxActivity = this.f$0;
                switch (i3) {
                    case 0:
                        termuxActivity.mTermuxTerminalSessionActivityClient.addNewSession(false, null, null, null);
                        break;
                    default:
                        termuxActivity.mTermuxTerminalViewClient.onToggleSoftKeyboardRequest();
                        termuxActivity.getDrawer().closeDrawers(false);
                        break;
                }
            }
        });
        viewFindViewById.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda4
            public final /* synthetic */ TermuxActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final int i3 = 1;
                switch (i2) {
                    case 0:
                        int i4 = TermuxActivity.$r8$clinit;
                        final int i5 = 0;
                        final TermuxActivity termuxActivity = this.f$0;
                        SAFAPI.textInput(termuxActivity, R.string.title_create_named_session, R.string.hint_session_name, null, R.string.action_create_named_session_confirm, new TermuxMessageDialogUtils$TextSetListener() { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda8
                            @Override // com.termux.app.TermuxMessageDialogUtils$TextSetListener
                            public final void onTextSet(String str) {
                                int i6 = i5;
                                TermuxActivity termuxActivity2 = termuxActivity;
                                switch (i6) {
                                    case 0:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(false, str, null, null);
                                        break;
                                    default:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(true, str, null, null);
                                        break;
                                }
                            }
                        }, R.string.action_new_session_failsafe, new TermuxMessageDialogUtils$TextSetListener() { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda8
                            @Override // com.termux.app.TermuxMessageDialogUtils$TextSetListener
                            public final void onTextSet(String str) {
                                int i6 = i3;
                                TermuxActivity termuxActivity2 = termuxActivity;
                                switch (i6) {
                                    case 0:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(false, str, null, null);
                                        break;
                                    default:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(true, str, null, null);
                                        break;
                                }
                            }
                        }, -1, null, null);
                        break;
                    default:
                        int i6 = TermuxActivity.$r8$clinit;
                        this.f$0.toggleTerminalToolbar();
                        break;
                }
                return true;
            }
        });
        View viewFindViewById2 = findViewById(R.id.toggle_keyboard_button);
        viewFindViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda3
            public final /* synthetic */ TermuxActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                TermuxActivity termuxActivity = this.f$0;
                switch (i3) {
                    case 0:
                        termuxActivity.mTermuxTerminalSessionActivityClient.addNewSession(false, null, null, null);
                        break;
                    default:
                        termuxActivity.mTermuxTerminalViewClient.onToggleSoftKeyboardRequest();
                        termuxActivity.getDrawer().closeDrawers(false);
                        break;
                }
            }
        });
        viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda4
            public final /* synthetic */ TermuxActivity f$0;

            {
                this.f$0 = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final int i3 = 1;
                switch (i) {
                    case 0:
                        int i4 = TermuxActivity.$r8$clinit;
                        final int i5 = 0;
                        final TermuxActivity termuxActivity = this.f$0;
                        SAFAPI.textInput(termuxActivity, R.string.title_create_named_session, R.string.hint_session_name, null, R.string.action_create_named_session_confirm, new TermuxMessageDialogUtils$TextSetListener() { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda8
                            @Override // com.termux.app.TermuxMessageDialogUtils$TextSetListener
                            public final void onTextSet(String str) {
                                int i6 = i5;
                                TermuxActivity termuxActivity2 = termuxActivity;
                                switch (i6) {
                                    case 0:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(false, str, null, null);
                                        break;
                                    default:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(true, str, null, null);
                                        break;
                                }
                            }
                        }, R.string.action_new_session_failsafe, new TermuxMessageDialogUtils$TextSetListener() { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda8
                            @Override // com.termux.app.TermuxMessageDialogUtils$TextSetListener
                            public final void onTextSet(String str) {
                                int i6 = i3;
                                TermuxActivity termuxActivity2 = termuxActivity;
                                switch (i6) {
                                    case 0:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(false, str, null, null);
                                        break;
                                    default:
                                        termuxActivity2.mTermuxTerminalSessionActivityClient.addNewSession(true, str, null, null);
                                        break;
                                }
                            }
                        }, -1, null, null);
                        break;
                    default:
                        int i6 = TermuxActivity.$r8$clinit;
                        this.f$0.toggleTerminalToolbar();
                        break;
                }
                return true;
            }
        });
        registerForContextMenu(this.mTerminalView);
        Intent intent = new Intent(this, (Class<?>) TermuxService.class);
        startForegroundService(intent);
        if (!bindService(intent, this, 0)) {
            throw new RuntimeException("bindService() failed");
        }
        getOnBackPressedDispatcher().addCallback(this, new AnonymousClass2(this));
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.termux.app.TermuxActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                int i3 = TermuxActivity.$r8$clinit;
                TermuxActivity termuxActivity = this.f$0;
                ViewPager viewPager2 = (ViewPager) termuxActivity.findViewById(R.id.terminal_toolbar_view_pager);
                if (!windowInsets.isVisible(WindowInsets.Type.ime())) {
                    viewPager2.setVisibility(8);
                } else if (termuxActivity.mPreferences.prefs.getBoolean("show_toolbar", true)) {
                    viewPager2.setVisibility(0);
                }
                boolean z = TermuxFullscreen.CORNERS_API;
                View viewFindViewById3 = termuxActivity.findViewById(R.id.activity_termux_root_relative_layout);
                if (!termuxActivity.mPreferences.isFullscreen()) {
                    viewFindViewById3.setPadding(0, 0, 0, 0);
                    return windowInsets;
                }
                int iCornerRadius = TermuxFullscreen.cornerRadius(windowInsets, 0);
                int iCornerRadius2 = TermuxFullscreen.cornerRadius(windowInsets, 1);
                int iCornerRadius3 = TermuxFullscreen.cornerRadius(windowInsets, 2);
                int iCornerRadius4 = TermuxFullscreen.cornerRadius(windowInsets, 3);
                Rect bounds = ((WindowManager) termuxActivity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
                int[] iArr = {0, 0};
                viewFindViewById3.getLocationInWindow(iArr);
                int i4 = iArr[1] - bounds.top;
                int iMax = Math.max(0, bounds.bottom - viewFindViewById3.getBottom());
                viewFindViewById3.setPadding(0, Math.max(Math.max(iCornerRadius, iCornerRadius2) - i4, 0), 0, Math.max(windowInsets.getInsets(WindowInsets.Type.ime()).bottom, Math.max(Math.max(iCornerRadius4, iCornerRadius3) - iMax, 0)));
                return windowInsets;
            }
        });
        DrawerLayout drawer = getDrawer();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        if (drawer.mListeners == null) {
            drawer.mListeners = new ArrayList();
        }
        drawer.mListeners.add(anonymousClass3);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        TerminalSession currentSession = getCurrentSession();
        if (currentSession == null) {
            return;
        }
        AutofillManager autofillManager = (AutofillManager) getSystemService(AutofillManager.class);
        boolean z = autofillManager != null && autofillManager.isEnabled();
        contextMenu.add(0, 0, 0, R.string.action_select_url);
        contextMenu.add(0, 1, 0, R.string.action_share_transcript);
        if (this.mTerminalView.getStoredSelectedText() != null) {
            contextMenu.add(0, 2, 0, R.string.action_share_selected_text);
        }
        if (z) {
            contextMenu.add(0, 3, 0, R.string.action_autofill_username);
            contextMenu.add(0, 4, 0, R.string.action_autofill_password);
        }
        contextMenu.add(0, 5, 0, R.string.action_reset_terminal);
        contextMenu.add(0, 6, 0, getResources().getString(R.string.action_kill_process, Integer.valueOf(getCurrentSession().mShellPid))).setEnabled(currentSession.isRunning());
        contextMenu.add(0, 7, 0, R.string.action_style_terminal);
        contextMenu.add(0, 8, 0, R.string.action_toggle_keep_screen_on).setCheckable(true).setChecked(this.mTerminalView.getKeepScreenOn());
        contextMenu.add(0, 9, 0, R.string.action_fullscreen).setCheckable(true).setChecked(this.mPreferences.isFullscreen());
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        this.mTerminalView.showContextMenu();
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        TermuxService termuxService = this.mTermuxService;
        if (termuxService != null) {
            termuxService.mTerminalSessionClient = null;
            this.mTermuxService = null;
        }
        try {
            unbindService(this);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.mTermuxService != null) {
            TermuxService.AnonymousClass1 anonymousClass1ExecutableFromIntent = executableFromIntent(intent);
            if (this.mTermuxService == null || anonymousClass1ExecutableFromIntent == null) {
                return;
            }
            File fileExecutable = anonymousClass1ExecutableFromIntent.executable();
            this.mTermuxTerminalSessionActivityClient.addNewSession(false, fileExecutable == null ? null : fileExecutable.getName(), anonymousClass1ExecutableFromIntent.executable(), (Intent) anonymousClass1ExecutableFromIntent.this$0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.mTermuxTerminalSessionActivityClient.loadBellSoundPool();
        if (!this.mPreferences.isFullscreen()) {
            this.mTerminalView.requestFocus();
        }
        applyFullscreenSetting(this.mPreferences.isFullscreen());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        EditText editText = (EditText) findViewById(R.id.terminal_toolbar_text_input);
        if (editText != null) {
            String string = editText.getText().toString();
            if (!string.isEmpty()) {
                bundle.putString("terminal_toolbar_text_input", string);
            }
        }
        bundle.putBoolean("activity_recreated", true);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ArrayList arrayList;
        String name;
        boolean zIsEmpty;
        TermuxActivity termuxActivity;
        this.mTermuxService = ((TermuxService.LocalBinder) iBinder).service;
        ListView listView = (ListView) findViewById(R.id.terminal_sessions_list);
        TermuxService termuxService = this.mTermuxService;
        synchronized (termuxService) {
            arrayList = termuxService.mTerminalSessions;
        }
        TermuxSessionsListViewController termuxSessionsListViewController = new TermuxSessionsListViewController(this, arrayList);
        this.mTermuxSessionListViewController = termuxSessionsListViewController;
        listView.setAdapter((ListAdapter) termuxSessionsListViewController);
        listView.setOnItemClickListener(this.mTermuxSessionListViewController);
        listView.setOnItemLongClickListener(this.mTermuxSessionListViewController);
        Intent intent = getIntent();
        setIntent(null);
        TermuxService.AnonymousClass1 anonymousClass1ExecutableFromIntent = executableFromIntent(intent);
        if (anonymousClass1ExecutableFromIntent == null) {
            name = null;
        } else {
            File fileExecutable = anonymousClass1ExecutableFromIntent.executable();
            name = fileExecutable == null ? null : fileExecutable.getName();
        }
        File fileExecutable2 = anonymousClass1ExecutableFromIntent == null ? null : anonymousClass1ExecutableFromIntent.executable();
        Intent intent2 = anonymousClass1ExecutableFromIntent != null ? (Intent) anonymousClass1ExecutableFromIntent.this$0 : null;
        boolean booleanExtra = intent.getBooleanExtra("com.termux.app.failsafe_session", false);
        TermuxService termuxService2 = this.mTermuxService;
        synchronized (termuxService2) {
            zIsEmpty = termuxService2.mTerminalSessions.isEmpty();
        }
        if (zIsEmpty) {
            termuxActivity = this;
            TermuxInstaller.setupBootstrapIfNeeded(termuxActivity, new TermuxActivity$$ExternalSyntheticLambda0(termuxActivity, booleanExtra, name, fileExecutable2, intent2));
        } else {
            termuxActivity = this;
            boolean zEquals = "android.intent.action.RUN".equals(intent.getAction());
            TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = termuxActivity.mTermuxTerminalSessionActivityClient;
            if (zEquals) {
                termuxTerminalSessionActivityClient.addNewSession(booleanExtra, name, fileExecutable2, intent2);
            } else {
                termuxTerminalSessionActivityClient.setCurrentSession(termuxTerminalSessionActivityClient.getCurrentStoredSessionOrLast());
            }
        }
        TermuxService termuxService3 = termuxActivity.mTermuxService;
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient2 = termuxActivity.mTermuxTerminalSessionActivityClient;
        synchronized (termuxService3) {
            termuxService3.mTerminalSessionClient = termuxTerminalSessionActivityClient2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        this.mIsVisible = true;
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.mTermuxTerminalSessionActivityClient;
        TermuxActivity termuxActivity = (TermuxActivity) termuxTerminalSessionActivityClient.mActivity;
        if (termuxActivity.mTermuxService != null) {
            termuxTerminalSessionActivityClient.setCurrentSession(termuxTerminalSessionActivityClient.getCurrentStoredSessionOrLast());
            termuxTerminalSessionActivityClient.termuxSessionListNotifyUpdated();
        }
        termuxActivity.mTerminalView.onScreenUpdated();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.termux.app.reload_style");
        intentFilter.addAction("com.termux.app.request_storage_permissions");
        int i = Build.VERSION.SDK_INT;
        registerReceiver(this.mTermuxActivityBroadcastReceiver, intentFilter, i >= 33 ? 4 : 0);
        if (i >= 33) {
            ArrayList arrayList = new ArrayList();
            String str = new String[]{"android.permission.POST_NOTIFICATIONS"}[0];
            if (NavUtils.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Log.i("termux", "Requesting Permissions: " + arrayList);
            requestPermissions((String[]) arrayList.toArray(new String[0]), 2002);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.mIsVisible = false;
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.mTermuxTerminalSessionActivityClient;
        TerminalSession currentSession = ((TermuxActivity) termuxTerminalSessionActivityClient.mActivity).getCurrentSession();
        ((TermuxActivity) termuxTerminalSessionActivityClient.mActivity).mPreferences.prefs.edit().putString("current_session", currentSession == null ? null : currentSession.mHandle).apply();
        synchronized (termuxTerminalSessionActivityClient) {
            SoundPool soundPool = (SoundPool) termuxTerminalSessionActivityClient.mBellSoundPool;
            if (soundPool != null) {
                soundPool.release();
                termuxTerminalSessionActivityClient.mBellSoundPool = null;
            }
        }
        unregisterReceiver(this.mTermuxActivityBroadcastReceiver);
        getDrawer().closeDrawers(false);
    }

    public final void setTerminalToolbarHeight() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.terminal_toolbar_view_pager);
        if (viewPager == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewPager.getLayoutParams();
        layoutParams.height = Math.round(this.mTerminalToolbarDefaultHeight * (this.mTermuxTerminalExtraKeys.mExtraKeysInfo == null ? 0 : ((ExtraKeyButton[][]) r3.this$0).length) * 1.0f);
        viewPager.setLayoutParams(layoutParams);
    }

    public final void showTransientMessage(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Toast toast = this.mLastToast;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(this, str, z ? 1 : 0);
        this.mLastToast = toastMakeText;
        toastMakeText.show();
    }

    public final void toggleTerminalToolbar() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.terminal_toolbar_view_pager);
        if (viewPager == null) {
            return;
        }
        TermuxPreferences termuxPreferences = this.mPreferences;
        boolean z = termuxPreferences.prefs.getBoolean("show_toolbar", true);
        termuxPreferences.prefs.edit().putBoolean("show_toolbar", !z).apply();
        showTransientMessage(getString(!z ? R.string.msg_enabling_terminal_toolbar : R.string.msg_disabling_terminal_toolbar), false);
        viewPager.setVisibility(z ? 8 : 0);
        if (z || ((ViewPager) findViewById(R.id.terminal_toolbar_view_pager)).getCurrentItem() != 1) {
            return;
        }
        findViewById(R.id.terminal_toolbar_text_input).requestFocus();
    }

    /* JADX INFO: renamed from: com.termux.app.TermuxActivity$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass2 {
        public final /* synthetic */ int $r8$classId;
        public final CopyOnWriteArrayList cancellables;
        public Function0 enabledChangedCallback;
        public boolean isEnabled;
        public final /* synthetic */ Object this$0;

        public AnonymousClass2(boolean z) {
            this.isEnabled = z;
            this.cancellables = new CopyOnWriteArrayList();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TermuxActivity termuxActivity) {
            this(true);
            this.$r8$classId = 0;
            this.this$0 = termuxActivity;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FragmentManagerImpl fragmentManagerImpl) {
            this(false);
            this.$r8$classId = 1;
            this.this$0 = fragmentManagerImpl;
        }
    }
}
