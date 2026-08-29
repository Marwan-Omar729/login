package com.termux.app.api;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.FileUtils;
import android.util.Log;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class StorageGetAPI$StorageActivity extends Activity {
    public String outputFile;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Log.v("StorageActivity", "onActivityResult: requestCode: " + i + ", resultCode: " + i2 + ", data: " + intent);
        if (i2 == -1) {
            Uri data = intent.getData();
            if (data == null) {
                Log.e("StorageActivity", "No result data uri");
            } else {
                try {
                    InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(data);
                    try {
                        if (inputStreamOpenInputStream == null) {
                            Log.e("StorageActivity", "Unable to open content uri: " + data);
                        } else {
                            FileOutputStream fileOutputStream = new FileOutputStream(this.outputFile);
                            try {
                                FileUtils.copy(inputStreamOpenInputStream, fileOutputStream);
                                fileOutputStream.close();
                            } finally {
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    } finally {
                    }
                } catch (IOException e) {
                    Log.e("StorageActivity", "Error copying " + data + " to " + this.outputFile, e);
                }
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.outputFile = getIntent().getStringExtra("com.termux.storage.file");
        startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("*/*"), 42);
    }
}
