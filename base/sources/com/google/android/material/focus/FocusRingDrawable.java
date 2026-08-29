package com.google.android.material.focus;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.animation.OvershootInterpolator;
import androidx.collection.internal.Lock;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearance;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import com.termux.app.TermuxTerminalSessionActivityClient;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class FocusRingDrawable extends DrawableWrapper {
    public static final ColorDrawable EMPTY_DRAWABLE = new ColorDrawable(0);
    public static final int[] FOCUSED_STATE_SET = {R.attr.state_focused, R.attr.state_window_focused};
    public static final OvershootInterpolator INTERPOLATOR = new OvershootInterpolator(4.0f);
    public static final AnonymousClass1 PROPERTY_INTERPOLATION = new AnonymousClass1("interpolation");
    public ObjectAnimator animator;
    public boolean focused;
    public float interpolation;
    public WeakReference materialShapeDrawable;
    public final Matrix matrix;
    public boolean mutated;
    public final Paint paint;
    public final ShapeAppearancePathProvider pathProvider;
    public boolean previousStateSetEmpty;
    public float shapeAppearanceCornerSize;
    public final Path shapeAppearancePath;
    public FocusRingState state;
    public final Path tmpPath;
    public final Rect tmpRect;
    public final RectF tmpRectF;

    /* JADX INFO: renamed from: com.google.android.material.focus.FocusRingDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((FocusRingDrawable) obj).interpolation);
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            FocusRingDrawable focusRingDrawable = (FocusRingDrawable) obj;
            focusRingDrawable.interpolation = f;
            focusRingDrawable.invalidateSelf();
        }
    }

    public FocusRingDrawable(FocusRingState focusRingState, Resources resources) {
        super(null);
        Paint paint = new Paint(1);
        this.paint = paint;
        this.tmpRectF = new RectF();
        this.tmpRect = new Rect();
        this.tmpPath = new Path();
        this.shapeAppearancePath = new Path();
        this.matrix = new Matrix();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.shapeAppearanceCornerSize = -1.0f;
        this.interpolation = 1.0f;
        this.focused = false;
        this.mutated = false;
        FocusRingState focusRingState2 = new FocusRingState(focusRingState);
        this.state = focusRingState2;
        Drawable.ConstantState constantState = focusRingState2.wrappedState;
        if (constantState != null) {
            setDrawable(resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
        }
        paint.setStyle(Paint.Style.STROKE);
        if (Float.isNaN(this.state.ringOuterStrokeWidth)) {
            return;
        }
        paint.setStrokeWidth(this.state.ringOuterStrokeWidth);
    }

    public static int getValueDataIfAttr(TypedArray typedArray, int i) {
        if (typedArray.getType(i) != 2) {
            return Integer.MIN_VALUE;
        }
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i, typedValue)) {
            return typedValue.data;
        }
        return Integer.MIN_VALUE;
    }

    public static float maybeResolveDimension(float f, Resources.Theme theme, int i, TypedArray typedArray, int i2, int i3) {
        if (!Float.isNaN(f)) {
            return f;
        }
        Resources resources = theme.getResources();
        if (i != Float.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i, typedValue, true)) {
                return typedValue.getDimension(resources.getDisplayMetrics());
            }
        }
        float dimension = typedArray.getDimension(i2, Float.NaN);
        if (!Float.isNaN(dimension)) {
            return dimension;
        }
        if (i3 == 0) {
            return Float.NaN;
        }
        return resources.getDimension(i3);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        init(theme);
    }

    public final void calculateBounds(RectF rectF) {
        Rect rect = this.state.ringCustomBounds;
        if (rect != null) {
            rectF.set(rect);
            return;
        }
        WeakReference weakReference = this.materialShapeDrawable;
        if (weakReference != null && weakReference.get() != null) {
            rectF.set(((MaterialShapeDrawable) this.materialShapeDrawable.get()).getBounds());
            return;
        }
        if (!(getDrawable() instanceof RippleDrawable)) {
            rectF.set(getBounds());
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) getDrawable();
        Rect rect2 = this.tmpRect;
        rippleDrawable.getHotspotBounds(rect2);
        int radius = rippleDrawable.getRadius();
        if (radius > 0) {
            rect2.inset(Math.max(0, (rect2.width() / 2) - radius), Math.max(0, (rect2.height() / 2) - radius));
        }
        rectF.set(rect2);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r11) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.focus.FocusRingDrawable.draw(android.graphics.Canvas):void");
    }

    public final void drawPath(Canvas canvas, Path path, float f, float f2, int i) {
        RectF rectF = this.tmpRectF;
        calculateBounds(rectF);
        float f3 = f * 2.0f;
        float fWidth = 1.0f - (f3 / rectF.width());
        float fHeight = 1.0f - (f3 / rectF.height());
        Matrix matrix = this.matrix;
        matrix.reset();
        matrix.postScale(fWidth, fHeight, rectF.centerX(), rectF.centerY());
        Path path2 = this.tmpPath;
        path.transform(matrix, path2);
        float f4 = f2 * this.interpolation;
        Paint paint = this.paint;
        paint.setStrokeWidth(f4);
        paint.setColor(i);
        canvas.drawPath(path2, paint);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        FocusRingState focusRingState = this.state;
        if (focusRingState.wrappedState == null) {
            return null;
        }
        focusRingState.mChangingConfigurations = getChangingConfigurations();
        return this.state;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean hasFocusStateSpecified() {
        try {
            if (super.hasFocusStateSpecified()) {
                return true;
            }
            return this.state.ringEnabled;
        } catch (NoSuchMethodError unused) {
            return this.state.ringEnabled;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = R$styleable.FocusRingDrawable;
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, iArr, 0, 0) : resources.obtainAttributes(attributeSet, iArr);
        this.state.ringEnabledAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 0);
        if (this.state.ringEnabledAttr == Integer.MIN_VALUE && typedArrayObtainStyledAttributes.hasValue(0)) {
            FocusRingState focusRingState = this.state;
            focusRingState.ringEnabled = typedArrayObtainStyledAttributes.getBoolean(0, focusRingState.ringEnabled);
            this.state.ringEnabledInflated = true;
        }
        this.state.ringOuterColorAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 5);
        FocusRingState focusRingState2 = this.state;
        if (focusRingState2.ringOuterColorAttr == Integer.MIN_VALUE) {
            focusRingState2.ringOuterColor = typedArrayObtainStyledAttributes.getColor(5, Integer.MIN_VALUE);
        }
        this.state.ringInnerColorAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 1);
        FocusRingState focusRingState3 = this.state;
        if (focusRingState3.ringInnerColorAttr == Integer.MIN_VALUE) {
            focusRingState3.ringInnerColor = typedArrayObtainStyledAttributes.getColor(1, Integer.MIN_VALUE);
        }
        this.state.ringOuterStrokeWidthAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 6);
        FocusRingState focusRingState4 = this.state;
        if (focusRingState4.ringOuterStrokeWidthAttr == Integer.MIN_VALUE) {
            focusRingState4.ringOuterStrokeWidth = typedArrayObtainStyledAttributes.getDimension(6, Float.NaN);
        }
        this.state.ringInnerStrokeWidthAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 3);
        FocusRingState focusRingState5 = this.state;
        if (focusRingState5.ringInnerStrokeWidthAttr == Integer.MIN_VALUE) {
            focusRingState5.ringInnerStrokeWidth = typedArrayObtainStyledAttributes.getDimension(3, Float.NaN);
        }
        this.state.ringInnerStrokeWidthAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 3);
        FocusRingState focusRingState6 = this.state;
        if (focusRingState6.ringInnerStrokeWidthAttr == Integer.MIN_VALUE) {
            focusRingState6.ringInnerStrokeWidth = typedArrayObtainStyledAttributes.getDimension(3, Float.NaN);
        }
        this.state.ringRadiusAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 7);
        FocusRingState focusRingState7 = this.state;
        if (focusRingState7.ringRadiusAttr == Integer.MIN_VALUE) {
            focusRingState7.ringRadius = typedArrayObtainStyledAttributes.getDimension(7, Float.NaN);
        }
        this.state.ringInsetAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 4);
        FocusRingState focusRingState8 = this.state;
        if (focusRingState8.ringInsetAttr == Integer.MIN_VALUE) {
            focusRingState8.ringInset = typedArrayObtainStyledAttributes.getDimension(4, Float.NaN);
        }
        this.state.ringInnerInsetAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 2);
        FocusRingState focusRingState9 = this.state;
        if (focusRingState9.ringInnerInsetAttr == Integer.MIN_VALUE) {
            focusRingState9.ringInnerInset = typedArrayObtainStyledAttributes.getDimension(2, Float.NaN);
        }
        this.state.ringShapeAppearanceAttr = getValueDataIfAttr(typedArrayObtainStyledAttributes, 8);
        this.state.ringShapeAppearanceResId = typedArrayObtainStyledAttributes.getType(8) == 1 ? typedArrayObtainStyledAttributes.getResourceId(8, Integer.MIN_VALUE) : Integer.MIN_VALUE;
        typedArrayObtainStyledAttributes.recycle();
        int depth = xmlPullParser.getDepth();
        Drawable drawableCreateFromXmlInner = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            } else if (next == 2) {
                drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableCreateFromXmlInner != null) {
            setDrawable(drawableCreateFromXmlInner);
            this.state.wrappedState = drawableCreateFromXmlInner.getConstantState();
        } else {
            ColorDrawable colorDrawable = EMPTY_DRAWABLE;
            setDrawable(colorDrawable);
            this.state.wrappedState = colorDrawable.getConstantState();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init(android.content.res.Resources.Theme r9) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.focus.FocusRingDrawable.init(android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        Drawable drawable = getDrawable();
        return drawable != null && drawable.isProjected();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return super.isStateful() || this.state.ringEnabled;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.animator = null;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.mutated && super.mutate() == this) {
            this.state = new FocusRingState(this.state);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.state.wrappedState = drawable.getConstantState();
            }
            this.mutated = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float[] cornerRadii;
        float cornerRadius;
        ShapeAppearanceModel shapeAppearanceModel;
        super.onBoundsChange(rect);
        FocusRingState focusRingState = this.state;
        if (focusRingState.ringEnabled) {
            ShapeAppearance shapeAppearance = focusRingState.ringShapeAppearance;
            if (shapeAppearance != null) {
                updateShapeAppearanceCornerSizeOrPath(shapeAppearance);
                return;
            }
            Drawable drawable = getDrawable();
            ShapeAppearance shapeAppearance2 = null;
            if (drawable instanceof ShapeDrawable) {
                Outline outline = new Outline();
                ((ShapeDrawable) drawable).getOutline(outline);
                if (outline.getRadius() > 0.0f) {
                    RoundedCornerTreatment roundedCornerTreatment = new RoundedCornerTreatment();
                    RoundedCornerTreatment roundedCornerTreatment2 = new RoundedCornerTreatment();
                    RoundedCornerTreatment roundedCornerTreatment3 = new RoundedCornerTreatment();
                    RoundedCornerTreatment roundedCornerTreatment4 = new RoundedCornerTreatment();
                    Lock lock = new Lock(1);
                    Lock lock2 = new Lock(1);
                    Lock lock3 = new Lock(1);
                    Lock lock4 = new Lock(1);
                    float radius = outline.getRadius();
                    AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(radius);
                    AbsoluteCornerSize absoluteCornerSize2 = new AbsoluteCornerSize(radius);
                    AbsoluteCornerSize absoluteCornerSize3 = new AbsoluteCornerSize(radius);
                    AbsoluteCornerSize absoluteCornerSize4 = new AbsoluteCornerSize(radius);
                    shapeAppearanceModel = new ShapeAppearanceModel();
                    shapeAppearanceModel.topLeftCorner = roundedCornerTreatment;
                    shapeAppearanceModel.topRightCorner = roundedCornerTreatment2;
                    shapeAppearanceModel.bottomRightCorner = roundedCornerTreatment3;
                    shapeAppearanceModel.bottomLeftCorner = roundedCornerTreatment4;
                    shapeAppearanceModel.topLeftCornerSize = absoluteCornerSize;
                    shapeAppearanceModel.topRightCornerSize = absoluteCornerSize2;
                    shapeAppearanceModel.bottomRightCornerSize = absoluteCornerSize3;
                    shapeAppearanceModel.bottomLeftCornerSize = absoluteCornerSize4;
                    shapeAppearanceModel.topEdge = lock;
                    shapeAppearanceModel.rightEdge = lock2;
                    shapeAppearanceModel.bottomEdge = lock3;
                    shapeAppearanceModel.leftEdge = lock4;
                    shapeAppearance2 = shapeAppearanceModel;
                }
            } else if (drawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                try {
                    cornerRadii = gradientDrawable.getCornerRadii();
                } catch (NullPointerException unused) {
                    cornerRadii = null;
                }
                if (cornerRadii != null) {
                    RoundedCornerTreatment roundedCornerTreatment5 = new RoundedCornerTreatment();
                    RoundedCornerTreatment roundedCornerTreatment6 = new RoundedCornerTreatment();
                    RoundedCornerTreatment roundedCornerTreatment7 = new RoundedCornerTreatment();
                    RoundedCornerTreatment roundedCornerTreatment8 = new RoundedCornerTreatment();
                    Lock lock5 = new Lock(1);
                    Lock lock6 = new Lock(1);
                    Lock lock7 = new Lock(1);
                    Lock lock8 = new Lock(1);
                    AbsoluteCornerSize absoluteCornerSize5 = new AbsoluteCornerSize(Math.min(cornerRadii[0], cornerRadii[1]));
                    AbsoluteCornerSize absoluteCornerSize6 = new AbsoluteCornerSize(Math.min(cornerRadii[2], cornerRadii[3]));
                    AbsoluteCornerSize absoluteCornerSize7 = new AbsoluteCornerSize(Math.min(cornerRadii[4], cornerRadii[5]));
                    AbsoluteCornerSize absoluteCornerSize8 = new AbsoluteCornerSize(Math.min(cornerRadii[6], cornerRadii[7]));
                    shapeAppearanceModel = new ShapeAppearanceModel();
                    shapeAppearanceModel.topLeftCorner = roundedCornerTreatment5;
                    shapeAppearanceModel.topRightCorner = roundedCornerTreatment6;
                    shapeAppearanceModel.bottomRightCorner = roundedCornerTreatment7;
                    shapeAppearanceModel.bottomLeftCorner = roundedCornerTreatment8;
                    shapeAppearanceModel.topLeftCornerSize = absoluteCornerSize5;
                    shapeAppearanceModel.topRightCornerSize = absoluteCornerSize6;
                    shapeAppearanceModel.bottomRightCornerSize = absoluteCornerSize7;
                    shapeAppearanceModel.bottomLeftCornerSize = absoluteCornerSize8;
                    shapeAppearanceModel.topEdge = lock5;
                    shapeAppearanceModel.rightEdge = lock6;
                    shapeAppearanceModel.bottomEdge = lock7;
                    shapeAppearanceModel.leftEdge = lock8;
                    shapeAppearance2 = shapeAppearanceModel;
                } else {
                    try {
                        cornerRadius = gradientDrawable.getCornerRadius();
                    } catch (NullPointerException unused2) {
                        cornerRadius = -1.0f;
                    }
                    if (cornerRadius > 0.0f) {
                        RoundedCornerTreatment roundedCornerTreatment9 = new RoundedCornerTreatment();
                        RoundedCornerTreatment roundedCornerTreatment10 = new RoundedCornerTreatment();
                        RoundedCornerTreatment roundedCornerTreatment11 = new RoundedCornerTreatment();
                        RoundedCornerTreatment roundedCornerTreatment12 = new RoundedCornerTreatment();
                        Lock lock9 = new Lock(1);
                        Lock lock10 = new Lock(1);
                        Lock lock11 = new Lock(1);
                        Lock lock12 = new Lock(1);
                        AbsoluteCornerSize absoluteCornerSize9 = new AbsoluteCornerSize(cornerRadius);
                        AbsoluteCornerSize absoluteCornerSize10 = new AbsoluteCornerSize(cornerRadius);
                        AbsoluteCornerSize absoluteCornerSize11 = new AbsoluteCornerSize(cornerRadius);
                        AbsoluteCornerSize absoluteCornerSize12 = new AbsoluteCornerSize(cornerRadius);
                        ShapeAppearanceModel shapeAppearanceModel2 = new ShapeAppearanceModel();
                        shapeAppearanceModel2.topLeftCorner = roundedCornerTreatment9;
                        shapeAppearanceModel2.topRightCorner = roundedCornerTreatment10;
                        shapeAppearanceModel2.bottomRightCorner = roundedCornerTreatment11;
                        shapeAppearanceModel2.bottomLeftCorner = roundedCornerTreatment12;
                        shapeAppearanceModel2.topLeftCornerSize = absoluteCornerSize9;
                        shapeAppearanceModel2.topRightCornerSize = absoluteCornerSize10;
                        shapeAppearanceModel2.bottomRightCornerSize = absoluteCornerSize11;
                        shapeAppearanceModel2.bottomLeftCornerSize = absoluteCornerSize12;
                        shapeAppearanceModel2.topEdge = lock9;
                        shapeAppearanceModel2.rightEdge = lock10;
                        shapeAppearanceModel2.bottomEdge = lock11;
                        shapeAppearanceModel2.leftEdge = lock12;
                        shapeAppearance2 = shapeAppearanceModel2;
                    }
                }
            }
            if (shapeAppearance2 != null) {
                updateShapeAppearanceCornerSizeOrPath(shapeAppearance2);
            } else {
                this.shapeAppearanceCornerSize = -1.0f;
                this.shapeAppearancePath.reset();
            }
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        FocusRingState focusRingState = this.state;
        if (!focusRingState.ringEnabled) {
            this.focused = false;
            return super.onStateChange(iArr);
        }
        boolean zStateSetMatches = StateSet.stateSetMatches(focusRingState.ringStateSet, iArr);
        boolean z = this.focused != zStateSetMatches;
        this.focused = zStateSetMatches;
        if (z && iArr.length > 0 && !this.previousStateSetEmpty) {
            ObjectAnimator objectAnimator = this.animator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.animator = null;
            }
            if (zStateSetMatches) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, PROPERTY_INTERPOLATION, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(INTERPOLATOR);
                objectAnimatorOfFloat.addListener(new ViewPropertyAnimatorCompat.AnonymousClass1(4, this));
                this.animator = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
            } else {
                this.interpolation = 1.0f;
            }
        }
        this.previousStateSetEmpty = iArr.length == 0;
        return super.onStateChange(iArr) || z;
    }

    public final void updateShapeAppearanceCornerSizeOrPath(ShapeAppearance shapeAppearance) {
        RectF rectF = this.tmpRectF;
        calculateBounds(rectF);
        ShapeAppearanceModel shapeForState = shapeAppearance.getShapeForState(FOCUSED_STATE_SET);
        boolean zIsRoundRect = shapeForState.isRoundRect(rectF);
        Path path = this.shapeAppearancePath;
        if (!zIsRoundRect) {
            this.pathProvider.calculatePath(shapeForState, null, 1.0f, rectF, null, path);
            this.shapeAppearanceCornerSize = -1.0f;
            return;
        }
        FocusRingState focusRingState = this.state;
        float f = ((focusRingState.ringOuterStrokeWidth / 2.0f) * this.interpolation) + focusRingState.ringInset;
        rectF.inset(f, f);
        this.shapeAppearanceCornerSize = shapeForState.topLeftCornerSize.getCornerSize(rectF);
        path.reset();
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class FocusRingState extends Drawable.ConstantState {
        public int mChangingConfigurations;
        public final Rect ringCustomBounds;
        public boolean ringEnabled;
        public int ringEnabledAttr;
        public boolean ringEnabledInflated;
        public int ringInnerColor;
        public int ringInnerColorAttr;
        public float ringInnerInset;
        public int ringInnerInsetAttr;
        public float ringInnerStrokeWidth;
        public int ringInnerStrokeWidthAttr;
        public float ringInset;
        public int ringInsetAttr;
        public int ringOuterColor;
        public int ringOuterColorAttr;
        public float ringOuterStrokeWidth;
        public int ringOuterStrokeWidthAttr;
        public float ringRadius;
        public int ringRadiusAttr;
        public ShapeAppearance ringShapeAppearance;
        public int ringShapeAppearanceAttr;
        public int ringShapeAppearanceResId;
        public int[] ringStateSet;
        public Drawable.ConstantState wrappedState;

        public FocusRingState(FocusRingState focusRingState) {
            this.mChangingConfigurations = 0;
            this.ringEnabled = false;
            this.ringEnabledAttr = Integer.MIN_VALUE;
            this.ringEnabledInflated = false;
            this.ringOuterColor = Integer.MIN_VALUE;
            this.ringOuterColorAttr = Integer.MIN_VALUE;
            this.ringInnerColor = Integer.MIN_VALUE;
            this.ringInnerColorAttr = Integer.MIN_VALUE;
            this.ringOuterStrokeWidth = Float.NaN;
            this.ringOuterStrokeWidthAttr = Integer.MIN_VALUE;
            this.ringInnerStrokeWidth = Float.NaN;
            this.ringInnerStrokeWidthAttr = Integer.MIN_VALUE;
            this.ringRadius = Float.NaN;
            this.ringRadiusAttr = Integer.MIN_VALUE;
            this.ringInset = Float.NaN;
            this.ringInsetAttr = Integer.MIN_VALUE;
            this.ringInnerInset = Float.NaN;
            this.ringInnerInsetAttr = Integer.MIN_VALUE;
            this.ringShapeAppearance = null;
            this.ringShapeAppearanceResId = Integer.MIN_VALUE;
            this.ringShapeAppearanceAttr = Integer.MIN_VALUE;
            this.ringCustomBounds = null;
            this.ringStateSet = FocusRingDrawable.FOCUSED_STATE_SET;
            if (focusRingState != null) {
                this.wrappedState = focusRingState.wrappedState;
                this.mChangingConfigurations = focusRingState.mChangingConfigurations;
                this.ringEnabled = focusRingState.ringEnabled;
                this.ringEnabledAttr = focusRingState.ringEnabledAttr;
                this.ringEnabledInflated = focusRingState.ringEnabledInflated;
                this.ringOuterColor = focusRingState.ringOuterColor;
                this.ringOuterColorAttr = focusRingState.ringOuterColorAttr;
                this.ringInnerColor = focusRingState.ringInnerColor;
                this.ringInnerColorAttr = focusRingState.ringInnerColorAttr;
                this.ringOuterStrokeWidth = focusRingState.ringOuterStrokeWidth;
                this.ringOuterStrokeWidthAttr = focusRingState.ringOuterStrokeWidthAttr;
                this.ringInnerStrokeWidth = focusRingState.ringInnerStrokeWidth;
                this.ringInnerStrokeWidthAttr = focusRingState.ringInnerStrokeWidthAttr;
                this.ringRadius = focusRingState.ringRadius;
                this.ringRadiusAttr = focusRingState.ringRadiusAttr;
                this.ringInset = focusRingState.ringInset;
                this.ringInsetAttr = focusRingState.ringInsetAttr;
                this.ringInnerInset = focusRingState.ringInnerInset;
                this.ringInnerInsetAttr = focusRingState.ringInnerInsetAttr;
                this.ringShapeAppearanceResId = focusRingState.ringShapeAppearanceResId;
                this.ringShapeAppearanceAttr = focusRingState.ringShapeAppearanceAttr;
                ShapeAppearance shapeAppearance = focusRingState.ringShapeAppearance;
                if (shapeAppearance instanceof ShapeAppearanceModel) {
                    this.ringShapeAppearance = ((ShapeAppearanceModel) shapeAppearance).toBuilder().build();
                } else if (shapeAppearance instanceof StateListShapeAppearanceModel) {
                    StateListShapeAppearanceModel stateListShapeAppearanceModel = (StateListShapeAppearanceModel) shapeAppearance;
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = new TermuxTerminalSessionActivityClient();
                    int i = stateListShapeAppearanceModel.stateCount;
                    termuxTerminalSessionActivityClient.mBellSoundId = i;
                    termuxTerminalSessionActivityClient.mActivity = stateListShapeAppearanceModel.defaultShape;
                    int[][] iArr = stateListShapeAppearanceModel.stateSpecs;
                    int[][] iArr2 = new int[iArr.length][];
                    termuxTerminalSessionActivityClient.mBellHandler = iArr2;
                    ShapeAppearanceModel[] shapeAppearanceModelArr = stateListShapeAppearanceModel.shapeAppearanceModels;
                    termuxTerminalSessionActivityClient.mBellSoundPool = new ShapeAppearanceModel[shapeAppearanceModelArr.length];
                    System.arraycopy(iArr, 0, iArr2, 0, i);
                    System.arraycopy(shapeAppearanceModelArr, 0, (ShapeAppearanceModel[]) termuxTerminalSessionActivityClient.mBellSoundPool, 0, termuxTerminalSessionActivityClient.mBellSoundId);
                    this.ringShapeAppearance = termuxTerminalSessionActivityClient.mBellSoundId != 0 ? new StateListShapeAppearanceModel(termuxTerminalSessionActivityClient) : null;
                } else {
                    this.ringShapeAppearance = shapeAppearance;
                }
                if (focusRingState.ringCustomBounds != null) {
                    this.ringCustomBounds = new Rect(focusRingState.ringCustomBounds);
                }
                int[] iArr3 = focusRingState.ringStateSet;
                this.ringStateSet = Arrays.copyOf(iArr3, iArr3.length);
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            Drawable.ConstantState constantState = this.wrappedState;
            return this.mChangingConfigurations | (constantState != null ? constantState.getChangingConfigurations() : 0);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new FocusRingDrawable(this, (Resources) null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new FocusRingDrawable(this, resources);
        }
    }

    public FocusRingDrawable(Context context, Drawable drawable) {
        super(drawable);
        this.paint = new Paint(1);
        this.tmpRectF = new RectF();
        this.tmpRect = new Rect();
        this.tmpPath = new Path();
        this.shapeAppearancePath = new Path();
        this.matrix = new Matrix();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.shapeAppearanceCornerSize = -1.0f;
        this.interpolation = 1.0f;
        this.focused = false;
        this.mutated = false;
        FocusRingState focusRingState = new FocusRingState(null);
        this.state = focusRingState;
        if (drawable != null) {
            focusRingState.wrappedState = drawable.getConstantState();
        }
        init(context.getTheme());
    }

    public FocusRingDrawable() {
        super(null);
        this.paint = new Paint(1);
        this.tmpRectF = new RectF();
        this.tmpRect = new Rect();
        this.tmpPath = new Path();
        this.shapeAppearancePath = new Path();
        this.matrix = new Matrix();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.shapeAppearanceCornerSize = -1.0f;
        this.interpolation = 1.0f;
        this.focused = false;
        this.mutated = false;
        this.state = new FocusRingState(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
