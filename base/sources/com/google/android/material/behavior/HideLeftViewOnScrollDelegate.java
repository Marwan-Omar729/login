package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class HideLeftViewOnScrollDelegate extends Trace {
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.tracing.Trace
    public final int getSize(View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        int measuredWidth;
        int i;
        switch (this.$r8$classId) {
            case 0:
                measuredWidth = view.getMeasuredWidth();
                i = marginLayoutParams.leftMargin;
                break;
            case 1:
                measuredWidth = view.getMeasuredHeight();
                i = marginLayoutParams.bottomMargin;
                break;
            default:
                measuredWidth = view.getMeasuredWidth();
                i = marginLayoutParams.rightMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // androidx.tracing.Trace
    public final int getViewEdge() {
        switch (this.$r8$classId) {
            case 0:
                return 2;
            case 1:
                return 1;
            default:
                return 0;
        }
    }

    @Override // androidx.tracing.Trace
    public final ViewPropertyAnimator getViewTranslationAnimator(View view, int i) {
        switch (this.$r8$classId) {
            case 0:
                return view.animate().translationX(-i);
            case 1:
                return view.animate().translationY(i);
            default:
                return view.animate().translationX(i);
        }
    }
}
