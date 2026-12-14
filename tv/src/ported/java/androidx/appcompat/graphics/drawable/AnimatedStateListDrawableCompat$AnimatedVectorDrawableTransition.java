package androidx.appcompat.graphics.drawable;

/** AnimatedStateListDrawableCompat.java */
class AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition extends androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition {
    private final androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat mAvd;

    public AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition(androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
        super((androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$1) null);
        this.mAvd = animatedVectorDrawableCompat;
    }

    public void start() {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.mAvd;
        animatedVectorDrawableCompat.start();
    }

    public void stop() {
        androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.mAvd;
        animatedVectorDrawableCompat.stop();
    }
}
