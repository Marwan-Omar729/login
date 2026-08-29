package com.termux.view;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.PopupWindow;
import com.termux.R;
import com.termux.terminal.TerminalBuffer;
import com.termux.terminal.TerminalEmulator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TextSelectionHandleView extends View {
    public final TextSelectionCursorController mCursorController;
    public PopupWindow mHandle;
    public Drawable mHandleDrawable;
    public int mHandleHeight;
    public final Drawable mHandleLeftDrawable;
    public final Drawable mHandleRightDrawable;
    public int mHandleWidth;
    public float mHotspotX;
    public final int mInitialOrientation;
    public boolean mIsDragging;
    public int mLastParentX;
    public int mLastParentY;
    public long mLastTime;
    public int mOrientation;
    public int mPointX;
    public int mPointY;
    public final int[] mTempCoords;
    public Rect mTempRect;
    public float mTouchOffsetY;
    public float mTouchToWindowOffsetX;
    public float mTouchToWindowOffsetY;
    public final TerminalView terminalView;

    public TextSelectionHandleView(TerminalView terminalView, TextSelectionCursorController textSelectionCursorController, int i) {
        super(terminalView.getContext());
        this.mTempCoords = new int[2];
        this.terminalView = terminalView;
        this.mCursorController = textSelectionCursorController;
        this.mInitialOrientation = i;
        this.mHandleLeftDrawable = getContext().getDrawable(R.drawable.text_select_handle_left_material);
        this.mHandleRightDrawable = getContext().getDrawable(R.drawable.text_select_handle_right_material);
        setOrientation(i);
    }

    public int getHandleHeight() {
        return this.mHandleHeight;
    }

    public int getHandleWidth() {
        return this.mHandleWidth;
    }

    public final void hide() {
        this.mIsDragging = false;
        PopupWindow popupWindow = this.mHandle;
        if (popupWindow != null) {
            popupWindow.dismiss();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            this.mHandle = null;
        }
        invalidate();
    }

    public final boolean isPositionVisible() {
        if (!this.mIsDragging) {
            View view = this.terminalView;
            int width = view.getWidth();
            int height = view.getHeight();
            if (this.mTempRect == null) {
                this.mTempRect = new Rect();
            }
            Rect rect = this.mTempRect;
            rect.left = view.getPaddingLeft();
            rect.top = view.getPaddingTop();
            rect.right = width - view.getPaddingRight();
            rect.bottom = height - view.getPaddingBottom();
            ViewParent parent = view.getParent();
            if (parent != null && parent.getChildVisibleRect(view, rect, null)) {
                int[] iArr = this.mTempCoords;
                view.getLocationInWindow(iArr);
                int i = iArr[0] + this.mPointX + ((int) this.mHotspotX);
                int i2 = iArr[1] + this.mPointY;
                if (i < rect.left || i > rect.right || i2 < rect.top || i2 > rect.bottom) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.mHandleDrawable.setBounds(0, 0, this.mHandleDrawable.getIntrinsicWidth(), this.mHandleDrawable.getIntrinsicHeight());
        this.mHandleDrawable.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.mHandleDrawable.getIntrinsicWidth(), this.mHandleDrawable.getIntrinsicHeight());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        TerminalView terminalView = this.terminalView;
        terminalView.updateFloatingToolbarVisibility(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i2 = 0;
        if (actionMasked == 0) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            this.mTouchToWindowOffsetX = rawX - this.mPointX;
            this.mTouchToWindowOffsetY = rawY - this.mPointY;
            int[] iArr = this.mTempCoords;
            terminalView.getLocationInWindow(iArr);
            this.mLastParentX = iArr[0];
            this.mLastParentY = iArr[1];
            this.mIsDragging = true;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX2 = motionEvent.getRawX();
                float rawY2 = motionEvent.getRawY();
                float f = (rawX2 - this.mTouchToWindowOffsetX) + this.mHotspotX;
                float f2 = (rawY2 - this.mTouchToWindowOffsetY) + 0.0f + this.mTouchOffsetY;
                int iRound = Math.round(f);
                int iRound2 = Math.round(f2);
                TextSelectionCursorController textSelectionCursorController = this.mCursorController;
                TerminalView terminalView2 = textSelectionCursorController.terminalView;
                TerminalEmulator terminalEmulator = terminalView2.mEmulator;
                TerminalBuffer terminalBuffer = terminalEmulator.mScreen;
                int i3 = terminalBuffer.mActiveTranscriptRows + terminalBuffer.mScreenRows;
                int i4 = terminalEmulator.mRows;
                int i5 = i3 - i4;
                TextSelectionHandleView textSelectionHandleView = textSelectionCursorController.mStartHandle;
                TerminalRenderer terminalRenderer = terminalView2.mRenderer;
                if (this == textSelectionHandleView) {
                    int i6 = (int) (iRound / terminalRenderer.mFontWidth);
                    textSelectionCursorController.mSelX1 = i6;
                    int i7 = (int) (((iRound2 - 40.0f) / terminalRenderer.mFontLineSpacing) + terminalView2.mTopRow);
                    textSelectionCursorController.mSelY1 = i7;
                    if (i6 < 0) {
                        textSelectionCursorController.mSelX1 = 0;
                    }
                    int i8 = -i5;
                    if (i7 < i8) {
                        textSelectionCursorController.mSelY1 = i8;
                    } else {
                        int i9 = i4 - 1;
                        if (i7 > i9) {
                            textSelectionCursorController.mSelY1 = i9;
                        }
                    }
                    int i10 = textSelectionCursorController.mSelY1;
                    int i11 = textSelectionCursorController.mSelY2;
                    if (i10 > i11) {
                        textSelectionCursorController.mSelY1 = i11;
                    }
                    if (textSelectionCursorController.mSelY1 == i11) {
                        int i12 = textSelectionCursorController.mSelX1;
                        int i13 = textSelectionCursorController.mSelX2;
                        if (i12 > i13) {
                            textSelectionCursorController.mSelX1 = i13;
                        }
                    }
                    if (terminalBuffer != terminalEmulator.mAltBuffer) {
                        int topRow = terminalView2.getTopRow();
                        int i14 = textSelectionCursorController.mSelY1;
                        if (i14 <= topRow) {
                            i2 = topRow - 1;
                            if (i2 < i8) {
                                i2 = i8;
                            }
                        } else if (i14 < terminalView2.mEmulator.mRows + topRow || (topRow = topRow + 1) <= 0) {
                            i2 = topRow;
                        }
                        terminalView2.setTopRow(i2);
                    }
                    textSelectionCursorController.mSelX1 = TextSelectionCursorController.getValidCurX(terminalBuffer, textSelectionCursorController.mSelY1, textSelectionCursorController.mSelX1);
                } else {
                    int i15 = (int) (iRound / terminalRenderer.mFontWidth);
                    textSelectionCursorController.mSelX2 = i15;
                    int i16 = (int) (((iRound2 - 40.0f) / terminalRenderer.mFontLineSpacing) + terminalView2.mTopRow);
                    textSelectionCursorController.mSelY2 = i16;
                    if (i15 < 0) {
                        textSelectionCursorController.mSelX2 = 0;
                    }
                    int i17 = -i5;
                    if (i16 < i17) {
                        textSelectionCursorController.mSelY2 = i17;
                    } else {
                        int i18 = i4 - 1;
                        if (i16 > i18) {
                            textSelectionCursorController.mSelY2 = i18;
                        }
                    }
                    int i19 = textSelectionCursorController.mSelY1;
                    if (i19 > textSelectionCursorController.mSelY2) {
                        textSelectionCursorController.mSelY2 = i19;
                    }
                    if (i19 == textSelectionCursorController.mSelY2 && (i = textSelectionCursorController.mSelX1) > textSelectionCursorController.mSelX2) {
                        textSelectionCursorController.mSelX2 = i;
                    }
                    if (terminalBuffer != terminalEmulator.mAltBuffer) {
                        int topRow2 = terminalView2.getTopRow();
                        int i20 = textSelectionCursorController.mSelY2;
                        if (i20 <= topRow2) {
                            i2 = topRow2 - 1;
                            if (i2 < i17) {
                                i2 = i17;
                            }
                        } else if (i20 < terminalView2.mEmulator.mRows + topRow2 || (topRow2 = topRow2 + 1) <= 0) {
                            i2 = topRow2;
                        }
                        terminalView2.setTopRow(i2);
                    }
                    textSelectionCursorController.mSelX2 = TextSelectionCursorController.getValidCurX(terminalBuffer, textSelectionCursorController.mSelY2, textSelectionCursorController.mSelX2);
                }
                terminalView2.invalidate();
                return true;
            }
            if (actionMasked != 3) {
                return true;
            }
        }
        this.mIsDragging = false;
        return true;
    }

    public final void positionAtCursor(int i, int i2, boolean z) {
        TerminalView terminalView = this.terminalView;
        int i3 = terminalView.mEmulator.mColumns;
        if (i > i3) {
            i = i3;
        }
        int iRound = Math.round(i * terminalView.mRenderer.mFontWidth);
        int iRound2 = Math.round(((i2 + 1) - terminalView.mTopRow) * terminalView.mRenderer.mFontLineSpacing);
        float f = this.mHotspotX;
        int[] iArr = null;
        if (this.mIsDragging || z) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            if (jCurrentThreadTimeMillis - this.mLastTime >= 50 || z) {
                this.mLastTime = jCurrentThreadTimeMillis;
                int left = terminalView.getLeft();
                int width = terminalView.getWidth();
                int top = terminalView.getTop();
                int height = terminalView.getHeight();
                if (this.mTempRect == null) {
                    this.mTempRect = new Rect();
                }
                Rect rect = this.mTempRect;
                rect.left = terminalView.getPaddingLeft() + left;
                rect.top = terminalView.getPaddingTop() + top;
                rect.right = width - terminalView.getPaddingRight();
                rect.bottom = height - terminalView.getPaddingBottom();
                ViewParent parent = terminalView.getParent();
                if (parent != null && parent.getChildVisibleRect(terminalView, rect, null)) {
                    int i4 = this.mHandleWidth;
                    if (iRound - i4 < rect.left) {
                        if (this.mOrientation != 2) {
                            setOrientation(2);
                        }
                    } else if (i4 + iRound <= rect.right) {
                        int i5 = this.mOrientation;
                        int i6 = this.mInitialOrientation;
                        if (i5 != i6) {
                            setOrientation(i6);
                        }
                    } else if (this.mOrientation != 0) {
                        setOrientation(0);
                    }
                }
            }
        }
        float f2 = iRound;
        PopupWindow popupWindow = this.mHandle;
        if (!(popupWindow != null ? popupWindow.isShowing() : false)) {
            f = this.mHotspotX;
        }
        this.mPointX = (int) (f2 - f);
        this.mPointY = iRound2;
        if (!isPositionVisible()) {
            hide();
            return;
        }
        PopupWindow popupWindow2 = this.mHandle;
        boolean zIsShowing = popupWindow2 != null ? popupWindow2.isShowing() : false;
        int[] iArr2 = this.mTempCoords;
        if (zIsShowing) {
            terminalView.getLocationInWindow(iArr2);
            int i7 = iArr2[0] + this.mPointX;
            int i8 = iArr2[1] + this.mPointY;
            PopupWindow popupWindow3 = this.mHandle;
            if (popupWindow3 != null) {
                popupWindow3.update(i7, i8, getWidth(), getHeight());
            }
            iArr = iArr2;
        } else if (isPositionVisible()) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            PopupWindow popupWindow4 = new PopupWindow(terminalView.getContext(), (AttributeSet) null, android.R.attr.textSelectHandleWindowStyle);
            this.mHandle = popupWindow4;
            popupWindow4.setSplitTouchEnabled(true);
            this.mHandle.setClippingEnabled(false);
            this.mHandle.setWidth(-2);
            this.mHandle.setHeight(-2);
            this.mHandle.setBackgroundDrawable(null);
            this.mHandle.setAnimationStyle(0);
            this.mHandle.setWindowLayoutType(1002);
            this.mHandle.setEnterTransition(null);
            this.mHandle.setExitTransition(null);
            this.mHandle.setContentView(this);
            invalidate();
            terminalView.getLocationInWindow(iArr2);
            int i9 = iArr2[0] + this.mPointX;
            iArr2[0] = i9;
            int i10 = iArr2[1] + this.mPointY;
            iArr2[1] = i10;
            PopupWindow popupWindow5 = this.mHandle;
            if (popupWindow5 != null) {
                popupWindow5.showAtLocation(terminalView, 0, i9, i10);
            }
        } else {
            hide();
        }
        if (this.mIsDragging) {
            if (iArr == null) {
                terminalView.getLocationInWindow(iArr2);
            } else {
                iArr2 = iArr;
            }
            int i11 = iArr2[0];
            if (i11 == this.mLastParentX && iArr2[1] == this.mLastParentY) {
                return;
            }
            this.mTouchToWindowOffsetX += i11 - r15;
            float f3 = this.mTouchToWindowOffsetY;
            int i12 = iArr2[1];
            this.mTouchToWindowOffsetY = f3 + (i12 - this.mLastParentY);
            this.mLastParentX = i11;
            this.mLastParentY = i12;
        }
    }

    public void setOrientation(int i) {
        int intrinsicWidth;
        this.mOrientation = i;
        if (i == 0) {
            Drawable drawable = this.mHandleLeftDrawable;
            this.mHandleDrawable = drawable;
            intrinsicWidth = drawable.getIntrinsicWidth();
            this.mHotspotX = (intrinsicWidth * 3) / 4.0f;
        } else if (i != 2) {
            intrinsicWidth = 0;
        } else {
            Drawable drawable2 = this.mHandleRightDrawable;
            this.mHandleDrawable = drawable2;
            intrinsicWidth = drawable2.getIntrinsicWidth();
            this.mHotspotX = intrinsicWidth / 4.0f;
        }
        this.mHandleHeight = this.mHandleDrawable.getIntrinsicHeight();
        this.mHandleWidth = intrinsicWidth;
        this.mTouchOffsetY = (-r0) * 0.3f;
        invalidate();
    }
}
