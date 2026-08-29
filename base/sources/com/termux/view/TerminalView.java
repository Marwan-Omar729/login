package com.termux.view;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.Scroller;
import androidx.appcompat.widget.TintInfo;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.termux.app.TermuxActivity;
import com.termux.app.extrakeys.ExtraKeyButton;
import com.termux.app.extrakeys.SpecialButton;
import com.termux.terminal.KeyHandler;
import com.termux.terminal.TerminalBuffer;
import com.termux.terminal.TerminalEmulator;
import com.termux.terminal.TerminalRow;
import com.termux.terminal.TerminalSession;
import com.termux.terminal.WcWidth;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TerminalView extends View {
    public final boolean mAccessibilityEnabled;
    public boolean mAltHeld;
    public String mAutoFillHint;
    public TerminalViewClient mClient;
    public int mCombiningAccent;
    public boolean mCtrlHeld;
    public TerminalEmulator mEmulator;
    public final ExtraKeyButton mGestureRecognizer;
    public int mMouseScrollStartX;
    public int mMouseScrollStartY;
    public long mMouseStartDownTime;
    public TerminalRenderer mRenderer;
    public float mScaleFactor;
    public float mScrollRemainder;
    public final Scroller mScroller;
    public boolean mShiftHeld;
    public final TerminalView$$ExternalSyntheticLambda0 mShowFloatingToolbar;
    public TerminalSession mTermSession;
    public TextSelectionCursorController mTextSelectionCursorController;
    public int mTopRow;

    /* JADX INFO: renamed from: $r8$lambda$Ce1N1M5vGpp7HJNrFLL-qh9Bwd4, reason: not valid java name */
    public static /* synthetic */ void m9$r8$lambda$Ce1N1M5vGpp7HJNrFLLqh9Bwd4(TerminalView terminalView) {
        if (terminalView.getTextSelectionActionMode() != null) {
            terminalView.getTextSelectionActionMode().hide(0L);
        }
    }

    public TerminalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mScaleFactor = 1.0f;
        this.mMouseScrollStartX = -1;
        this.mMouseScrollStartY = -1;
        this.mMouseStartDownTime = -1L;
        this.mShowFloatingToolbar = new TerminalView$$ExternalSyntheticLambda0(0, this);
        this.mGestureRecognizer = new ExtraKeyButton(context, new AnonymousClass1(this));
        this.mScroller = new Scroller(context);
        this.mAccessibilityEnabled = ((AccessibilityManager) context.getSystemService("accessibility")).isEnabled();
    }

    private CharSequence getText() {
        TerminalEmulator terminalEmulator = this.mEmulator;
        TerminalBuffer terminalBuffer = terminalEmulator.mScreen;
        int i = this.mTopRow;
        return terminalBuffer.getSelectedText(0, i, terminalEmulator.mColumns, i + terminalEmulator.mRows, true, false);
    }

    private ActionMode getTextSelectionActionMode() {
        TextSelectionCursorController textSelectionCursorController = this.mTextSelectionCursorController;
        if (textSelectionCursorController != null) {
            return textSelectionCursorController.mActionMode;
        }
        return null;
    }

    @Override // android.view.View
    public final void autofill(AutofillValue autofillValue) {
        if (autofillValue.isText()) {
            this.mTermSession.write(((Object) autofillValue.getTextValue()) + "\n");
        }
        this.mAutoFillHint = null;
        AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            autofillManager.cancel();
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        TerminalEmulator terminalEmulator = this.mEmulator;
        if (terminalEmulator == null) {
            return 1;
        }
        return terminalEmulator.mRows;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        TerminalEmulator terminalEmulator = this.mEmulator;
        if (terminalEmulator == null) {
            return 1;
        }
        TerminalBuffer terminalBuffer = terminalEmulator.mScreen;
        return ((terminalBuffer.mActiveTranscriptRows + terminalBuffer.mScreenRows) + this.mTopRow) - terminalEmulator.mRows;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        TerminalEmulator terminalEmulator = this.mEmulator;
        if (terminalEmulator == null) {
            return 1;
        }
        TerminalBuffer terminalBuffer = terminalEmulator.mScreen;
        return terminalBuffer.mActiveTranscriptRows + terminalBuffer.mScreenRows;
    }

    public final void doScroll(MotionEvent motionEvent, int i) {
        boolean z = i < 0;
        int iAbs = Math.abs(i);
        for (int i2 = 0; i2 < iAbs; i2++) {
            if (this.mEmulator.isMouseTrackingActive()) {
                sendMouseEventCode(motionEvent, z ? 64 : 65, true);
            } else {
                TerminalEmulator terminalEmulator = this.mEmulator;
                TerminalBuffer terminalBuffer = terminalEmulator.mScreen;
                if (terminalBuffer == terminalEmulator.mAltBuffer) {
                    handleKeyCode(z ? 19 : 20, 0);
                } else {
                    this.mTopRow = Math.min(0, Math.max(-terminalBuffer.mActiveTranscriptRows, this.mTopRow + (z ? -1 : 1)));
                    if (!awakenScrollBars()) {
                        invalidate();
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public String[] getAutofillHints() {
        String str = this.mAutoFillHint;
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    @Override // android.view.View
    public int getAutofillType() {
        return this.mAutoFillHint == null ? 0 : 1;
    }

    @Override // android.view.View
    public AutofillValue getAutofillValue() {
        return AutofillValue.forText("");
    }

    public final int[] getColumnAndRow(MotionEvent motionEvent, boolean z) {
        int x = (int) (motionEvent.getX() / this.mRenderer.mFontWidth);
        float y = motionEvent.getY();
        TerminalRenderer terminalRenderer = this.mRenderer;
        int i = (int) ((y - terminalRenderer.mFontLineSpacingAndAscent) / terminalRenderer.mFontLineSpacing);
        if (z) {
            i += this.mTopRow;
        }
        return new int[]{x, i};
    }

    public TerminalSession getCurrentSession() {
        return this.mTermSession;
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return this.mAutoFillHint == null ? 2 : 1;
    }

    public String getStoredSelectedText() {
        TextSelectionCursorController textSelectionCursorController = this.mTextSelectionCursorController;
        if (textSelectionCursorController != null) {
            return textSelectionCursorController.mStoredSelectedText;
        }
        return null;
    }

    public TextSelectionCursorController getTextSelectionCursorController() {
        if (this.mTextSelectionCursorController == null) {
            this.mTextSelectionCursorController = new TextSelectionCursorController(this);
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnTouchModeChangeListener(this.mTextSelectionCursorController);
            }
        }
        return this.mTextSelectionCursorController;
    }

    public int getTopRow() {
        return this.mTopRow;
    }

    public final boolean handleKeyCode(int i, int i2) {
        boolean z = (536870912 & i2) != 0;
        if ((i == 92 || i == 93) && z) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
            TerminalEmulator terminalEmulator = this.mEmulator;
            doScroll(motionEventObtain, i == 92 ? -terminalEmulator.mRows : terminalEmulator.mRows);
            motionEventObtain.recycle();
            return true;
        }
        TerminalEmulator terminalEmulator2 = this.mTermSession.mEmulator;
        String code = KeyHandler.getCode(i, i2, terminalEmulator2.isDecsetInternalBitSet(1), terminalEmulator2.isDecsetInternalBitSet(32));
        if (code == null) {
            return false;
        }
        this.mTermSession.write(code);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void inputCodePoint(int r17, int r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.view.TerminalView.inputCodePoint(int, int, boolean, boolean):void");
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        return true;
    }

    public final boolean isSelectingText() {
        TextSelectionCursorController textSelectionCursorController = this.mTextSelectionCursorController;
        if (textSelectionCursorController != null) {
            return textSelectionCursorController.mIsSelectingText;
        }
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mTextSelectionCursorController != null) {
            getViewTreeObserver().addOnTouchModeChangeListener(this.mTextSelectionCursorController);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        return true;
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        editorInfo.inputType = 0;
        editorInfo.imeOptions = 33554433;
        return new BaseInputConnection(this) { // from class: com.termux.view.TerminalView.2
            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                super.commitText(charSequence, i);
                if (TerminalView.this.mEmulator == null) {
                    return true;
                }
                Editable editable = getEditable();
                sendTextToTerminal(editable);
                editable.clear();
                return true;
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i, int i2) {
                KeyEvent keyEvent = new KeyEvent(0, 67);
                for (int i3 = 0; i3 < i; i3++) {
                    sendKeyEvent(keyEvent);
                }
                return super.deleteSurroundingText(i, i2);
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public final boolean finishComposingText() {
                super.finishComposingText();
                sendTextToTerminal(getEditable());
                getEditable().clear();
                return true;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void sendTextToTerminal(Editable editable) {
                boolean z;
                TerminalView terminalView = TerminalView.this;
                terminalView.stopTextSelectionMode();
                int length = editable.length();
                int i = 0;
                while (i < length) {
                    char cCharAt = editable.charAt(i);
                    boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                    int codePoint = cCharAt;
                    if (zIsHighSurrogate) {
                        i++;
                        codePoint = i < length ? Character.toCodePoint(cCharAt, editable.charAt(i)) : 65533;
                    }
                    TintInfo tintInfo = (TintInfo) terminalView.mClient;
                    tintInfo.getClass();
                    int upperCase = codePoint;
                    if (tintInfo.readExtraKeysSpecialButton(SpecialButton.SHIFT)) {
                        upperCase = Character.toUpperCase(codePoint);
                    }
                    if (upperCase > 31 || upperCase == 27) {
                        z = false;
                    } else {
                        int i2 = upperCase;
                        if (upperCase == 10) {
                            i2 = 13;
                        }
                        switch (i2) {
                            case 28:
                                upperCase = 92;
                                break;
                            case 29:
                                upperCase = 93;
                                break;
                            case 30:
                                upperCase = 94;
                                break;
                            case 31:
                                upperCase = 95;
                                break;
                            default:
                                upperCase = i2 + 96;
                                break;
                        }
                        z = true;
                    }
                    terminalView.inputCodePoint(0, upperCase, z, false);
                    i++;
                }
            }
        };
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mTextSelectionCursorController != null) {
            stopTextSelectionMode();
            getViewTreeObserver().removeOnTouchModeChangeListener(this.mTextSelectionCursorController);
            this.mTextSelectionCursorController.getClass();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int codePoint;
        int i8;
        boolean z;
        int i9;
        boolean z2;
        int[] iArr;
        int i10;
        long j;
        int i11;
        boolean z3;
        int i12;
        float f;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        TerminalEmulator terminalEmulator;
        boolean z4;
        short s;
        TerminalRenderer terminalRenderer;
        int i18;
        float f2;
        int i19;
        TerminalView terminalView = this;
        TerminalEmulator terminalEmulator2 = terminalView.mEmulator;
        if (terminalEmulator2 == null) {
            canvas.drawColor(-16777216);
            return;
        }
        TextSelectionCursorController textSelectionCursorController = terminalView.mTextSelectionCursorController;
        if (textSelectionCursorController != null) {
            int i20 = textSelectionCursorController.mSelY1;
            int i21 = textSelectionCursorController.mSelY2;
            int i22 = textSelectionCursorController.mSelX1;
            i3 = textSelectionCursorController.mSelX2;
            i = i20;
            i2 = i21;
            i4 = i22;
        } else {
            i = -1;
            i2 = -1;
            i3 = -1;
            i4 = -1;
        }
        TerminalRenderer terminalRenderer2 = terminalView.mRenderer;
        int i23 = terminalView.mTopRow;
        terminalRenderer2.getClass();
        boolean zIsDecsetInternalBitSet = terminalEmulator2.isDecsetInternalBitSet(2);
        int i24 = terminalEmulator2.mRows + i23;
        int i25 = terminalEmulator2.mColumns;
        int i26 = terminalEmulator2.mCursorCol;
        int i27 = terminalEmulator2.mCursorRow;
        boolean zIsDecsetInternalBitSet2 = terminalEmulator2.isDecsetInternalBitSet(16);
        TerminalBuffer terminalBuffer = terminalEmulator2.mScreen;
        int[] iArr2 = terminalEmulator2.mColors.mCurrentColors;
        int i28 = terminalEmulator2.mCursorStyle;
        if (zIsDecsetInternalBitSet) {
            canvas.drawColor(iArr2[256], PorterDuff.Mode.SRC);
        }
        float f3 = terminalRenderer2.mFontLineSpacingAndAscent;
        while (i23 < i24) {
            float f4 = f3 + terminalRenderer2.mFontLineSpacing;
            int i29 = (i23 == i27 && zIsDecsetInternalBitSet2) ? i26 : -1;
            if (i23 < i || i23 > i2) {
                i5 = -1;
                i6 = -1;
            } else {
                int i30 = i23 == i ? i4 : -1;
                i6 = i23 == i2 ? i3 : terminalEmulator2.mColumns;
                i5 = i30;
            }
            TerminalEmulator terminalEmulator3 = terminalEmulator2;
            TerminalRow terminalRowAllocateFullLineIfNecessary = terminalBuffer.allocateFullLineIfNecessary(terminalBuffer.externalToInternalRow(i23));
            int i31 = i;
            char[] cArr = terminalRowAllocateFullLineIfNecessary.mText;
            int i32 = i2;
            long j2 = 0;
            short s2 = terminalRowAllocateFullLineIfNecessary.mSpaceUsed;
            int i33 = i23;
            float f5 = f4;
            int i34 = i24;
            int i35 = i26;
            int i36 = -1;
            float f6 = 0.0f;
            int i37 = 0;
            int i38 = 0;
            boolean z5 = false;
            boolean z6 = false;
            int i39 = 0;
            boolean z7 = false;
            while (i37 < i25) {
                int i40 = i25;
                char c = cArr[i38];
                boolean zIsHighSurrogate = Character.isHighSurrogate(c);
                float f7 = f6;
                int i41 = zIsHighSurrogate ? 2 : 1;
                if (zIsHighSurrogate) {
                    i7 = i27;
                    codePoint = Character.toCodePoint(c, cArr[i38 + 1]);
                } else {
                    i7 = i27;
                    codePoint = c;
                }
                int iWidth = WcWidth.width(codePoint);
                TerminalBuffer terminalBuffer2 = terminalBuffer;
                boolean z8 = i29 == i37 || (iWidth == 2 && i29 == i37 + 1);
                if (i37 < i5 || i37 > i6) {
                    i8 = i5;
                    z = false;
                } else {
                    i8 = i5;
                    z = true;
                }
                int i42 = i6;
                long j3 = terminalRowAllocateFullLineIfNecessary.mStyle[i37];
                float[] fArr = terminalRenderer2.asciiMeasures;
                TerminalRow terminalRow = terminalRowAllocateFullLineIfNecessary;
                float fMeasureText = codePoint < fArr.length ? fArr[codePoint] : terminalRenderer2.mTextPaint.measureText(cArr, i38, i41);
                boolean z9 = ((double) Math.abs((fMeasureText / terminalRenderer2.mFontWidth) - ((float) iWidth))) > 0.01d;
                if (j3 == j2 && z8 == z5 && z == z6 && !z9 && !z7) {
                    i9 = i37;
                    terminalRenderer = terminalRenderer2;
                    iArr = iArr2;
                    i10 = i28;
                    j3 = j2;
                    s = s2;
                    i18 = i36;
                    f = f5;
                    i13 = 2;
                    i12 = i38;
                    i14 = i41;
                    i11 = i29;
                    i16 = i32;
                    i19 = i39;
                    f2 = f7;
                    i15 = iWidth;
                    i17 = i31;
                    terminalEmulator = terminalEmulator3;
                } else {
                    if (i37 == 0) {
                        i9 = i37;
                        terminalRenderer = terminalRenderer2;
                        i12 = i38;
                        i15 = iWidth;
                        z2 = z8;
                        iArr = iArr2;
                        i10 = i28;
                        i11 = i29;
                        i16 = i32;
                        f = f5;
                        i13 = 2;
                        i14 = i41;
                        i17 = i31;
                        terminalEmulator = terminalEmulator3;
                        z4 = z;
                        s = s2;
                    } else {
                        boolean z10 = z5;
                        int i43 = i37 - i36;
                        int i44 = i38 - i39;
                        int i45 = z10 ? iArr2[258] : 0;
                        boolean z11 = z10 && i28 == 0;
                        if (zIsDecsetInternalBitSet || z11 || z6) {
                            i9 = i37;
                            z2 = z8;
                            iArr = iArr2;
                            i10 = i28;
                            j = j2;
                            i11 = i29;
                            z3 = true;
                        } else {
                            i9 = i37;
                            z2 = z8;
                            iArr = iArr2;
                            i10 = i28;
                            j = j2;
                            i11 = i29;
                            z3 = false;
                        }
                        int i46 = i36;
                        i12 = i38;
                        TerminalRenderer terminalRenderer3 = terminalRenderer2;
                        f = f5;
                        int i47 = i39;
                        i13 = 2;
                        i14 = i41;
                        i15 = iWidth;
                        i16 = i32;
                        i17 = i31;
                        terminalEmulator = terminalEmulator3;
                        z4 = z;
                        s = s2;
                        terminalRenderer3.drawTextRun(canvas, cArr, iArr, f, i46, i43, i47, i44, f7, i45, i10, j, z3);
                        terminalRenderer = terminalRenderer3;
                    }
                    i18 = i9;
                    z6 = z4;
                    f2 = 0.0f;
                    i19 = i12;
                    z5 = z2;
                    z7 = z9;
                }
                f6 = f2 + fMeasureText;
                int i48 = i9 + i15;
                int i49 = i12 + i14;
                while (i49 < s) {
                    char c2 = cArr[i49];
                    boolean zIsHighSurrogate2 = Character.isHighSurrogate(c2);
                    int codePoint2 = c2;
                    if (zIsHighSurrogate2) {
                        codePoint2 = Character.toCodePoint(c2, cArr[i49 + 1]);
                    }
                    if (WcWidth.width(codePoint2) <= 0) {
                        i49 += Character.isHighSurrogate(cArr[i49]) ? i13 : 1;
                    }
                }
                s2 = s;
                i36 = i18;
                iArr2 = iArr;
                f5 = f;
                i39 = i19;
                i37 = i48;
                i38 = i49;
                i28 = i10;
                terminalEmulator3 = terminalEmulator;
                i31 = i17;
                i32 = i16;
                i29 = i11;
                i25 = i40;
                terminalBuffer = terminalBuffer2;
                i27 = i7;
                i5 = i8;
                j2 = j3;
                terminalRowAllocateFullLineIfNecessary = terminalRow;
                terminalRenderer2 = terminalRenderer;
                i6 = i42;
            }
            int i50 = i36;
            TerminalRenderer terminalRenderer4 = terminalRenderer2;
            boolean z12 = z5;
            boolean z13 = z6;
            int i51 = i25;
            int i52 = i27;
            TerminalBuffer terminalBuffer3 = terminalBuffer;
            int[] iArr3 = iArr2;
            int i53 = i28;
            long j4 = j2;
            float f8 = f5;
            int i54 = i39;
            int i55 = i32;
            int i56 = i31;
            TerminalEmulator terminalEmulator4 = terminalEmulator3;
            terminalRenderer4.drawTextRun(canvas, cArr, iArr3, f8, i50, i51 - i50, i54, i38 - i54, f6, z12 ? iArr3[258] : 0, i53, j4, zIsDecsetInternalBitSet || (z12 && i53 == 0) || z13);
            i23 = i33 + 1;
            terminalView = this;
            iArr2 = iArr3;
            f3 = f8;
            i28 = i53;
            i = i56;
            i2 = i55;
            i24 = i34;
            i26 = i35;
            i25 = i51;
            terminalBuffer = terminalBuffer3;
            i27 = i52;
            terminalRenderer2 = terminalRenderer4;
            terminalEmulator2 = terminalEmulator4;
        }
        TextSelectionCursorController textSelectionCursorController2 = terminalView.mTextSelectionCursorController;
        if (textSelectionCursorController2 == null || !textSelectionCursorController2.mIsSelectingText) {
            return;
        }
        textSelectionCursorController2.mStartHandle.positionAtCursor(textSelectionCursorController2.mSelX1, textSelectionCursorController2.mSelY1, false);
        textSelectionCursorController2.mEndHandle.positionAtCursor(textSelectionCursorController2.mSelX2 + 1, textSelectionCursorController2.mSelY2, false);
        ActionMode actionMode = textSelectionCursorController2.mActionMode;
        if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (this.mEmulator == null || !motionEvent.isFromSource(8194) || motionEvent.getAction() != 8) {
            return false;
        }
        doScroll(motionEvent, motionEvent.getAxisValue(9) > 0.0f ? -3 : 3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f0  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r19, android.view.KeyEvent r20) {
        /*
            Method dump skipped, instruction units count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.view.TerminalView.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyUp(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            com.termux.terminal.TerminalEmulator r0 = r4.mEmulator
            r1 = 4
            r2 = 1
            if (r0 != 0) goto L9
            if (r5 == r1) goto L9
            goto L3a
        L9:
            com.termux.view.TerminalViewClient r0 = r4.mClient
            androidx.appcompat.widget.TintInfo r0 = (androidx.appcompat.widget.TintInfo) r0
            if (r5 != r1) goto L24
            java.lang.Object r1 = r0.mTintList
            com.termux.app.TermuxActivity r1 = (com.termux.app.TermuxActivity) r1
            com.termux.view.TerminalView r3 = r1.mTerminalView
            com.termux.terminal.TerminalEmulator r3 = r3.mEmulator
            if (r3 != 0) goto L24
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto L22
            r1.finish()
        L22:
            r0 = r2
            goto L29
        L24:
            r1 = 0
            boolean r0 = r0.handleVirtualKeys(r5, r6, r1)
        L29:
            if (r0 == 0) goto L2f
            r4.invalidate()
            return r2
        L2f:
            boolean r0 = r6.isSystem()
            if (r0 == 0) goto L3a
            boolean r4 = super.onKeyUp(r5, r6)
            return r4
        L3a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.view.TerminalView.onKeyUp(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScreenUpdated() {
        /*
            r6 = this;
            com.termux.terminal.TerminalEmulator r0 = r6.mEmulator
            if (r0 != 0) goto L5
            goto L69
        L5:
            com.termux.terminal.TerminalBuffer r0 = r0.mScreen
            int r0 = r0.mActiveTranscriptRows
            int r1 = r6.mTopRow
            int r2 = -r0
            if (r1 >= r2) goto L10
            r6.mTopRow = r2
        L10:
            boolean r1 = r6.isSelectingText()
            r3 = 0
            if (r1 != 0) goto L1d
            com.termux.terminal.TerminalEmulator r1 = r6.mEmulator
            boolean r1 = r1.mAutoScrollDisabled
            if (r1 == 0) goto L39
        L1d:
            com.termux.terminal.TerminalEmulator r1 = r6.mEmulator
            int r1 = r1.mScrollCounter
            int r4 = r6.mTopRow
            int r5 = -r4
            int r5 = r5 + r1
            if (r5 <= r0) goto L46
            boolean r0 = r6.isSelectingText()
            if (r0 == 0) goto L30
            r6.stopTextSelectionMode()
        L30:
            com.termux.terminal.TerminalEmulator r0 = r6.mEmulator
            boolean r0 = r0.mAutoScrollDisabled
            if (r0 == 0) goto L39
            r6.mTopRow = r2
            goto L57
        L39:
            int r0 = r6.mTopRow
            if (r0 == 0) goto L57
            r1 = -3
            if (r0 >= r1) goto L43
            r6.awakenScrollBars()
        L43:
            r6.mTopRow = r3
            goto L57
        L46:
            int r4 = r4 - r1
            r6.mTopRow = r4
            com.termux.view.TextSelectionCursorController r0 = r6.mTextSelectionCursorController
            if (r0 == 0) goto L57
            int r2 = r0.mSelY1
            int r2 = r2 - r1
            r0.mSelY1 = r2
            int r2 = r0.mSelY2
            int r2 = r2 - r1
            r0.mSelY2 = r2
        L57:
            com.termux.terminal.TerminalEmulator r0 = r6.mEmulator
            r0.mScrollCounter = r3
            r6.invalidate()
            boolean r0 = r6.mAccessibilityEnabled
            if (r0 == 0) goto L69
            java.lang.CharSequence r0 = r6.getText()
            r6.setContentDescription(r0)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.view.TerminalView.onScreenUpdated():void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        updateSize();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ClipData.Item itemAt;
        if (this.mEmulator != null) {
            int action = motionEvent.getAction();
            boolean zIsSelectingText = isSelectingText();
            ExtraKeyButton extraKeyButton = this.mGestureRecognizer;
            if (zIsSelectingText) {
                updateFloatingToolbarVisibility(motionEvent);
                extraKeyButton.onTouchEvent(motionEvent);
                return true;
            }
            if (motionEvent.isFromSource(8194)) {
                if (motionEvent.isButtonPressed(2)) {
                    if (action == 0) {
                        showContextMenu();
                    }
                } else if (motionEvent.isButtonPressed(4)) {
                    ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
                    if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null) {
                        CharSequence charSequenceCoerceToText = itemAt.coerceToText(getContext());
                        if (!TextUtils.isEmpty(charSequenceCoerceToText)) {
                            this.mEmulator.paste(charSequenceCoerceToText.toString());
                        }
                    }
                } else if (this.mEmulator.isMouseTrackingActive()) {
                    int action2 = motionEvent.getAction();
                    if (action2 == 0 || action2 == 1) {
                        sendMouseEventCode(motionEvent, 0, motionEvent.getAction() == 0);
                    } else if (action2 == 2) {
                        sendMouseEventCode(motionEvent, 32, true);
                    }
                }
            }
            extraKeyButton.onTouchEvent(motionEvent);
            return true;
        }
        return true;
    }

    public final void sendMouseEventCode(MotionEvent motionEvent, int i, boolean z) {
        int[] columnAndRow = getColumnAndRow(motionEvent, false);
        int i2 = columnAndRow[0] + 1;
        int i3 = columnAndRow[1] + 1;
        if (z && (i == 65 || i == 64)) {
            if (this.mMouseStartDownTime == motionEvent.getDownTime()) {
                i2 = this.mMouseScrollStartX;
                i3 = this.mMouseScrollStartY;
            } else {
                this.mMouseStartDownTime = motionEvent.getDownTime();
                this.mMouseScrollStartX = i2;
                this.mMouseScrollStartY = i3;
            }
        }
        TerminalEmulator terminalEmulator = this.mEmulator;
        boolean z2 = this.mShiftHeld;
        boolean z3 = this.mAltHeld;
        boolean z4 = this.mCtrlHeld;
        TerminalSession terminalSession = terminalEmulator.mSession;
        if (i2 < 1) {
            i2 = 1;
        }
        int i4 = terminalEmulator.mColumns;
        if (i2 > i4) {
            i2 = i4;
        }
        if (i3 < 1) {
            i3 = 1;
        }
        int i5 = terminalEmulator.mRows;
        if (i3 > i5) {
            i3 = i5;
        }
        int i6 = (z2 ? 4 : 0) + (z3 ? 8 : 0) + (z4 ? 16 : 0);
        if (i != 32 || terminalEmulator.isDecsetInternalBitSet(128)) {
            if (terminalEmulator.isDecsetInternalBitSet(512)) {
                StringBuilder sb = new StringBuilder("\u001b[<%d;%d;%d");
                sb.append(z ? 'M' : 'm');
                terminalSession.write(String.format(sb.toString(), Integer.valueOf(i | i6), Integer.valueOf(i2), Integer.valueOf(i3)));
                return;
            }
            if (!z) {
                i = 3;
            }
            if (i2 > 223 || i3 > 223) {
                return;
            }
            byte[] bArr = {27, 91, 77, (byte) ((i + 32) | i6), (byte) (i2 + 32), (byte) (i3 + 32)};
            if (terminalSession.mShellPid > 0) {
                terminalSession.mTerminalToProcessIOQueue.write(bArr, 6);
            }
        }
    }

    public void setTerminalViewClient(TerminalViewClient terminalViewClient) {
        this.mClient = terminalViewClient;
    }

    public void setTextSize(int i) {
        TerminalRenderer terminalRenderer = this.mRenderer;
        this.mRenderer = new TerminalRenderer(terminalRenderer == null ? Typeface.MONOSPACE : terminalRenderer.mTypeface, i);
        updateSize();
    }

    public void setTopRow(int i) {
        this.mTopRow = i;
    }

    public void setTypeface(Typeface typeface) {
        this.mRenderer = new TerminalRenderer(typeface, this.mRenderer.mTextSize);
        updateSize();
        invalidate();
    }

    public final void stopTextSelectionMode() {
        TextSelectionCursorController textSelectionCursorController = getTextSelectionCursorController();
        if (textSelectionCursorController.mIsSelectingText && System.currentTimeMillis() - textSelectionCursorController.mShowStartTime >= 300) {
            textSelectionCursorController.mStartHandle.hide();
            textSelectionCursorController.mEndHandle.hide();
            ActionMode actionMode = textSelectionCursorController.mActionMode;
            if (actionMode != null) {
                actionMode.finish();
            }
            textSelectionCursorController.mSelY2 = -1;
            textSelectionCursorController.mSelX2 = -1;
            textSelectionCursorController.mSelY1 = -1;
            textSelectionCursorController.mSelX1 = -1;
            textSelectionCursorController.mIsSelectingText = false;
            ((TermuxActivity) ((TintInfo) this.mClient).mTintList).getDrawer().setDrawerLockMode(isSelectingText() ? 1 : 0);
            invalidate();
        }
    }

    public final void updateFloatingToolbarVisibility(MotionEvent motionEvent) {
        if (getTextSelectionActionMode() != null) {
            int actionMasked = motionEvent.getActionMasked();
            TerminalView$$ExternalSyntheticLambda0 terminalView$$ExternalSyntheticLambda0 = this.mShowFloatingToolbar;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (getTextSelectionActionMode() != null) {
                        removeCallbacks(terminalView$$ExternalSyntheticLambda0);
                        getTextSelectionActionMode().hide(-1L);
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    return;
                }
            }
            if (getTextSelectionActionMode() != null) {
                postDelayed(terminalView$$ExternalSyntheticLambda0, ViewConfiguration.getDoubleTapTimeout());
            }
        }
    }

    public final void updateSize() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0 || this.mTermSession == null) {
            return;
        }
        int iMax = Math.max(4, (int) (width / this.mRenderer.mFontWidth));
        TerminalRenderer terminalRenderer = this.mRenderer;
        int iMax2 = Math.max(4, (height - terminalRenderer.mFontLineSpacingAndAscent) / terminalRenderer.mFontLineSpacing);
        TerminalEmulator terminalEmulator = this.mEmulator;
        if (terminalEmulator != null && iMax == terminalEmulator.mColumns && iMax2 == terminalEmulator.mRows) {
            return;
        }
        TerminalRenderer terminalRenderer2 = this.mRenderer;
        this.mTermSession.updateSize(iMax, iMax2, (int) terminalRenderer2.mFontWidth, terminalRenderer2.mFontLineSpacing);
        this.mEmulator = this.mTermSession.mEmulator;
        this.mTopRow = 0;
        scrollTo(0, 0);
        invalidate();
    }

    /* JADX INFO: renamed from: com.termux.view.TerminalView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 {
        public boolean scrolledWithFinger;
        public final /* synthetic */ Object this$0;

        public AnonymousClass1(BottomSheetBehavior bottomSheetBehavior, boolean z) {
            this.this$0 = bottomSheetBehavior;
            this.scrolledWithFinger = z;
        }

        public AnonymousClass1(TerminalView terminalView) {
            this.this$0 = terminalView;
        }
    }
}
