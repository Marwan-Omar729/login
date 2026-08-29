package com.termux.app;

import android.content.SharedPreferences;
import android.util.TypedValue;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxPreferences {
    public final TermuxActivity context;
    public final int defaultFontSize;
    public final int maxFontSize;
    public final int minFontSize;
    public final SharedPreferences prefs;

    public TermuxPreferences(TermuxActivity termuxActivity) {
        this.prefs = termuxActivity.getPreferences(0);
        this.context = termuxActivity;
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, termuxActivity.getResources().getDisplayMetrics());
        this.minFontSize = (int) (4.0f * fApplyDimension);
        this.maxFontSize = 256;
        int iRound = Math.round(fApplyDimension * 12.0f);
        this.defaultFontSize = iRound;
        if (iRound % 2 == 1) {
            this.defaultFontSize = iRound - 1;
        }
    }

    public final String fontSizePrefName() {
        Display display = this.context.getDisplay();
        int displayId = display == null ? 0 : display.getDisplayId();
        StringBuilder sb = new StringBuilder("font_size");
        sb.append(displayId == 0 ? "" : Integer.toString(displayId));
        return sb.toString();
    }

    public final boolean isFullscreen() {
        return this.prefs.getBoolean("fullscreen", false);
    }
}
