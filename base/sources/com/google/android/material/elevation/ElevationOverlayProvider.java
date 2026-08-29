package com.google.android.material.elevation;

import android.content.Context;
import androidx.tracing.Trace;
import com.termux.R;
import com.termux.app.api.SAFAPI;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ElevationOverlayProvider {
    public static final int OVERLAY_ACCENT_COLOR_ALPHA = (int) Math.round(5.1000000000000005d);
    public final int colorSurface;
    public final float displayDensity;
    public final int elevationOverlayAccentColor;
    public final int elevationOverlayColor;
    public final boolean elevationOverlayEnabled;

    public ElevationOverlayProvider(Context context) {
        boolean zResolveBoolean = SAFAPI.resolveBoolean(context.getTheme(), R.attr.elevationOverlayEnabled, false);
        int color = Trace.getColor(context, R.attr.elevationOverlayColor);
        int color2 = Trace.getColor(context, R.attr.elevationOverlayAccentColor);
        int color3 = Trace.getColor(context, R.attr.colorSurface);
        float f = context.getResources().getDisplayMetrics().density;
        this.elevationOverlayEnabled = zResolveBoolean;
        this.elevationOverlayColor = color;
        this.elevationOverlayAccentColor = color2;
        this.colorSurface = color3;
        this.displayDensity = f;
    }
}
