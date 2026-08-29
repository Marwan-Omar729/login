package com.termux.app.extrakeys;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.TintInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxService;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.extrakeys.ExtraKeysConstants;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.terminal.TerminalEmulator;
import com.termux.view.TerminalView;
import java.util.Properties;
import java.util.function.IntConsumer;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxTerminalExtraKeys {
    public static final ExtraKeysView.AnonymousClass1 PRIMARY_KEY_CODES_FOR_STRINGS;
    public final TermuxActivity mActivity;
    public TermuxService.AnonymousClass1 mExtraKeysInfo;
    public final TermuxTerminalSessionActivityClient mTermuxTerminalSessionActivityClient;
    public final TintInfo mTermuxTerminalViewClient;

    static {
        ExtraKeysView.AnonymousClass1 anonymousClass1 = new ExtraKeysView.AnonymousClass1();
        anonymousClass1.put("SPACE", 62);
        anonymousClass1.put("ESC", 111);
        anonymousClass1.put("TAB", 61);
        anonymousClass1.put("HOME", 122);
        anonymousClass1.put("END", 123);
        anonymousClass1.put("PGUP", 92);
        anonymousClass1.put("PGDN", 93);
        anonymousClass1.put("INS", 124);
        anonymousClass1.put("DEL", 112);
        anonymousClass1.put("BKSP", 67);
        anonymousClass1.put("UP", 19);
        anonymousClass1.put("LEFT", 21);
        anonymousClass1.put("RIGHT", 22);
        anonymousClass1.put("DOWN", 20);
        anonymousClass1.put("ENTER", 66);
        anonymousClass1.put("F1", 131);
        anonymousClass1.put("F2", 132);
        anonymousClass1.put("F3", 133);
        anonymousClass1.put("F4", 134);
        anonymousClass1.put("F5", 135);
        anonymousClass1.put("F6", 136);
        anonymousClass1.put("F7", 137);
        anonymousClass1.put("F8", 138);
        anonymousClass1.put("F9", 139);
        anonymousClass1.put("F10", 140);
        anonymousClass1.put("F11", 141);
        anonymousClass1.put("F12", 142);
        PRIMARY_KEY_CODES_FOR_STRINGS = anonymousClass1;
    }

    public TermuxTerminalExtraKeys(TermuxActivity termuxActivity, TintInfo tintInfo, TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
        this.mActivity = termuxActivity;
        this.mTermuxTerminalViewClient = tintInfo;
        this.mTermuxTerminalSessionActivityClient = termuxTerminalSessionActivityClient;
        loadExtraKeysFromProperties();
    }

    public final void loadExtraKeysFromProperties() {
        Object anonymousClass1;
        TermuxActivity termuxActivity = this.mActivity;
        TermuxService.AnonymousClass1 anonymousClass12 = termuxActivity.mProperties;
        try {
            String property = ((Properties) anonymousClass12.this$0).getProperty("extra-keys", "[['ESC','/',{key: '-', popup: '|'},'HOME','UP','END','PGUP'], ['TAB','CTRL','ALT','LEFT','DOWN','RIGHT','PGDN']]");
            String property2 = ((Properties) anonymousClass12.this$0).getProperty("extra-keys-style", "default");
            property2.getClass();
            switch (property2) {
                case "arrows-all":
                    anonymousClass1 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.LOTS_OF_ARROWS_CHAR_DISPLAY;
                    break;
                case "arrows-only":
                    anonymousClass1 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.ARROWS_ONLY_CHAR_DISPLAY;
                    break;
                case "all":
                    anonymousClass1 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.FULL_ISO_CHAR_DISPLAY;
                    break;
                case "none":
                    anonymousClass1 = new ExtraKeysView.AnonymousClass1();
                    break;
                default:
                    anonymousClass1 = ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.DEFAULT_CHAR_DISPLAY;
                    break;
            }
            if (ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.DEFAULT_CHAR_DISPLAY.equals(anonymousClass1) && !"default".equals(property2)) {
                termuxActivity.showTransientMessage("The style \"" + property2 + "\" is invalid. Using default style instead.", true);
                property2 = "default";
            }
            this.mExtraKeysInfo = new TermuxService.AnonymousClass1(property, property2, ExtraKeysConstants.CONTROL_CHARS_ALIASES);
        } catch (JSONException e) {
            Log.e("termux", "Cannot load extra keys JSON", e);
            termuxActivity.showTransientMessage("Could not load and set the extra keys property from the properties file: " + e, true);
            try {
                this.mExtraKeysInfo = new TermuxService.AnonymousClass1("[['ESC','/',{key: '-', popup: '|'},'HOME','UP','END','PGUP'], ['TAB','CTRL','ALT','LEFT','DOWN','RIGHT','PGDN']]", "default", ExtraKeysConstants.CONTROL_CHARS_ALIASES);
            } catch (JSONException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final void onTerminalExtraKeyButtonClick(String str, final boolean z, final boolean z2, boolean z3, boolean z4) {
        TerminalEmulator terminalEmulator;
        boolean zEquals = "KEYBOARD".equals(str);
        TintInfo tintInfo = this.mTermuxTerminalViewClient;
        if (zEquals) {
            if (tintInfo != null) {
                tintInfo.onToggleSoftKeyboardRequest();
                return;
            }
            return;
        }
        if ("DRAWER".equals(str)) {
            DrawerLayout drawer = ((TermuxActivity) tintInfo.mTintList).getDrawer();
            View viewFindDrawerWithGravity = drawer.findDrawerWithGravity(3);
            if (!(viewFindDrawerWithGravity != null ? DrawerLayout.isDrawerOpen(viewFindDrawerWithGravity) : false)) {
                drawer.openDrawer$1();
                return;
            }
            View viewFindDrawerWithGravity2 = drawer.findDrawerWithGravity(3);
            if (viewFindDrawerWithGravity2 != null) {
                drawer.closeDrawer(viewFindDrawerWithGravity2);
                return;
            }
            throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.gravityToString(3));
        }
        if ("PASTE".equals(str)) {
            TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.mTermuxTerminalSessionActivityClient;
            if (termuxTerminalSessionActivityClient != null) {
                termuxTerminalSessionActivityClient.onPasteTextFromClipboard(null);
                return;
            }
            return;
        }
        if ("SCROLL".equals(str)) {
            TerminalView terminalView = ((TermuxActivity) tintInfo.mTintList).mTerminalView;
            if (terminalView == null || (terminalEmulator = terminalView.mEmulator) == null) {
                return;
            }
            terminalEmulator.mAutoScrollDisabled = !terminalEmulator.mAutoScrollDisabled;
            return;
        }
        ExtraKeysView.AnonymousClass1 anonymousClass1 = PRIMARY_KEY_CODES_FOR_STRINGS;
        if (!anonymousClass1.containsKey(str)) {
            str.codePoints().forEach(new IntConsumer() { // from class: com.termux.app.extrakeys.TermuxTerminalExtraKeys$$ExternalSyntheticLambda0
                @Override // java.util.function.IntConsumer
                public final void accept(int i) {
                    this.f$0.mActivity.mTerminalView.inputCodePoint(-1, i, z, z2);
                }
            });
            return;
        }
        Integer num = (Integer) anonymousClass1.get(str);
        if (num == null) {
            return;
        }
        int i = z ? 12288 : 0;
        if (z2) {
            i |= 18;
        }
        if (z3) {
            i |= 65;
        }
        if (z4) {
            i |= 8;
        }
        this.mActivity.mTerminalView.onKeyDown(num.intValue(), new KeyEvent(0L, 0L, 1, num.intValue(), 0, i));
    }
}
