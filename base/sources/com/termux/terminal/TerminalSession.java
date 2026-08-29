package com.termux.terminal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.profileinstaller.FileSectionType$EnumUnboxingLocalUtility;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxService;
import com.termux.app.TermuxTerminalSessionActivityClient;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalSession {
    public final String[] mArgs;
    public final TermuxService.AnonymousClass1 mClient;
    public final String mCwd;
    public TerminalEmulator mEmulator;
    public final String[] mEnv;
    public final String mExecutablePath;
    public String mSessionName;
    public int mShellExitStatus;
    public int mShellPid;
    public int mTerminalFileDescriptor;
    public final String mHandle = UUID.randomUUID().toString();
    public final ByteQueue mProcessToTerminalIOQueue = new ByteQueue(65536);
    public final ByteQueue mTerminalToProcessIOQueue = new ByteQueue(4096);
    public final byte[] mUtf8InputBuffer = new byte[5];
    public final MainThreadHandler mMainThreadHandler = new MainThreadHandler();
    public final Integer mTranscriptRows = 4000;

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class MainThreadHandler extends Handler {
        public final byte[] mReceiveBuffer;

        public MainThreadHandler() {
            super(Looper.getMainLooper());
            this.mReceiveBuffer = new byte[65536];
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i;
            int i2;
            int i3 = TerminalSession.this.mProcessToTerminalIOQueue.read(this.mReceiveBuffer, false);
            if (i3 > 0) {
                TerminalEmulator terminalEmulator = TerminalSession.this.mEmulator;
                byte[] bArr = this.mReceiveBuffer;
                terminalEmulator.getClass();
                for (int i4 = 0; i4 < i3; i4++) {
                    terminalEmulator.processByte(bArr[i4]);
                }
                TerminalSession terminalSession = TerminalSession.this;
                TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = ((TermuxService) terminalSession.mClient.this$0).mTerminalSessionClient;
                if (termuxTerminalSessionActivityClient != null) {
                    termuxTerminalSessionActivityClient.onTextChanged(terminalSession);
                }
            }
            if (message.what == 4) {
                int iIntValue = ((Integer) message.obj).intValue();
                TerminalSession terminalSession2 = TerminalSession.this;
                synchronized (terminalSession2) {
                    System.currentTimeMillis();
                    terminalSession2.mShellPid = -1;
                    terminalSession2.mShellExitStatus = iIntValue;
                }
                ByteQueue byteQueue = terminalSession2.mTerminalToProcessIOQueue;
                synchronized (byteQueue) {
                    byteQueue.mOpen = false;
                    byteQueue.notify();
                }
                ByteQueue byteQueue2 = terminalSession2.mProcessToTerminalIOQueue;
                synchronized (byteQueue2) {
                    byteQueue2.mOpen = false;
                    byteQueue2.notify();
                }
                JNI.close(terminalSession2.mTerminalFileDescriptor);
                String str = "\r\n[Process completed";
                if (iIntValue > 0) {
                    str = "\r\n[Process completed (code " + iIntValue + ")";
                } else if (iIntValue < 0) {
                    str = "\r\n[Process completed (signal " + (-iIntValue) + ")";
                }
                byte[] bytes = str.concat(" - press Enter]").getBytes(StandardCharsets.UTF_8);
                TerminalEmulator terminalEmulator2 = TerminalSession.this.mEmulator;
                terminalEmulator2.getClass();
                for (byte b : bytes) {
                    terminalEmulator2.processByte(b);
                }
                TerminalSession terminalSession3 = TerminalSession.this;
                TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient2 = ((TermuxService) terminalSession3.mClient.this$0).mTerminalSessionClient;
                if (termuxTerminalSessionActivityClient2 != null) {
                    termuxTerminalSessionActivityClient2.onTextChanged(terminalSession3);
                }
                TerminalSession terminalSession4 = TerminalSession.this;
                TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient3 = ((TermuxService) terminalSession4.mClient.this$0).mTerminalSessionClient;
                if (termuxTerminalSessionActivityClient3 != null) {
                    TermuxActivity termuxActivity = (TermuxActivity) termuxTerminalSessionActivityClient3.mActivity;
                    TermuxService termuxService = termuxActivity.mTermuxService;
                    if (termuxService == null || termuxService.mWantsToStop) {
                        if (termuxActivity.isFinishing()) {
                            return;
                        }
                        termuxActivity.finish();
                        return;
                    }
                    int indexOfSession = termuxService.getIndexOfSession(terminalSession4);
                    termuxService.getTermuxSession(indexOfSession);
                    if (termuxActivity.mIsVisible && terminalSession4 != termuxActivity.getCurrentSession() && indexOfSession >= 0) {
                        termuxActivity.showTransientMessage(termuxTerminalSessionActivityClient3.toToastTitle(terminalSession4) + " - exited", true);
                    }
                    if (termuxActivity.getPackageManager().hasSystemFeature("android.software.leanback")) {
                        if (termuxService.getTermuxSessionsSize() > 1) {
                            termuxTerminalSessionActivityClient3.removeFinishedSession(terminalSession4);
                            return;
                        }
                        return;
                    }
                    synchronized (terminalSession4) {
                        i = terminalSession4.mShellExitStatus;
                    }
                    if (i != 0) {
                        synchronized (terminalSession4) {
                            i2 = terminalSession4.mShellExitStatus;
                        }
                        if (i2 != 130) {
                            return;
                        }
                    }
                    termuxTerminalSessionActivityClient3.removeFinishedSession(terminalSession4);
                }
            }
        }
    }

    public TerminalSession(String str, String str2, String[] strArr, String[] strArr2, TermuxService.AnonymousClass1 anonymousClass1) {
        this.mExecutablePath = str;
        this.mCwd = str2;
        this.mArgs = strArr;
        this.mEnv = strArr2;
        this.mClient = anonymousClass1;
    }

    public final void finishIfRunning() {
        if (isRunning()) {
            try {
                Os.kill(this.mShellPid, OsConstants.SIGKILL);
            } catch (ErrnoException e) {
                Log.w("TerminalSession", "Failed sending SIGKILL: " + e.getMessage());
            }
        }
    }

    public final synchronized boolean isRunning() {
        return this.mShellPid != -1;
    }

    public final void onColorsChanged() {
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = ((TermuxService) this.mClient.this$0).mTerminalSessionClient;
        if (termuxTerminalSessionActivityClient == null || ((TermuxActivity) termuxTerminalSessionActivityClient.mActivity).getCurrentSession() != this) {
            return;
        }
        termuxTerminalSessionActivityClient.updateBackgroundColor();
    }

    public final void updateSize(int i, int i2, int i3, int i4) {
        Field declaredField;
        int i5 = 1;
        int i6 = 0;
        if (this.mEmulator == null) {
            this.mEmulator = new TerminalEmulator(this, i, i2, i3, i4, this.mTranscriptRows, this.mClient);
            int[] iArr = new int[1];
            this.mTerminalFileDescriptor = JNI.createSubprocess(this.mExecutablePath, this.mCwd, this.mArgs, this.mEnv, iArr, i2, i, i3, i4);
            System.currentTimeMillis();
            this.mShellPid = iArr[0];
            int i7 = this.mTerminalFileDescriptor;
            FileDescriptor fileDescriptor = new FileDescriptor();
            try {
                try {
                    declaredField = FileDescriptor.class.getDeclaredField("descriptor");
                } catch (NoSuchFieldException unused) {
                    declaredField = FileDescriptor.class.getDeclaredField("fd");
                }
                declaredField.setAccessible(true);
                declaredField.set(fileDescriptor, Integer.valueOf(i7));
                new AnonymousClass1(this, "TermSessionInputReader[pid=" + this.mShellPid + "]", fileDescriptor, i6).start();
                new AnonymousClass1(this, "TermSessionOutputWriter[pid=" + this.mShellPid + "]", fileDescriptor, i5).start();
                new Thread("TermSessionWaiter[pid=" + this.mShellPid + "]") { // from class: com.termux.terminal.TerminalSession.3
                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        TerminalSession terminalSession = TerminalSession.this;
                        int iWaitFor = JNI.waitFor(terminalSession.mShellPid);
                        MainThreadHandler mainThreadHandler = terminalSession.mMainThreadHandler;
                        mainThreadHandler.sendMessage(mainThreadHandler.obtainMessage(4, Integer.valueOf(iWaitFor)));
                    }
                }.start();
                return;
            } catch (IllegalAccessException | NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        }
        JNI.setPtyWindowSize(this.mTerminalFileDescriptor, i2, i, i3, i4);
        TerminalEmulator terminalEmulator = this.mEmulator;
        terminalEmulator.mCellWidthPixels = i3;
        terminalEmulator.mCellHeightPixels = i4;
        int i8 = terminalEmulator.mRows;
        if (i8 == i2 && terminalEmulator.mColumns == i) {
            return;
        }
        if (i < 2 || i2 < 2) {
            throw new IllegalArgumentException("rows=" + i2 + ", columns=" + i);
        }
        if (i8 != i2) {
            terminalEmulator.mRows = i2;
            terminalEmulator.mTopMargin = 0;
            terminalEmulator.mBottomMargin = i2;
        }
        int i9 = terminalEmulator.mColumns;
        if (i9 != i) {
            terminalEmulator.mColumns = i;
            boolean[] zArr = terminalEmulator.mTabStop;
            terminalEmulator.mTabStop = new boolean[i];
            int i10 = 0;
            while (i10 < terminalEmulator.mColumns) {
                terminalEmulator.mTabStop[i10] = (i10 & 7) == 0 && i10 != 0;
                i10++;
            }
            System.arraycopy(zArr, 0, terminalEmulator.mTabStop, 0, Math.min(i9, i));
            terminalEmulator.mLeftMargin = 0;
            terminalEmulator.mRightMargin = terminalEmulator.mColumns;
        }
        terminalEmulator.resizeScreen();
    }

    public final void write(String str) {
        if (str == null) {
            return;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (this.mShellPid > 0) {
            this.mTerminalToProcessIOQueue.write(bytes, length);
        }
    }

    public final void writeCodePoint(int i, boolean z) {
        int i2;
        int i3;
        if (i > 1114111 || (i >= 55296 && i <= 57343)) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m(FileSectionType$EnumUnboxingLocalUtility.m("Invalid code point: ", i));
            return;
        }
        int i4 = 0;
        byte[] bArr = this.mUtf8InputBuffer;
        if (z) {
            bArr[0] = 27;
            i4 = 1;
        }
        if (i <= 127) {
            i3 = i4 + 1;
            bArr[i4] = (byte) i;
        } else {
            if (i <= 2047) {
                int i5 = i4 + 1;
                bArr[i4] = (byte) ((i >> 6) | 192);
                i2 = i4 + 2;
                bArr[i5] = (byte) ((i & 63) | 128);
            } else if (i <= 65535) {
                bArr[i4] = (byte) ((i >> 12) | 224);
                bArr[i4 + 1] = (byte) (((i >> 6) & 63) | 128);
                i3 = i4 + 3;
                bArr[i4 + 2] = (byte) ((i & 63) | 128);
            } else {
                bArr[i4] = (byte) ((i >> 18) | 240);
                bArr[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                int i6 = i4 + 3;
                bArr[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                i2 = i4 + 4;
                bArr[i6] = (byte) ((i & 63) | 128);
            }
            i3 = i2;
        }
        if (this.mShellPid > 0) {
            this.mTerminalToProcessIOQueue.write(bArr, i3);
        }
    }

    /* JADX INFO: renamed from: com.termux.terminal.TerminalSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends Thread {
        public final /* synthetic */ int $r8$classId;
        public final Object this$0;
        public final Object val$terminalFileDescriptorWrapped;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InputStream inputStream, String str) {
            super("TermuxStreamGobbler");
            this.$r8$classId = 2;
            this.val$terminalFileDescriptorWrapped = str;
            this.this$0 = new BufferedReader(new InputStreamReader(inputStream));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            int i = this.$r8$classId;
            Object obj = this.val$terminalFileDescriptorWrapped;
            Object obj2 = this.this$0;
            switch (i) {
                case 0:
                    TerminalSession terminalSession = (TerminalSession) obj2;
                    try {
                        FileInputStream fileInputStream = new FileInputStream((FileDescriptor) obj);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 != -1 && terminalSession.mProcessToTerminalIOQueue.write(bArr, i2)) {
                                    terminalSession.mMainThreadHandler.sendEmptyMessage(1);
                                }
                            }
                            fileInputStream.close();
                            return;
                        } finally {
                            try {
                                break;
                            } catch (Throwable th) {
                            }
                        }
                    } catch (Exception unused) {
                        return;
                    }
                case 1:
                    byte[] bArr2 = new byte[4096];
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream((FileDescriptor) obj);
                        while (true) {
                            try {
                                int i3 = ((TerminalSession) obj2).mTerminalToProcessIOQueue.read(bArr2, true);
                                if (i3 == -1) {
                                    fileOutputStream.close();
                                    return;
                                }
                                fileOutputStream.write(bArr2, 0, i3);
                            } finally {
                                try {
                                    break;
                                } catch (Throwable th2) {
                                }
                            }
                        }
                    } catch (IOException unused2) {
                        return;
                    }
                    break;
                default:
                    BufferedReader bufferedReader = (BufferedReader) obj2;
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                Log.e("termux", "Task (" + ((String) obj) + "): " + line);
                            }
                        } catch (IOException unused3) {
                        }
                        try {
                            bufferedReader.close();
                            return;
                        } catch (IOException unused4) {
                            return;
                        }
                    }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(TerminalSession terminalSession, String str, FileDescriptor fileDescriptor, int i) {
            super(str);
            this.$r8$classId = i;
            this.val$terminalFileDescriptorWrapped = fileDescriptor;
            this.this$0 = terminalSession;
        }
    }
}
