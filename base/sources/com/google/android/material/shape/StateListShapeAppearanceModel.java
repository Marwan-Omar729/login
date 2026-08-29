package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;
import com.termux.R;
import com.termux.app.TermuxTerminalSessionActivityClient;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class StateListShapeAppearanceModel implements ShapeAppearance {
    public final ShapeAppearanceModel defaultShape;
    public final ShapeAppearanceModel[] shapeAppearanceModels;
    public final int stateCount;
    public final int[][] stateSpecs;

    public StateListShapeAppearanceModel(TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
        this.stateCount = termuxTerminalSessionActivityClient.mBellSoundId;
        this.defaultShape = (ShapeAppearanceModel) termuxTerminalSessionActivityClient.mActivity;
        this.stateSpecs = (int[][]) termuxTerminalSessionActivityClient.mBellHandler;
        this.shapeAppearanceModels = (ShapeAppearanceModel[]) termuxTerminalSessionActivityClient.mBellSoundPool;
    }

    public static void access$000(TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = R$styleable.MaterialShape;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(0.0f);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
                if (resourceId2 != 0) {
                    contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
                }
                ShapeAppearanceModel shapeAppearanceModelBuild = ShapeAppearanceModel.builder(contextThemeWrapper.obtainStyledAttributes(R$styleable.ShapeAppearance), absoluteCornerSize).build();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i);
                int i4 = termuxTerminalSessionActivityClient.mBellSoundId;
                if (i4 == 0 || iArrTrimStateSet.length == 0) {
                    termuxTerminalSessionActivityClient.mActivity = shapeAppearanceModelBuild;
                }
                int[][] iArr3 = (int[][]) termuxTerminalSessionActivityClient.mBellHandler;
                if (i4 >= iArr3.length) {
                    int i5 = i4 + 10;
                    int[][] iArr4 = new int[i5][];
                    System.arraycopy(iArr3, 0, iArr4, 0, i4);
                    termuxTerminalSessionActivityClient.mBellHandler = iArr4;
                    ShapeAppearanceModel[] shapeAppearanceModelArr = new ShapeAppearanceModel[i5];
                    System.arraycopy((ShapeAppearanceModel[]) termuxTerminalSessionActivityClient.mBellSoundPool, 0, shapeAppearanceModelArr, 0, i4);
                    termuxTerminalSessionActivityClient.mBellSoundPool = shapeAppearanceModelArr;
                }
                int[][] iArr5 = (int[][]) termuxTerminalSessionActivityClient.mBellHandler;
                int i6 = termuxTerminalSessionActivityClient.mBellSoundId;
                iArr5[i6] = iArrTrimStateSet;
                ((ShapeAppearanceModel[]) termuxTerminalSessionActivityClient.mBellSoundPool)[i6] = shapeAppearanceModelBuild;
                termuxTerminalSessionActivityClient.mBellSoundId = i6 + 1;
            }
        }
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final ShapeAppearanceModel getDefaultShape() {
        return this.defaultShape;
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final ShapeAppearanceModel getShapeForState(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = -1;
            i2 = this.stateCount;
            iArr2 = this.stateSpecs;
            if (i4 >= i2) {
                i4 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i4], iArr)) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (StateSet.stateSetMatches(iArr2[i3], iArr3)) {
                    i = i3;
                    break;
                }
                i3++;
            }
            i4 = i;
        }
        return this.shapeAppearanceModels[i4];
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final boolean isStateful() {
        return this.stateCount > 1;
    }

    @Override // com.google.android.material.shape.ShapeAppearance
    public final ShapeAppearanceModel withCornerSize(float f) {
        return this.defaultShape.withCornerSize(f);
    }
}
