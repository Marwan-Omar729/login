package androidx.dynamicanimation.animation;

import android.view.View;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.tracing.Trace;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class SpringAnimation {
    public static final DynamicAnimation$4 ALPHA;
    public static final DynamicAnimation$4 ROTATION;
    public static final DynamicAnimation$4 ROTATION_X;
    public static final DynamicAnimation$4 ROTATION_Y;
    public static final DynamicAnimation$4 SCALE_X;
    public static final DynamicAnimation$4 SCALE_Y;
    public boolean mEndRequested;
    public final float mMinVisibleChange;
    public float mPendingPosition;
    public final Trace mProperty;
    public SpringForce mSpring;
    public final MaterialShapeDrawable mTarget;
    public float mVelocity = 0.0f;
    public float mValue = Float.MAX_VALUE;
    public boolean mRunning = false;
    public long mLastFrameTime = 0;
    public final ArrayList mEndListeners = new ArrayList();
    public final ArrayList mUpdateListeners = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.dynamicanimation.animation.DynamicAnimation$4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.dynamicanimation.animation.DynamicAnimation$4] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.dynamicanimation.animation.DynamicAnimation$4] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.dynamicanimation.animation.DynamicAnimation$4] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.dynamicanimation.animation.DynamicAnimation$4] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.dynamicanimation.animation.DynamicAnimation$4] */
    static {
        final int i = 0;
        SCALE_X = new Trace() { // from class: androidx.dynamicanimation.animation.DynamicAnimation$4
            @Override // androidx.tracing.Trace
            public final float getValue(Object obj) {
                switch (i) {
                    case 0:
                        return ((View) obj).getScaleX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getScaleY();
                    case 3:
                        return ((View) obj).getRotation();
                    case 4:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.tracing.Trace
            public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
                switch (i) {
                    case 0:
                        ((View) materialShapeDrawable).setScaleX(f);
                        break;
                    case 1:
                        ((View) materialShapeDrawable).setAlpha(f);
                        break;
                    case 2:
                        ((View) materialShapeDrawable).setScaleY(f);
                        break;
                    case 3:
                        ((View) materialShapeDrawable).setRotation(f);
                        break;
                    case 4:
                        ((View) materialShapeDrawable).setRotationX(f);
                        break;
                    default:
                        ((View) materialShapeDrawable).setRotationY(f);
                        break;
                }
            }
        };
        final int i2 = 2;
        SCALE_Y = new Trace() { // from class: androidx.dynamicanimation.animation.DynamicAnimation$4
            @Override // androidx.tracing.Trace
            public final float getValue(Object obj) {
                switch (i2) {
                    case 0:
                        return ((View) obj).getScaleX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getScaleY();
                    case 3:
                        return ((View) obj).getRotation();
                    case 4:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.tracing.Trace
            public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
                switch (i2) {
                    case 0:
                        ((View) materialShapeDrawable).setScaleX(f);
                        break;
                    case 1:
                        ((View) materialShapeDrawable).setAlpha(f);
                        break;
                    case 2:
                        ((View) materialShapeDrawable).setScaleY(f);
                        break;
                    case 3:
                        ((View) materialShapeDrawable).setRotation(f);
                        break;
                    case 4:
                        ((View) materialShapeDrawable).setRotationX(f);
                        break;
                    default:
                        ((View) materialShapeDrawable).setRotationY(f);
                        break;
                }
            }
        };
        final int i3 = 3;
        ROTATION = new Trace() { // from class: androidx.dynamicanimation.animation.DynamicAnimation$4
            @Override // androidx.tracing.Trace
            public final float getValue(Object obj) {
                switch (i3) {
                    case 0:
                        return ((View) obj).getScaleX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getScaleY();
                    case 3:
                        return ((View) obj).getRotation();
                    case 4:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.tracing.Trace
            public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
                switch (i3) {
                    case 0:
                        ((View) materialShapeDrawable).setScaleX(f);
                        break;
                    case 1:
                        ((View) materialShapeDrawable).setAlpha(f);
                        break;
                    case 2:
                        ((View) materialShapeDrawable).setScaleY(f);
                        break;
                    case 3:
                        ((View) materialShapeDrawable).setRotation(f);
                        break;
                    case 4:
                        ((View) materialShapeDrawable).setRotationX(f);
                        break;
                    default:
                        ((View) materialShapeDrawable).setRotationY(f);
                        break;
                }
            }
        };
        final int i4 = 4;
        ROTATION_X = new Trace() { // from class: androidx.dynamicanimation.animation.DynamicAnimation$4
            @Override // androidx.tracing.Trace
            public final float getValue(Object obj) {
                switch (i4) {
                    case 0:
                        return ((View) obj).getScaleX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getScaleY();
                    case 3:
                        return ((View) obj).getRotation();
                    case 4:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.tracing.Trace
            public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
                switch (i4) {
                    case 0:
                        ((View) materialShapeDrawable).setScaleX(f);
                        break;
                    case 1:
                        ((View) materialShapeDrawable).setAlpha(f);
                        break;
                    case 2:
                        ((View) materialShapeDrawable).setScaleY(f);
                        break;
                    case 3:
                        ((View) materialShapeDrawable).setRotation(f);
                        break;
                    case 4:
                        ((View) materialShapeDrawable).setRotationX(f);
                        break;
                    default:
                        ((View) materialShapeDrawable).setRotationY(f);
                        break;
                }
            }
        };
        final int i5 = 5;
        ROTATION_Y = new Trace() { // from class: androidx.dynamicanimation.animation.DynamicAnimation$4
            @Override // androidx.tracing.Trace
            public final float getValue(Object obj) {
                switch (i5) {
                    case 0:
                        return ((View) obj).getScaleX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getScaleY();
                    case 3:
                        return ((View) obj).getRotation();
                    case 4:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.tracing.Trace
            public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
                switch (i5) {
                    case 0:
                        ((View) materialShapeDrawable).setScaleX(f);
                        break;
                    case 1:
                        ((View) materialShapeDrawable).setAlpha(f);
                        break;
                    case 2:
                        ((View) materialShapeDrawable).setScaleY(f);
                        break;
                    case 3:
                        ((View) materialShapeDrawable).setRotation(f);
                        break;
                    case 4:
                        ((View) materialShapeDrawable).setRotationX(f);
                        break;
                    default:
                        ((View) materialShapeDrawable).setRotationY(f);
                        break;
                }
            }
        };
        final int i6 = 1;
        ALPHA = new Trace() { // from class: androidx.dynamicanimation.animation.DynamicAnimation$4
            @Override // androidx.tracing.Trace
            public final float getValue(Object obj) {
                switch (i6) {
                    case 0:
                        return ((View) obj).getScaleX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getScaleY();
                    case 3:
                        return ((View) obj).getRotation();
                    case 4:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.tracing.Trace
            public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
                switch (i6) {
                    case 0:
                        ((View) materialShapeDrawable).setScaleX(f);
                        break;
                    case 1:
                        ((View) materialShapeDrawable).setAlpha(f);
                        break;
                    case 2:
                        ((View) materialShapeDrawable).setScaleY(f);
                        break;
                    case 3:
                        ((View) materialShapeDrawable).setRotation(f);
                        break;
                    case 4:
                        ((View) materialShapeDrawable).setRotationX(f);
                        break;
                    default:
                        ((View) materialShapeDrawable).setRotationY(f);
                        break;
                }
            }
        };
    }

    public SpringAnimation(MaterialShapeDrawable materialShapeDrawable, Trace trace) {
        this.mTarget = materialShapeDrawable;
        this.mProperty = trace;
        if (trace == ROTATION || trace == ROTATION_X || trace == ROTATION_Y) {
            this.mMinVisibleChange = 0.1f;
        } else if (trace == ALPHA) {
            this.mMinVisibleChange = 0.00390625f;
        } else if (trace == SCALE_X || trace == SCALE_Y) {
            this.mMinVisibleChange = 0.002f;
        } else {
            this.mMinVisibleChange = 1.0f;
        }
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
    }

    public static AnimationHandler getAnimationHandler() {
        ThreadLocal threadLocal = AnimationHandler.sAnimatorHandler;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler(new ViewPager.AnonymousClass4()));
        }
        return (AnimationHandler) threadLocal.get();
    }

    public final void setPropertyValue(float f) {
        this.mProperty.setValue(this.mTarget, f);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.mUpdateListeners;
            if (i >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i) != null) {
                arrayList.get(i).getClass();
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                return;
            }
            i++;
        }
    }
}
