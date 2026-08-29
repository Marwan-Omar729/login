package com.termux.terminal;

import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalRow {
    public final int mColumns;
    public boolean mHasNonOneWidthOrSurrogateChars;
    public boolean mLineWrap;
    public short mSpaceUsed;
    public final long[] mStyle;
    public char[] mText;

    public TerminalRow(int i, long j) {
        this.mColumns = i;
        this.mText = new char[(int) (i * 1.5f)];
        this.mStyle = new long[i];
        clear(j);
    }

    public final void clear(long j) {
        Arrays.fill(this.mText, ' ');
        Arrays.fill(this.mStyle, j);
        this.mSpaceUsed = (short) this.mColumns;
        this.mHasNonOneWidthOrSurrogateChars = false;
    }

    public final int findStartOfColumn(int i) {
        if (i == this.mColumns) {
            return this.mSpaceUsed;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            char c = this.mText[i2];
            boolean zIsHighSurrogate = Character.isHighSurrogate(c);
            int i5 = c;
            if (zIsHighSurrogate) {
                int codePoint = Character.toCodePoint(c, this.mText[i4]);
                i4 = i2 + 2;
                i5 = codePoint;
            }
            int iWidth = WcWidth.width(i5);
            if (iWidth > 0) {
                i3 += iWidth;
                if (i3 == i) {
                    while (i4 < this.mSpaceUsed) {
                        boolean zIsHighSurrogate2 = Character.isHighSurrogate(this.mText[i4]);
                        char[] cArr = this.mText;
                        if (!zIsHighSurrogate2) {
                            if (WcWidth.width(cArr[i4]) > 0) {
                                break;
                            }
                            i4++;
                        } else {
                            if (WcWidth.width(Character.toCodePoint(cArr[i4], cArr[i4 + 1])) > 0) {
                                break;
                            }
                            i4 += 2;
                        }
                    }
                    return i4;
                }
                if (i3 > i) {
                    return i2;
                }
            }
            i2 = i4;
        }
    }

    public final void setChar(int i, int i2, long j) {
        int i3;
        int i4 = i;
        if (i4 >= 0) {
            long[] jArr = this.mStyle;
            if (i4 < jArr.length) {
                jArr[i4] = j;
                int iWidth = WcWidth.width(i2);
                if (!this.mHasNonOneWidthOrSurrogateChars) {
                    if (i2 < 65536 && iWidth == 1) {
                        this.mText[i4] = (char) i2;
                        return;
                    }
                    this.mHasNonOneWidthOrSurrogateChars = true;
                }
                boolean z = iWidth <= 0;
                boolean z2 = i4 > 0 && wideDisplayCharacterStartingAt(i4 + (-1));
                if (!z) {
                    if (z2) {
                        setChar(i4 - 1, 32, j);
                    }
                    if (iWidth == 2) {
                        int i5 = i4 + 1;
                        if (wideDisplayCharacterStartingAt(i5)) {
                            setChar(i5, 32, j);
                        }
                    }
                } else if (z2) {
                    i4--;
                }
                char[] cArr = this.mText;
                int iFindStartOfColumn = findStartOfColumn(i4);
                char c = cArr[iFindStartOfColumn];
                boolean zIsHighSurrogate = Character.isHighSurrogate(c);
                int codePoint = c;
                if (zIsHighSurrogate) {
                    codePoint = Character.toCodePoint(c, cArr[iFindStartOfColumn + 1]);
                }
                int iWidth2 = WcWidth.width(codePoint);
                int i6 = i4 + iWidth2;
                int i7 = this.mColumns;
                int iFindStartOfColumn2 = (i6 < i7 ? findStartOfColumn(i6) : this.mSpaceUsed) - iFindStartOfColumn;
                int iCharCount = Character.charCount(i2);
                if (!z || (iCharCount = iCharCount + iFindStartOfColumn2) <= 15) {
                    int i8 = iFindStartOfColumn + iFindStartOfColumn2;
                    int i9 = iFindStartOfColumn + iCharCount;
                    int i10 = iCharCount - iFindStartOfColumn2;
                    if (i10 > 0) {
                        short s = this.mSpaceUsed;
                        int i11 = s - i8;
                        if (s + i10 > cArr.length) {
                            char[] cArr2 = new char[cArr.length + i7];
                            System.arraycopy(cArr, 0, cArr2, 0, i8);
                            System.arraycopy(cArr, i8, cArr2, i9, i11);
                            this.mText = cArr2;
                            cArr = cArr2;
                        } else {
                            System.arraycopy(cArr, i8, cArr, i9, i11);
                        }
                    } else if (i10 < 0) {
                        System.arraycopy(cArr, i8, cArr, i9, this.mSpaceUsed - i8);
                    }
                    this.mSpaceUsed = (short) (this.mSpaceUsed + i10);
                    if (!z) {
                        iFindStartOfColumn2 = 0;
                    }
                    Character.toChars(i2, cArr, iFindStartOfColumn + iFindStartOfColumn2);
                    if (iWidth2 == 2) {
                        i3 = 1;
                        if (iWidth == 1) {
                            short s2 = this.mSpaceUsed;
                            if (s2 + 1 > cArr.length) {
                                char[] cArr3 = new char[cArr.length + i7];
                                System.arraycopy(cArr, 0, cArr3, 0, i9);
                                System.arraycopy(cArr, i9, cArr3, i9 + 1, this.mSpaceUsed - i9);
                                this.mText = cArr3;
                                cArr = cArr3;
                            } else {
                                System.arraycopy(cArr, i9, cArr, i9 + 1, s2 - i9);
                            }
                            cArr[i9] = ' ';
                            this.mSpaceUsed = (short) (this.mSpaceUsed + 1);
                            return;
                        }
                    } else {
                        i3 = 1;
                    }
                    if (iWidth2 == i3 && iWidth == 2) {
                        if (i4 == i7 - 1) {
                            DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Cannot put wide character in last column");
                            return;
                        } else {
                            if (i4 == i7 - 2) {
                                this.mSpaceUsed = (short) i9;
                                return;
                            }
                            int i12 = (Character.isHighSurrogate(this.mText[i9]) ? 2 : i3) + i9;
                            System.arraycopy(cArr, i12, cArr, i9, this.mSpaceUsed - i12);
                            this.mSpaceUsed = (short) (this.mSpaceUsed - (i12 - i9));
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("TerminalRow.setChar(): columnToSet=" + i4 + ", codePoint=" + i2 + ", style=" + j);
    }

    public final boolean wideDisplayCharacterStartingAt(int i) {
        int codePoint;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.mSpaceUsed) {
            int i4 = i2 + 1;
            char c = this.mText[i2];
            if (Character.isHighSurrogate(c)) {
                i2 += 2;
                codePoint = Character.toCodePoint(c, this.mText[i4]);
            } else {
                i2 = i4;
                codePoint = c;
            }
            int iWidth = WcWidth.width(codePoint);
            if (iWidth > 0) {
                if (i3 == i && iWidth == 2) {
                    return true;
                }
                i3 += iWidth;
                if (i3 > i) {
                    break;
                }
            }
        }
        return false;
    }
}
