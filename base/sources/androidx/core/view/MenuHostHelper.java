package androidx.core.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.TwilightManager$TwilightState;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextHelper;
import androidx.collection.internal.Lock;
import androidx.core.content.res.CamUtils;
import androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.emoji2.text.DefaultGlyphChecker;
import androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback;
import androidx.emoji2.text.EmojiProcessor$ProcessorSm;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.tracing.Trace;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate;
import com.google.android.material.motion.MaterialBackOrchestrator$Api34BackCallbackDelegate;
import com.termux.app.TermuxService;
import com.termux.app.api.ResultReturner$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class MenuHostHelper {
    public static MenuHostHelper sInstance;
    public final Object mMenuProviders;
    public final Object mOnInvalidateMenuCallback;
    public Object mProviderToLifecycleContainers;

    public MenuHostHelper(MetadataRepo metadataRepo, Lock lock, DefaultGlyphChecker defaultGlyphChecker, Set set) {
        this.mOnInvalidateMenuCallback = lock;
        this.mMenuProviders = metadataRepo;
        this.mProviderToLifecycleContainers = defaultGlyphChecker;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            process(str, 0, str.length(), 1, true, new TermuxService.AnonymousClass1(18, str));
        }
    }

    public static boolean delete(Editable editable, KeyEvent keyEvent, boolean z) {
        TypefaceEmojiSpan[] typefaceEmojiSpanArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, TypefaceEmojiSpan.class)) != null && typefaceEmojiSpanArr.length > 0) {
                for (TypefaceEmojiSpan typefaceEmojiSpan : typefaceEmojiSpanArr) {
                    int spanStart = editable.getSpanStart(typefaceEmojiSpan);
                    int spanEnd = editable.getSpanEnd(typefaceEmojiSpan);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static MenuHostHelper obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new MenuHostHelper(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public ColorStateList getColorStateList(int i) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) this.mMenuProviders;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = Trace.getColorStateList((Context) this.mOnInvalidateMenuCallback, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateList;
    }

    public Drawable getDrawable(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.mMenuProviders;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : Trace.getDrawable((Context) this.mOnInvalidateMenuCallback, resourceId);
    }

    public Drawable getDrawableIfKnown(int i) {
        int resourceId;
        Drawable drawable;
        if (!((TypedArray) this.mMenuProviders).hasValue(i) || (resourceId = ((TypedArray) this.mMenuProviders).getResourceId(i, 0)) == 0) {
            return null;
        }
        AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
        Context context = (Context) this.mOnInvalidateMenuCallback;
        synchronized (appCompatDrawableManager) {
            drawable = appCompatDrawableManager.mResourceManager.getDrawable(context, resourceId, true);
        }
        return drawable;
    }

    public Typeface getFont(int i, int i2, AppCompatTextHelper.AnonymousClass1 anonymousClass1) {
        AppCompatTextHelper.AnonymousClass1 anonymousClass12;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.mMenuProviders).getResourceId(i, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.mProviderToLifecycleContainers) == null) {
                this.mProviderToLifecycleContainers = new TypedValue();
            }
            Context context = (Context) this.mOnInvalidateMenuCallback;
            TypedValue typedValue = (TypedValue) this.mProviderToLifecycleContainers;
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    anonymousClass1.callbackFailAsync();
                    return null;
                }
                Typeface typeface = (Typeface) TypefaceCompat.sTypefaceCache.get(TypefaceCompat.createResourceUid(resources, resourceId, string, typedValue.assetCookie, i2));
                int i3 = 2;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new ResultReturner$$ExternalSyntheticLambda0(anonymousClass1, i3, typeface));
                    return typeface;
                }
                try {
                } catch (IOException e) {
                    e = e;
                    anonymousClass12 = anonymousClass1;
                } catch (XmlPullParserException e2) {
                    e = e2;
                    anonymousClass12 = anonymousClass1;
                }
                try {
                    if (!string.toLowerCase().endsWith(".xml")) {
                        Typeface typefaceCreateFromResourcesFontFile = TypefaceCompat.createFromResourcesFontFile(resources, resourceId, string, typedValue.assetCookie, i2);
                        if (typefaceCreateFromResourcesFontFile != null) {
                            new Handler(Looper.getMainLooper()).post(new ResultReturner$$ExternalSyntheticLambda0(anonymousClass1, i3, typefaceCreateFromResourcesFontFile));
                        } else {
                            anonymousClass1.callbackFailAsync();
                        }
                        return typefaceCreateFromResourcesFontFile;
                    }
                    FontResourcesParserCompat$FamilyResourceEntry fontResourcesParserCompat$FamilyResourceEntry = CamUtils.parse(resources.getXml(resourceId), resources);
                    if (fontResourcesParserCompat$FamilyResourceEntry != null) {
                        return TypefaceCompat.createFromResourcesFamilyXml(context, fontResourcesParserCompat$FamilyResourceEntry, resources, resourceId, string, typedValue.assetCookie, i2, anonymousClass1);
                    }
                    try {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        anonymousClass1.callbackFailAsync();
                        return null;
                    } catch (IOException e3) {
                        iOException = e3;
                        anonymousClass12 = anonymousClass1;
                    } catch (XmlPullParserException e4) {
                        xmlPullParserException = e4;
                        anonymousClass12 = anonymousClass1;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        anonymousClass12.callbackFailAsync();
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    iOException = e;
                } catch (XmlPullParserException e6) {
                    e = e6;
                    xmlPullParserException = e;
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                    anonymousClass12.callbackFailAsync();
                    return null;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                anonymousClass12.callbackFailAsync();
                return null;
            }
        }
        return null;
    }

    public boolean hasGlyph(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.mCache & 3) == 0) {
            DefaultGlyphChecker defaultGlyphChecker = (DefaultGlyphChecker) this.mProviderToLifecycleContainers;
            MetadataItem metadataItem = typefaceEmojiRasterizer.getMetadataItem();
            int i__offset = metadataItem.__offset(8);
            if (i__offset != 0) {
                metadataItem.bb.getShort(i__offset + metadataItem.bb_pos);
            }
            defaultGlyphChecker.getClass();
            ThreadLocal threadLocal = DefaultGlyphChecker.sStringBuilder;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = defaultGlyphChecker.mTextPaint.hasGlyph(sb.toString());
            int i3 = typefaceEmojiRasterizer.mCache & 4;
            typefaceEmojiRasterizer.mCache = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (typefaceEmojiRasterizer.mCache & 3) == 2;
    }

    public Object process(CharSequence charSequence, int i, int i2, int i3, boolean z, EmojiProcessor$EmojiProcessCallback emojiProcessor$EmojiProcessCallback) {
        int i4;
        char c;
        EmojiProcessor$ProcessorSm emojiProcessor$ProcessorSm = new EmojiProcessor$ProcessorSm((MetadataRepo.Node) ((MetadataRepo) this.mMenuProviders).mRootNode);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zHandleEmoji = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zHandleEmoji) {
                SparseArray sparseArray = emojiProcessor$ProcessorSm.mCurrentNode.mChildren;
                MetadataRepo.Node node = sparseArray == null ? null : (MetadataRepo.Node) sparseArray.get(iCodePointAt);
                if (emojiProcessor$ProcessorSm.mState == 2) {
                    if (node != null) {
                        emojiProcessor$ProcessorSm.mCurrentNode = node;
                        emojiProcessor$ProcessorSm.mCurrentDepth++;
                    } else {
                        if (iCodePointAt == 65038) {
                            emojiProcessor$ProcessorSm.reset();
                        } else if (iCodePointAt != 65039) {
                            MetadataRepo.Node node2 = emojiProcessor$ProcessorSm.mCurrentNode;
                            if (node2.mData != null) {
                                if (emojiProcessor$ProcessorSm.mCurrentDepth != 1) {
                                    emojiProcessor$ProcessorSm.mFlushNode = node2;
                                    emojiProcessor$ProcessorSm.reset();
                                } else if (emojiProcessor$ProcessorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                                    emojiProcessor$ProcessorSm.mFlushNode = emojiProcessor$ProcessorSm.mCurrentNode;
                                    emojiProcessor$ProcessorSm.reset();
                                } else {
                                    emojiProcessor$ProcessorSm.reset();
                                }
                                c = 3;
                            } else {
                                emojiProcessor$ProcessorSm.reset();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (node == null) {
                    emojiProcessor$ProcessorSm.reset();
                    c = 1;
                } else {
                    emojiProcessor$ProcessorSm.mState = 2;
                    emojiProcessor$ProcessorSm.mCurrentNode = node;
                    emojiProcessor$ProcessorSm.mCurrentDepth = 1;
                    c = 2;
                }
                emojiProcessor$ProcessorSm.mLastCodepoint = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !hasGlyph(charSequence, i4, iCharCount, emojiProcessor$ProcessorSm.mFlushNode.mData)) {
                        zHandleEmoji = emojiProcessor$EmojiProcessCallback.handleEmoji(charSequence, i4, iCharCount, emojiProcessor$ProcessorSm.mFlushNode.mData);
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (emojiProcessor$ProcessorSm.mState == 2 && emojiProcessor$ProcessorSm.mCurrentNode.mData != null && ((emojiProcessor$ProcessorSm.mCurrentDepth > 1 || emojiProcessor$ProcessorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) && i5 < i3 && zHandleEmoji && (z || !hasGlyph(charSequence, i4, iCharCount, emojiProcessor$ProcessorSm.mCurrentNode.mData)))) {
            emojiProcessor$EmojiProcessCallback.handleEmoji(charSequence, i4, iCharCount, emojiProcessor$ProcessorSm.mCurrentNode.mData);
        }
        return emojiProcessor$EmojiProcessCallback.getResult();
    }

    public void recycle() {
        ((TypedArray) this.mMenuProviders).recycle();
    }

    public MenuHostHelper(Context context, TypedArray typedArray) {
        this.mOnInvalidateMenuCallback = context;
        this.mMenuProviders = typedArray;
    }

    public MenuHostHelper(Runnable runnable) {
        this.mMenuProviders = new CopyOnWriteArrayList();
        this.mProviderToLifecycleContainers = new HashMap();
        this.mOnInvalidateMenuCallback = runnable;
    }

    public MenuHostHelper(Context context, LocationManager locationManager) {
        this.mProviderToLifecycleContainers = new TwilightManager$TwilightState();
        this.mOnInvalidateMenuCallback = context;
        this.mMenuProviders = locationManager;
    }

    public MenuHostHelper(MaterialBackHandler materialBackHandler, View view) {
        Object materialBackOrchestrator$Api33BackCallbackDelegate;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            materialBackOrchestrator$Api33BackCallbackDelegate = new MaterialBackOrchestrator$Api34BackCallbackDelegate();
        } else {
            materialBackOrchestrator$Api33BackCallbackDelegate = i >= 33 ? new MaterialBackOrchestrator$Api33BackCallbackDelegate() : null;
        }
        this.mOnInvalidateMenuCallback = materialBackOrchestrator$Api33BackCallbackDelegate;
        this.mMenuProviders = materialBackHandler;
        this.mProviderToLifecycleContainers = view;
    }
}
