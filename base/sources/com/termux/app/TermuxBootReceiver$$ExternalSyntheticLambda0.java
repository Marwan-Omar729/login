package com.termux.app;

import com.termux.app.extrakeys.SpecialButton;
import com.termux.app.extrakeys.SpecialButtonState;
import java.io.File;
import java.nio.file.Path;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxBootReceiver$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TermuxBootReceiver$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((File) obj).getName();
            case 1:
                File file = TermuxDocumentsProvider.BASE_DIR;
                return ((Path) obj).toAbsolutePath().toString();
            case 2:
                return ((Path) obj).toFile();
            case 3:
                return new String((String) obj);
            case 4:
                return (SpecialButton) ((Map.Entry) obj).getKey();
            case 5:
                return (SpecialButtonState) ((Map.Entry) obj).getValue();
            default:
                return ((SpecialButton) obj).key;
        }
    }
}
