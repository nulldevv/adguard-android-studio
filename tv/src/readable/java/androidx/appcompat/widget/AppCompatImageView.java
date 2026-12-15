package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableImageSourceView;

public class AppCompatImageView extends ImageView implements TintableBackgroundView, TintableImageSourceView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private boolean mHasLevel = false;
    private final AppCompatImageHelper mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int number) {
        super(TintContextWrapper.wrap(context), attributeSet, number);
        ThemeUtils.checkAppCompatTheme(this, this.getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.mBackgroundTintHelper = appCompatBackgroundHelper;
        appCompatBackgroundHelper.loadFromAttributes(attributeSet, number);
        AppCompatImageHelper appCompatImageHelper = new AppCompatImageHelper(this);
        this.mImageHelper = appCompatImageHelper;
        appCompatImageHelper.loadFromAttributes(attributeSet, number);
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        if (mBackgroundTintHelper != null) {
            mBackgroundTintHelper.applySupportBackgroundTint();
        }

        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null) {
            mImageHelper.applySupportImageTint();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        ColorStateList supportBackgroundTintList;
        if (mBackgroundTintHelper != null) {
            supportBackgroundTintList = mBackgroundTintHelper.getSupportBackgroundTintList();
        } else {
            supportBackgroundTintList = null;
        }

        return supportBackgroundTintList;
    }

    public Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        Mode supportBackgroundTintMode;
        if (mBackgroundTintHelper != null) {
            supportBackgroundTintMode = mBackgroundTintHelper.getSupportBackgroundTintMode();
        } else {
            supportBackgroundTintMode = null;
        }

        return supportBackgroundTintMode;
    }

    public ColorStateList getSupportImageTintList() {
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        ColorStateList supportImageTintList;
        if (mImageHelper != null) {
            supportImageTintList = mImageHelper.getSupportImageTintList();
        } else {
            supportImageTintList = null;
        }

        return supportImageTintList;
    }

    public Mode getSupportImageTintMode() {
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        Mode supportImageTintMode;
        if (mImageHelper != null) {
            supportImageTintMode = mImageHelper.getSupportImageTintMode();
        } else {
            supportImageTintMode = null;
        }

        return supportImageTintMode;
    }

    public boolean hasOverlappingRendering() {
        boolean flag = this.mImageHelper.hasOverlappingRendering() && super.hasOverlappingRendering();

        return flag;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        if (mBackgroundTintHelper != null) {
            mBackgroundTintHelper.onSetBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundResource(int number) {
        super.setBackgroundResource(number);
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        if (mBackgroundTintHelper != null) {
            mBackgroundTintHelper.onSetBackgroundResource(number);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null) {
            mImageHelper.applySupportImageTint();
        }
    }

    public void setImageDrawable(Drawable drawable) {
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null && drawable != null && !this.mHasLevel) {
            mImageHelper.obtainLevelFromDrawable(drawable);
        }

        super.setImageDrawable(drawable);
        AppCompatImageHelper mImageHelper2 = this.mImageHelper;
        if (mImageHelper2 != null) {
            mImageHelper2.applySupportImageTint();
            if (!this.mHasLevel) {
                this.mImageHelper.applyImageLevel();
            }
        }
    }

    public void setImageLevel(int number) {
        super.setImageLevel(number);
        this.mHasLevel = true;
    }

    public void setImageResource(int number) {
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null) {
            mImageHelper.setImageResource(number);
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null) {
            mImageHelper.applySupportImageTint();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        if (mBackgroundTintHelper != null) {
            mBackgroundTintHelper.setSupportBackgroundTintList(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(Mode mode) {
        AppCompatBackgroundHelper mBackgroundTintHelper = this.mBackgroundTintHelper;
        if (mBackgroundTintHelper != null) {
            mBackgroundTintHelper.setSupportBackgroundTintMode(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null) {
            mImageHelper.setSupportImageTintList(colorStateList);
        }
    }

    public void setSupportImageTintMode(Mode mode) {
        AppCompatImageHelper mImageHelper = this.mImageHelper;
        if (mImageHelper != null) {
            mImageHelper.setSupportImageTintMode(mode);
        }
    }
}
