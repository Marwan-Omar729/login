package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.internal.Lock;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat$Impl35;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.termux.R;
import com.termux.app.TermuxService;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetDialog extends AppCompatDialog {
    public MenuHostHelper backOrchestrator;
    public BottomSheetBehavior behavior;
    public FrameLayout bottomSheet;
    public final AnonymousClass5 bottomSheetCallback;
    public boolean cancelable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public FrameLayout container;
    public CoordinatorLayout coordinator;
    public EdgeToEdgeCallback edgeToEdgeCallback;
    public final boolean edgeToEdgeEnabled;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass4 implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class EdgeToEdgeCallback extends BottomSheetBehavior.BottomSheetCallback {
        public final WindowInsetsCompat insetsCompat;
        public final Boolean lightBottomSheet;
        public boolean lightStatusBar;
        public Window window;

        public EdgeToEdgeCallback(View view, WindowInsetsCompat windowInsetsCompat) {
            this.insetsCompat = windowInsetsCompat;
            MaterialShapeDrawable materialShapeDrawable = BottomSheetBehavior.from(view).materialShapeDrawable;
            ColorStateList backgroundTintList = materialShapeDrawable != null ? materialShapeDrawable.drawableState.fillColor : view.getBackgroundTintList();
            boolean z = false;
            if (backgroundTintList != null) {
                int defaultColor = backgroundTintList.getDefaultColor();
                if (defaultColor != 0 && ColorUtils.calculateLuminance(defaultColor) > 0.5d) {
                    z = true;
                }
                this.lightBottomSheet = Boolean.valueOf(z);
                return;
            }
            Drawable background = view.getBackground();
            ColorStateList colorStateListValueOf = background instanceof ColorDrawable ? ColorStateList.valueOf(((ColorDrawable) background).getColor()) : background instanceof ColorStateListDrawable ? ((ColorStateListDrawable) background).getColorStateList() : null;
            Integer numValueOf = colorStateListValueOf != null ? Integer.valueOf(colorStateListValueOf.getDefaultColor()) : null;
            if (numValueOf == null) {
                this.lightBottomSheet = null;
                return;
            }
            int iIntValue = numValueOf.intValue();
            if (iIntValue != 0 && ColorUtils.calculateLuminance(iIntValue) > 0.5d) {
                z = true;
            }
            this.lightBottomSheet = Boolean.valueOf(z);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onLayout(View view) {
            setPaddingForPosition(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view) {
            setPaddingForPosition(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View view, int i) {
            setPaddingForPosition(view);
        }

        public final void setPaddingForPosition(View view) {
            int top = view.getTop();
            WindowInsetsCompat windowInsetsCompat = this.insetsCompat;
            if (top < windowInsetsCompat.getSystemWindowInsetTop()) {
                Window window = this.window;
                if (window != null) {
                    Boolean bool = this.lightBottomSheet;
                    boolean zBooleanValue = bool == null ? this.lightStatusBar : bool.booleanValue();
                    Lock lock = new Lock(window.getDecorView());
                    (Build.VERSION.SDK_INT >= 35 ? new WindowInsetsControllerCompat$Impl35(window, lock) : new ViewPager.AnonymousClass4(window, lock)).setAppearanceLightStatusBars(zBooleanValue);
                }
                view.setPadding(view.getPaddingLeft(), windowInsetsCompat.getSystemWindowInsetTop() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.window;
                if (window2 != null) {
                    boolean z = this.lightStatusBar;
                    Lock lock2 = new Lock(window2.getDecorView());
                    (Build.VERSION.SDK_INT >= 35 ? new WindowInsetsControllerCompat$Impl35(window2, lock2) : new ViewPager.AnonymousClass4(window2, lock2)).setAppearanceLightStatusBars(z);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public final void setWindow(Window window) {
            if (this.window == window) {
                return;
            }
            this.window = window;
            if (window != null) {
                Lock lock = new Lock(window.getDecorView());
                this.lightStatusBar = (Build.VERSION.SDK_INT >= 35 ? new WindowInsetsControllerCompat$Impl35(window, lock) : new ViewPager.AnonymousClass4(window, lock)).isAppearanceLightStatusBars();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.material.bottomsheet.BottomSheetDialog$5] */
    public BottomSheetDialog(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            i = context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i);
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: com.google.android.material.bottomsheet.BottomSheetDialog.5
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View view, int i2) {
                if (i2 == 5) {
                    BottomSheetDialog.this.cancel();
                }
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View view) {
            }
        };
        getDelegate().requestWindowFeature(1);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        this.edgeToEdgeEnabled = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.behavior == null) {
            ensureContainerAndBehavior();
        }
        super.cancel();
    }

    public final void ensureContainerAndBehavior() {
        if (this.container == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.container = frameLayout;
            this.coordinator = (CoordinatorLayout) this.container.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.container.findViewById(R.id.design_bottom_sheet);
            this.bottomSheet = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout2);
            this.behavior = bottomSheetBehaviorFrom;
            ArrayList arrayList = bottomSheetBehaviorFrom.callbacks;
            AnonymousClass5 anonymousClass5 = this.bottomSheetCallback;
            if (!arrayList.contains(anonymousClass5)) {
                arrayList.add(anonymousClass5);
            }
            this.behavior.setHideable(this.cancelable);
            this.backOrchestrator = new MenuHostHelper(this.behavior, this.bottomSheet);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    @Override // android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r6 = this;
            super.onAttachedToWindow()
            android.view.Window r0 = r6.getWindow()
            r1 = 0
            if (r0 == 0) goto L5d
            boolean r2 = r6.edgeToEdgeEnabled
            r3 = 35
            if (r2 == 0) goto L24
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 >= r3) goto L19
            int r2 = r0.getNavigationBarColor()
            goto L1a
        L19:
            r2 = r1
        L1a:
            int r2 = android.graphics.Color.alpha(r2)
            r4 = 255(0xff, float:3.57E-43)
            if (r2 >= r4) goto L24
            r2 = 1
            goto L25
        L24:
            r2 = r1
        L25:
            android.widget.FrameLayout r4 = r6.container
            if (r4 == 0) goto L2e
            r5 = r2 ^ 1
            r4.setFitsSystemWindows(r5)
        L2e:
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r6.coordinator
            if (r4 == 0) goto L37
            r5 = r2 ^ 1
            r4.setFitsSystemWindows(r5)
        L37:
            r4 = r2 ^ 1
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r3) goto L41
            r0.setDecorFitsSystemWindows(r4)
            goto L56
        L41:
            android.view.View r3 = r0.getDecorView()
            int r5 = r3.getSystemUiVisibility()
            if (r2 != 0) goto L4e
            r2 = r5 & (-257(0xfffffffffffffeff, float:NaN))
            goto L50
        L4e:
            r2 = r5 | 256(0x100, float:3.59E-43)
        L50:
            r3.setSystemUiVisibility(r2)
            r0.setDecorFitsSystemWindows(r4)
        L56:
            com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback r2 = r6.edgeToEdgeCallback
            if (r2 == 0) goto L5d
            r2.setWindow(r0)
        L5d:
            androidx.core.view.MenuHostHelper r0 = r6.backOrchestrator
            if (r0 != 0) goto L62
            goto L7d
        L62:
            java.lang.Object r2 = r0.mProviderToLifecycleContainers
            android.view.View r2 = (android.view.View) r2
            boolean r6 = r6.cancelable
            java.lang.Object r3 = r0.mOnInvalidateMenuCallback
            com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate r3 = (com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate) r3
            if (r6 == 0) goto L78
            if (r3 == 0) goto L7d
            java.lang.Object r6 = r0.mMenuProviders
            com.google.android.material.motion.MaterialBackHandler r6 = (com.google.android.material.motion.MaterialBackHandler) r6
            r3.startListeningForBackCallbacks(r6, r2, r1)
            return
        L78:
            if (r3 == 0) goto L7d
            r3.stopListeningForBackCallbacks(r2)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetDialog.onAttachedToWindow():void");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(0);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        MaterialBackOrchestrator$Api33BackCallbackDelegate materialBackOrchestrator$Api33BackCallbackDelegate;
        EdgeToEdgeCallback edgeToEdgeCallback = this.edgeToEdgeCallback;
        if (edgeToEdgeCallback != null) {
            edgeToEdgeCallback.setWindow(null);
        }
        MenuHostHelper menuHostHelper = this.backOrchestrator;
        if (menuHostHelper == null || (materialBackOrchestrator$Api33BackCallbackDelegate = (MaterialBackOrchestrator$Api33BackCallbackDelegate) menuHostHelper.mOnInvalidateMenuCallback) == null) {
            return;
        }
        materialBackOrchestrator$Api33BackCallbackDelegate.stopListeningForBackCallbacks((View) menuHostHelper.mProviderToLifecycleContainers);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior == null || bottomSheetBehavior.state != 5) {
            return;
        }
        bottomSheetBehavior.setState(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        MenuHostHelper menuHostHelper;
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            BottomSheetBehavior bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z);
            }
            if (getWindow() == null || (menuHostHelper = this.backOrchestrator) == null) {
                return;
            }
            View view = (View) menuHostHelper.mProviderToLifecycleContainers;
            boolean z2 = this.cancelable;
            MaterialBackOrchestrator$Api33BackCallbackDelegate materialBackOrchestrator$Api33BackCallbackDelegate = (MaterialBackOrchestrator$Api33BackCallbackDelegate) menuHostHelper.mOnInvalidateMenuCallback;
            if (z2) {
                if (materialBackOrchestrator$Api33BackCallbackDelegate != null) {
                    materialBackOrchestrator$Api33BackCallbackDelegate.startListeningForBackCallbacks((MaterialBackHandler) menuHostHelper.mMenuProviders, view, false);
                }
            } else if (materialBackOrchestrator$Api33BackCallbackDelegate != null) {
                materialBackOrchestrator$Api33BackCallbackDelegate.stopListeningForBackCallbacks(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(view, 0, null));
    }

    public final FrameLayout wrapInBottomSheet(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ensureContainerAndBehavior();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.container.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.edgeToEdgeEnabled) {
            FrameLayout frameLayout = this.container;
            TermuxService.AnonymousClass1 anonymousClass1 = new TermuxService.AnonymousClass1(25, this);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(frameLayout, anonymousClass1);
        }
        this.bottomSheet.removeAllViews();
        FrameLayout frameLayout2 = this.bottomSheet;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new Toolbar.AnonymousClass4(3, this));
        ViewCompat.setAccessibilityDelegate(this.bottomSheet, new ViewPager.MyAccessibilityDelegate(this, 2));
        this.bottomSheet.setOnTouchListener(new AnonymousClass4());
        return this.container;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(null, i, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(view, 0, layoutParams));
    }
}
