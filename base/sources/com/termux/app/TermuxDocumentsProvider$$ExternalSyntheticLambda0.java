package com.termux.app;

import java.io.File;
import java.nio.file.Path;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxDocumentsProvider$$ExternalSyntheticLambda0 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        File file = TermuxDocumentsProvider.BASE_DIR;
        return ((Path) obj).toFile().isFile();
    }
}
