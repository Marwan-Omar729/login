package androidx.collection.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.core.view.ScrollFeedbackProviderCompat;
import androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback;
import com.termux.app.api.MediaPlayerAPI$MediaCommandHandler;
import com.termux.app.api.MediaPlayerAPI$MediaCommandResult;
import com.termux.app.api.MediaPlayerAPI$MediaPlayerService;
import com.termux.app.api.MicRecorderAPI$MicRecorderService;
import com.termux.app.api.MicRecorderAPI$RecorderCommandHandler;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class Lock implements MenuPresenter.Callback, ScrollFeedbackProviderCompat.ScrollFeedbackProviderImpl, ProfileInstaller$DiagnosticsCallback, MediaPlayerAPI$MediaCommandHandler, MicRecorderAPI$RecorderCommandHandler {
    public static Lock DEFAULT;
    public final /* synthetic */ int $r8$classId;

    public Lock() {
        this.$r8$classId = 3;
        new ConcurrentHashMap();
    }

    public static Font findBaseFont(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int matchScore = getMatchScore(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int matchScore2 = getMatchScore(fontStyle, font2.getStyle());
            if (matchScore2 < matchScore) {
                font = font2;
                matchScore = matchScore2;
            }
        }
        return font;
    }

    public static int getMatchScore(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EDGE_INSN: B:92:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085], EDGE_INSN: B:93:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085, LOOP_LABEL: LOOP:2: B:47:0x006e->B:58:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean handleDeleteSurroundingText(androidx.emoji2.viewsintegration.EmojiInputConnection r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.internal.Lock.handleDeleteSurroundingText(androidx.emoji2.viewsintegration.EmojiInputConnection, android.text.Editable, int, int, boolean):boolean");
    }

    public Typeface createFromFontInfoWithFallback(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamily = getFontFamily((FontsContractCompat$FontInfo[]) list.get(0), contentResolver);
            if (fontFamily == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamily);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamily2 = getFontFamily((FontsContractCompat$FontInfo[]) list.get(i2), contentResolver);
                if (fontFamily2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamily2);
                }
            }
            return customFallbackBuilder.setStyle(findBaseFont(fontFamily, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    public FontFamily getFontFamily(FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr, ContentResolver contentResolver) {
        Font fontBuild;
        String str;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FontFamily.Builder builder = null;
        for (FontsContractCompat$FontInfo fontsContractCompat$FontInfo : fontsContractCompat$FontInfoArr) {
            if (Objects.equals(fontsContractCompat$FontInfo.mUri.getScheme(), "systemfont")) {
                fontBuild = getFontFromSystemFont(fontsContractCompat$FontInfo);
            } else {
                try {
                    Uri uri = fontsContractCompat$FontInfo.mUri;
                    str = fontsContractCompat$FontInfo.mVariationSettings;
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                    fontBuild = null;
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    fontBuild = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(fontsContractCompat$FontInfo.mWeight).setSlant(fontsContractCompat$FontInfo.mItalic ? 1 : 0).setTtcIndex(fontsContractCompat$FontInfo.mTtcIndex);
                        if (!TextUtils.isEmpty(str)) {
                            ttcIndex.setFontVariationSettings(str);
                        }
                        fontBuild = ttcIndex.build();
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font getFontFromSystemFont(FontsContractCompat$FontInfo fontsContractCompat$FontInfo) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // com.termux.app.api.MediaPlayerAPI$MediaCommandHandler
    public MediaPlayerAPI$MediaCommandResult handle(MediaPlayer mediaPlayer, Intent intent) {
        switch (this.$r8$classId) {
            case 23:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult = new MediaPlayerAPI$MediaCommandResult();
                if (MediaPlayerAPI$MediaPlayerService.hasTrack) {
                    String str = mediaPlayer.isPlaying() ? "Playing" : "Paused";
                    Locale locale = Locale.ENGLISH;
                    mediaPlayerAPI$MediaCommandResult.message = "Status: " + str + "\nTrack: " + MediaPlayerAPI$MediaPlayerService.trackName + "\nCurrent Position: " + MediaPlayerAPI$MediaPlayerService.getPlaybackPositionString(mediaPlayer);
                } else {
                    mediaPlayerAPI$MediaCommandResult.message = "No track currently!";
                }
                return mediaPlayerAPI$MediaCommandResult;
            case 24:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult2 = new MediaPlayerAPI$MediaCommandResult();
                try {
                    File file = new File(intent.getStringExtra("file"));
                    Log.e("termux", "PLAYING FILE: " + file.getAbsolutePath());
                    if (MediaPlayerAPI$MediaPlayerService.hasTrack) {
                        mediaPlayer.stop();
                        mediaPlayer.reset();
                        MediaPlayerAPI$MediaPlayerService.hasTrack = false;
                    }
                    try {
                        mediaPlayer.setDataSource(file.getCanonicalPath());
                        mediaPlayer.prepare();
                        mediaPlayer.start();
                        MediaPlayerAPI$MediaPlayerService.hasTrack = true;
                        MediaPlayerAPI$MediaPlayerService.trackName = file.getName();
                        mediaPlayerAPI$MediaCommandResult2.message = "Now Playing: " + MediaPlayerAPI$MediaPlayerService.trackName;
                    } catch (IOException e) {
                        mediaPlayerAPI$MediaCommandResult2.error = e.getMessage();
                    }
                } catch (NullPointerException unused) {
                    mediaPlayerAPI$MediaCommandResult2.error = "No file was specified";
                }
                return mediaPlayerAPI$MediaCommandResult2;
            case 25:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult3 = new MediaPlayerAPI$MediaCommandResult();
                if (!MediaPlayerAPI$MediaPlayerService.hasTrack) {
                    mediaPlayerAPI$MediaCommandResult3.message = "No track to pause";
                } else if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    mediaPlayerAPI$MediaCommandResult3.message = "Paused playback";
                } else {
                    mediaPlayerAPI$MediaCommandResult3.message = "Playback already paused";
                }
                return mediaPlayerAPI$MediaCommandResult3;
            case 26:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult4 = new MediaPlayerAPI$MediaCommandResult();
                if (MediaPlayerAPI$MediaPlayerService.hasTrack) {
                    String str2 = "Track: " + MediaPlayerAPI$MediaPlayerService.trackName + "\nCurrent Position: " + MediaPlayerAPI$MediaPlayerService.getPlaybackPositionString(mediaPlayer);
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayerAPI$MediaCommandResult4.message = "Already playing track!\n".concat(str2);
                    } else {
                        mediaPlayer.start();
                        mediaPlayerAPI$MediaCommandResult4.message = "Resumed playback\n".concat(str2);
                    }
                } else {
                    mediaPlayerAPI$MediaCommandResult4.message = "No previous track to resume!\nPlease supply a new media file";
                }
                return mediaPlayerAPI$MediaCommandResult4;
            default:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult5 = new MediaPlayerAPI$MediaCommandResult();
                if (MediaPlayerAPI$MediaPlayerService.hasTrack) {
                    mediaPlayer.stop();
                    mediaPlayer.reset();
                    MediaPlayerAPI$MediaPlayerService.hasTrack = false;
                    mediaPlayerAPI$MediaCommandResult5.message = "Stopped playback\nTrack cleared";
                } else {
                    mediaPlayerAPI$MediaCommandResult5.message = "No track to stop";
                }
                return mediaPlayerAPI$MediaCommandResult5;
        }
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public void onDiagnosticReceived() {
        switch (this.$r8$classId) {
            case 15:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public boolean onOpenSubMenu(MenuBuilder menuBuilder) {
        return false;
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public void onResultReceived(int i, Object obj) {
        String str;
        switch (this.$r8$classId) {
            case 15:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i == 6 || i == 7 || i == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    public /* synthetic */ Lock(int i) {
        this.$r8$classId = i;
    }

    public Lock(View view) {
        this.$r8$classId = 6;
    }

    private final void onDiagnosticReceived$androidx$profileinstaller$ProfileInstaller$1() {
    }

    private final void onResultReceived$androidx$profileinstaller$ProfileInstaller$1(int i, Object obj) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z) {
    }

    @Override // com.termux.app.api.MicRecorderAPI$RecorderCommandHandler
    public MediaPlayerAPI$MediaCommandResult handle(Context context, Intent intent) {
        String string;
        MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult = new MediaPlayerAPI$MediaCommandResult();
        MediaRecorder mediaRecorder = MicRecorderAPI$MicRecorderService.mediaRecorder;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isRecording", MicRecorderAPI$MicRecorderService.isRecording);
            if (MicRecorderAPI$MicRecorderService.isRecording) {
                jSONObject.put("outputFile", MicRecorderAPI$MicRecorderService.file.getAbsolutePath());
            }
            string = jSONObject.toString(2);
        } catch (JSONException e) {
            Log.e("MicRecorderService", "infoHandler json error", e);
            string = "";
        }
        mediaPlayerAPI$MediaCommandResult.message = string;
        if (!MicRecorderAPI$MicRecorderService.isRecording) {
            context.stopService(intent);
        }
        return mediaPlayerAPI$MediaCommandResult;
    }

    @Override // androidx.core.view.ScrollFeedbackProviderCompat.ScrollFeedbackProviderImpl
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // androidx.core.view.ScrollFeedbackProviderCompat.ScrollFeedbackProviderImpl
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
