package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.content.res.ComplexColorCompat;
import androidx.tracing.Trace;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    public final AppCompatBackgroundHelper mBackgroundTintHelper;
    public boolean mHasLevel;
    public final ComplexColorCompat mImageHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.wrap(context);
        this.mHasLevel = false;
        ThemeUtils.checkAppCompatTheme(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.mBackgroundTintHelper = appCompatBackgroundHelper;
        appCompatBackgroundHelper.loadFromAttributes(attributeSet, i);
        ComplexColorCompat complexColorCompat = new ComplexColorCompat(this);
        this.mImageHelper = complexColorCompat;
        complexColorCompat.loadFromAttributes(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.applySupportBackgroundTint();
        }
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null) {
            complexColorCompat.applySupportImageTint();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.getSupportBackgroundTintList();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.getSupportBackgroundTintMode();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        TintInfo tintInfo;
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat == null || (tintInfo = (TintInfo) complexColorCompat.mColorStateList) == null) {
            return null;
        }
        return (ColorStateList) tintInfo.mTintList;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        TintInfo tintInfo;
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat == null || (tintInfo = (TintInfo) complexColorCompat.mColorStateList) == null) {
            return null;
        }
        return (PorterDuff.Mode) tintInfo.mTintMode;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.mImageHelper.mShader).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.onSetBackgroundDrawable();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.onSetBackgroundResource(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null) {
            complexColorCompat.applySupportImageTint();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null && drawable != null && !this.mHasLevel) {
            complexColorCompat.mColor = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (complexColorCompat != null) {
            complexColorCompat.applySupportImageTint();
            if (this.mHasLevel) {
                return;
            }
            ImageView imageView = (ImageView) complexColorCompat.mShader;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(complexColorCompat.mColor);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null) {
            ImageView imageView = (ImageView) complexColorCompat.mShader;
            if (i != 0) {
                Drawable drawable = Trace.getDrawable(imageView.getContext(), i);
                if (drawable != null) {
                    DrawableUtils.fixDrawable(drawable);
                }
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageDrawable(null);
            }
            complexColorCompat.applySupportImageTint();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null) {
            complexColorCompat.applySupportImageTint();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.setSupportBackgroundTintList(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.setSupportBackgroundTintMode(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null) {
            if (((TintInfo) complexColorCompat.mColorStateList) == null) {
                complexColorCompat.mColorStateList = new TintInfo();
            }
            TintInfo tintInfo = (TintInfo) complexColorCompat.mColorStateList;
            tintInfo.mTintList = colorStateList;
            tintInfo.mHasTintList = true;
            complexColorCompat.applySupportImageTint();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        ComplexColorCompat complexColorCompat = this.mImageHelper;
        if (complexColorCompat != null) {
            if (((TintInfo) complexColorCompat.mColorStateList) == null) {
                complexColorCompat.mColorStateList = new TintInfo();
            }
            TintInfo tintInfo = (TintInfo) complexColorCompat.mColorStateList;
            tintInfo.mTintMode = mode;
            tintInfo.mHasTintMode = true;
            complexColorCompat.applySupportImageTint();
        }
    }
}
