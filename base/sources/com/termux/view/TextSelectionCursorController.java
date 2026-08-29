package com.termux.view;

import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewTreeObserver;
import com.termux.R;
import com.termux.app.TermuxService;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.terminal.TerminalBuffer;
import com.termux.terminal.TerminalEmulator;
import com.termux.terminal.TerminalSession;
import com.termux.terminal.WcWidth;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TextSelectionCursorController implements ViewTreeObserver.OnTouchModeChangeListener {
    public ActionMode mActionMode;
    public final TextSelectionHandleView mEndHandle;
    public final int mHandleHeight;
    public final TextSelectionHandleView mStartHandle;
    public String mStoredSelectedText;
    public final TerminalView terminalView;
    public boolean mIsSelectingText = false;
    public long mShowStartTime = System.currentTimeMillis();
    public int mSelX1 = -1;
    public int mSelX2 = -1;
    public int mSelY1 = -1;
    public int mSelY2 = -1;

    public TextSelectionCursorController(TerminalView terminalView) {
        this.terminalView = terminalView;
        TextSelectionHandleView textSelectionHandleView = new TextSelectionHandleView(terminalView, this, 0);
        this.mStartHandle = textSelectionHandleView;
        TextSelectionHandleView textSelectionHandleView2 = new TextSelectionHandleView(terminalView, this, 2);
        this.mEndHandle = textSelectionHandleView2;
        this.mHandleHeight = Math.max(textSelectionHandleView.getHandleHeight(), textSelectionHandleView2.getHandleHeight());
    }

    public static int getValidCurX(TerminalBuffer terminalBuffer, int i, int i2) {
        int i3;
        int iWidth;
        String selectedText = terminalBuffer.getSelectedText(0, i, i2, i, true, false);
        if (!TextUtils.isEmpty(selectedText)) {
            int length = selectedText.length();
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                char cCharAt = selectedText.charAt(i4);
                if (cCharAt == 0) {
                    break;
                }
                if (!Character.isHighSurrogate(cCharAt) || (i3 = i4 + 1) >= length) {
                    i3 = i4;
                    iWidth = WcWidth.width(cCharAt);
                } else {
                    iWidth = WcWidth.width(Character.toCodePoint(cCharAt, selectedText.charAt(i3)));
                }
                int i6 = iWidth + i5;
                if (i2 > i5 && i2 < i6) {
                    return i6;
                }
                if (i6 == i5) {
                    return i5;
                }
                i5 = i6;
                i4 = i3 + 1;
            }
        }
        return i2;
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        if (z) {
            return;
        }
        this.terminalView.stopTextSelectionMode();
    }

    /* JADX INFO: renamed from: com.termux.view.TextSelectionCursorController$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 implements ActionMode.Callback {
        public AnonymousClass1() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            TextSelectionCursorController textSelectionCursorController = TextSelectionCursorController.this;
            TerminalView terminalView = textSelectionCursorController.terminalView;
            if (textSelectionCursorController.mIsSelectingText) {
                int itemId = menuItem.getItemId();
                if (itemId == 1) {
                    TerminalEmulator terminalEmulator = terminalView.mEmulator;
                    String selectedText = terminalEmulator.mScreen.getSelectedText(textSelectionCursorController.mSelX1, textSelectionCursorController.mSelY1, textSelectionCursorController.mSelX2, textSelectionCursorController.mSelY2, true, false);
                    TerminalSession terminalSession = terminalView.mTermSession;
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = ((TermuxService) terminalSession.mClient.this$0).mTerminalSessionClient;
                    if (termuxTerminalSessionActivityClient != null) {
                        termuxTerminalSessionActivityClient.onCopyTextToClipboard(terminalSession, selectedText);
                    }
                    terminalView.stopTextSelectionMode();
                    return true;
                }
                if (itemId == 2) {
                    terminalView.stopTextSelectionMode();
                    TerminalSession terminalSession2 = terminalView.mTermSession;
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient2 = ((TermuxService) terminalSession2.mClient.this$0).mTerminalSessionClient;
                    if (termuxTerminalSessionActivityClient2 != null) {
                        termuxTerminalSessionActivityClient2.onPasteTextFromClipboard(terminalSession2);
                    }
                } else if (itemId == 3) {
                    TerminalEmulator terminalEmulator2 = terminalView.mEmulator;
                    textSelectionCursorController.mStoredSelectedText = terminalEmulator2.mScreen.getSelectedText(textSelectionCursorController.mSelX1, textSelectionCursorController.mSelY1, textSelectionCursorController.mSelX2, textSelectionCursorController.mSelY2, true, false);
                    terminalView.stopTextSelectionMode();
                    terminalView.showContextMenu();
                    return true;
                }
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            ClipboardManager clipboardManager = (ClipboardManager) TextSelectionCursorController.this.terminalView.getContext().getSystemService("clipboard");
            menu.add(0, 1, 0, R.string.copy_text).setShowAsAction(5);
            menu.add(0, 2, 0, R.string.paste_text).setEnabled(clipboardManager != null && clipboardManager.hasPrimaryClip()).setShowAsAction(5);
            menu.add(0, 3, 0, R.string.text_selection_more);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
        }
    }
}
