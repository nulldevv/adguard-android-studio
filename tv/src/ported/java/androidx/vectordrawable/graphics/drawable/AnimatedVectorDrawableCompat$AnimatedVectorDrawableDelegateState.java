package androidx.vectordrawable.graphics.drawable;

/** AnimatedVectorDrawableCompat.java */
class AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState extends android.graphics.drawable.Drawable.ConstantState {
    private final android.graphics.drawable.Drawable.ConstantState mDelegateState;

    public AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState(android.graphics.drawable.Drawable.ConstantState constantState) {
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
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat();
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        android.graphics.drawable.Drawable drawable = constantState.newDrawable();
        ((androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) animatedVectorDrawableCompat).mDelegateDrawable = drawable;
        android.graphics.drawable.Drawable.Callback callback = animatedVectorDrawableCompat.mCallback;
        drawable.setCallback(callback);
        return animatedVectorDrawableCompat;
    }

    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat();
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        android.graphics.drawable.Drawable drawable = constantState.newDrawable(resources);
        ((androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) animatedVectorDrawableCompat).mDelegateDrawable = drawable;
        android.graphics.drawable.Drawable.Callback callback = animatedVectorDrawableCompat.mCallback;
        drawable.setCallback(callback);
        return animatedVectorDrawableCompat;
    }

    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources, android.content.res.Resources.Theme theme) {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat();
        android.graphics.drawable.Drawable.ConstantState constantState = this.mDelegateState;
        android.graphics.drawable.Drawable drawable = constantState.newDrawable(resources, theme);
        ((androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) animatedVectorDrawableCompat).mDelegateDrawable = drawable;
        android.graphics.drawable.Drawable.Callback callback = animatedVectorDrawableCompat.mCallback;
        drawable.setCallback(callback);
        return animatedVectorDrawableCompat;
    }
}
