package com.termux.widget;

import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TermuxWidgetShortcutFile$$ExternalSyntheticLambda0 implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((TermuxWidgetShortcutFile) obj).mDisplaysDirectory ? 1 : -1;
    }
}
