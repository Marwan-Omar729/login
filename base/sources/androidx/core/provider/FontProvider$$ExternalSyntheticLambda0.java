package androidx.core.provider;

import com.termux.app.api.SAFAPI;
import com.termux.widget.TermuxWidgetShortcutFile;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FontProvider$$ExternalSyntheticLambda0 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FontProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            default:
                String str = ((TermuxWidgetShortcutFile) obj).mLabel;
                String str2 = ((TermuxWidgetShortcutFile) obj2).mLabel;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    char cCharAt = SAFAPI.charAt(str, i2);
                    char cCharAt2 = SAFAPI.charAt(str2, i3);
                    int i4 = 0;
                    while (true) {
                        if (Character.isSpaceChar(cCharAt) || cCharAt == '0') {
                            i4 = cCharAt == '0' ? i4 + 1 : 0;
                            i2++;
                            cCharAt = SAFAPI.charAt(str, i2);
                        } else {
                            int i5 = 0;
                            while (true) {
                                if (Character.isSpaceChar(cCharAt2) || cCharAt2 == '0') {
                                    i5 = cCharAt2 == '0' ? i5 + 1 : 0;
                                    i3++;
                                    cCharAt2 = SAFAPI.charAt(str2, i3);
                                } else {
                                    if (Character.isDigit(cCharAt) && Character.isDigit(cCharAt2)) {
                                        String strSubstring = str.substring(i2);
                                        String strSubstring2 = str2.substring(i3);
                                        int i6 = 0;
                                        int i7 = 0;
                                        int i8 = 0;
                                        while (true) {
                                            char cCharAt3 = SAFAPI.charAt(strSubstring, i6);
                                            char cCharAt4 = SAFAPI.charAt(strSubstring2, i7);
                                            if (SAFAPI.isDigit(cCharAt3) || SAFAPI.isDigit(cCharAt4)) {
                                                if (!SAFAPI.isDigit(cCharAt3)) {
                                                    i8 = -1;
                                                } else if (!SAFAPI.isDigit(cCharAt4)) {
                                                    i8 = 1;
                                                } else if (cCharAt3 != 0 || cCharAt4 != 0) {
                                                    if (i8 == 0) {
                                                        if (cCharAt3 < cCharAt4) {
                                                            i8 = -1;
                                                        } else if (cCharAt3 > cCharAt4) {
                                                            i8 = 1;
                                                        }
                                                    }
                                                    i6++;
                                                    i7++;
                                                }
                                            }
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                    }
                                    if (cCharAt == 0 && cCharAt2 == 0) {
                                        int i9 = i4 - i5;
                                        return i9 != 0 ? i9 : str.length() == str2.length() ? str.compareToIgnoreCase(str2) : str.length() - str2.length();
                                    }
                                    if (cCharAt < cCharAt2) {
                                        return -1;
                                    }
                                    if (cCharAt > cCharAt2) {
                                        return 1;
                                    }
                                    i2++;
                                    i3++;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }
}
