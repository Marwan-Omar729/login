package com.google.android.material.motion;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import androidx.activity.BackEventCompat;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class MaterialBackOrchestrator$Api34BackCallbackDelegate extends MaterialBackOrchestrator$Api33BackCallbackDelegate {
    @Override // com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate
    public final OnBackInvokedCallback createOnBackInvokedCallback(final MaterialBackHandler materialBackHandler) {
        return new OnBackAnimationCallback() { // from class: com.google.android.material.motion.MaterialBackOrchestrator$Api34BackCallbackDelegate.1
            public final void onBackCancelled() {
                if (MaterialBackOrchestrator$Api34BackCallbackDelegate.this.onBackInvokedCallback != null) {
                    materialBackHandler.cancelBackProgress();
                }
            }

            public final void onBackInvoked() {
                materialBackHandler.handleBackInvoked();
            }

            public final void onBackProgressed(BackEvent backEvent) {
                if (MaterialBackOrchestrator$Api34BackCallbackDelegate.this.onBackInvokedCallback != null) {
                    materialBackHandler.updateBackProgress(new BackEventCompat(backEvent));
                }
            }

            public final void onBackStarted(BackEvent backEvent) {
                if (MaterialBackOrchestrator$Api34BackCallbackDelegate.this.onBackInvokedCallback != null) {
                    materialBackHandler.startBackProgress(new BackEventCompat(backEvent));
                }
            }
        };
    }
}
