package com.termux.app.extrakeys;

import com.termux.app.extrakeys.ExtraKeysView;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ExtraKeysConstants {
    public static final AnonymousClass2 CONTROL_CHARS_ALIASES;

    /* JADX INFO: renamed from: com.termux.app.extrakeys.ExtraKeysConstants$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass2 extends ExtraKeysView.AnonymousClass1 {
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public abstract class EXTRA_KEY_DISPLAY_MAPS {
        public static final AnonymousClass2 ARROWS_ONLY_CHAR_DISPLAY;
        public static final AnonymousClass2 DEFAULT_CHAR_DISPLAY;
        public static final AnonymousClass2 FULL_ISO_CHAR_DISPLAY;
        public static final AnonymousClass2 LOTS_OF_ARROWS_CHAR_DISPLAY;

        static {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.put("LEFT", "←");
            anonymousClass2.put("RIGHT", "→");
            anonymousClass2.put("UP", "↑");
            anonymousClass2.put("DOWN", "↓");
            AnonymousClass2 anonymousClass22 = new AnonymousClass2();
            anonymousClass22.put("ENTER", "↲");
            anonymousClass22.put("BKSP", "⌫");
            anonymousClass22.put("DEL", "⌦");
            anonymousClass22.put("DRAWER", "☰");
            anonymousClass22.put("KEYBOARD", "⌨");
            anonymousClass22.put("PASTE", "⎘");
            anonymousClass22.put("SCROLL", "⇳");
            AnonymousClass2 anonymousClass23 = new AnonymousClass2();
            anonymousClass23.put("HOME", "⇱");
            anonymousClass23.put("END", "⇲");
            anonymousClass23.put("PGUP", "⇑");
            anonymousClass23.put("PGDN", "⇓");
            AnonymousClass2 anonymousClass24 = new AnonymousClass2();
            anonymousClass24.put("LEFT", "◀");
            anonymousClass24.put("RIGHT", "▶");
            anonymousClass24.put("UP", "▲");
            anonymousClass24.put("DOWN", "▼");
            AnonymousClass2 anonymousClass25 = new AnonymousClass2();
            anonymousClass25.put("CTRL", "⎈");
            anonymousClass25.put("ALT", "⎇");
            anonymousClass25.put("ESC", "⎋");
            AnonymousClass2 anonymousClass26 = new AnonymousClass2();
            anonymousClass26.put("-", "―");
            AnonymousClass2 anonymousClass27 = new AnonymousClass2();
            anonymousClass27.putAll(anonymousClass2);
            anonymousClass27.putAll(anonymousClass22);
            anonymousClass27.putAll(anonymousClass23);
            anonymousClass27.putAll(anonymousClass26);
            anonymousClass27.putAll(anonymousClass25);
            FULL_ISO_CHAR_DISPLAY = anonymousClass27;
            AnonymousClass2 anonymousClass28 = new AnonymousClass2();
            anonymousClass28.putAll(anonymousClass2);
            anonymousClass28.putAll(anonymousClass26);
            ARROWS_ONLY_CHAR_DISPLAY = anonymousClass28;
            AnonymousClass2 anonymousClass29 = new AnonymousClass2();
            anonymousClass29.putAll(anonymousClass2);
            anonymousClass29.putAll(anonymousClass22);
            anonymousClass29.putAll(anonymousClass23);
            anonymousClass29.putAll(anonymousClass26);
            LOTS_OF_ARROWS_CHAR_DISPLAY = anonymousClass29;
            AnonymousClass2 anonymousClass210 = new AnonymousClass2();
            anonymousClass210.putAll(anonymousClass2);
            anonymousClass210.putAll(anonymousClass22);
            anonymousClass210.putAll(anonymousClass26);
            DEFAULT_CHAR_DISPLAY = anonymousClass210;
        }
    }

    static {
        ExtraKeysView.AnonymousClass1 anonymousClass1 = new ExtraKeysView.AnonymousClass1();
        anonymousClass1.put("SPACE", 62);
        anonymousClass1.put("ESC", 111);
        anonymousClass1.put("TAB", 61);
        anonymousClass1.put("HOME", 122);
        anonymousClass1.put("END", 123);
        anonymousClass1.put("PGUP", 92);
        anonymousClass1.put("PGDN", 93);
        anonymousClass1.put("INS", 124);
        anonymousClass1.put("DEL", 112);
        anonymousClass1.put("BKSP", 67);
        anonymousClass1.put("UP", 19);
        anonymousClass1.put("LEFT", 21);
        anonymousClass1.put("RIGHT", 22);
        anonymousClass1.put("DOWN", 20);
        anonymousClass1.put("ENTER", 66);
        anonymousClass1.put("F1", 131);
        anonymousClass1.put("F2", 132);
        anonymousClass1.put("F3", 133);
        anonymousClass1.put("F4", 134);
        anonymousClass1.put("F5", 135);
        anonymousClass1.put("F6", 136);
        anonymousClass1.put("F7", 137);
        anonymousClass1.put("F8", 138);
        anonymousClass1.put("F9", 139);
        anonymousClass1.put("F10", 140);
        anonymousClass1.put("F11", 141);
        anonymousClass1.put("F12", 142);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.put("ESCAPE", "ESC");
        anonymousClass2.put("CONTROL", "CTRL");
        anonymousClass2.put("SHFT", "SHIFT");
        anonymousClass2.put("RETURN", "ENTER");
        anonymousClass2.put("FUNCTION", "FN");
        anonymousClass2.put("LT", "LEFT");
        anonymousClass2.put("RT", "RIGHT");
        anonymousClass2.put("DN", "DOWN");
        anonymousClass2.put("PAGEUP", "PGUP");
        anonymousClass2.put("PAGE_UP", "PGUP");
        anonymousClass2.put("PAGE UP", "PGUP");
        anonymousClass2.put("PAGE-UP", "PGUP");
        anonymousClass2.put("PAGEDOWN", "PGDN");
        anonymousClass2.put("PAGE_DOWN", "PGDN");
        anonymousClass2.put("PAGE-DOWN", "PGDN");
        anonymousClass2.put("DELETE", "DEL");
        anonymousClass2.put("BACKSPACE", "BKSP");
        anonymousClass2.put("BACKSLASH", "\\");
        anonymousClass2.put("QUOTE", "\"");
        anonymousClass2.put("APOSTROPHE", "'");
        CONTROL_CHARS_ALIASES = anonymousClass2;
    }
}
