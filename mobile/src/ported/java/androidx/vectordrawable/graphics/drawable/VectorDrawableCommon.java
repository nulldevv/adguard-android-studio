package androidx.vectordrawable.graphics.drawable;

/** VectorDrawableCommon.java */
abstract class VectorDrawableCommon extends android.graphics.drawable.Drawable implements androidx.core.graphics.drawable.TintAwareDrawable {
    android.graphics.drawable.Drawable mDelegateDrawable;

    public VectorDrawableCommon() {
        super();
    }

    public void applyTheme(android.content.res.Resources.Theme theme) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return;
        }
        androidx.core.graphics.drawable.DrawableCompat.applyTheme(drawable, theme);
    }

    public void clearColorFilter() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            super.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
    }

    public android.graphics.drawable.Drawable getCurrent() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.getCurrent();
        }
        return drawable.getCurrent();
    }

    public int getMinimumHeight() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.getMinimumHeight();
        }
        return drawable.getMinimumHeight();
    }

    public int getMinimumWidth() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.getMinimumWidth();
        }
        return drawable.getMinimumWidth();
    }

    public boolean getPadding(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.getPadding(rect);
        }
        return drawable.getPadding(rect);
    }

    public int[] getState() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.getState();
        }
        return drawable.getState();
    }

    public android.graphics.Region getTransparentRegion() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.getTransparentRegion();
        }
        return drawable.getTransparentRegion();
    }

    public void jumpToCurrentState() {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return;
        }
        androidx.core.graphics.drawable.DrawableCompat.jumpToCurrentState(drawable);
    }

    public void onBoundsChange(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            super.onBoundsChange(rect);
            return;
        }
        drawable.setBounds(rect);
    }

    public boolean onLevelChange(int value) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.onLevelChange(value);
        }
        return drawable.setLevel(value);
    }

    public void setChangingConfigurations(int value) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            super.setChangingConfigurations(value);
            return;
        }
        drawable.setChangingConfigurations(value);
    }

    public void setColorFilter(int value, android.graphics.PorterDuff.Mode mode) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            super.setColorFilter(value, mode);
            return;
        }
        drawable.setColorFilter(value, mode);
    }

    public void setFilterBitmap(boolean flag) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return;
        }
        drawable.setFilterBitmap(flag);
    }

    public void setHotspot(float value, float value2) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return;
        }
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(drawable, value, value2);
    }

    public void setHotspotBounds(int value, int value2, int value3, int value4) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return;
        }
        androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(drawable, value, value2, value3, value4);
    }

    public boolean setState(int[] array) {
        android.graphics.drawable.Drawable drawable = this.mDelegateDrawable;
        if (drawable == null) {
            return super.setState(array);
        }
        return drawable.setState(array);
    }
}
