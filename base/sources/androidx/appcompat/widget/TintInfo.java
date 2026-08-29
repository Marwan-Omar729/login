package androidx.appcompat.widget;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.TintInfo;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxInstaller$$ExternalSyntheticLambda6;
import com.termux.app.TermuxPreferences;
import com.termux.app.api.SAFAPI;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.app.extrakeys.SpecialButton;
import com.termux.app.extrakeys.SpecialButtonState;
import com.termux.terminal.TerminalBuffer;
import com.termux.terminal.TerminalEmulator;
import com.termux.terminal.TerminalSession;
import com.termux.view.TerminalViewClient;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TintInfo implements TerminalViewClient {
    public boolean mHasTintList;
    public boolean mHasTintMode;
    public Object mTintList;
    public Object mTintMode;

    public void changeFontSize(boolean z) {
        TermuxActivity termuxActivity = (TermuxActivity) this.mTintList;
        TermuxPreferences termuxPreferences = termuxActivity.mPreferences;
        int iMax = Math.max(termuxPreferences.minFontSize, Math.min(((z ? 1 : -1) * 2) + termuxPreferences.prefs.getInt(termuxPreferences.fontSizePrefName(), termuxPreferences.defaultFontSize), termuxPreferences.maxFontSize));
        termuxPreferences.prefs.edit().putInt(termuxPreferences.fontSizePrefName(), iMax).apply();
        termuxActivity.mTerminalView.setTextSize(iMax);
    }

    public boolean handleVirtualKeys(int i, KeyEvent keyEvent, boolean z) {
        InputDevice device = keyEvent.getDevice();
        if (((Properties) ((TermuxActivity) this.mTintList).mProperties.this$0).getProperty("volume-keys", "normal").equalsIgnoreCase("volume")) {
            return false;
        }
        if (device != null && device.getKeyboardType() == 2) {
            return false;
        }
        if (i == 25) {
            this.mHasTintMode = z;
            return true;
        }
        if (i != 24) {
            return false;
        }
        this.mHasTintList = z;
        return true;
    }

    public void onToggleSoftKeyboardRequest() {
        TermuxActivity termuxActivity = (TermuxActivity) this.mTintList;
        ((InputMethodManager) termuxActivity.getSystemService(InputMethodManager.class)).toggleSoftInput(0, 0);
        termuxActivity.mTerminalView.requestFocus();
    }

    public boolean readExtraKeysSpecialButton(SpecialButton specialButton) {
        Boolean bool;
        ExtraKeysView extraKeysView = ((TermuxActivity) this.mTintList).mExtraKeysView;
        if (extraKeysView == null) {
            return false;
        }
        SpecialButtonState specialButtonState = (SpecialButtonState) extraKeysView.mSpecialButtons.get(specialButton);
        if (specialButtonState == null) {
            bool = null;
        } else if (specialButtonState.isCreated && specialButtonState.isActive) {
            if (!specialButtonState.isLocked) {
                specialButtonState.setIsActive(false);
            }
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        Log.e("TermuxTerminalViewClient", "Failed to read an unregistered " + specialButton + " special button value from extra keys.");
        return false;
    }

    public void showUrlSelection() {
        TerminalEmulator terminalEmulator;
        TerminalBuffer terminalBuffer;
        int i;
        TermuxActivity termuxActivity = (TermuxActivity) this.mTintList;
        TerminalSession currentSession = termuxActivity.getCurrentSession();
        if (currentSession == null || (terminalEmulator = currentSession.mEmulator) == null || (terminalBuffer = terminalEmulator.mScreen) == null) {
            return;
        }
        String strTrim = terminalBuffer.getSelectedText(0, -terminalBuffer.mActiveTranscriptRows, terminalBuffer.mColumns, terminalBuffer.mScreenRows, true, true).trim().trim();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Pattern patternCompile = SAFAPI.URL_MATCH_REGEX;
        if (patternCompile == null) {
            patternCompile = Pattern.compile("((?:dav|dict|dns|file|finger|ftp(?:s?)|git|gemini|gopher|http(?:s?)|imap(?:s?)|irc(?:[6s]?)|ip[fn]s|ldap(?:s?)|pop3(?:s?)|redis(?:s?)|rsync|rtsp(?:[su]?)|sftp|smb(?:s?)|smtp(?:s?)|svn(?:(?:\\+ssh)?)|tcp|telnet|tftp|udp|vnc|ws(?:s?))://)((?:\\S+(?::\\S*)?@)?(?:(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)|(?:(?:[a-z\\u00a1-\\uffff0-9]-*)*[a-z\\u00a1-\\uffff0-9]+)(?:(?:\\.(?:[a-z\\u00a1-\\uffff0-9]-*)*[a-z\\u00a1-\\uffff0-9]+)*(?:\\.(?:[a-z\\u00a1-\\uffff0-9]-*){1,}[a-z\\u00a1-\\uffff0-9]{1,}))?|/(?:(?:[a-z\\u00a1-\\uffff0-9]-*)*[a-z\\u00a1-\\uffff0-9]+))(?::\\d{1,5})?(?:/[a-zA-Z0-9:@%\\-._~!$&()*+,;=?/]*)?(?:#[a-zA-Z0-9:@%\\-._~!$&()*+,;=?/]*)?)", 42);
            SAFAPI.URL_MATCH_REGEX = patternCompile;
        }
        Matcher matcher = patternCompile.matcher(strTrim);
        while (true) {
            i = 1;
            if (!matcher.find()) {
                break;
            } else {
                linkedHashSet.add(strTrim.substring(matcher.start(1), matcher.end()));
            }
        }
        if (linkedHashSet.isEmpty()) {
            new AlertDialog.Builder(termuxActivity).setMessage(R.string.title_select_url_none_found).show();
            return;
        }
        final CharSequence[] charSequenceArr = (CharSequence[]) linkedHashSet.toArray(new CharSequence[0]);
        Collections.reverse(Arrays.asList(charSequenceArr));
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(termuxActivity).setItems(charSequenceArr, new TermuxInstaller$$ExternalSyntheticLambda6(this, i, charSequenceArr)).setTitle(R.string.title_select_url_dialog).create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.termux.app.TermuxTerminalViewClient$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                final AlertDialog alertDialog = alertDialogCreate;
                ListView listView = alertDialog.getListView();
                final TintInfo tintInfo = this.f$0;
                final CharSequence[] charSequenceArr2 = charSequenceArr;
                listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.termux.app.TermuxTerminalViewClient$$ExternalSyntheticLambda2
                    @Override // android.widget.AdapterView.OnItemLongClickListener
                    public final boolean onItemLongClick(AdapterView adapterView, View view, int i2, long j) {
                        alertDialog.dismiss();
                        String str = (String) charSequenceArr2[i2];
                        TermuxActivity termuxActivity2 = (TermuxActivity) tintInfo.mTintList;
                        if (str.isEmpty()) {
                            return true;
                        }
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                        try {
                            termuxActivity2.startActivity(intent);
                            return true;
                        } catch (ActivityNotFoundException unused) {
                            SAFAPI.openSystemAppChooser(termuxActivity2, intent, termuxActivity2.getString(R.string.title_open_url_with));
                            return true;
                        } catch (Exception e) {
                            Log.e("termux", "Failed to open url \"" + str + "\"", e);
                            return true;
                        }
                    }
                });
            }
        });
        alertDialogCreate.show();
    }
}
