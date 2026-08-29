package com.termux.terminal;

import com.termux.app.TermuxService;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalEmulator {
    public boolean mAboutToAutoWrap;
    public final TerminalBuffer mAltBuffer;
    public int mArgIndex;
    public boolean mAutoScrollDisabled;
    public int mBackColor;
    public int mBottomMargin;
    public int mCellHeightPixels;
    public int mCellWidthPixels;
    public final TerminalSessionClient mClient;
    public int mColumns;
    public boolean mContinueSequence;
    public int mCurrentDecSetFlags;
    public int mCursorCol;
    public int mCursorRow;
    public int mEffect;
    public int mEscapeState;
    public int mForeColor;
    public boolean mInsertMode;
    public int mLeftMargin;
    public final TerminalBuffer mMainBuffer;
    public int mRightMargin;
    public int mRows;
    public int mSavedDecSetFlags;
    public TerminalBuffer mScreen;
    public final TerminalSession mSession;
    public boolean[] mTabStop;
    public String mTitle;
    public int mTopMargin;
    public boolean mUseLineDrawingG0;
    public boolean mUseLineDrawingG1;
    public byte mUtf8Index;
    public byte mUtf8ToFollow;
    public final Stack mTitleStack = new Stack();
    public int mCursorStyle = 0;
    public final int[] mArgs = new int[32];
    public int mArgsSubParamsBitSet = 0;
    public final StringBuilder mOSCOrDeviceControlArgs = new StringBuilder();
    public final SavedScreenState mSavedStateMain = new SavedScreenState();
    public final SavedScreenState mSavedStateAlt = new SavedScreenState();
    public boolean mUseLineDrawingUsesG0 = true;
    public int mScrollCounter = 0;
    public final byte[] mUtf8InputBuffer = new byte[4];
    public int mLastEmittedCodePoint = -1;
    public final TerminalColors mColors = new TerminalColors();

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class SavedScreenState {
        public int mSavedBackColor;
        public int mSavedCursorCol;
        public int mSavedCursorRow;
        public int mSavedDecFlags;
        public int mSavedEffect;
        public int mSavedForeColor;
        public boolean mUseLineDrawingG0;
        public boolean mUseLineDrawingG1;
        public boolean mUseLineDrawingUsesG0 = true;
    }

    public TerminalEmulator(TerminalSession terminalSession, int i, int i2, int i3, int i4, Integer num, TermuxService.AnonymousClass1 anonymousClass1) {
        this.mSession = terminalSession;
        TerminalBuffer terminalBuffer = new TerminalBuffer(i, (num == null || num.intValue() < 100 || num.intValue() > 50000) ? 2000 : num.intValue(), i2);
        this.mMainBuffer = terminalBuffer;
        this.mScreen = terminalBuffer;
        this.mAltBuffer = new TerminalBuffer(i, i2, i2);
        this.mClient = anonymousClass1;
        this.mRows = i2;
        this.mColumns = i;
        this.mCellWidthPixels = i3;
        this.mCellHeightPixels = i4;
        this.mTabStop = new boolean[i];
        reset();
    }

    public static int mapDecSetBitToInternalBit(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 25) {
            return 16;
        }
        if (i == 66) {
            return 32;
        }
        if (i == 69) {
            return 2048;
        }
        if (i == 1000) {
            return 64;
        }
        if (i == 1002) {
            return 128;
        }
        if (i == 1004) {
            return 256;
        }
        if (i == 1006) {
            return 512;
        }
        if (i == 2004) {
            return 1024;
        }
        if (i == 5) {
            return 2;
        }
        if (i != 6) {
            return i != 7 ? -1 : 8;
        }
        return 4;
    }

    public final void blockClear(int i, int i2, int i3, int i4) {
        this.mScreen.blockSet(i, i2, i3, i4, 32, getStyle());
    }

    public final void collectOSCArgs(int i) {
        StringBuilder sb = this.mOSCOrDeviceControlArgs;
        if (sb.length() >= 8192) {
            this.mEscapeState = 0;
        } else {
            sb.appendCodePoint(i);
            continueSequence(this.mEscapeState);
        }
    }

    public final void continueSequence(int i) {
        this.mEscapeState = i;
        this.mContinueSequence = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:300:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doCsi(int r19) {
        /*
            Method dump skipped, instruction units count: 1798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.terminal.TerminalEmulator.doCsi(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void doDecSetOrReset(int r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.terminal.TerminalEmulator.doDecSetOrReset(int, boolean):void");
    }

    public final void doLinefeed() {
        int i = this.mCursorRow;
        int i2 = this.mBottomMargin;
        int i3 = i + 1;
        if (i >= i2) {
            if (i != this.mRows - 1) {
                this.mCursorRow = i3;
                this.mAboutToAutoWrap = false;
                return;
            }
            return;
        }
        if (i3 == i2) {
            scrollDownOneLine();
            i3 = this.mBottomMargin - 1;
        }
        this.mCursorRow = i3;
        this.mAboutToAutoWrap = false;
    }

    public final void doOsc(int i) {
        if (i == 7) {
            doOscSetTextParameters("\u0007");
        } else if (i != 27) {
            collectOSCArgs(i);
        } else {
            continueSequence(11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e6, code lost:
    
        r2 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01eb, code lost:
    
        if (r4 < 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ef, code lost:
    
        if (r4 <= 255) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f3, code lost:
    
        r2 = r5.substring(r2, r1);
        r15.getClass();
        r2 = com.termux.terminal.TerminalColors.parse(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01fe, code lost:
    
        if (r2 == 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0200, code lost:
    
        r15.mCurrentColors[r4] = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0204, code lost:
    
        r7.onColorsChanged();
        r2 = -1;
        r4 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x020a, code lost:
    
        r19.mEscapeState = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x020f, code lost:
    
        if (r2 < 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0212, code lost:
    
        if (r2 >= 0) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0214, code lost:
    
        if (r8 < '0') goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0216, code lost:
    
        if (r8 > '9') goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0218, code lost:
    
        if (r4 >= 0) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x021a, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x021c, code lost:
    
        r4 = r4 * 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x021e, code lost:
    
        r4 = r4 + (r8 - '0');
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0221, code lost:
    
        if (r6 == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0225, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0228, code lost:
    
        r19.mEscapeState = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x022b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x022c, code lost:
    
        r1 = r19.mTitle;
        r19.mTitle = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0234, code lost:
    
        if (java.util.Objects.equals(r1, r5) != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0236, code lost:
    
        r1 = ((com.termux.app.TermuxService) r7.mClient.this$0).mTerminalSessionClient;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x023e, code lost:
    
        if (r1 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0240, code lost:
    
        r1.onTitleChanged(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r7 = r19.mSession;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r6 == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r6 == 1) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (r6 == 2) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        r14 = 255;
        r15 = r19.mColors;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r6 == 4) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r6 == 52) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        if (r6 == 104) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (r6 == 119) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        switch(r6) {
            case 10: goto L35;
            case 11: goto L35;
            case 12: goto L35;
            default: goto L31;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        switch(r6) {
            case 110: goto L34;
            case 111: goto L34;
            case 112: goto L34;
            default: goto L32;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        r19.mEscapeState = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        r6 = r6 + 146;
        r15.mCurrentColors[r6] = com.termux.terminal.TerminalColors.COLOR_SCHEME.mDefaultColors[r6];
        r7.onColorsChanged();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        r3 = r6 + 246;
        r8 = 0;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014a, code lost:
    
        if (r5.isEmpty() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
    
        r15.reset();
        r7.onColorsChanged();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0153, code lost:
    
        r1 = 0;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0159, code lost:
    
        if (r1 != r5.length()) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015b, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015e, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015f, code lost:
    
        if (r3 != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0167, code lost:
    
        if (r5.charAt(r1) != ';') goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0169, code lost:
    
        r4 = java.lang.Integer.parseInt(r5.substring(r2, r1));
        r15.mCurrentColors[r4] = com.termux.terminal.TerminalColors.COLOR_SCHEME.mDefaultColors[r4];
        r7.onColorsChanged();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017e, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0181, code lost:
    
        r1 = r1 + 1;
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0191, code lost:
    
        r2 = new java.lang.String(android.util.Base64.decode(r5.substring(r5.indexOf(";") + 1), 0), java.nio.charset.StandardCharsets.UTF_8);
        r1 = ((com.termux.app.TermuxService) r7.mClient.this$0).mTerminalSessionClient;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a9, code lost:
    
        if (r1 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ab, code lost:
    
        r1.onCopyTextToClipboard(r7, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01af, code lost:
    
        android.util.Log.e("TerminalEmulator", "OSC Manipulate selection, invalid string '" + r5 + "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c7, code lost:
    
        r2 = -1;
        r4 = -1;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d0, code lost:
    
        if (r1 != r5.length()) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d2, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d5, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d6, code lost:
    
        if (r6 == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d8, code lost:
    
        r8 = ';';
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01dd, code lost:
    
        r8 = r5.charAt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e2, code lost:
    
        if (r8 != ';') goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e4, code lost:
    
        if (r2 >= 0) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doOscSetTextParameters(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.terminal.TerminalEmulator.doOscSetTextParameters(java.lang.String):void");
    }

    public final void emitCodePoint(int i) {
        int i2;
        int i3;
        int i4;
        int i5 = i;
        this.mLastEmittedCodePoint = i5;
        if (!this.mUseLineDrawingUsesG0 ? this.mUseLineDrawingG1 : this.mUseLineDrawingG0) {
            if (i5 != 48) {
                switch (i5) {
                    case 95:
                        i5 = 32;
                        break;
                    case 96:
                        i5 = 9670;
                        break;
                    case 97:
                        i5 = 9618;
                        break;
                    case 98:
                        i5 = 9225;
                        break;
                    case 99:
                        i5 = 9228;
                        break;
                    case 100:
                        i5 = 13;
                        break;
                    case 101:
                        i5 = 9226;
                        break;
                    case 102:
                        i5 = 176;
                        break;
                    case 103:
                        i5 = 177;
                        break;
                    case 104:
                        i5 = 10;
                        break;
                    case 105:
                        i5 = 9227;
                        break;
                    case 106:
                        i5 = 9496;
                        break;
                    case 107:
                        i5 = 9488;
                        break;
                    case 108:
                        i5 = 9484;
                        break;
                    case 109:
                        i5 = 9492;
                        break;
                    case 110:
                        i5 = 9532;
                        break;
                    case 111:
                        i5 = 9146;
                        break;
                    case 112:
                        i5 = 9147;
                        break;
                    case 113:
                        i5 = 9472;
                        break;
                    case 114:
                        i5 = 9148;
                        break;
                    case 115:
                        i5 = 9149;
                        break;
                    case 116:
                        i5 = 9500;
                        break;
                    case 117:
                        i5 = 9508;
                        break;
                    case 118:
                        i5 = 9524;
                        break;
                    case 119:
                        i5 = 9516;
                        break;
                    case 120:
                        i5 = 9474;
                        break;
                    case 121:
                        i5 = 8804;
                        break;
                    case 122:
                        i5 = 8805;
                        break;
                    case 123:
                        i5 = 960;
                        break;
                    case 124:
                        i5 = 8800;
                        break;
                    case 125:
                        i5 = 163;
                        break;
                    case 126:
                        i5 = 183;
                        break;
                }
            } else {
                i5 = 9608;
            }
        }
        int i6 = i5;
        boolean zIsDecsetInternalBitSet = isDecsetInternalBitSet(8);
        int iWidth = WcWidth.width(i6);
        boolean z = this.mCursorCol == this.mRightMargin - 1;
        if (zIsDecsetInternalBitSet) {
            if (z && ((this.mAboutToAutoWrap && iWidth == 1) || iWidth == 2)) {
                TerminalBuffer terminalBuffer = this.mScreen;
                terminalBuffer.mLines[terminalBuffer.externalToInternalRow(this.mCursorRow)].mLineWrap = true;
                this.mCursorCol = this.mLeftMargin;
                int i7 = this.mCursorRow + 1;
                if (i7 < this.mBottomMargin) {
                    this.mCursorRow = i7;
                } else {
                    scrollDownOneLine();
                }
            }
        } else if (z && iWidth == 2) {
            return;
        }
        if (this.mInsertMode && iWidth > 0 && (i3 = (i2 = this.mCursorCol) + iWidth) < (i4 = this.mRightMargin)) {
            TerminalBuffer terminalBuffer2 = this.mScreen;
            int i8 = this.mCursorRow;
            terminalBuffer2.blockCopy(i2, i8, i4 - i3, 1, i3, i8);
        }
        int i9 = this.mCursorCol - ((iWidth > 0 || this.mCursorCol <= 0 || this.mAboutToAutoWrap) ? 0 : 1);
        if (i9 < 0) {
            i9 = 0;
        }
        this.mScreen.setChar(i9, this.mCursorRow, i6, getStyle());
        if (zIsDecsetInternalBitSet && iWidth > 0) {
            this.mAboutToAutoWrap = this.mCursorCol == this.mRightMargin - iWidth;
        }
        this.mCursorCol = Math.min(this.mCursorCol + iWidth, this.mRightMargin - 1);
    }

    public final int getArg(int i, int i2, boolean z) {
        int i3 = this.mArgs[i];
        return (i3 < 0 || (i3 == 0 && z)) ? i2 : i3;
    }

    public final long getStyle() {
        return TextStyle.encode(this.mForeColor, this.mBackColor, this.mEffect);
    }

    public final boolean isDecsetInternalBitSet(int i) {
        return (this.mCurrentDecSetFlags & i) != 0;
    }

    public final boolean isMouseTrackingActive() {
        return isDecsetInternalBitSet(64) || isDecsetInternalBitSet(128);
    }

    public final int nextTabStop(int i) {
        int i2 = this.mCursorCol;
        while (true) {
            i2++;
            if (i2 >= this.mColumns) {
                return this.mRightMargin - 1;
            }
            if (this.mTabStop[i2] && i - 1 == 0) {
                return Math.min(i2, this.mRightMargin);
            }
        }
    }

    public final void parseArg(int i) {
        int[] iArr = this.mArgs;
        if (i < 48 || i > 57) {
            if (i != 59 && i != 58) {
                this.mEscapeState = 0;
                return;
            }
            int i2 = this.mArgIndex + 1;
            if (i2 < iArr.length) {
                this.mArgIndex = i2;
                if (i == 58) {
                    this.mArgsSubParamsBitSet |= 1 << i2;
                }
            }
            continueSequence(this.mEscapeState);
            return;
        }
        int i3 = this.mArgIndex;
        if (i3 < iArr.length) {
            int i4 = iArr[i3];
            int i5 = i - 48;
            if (i4 >= 0) {
                i5 += i4 * 10;
            }
            if (i5 > 9999) {
                i5 = 9999;
            }
            iArr[i3] = i5;
        }
        continueSequence(this.mEscapeState);
    }

    public final void paste(String str) {
        String strReplaceAll = str.replaceAll("(\u001b|[\u0080-\u009f])", "").replaceAll("\r?\n", "\r");
        boolean zIsDecsetInternalBitSet = isDecsetInternalBitSet(1024);
        TerminalSession terminalSession = this.mSession;
        if (zIsDecsetInternalBitSet) {
            terminalSession.write("\u001b[200~");
        }
        terminalSession.write(strReplaceAll);
        if (zIsDecsetInternalBitSet) {
            terminalSession.write("\u001b[201~");
        }
    }

    public final void processByte(byte b) {
        byte b2;
        byte b3 = this.mUtf8ToFollow;
        byte[] bArr = this.mUtf8InputBuffer;
        int i = 65533;
        if (b3 <= 0) {
            if ((b & 128) == 0) {
                processCodePoint(b);
                return;
            }
            if ((b & 224) == 192) {
                this.mUtf8ToFollow = (byte) 1;
            } else if ((b & 240) == 224) {
                this.mUtf8ToFollow = (byte) 2;
            } else {
                if ((b & 248) != 240) {
                    processCodePoint(65533);
                    return;
                }
                this.mUtf8ToFollow = (byte) 3;
            }
            byte b4 = this.mUtf8Index;
            this.mUtf8Index = (byte) (b4 + 1);
            bArr[b4] = b;
            return;
        }
        if ((b & 192) != 128) {
            this.mUtf8ToFollow = (byte) 0;
            this.mUtf8Index = (byte) 0;
            emitCodePoint(65533);
            processByte(b);
            return;
        }
        byte b5 = this.mUtf8Index;
        byte b6 = (byte) (b5 + 1);
        this.mUtf8Index = b6;
        bArr[b5] = b;
        byte b7 = (byte) (b3 - 1);
        this.mUtf8ToFollow = b7;
        if (b7 == 0) {
            int i2 = ((byte) (b6 == 2 ? 31 : b6 == 3 ? 15 : 7)) & bArr[0];
            int i3 = 1;
            while (true) {
                b2 = this.mUtf8Index;
                if (i3 >= b2) {
                    break;
                }
                i2 = (i2 << 6) | (bArr[i3] & 63);
                i3++;
            }
            if ((i2 <= 127 && b2 > 1) || ((i2 < 2047 && b2 > 2) || (i2 < 65535 && b2 > 3))) {
                i2 = 65533;
            }
            this.mUtf8ToFollow = (byte) 0;
            this.mUtf8Index = (byte) 0;
            if (i2 < 128 || i2 > 159) {
                int type = Character.getType(i2);
                if (type != 0 && type != 19) {
                    i = i2;
                }
                processCodePoint(i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void processCodePoint(int r29) {
        /*
            Method dump skipped, instruction units count: 2884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.terminal.TerminalEmulator.processCodePoint(int):void");
    }

    public final void reset() {
        this.mCursorStyle = 0;
        this.mArgIndex = 0;
        this.mContinueSequence = false;
        this.mEscapeState = 0;
        this.mInsertMode = false;
        this.mLeftMargin = 0;
        this.mTopMargin = 0;
        this.mBottomMargin = this.mRows;
        this.mRightMargin = this.mColumns;
        this.mAboutToAutoWrap = false;
        SavedScreenState savedScreenState = this.mSavedStateAlt;
        savedScreenState.mSavedForeColor = 256;
        SavedScreenState savedScreenState2 = this.mSavedStateMain;
        savedScreenState2.mSavedForeColor = 256;
        this.mForeColor = 256;
        savedScreenState.mSavedBackColor = 257;
        savedScreenState2.mSavedBackColor = 257;
        this.mBackColor = 257;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.mColumns) {
                this.mUseLineDrawingG1 = false;
                this.mUseLineDrawingG0 = false;
                this.mUseLineDrawingUsesG0 = true;
                savedScreenState2.mSavedDecFlags = 0;
                savedScreenState2.mSavedEffect = 0;
                savedScreenState2.mSavedCursorCol = 0;
                savedScreenState2.mSavedCursorRow = 0;
                savedScreenState.mSavedDecFlags = 0;
                savedScreenState.mSavedEffect = 0;
                savedScreenState.mSavedCursorCol = 0;
                savedScreenState.mSavedCursorRow = 0;
                this.mCurrentDecSetFlags = 0;
                setDecsetinternalBit(8, true);
                setDecsetinternalBit(16, true);
                int i2 = this.mCurrentDecSetFlags;
                savedScreenState.mSavedDecFlags = i2;
                savedScreenState2.mSavedDecFlags = i2;
                this.mSavedDecSetFlags = i2;
                this.mUtf8ToFollow = (byte) 0;
                this.mUtf8Index = (byte) 0;
                this.mColors.reset();
                this.mSession.onColorsChanged();
                return;
            }
            boolean[] zArr = this.mTabStop;
            if ((i & 7) != 0 || i == 0) {
                z = false;
            }
            zArr[i] = z;
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x008a A[EDGE_INSN: B:160:0x008a->B:42:0x008a BREAK  A[LOOP:0: B:18:0x003e->B:33:0x0063], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resizeScreen() {
        /*
            Method dump skipped, instruction units count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.terminal.TerminalEmulator.resizeScreen():void");
    }

    public final void restoreCursor() {
        SavedScreenState savedScreenState = this.mScreen == this.mMainBuffer ? this.mSavedStateMain : this.mSavedStateAlt;
        setCursorRowCol(savedScreenState.mSavedCursorRow, savedScreenState.mSavedCursorCol);
        this.mEffect = savedScreenState.mSavedEffect;
        this.mForeColor = savedScreenState.mSavedForeColor;
        this.mBackColor = savedScreenState.mSavedBackColor;
        this.mCurrentDecSetFlags = (this.mCurrentDecSetFlags & (-13)) | (savedScreenState.mSavedDecFlags & 12);
        this.mUseLineDrawingG0 = savedScreenState.mUseLineDrawingG0;
        this.mUseLineDrawingG1 = savedScreenState.mUseLineDrawingG1;
        this.mUseLineDrawingUsesG0 = savedScreenState.mUseLineDrawingUsesG0;
    }

    public final void saveCursor() {
        SavedScreenState savedScreenState = this.mScreen == this.mMainBuffer ? this.mSavedStateMain : this.mSavedStateAlt;
        savedScreenState.mSavedCursorRow = this.mCursorRow;
        savedScreenState.mSavedCursorCol = this.mCursorCol;
        savedScreenState.mSavedEffect = this.mEffect;
        savedScreenState.mSavedForeColor = this.mForeColor;
        savedScreenState.mSavedBackColor = this.mBackColor;
        savedScreenState.mSavedDecFlags = this.mCurrentDecSetFlags;
        savedScreenState.mUseLineDrawingG0 = this.mUseLineDrawingG0;
        savedScreenState.mUseLineDrawingG1 = this.mUseLineDrawingG1;
        savedScreenState.mUseLineDrawingUsesG0 = this.mUseLineDrawingUsesG0;
    }

    public final void scrollDownOneLine() {
        this.mScrollCounter++;
        long style = getStyle();
        int i = this.mLeftMargin;
        if (i == 0 && this.mRightMargin == this.mColumns) {
            this.mScreen.scrollDownOneLine(this.mTopMargin, this.mBottomMargin, style);
            return;
        }
        TerminalBuffer terminalBuffer = this.mScreen;
        int i2 = this.mTopMargin;
        terminalBuffer.blockCopy(i, i2 + 1, this.mRightMargin - i, (this.mBottomMargin - i2) - 1, i, i2);
        TerminalBuffer terminalBuffer2 = this.mScreen;
        int i3 = this.mLeftMargin;
        terminalBuffer2.blockSet(i3, this.mBottomMargin - 1, this.mRightMargin - i3, 1, 32, style);
    }

    public final void setCursorCol(int i) {
        this.mCursorCol = i;
        this.mAboutToAutoWrap = false;
    }

    public final void setCursorPosition(int i, int i2) {
        boolean zIsDecsetInternalBitSet = isDecsetInternalBitSet(4);
        int i3 = zIsDecsetInternalBitSet ? this.mTopMargin : 0;
        int i4 = zIsDecsetInternalBitSet ? this.mBottomMargin : this.mRows;
        int i5 = zIsDecsetInternalBitSet ? this.mLeftMargin : 0;
        setCursorRowCol(Math.max(i3, Math.min(i2 + i3, i4 - 1)), Math.max(i5, Math.min(i + i5, (zIsDecsetInternalBitSet ? this.mRightMargin : this.mColumns) - 1)));
    }

    public final void setCursorRowCol(int i, int i2) {
        this.mCursorRow = Math.max(0, Math.min(i, this.mRows - 1));
        this.mCursorCol = Math.max(0, Math.min(i2, this.mColumns - 1));
        this.mAboutToAutoWrap = false;
    }

    public final void setDecsetinternalBit(int i, boolean z) {
        if (z) {
            if (i == 64) {
                setDecsetinternalBit(128, false);
            } else if (i == 128) {
                setDecsetinternalBit(64, false);
            }
        }
        int i2 = this.mCurrentDecSetFlags;
        if (z) {
            this.mCurrentDecSetFlags = i | i2;
        } else {
            this.mCurrentDecSetFlags = (~i) & i2;
        }
    }

    public final String toString() {
        return "TerminalEmulator[size=" + this.mScreen.mColumns + "x" + this.mScreen.mScreenRows + ", margins={" + this.mTopMargin + "," + this.mRightMargin + "," + this.mBottomMargin + "," + this.mLeftMargin + "}]";
    }
}
