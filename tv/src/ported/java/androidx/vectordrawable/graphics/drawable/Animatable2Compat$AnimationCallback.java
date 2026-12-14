package androidx.vectordrawable.graphics.drawable;

/** Animatable2Compat.java */
public abstract class Animatable2Compat$AnimationCallback {
    android.graphics.drawable.Animatable2.AnimationCallback mPlatformCallback;

    public Animatable2Compat$AnimationCallback() {}

    public android.graphics.drawable.Animatable2.AnimationCallback getPlatformCallback() {
        android.graphics.drawable.Animatable2.AnimationCallback animationCallback = this.mPlatformCallback;
        if (animationCallback != null) {
            return this.mPlatformCallback;
        }
        androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1 item = new androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1(this);
        this.mPlatformCallback = item;
        return this.mPlatformCallback;
    }

    public void onAnimationEnd(android.graphics.drawable.Drawable drawable) {

    }

    public void onAnimationStart(android.graphics.drawable.Drawable drawable) {

    }
}
