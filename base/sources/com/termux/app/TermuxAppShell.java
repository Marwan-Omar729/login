package com.termux.app;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.termux.app.api.SAFAPI;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxAppShell {
    public final Process mProcess;

    public TermuxAppShell(Process process) {
        this.mProcess = process;
    }

    public final void kill() {
        int pid = SAFAPI.getPid(this.mProcess);
        try {
            Os.kill(pid, OsConstants.SIGKILL);
        } catch (ErrnoException e) {
            Log.w("termux", "Failed to send SIGKILL to AppShell with pid " + pid + ": " + e.getMessage());
        }
    }
}
