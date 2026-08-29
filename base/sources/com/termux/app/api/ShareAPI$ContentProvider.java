package com.termux.app.api;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class ShareAPI$ContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        File file = new File(uri.getPath());
        try {
            String canonicalPath = file.getCanonicalPath();
            Log.d("ContentProvider", "Open file request received from " + getCallingPackage() + " for \"" + canonicalPath + "\" with mode \"" + str + "\"");
            return ParcelFileDescriptor.open(file, 268435456);
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Object name;
        File file = new File(uri.getPath());
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size", "_id"};
        }
        Object[] objArr = new Object[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str3 = strArr[i];
            str3.getClass();
            switch (str3) {
                case "_display_name":
                    name = file.getName();
                    break;
                case "_id":
                    name = 1;
                    break;
                case "_size":
                    name = Integer.valueOf((int) file.length());
                    break;
                default:
                    name = null;
                    break;
            }
            objArr[i] = name;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
