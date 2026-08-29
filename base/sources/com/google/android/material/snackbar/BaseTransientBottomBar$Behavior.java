package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.collection.internal.Lock;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.termux.app.TermuxService;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {
    public final Lock delegate;

    public BaseTransientBottomBar$Behavior() {
        Lock lock = new Lock(22);
        this.alphaStartSwipeDistance = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.alphaEndSwipeDistance = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.swipeDirection = 0;
        this.delegate = lock;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean canSwipeDismissView() {
        this.delegate.getClass();
        return false;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.delegate.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (TermuxService.AnonymousClass1.snackbarManager == null) {
                    TermuxService.AnonymousClass1.snackbarManager = new TermuxService.AnonymousClass1(26);
                }
                synchronized (TermuxService.AnonymousClass1.snackbarManager.this$0) {
                }
            }
        } else if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (TermuxService.AnonymousClass1.snackbarManager == null) {
                TermuxService.AnonymousClass1.snackbarManager = new TermuxService.AnonymousClass1(26);
            }
            synchronized (TermuxService.AnonymousClass1.snackbarManager.this$0) {
            }
        }
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }
}
