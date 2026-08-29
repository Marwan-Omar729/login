package com.termux.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.termux.terminal.TextStyle;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalRenderer {
    public final float[] asciiMeasures;
    public final int mFontAscent;
    public final int mFontLineSpacing;
    public final int mFontLineSpacingAndAscent;
    public final float mFontWidth;
    public final Paint mTextPaint;
    public final int mTextSize;
    public final Typeface mTypeface;

    public TerminalRenderer(Typeface typeface, int i) {
        Paint paint = new Paint();
        this.mTextPaint = paint;
        this.asciiMeasures = new float[127];
        this.mTextSize = i;
        this.mTypeface = typeface;
        paint.setTypeface(typeface);
        paint.setAntiAlias(true);
        paint.setTextSize(i);
        int iCeil = (int) Math.ceil(paint.getFontSpacing());
        this.mFontLineSpacing = iCeil;
        int iCeil2 = (int) Math.ceil(paint.ascent());
        this.mFontAscent = iCeil2;
        this.mFontLineSpacingAndAscent = iCeil + iCeil2;
        this.mFontWidth = paint.measureText("X");
        StringBuilder sb = new StringBuilder(" ");
        for (int i2 = 0; i2 < this.asciiMeasures.length; i2++) {
            sb.setCharAt(0, (char) i2);
            this.asciiMeasures[i2] = this.mTextPaint.measureText(sb, 0, 1);
        }
    }

    public final void drawTextRun(Canvas canvas, char[] cArr, int[] iArr, float f, int i, int i2, int i3, int i4, float f2, int i5, int i6, long j, boolean z) {
        Canvas canvas2;
        boolean z2;
        Paint paint;
        float f3;
        int iDecodeForeColor = TextStyle.decodeForeColor(j);
        int i7 = (int) (j & 2047);
        int iDecodeBackColor = TextStyle.decodeBackColor(j);
        boolean z3 = (i7 & 9) != 0;
        boolean z4 = (i7 & 4) != 0;
        boolean z5 = (i7 & 2) != 0;
        boolean z6 = (i7 & 64) != 0;
        boolean z7 = (i7 & 256) != 0;
        if ((iDecodeForeColor & (-16777216)) != -16777216) {
            if (z3 && iDecodeForeColor >= 0 && iDecodeForeColor < 8) {
                iDecodeForeColor += 8;
            }
            iDecodeForeColor = iArr[iDecodeForeColor];
        }
        if ((iDecodeBackColor & (-16777216)) != -16777216) {
            iDecodeBackColor = iArr[iDecodeBackColor];
        }
        if (!(z ^ ((i7 & 16) != 0))) {
            int i8 = iDecodeBackColor;
            iDecodeBackColor = iDecodeForeColor;
            iDecodeForeColor = i8;
        }
        float f4 = this.mFontWidth;
        float f5 = i * f4;
        float f6 = i2;
        float f7 = (f6 * f4) + f5;
        float f8 = f2 / f4;
        boolean z8 = z4;
        if (Math.abs(f8 - f6) > 0.01d) {
            canvas.save();
            canvas2 = canvas;
            canvas2.scale(f6 / f8, 1.0f);
            float f9 = f8 / f6;
            f5 *= f9;
            f7 *= f9;
            z2 = true;
        } else {
            canvas2 = canvas;
            z2 = false;
        }
        float f10 = f5;
        float f11 = f7;
        int i9 = iArr[257];
        int i10 = this.mFontAscent;
        int i11 = this.mFontLineSpacingAndAscent;
        Paint paint2 = this.mTextPaint;
        if (iDecodeForeColor != i9) {
            paint2.setColor(iDecodeForeColor);
            canvas2.drawRect(f10, (f - i11) + i10, f11, f, paint2);
            paint = paint2;
        } else {
            paint = paint2;
        }
        float f12 = f11;
        if (i5 != 0) {
            paint.setColor(i5);
            float f13 = i11 - i10;
            if (i6 == 1) {
                f13 = (float) (((double) f13) / 4.0d);
                f3 = f12;
            } else {
                if (i6 == 2) {
                    f12 = (float) (((double) f12) - (((double) (3.0f * (f12 - f10))) / 4.0d));
                }
                f3 = f12;
            }
            canvas.drawRect(f10, f - f13, f3, f, paint);
        }
        if ((i7 & 32) == 0) {
            if (z7) {
                iDecodeBackColor = ((((((iDecodeBackColor >> 16) & 255) * 2) / 3) << 16) - 16777216) + (((((iDecodeBackColor >> 8) & 255) * 2) / 3) << 8) + (((iDecodeBackColor & 255) * 2) / 3);
            }
            paint.setFakeBoldText(z3);
            paint.setUnderlineText(z8);
            paint.setTextSkewX(z5 ? -0.35f : 0.0f);
            paint.setStrikeThruText(z6);
            paint.setColor(iDecodeBackColor);
            canvas.drawTextRun(cArr, i3, i4, i3, i4, f10, f - i11, false, paint);
        }
        if (z2) {
            canvas.restore();
        }
    }
}
