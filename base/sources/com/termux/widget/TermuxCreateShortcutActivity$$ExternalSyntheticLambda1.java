package com.termux.widget;

import com.termux.widget.TermuxWidgetService;
import java.io.File;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxCreateShortcutActivity$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TermuxCreateShortcutActivity$$ExternalSyntheticLambda1(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((TermuxCreateShortcutActivity) obj2).mAllFiles.add(new TermuxWidgetShortcutFile(new File((String) obj)));
                break;
            default:
                ((TermuxWidgetService.ListRemoteViewsFactory) obj2).shortcutFiles.add(new TermuxWidgetShortcutFile(new File((String) obj)));
                break;
        }
    }
}
