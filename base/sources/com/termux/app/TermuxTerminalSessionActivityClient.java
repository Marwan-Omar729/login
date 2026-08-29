package com.termux.app;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.ListView;
import androidx.collection.internal.Lock;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import com.termux.terminal.TerminalColors;
import com.termux.terminal.TerminalEmulator;
import com.termux.terminal.TerminalSession;
import com.termux.terminal.TerminalSessionClient;
import com.termux.view.TerminalView;
import com.termux.view.TerminalView$$ExternalSyntheticLambda0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxTerminalSessionActivityClient implements TerminalSessionClient {
    public static int index = -1;
    public Object mActivity = "";
    public Object mBellHandler = "";
    public int mBellSoundId = 0;
    public Object mBellSoundPool = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class BellHandler {
        public final TerminalView$$ExternalSyntheticLambda0 bellRunnable;
        public final Handler handler = new Handler(Looper.getMainLooper());
        public long lastBell = 0;

        public BellHandler(Vibrator vibrator) {
            this.bellRunnable = new TerminalView$$ExternalSyntheticLambda0(13, vibrator);
        }
    }

    public void addNewSession(boolean z, String str, File file, Intent intent) {
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        TermuxService termuxService = termuxActivity.mTermuxService;
        if (termuxService == null) {
            return;
        }
        String str2 = null;
        if (termuxService.getTermuxSessionsSize() >= 8) {
            new AlertDialog.Builder(termuxActivity).setTitle(R.string.title_max_terminals_reached).setMessage(R.string.msg_max_terminals_reached).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) null).show();
            return;
        }
        if ((str == null || str.isEmpty()) && z) {
            str = "Failsafe";
        }
        String str3 = str;
        TerminalSession currentSession = termuxActivity.getCurrentSession();
        String stringExtra = intent == null ? null : intent.getStringExtra("com.termux.execute.workdir");
        String[] stringArrayExtra = intent == null ? null : intent.getStringArrayExtra("com.termux.execute.arguments");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        if (stringExtra == null) {
            if (currentSession == null) {
                stringExtra = "/data/data/com.termux/files/home";
            } else {
                int i = currentSession.mShellPid;
                if (i >= 1) {
                    try {
                        String str4 = "/proc/" + i + "/cwd/";
                        String canonicalPath = new File(str4).getCanonicalPath();
                        if (!str4.equals(!canonicalPath.endsWith("/") ? canonicalPath.concat("/") : canonicalPath)) {
                            str2 = canonicalPath;
                        }
                    } catch (IOException | SecurityException e) {
                        Log.e("TerminalSession", "Error getting current directory", e);
                    }
                }
                stringExtra = str2;
            }
        }
        setCurrentSession(termuxService.createTermuxSession(file, stringArrayExtra, stringExtra, z, str3));
        termuxActivity.getDrawer().closeDrawers(false);
    }

    public TerminalSession getCurrentStoredSessionOrLast() {
        TerminalSession terminalSession;
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        TermuxService termuxService = termuxActivity.mTermuxService;
        TerminalSession terminalSession2 = null;
        if (termuxService == null) {
            return null;
        }
        String string = termuxActivity.mPreferences.prefs.getString("current_session", null);
        synchronized (termuxService) {
            int size = termuxService.mTerminalSessions.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    terminalSession = null;
                    break;
                }
                terminalSession = (TerminalSession) termuxService.mTerminalSessions.get(i);
                if (terminalSession.mHandle.equals(string)) {
                    break;
                }
                i++;
            }
        }
        if (terminalSession != null) {
            return terminalSession;
        }
        synchronized (termuxService) {
            if (!termuxService.mTerminalSessions.isEmpty()) {
                terminalSession2 = (TerminalSession) termuxService.mTerminalSessions.get(r6.size() - 1);
            }
        }
        return terminalSession2;
    }

    public void initialize() {
        ShapeAppearanceModel shapeAppearanceModel = new ShapeAppearanceModel();
        shapeAppearanceModel.topLeftCorner = new RoundedCornerTreatment();
        shapeAppearanceModel.topRightCorner = new RoundedCornerTreatment();
        shapeAppearanceModel.bottomRightCorner = new RoundedCornerTreatment();
        shapeAppearanceModel.bottomLeftCorner = new RoundedCornerTreatment();
        shapeAppearanceModel.topLeftCornerSize = new AbsoluteCornerSize(0.0f);
        shapeAppearanceModel.topRightCornerSize = new AbsoluteCornerSize(0.0f);
        shapeAppearanceModel.bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
        shapeAppearanceModel.bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);
        int i = 1;
        shapeAppearanceModel.topEdge = new Lock(i);
        shapeAppearanceModel.rightEdge = new Lock(i);
        shapeAppearanceModel.bottomEdge = new Lock(i);
        shapeAppearanceModel.leftEdge = new Lock(i);
        this.mActivity = shapeAppearanceModel;
        this.mBellHandler = new int[10][];
        this.mBellSoundPool = new ShapeAppearanceModel[10];
    }

    public synchronized void loadBellSoundPool() {
        if (((SoundPool) this.mBellSoundPool) == null) {
            SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setContentType(4).setUsage(13).build()).build();
            this.mBellSoundPool = soundPoolBuild;
            try {
                this.mBellSoundId = soundPoolBuild.load((TermuxActivity) this.mActivity, R.raw.bell, 1);
            } catch (Exception e) {
                Log.e("termux", "Failed to load bell sound pool", e);
            }
        }
    }

    public void onCopyTextToClipboard(TerminalSession terminalSession, String str) {
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        if (termuxActivity.mIsVisible) {
            SAFAPI.copyTextToClipboard(termuxActivity, str, null);
        }
    }

    public void onPasteTextFromClipboard(TerminalSession terminalSession) {
        String textStringFromClipboardIfSet;
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        if (termuxActivity.mIsVisible && (textStringFromClipboardIfSet = SAFAPI.getTextStringFromClipboardIfSet(termuxActivity)) != null) {
            termuxActivity.mTerminalView.mEmulator.paste(textStringFromClipboardIfSet);
        }
    }

    public void onReloadActivityStyling() {
        TerminalEmulator terminalEmulator;
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        try {
            File file = new File("/data/data/com.termux/files/home/.termux/font.ttf");
            File file2 = new File("/data/data/com.termux/files/home/.termux/colors.properties");
            Properties properties = new Properties();
            if (file2.isFile()) {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    properties.load(fileInputStream);
                    fileInputStream.close();
                } finally {
                }
            }
            TerminalColors.COLOR_SCHEME.updateWith(properties);
            TerminalSession currentSession = termuxActivity.getCurrentSession();
            if (currentSession != null && (terminalEmulator = currentSession.mEmulator) != null) {
                terminalEmulator.mColors.reset();
            }
            updateBackgroundColor();
            termuxActivity.mTerminalView.setTypeface((!file.exists() || file.length() <= 0) ? Typeface.MONOSPACE : Typeface.createFromFile(file));
        } catch (Exception e) {
            Log.e("termux", "Error in onReloadActivityStyling()", e);
        }
    }

    public void onTextChanged(TerminalSession terminalSession) {
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        if (termuxActivity.mIsVisible && termuxActivity.getCurrentSession() == terminalSession) {
            termuxActivity.mTerminalView.onScreenUpdated();
        }
    }

    public void onTitleChanged(TerminalSession terminalSession) {
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        if (termuxActivity.mIsVisible) {
            if (terminalSession != termuxActivity.getCurrentSession()) {
                termuxActivity.showTransientMessage(toToastTitle(terminalSession), true);
            }
            termuxSessionListNotifyUpdated();
        }
    }

    public void removeFinishedSession(TerminalSession terminalSession) {
        int indexOfSession;
        TermuxService termuxService = ((TermuxActivity) this.mActivity).mTermuxService;
        if (termuxService == null) {
            return;
        }
        synchronized (termuxService) {
            indexOfSession = termuxService.getIndexOfSession(terminalSession);
            if (indexOfSession >= 0) {
                TerminalSession terminalSession2 = (TerminalSession) termuxService.mTerminalSessions.get(indexOfSession);
                if (!terminalSession2.isRunning()) {
                    termuxService.mTerminalSessions.remove(terminalSession2);
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = termuxService.mTerminalSessionClient;
                    if (termuxTerminalSessionActivityClient != null) {
                        termuxTerminalSessionActivityClient.termuxSessionListNotifyUpdated();
                    }
                    termuxService.updateNotification();
                }
            }
        }
        int termuxSessionsSize = termuxService.getTermuxSessionsSize();
        if (termuxSessionsSize == 0) {
            TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
            if (termuxActivity.isFinishing()) {
                return;
            }
            termuxActivity.finish();
            return;
        }
        if (indexOfSession >= termuxSessionsSize) {
            indexOfSession = termuxSessionsSize - 1;
        }
        TerminalSession termuxSession = termuxService.getTermuxSession(indexOfSession);
        if (termuxSession != null) {
            setCurrentSession(termuxSession);
        }
    }

    public void setCurrentSession(TerminalSession terminalSession) {
        TermuxService termuxService;
        int indexOfSession;
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        TerminalView terminalView = termuxActivity.mTerminalView;
        if (terminalSession != terminalView.mTermSession) {
            terminalView.mTopRow = 0;
            terminalView.mTermSession = terminalSession;
            terminalView.mEmulator = null;
            terminalView.mCombiningAccent = 0;
            terminalView.updateSize();
            terminalView.setVerticalScrollBarEnabled(true);
            if (termuxActivity.mIsVisible) {
                termuxActivity.showTransientMessage(toToastTitle(termuxActivity.getCurrentSession()), false);
            }
        }
        if (termuxActivity.mIsVisible && (termuxService = termuxActivity.mTermuxService) != null && (indexOfSession = termuxService.getIndexOfSession(terminalSession)) >= 0) {
            ListView listView = (ListView) termuxActivity.findViewById(R.id.terminal_sessions_list);
            listView.setItemChecked(indexOfSession, true);
            listView.setSelection(indexOfSession);
            termuxSessionListNotifyUpdated();
            listView.postDelayed(new TermuxTerminalSessionActivityClient$$ExternalSyntheticLambda0(listView, indexOfSession, 0), 1000L);
        }
        updateBackgroundColor();
    }

    public void switchToSession(boolean z) {
        int i;
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        TermuxService termuxService = termuxActivity.mTermuxService;
        if (termuxService == null) {
            return;
        }
        int indexOfSession = termuxService.getIndexOfSession(termuxActivity.getCurrentSession());
        int termuxSessionsSize = termuxService.getTermuxSessionsSize();
        if (z) {
            i = indexOfSession + 1;
            if (i >= termuxSessionsSize) {
                i = 0;
            }
        } else {
            i = indexOfSession - 1;
            if (i < 0) {
                i = termuxSessionsSize - 1;
            }
        }
        TerminalSession termuxSession = termuxService.getTermuxSession(i);
        if (termuxSession != null) {
            setCurrentSession(termuxSession);
        }
    }

    public void termuxSessionListNotifyUpdated() {
        ((TermuxActivity) this.mActivity).mTermuxSessionListViewController.notifyDataSetChanged();
    }

    public String toToastTitle(TerminalSession terminalSession) {
        int indexOfSession;
        TermuxService termuxService = ((TermuxActivity) this.mActivity).mTermuxService;
        if (termuxService == null || (indexOfSession = termuxService.getIndexOfSession(terminalSession)) < 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder("[" + (indexOfSession + 1) + "]");
        if (!TextUtils.isEmpty(terminalSession.mSessionName)) {
            sb.append(" ");
            sb.append(terminalSession.mSessionName);
        }
        TerminalEmulator terminalEmulator = terminalSession.mEmulator;
        String str = terminalEmulator != null ? terminalEmulator.mTitle : null;
        if (!TextUtils.isEmpty(str)) {
            sb.append(terminalSession.mSessionName != null ? "\n" : " ");
            sb.append(str);
        }
        return sb.toString();
    }

    public void updateBackgroundColor() {
        TerminalSession currentSession;
        TerminalEmulator terminalEmulator;
        TermuxActivity termuxActivity = (TermuxActivity) this.mActivity;
        if (!termuxActivity.mIsVisible || (currentSession = termuxActivity.getCurrentSession()) == null || (terminalEmulator = currentSession.mEmulator) == null) {
            return;
        }
        int i = terminalEmulator.mColors.mCurrentColors[257];
        View decorView = termuxActivity.getWindow().getDecorView();
        decorView.setBackgroundColor(i);
        WindowInsetsController windowInsetsController = decorView.getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.setSystemBarsAppearance(ColorUtils.calculateLuminance(i) <= 0.5d ? 0 : 8, 8);
        }
    }

    @Override // com.termux.terminal.TerminalSessionClient
    public void onTerminalCursorStateChange() {
    }
}
