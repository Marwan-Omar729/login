package com.termux.app.extrakeys;

import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class SpecialButtonState {
    public final ExtraKeysView mExtraKeysView;
    public boolean isCreated = false;
    public boolean isActive = false;
    public boolean isLocked = false;
    public ArrayList buttons = new ArrayList();

    public SpecialButtonState(ExtraKeysView extraKeysView) {
        this.mExtraKeysView = extraKeysView;
    }

    public final void setIsActive(boolean z) {
        int buttonTextColor;
        this.isActive = z;
        ArrayList arrayList = this.buttons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MaterialButton materialButton = (MaterialButton) obj;
            ExtraKeysView extraKeysView = this.mExtraKeysView;
            if (z) {
                Objects.requireNonNull(extraKeysView);
                buttonTextColor = -8331542;
            } else {
                buttonTextColor = extraKeysView.getButtonTextColor();
            }
            materialButton.setTextColor(buttonTextColor);
        }
    }
}
