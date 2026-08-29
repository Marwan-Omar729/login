package androidx.savedstate;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.ViewCompat;
import androidx.tracing.Trace;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateRegistry {
    public boolean attached;
    public final Object components;
    public boolean isAllowingSavingState;
    public boolean isRestored;
    public Object recreatorProvider;
    public Parcelable restoredState;

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public interface AutoRecreated {
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public interface SavedStateProvider {
        Bundle saveState();
    }

    public /* synthetic */ SavedStateRegistry(TextView textView) {
        this.restoredState = null;
        this.recreatorProvider = null;
        this.attached = false;
        this.isRestored = false;
        this.components = textView;
    }

    public void applyButtonTint() {
        CompoundButton compoundButton = (CompoundButton) this.components;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.attached || this.isRestored) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.attached) {
                    drawableMutate.setTintList((ColorStateList) this.restoredState);
                }
                if (this.isRestored) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.recreatorProvider);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void applyCheckMarkTint() {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) this.components;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.attached || this.isRestored) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.attached) {
                    drawableMutate.setTintList((ColorStateList) this.restoredState);
                }
                if (this.isRestored) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.recreatorProvider);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public Bundle consumeRestoredStateForKey(String str) {
        if (!this.isRestored) {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = (Bundle) this.restoredState;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.restoredState;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.restoredState;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.restoredState = null;
        return bundle2;
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.components;
        Context context = compoundButton.getContext();
        int[] iArr = R$styleable.CompoundButton;
        MenuHostHelper menuHostHelperObtainStyledAttributes = MenuHostHelper.obtainStyledAttributes(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) menuHostHelperObtainStyledAttributes.mMenuProviders;
        Context context2 = compoundButton.getContext();
        TypedArray typedArray2 = (TypedArray) menuHostHelperObtainStyledAttributes.mMenuProviders;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api29Impl.saveAttributeDataForStyleable(compoundButton, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(Trace.getDrawable(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(Trace.getDrawable(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(Trace.getDrawable(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(menuHostHelperObtainStyledAttributes.getColorStateList(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(DrawableUtils.parseTintMode(typedArray.getInt(3, -1), null));
            }
            menuHostHelperObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            menuHostHelperObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void registerSavedStateProvider(String str, SavedStateProvider savedStateProvider) {
        Object obj;
        SafeIterableMap safeIterableMap = (SafeIterableMap) this.components;
        SafeIterableMap.Entry entry = safeIterableMap.get(str);
        if (entry != null) {
            obj = entry.mValue;
        } else {
            SafeIterableMap.Entry entry2 = new SafeIterableMap.Entry(str, savedStateProvider);
            safeIterableMap.mSize++;
            SafeIterableMap.Entry entry3 = safeIterableMap.mEnd;
            if (entry3 == null) {
                safeIterableMap.mStart = entry2;
                safeIterableMap.mEnd = entry2;
            } else {
                entry3.mNext = entry2;
                entry2.mPrevious = entry3;
                safeIterableMap.mEnd = entry2;
            }
            obj = null;
        }
        if (((SavedStateProvider) obj) == null) {
            return;
        }
        DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("SavedStateProvider with the given key is already registered");
    }

    public SavedStateRegistry() {
        this.components = new SafeIterableMap();
        this.isAllowingSavingState = true;
    }
}
