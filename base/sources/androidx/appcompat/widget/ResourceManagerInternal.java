package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.collection.ArraySetKt;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SparseArrayCompat;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.termux.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ResourceManagerInternal {
    public static ResourceManagerInternal INSTANCE;
    public final WeakHashMap mDrawableCaches = new WeakHashMap(0);
    public boolean mHasCheckedVectorDrawableSetup;
    public AppCompatDrawableManager.AnonymousClass1 mHooks;
    public WeakHashMap mTintLists;
    public TypedValue mTypedValue;
    public static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    public static final ColorFilterLruCache COLOR_FILTER_CACHE = new ColorFilterLruCache(6);

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class ColorFilterLruCache extends LruCache {
    }

    public static synchronized ResourceManagerInternal get() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new ResourceManagerInternal();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        ColorFilterLruCache colorFilterLruCache = COLOR_FILTER_CACHE;
        colorFilterLruCache.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) colorFilterLruCache.get(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final void addTintListToCache(Context context, int i, ColorStateList colorStateList) {
        if (this.mTintLists == null) {
            this.mTintLists = new WeakHashMap();
        }
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.mTintLists.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat();
            this.mTintLists.put(context, sparseArrayCompat);
        }
        int i2 = sparseArrayCompat.size;
        if (i2 != 0) {
            int[] iArr = sparseArrayCompat.keys;
            if (i <= iArr[i2 - 1]) {
                int iBinarySearch = ContainerHelpersKt.binarySearch(i2, i, iArr);
                if (iBinarySearch >= 0) {
                    sparseArrayCompat.values[iBinarySearch] = colorStateList;
                    return;
                }
                int i3 = ~iBinarySearch;
                int i4 = sparseArrayCompat.size;
                if (i3 < i4) {
                    Object[] objArr = sparseArrayCompat.values;
                    if (objArr[i3] == ArraySetKt.DELETED$1) {
                        sparseArrayCompat.keys[i3] = i;
                        objArr[i3] = colorStateList;
                        return;
                    }
                }
                if (i4 >= sparseArrayCompat.keys.length) {
                    int i5 = (i4 + 1) * 4;
                    int i6 = 4;
                    while (true) {
                        if (i6 >= 32) {
                            break;
                        }
                        int i7 = (1 << i6) - 12;
                        if (i5 <= i7) {
                            i5 = i7;
                            break;
                        }
                        i6++;
                    }
                    int i8 = i5 / 4;
                    sparseArrayCompat.keys = Arrays.copyOf(sparseArrayCompat.keys, i8);
                    sparseArrayCompat.values = Arrays.copyOf(sparseArrayCompat.values, i8);
                }
                int i9 = sparseArrayCompat.size;
                if (i9 - i3 != 0) {
                    int[] iArr2 = sparseArrayCompat.keys;
                    int i10 = i3 + 1;
                    ArraysKt___ArraysJvmKt.copyInto(i10, i3, i9, iArr2, iArr2);
                    Object[] objArr2 = sparseArrayCompat.values;
                    ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i10, i3, sparseArrayCompat.size);
                }
                sparseArrayCompat.keys[i3] = i;
                sparseArrayCompat.values[i3] = colorStateList;
                sparseArrayCompat.size++;
                return;
            }
        }
        if (i2 >= sparseArrayCompat.keys.length) {
            int i11 = (i2 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            sparseArrayCompat.keys = Arrays.copyOf(sparseArrayCompat.keys, i14);
            sparseArrayCompat.values = Arrays.copyOf(sparseArrayCompat.values, i14);
        }
        sparseArrayCompat.keys[i2] = i;
        sparseArrayCompat.values[i2] = colorStateList;
        sparseArrayCompat.size = i2 + 1;
    }

    public final Drawable createDrawableIfNeeded(Context context, int i) {
        LayerDrawable ratingBarLayerDrawable;
        Object obj;
        Drawable drawableNewDrawable;
        int i2;
        if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
        }
        TypedValue typedValue = this.mTypedValue;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            LongSparseArray longSparseArray = (LongSparseArray) this.mDrawableCaches.get(context);
            ratingBarLayerDrawable = null;
            if (longSparseArray != null) {
                int iBinarySearch = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j);
                if (iBinarySearch < 0 || (obj = longSparseArray.values[iBinarySearch]) == ArraySetKt.DELETED) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        int iBinarySearch2 = ContainerHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j);
                        if (iBinarySearch2 >= 0) {
                            Object[] objArr = longSparseArray.values;
                            Object obj2 = objArr[iBinarySearch2];
                            Object obj3 = ArraySetKt.DELETED;
                            if (obj2 != obj3) {
                                objArr[iBinarySearch2] = obj3;
                                longSparseArray.garbage = true;
                            }
                        }
                    }
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.mHooks != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                ratingBarLayerDrawable = new LayerDrawable(new Drawable[]{getDrawable(context, R.drawable.abc_cab_background_internal_bg), getDrawable(context, 2131165241)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                ratingBarLayerDrawable = AppCompatDrawableManager.AnonymousClass1.getRatingBarLayerDrawable(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                ratingBarLayerDrawable = AppCompatDrawableManager.AnonymousClass1.getRatingBarLayerDrawable(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                ratingBarLayerDrawable = AppCompatDrawableManager.AnonymousClass1.getRatingBarLayerDrawable(this, context, R.dimen.abc_star_small);
            }
        }
        if (ratingBarLayerDrawable == null) {
            return ratingBarLayerDrawable;
        }
        ratingBarLayerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = ratingBarLayerDrawable.getConstantState();
                if (constantState2 == null) {
                    return ratingBarLayerDrawable;
                }
                LongSparseArray longSparseArray2 = (LongSparseArray) this.mDrawableCaches.get(context);
                if (longSparseArray2 == null) {
                    longSparseArray2 = new LongSparseArray();
                    int i3 = 4;
                    while (true) {
                        i2 = 80;
                        if (i3 >= 32) {
                            break;
                        }
                        int i4 = (1 << i3) - 12;
                        if (80 <= i4) {
                            i2 = i4;
                            break;
                        }
                        i3++;
                    }
                    int i5 = i2 / 8;
                    longSparseArray2.keys = new long[i5];
                    longSparseArray2.values = new Object[i5];
                    this.mDrawableCaches.put(context, longSparseArray2);
                }
                longSparseArray2.put(j, new WeakReference(constantState2));
                return ratingBarLayerDrawable;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable getDrawable(Context context, int i, boolean z) {
        Drawable drawableCreateDrawableIfNeeded;
        try {
            if (!this.mHasCheckedVectorDrawableSetup) {
                this.mHasCheckedVectorDrawableSetup = true;
                Drawable drawable = getDrawable(context, R.drawable.abc_vector_test);
                if (drawable == null || (!(drawable instanceof VectorDrawableCompat) && !"android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName()))) {
                    this.mHasCheckedVectorDrawableSetup = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableCreateDrawableIfNeeded = createDrawableIfNeeded(context, i);
            if (drawableCreateDrawableIfNeeded == null) {
                drawableCreateDrawableIfNeeded = context.getDrawable(i);
            }
            if (drawableCreateDrawableIfNeeded != null) {
                drawableCreateDrawableIfNeeded = tintDrawable(context, i, z, drawableCreateDrawableIfNeeded);
            }
            if (drawableCreateDrawableIfNeeded != null) {
                DrawableUtils.fixDrawable(drawableCreateDrawableIfNeeded);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableCreateDrawableIfNeeded;
    }

    public final synchronized ColorStateList getTintList(Context context, int i) {
        ColorStateList colorStateList;
        SparseArrayCompat sparseArrayCompat;
        Object obj;
        WeakHashMap weakHashMap = this.mTintLists;
        ColorStateList tintListForDrawableRes = null;
        if (weakHashMap == null || (sparseArrayCompat = (SparseArrayCompat) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.size, i, sparseArrayCompat.keys);
            if (iBinarySearch < 0 || (obj = sparseArrayCompat.values[iBinarySearch]) == ArraySetKt.DELETED$1) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            AppCompatDrawableManager.AnonymousClass1 anonymousClass1 = this.mHooks;
            if (anonymousClass1 != null) {
                tintListForDrawableRes = anonymousClass1.getTintListForDrawableRes(context, i);
            }
            if (tintListForDrawableRes != null) {
                addTintListToCache(context, i, tintListForDrawableRes);
            }
            colorStateList = tintListForDrawableRes;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable tintDrawable(android.content.Context r9, int r10, boolean r11, android.graphics.drawable.Drawable r12) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ResourceManagerInternal.tintDrawable(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable getDrawable(Context context, int i) {
        return getDrawable(context, i, false);
    }
}
