package androidx.appcompat.graphics.drawable;

/** AnimatedStateListDrawableCompat.java */
class AnimatedStateListDrawableCompat$AnimatableTransition extends androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition {
    private final android.graphics.drawable.Animatable mA;

    public AnimatedStateListDrawableCompat$AnimatableTransition(android.graphics.drawable.Animatable animatable) {
        super((androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$1) null);
        this.mA = animatable;
    }

    public void start() {
        android.graphics.drawable.Animatable animatable = this.mA;
        animatable.start();
    }

    public void stop() {
        android.graphics.drawable.Animatable animatable = this.mA;
        animatable.stop();
    }
}
