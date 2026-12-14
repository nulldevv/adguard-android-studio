package androidx.vectordrawable.graphics.drawable;

/** VectorDrawableCompat.java */
class VectorDrawableCompat$VectorDrawableDelegateState extends android.graphics.drawable.Drawable.ConstantState {
    private final android.graphics.drawable.Drawable.ConstantState mDelegateState;

    public VectorDrawableCompat$VectorDrawableDelegateState(android.graphics.drawable.Drawable.ConstantState constantState) {
        super();
        this.mDelegateState = constantState;
    }

    public boolean canApplyTheme() {
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        return constantState.canApplyTheme();
    }

    public int getChangingConfigurations() {
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        return constantState.getChangingConfigurations();
    }

    public android.graphics.drawable.Drawable newDrawable() {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat vectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat();
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        android.graphics.drawable.Drawable drawable = constantState.newDrawable();
        android.graphics.drawable.VectorDrawable vectorDrawable = (android.graphics.drawable.VectorDrawable) drawable;
        ((androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) vectorDrawableCompat).mDelegateDrawable = vectorDrawable;
        return vectorDrawableCompat;
    }

    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat vectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat();
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        android.graphics.drawable.Drawable drawable = constantState.newDrawable(resources);
        android.graphics.drawable.VectorDrawable vectorDrawable = (android.graphics.drawable.VectorDrawable) drawable;
        ((androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) vectorDrawableCompat).mDelegateDrawable = vectorDrawable;
        return vectorDrawableCompat;
    }

    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources, android.content.res.Resources.Theme theme) {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat vectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat();
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        android.graphics.drawable.Drawable drawable = constantState.newDrawable(resources, theme);
        android.graphics.drawable.VectorDrawable vectorDrawable = (android.graphics.drawable.VectorDrawable) drawable;
        ((androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) vectorDrawableCompat).mDelegateDrawable = vectorDrawable;
        return vectorDrawableCompat;
    }
}
