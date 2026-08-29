package com.google.android.material.animation;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationUtils {
    public static final FastOutSlowInInterpolator FAST_OUT_LINEAR_IN_INTERPOLATOR;
    public static final FastOutSlowInInterpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR;

    static {
        new LinearInterpolator();
        new FastOutSlowInInterpolator();
        FAST_OUT_LINEAR_IN_INTERPOLATOR = new FastOutSlowInInterpolator(FastOutSlowInInterpolator.VALUES$1);
        LINEAR_OUT_SLOW_IN_INTERPOLATOR = new FastOutSlowInInterpolator(FastOutSlowInInterpolator.VALUES$2);
        new DecelerateInterpolator();
    }

    public static int lerp(int i, int i2, float f) {
        return Math.round(f * (i2 - i)) + i;
    }
}
