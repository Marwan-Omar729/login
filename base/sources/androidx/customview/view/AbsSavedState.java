package androidx.customview.view;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbsSavedState implements Parcelable {
    public final Parcelable mSuperState;
    public static final AnonymousClass1 EMPTY_STATE = new AnonymousClass1();
    public static final Parcelable.Creator<AbsSavedState> CREATOR = new AnonymousClass2(0);

    /* JADX INFO: renamed from: androidx.customview.view.AbsSavedState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends AbsSavedState {
    }

    public AbsSavedState(Parcelable parcelable) {
        if (parcelable != null) {
            this.mSuperState = parcelable == EMPTY_STATE ? null : parcelable;
        } else {
            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mSuperState, i);
    }

    public AbsSavedState() {
        this.mSuperState = null;
    }

    public AbsSavedState(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.mSuperState = parcelable == null ? EMPTY_STATE : parcelable;
    }

    /* JADX INFO: renamed from: androidx.customview.view.AbsSavedState$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass2 implements Parcelable.ClassLoaderCreator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
            switch (this.$r8$classId) {
                case 0:
                    if (parcel.readParcelable(classLoader) == null) {
                        return AbsSavedState.EMPTY_STATE;
                    }
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("superState must be null");
                    return null;
                case 1:
                    return new Toolbar.SavedState(parcel, classLoader);
                case 2:
                    return new CoordinatorLayout.SavedState(parcel, classLoader);
                case 3:
                    return new DrawerLayout.SavedState(parcel, classLoader);
                case 4:
                    return new ViewPager.SavedState(parcel, classLoader);
                case 5:
                    return new BottomSheetBehavior.SavedState(parcel, classLoader);
                case 6:
                    return new MaterialButton.SavedState(parcel, classLoader);
                default:
                    return new SideSheetBehavior.SavedState(parcel, classLoader);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new AbsSavedState[i];
                case 1:
                    return new Toolbar.SavedState[i];
                case 2:
                    return new CoordinatorLayout.SavedState[i];
                case 3:
                    return new DrawerLayout.SavedState[i];
                case 4:
                    return new ViewPager.SavedState[i];
                case 5:
                    return new BottomSheetBehavior.SavedState[i];
                case 6:
                    return new MaterialButton.SavedState[i];
                default:
                    return new SideSheetBehavior.SavedState[i];
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            switch (this.$r8$classId) {
                case 0:
                    if (parcel.readParcelable(null) == null) {
                        return AbsSavedState.EMPTY_STATE;
                    }
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m$1("superState must be null");
                    return null;
                case 1:
                    return new Toolbar.SavedState(parcel, null);
                case 2:
                    return new CoordinatorLayout.SavedState(parcel, null);
                case 3:
                    return new DrawerLayout.SavedState(parcel, null);
                case 4:
                    return new ViewPager.SavedState(parcel, null);
                case 5:
                    return new BottomSheetBehavior.SavedState(parcel, null);
                case 6:
                    return new MaterialButton.SavedState(parcel, null);
                default:
                    return new SideSheetBehavior.SavedState(parcel, null);
            }
        }
    }
}
