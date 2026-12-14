package androidx.core.graphics.drawable;

/** WrappedDrawableState.java */
final class WrappedDrawableState extends android.graphics.drawable.Drawable.ConstantState {
    int mChangingConfigurations;
    android.graphics.drawable.Drawable.ConstantState mDrawableState;
    android.content.res.ColorStateList mTint;
    android.graphics.PorterDuff.Mode mTintMode;

    public WrappedDrawableState(androidx.core.graphics.drawable.WrappedDrawableState wrappedDrawableState) {
        super();
        this.mTint = null;
        android.graphics.PorterDuff.Mode mode = androidx.core.graphics.drawable.WrappedDrawableApi14.DEFAULT_TINT_MODE;
        this.mTintMode = mode;
        if (wrappedDrawableState == null) {
            return;
        }
        int value = wrappedDrawableState.mChangingConfigurations;
        this.mChangingConfigurations = value;
        android.graphics.drawable.Drawable.ConstantState constantState = wrappedDrawableState.mDrawableState;
        this.mDrawableState = constantState;
        android.content.res.ColorStateList colorStateList = wrappedDrawableState.mTint;
        this.mTint = colorStateList;
        android.graphics.PorterDuff.Mode mode2 = wrappedDrawableState.mTintMode;
        this.mTintMode = mode2;
    }

    public boolean canConstantState() {
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDrawableState;
        if (constantState == null) {
            return false;
        }
        return true;
    }

    public int getChangingConfigurations() {
        int value = this.mChangingConfigurations;
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDrawableState;
        if (constantState == null) {
            return (value | 0);
        }
        int value2 = constantState.getChangingConfigurations();
        return (value | value2);
    }

    public android.graphics.drawable.Drawable newDrawable() {
        return this.newDrawable((android.content.res.Resources) null);
    }

    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
        androidx.core.graphics.drawable.WrappedDrawableApi21 wrappedDrawableApi21 = new androidx.core.graphics.drawable.WrappedDrawableApi21(this, resources);
        return wrappedDrawableApi21;
    }
}
