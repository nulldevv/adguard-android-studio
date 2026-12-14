package androidx.vectordrawable.graphics.drawable;

/** Animatable2Compat.java */
public interface Animatable2Compat extends android.graphics.drawable.Animatable {
    void clearAnimationCallbacks();

    void registerAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback animationCallback);

    boolean unregisterAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback animationCallback);
}
