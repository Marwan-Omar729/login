package androidx.core.graphics;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.internal.Lock;
import androidx.core.provider.FontsContractCompat$FontInfo;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceCompatApi31Impl extends Lock {
    @Override // androidx.collection.internal.Lock
    public final Font getFontFromSystemFont(FontsContractCompat$FontInfo fontsContractCompat$FontInfo) {
        Font fontGuessPrimaryFont;
        Uri uri = fontsContractCompat$FontInfo.mUri;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = fontsContractCompat$FontInfo.mVariationSettings;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontGuessPrimaryFont = TypefaceCompat.guessPrimaryFont(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontGuessPrimaryFont;
                }
                try {
                    return new Font.Builder(fontGuessPrimaryFont).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
