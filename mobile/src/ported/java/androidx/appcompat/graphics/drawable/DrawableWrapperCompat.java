package androidx.appcompat.graphics.drawable;

/** DrawableWrapperCompat.java */
public class DrawableWrapperCompat extends android.graphics.drawable.Drawable implements android.graphics.drawable.Drawable.Callback {
    private android.graphics.drawable.Drawable mDrawable;

    public DrawableWrapperCompat(android.graphics.drawable.Drawable drawable) {
        super();
        this.setDrawable(drawable);
    }

    public void draw(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.draw(canvas);
    }

    public int getChangingConfigurations() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getChangingConfigurations();
    }

    public android.graphics.drawable.Drawable getCurrent() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getCurrent();
    }

    public android.graphics.drawable.Drawable getDrawable() {
        return this.mDrawable;
    }

    public int getIntrinsicHeight() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getIntrinsicWidth();
    }

    public int getMinimumHeight() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getMinimumHeight();
    }

    public int getMinimumWidth() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getMinimumWidth();
    }

    public int getOpacity() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getOpacity();
    }

    public boolean getPadding(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getPadding(rect);
    }

    public int[] getState() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getState();
    }

    public android.graphics.Region getTransparentRegion() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.getTransparentRegion();
    }

    public void invalidateDrawable(android.graphics.drawable.Drawable drawable) {
        this.invalidateSelf();
    }

    public boolean isAutoMirrored() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(drawable);
    }

    public boolean isStateful() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.isStateful();
    }

    public void jumpToCurrentState() {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.jumpToCurrentState();
    }

    public void onBoundsChange(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.setBounds(rect);
    }

    public boolean onLevelChange(int value) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.setLevel(value);
    }

    public void scheduleDrawable(android.graphics.drawable.Drawable drawable, Runnable runnable, long value) {
        this.scheduleSelf(runnable, value);
    }

    public void setAlpha(int value) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.setAlpha(value);
    }

    public void setAutoMirrored(boolean flag) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(drawable, flag);
    }

    public void setChangingConfigurations(int value) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.setChangingConfigurations(value);
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.setColorFilter(colorFilter);
    }

    public void setDither(boolean flag) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.setDither(flag);
    }

    public void setDrawable(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.mDrawable;
        if (drawable2 == null) {
            this.mDrawable = drawable;
            if (drawable == null) {
                return;
            }
            drawable.setCallback((android.graphics.drawable.Drawable.Callback) this);
            return;
        }
        drawable2.setCallback((android.graphics.drawable.Drawable.Callback) null);
        this.mDrawable = drawable;
        if (drawable == null) {
            return;
        }
        drawable.setCallback((android.graphics.drawable.Drawable.Callback) this);
    }

    public void setFilterBitmap(boolean flag) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        drawable.setFilterBitmap(flag);
    }

    public void setHotspot(float value, float value2) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(drawable, value, value2);
    }

    public void setHotspotBounds(int value, int value2, int value3, int value4) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(drawable, value, value2, value3, value4);
    }

    public boolean setState(int[] array) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        return drawable.setState(array);
    }

    public void setTint(int value) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        androidx.core.graphics.drawable.DrawableCompat.setTint(drawable, value);
    }

    public void setTintList(android.content.res.ColorStateList colorStateList) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable, colorStateList);
    }

    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable, mode);
    }

    public boolean setVisible(boolean flag, boolean flag2) {
        boolean flag3 = super.setVisible(flag, flag2);
        if (flag3) {
            return true;
        }
        android.graphics.drawable.Drawable drawable = this.mDrawable;
        boolean flag4 = drawable.setVisible(flag, flag2);
        if (!flag4) {
            return false;
        }
        return true;
    }

    public void unscheduleDrawable(android.graphics.drawable.Drawable drawable, Runnable runnable) {
        this.unscheduleSelf(runnable);
    }
}
