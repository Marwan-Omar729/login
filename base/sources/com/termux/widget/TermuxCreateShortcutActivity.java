package com.termux.widget;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.core.provider.FontProvider$$ExternalSyntheticLambda0;
import com.termux.R;
import com.termux.app.api.SAFAPI;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxCreateShortcutActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ArrayList mAllFiles = new ArrayList();
    public ListView mListView;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.shortcuts_listview);
        ListView listView = (ListView) findViewById(R.id.list);
        this.mListView = listView;
        listView.setOnApplyWindowInsetsListener(new TermuxCreateShortcutActivity$$ExternalSyntheticLambda0());
        SAFAPI.listPaths(new TermuxCreateShortcutActivity$$ExternalSyntheticLambda1(0, this));
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        Comparator comparatorThenComparing = Comparator.comparingInt(new TermuxWidgetShortcutFile$$ExternalSyntheticLambda0()).thenComparing(new FontProvider$$ExternalSyntheticLambda0(1));
        ArrayList arrayList = this.mAllFiles;
        arrayList.sort(comparatorThenComparing);
        int i = 0;
        if (arrayList.isEmpty()) {
            new AlertDialog.Builder(this).setMessage(R.string.msg_no_shortcut_scripts).setOnDismissListener(new TermuxCreateShortcutActivity$$ExternalSyntheticLambda3(i, this)).show();
        } else {
            int size = arrayList.size();
            String[] strArr = new String[size];
            while (i < size) {
                strArr[i] = ((TermuxWidgetShortcutFile) arrayList.get(i)).mLabel;
                i++;
            }
            this.mListView.setAdapter((ListAdapter) new ArrayAdapter(this, android.R.layout.simple_list_item_1, android.R.id.text1, strArr));
        }
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.termux.widget.TermuxCreateShortcutActivity$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                TermuxCreateShortcutActivity termuxCreateShortcutActivity = this.f$0;
                TermuxWidgetShortcutFile termuxWidgetShortcutFile = (TermuxWidgetShortcutFile) termuxCreateShortcutActivity.mAllFiles.get(i2);
                ShortcutManager shortcutManager = (ShortcutManager) termuxCreateShortcutActivity.getSystemService(ShortcutManager.class);
                if (shortcutManager.isRequestPinShortcutSupported()) {
                    termuxWidgetShortcutFile.getClass();
                    shortcutManager.requestPinShortcut(new ShortcutInfo.Builder(termuxCreateShortcutActivity, termuxWidgetShortcutFile.mPath).setIntent(termuxWidgetShortcutFile.getExecutionIntent(true)).setShortLabel(termuxWidgetShortcutFile.mLabel).setIcon(Icon.createWithResource(termuxCreateShortcutActivity, R.drawable.ic_shortcut_icon)).build(), null);
                } else {
                    Log.w("termux", "Pinned shortcuts not supported");
                    Toast.makeText(termuxCreateShortcutActivity, R.string.msg_pinned_shortcuts_not_supported, 0).show();
                }
                termuxCreateShortcutActivity.finish();
            }
        });
    }
}
