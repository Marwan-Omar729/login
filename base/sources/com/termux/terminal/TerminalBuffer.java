package com.termux.terminal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalBuffer {
    public int mColumns;
    public TerminalRow[] mLines;
    public int mScreenRows;
    public int mTotalRows;
    public int mActiveTranscriptRows = 0;
    public int mScreenFirstRow = 0;

    public TerminalBuffer(int i, int i2, int i3) {
        this.mColumns = i;
        this.mTotalRows = i2;
        this.mScreenRows = i3;
        this.mLines = new TerminalRow[i2];
        blockSet(0, 0, i, i3, 32, TextStyle.NORMAL);
    }

    public final TerminalRow allocateFullLineIfNecessary(int i) {
        TerminalRow[] terminalRowArr = this.mLines;
        TerminalRow terminalRow = terminalRowArr[i];
        if (terminalRow != null) {
            return terminalRow;
        }
        TerminalRow terminalRow2 = new TerminalRow(this.mColumns, 0L);
        terminalRowArr[i] = terminalRow2;
        return terminalRow2;
    }

    public final void blockCopy(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        TerminalBuffer terminalBuffer = this;
        int i9 = i;
        if (i3 == 0) {
            return;
        }
        if (i9 >= 0 && (i7 = i9 + i3) <= (i8 = terminalBuffer.mColumns) && i2 >= 0) {
            int i10 = i2 + i4;
            int i11 = terminalBuffer.mScreenRows;
            if (i10 <= i11 && i5 >= 0 && i5 + i3 <= i8 && i6 >= 0 && i6 + i4 <= i11) {
                boolean z = i2 > i6;
                int i12 = 0;
                while (i12 < i4) {
                    int i13 = z ? i12 : i4 - (i12 + 1);
                    TerminalRow terminalRowAllocateFullLineIfNecessary = terminalBuffer.allocateFullLineIfNecessary(terminalBuffer.externalToInternalRow(i2 + i13));
                    TerminalRow terminalRowAllocateFullLineIfNecessary2 = terminalBuffer.allocateFullLineIfNecessary(terminalBuffer.externalToInternalRow(i13 + i6));
                    terminalRowAllocateFullLineIfNecessary2.mHasNonOneWidthOrSurrogateChars |= terminalRowAllocateFullLineIfNecessary.mHasNonOneWidthOrSurrogateChars;
                    int iFindStartOfColumn = terminalRowAllocateFullLineIfNecessary.findStartOfColumn(i9);
                    int iFindStartOfColumn2 = terminalRowAllocateFullLineIfNecessary.findStartOfColumn(i7);
                    boolean z2 = i9 > 0 && terminalRowAllocateFullLineIfNecessary.wideDisplayCharacterStartingAt(i9 + (-1));
                    char[] cArrCopyOf = terminalRowAllocateFullLineIfNecessary.mText;
                    if (terminalRowAllocateFullLineIfNecessary2 == terminalRowAllocateFullLineIfNecessary) {
                        cArrCopyOf = Arrays.copyOf(cArrCopyOf, cArrCopyOf.length);
                    }
                    int i14 = i5;
                    int i15 = i9;
                    int i16 = 0;
                    while (iFindStartOfColumn < iFindStartOfColumn2) {
                        char c = cArrCopyOf[iFindStartOfColumn];
                        boolean zIsHighSurrogate = Character.isHighSurrogate(c);
                        int codePoint = c;
                        if (zIsHighSurrogate) {
                            iFindStartOfColumn++;
                            codePoint = Character.toCodePoint(c, cArrCopyOf[iFindStartOfColumn]);
                        }
                        if (z2) {
                            codePoint = 32;
                            z2 = false;
                        }
                        int iWidth = WcWidth.width(codePoint);
                        if (iWidth > 0) {
                            i14 += i16;
                            i15 += i16;
                            i16 = iWidth;
                        }
                        terminalRowAllocateFullLineIfNecessary2.setChar(i14, codePoint, terminalRowAllocateFullLineIfNecessary.mStyle[i15]);
                        iFindStartOfColumn++;
                    }
                    i12++;
                    terminalBuffer = this;
                    i9 = i;
                }
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public final void blockCopyLinesDown(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        int i3 = this.mTotalRows;
        int i4 = i2 - 1;
        TerminalRow terminalRow = this.mLines[((i + i4) + 1) % i3];
        while (true) {
            TerminalRow[] terminalRowArr = this.mLines;
            if (i4 < 0) {
                terminalRowArr[i % i3] = terminalRow;
                return;
            } else {
                int i5 = i + i4;
                terminalRowArr[(i5 + 1) % i3] = terminalRowArr[i5 % i3];
                i4--;
            }
        }
    }

    public final void blockSet(int i, int i2, int i3, int i4, int i5, long j) {
        if (i >= 0 && i + i3 <= this.mColumns && i2 >= 0 && i2 + i4 <= this.mScreenRows) {
            for (int i6 = 0; i6 < i4; i6++) {
                for (int i7 = 0; i7 < i3; i7++) {
                    setChar(i + i7, i2 + i6, i5, j);
                }
            }
            return;
        }
        throw new IllegalArgumentException("Illegal arguments! blockSet(" + i + ", " + i2 + ", " + i3 + ", " + i4 + ", " + i5 + ", " + this.mColumns + ", " + this.mScreenRows + ")");
    }

    public final void clearTranscript() {
        int i = this.mScreenFirstRow;
        int i2 = this.mActiveTranscriptRows;
        TerminalRow[] terminalRowArr = this.mLines;
        if (i < i2) {
            int i3 = this.mTotalRows;
            Arrays.fill(terminalRowArr, (i + i3) - i2, i3, (Object) null);
            Arrays.fill(this.mLines, 0, this.mScreenFirstRow, (Object) null);
        } else {
            Arrays.fill(terminalRowArr, i - i2, i, (Object) null);
        }
        this.mActiveTranscriptRows = 0;
    }

    public final int externalToInternalRow(int i) {
        if (i >= (-this.mActiveTranscriptRows) && i <= this.mScreenRows) {
            int i2 = this.mScreenFirstRow + i;
            int i3 = this.mTotalRows;
            return i2 < 0 ? i3 + i2 : i2 % i3;
        }
        throw new IllegalArgumentException("extRow=" + i + ", mScreenRows=" + this.mScreenRows + ", mActiveTranscriptRows=" + this.mActiveTranscriptRows);
    }

    public final String getSelectedText(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        int i5;
        int i6;
        StringBuilder sb = new StringBuilder();
        int i7 = this.mColumns;
        int i8 = -this.mActiveTranscriptRows;
        if (i2 >= i8) {
            i8 = i2;
        }
        int i9 = this.mScreenRows;
        boolean z3 = true;
        int i10 = i4 >= i9 ? i9 - 1 : i4;
        int i11 = i8;
        while (i11 <= i10) {
            int i12 = i11 == i8 ? i : 0;
            if (i11 != i10 || (i5 = i3 + 1) > i7) {
                i5 = i7;
            }
            TerminalRow terminalRow = this.mLines[externalToInternalRow(i11)];
            int iFindStartOfColumn = terminalRow.findStartOfColumn(i12);
            int iFindStartOfColumn2 = i5 < this.mColumns ? terminalRow.findStartOfColumn(i5) : terminalRow.mSpaceUsed;
            if (iFindStartOfColumn2 == iFindStartOfColumn) {
                iFindStartOfColumn2 = terminalRow.findStartOfColumn(i5 + 1);
            }
            char[] cArr = terminalRow.mText;
            boolean z4 = this.mLines[externalToInternalRow(i11)].mLineWrap;
            if (z4 && i5 == i7) {
                i6 = iFindStartOfColumn2 - 1;
            } else {
                int i13 = iFindStartOfColumn;
                i6 = -1;
                while (i13 < iFindStartOfColumn2) {
                    boolean z5 = z3;
                    if (cArr[i13] != ' ') {
                        i6 = i13;
                    }
                    i13++;
                    z3 = z5;
                }
            }
            boolean z6 = z3;
            int i14 = (i6 - iFindStartOfColumn) + 1;
            if (i6 != -1 && i14 > 0) {
                sb.append(cArr, iFindStartOfColumn, i14);
            }
            boolean z7 = i6 == iFindStartOfColumn2 + (-1) ? z6 : false;
            if ((!z || !z4) && ((!z2 || !z7) && i11 < i10 && i11 < this.mScreenRows - 1)) {
                sb.append('\n');
            }
            i11++;
            z3 = z6;
        }
        return sb.toString();
    }

    public final void scrollDownOneLine(int i, int i2, long j) {
        int i3 = i2 - 1;
        if (i > i3 || i < 0 || i2 > this.mScreenRows) {
            throw new IllegalArgumentException("topMargin=" + i + ", bottomMargin=" + i2 + ", mScreenRows=" + this.mScreenRows);
        }
        blockCopyLinesDown(this.mScreenFirstRow, i);
        blockCopyLinesDown(externalToInternalRow(i2), this.mScreenRows - i2);
        int i4 = this.mScreenFirstRow + 1;
        int i5 = this.mTotalRows;
        this.mScreenFirstRow = i4 % i5;
        int i6 = this.mActiveTranscriptRows;
        if (i6 < i5 - this.mScreenRows) {
            this.mActiveTranscriptRows = i6 + 1;
        }
        int iExternalToInternalRow = externalToInternalRow(i3);
        TerminalRow[] terminalRowArr = this.mLines;
        TerminalRow terminalRow = terminalRowArr[iExternalToInternalRow];
        if (terminalRow == null) {
            terminalRowArr[iExternalToInternalRow] = new TerminalRow(this.mColumns, j);
        } else {
            terminalRow.clear(j);
        }
    }

    public final void setChar(int i, int i2, int i3, long j) {
        if (i2 >= 0 && i2 < this.mScreenRows && i >= 0 && i < this.mColumns) {
            allocateFullLineIfNecessary(externalToInternalRow(i2)).setChar(i, i3, j);
            return;
        }
        throw new IllegalArgumentException("TerminalBuffer.setChar(): row=" + i2 + ", column=" + i + ", mScreenRows=" + this.mScreenRows + ", mColumns=" + this.mColumns);
    }
}
