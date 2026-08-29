package com.google.android.material.shape;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.tracing.Trace;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.drawable.DrawableUtils$OutlineCompatR;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapePath;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class MaterialShapeDrawable extends Drawable implements Shapeable {
    public static final SpringAnimatedCornerSizeProperty[] CORNER_SIZES_IN_PX;
    public final BitSet containsIncompatibleShadowOp;
    public final ShapePath.ShadowCompatOperation[] cornerShadowOperation;
    public final SpringAnimation[] cornerSpringAnimations;
    public SpringForce cornerSpringForce;
    public MaterialShapeDrawableState drawableState;
    public final ShapePath.ShadowCompatOperation[] edgeShadowOperation;
    public final Paint fillPaint;
    public final RectF insetRectF;
    public boolean isRoundRectCornerMorph;
    public final Matrix matrix;
    public InputConnectionCompat$$ExternalSyntheticLambda0 onCornerSizeChangeListener;
    public final Path path;
    public final RectF pathBounds;
    public boolean pathDirty;
    public final Path pathInsetByStroke;
    public final ShapeAppearancePathProvider pathProvider;
    public final AnonymousClass1 pathShadowListener;
    public final RectF rectF;
    public final Region scratchRegion;
    public float[] springAnimatedCornerSizes;
    public float[] springAnimatedStrokeCornerSizes;
    public final AnonymousClass1 strokeInsetCornerSizeUnaryOperator;
    public final Paint strokePaint;
    public boolean strokePathDirty;
    public ShapeAppearanceModel strokeShapeAppearanceModel;
    public PorterDuffColorFilter strokeTintFilter;
    public PorterDuffColorFilter tintFilter;
    public final Region transparentRegion;

    /* JADX INFO: renamed from: com.google.android.material.shape.MaterialShapeDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 {
        public /* synthetic */ AnonymousClass1() {
        }

        public CornerSize apply(CornerSize cornerSize) {
            return cornerSize instanceof RelativeCornerSize ? cornerSize : new AdjustedCornerSize(-MaterialShapeDrawable.this.getStrokeInsetLength(), cornerSize);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class MaterialShapeDrawableState extends Drawable.ConstantState {
        public ShapeAppearance shapeAppearance;
        public float strokeWidth;
        public ColorStateList fillColor = null;
        public ColorStateList strokeColor = null;
        public ColorStateList tintList = null;
        public PorterDuff.Mode tintMode = PorterDuff.Mode.SRC_IN;
        public Rect padding = null;
        public float scale = 1.0f;
        public float interpolation = 1.0f;
        public int alpha = 255;
        public float parentAbsoluteElevation = 0.0f;
        public float elevation = 0.0f;
        public int shadowCompatRadius = 0;
        public int shadowCompatOffset = 0;
        public Paint.Style paintStyle = Paint.Style.FILL_AND_STROKE;
        public ElevationOverlayProvider elevationOverlayProvider = null;

        public MaterialShapeDrawableState(ShapeAppearance shapeAppearance) {
            this.shapeAppearance = shapeAppearance;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.pathDirty = true;
            materialShapeDrawable.strokePathDirty = true;
            return materialShapeDrawable;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class SpringAnimatedCornerSizeProperty extends Trace {
        public final int index;

        public SpringAnimatedCornerSizeProperty(int i) {
            this.index = i;
        }

        @Override // androidx.tracing.Trace
        public final float getValue(Object obj) {
            float[] fArr = ((MaterialShapeDrawable) obj).springAnimatedCornerSizes;
            if (fArr != null) {
                return fArr[this.index];
            }
            return 0.0f;
        }

        @Override // androidx.tracing.Trace
        public final void setValue(MaterialShapeDrawable materialShapeDrawable, float f) {
            float cornerSize;
            float[] fArr = materialShapeDrawable.springAnimatedCornerSizes;
            if (fArr != null) {
                int i = this.index;
                if (fArr[i] != f) {
                    fArr[i] = f;
                    InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0 = materialShapeDrawable.onCornerSizeChangeListener;
                    if (inputConnectionCompat$$ExternalSyntheticLambda0 != null) {
                        ShapeAppearancePathProvider shapeAppearancePathProvider = materialShapeDrawable.pathProvider;
                        if (fArr != null) {
                            cornerSize = (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
                        } else {
                            RectF boundsAsRectF = materialShapeDrawable.getBoundsAsRectF();
                            ShapeAppearanceModel defaultShape = materialShapeDrawable.drawableState.shapeAppearance.getDefaultShape();
                            shapeAppearancePathProvider.getClass();
                            cornerSize = (((materialShapeDrawable.drawableState.shapeAppearance.getDefaultShape().bottomLeftCornerSize.getCornerSize(boundsAsRectF) + defaultShape.topLeftCornerSize.getCornerSize(boundsAsRectF)) - materialShapeDrawable.drawableState.shapeAppearance.getDefaultShape().bottomRightCornerSize.getCornerSize(boundsAsRectF)) - materialShapeDrawable.drawableState.shapeAppearance.getDefaultShape().topRightCornerSize.getCornerSize(boundsAsRectF)) / 2.0f;
                        }
                        MaterialButton materialButton = (MaterialButton) inputConnectionCompat$$ExternalSyntheticLambda0.f$0;
                        int i2 = (int) (cornerSize * 0.11f);
                        if (materialButton.opticalCenterShift != i2) {
                            materialButton.opticalCenterShift = i2;
                            materialButton.updatePaddingsAndSizeForWidthAnimation();
                            materialButton.invalidate();
                        }
                    }
                    materialShapeDrawable.invalidateSelf();
                }
            }
        }
    }

    static {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        CORNER_SIZES_IN_PX = new SpringAnimatedCornerSizeProperty[4];
        int i = 0;
        while (true) {
            SpringAnimatedCornerSizeProperty[] springAnimatedCornerSizePropertyArr = CORNER_SIZES_IN_PX;
            if (i >= springAnimatedCornerSizePropertyArr.length) {
                return;
            }
            springAnimatedCornerSizePropertyArr[i] = new SpringAnimatedCornerSizeProperty(i);
            i++;
        }
    }

    public MaterialShapeDrawable(MaterialShapeDrawableState materialShapeDrawableState) {
        this.strokeInsetCornerSizeUnaryOperator = new AnonymousClass1();
        this.cornerShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.edgeShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.containsIncompatibleShadowOp = new BitSet(8);
        this.matrix = new Matrix();
        this.path = new Path();
        this.pathInsetByStroke = new Path();
        this.rectF = new RectF();
        this.insetRectF = new RectF();
        this.transparentRegion = new Region();
        this.scratchRegion = new Region();
        Paint paint = new Paint(1);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        this.strokePaint = paint2;
        new ShadowRenderer();
        this.pathProvider = ShapeAppearancePathProvider.getInstanceOrCreate();
        this.pathBounds = new RectF();
        this.isRoundRectCornerMorph = true;
        this.cornerSpringAnimations = new SpringAnimation[4];
        this.drawableState = materialShapeDrawableState;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        updateTintFilter();
        updateColorsForState(getState());
        this.pathShadowListener = new AnonymousClass1();
    }

    public final void calculatePath(RectF rectF, Path path) {
        this.pathProvider.calculatePath(this.drawableState.shapeAppearance.getDefaultShape(), this.springAnimatedCornerSizes, this.drawableState.interpolation, rectF, this.pathShadowListener, path);
        if (this.drawableState.scale != 1.0f) {
            Matrix matrix = this.matrix;
            matrix.reset();
            float f = this.drawableState.scale;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.pathBounds, true);
    }

    public final float calculateRoundRectCornerSize(RectF rectF, ShapeAppearanceModel shapeAppearanceModel, float[] fArr) {
        if (fArr == null) {
            if (shapeAppearanceModel.isRoundRect(rectF)) {
                return shapeAppearanceModel.topLeftCornerSize.getCornerSize(rectF);
            }
            return -1.0f;
        }
        if (this.isRoundRectCornerMorph) {
            return fArr[0];
        }
        return -1.0f;
    }

    public final int compositeElevationOverlayIfNeeded(int i) {
        int i2;
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        float f = materialShapeDrawableState.elevation + 0.0f + materialShapeDrawableState.parentAbsoluteElevation;
        ElevationOverlayProvider elevationOverlayProvider = materialShapeDrawableState.elevationOverlayProvider;
        if (elevationOverlayProvider == null || !elevationOverlayProvider.elevationOverlayEnabled || ColorUtils.setAlphaComponent(i, 255) != elevationOverlayProvider.colorSurface) {
            return i;
        }
        float fMin = (elevationOverlayProvider.displayDensity <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / r3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iLayer = Trace.layer(ColorUtils.setAlphaComponent(i, 255), elevationOverlayProvider.elevationOverlayColor, fMin);
        if (fMin > 0.0f && (i2 = elevationOverlayProvider.elevationOverlayAccentColor) != 0) {
            iLayer = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, ElevationOverlayProvider.OVERLAY_ACCENT_COLOR_ALPHA), iLayer);
        }
        return ColorUtils.setAlphaComponent(iLayer, iAlpha);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Path path;
        PorterDuffColorFilter porterDuffColorFilter = this.tintFilter;
        Paint paint = this.fillPaint;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.drawableState.alpha;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.strokeTintFilter;
        Paint paint2 = this.strokePaint;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.drawableState.strokeWidth);
        int alpha2 = paint2.getAlpha();
        int i2 = this.drawableState.alpha;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        hasCompatShadow();
        boolean zIsRoundRect = isRoundRect();
        Paint.Style style = this.drawableState.paintStyle;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z = this.pathDirty;
            Path path2 = this.path;
            if (z) {
                if (!zIsRoundRect) {
                    calculatePath(getBoundsAsRectF(), path2);
                }
                this.pathDirty = false;
            }
            hasCompatShadow();
            ShapeAppearanceModel defaultShape = this.drawableState.shapeAppearance.getDefaultShape();
            float[] fArr = this.springAnimatedCornerSizes;
            RectF boundsAsRectF = getBoundsAsRectF();
            float fCalculateRoundRectCornerSize = calculateRoundRectCornerSize(boundsAsRectF, defaultShape, fArr);
            if (fCalculateRoundRectCornerSize >= 0.0f) {
                float f = fCalculateRoundRectCornerSize * this.drawableState.interpolation;
                canvas.drawRoundRect(boundsAsRectF, f, f, paint);
            } else {
                canvas.drawPath(path2, paint);
            }
        }
        if (hasStroke()) {
            boolean z2 = this.strokePathDirty;
            RectF rectF = this.insetRectF;
            Path path3 = this.pathInsetByStroke;
            if (z2) {
                ShapeAppearanceModel defaultShape2 = this.drawableState.shapeAppearance.getDefaultShape();
                ShapeAppearanceModel.Builder builder = defaultShape2.toBuilder();
                CornerSize cornerSize = defaultShape2.topLeftCornerSize;
                AnonymousClass1 anonymousClass1 = this.strokeInsetCornerSizeUnaryOperator;
                builder.topLeftCornerSize = anonymousClass1.apply(cornerSize);
                builder.topRightCornerSize = anonymousClass1.apply(defaultShape2.topRightCornerSize);
                builder.bottomLeftCornerSize = anonymousClass1.apply(defaultShape2.bottomLeftCornerSize);
                builder.bottomRightCornerSize = anonymousClass1.apply(defaultShape2.bottomRightCornerSize);
                this.strokeShapeAppearanceModel = builder.build();
                float[] fArr2 = this.springAnimatedCornerSizes;
                if (fArr2 != null) {
                    if (this.springAnimatedStrokeCornerSizes == null) {
                        this.springAnimatedStrokeCornerSizes = new float[fArr2.length];
                    }
                    float strokeInsetLength = getStrokeInsetLength();
                    int i3 = 0;
                    while (true) {
                        float[] fArr3 = this.springAnimatedCornerSizes;
                        if (i3 >= fArr3.length) {
                            break;
                        }
                        this.springAnimatedStrokeCornerSizes[i3] = Math.max(0.0f, fArr3[i3] - strokeInsetLength);
                        i3++;
                    }
                } else {
                    this.springAnimatedStrokeCornerSizes = null;
                }
                if (zIsRoundRect) {
                    path = path3;
                } else {
                    ShapeAppearanceModel shapeAppearanceModel = this.strokeShapeAppearanceModel;
                    float[] fArr4 = this.springAnimatedStrokeCornerSizes;
                    float f2 = this.drawableState.interpolation;
                    rectF.set(getBoundsAsRectF());
                    float strokeInsetLength2 = getStrokeInsetLength();
                    rectF.inset(strokeInsetLength2, strokeInsetLength2);
                    this.pathProvider.calculatePath(shapeAppearanceModel, fArr4, f2, rectF, null, path3);
                    path = path3;
                }
                this.strokePathDirty = false;
            } else {
                path = path3;
            }
            ShapeAppearanceModel shapeAppearanceModel2 = this.strokeShapeAppearanceModel;
            float[] fArr5 = this.springAnimatedStrokeCornerSizes;
            rectF.set(getBoundsAsRectF());
            float strokeInsetLength3 = getStrokeInsetLength();
            rectF.inset(strokeInsetLength3, strokeInsetLength3);
            float fCalculateRoundRectCornerSize2 = calculateRoundRectCornerSize(rectF, shapeAppearanceModel2, fArr5);
            if (fCalculateRoundRectCornerSize2 >= 0.0f) {
                float f3 = fCalculateRoundRectCornerSize2 * this.drawableState.interpolation;
                canvas.drawRoundRect(rectF, f3, f3, paint2);
            } else {
                canvas.drawPath(path, paint2);
            }
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.drawableState.alpha;
    }

    public final RectF getBoundsAsRectF() {
        Rect bounds = getBounds();
        RectF rectF = this.rectF;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.drawableState.getClass();
        RectF boundsAsRectF = getBoundsAsRectF();
        if (boundsAsRectF.isEmpty()) {
            return;
        }
        float fCalculateRoundRectCornerSize = calculateRoundRectCornerSize(boundsAsRectF, this.drawableState.shapeAppearance.getDefaultShape(), this.springAnimatedCornerSizes);
        if (fCalculateRoundRectCornerSize >= 0.0f) {
            outline.setRoundRect(getBounds(), fCalculateRoundRectCornerSize * this.drawableState.interpolation);
            return;
        }
        boolean z = this.pathDirty;
        Path path = this.path;
        if (z) {
            calculatePath(boundsAsRectF, path);
            this.pathDirty = false;
        }
        DrawableUtils$OutlineCompatR.setPath(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.drawableState.padding;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public final float getStrokeInsetLength() {
        if (hasStroke()) {
            return this.strokePaint.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.transparentRegion;
        region.set(bounds);
        RectF boundsAsRectF = getBoundsAsRectF();
        Path path = this.path;
        calculatePath(boundsAsRectF, path);
        Region region2 = this.scratchRegion;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean hasCompatShadow() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        materialShapeDrawableState.getClass();
        if (materialShapeDrawableState.shadowCompatRadius <= 0 || isRoundRect()) {
            return false;
        }
        this.path.isConvex();
        return false;
    }

    public final boolean hasStroke() {
        Paint.Style style = this.drawableState.paintStyle;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.strokePaint.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.pathDirty = true;
        this.strokePathDirty = true;
        super.invalidateSelf();
    }

    public final boolean isRoundRect() {
        if (this.drawableState.shapeAppearance.getShapeForState(getState()).isRoundRect(getBoundsAsRectF())) {
            return this.springAnimatedCornerSizes == null || this.isRoundRectCornerMorph;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.drawableState.tintList;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.drawableState.getClass();
        ColorStateList colorStateList2 = this.drawableState.strokeColor;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.drawableState.fillColor;
        return (colorStateList3 != null && colorStateList3.isStateful()) || this.drawableState.shapeAppearance.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        MaterialShapeDrawableState materialShapeDrawableState2 = new MaterialShapeDrawableState();
        materialShapeDrawableState2.fillColor = null;
        materialShapeDrawableState2.strokeColor = null;
        materialShapeDrawableState2.tintList = null;
        materialShapeDrawableState2.tintMode = PorterDuff.Mode.SRC_IN;
        materialShapeDrawableState2.padding = null;
        materialShapeDrawableState2.scale = 1.0f;
        materialShapeDrawableState2.interpolation = 1.0f;
        materialShapeDrawableState2.alpha = 255;
        materialShapeDrawableState2.parentAbsoluteElevation = 0.0f;
        materialShapeDrawableState2.elevation = 0.0f;
        materialShapeDrawableState2.shadowCompatRadius = 0;
        materialShapeDrawableState2.shadowCompatOffset = 0;
        materialShapeDrawableState2.paintStyle = Paint.Style.FILL_AND_STROKE;
        materialShapeDrawableState2.shapeAppearance = materialShapeDrawableState.shapeAppearance;
        materialShapeDrawableState2.elevationOverlayProvider = materialShapeDrawableState.elevationOverlayProvider;
        materialShapeDrawableState2.strokeWidth = materialShapeDrawableState.strokeWidth;
        materialShapeDrawableState2.fillColor = materialShapeDrawableState.fillColor;
        materialShapeDrawableState2.strokeColor = materialShapeDrawableState.strokeColor;
        materialShapeDrawableState2.tintMode = materialShapeDrawableState.tintMode;
        materialShapeDrawableState2.tintList = materialShapeDrawableState.tintList;
        materialShapeDrawableState2.alpha = materialShapeDrawableState.alpha;
        materialShapeDrawableState2.scale = materialShapeDrawableState.scale;
        materialShapeDrawableState2.shadowCompatOffset = materialShapeDrawableState.shadowCompatOffset;
        materialShapeDrawableState2.interpolation = materialShapeDrawableState.interpolation;
        materialShapeDrawableState2.parentAbsoluteElevation = materialShapeDrawableState.parentAbsoluteElevation;
        materialShapeDrawableState2.elevation = materialShapeDrawableState.elevation;
        materialShapeDrawableState2.shadowCompatRadius = materialShapeDrawableState.shadowCompatRadius;
        materialShapeDrawableState2.paintStyle = materialShapeDrawableState.paintStyle;
        Rect rect = materialShapeDrawableState.padding;
        if (rect != null) {
            materialShapeDrawableState2.padding = new Rect(rect);
        }
        this.drawableState = materialShapeDrawableState2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.pathDirty = true;
        this.strokePathDirty = true;
        super.onBoundsChange(rect);
        if (!this.drawableState.shapeAppearance.isStateful() || rect.isEmpty()) {
            return;
        }
        int[] state = getState();
        SpringAnimation[] springAnimationArr = this.cornerSpringAnimations;
        int length = springAnimationArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < length) {
                SpringAnimation springAnimation = springAnimationArr[i];
                if (springAnimation != null && springAnimation.mRunning) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        updateShape(state, true ^ z);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.drawableState.shapeAppearance.isStateful()) {
            updateShape(iArr, false);
        }
        boolean z = updateColorsForState(iArr) || updateTintFilter();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.alpha != i) {
            materialShapeDrawableState.alpha = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.drawableState.getClass();
        super.invalidateSelf();
    }

    public final void setCornerSpringForce(SpringForce springForce) {
        if (this.cornerSpringForce == springForce) {
            return;
        }
        this.cornerSpringForce = springForce;
        int i = 0;
        while (true) {
            SpringAnimation[] springAnimationArr = this.cornerSpringAnimations;
            if (i >= springAnimationArr.length) {
                updateShape(getState(), true);
                invalidateSelf();
                return;
            }
            if (springAnimationArr[i] == null) {
                springAnimationArr[i] = new SpringAnimation(this, CORNER_SIZES_IN_PX[i]);
            }
            SpringAnimation springAnimation = springAnimationArr[i];
            SpringForce springForce2 = new SpringForce();
            float f = (float) springForce.mDampingRatio;
            if (f < 0.0f) {
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Damping ratio must be non-negative");
                return;
            }
            springForce2.mDampingRatio = f;
            springForce2.mInitialized = false;
            double d = springForce.mNaturalFreq;
            float f2 = (float) (d * d);
            if (f2 <= 0.0f) {
                DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Spring stiffness constant must be positive.");
                return;
            }
            springForce2.mNaturalFreq = Math.sqrt(f2);
            springForce2.mInitialized = false;
            springAnimation.mSpring = springForce2;
            i++;
        }
    }

    public final void setElevation(float f) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.elevation != f) {
            materialShapeDrawableState.elevation = f;
            updateZ();
        }
    }

    public final void setShapeAppearance(ShapeAppearance shapeAppearance) {
        if (shapeAppearance instanceof ShapeAppearanceModel) {
            setShapeAppearanceModel((ShapeAppearanceModel) shapeAppearance);
            return;
        }
        StateListShapeAppearanceModel stateListShapeAppearanceModel = (StateListShapeAppearanceModel) shapeAppearance;
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.shapeAppearance != stateListShapeAppearanceModel) {
            materialShapeDrawableState.shapeAppearance = stateListShapeAppearanceModel;
            updateShape(getState(), true);
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public final void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        this.drawableState.shapeAppearance = shapeAppearanceModel;
        this.springAnimatedCornerSizes = null;
        this.springAnimatedStrokeCornerSizes = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.drawableState.tintList = colorStateList;
        updateTintFilter();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.tintMode != mode) {
            materialShapeDrawableState.tintMode = mode;
            updateTintFilter();
            super.invalidateSelf();
        }
    }

    public final boolean updateColorsForState(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.drawableState.fillColor == null || color2 == (colorForState2 = this.drawableState.fillColor.getColorForState(iArr, (color2 = (paint2 = this.fillPaint).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.drawableState.strokeColor == null || color == (colorForState = this.drawableState.strokeColor.getColorForState(iArr, (color = (paint = this.strokePaint).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053 A[EDGE_INSN: B:104:0x0053->B:27:0x0053 BREAK  A[LOOP:0: B:18:0x003a->B:23:0x0044]] */
    /* JADX WARN: Type inference failed for: r9v15, types: [androidx.dynamicanimation.animation.AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda2, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateShape(int[] r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.MaterialShapeDrawable.updateShape(int[], boolean):void");
    }

    public final boolean updateTintFilter() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.tintFilter;
        PorterDuffColorFilter porterDuffColorFilter3 = this.strokeTintFilter;
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        ColorStateList colorStateList = materialShapeDrawableState.tintList;
        PorterDuff.Mode mode = materialShapeDrawableState.tintMode;
        if (colorStateList == null || mode == null) {
            int color = this.fillPaint.getColor();
            int iCompositeElevationOverlayIfNeeded = compositeElevationOverlayIfNeeded(color);
            porterDuffColorFilter = iCompositeElevationOverlayIfNeeded != color ? new PorterDuffColorFilter(iCompositeElevationOverlayIfNeeded, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(compositeElevationOverlayIfNeeded(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.tintFilter = porterDuffColorFilter;
        this.drawableState.getClass();
        this.strokeTintFilter = null;
        this.drawableState.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.tintFilter) && Objects.equals(porterDuffColorFilter3, this.strokeTintFilter)) ? false : true;
    }

    public final void updateZ() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        float f = materialShapeDrawableState.elevation + 0.0f;
        materialShapeDrawableState.shadowCompatRadius = (int) Math.ceil(0.75f * f);
        this.drawableState.shadowCompatOffset = (int) Math.ceil(f * 0.25f);
        updateTintFilter();
        hasCompatShadow();
        if (isRoundRect()) {
            super.invalidateSelf();
        } else {
            invalidateSelf();
        }
    }

    public MaterialShapeDrawable(ShapeAppearance shapeAppearance) {
        this(new MaterialShapeDrawableState(shapeAppearance));
    }

    public MaterialShapeDrawable(ShapeAppearanceModel shapeAppearanceModel) {
        this(new MaterialShapeDrawableState(shapeAppearanceModel));
    }
}
