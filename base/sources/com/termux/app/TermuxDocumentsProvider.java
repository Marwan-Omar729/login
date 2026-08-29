package com.termux.app;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Point;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.DocumentsProvider;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.termux.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class TermuxDocumentsProvider extends DocumentsProvider {
    public static final File BASE_DIR = new File("/data/data/com.termux/files/home");
    public static final String[] DEFAULT_ROOT_PROJECTION = {"root_id", "mime_types", "flags", "icon", "title", "summary", "document_id", "available_bytes"};
    public static final String[] DEFAULT_DOCUMENT_PROJECTION = {"document_id", "mime_type", "_display_name", "last_modified", "flags", "_size"};

    public static List findAllPathsIn(File file) throws FileNotFoundException {
        try {
            Stream<Path> streamWalk = Files.walk(file.toPath(), new FileVisitOption[0]);
            try {
                List list = (List) streamWalk.map(new TermuxBootReceiver$$ExternalSyntheticLambda0(1)).collect(Collectors.toList());
                streamWalk.close();
                return list;
            } finally {
            }
        } catch (IOException e) {
            throw handleIOExceptionFromFilesWalk(e, file);
        }
    }

    public static File getFileForDocId(String str) throws FileNotFoundException {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        throw new FileNotFoundException(file.getAbsolutePath() + " not found");
    }

    public static String getMimeType(File file) {
        if (file.isDirectory()) {
            return "vnd.android.document/directory";
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(iLastIndexOf + 1).toLowerCase(Locale.ROOT));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    public static FileNotFoundException handleIOExceptionFromFilesWalk(IOException iOException, File file) {
        String str = "Error walking: " + file.getAbsolutePath();
        Log.e("termux", str, iOException);
        return new FileNotFoundException(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void includeFile(android.database.MatrixCursor r5, java.lang.String r6, java.io.File r7) throws java.io.FileNotFoundException {
        /*
            if (r6 != 0) goto L7
            java.lang.String r6 = r7.getAbsolutePath()
            goto Lb
        L7:
            java.io.File r7 = getFileForDocId(r6)
        Lb:
            boolean r0 = r7.isDirectory()
            if (r0 == 0) goto L1a
            boolean r0 = r7.canWrite()
            if (r0 == 0) goto L22
            r0 = 8
            goto L23
        L1a:
            boolean r0 = r7.canWrite()
            if (r0 == 0) goto L22
            r0 = 2
            goto L23
        L22:
            r0 = 0
        L23:
            java.io.File r1 = r7.getParentFile()
            if (r1 == 0) goto L31
            boolean r1 = r1.canWrite()
            if (r1 == 0) goto L31
            r0 = r0 | 324(0x144, float:4.54E-43)
        L31:
            java.lang.String r1 = r7.getName()
            java.lang.String r2 = getMimeType(r7)
            java.lang.String r3 = "image/"
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L43
            r0 = r0 | 1
        L43:
            android.database.MatrixCursor$RowBuilder r5 = r5.newRow()
            java.lang.String r3 = "document_id"
            r5.add(r3, r6)
            java.lang.String r6 = "_display_name"
            r5.add(r6, r1)
            long r3 = r7.length()
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            java.lang.String r1 = "_size"
            r5.add(r1, r6)
            java.lang.String r6 = "mime_type"
            r5.add(r6, r2)
            long r6 = r7.lastModified()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "last_modified"
            r5.add(r7, r6)
            java.lang.String r6 = "flags"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r5.add(r6, r7)
            r6 = 2131558401(0x7f0d0001, float:1.8742117E38)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r7 = "icon"
            r5.add(r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.TermuxDocumentsProvider.includeFile(android.database.MatrixCursor, java.lang.String, java.io.File):void");
    }

    @Override // android.provider.DocumentsProvider
    public final String createDocument(String str, String str2, String str3) throws FileNotFoundException {
        File file = new File(str, str3);
        int i = 2;
        while (file.exists()) {
            file = new File(str, str3 + " (" + i + ")");
            i++;
        }
        try {
            if ("vnd.android.document/directory".equals(str2) ? file.mkdir() : file.createNewFile()) {
                notifyFileChange();
                return file.getPath();
            }
            throw new FileNotFoundException("Failed to create document with id " + file.getPath());
        } catch (IOException unused) {
            throw new FileNotFoundException("Failed to create document with id " + file.getPath());
        }
    }

    @Override // android.provider.DocumentsProvider
    public final void deleteDocument(String str) throws FileNotFoundException {
        File fileForDocId = getFileForDocId(str);
        try {
            Stream<Path> streamWalk = Files.walk(fileForDocId.toPath(), new FileVisitOption[0]);
            try {
                for (File file : streamWalk.sorted(Comparator.reverseOrder()).map(new TermuxBootReceiver$$ExternalSyntheticLambda0(2))) {
                    if (!file.delete()) {
                        throw new FileNotFoundException("Cannot delete: " + file.getAbsolutePath());
                    }
                    revokeDocumentPermission(file.getAbsolutePath());
                }
                notifyFileChange();
                streamWalk.close();
            } finally {
            }
        } catch (IOException e) {
            throw handleIOExceptionFromFilesWalk(e, fileForDocId);
        }
    }

    @Override // android.provider.DocumentsProvider
    public final String getDocumentType(String str) {
        return getMimeType(getFileForDocId(str));
    }

    @Override // android.provider.DocumentsProvider
    public final boolean isChildDocument(String str, String str2) {
        return str2.startsWith(str);
    }

    @Override // android.provider.DocumentsProvider
    public final String moveDocument(String str, String str2, String str3) throws FileNotFoundException {
        File fileForDocId = getFileForDocId(str);
        File file = new File(getFileForDocId(str3), fileForDocId.getName());
        if (file.exists()) {
            throw new FileNotFoundException("File already exists: " + file);
        }
        List listFindAllPathsIn = findAllPathsIn(fileForDocId);
        if (fileForDocId.renameTo(file)) {
            revokeDocumentsPermission(listFindAllPathsIn);
            return file.getAbsolutePath();
        }
        throw new FileNotFoundException("Cannot rename " + fileForDocId.getAbsolutePath() + " to " + file.getAbsolutePath());
    }

    public final void notifyFileChange() {
        Uri uriBuildChildDocumentsUri = DocumentsContract.buildChildDocumentsUri("com.termux.files", BASE_DIR.getAbsolutePath());
        Context context = getContext();
        if (context != null) {
            context.getContentResolver().notifyChange(uriBuildChildDocumentsUri, null);
        }
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.provider.DocumentsProvider
    public final ParcelFileDescriptor openDocument(String str, String str2, CancellationSignal cancellationSignal) {
        return ParcelFileDescriptor.open(getFileForDocId(str), ParcelFileDescriptor.parseMode(str2));
    }

    @Override // android.provider.DocumentsProvider
    public final AssetFileDescriptor openDocumentThumbnail(String str, Point point, CancellationSignal cancellationSignal) throws FileNotFoundException {
        File fileForDocId = getFileForDocId(str);
        return new AssetFileDescriptor(ParcelFileDescriptor.open(fileForDocId, 268435456), 0L, fileForDocId.length());
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryChildDocuments(String str, String[] strArr, String str2) throws FileNotFoundException {
        if (strArr == null) {
            strArr = DEFAULT_DOCUMENT_PROJECTION;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        setNotificationUri(matrixCursor);
        File[] fileArrListFiles = getFileForDocId(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                includeFile(matrixCursor, null, file);
            }
        }
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryDocument(String str, String[] strArr) throws FileNotFoundException {
        if (strArr == null) {
            strArr = DEFAULT_DOCUMENT_PROJECTION;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        setNotificationUri(matrixCursor);
        includeFile(matrixCursor, str, null);
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryRecentDocuments(String str, String[] strArr) throws FileNotFoundException {
        File fileForDocId = getFileForDocId(str);
        try {
            Stream<Path> streamWalk = Files.walk(fileForDocId.toPath(), new FileVisitOption[0]);
            try {
                Iterator<Path> it = streamWalk.filter(new TermuxDocumentsProvider$$ExternalSyntheticLambda0()).sorted(Comparator.comparingLong(new TermuxDocumentsProvider$$ExternalSyntheticLambda1()).reversed()).limit(64L).iterator();
                if (strArr == null) {
                    strArr = DEFAULT_DOCUMENT_PROJECTION;
                }
                MatrixCursor matrixCursor = new MatrixCursor(strArr);
                setNotificationUri(matrixCursor);
                while (it.hasNext()) {
                    includeFile(matrixCursor, null, it.next().toFile());
                }
                streamWalk.close();
                return matrixCursor;
            } finally {
            }
        } catch (IOException e) {
            throw handleIOExceptionFromFilesWalk(e, fileForDocId);
        }
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryRoots(String[] strArr) {
        if (strArr == null) {
            strArr = DEFAULT_ROOT_PROJECTION;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        String string = getContext().getString(R.string.application_name);
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        File file = BASE_DIR;
        rowBuilderNewRow.add("root_id", file.getAbsolutePath());
        rowBuilderNewRow.add("icon", Integer.valueOf(R.mipmap.ic_launcher));
        rowBuilderNewRow.add("title", string);
        rowBuilderNewRow.add("flags", 29);
        rowBuilderNewRow.add("document_id", file.getAbsolutePath());
        rowBuilderNewRow.add("summary", null);
        rowBuilderNewRow.add("mime_types", "*/*");
        rowBuilderNewRow.add("available_bytes", Long.valueOf(file.getFreeSpace()));
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor querySearchDocuments(String str, String str2, String[] strArr) throws FileNotFoundException {
        boolean zStartsWith;
        if (strArr == null) {
            strArr = DEFAULT_DOCUMENT_PROJECTION;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        setNotificationUri(matrixCursor);
        File fileForDocId = getFileForDocId(str);
        LinkedList linkedList = new LinkedList();
        linkedList.add(fileForDocId);
        while (!linkedList.isEmpty() && matrixCursor.getCount() < 50) {
            File file = (File) linkedList.removeFirst();
            try {
                zStartsWith = file.getCanonicalPath().startsWith("/data/data/com.termux/files/home");
            } catch (IOException unused) {
                zStartsWith = true;
            }
            if (zStartsWith) {
                if (file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        Collections.addAll(linkedList, fileArrListFiles);
                    }
                } else if (file.getName().toLowerCase(Locale.ROOT).contains(str2)) {
                    includeFile(matrixCursor, null, file);
                }
            }
        }
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final String renameDocument(String str, String str2) throws FileNotFoundException {
        File fileForDocId = getFileForDocId(str);
        File file = new File(fileForDocId.getParent(), str2);
        if (file.exists()) {
            throw new FileNotFoundException("File already exists: " + str2);
        }
        List listFindAllPathsIn = findAllPathsIn(fileForDocId);
        if (fileForDocId.renameTo(file)) {
            revokeDocumentsPermission(listFindAllPathsIn);
            return file.getAbsolutePath();
        }
        throw new FileNotFoundException("Unable to rename " + str);
    }

    public final void revokeDocumentsPermission(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Log.e("termux", "Revoking: " + str);
            revokeDocumentPermission(str);
        }
        notifyFileChange();
    }

    public final void setNotificationUri(MatrixCursor matrixCursor) {
        Context context = getContext();
        if (context != null) {
            matrixCursor.setNotificationUri(context.getContentResolver(), DocumentsContract.buildChildDocumentsUri("com.termux.files", BASE_DIR.getAbsolutePath()));
        }
    }
}
