package com.termux.app;

import java.io.File;
import java.nio.file.Path;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxDocumentsProvider$$ExternalSyntheticLambda1 implements ToLongFunction {
    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        File file = TermuxDocumentsProvider.BASE_DIR;
        return ((Path) obj).toFile().lastModified();
    }
}
