package com.termux.app;

import android.text.style.StyleSpan;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import com.termux.terminal.TerminalSession;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxSessionsListViewController extends ArrayAdapter implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    public final StyleSpan boldSpan;
    public final StyleSpan italicSpan;
    public final TermuxActivity mActivity;

    public TermuxSessionsListViewController(TermuxActivity termuxActivity, ArrayList arrayList) {
        super(termuxActivity.getApplicationContext(), R.layout.item_terminal_sessions_list, arrayList);
        this.boldSpan = new StyleSpan(1);
        this.italicSpan = new StyleSpan(2);
        this.mActivity = termuxActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.TermuxSessionsListViewController.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        TerminalSession terminalSession = (TerminalSession) getItem(i);
        TermuxActivity termuxActivity = this.mActivity;
        termuxActivity.mTermuxTerminalSessionActivityClient.setCurrentSession(terminalSession);
        termuxActivity.getDrawer().closeDrawers(false);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        TerminalSession terminalSession = (TerminalSession) getItem(i);
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.mActivity.mTermuxTerminalSessionActivityClient;
        if (terminalSession == null) {
            termuxTerminalSessionActivityClient.getClass();
            return true;
        }
        SAFAPI.textInput((TermuxActivity) termuxTerminalSessionActivityClient.mActivity, R.string.title_rename_session, R.string.hint_session_name, terminalSession.mSessionName, R.string.action_rename_session_confirm, new TermuxFileReceiverActivity$$ExternalSyntheticLambda0(termuxTerminalSessionActivityClient, 2, terminalSession), -1, null, -1, null, null);
        return true;
    }
}
