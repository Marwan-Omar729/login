package com.termux.app.extrakeys;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class SpecialButton {
    public final String key;
    public static final HashMap map = new HashMap();
    public static final SpecialButton CTRL = new SpecialButton("CTRL");
    public static final SpecialButton ALT = new SpecialButton("ALT");
    public static final SpecialButton SHIFT = new SpecialButton("SHIFT");
    public static final SpecialButton FN = new SpecialButton("FN");

    public SpecialButton(String str) {
        this.key = str;
        map.put(str, this);
    }

    public final String toString() {
        return this.key;
    }
}
