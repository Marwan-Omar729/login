package androidx.core.util;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.MenuDialogHelper;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class Pools$SimplePool implements AccessibilityViewCommand {
    public final Object pool;
    public int poolSize;

    public Pools$SimplePool(Context context) {
        int iResolveDialogTheme = AlertDialog.resolveDialogTheme(context, 0);
        this.pool = new AlertController.AlertParams(new ContextThemeWrapper(context, AlertDialog.resolveDialogTheme(context, iResolveDialogTheme)));
        this.poolSize = iResolveDialogTheme;
    }

    public Object acquire() {
        Object[] objArr = (Object[]) this.pool;
        int i = this.poolSize;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.poolSize--;
        return obj;
    }

    public AlertDialog create() {
        final AlertController.AlertParams alertParams = (AlertController.AlertParams) this.pool;
        AlertDialog alertDialog = new AlertDialog(alertParams.mContext, this.poolSize);
        View view = alertParams.mCustomTitleView;
        final AlertController alertController = alertDialog.mAlert;
        if (view != null) {
            alertController.mCustomTitleView = view;
        } else {
            CharSequence charSequence = alertParams.mTitle;
            if (charSequence != null) {
                alertController.mTitle = charSequence;
                TextView textView = alertController.mTitleView;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = alertParams.mIcon;
            if (drawable != null) {
                alertController.mIcon = drawable;
                ImageView imageView = alertController.mIconView;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    alertController.mIconView.setImageDrawable(drawable);
                }
            }
        }
        if (alertParams.mAdapter != null) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) alertParams.mInflater.inflate(alertController.mListLayout, (ViewGroup) null);
            int i = alertParams.mIsSingleChoice ? alertController.mSingleChoiceItemLayout : alertController.mListItemLayout;
            ListAdapter checkedItemAdapter = alertParams.mAdapter;
            if (checkedItemAdapter == null) {
                checkedItemAdapter = new AlertController.CheckedItemAdapter(alertParams.mContext, i, R.id.text1, null);
            }
            alertController.mAdapter = checkedItemAdapter;
            alertController.mCheckedItem = alertParams.mCheckedItem;
            if (alertParams.mOnClickListener != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i2, long j) {
                        AlertParams alertParams2 = AlertParams.this;
                        DialogInterface.OnClickListener onClickListener = alertParams2.mOnClickListener;
                        AlertController alertController2 = alertController;
                        onClickListener.onClick(alertController2.mDialog, i2);
                        if (alertParams2.mIsSingleChoice) {
                            return;
                        }
                        alertController2.mDialog.dismiss();
                    }
                });
            }
            if (alertParams.mIsSingleChoice) {
                recycleListView.setChoiceMode(1);
            }
            alertController.mListView = recycleListView;
        }
        alertDialog.setCancelable(true);
        alertDialog.setCanceledOnTouchOutside(true);
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        MenuDialogHelper menuDialogHelper = alertParams.mOnKeyListener;
        if (menuDialogHelper != null) {
            alertDialog.setOnKeyListener(menuDialogHelper);
        }
        return alertDialog;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view) {
        ((BottomSheetBehavior) this.pool).setState(this.poolSize);
        return true;
    }

    public boolean release(Object obj) {
        Object[] objArr = (Object[]) this.pool;
        int i = this.poolSize;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("Already in the pool!");
                return false;
            }
        }
        int i3 = this.poolSize;
        if (i3 >= objArr.length) {
            return false;
        }
        objArr[i3] = obj;
        this.poolSize = i3 + 1;
        return true;
    }

    public Pools$SimplePool(int i) {
        if (i > 0) {
            this.pool = new Object[i];
        } else {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("The max pool size must be > 0");
            throw null;
        }
    }

    public Pools$SimplePool() {
        this.poolSize = 1;
        this.pool = Collections.singletonList(null);
    }

    public Pools$SimplePool(ArrayList arrayList) {
        this.poolSize = 0;
        this.pool = arrayList;
    }

    public Pools$SimplePool(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.pool = bottomSheetBehavior;
        this.poolSize = i;
    }
}
