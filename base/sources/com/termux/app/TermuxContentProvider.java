package com.termux.app;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxContentProvider extends ContentProvider {
    public static void addFileRow(MatrixCursor matrixCursor, File file, String[] strArr) {
        Object name;
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    addFileRow(matrixCursor, file2, strArr);
                }
                return;
            }
            return;
        }
        Object[] objArr = new Object[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            str.getClass();
            switch (str) {
                case "_display_name":
                    name = file.getName();
                    break;
                case "_id":
                    name = 1;
                    break;
                case "_size":
                    name = Integer.valueOf((int) file.length());
                    break;
                case "termux_path":
                    name = file.getAbsolutePath();
                    break;
                default:
                    name = null;
                    break;
            }
            objArr[i] = name;
        }
        matrixCursor.addRow(objArr);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        int iLastIndexOf;
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null || (iLastIndexOf = lastPathSegment.lastIndexOf(46) + 1) <= 0) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(lastPathSegment.substring(iLastIndexOf).toLowerCase(Locale.ROOT));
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
            String canonicalPath2 = Environment.getExternalStorageDirectory().getCanonicalPath();
            if (!canonicalPath.startsWith("/data/data/com.termux/files") && !canonicalPath.startsWith(canonicalPath2)) {
                throw new IllegalArgumentException("Invalid path: ".concat(canonicalPath));
            }
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.parseMode(str));
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        File file = new File(uri.getPath());
        if (strArr == null) {
            strArr = new String[]{"_id", "_display_name", "_size", "termux_path"};
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        if (file.exists()) {
            addFileRow(matrixCursor, file, strArr);
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
