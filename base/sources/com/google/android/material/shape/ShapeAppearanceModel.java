package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.collection.internal.Lock;
import com.google.android.material.R$styleable;
import com.termux.app.api.SAFAPI;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeAppearanceModel implements ShapeAppearance {
    public Lock bottomEdge;
    public SAFAPI bottomLeftCorner;
    public CornerSize bottomLeftCornerSize;
    public SAFAPI bottomRightCorner;
    public CornerSize bottomRightCornerSize;
    public Lock leftEdge;
    public Lock rightEdge;
    public Lock topEdge;
    public SAFAPI topLeftCorner;
    public CornerSize topLeftCornerSize;
    public SAFAPI topRightCorner;
    public CornerSize topRightCornerSize;

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class Builder {
        public Lock bottomEdge;
        public Lock leftEdge;
        public Lock rightEdge;
        public Lock topEdge;
        public SAFAPI topLeftCorner = new RoundedCornerTreatment();
        public SAFAPI topRightCorner = new RoundedCornerTreatment();
        public SAFAPI bottomRightCorner = new RoundedCornerTreatment();
        public SAFAPI bottomLeftCorner = new RoundedCornerTreatment();
        public CornerSize topLeftCornerSize = new AbsoluteCornerSize(0.0f);
        public CornerSize topRightCornerSize = new AbsoluteCornerSize(0.0f);
        public CornerSize bottomRightCornerSize = new AbsoluteCornerSize(0.0f);
        public CornerSize bottomLeftCornerSize = new AbsoluteCornerSize(0.0f);

        public Builder() {
            int i = 1;
            this.topEdge = new Lock(i);
            this.rightEdge = new Lock(i);
            this.bottomEdge = new Lock(i);
            this.leftEdge = new Lock(i);
        }

        public final ShapeAppearanceModel build() {
            ShapeAppearanceModel shapeAppearanceModel = new ShapeAppearanceModel();
            shapeAppearanceModel.topLeftCorner = this.topLeftCorner;
            shapeAppearanceModel.topRightCorner = this.topRightCorner;
            shapeAppearanceModel.bottomRightCorner = this.bottomRightCorner;
            shapeAppearanceModel.bottomLeftCorner = this.bottomLeftCorner;
            shapeAppearanceModel.topLeftCornerSize = this.topLeftCornerSize;
            shapeAppearanceModel.topRightCornerSize = this.topRightCornerSize;
            shapeAppearanceModel.bottomRightCornerSize = this.bottomRightCornerSize;
            shapeAppearanceModel.bottomLeftCornerSize = this.bottomLeftCornerSize;
            shapeAppearanceModel.topEdge = this.topEdge;
            shapeAppearanceModel.rightEdge = this.rightEdge;
            shapeAppearanceModel.bottomEdge = this.bottomEdge;
            shapeAppearanceModel.leftEdge = this.leftEdge;
            return shapeAppearanceModel;
        }
    }

    public static Builder builder(TypedArray typedArray, AbsoluteCornerSize absoluteCornerSize) {
        try {
            int i = typedArray.getInt(0, 0);
            int i2 = typedArray.getInt(3, i);
            int i3 = typedArray.getInt(4, i);
            int i4 = typedArray.getInt(2, i);
            int i5 = typedArray.getInt(1, i);
            CornerSize cornerSize = getCornerSize(typedArray, 5, absoluteCornerSize);
            CornerSize cornerSize2 = getCornerSize(typedArray, 8, cornerSize);
            CornerSize cornerSize3 = getCornerSize(typedArray, 9, cornerSize);
            CornerSize cornerSize4 = getCornerSize(typedArray, 7, cornerSize);
            CornerSize cornerSize5 = getCornerSize(typedArray, 6, cornerSize);
            Builder builder = new Builder();
            builder.topLeftCorner = SAFAPI.createCornerTreatment(i2);
            builder.topLeftCornerSize = cornerSize2;
            builder.topRightCorner = SAFAPI.createCornerTreatment(i3);
            builder.topRightCornerSize = cornerSize3;
            builder.bottomRightCorner = SAFAPI.createCornerTreatment(i4);
            builder.bottomRightCornerSize = cornerSize4;
            builder.bottomLeftCorner = SAFAPI.createCornerTreatment(i5);
            builder.bottomLeftCornerSize = cornerSize5;
            return builder;
        } finally {
            typedArray.recycle();
        }
    }

    public static CornerSize getCornerSize(TypedArray typedArray, int i, CornerSize cornerSize) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new RelativeCornerSize(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cornerSize;
    }

    public final boolean isRoundRect(RectF rectF) {
        boolean z = this.leftEdge.getClass().equals(Lock.class) && this.rightEdge.getClass().equals(Lock.class) && this.topEdge.getClass().equals(Lock.class) && this.bottomEdge.getClass().equals(Lock.class);
        float cornerSize = this.topLeftCornerSize.getCornerSize(rectF);
        return z && ((this.topRightCornerSize.getCornerSize(rectF) > cornerSize ? 1 : (this.topRightCornerSize.getCornerSize(rectF) == cornerSize ? 0 : -1)) == 0 && (this.bottomLeftCornerSize.getCornerSize(rectF) > cornerSize ? 1 : (this.bottomLeftCornerSize.getCornerSize(rectF) == cornerSize ? 0 : -1)) == 0 && (this.bottomRightCornerSize.getCornerSize(rectF) > cornerSize ? 1 : (this.bottomRightCornerSize.getCornerSize(rectF) == cornerSize ? 0 : -1)) == 0) && (this.topRightCorner instanceof RoundedCornerTreatment) && (this.topLeftCorner instanceof RoundedCornerTreatment) && (this.bottomRightCorner instanceof RoundedCornerTreatment) && (this.bottomLeftCorner instanceof RoundedCornerTreatment);
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final boolean isStateful() {
        return false;
    }

    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.topLeftCorner = this.topLeftCorner;
        builder.topRightCorner = this.topRightCorner;
        builder.bottomRightCorner = this.bottomRightCorner;
        builder.bottomLeftCorner = this.bottomLeftCorner;
        builder.topLeftCornerSize = this.topLeftCornerSize;
        builder.topRightCornerSize = this.topRightCornerSize;
        builder.bottomRightCornerSize = this.bottomRightCornerSize;
        builder.bottomLeftCornerSize = this.bottomLeftCornerSize;
        builder.topEdge = this.topEdge;
        builder.rightEdge = this.rightEdge;
        builder.bottomEdge = this.bottomEdge;
        builder.leftEdge = this.leftEdge;
        return builder;
    }

    public final String toString() {
        return "[" + this.topLeftCornerSize + ", " + this.topRightCornerSize + ", " + this.bottomRightCornerSize + ", " + this.bottomLeftCornerSize + "]";
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final ShapeAppearanceModel withCornerSize(float f) {
        Builder builder = toBuilder();
        builder.topLeftCornerSize = new AbsoluteCornerSize(f);
        builder.topRightCornerSize = new AbsoluteCornerSize(f);
        builder.bottomRightCornerSize = new AbsoluteCornerSize(f);
        builder.bottomLeftCornerSize = new AbsoluteCornerSize(f);
        return builder.build();
    }

    public static Builder builder(Context context, AttributeSet attributeSet, int i, int i2) {
        AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
        }
        return builder(contextThemeWrapper.obtainStyledAttributes(R$styleable.ShapeAppearance), absoluteCornerSize);
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final ShapeAppearanceModel getShapeForState(int[] iArr) {
        return this;
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final ShapeAppearanceModel getDefaultShape() {
        return this;
    }
}
