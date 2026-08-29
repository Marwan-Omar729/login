package com.termux.app.extrakeys;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Scroller;
import androidx.appcompat.widget.TintInfo;
import com.termux.app.TermuxActivity;
import com.termux.app.extrakeys.ExtraKeyButton;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.terminal.TerminalBuffer;
import com.termux.terminal.TerminalEmulator;
import com.termux.view.TerminalView;
import com.termux.view.TextSelectionCursorController;
import com.termux.view.TextSelectionCursorController.AnonymousClass1;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraKeyButton {
    public final Object display;
    public final Object key;
    public boolean macro;
    public final Object popup;

    /* JADX WARN: Multi-variable type inference failed */
    public ExtraKeyButton(JSONObject jSONObject, ExtraKeyButton extraKeyButton, final ExtraKeysView.AnonymousClass1 anonymousClass1, ExtraKeysView.AnonymousClass1 anonymousClass12) throws JSONException {
        String string;
        String string2;
        String[] strArrSplit;
        String string3 = null;
        try {
            string = jSONObject.getString("key");
        } catch (JSONException unused) {
            string = null;
        }
        try {
            string2 = jSONObject.getString("macro");
        } catch (JSONException unused2) {
            string2 = null;
        }
        if (string != null && string2 != null) {
            throw new JSONException("Both key and macro can't be set for the same key. key: \"" + string + "\", macro: \"" + string2 + "\"");
        }
        if (string != null) {
            strArrSplit = new String[]{string};
            this.macro = false;
        } else {
            if (string2 == null) {
                throw new JSONException("All keys have to specify either key or macro");
            }
            strArrSplit = string2.split(" ");
            this.macro = true;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            String str = strArrSplit[i];
            strArrSplit[i] = (String) anonymousClass12.getOrDefault(str, str);
        }
        this.key = TextUtils.join(" ", strArrSplit);
        try {
            string3 = jSONObject.getString("display");
        } catch (JSONException unused3) {
        }
        if (string3 != null) {
            this.display = string3;
        } else {
            this.display = (String) Arrays.stream(strArrSplit).map(new Function() { // from class: com.termux.app.extrakeys.ExtraKeyButton$$ExternalSyntheticLambda0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String str2 = (String) obj;
                    return (String) anonymousClass1.getOrDefault(str2, str2);
                }
            }).collect(Collectors.joining(" "));
        }
        this.popup = extraKeyButton;
    }

    public void onTouchEvent(MotionEvent motionEvent) {
        ((GestureDetector) this.key).onTouchEvent(motionEvent);
        ((ScaleGestureDetector) this.display).onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.macro = false;
            return;
        }
        if (action == 1 && !this.macro) {
            TerminalView.AnonymousClass1 anonymousClass1 = (TerminalView.AnonymousClass1) this.popup;
            TerminalView terminalView = (TerminalView) anonymousClass1.this$0;
            terminalView.mScrollRemainder = 0.0f;
            TerminalEmulator terminalEmulator = terminalView.mEmulator;
            if (terminalEmulator == null || !terminalEmulator.isMouseTrackingActive() || motionEvent.isFromSource(8194) || terminalView.isSelectingText() || anonymousClass1.scrolledWithFinger) {
                anonymousClass1.scrolledWithFinger = false;
            } else {
                terminalView.sendMouseEventCode(motionEvent, 0, true);
                terminalView.sendMouseEventCode(motionEvent, 0, false);
            }
        }
    }

    public ExtraKeyButton(Context context, TerminalView.AnonymousClass1 anonymousClass1) {
        this.popup = anonymousClass1;
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.termux.view.GestureAndScaleRecognizer$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                motionEvent.getX();
                motionEvent.getY();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TerminalView.AnonymousClass1 anonymousClass12 = (TerminalView.AnonymousClass1) this.this$0.popup;
                TerminalView terminalView = (TerminalView) anonymousClass12.this$0;
                TerminalEmulator terminalEmulator = terminalView.mEmulator;
                Scroller scroller = terminalView.mScroller;
                if (terminalEmulator == null || !scroller.isFinished()) {
                    return true;
                }
                boolean zIsMouseTrackingActive = terminalView.mEmulator.isMouseTrackingActive();
                if (zIsMouseTrackingActive) {
                    int i = -((int) (f2 * 0.25f));
                    int i2 = terminalView.mEmulator.mRows;
                    scroller.fling(0, 0, 0, i, 0, 0, (-i2) / 2, i2 / 2);
                } else {
                    scroller.fling(0, terminalView.mTopRow, 0, -((int) (f2 * 0.25f)), 0, 0, -terminalView.mEmulator.mScreen.mActiveTranscriptRows, 0);
                }
                terminalView.post(new Runnable() { // from class: com.termux.view.TerminalView.1.1
                    public int mLastY = 0;
                    public final /* synthetic */ AnonymousClass1 this$1;
                    public final /* synthetic */ MotionEvent val$e2;
                    public final /* synthetic */ boolean val$mouseTrackingAtStartOfFling;

                    public RunnableC00001(AnonymousClass1 anonymousClass122, boolean zIsMouseTrackingActive2, MotionEvent motionEvent22) {
                        z = zIsMouseTrackingActive2;
                        motionEvent = motionEvent22;
                        anonymousClass1 = anonymousClass122;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TerminalView terminalView2 = (TerminalView) anonymousClass1.this$0;
                        boolean zIsMouseTrackingActive2 = terminalView2.mEmulator.isMouseTrackingActive();
                        boolean z = z;
                        if (z != zIsMouseTrackingActive2) {
                            terminalView2.mScroller.abortAnimation();
                            return;
                        }
                        if (terminalView2.mScroller.isFinished()) {
                            return;
                        }
                        boolean zComputeScrollOffset = terminalView2.mScroller.computeScrollOffset();
                        int currY = terminalView2.mScroller.getCurrY();
                        terminalView2.doScroll(motionEvent, currY - (z ? this.mLastY : terminalView2.mTopRow));
                        this.mLastY = currY;
                        if (zComputeScrollOffset) {
                            terminalView2.post(this);
                        }
                    }
                });
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                ExtraKeyButton extraKeyButton = this.this$0;
                TerminalView terminalView = (TerminalView) ((TerminalView.AnonymousClass1) extraKeyButton.popup).this$0;
                if (!((ScaleGestureDetector) terminalView.mGestureRecognizer.display).isInProgress()) {
                    terminalView.mClient.getClass();
                    if (!terminalView.isSelectingText()) {
                        terminalView.performHapticFeedback(0);
                        if (terminalView.requestFocus()) {
                            final TextSelectionCursorController textSelectionCursorController = terminalView.getTextSelectionCursorController();
                            TerminalView terminalView2 = textSelectionCursorController.terminalView;
                            int[] columnAndRow = terminalView2.getColumnAndRow(motionEvent, true);
                            int i = columnAndRow[0];
                            textSelectionCursorController.mSelX2 = i;
                            textSelectionCursorController.mSelX1 = i;
                            int i2 = columnAndRow[1];
                            textSelectionCursorController.mSelY2 = i2;
                            textSelectionCursorController.mSelY1 = i2;
                            TerminalBuffer terminalBuffer = terminalView2.mEmulator.mScreen;
                            if (!" ".equals(terminalBuffer.getSelectedText(i, i2, i, i2, true, false))) {
                                while (true) {
                                    int i3 = textSelectionCursorController.mSelX1;
                                    if (i3 <= 0) {
                                        break;
                                    }
                                    int i4 = i3 - 1;
                                    int i5 = textSelectionCursorController.mSelY1;
                                    if (terminalBuffer.getSelectedText(i4, i5, i4, i5, true, false).isEmpty()) {
                                        break;
                                    } else {
                                        textSelectionCursorController.mSelX1--;
                                    }
                                }
                                while (true) {
                                    int i6 = textSelectionCursorController.mSelX2;
                                    if (i6 >= terminalView2.mEmulator.mColumns - 1) {
                                        break;
                                    }
                                    int i7 = i6 + 1;
                                    int i8 = textSelectionCursorController.mSelY1;
                                    if (terminalBuffer.getSelectedText(i7, i8, i7, i8, true, false).isEmpty()) {
                                        break;
                                    } else {
                                        textSelectionCursorController.mSelX2++;
                                    }
                                }
                            }
                            textSelectionCursorController.mStartHandle.positionAtCursor(textSelectionCursorController.mSelX1, textSelectionCursorController.mSelY1, true);
                            textSelectionCursorController.mEndHandle.positionAtCursor(textSelectionCursorController.mSelX2 + 1, textSelectionCursorController.mSelY2, true);
                            final TextSelectionCursorController.AnonymousClass1 anonymousClass12 = textSelectionCursorController.new AnonymousClass1();
                            textSelectionCursorController.mActionMode = terminalView2.startActionMode(new ActionMode.Callback2() { // from class: com.termux.view.TextSelectionCursorController.2
                                @Override // android.view.ActionMode.Callback
                                public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                                    anonymousClass12.onActionItemClicked(actionMode, menuItem);
                                    return true;
                                }

                                @Override // android.view.ActionMode.Callback
                                public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                                    anonymousClass12.onCreateActionMode(actionMode, menu);
                                    return true;
                                }

                                @Override // android.view.ActionMode.Callback2
                                public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
                                    TextSelectionCursorController textSelectionCursorController2 = textSelectionCursorController;
                                    float f = textSelectionCursorController2.mSelX1;
                                    TerminalView terminalView3 = textSelectionCursorController2.terminalView;
                                    int iRound = Math.round(f * terminalView3.mRenderer.mFontWidth);
                                    int iRound2 = Math.round(textSelectionCursorController2.mSelX2 * terminalView3.mRenderer.mFontWidth);
                                    int iRound3 = Math.round(((textSelectionCursorController2.mSelY1 - 1) - terminalView3.getTopRow()) * terminalView3.mRenderer.mFontLineSpacing);
                                    int iRound4 = Math.round(((textSelectionCursorController2.mSelY2 + 1) - terminalView3.getTopRow()) * terminalView3.mRenderer.mFontLineSpacing);
                                    if (iRound > iRound2) {
                                        iRound2 = iRound;
                                        iRound = iRound2;
                                    }
                                    int bottom = terminalView3.getBottom();
                                    int i9 = textSelectionCursorController2.mHandleHeight;
                                    int i10 = iRound3 + i9;
                                    int i11 = iRound4 + i9;
                                    if (i10 > bottom) {
                                        i10 = bottom;
                                    }
                                    if (i11 <= bottom) {
                                        bottom = i11;
                                    }
                                    rect.set(iRound, i10, iRound2, bottom);
                                }

                                @Override // android.view.ActionMode.Callback
                                public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                                    return false;
                                }

                                @Override // android.view.ActionMode.Callback
                                public final void onDestroyActionMode(ActionMode actionMode) {
                                }
                            }, 1);
                            textSelectionCursorController.mShowStartTime = System.currentTimeMillis();
                            textSelectionCursorController.mIsSelectingText = true;
                            ((TermuxActivity) ((TintInfo) terminalView.mClient).mTintList).getDrawer().setDrawerLockMode(terminalView.isSelectingText() ? 1 : 0);
                            terminalView.invalidate();
                        }
                    }
                }
                extraKeyButton.macro = true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TerminalView.AnonymousClass1 anonymousClass12 = (TerminalView.AnonymousClass1) this.this$0.popup;
                TerminalView terminalView = (TerminalView) anonymousClass12.this$0;
                TerminalEmulator terminalEmulator = terminalView.mEmulator;
                if (terminalEmulator == null) {
                    return true;
                }
                if (terminalEmulator.isMouseTrackingActive() && motionEvent2.isFromSource(8194)) {
                    terminalView.sendMouseEventCode(motionEvent2, 32, true);
                    return true;
                }
                anonymousClass12.scrolledWithFinger = true;
                float f3 = f2 + terminalView.mScrollRemainder;
                int i = (int) (f3 / terminalView.mRenderer.mFontLineSpacing);
                terminalView.mScrollRemainder = f3 - (r1 * i);
                terminalView.doScroll(motionEvent2, i);
                return true;
            }
        }, null, true);
        this.key = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.termux.view.GestureAndScaleRecognizer$2
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                TerminalView terminalView = (TerminalView) ((TerminalView.AnonymousClass1) this.this$0.popup).this$0;
                if (terminalView.mEmulator == null) {
                    return true;
                }
                if (terminalView.isSelectingText()) {
                    terminalView.stopTextSelectionMode();
                    return true;
                }
                terminalView.requestFocus();
                TermuxActivity termuxActivity = (TermuxActivity) ((TintInfo) terminalView.mClient).mTintList;
                if (termuxActivity.getCurrentSession() == null || termuxActivity.getCurrentSession().mEmulator.isMouseTrackingActive() || motionEvent.isFromSource(8194)) {
                    return true;
                }
                ((InputMethodManager) termuxActivity.getSystemService(InputMethodManager.class)).showSoftInput(termuxActivity.mTerminalView, 0);
                return true;
            }
        });
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.termux.view.GestureAndScaleRecognizer$3
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector2) {
                TerminalView.AnonymousClass1 anonymousClass12 = (TerminalView.AnonymousClass1) this.this$0.popup;
                scaleGestureDetector2.getFocusX();
                scaleGestureDetector2.getFocusY();
                float scaleFactor = scaleGestureDetector2.getScaleFactor();
                TerminalView terminalView = (TerminalView) anonymousClass12.this$0;
                if (terminalView.mEmulator != null && !terminalView.isSelectingText()) {
                    float f = terminalView.mScaleFactor * scaleFactor;
                    terminalView.mScaleFactor = f;
                    TintInfo tintInfo = (TintInfo) terminalView.mClient;
                    tintInfo.getClass();
                    if (f < 0.9f || f > 1.1f) {
                        tintInfo.changeFontSize(f > 1.0f);
                        f = 1.0f;
                    }
                    terminalView.mScaleFactor = f;
                }
                return true;
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector2) {
                return true;
            }
        });
        this.display = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
    }
}
