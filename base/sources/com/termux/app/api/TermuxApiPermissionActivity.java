package com.termux.app.api;

import android.app.Activity;
import android.content.Intent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxApiPermissionActivity extends Activity {
    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("com.termux.permission_extra");
        if (stringArrayListExtra != null) {
            requestPermissions((String[]) stringArrayListExtra.toArray(new String[0]), 0);
        }
        finish();
    }
}
