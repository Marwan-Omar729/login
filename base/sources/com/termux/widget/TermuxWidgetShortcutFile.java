package com.termux.widget;

import android.content.Intent;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxWidgetShortcutFile {
    public final boolean mDisplaysDirectory;
    public final boolean mIsTask;
    public final String mLabel;
    public final String mPath;

    public TermuxWidgetShortcutFile(File file) {
        String name;
        this.mPath = file.getAbsolutePath();
        String name2 = file.getParentFile().getName();
        String absolutePath = file.getParentFile().getAbsolutePath();
        boolean z = ("/data/data/com.termux/files/home/.config/termux/shortcuts".equals(absolutePath) || "/data/data/com.termux/files/home/.shortcuts".equals(absolutePath)) ? false : true;
        this.mDisplaysDirectory = z;
        this.mIsTask = name2.equals("tasks");
        if (z) {
            name = name2 + "/" + file.getName();
        } else {
            name = file.getName();
        }
        this.mLabel = name;
    }

    public final Intent getExecutionIntent(boolean z) {
        Uri uriBuild = new Uri.Builder().scheme("path").path(this.mPath).build();
        return (!this.mIsTask || z) ? new Intent().setClassName("com.termux", "com.termux.app.TermuxActivityInternal").setAction("android.intent.action.RUN").setData(uriBuild).addFlags(268435456) : new Intent().setClassName("com.termux", "com.termux.app.TermuxService").setAction("com.termux.service.action.service_execute").putExtra("com.termux.execute.background", true).setData(uriBuild);
    }
}
