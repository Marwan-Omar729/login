package com.termux.app;

import android.os.Build;
import android.view.RoundedCorner;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class TermuxFullscreen {
    public static final boolean CORNERS_API;

    static {
        CORNERS_API = Build.VERSION.SDK_INT >= 31;
    }

    public static int cornerRadius(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner;
        if (!CORNERS_API || (roundedCorner = windowInsets.getRoundedCorner(i)) == null) {
            return 0;
        }
        return roundedCorner.getRadius();
    }
}
