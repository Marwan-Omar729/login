package com.termux.app.extrakeys;

import android.database.DataSetObservable;
import androidx.viewpager.widget.PagerAdapter;
import com.termux.app.TermuxActivity;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalToolbarViewPager$PageAdapter extends PagerAdapter {
    public final TermuxActivity mActivity;
    public String mSavedTextInput;

    public TerminalToolbarViewPager$PageAdapter(TermuxActivity termuxActivity, String str) {
        new DataSetObservable();
        this.mActivity = termuxActivity;
        this.mSavedTextInput = str;
    }
}
