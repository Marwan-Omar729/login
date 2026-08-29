package com.termux.app.extrakeys;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import android.widget.GridLayout;
import android.widget.PopupWindow;
import androidx.core.provider.CallbackWrapper$1;
import com.google.android.material.button.MaterialButton;
import com.termux.app.TermuxBootReceiver$$ExternalSyntheticLambda0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraKeysView extends GridLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mButtonTextAllCaps;
    public TermuxTerminalExtraKeys mExtraKeysViewClient;
    public Handler mHandler;
    public int mLongPressCount;
    public int mLongPressRepeatDelay;
    public int mLongPressTimeout;
    public PopupWindow mPopupWindow;
    public List mRepetitiveKeys;
    public ScheduledExecutorService mScheduledExecutor;
    public Map mSpecialButtons;
    public Set mSpecialButtonsKeys;
    public CallbackWrapper$1 mSpecialButtonsLongHoldRunnable;

    /* JADX INFO: renamed from: com.termux.app.extrakeys.ExtraKeysView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public class AnonymousClass1 extends HashMap {
    }

    public ExtraKeysView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRepetitiveKeys = Arrays.asList("UP", "DOWN", "LEFT", "RIGHT", "BKSP", "DEL", "PGUP", "PGDN");
        this.mButtonTextAllCaps = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.put(SpecialButton.CTRL, new SpecialButtonState(this));
        anonymousClass1.put(SpecialButton.ALT, new SpecialButtonState(this));
        anonymousClass1.put(SpecialButton.SHIFT, new SpecialButtonState(this));
        anonymousClass1.put(SpecialButton.FN, new SpecialButtonState(this));
        setSpecialButtons(anonymousClass1);
        setLongPressTimeout(ViewConfiguration.getLongPressTimeout());
        setLongPressRepeatDelay(80);
    }

    public final MaterialButton createSpecialButton(String str, boolean z) {
        SpecialButtonState specialButtonState = (SpecialButtonState) this.mSpecialButtons.get((SpecialButton) SpecialButton.map.get(str));
        if (specialButtonState == null) {
            return null;
        }
        specialButtonState.isCreated = true;
        MaterialButton materialButton = new MaterialButton(getContext(), null, R.attr.buttonBarButtonStyle);
        materialButton.setTextColor(specialButtonState.isActive ? -8331542 : -1);
        if (z) {
            specialButtonState.buttons.add(materialButton);
        }
        return materialButton;
    }

    public int getButtonTextColor() {
        return -1;
    }

    public List<String> getRepetitiveKeys() {
        List list = this.mRepetitiveKeys;
        if (list == null) {
            return null;
        }
        return (List) list.stream().map(new TermuxBootReceiver$$ExternalSyntheticLambda0(3)).collect(Collectors.toList());
    }

    public Map<SpecialButton, SpecialButtonState> getSpecialButtons() {
        Map map = this.mSpecialButtons;
        if (map == null) {
            return null;
        }
        return (Map) map.entrySet().stream().collect(Collectors.toMap(new TermuxBootReceiver$$ExternalSyntheticLambda0(4), new TermuxBootReceiver$$ExternalSyntheticLambda0(5)));
    }

    public Set<String> getSpecialButtonsKeys() {
        Set set = this.mSpecialButtonsKeys;
        if (set == null) {
            return null;
        }
        return (Set) set.stream().map(new TermuxBootReceiver$$ExternalSyntheticLambda0(3)).collect(Collectors.toSet());
    }

    public final void onAnyExtraKeyButtonClick(ExtraKeyButton extraKeyButton) {
        if (!this.mSpecialButtonsKeys.contains((String) extraKeyButton.key)) {
            onExtraKeyButtonClick(extraKeyButton);
            return;
        }
        if (this.mLongPressCount > 0) {
            return;
        }
        SpecialButtonState specialButtonState = (SpecialButtonState) this.mSpecialButtons.get((SpecialButton) SpecialButton.map.get((String) extraKeyButton.key));
        if (specialButtonState == null) {
            return;
        }
        specialButtonState.setIsActive(!specialButtonState.isActive);
        if (specialButtonState.isActive) {
            return;
        }
        specialButtonState.isLocked = false;
    }

    public final void onExtraKeyButtonClick(ExtraKeyButton extraKeyButton) {
        TermuxTerminalExtraKeys termuxTerminalExtraKeys = this.mExtraKeysViewClient;
        if (termuxTerminalExtraKeys != null) {
            boolean z = extraKeyButton.macro;
            String str = (String) extraKeyButton.key;
            if (!z) {
                termuxTerminalExtraKeys.onTerminalExtraKeyButtonClick(str, false, false, false, false);
                return;
            }
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            for (String str2 : str.split(" ")) {
                if (SpecialButton.CTRL.key.equals(str2)) {
                    z2 = true;
                } else if (SpecialButton.ALT.key.equals(str2)) {
                    z3 = true;
                } else if (SpecialButton.SHIFT.key.equals(str2)) {
                    z4 = true;
                } else if (SpecialButton.FN.key.equals(str2)) {
                    z5 = true;
                } else {
                    termuxTerminalExtraKeys.onTerminalExtraKeyButtonClick(str2, z2, z3, z4, z5);
                    z2 = false;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b9, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reload(com.termux.app.TermuxService.AnonymousClass1 r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L4
            goto Lbc
        L4:
            java.util.Map r0 = r8.mSpecialButtons
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            com.termux.app.extrakeys.SpecialButtonState r1 = (com.termux.app.extrakeys.SpecialButtonState) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.buttons = r2
            goto Le
        L22:
            r8.removeAllViews()
            java.lang.Object r9 = r9.this$0
            com.termux.app.extrakeys.ExtraKeyButton[][] r9 = (com.termux.app.extrakeys.ExtraKeyButton[][]) r9
            int r0 = r9.length
            r8.setRowCount(r0)
            int r0 = r9.length
            r1 = 0
            r2 = r1
            r3 = r2
        L31:
            if (r2 >= r0) goto L3d
            r4 = r9[r2]
            int r4 = r4.length
            int r3 = java.lang.Math.max(r3, r4)
            int r2 = r2 + 1
            goto L31
        L3d:
            r8.setColumnCount(r3)
            r0 = r1
        L41:
            int r2 = r9.length
            if (r0 >= r2) goto Lbc
            r2 = r1
        L45:
            r3 = r9[r0]
            int r4 = r3.length
            if (r2 >= r4) goto Lb9
            r3 = r3[r2]
            java.util.Set r4 = r8.mSpecialButtonsKeys
            java.lang.Object r5 = r3.key
            java.lang.String r5 = (java.lang.String) r5
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L64
            java.lang.Object r4 = r3.key
            java.lang.String r4 = (java.lang.String) r4
            r5 = 1
            com.google.android.material.button.MaterialButton r4 = r8.createSpecialButton(r4, r5)
            if (r4 != 0) goto L71
            goto Lbc
        L64:
            com.google.android.material.button.MaterialButton r4 = new com.google.android.material.button.MaterialButton
            android.content.Context r5 = r8.getContext()
            r6 = 0
            r7 = 16843567(0x101032f, float:2.3695842E-38)
            r4.<init>(r5, r6, r7)
        L71:
            java.lang.Object r5 = r3.display
            java.lang.String r5 = (java.lang.String) r5
            r4.setText(r5)
            r5 = -1
            r4.setTextColor(r5)
            boolean r5 = r8.mButtonTextAllCaps
            r4.setAllCaps(r5)
            r4.setPadding(r1, r1, r1, r1)
            com.termux.app.extrakeys.ExtraKeysView$$ExternalSyntheticLambda3 r5 = new com.termux.app.extrakeys.ExtraKeysView$$ExternalSyntheticLambda3
            r5.<init>()
            r4.setOnClickListener(r5)
            com.termux.app.extrakeys.ExtraKeysView$$ExternalSyntheticLambda4 r5 = new com.termux.app.extrakeys.ExtraKeysView$$ExternalSyntheticLambda4
            r5.<init>()
            r4.setOnTouchListener(r5)
            android.widget.GridLayout$LayoutParams r3 = new android.widget.GridLayout$LayoutParams
            r3.<init>()
            r3.width = r1
            r3.height = r1
            r3.setMargins(r1, r1, r1, r1)
            android.widget.GridLayout$Alignment r5 = android.widget.GridLayout.FILL
            r6 = 1065353216(0x3f800000, float:1.0)
            android.widget.GridLayout$Spec r7 = android.widget.GridLayout.spec(r2, r5, r6)
            r3.columnSpec = r7
            android.widget.GridLayout$Spec r5 = android.widget.GridLayout.spec(r0, r5, r6)
            r3.rowSpec = r5
            r4.setLayoutParams(r3)
            r8.addView(r4)
            int r2 = r2 + 1
            goto L45
        Lb9:
            int r0 = r0 + 1
            goto L41
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.extrakeys.ExtraKeysView.reload(com.termux.app.TermuxService$1):void");
    }

    public void setButtonTextAllCaps(boolean z) {
        this.mButtonTextAllCaps = z;
    }

    public void setLongPressRepeatDelay(int i) {
        int i2 = this.mLongPressRepeatDelay;
        if (i2 < 5 || i2 > 2000) {
            this.mLongPressRepeatDelay = 80;
        } else {
            this.mLongPressRepeatDelay = i;
        }
    }

    public void setLongPressTimeout(int i) {
        if (i < 200 || i > 3000) {
            this.mLongPressTimeout = 400;
        } else {
            this.mLongPressTimeout = i;
        }
    }

    public void setRepetitiveKeys(List<String> list) {
        this.mRepetitiveKeys = list;
    }

    public void setSpecialButtons(Map<SpecialButton, SpecialButtonState> map) {
        this.mSpecialButtons = map;
        this.mSpecialButtonsKeys = (Set) map.keySet().stream().map(new TermuxBootReceiver$$ExternalSyntheticLambda0(6)).collect(Collectors.toSet());
    }

    public final void stopScheduledExecutors() {
        Handler handler;
        ScheduledExecutorService scheduledExecutorService = this.mScheduledExecutor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.mScheduledExecutor = null;
        }
        CallbackWrapper$1 callbackWrapper$1 = this.mSpecialButtonsLongHoldRunnable;
        if (callbackWrapper$1 == null || (handler = this.mHandler) == null) {
            return;
        }
        handler.removeCallbacks(callbackWrapper$1);
        this.mSpecialButtonsLongHoldRunnable = null;
    }
}
