package com.google.android.material.shadow;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ShadowRenderer {
    public final int shadowStartColor;

    public ShadowRenderer() {
        new Path();
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        this.shadowStartColor = ColorUtils.setAlphaComponent(-16777216, 68);
        ColorUtils.setAlphaComponent(-16777216, 20);
        ColorUtils.setAlphaComponent(-16777216, 0);
        paint2.setColor(this.shadowStartColor);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        paint3.setStyle(Paint.Style.FILL);
        new Paint(paint3);
    }
}
