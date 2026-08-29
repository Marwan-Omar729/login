package com.google.android.material.motion;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.activity.BackEventCompat;
import com.termux.R;
import com.termux.app.api.SAFAPI;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class MaterialBackAnimationHelper {
    public BackEventCompat backEvent;
    public final int cancelDuration;
    public final int hideDurationMax;
    public final int hideDurationMin;
    public final PathInterpolator progressInterpolator = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    public final View view;

    public MaterialBackAnimationHelper(View view) {
        this.view = view;
        Context context = view.getContext();
        this.hideDurationMax = SAFAPI.resolveThemeDuration(context, R.attr.motionDurationMedium2, 300);
        this.hideDurationMin = SAFAPI.resolveThemeDuration(context, R.attr.motionDurationShort3, 150);
        this.cancelDuration = SAFAPI.resolveThemeDuration(context, R.attr.motionDurationShort2, 100);
    }
}
