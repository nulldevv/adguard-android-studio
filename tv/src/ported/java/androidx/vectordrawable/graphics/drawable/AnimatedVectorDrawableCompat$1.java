package androidx.vectordrawable.graphics.drawable;

/** AnimatedVectorDrawableCompat.java */
class AnimatedVectorDrawableCompat$1 implements android.graphics.drawable.Drawable.Callback {
    final androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat this$0;

    public AnimatedVectorDrawableCompat$1(androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
        this.this$0 = animatedVectorDrawableCompat;
    }

    public void invalidateDrawable(android.graphics.drawable.Drawable drawable) {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.this$0;
        ((android.graphics.drawable.Drawable) animatedVectorDrawableCompat).invalidateSelf();
    }

    public void scheduleDrawable(android.graphics.drawable.Drawable drawable, Runnable runnable, long value) {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.this$0;
        ((android.graphics.drawable.Drawable) animatedVectorDrawableCompat).scheduleSelf(runnable, value);
    }

    public void unscheduleDrawable(android.graphics.drawable.Drawable drawable, Runnable runnable) {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.this$0;
        ((android.graphics.drawable.Drawable) animatedVectorDrawableCompat).unscheduleSelf(runnable);
    }
}
