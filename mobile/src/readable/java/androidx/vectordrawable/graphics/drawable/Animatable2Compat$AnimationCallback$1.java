package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Animatable2.AnimationCallback;

/** Animatable2Compat.java */
class Animatable2Compat$AnimationCallback$1 extends AnimationCallback {
    final androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback this$0;

    public Animatable2Compat$AnimationCallback$1(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Drawable drawable) {
        this.this$0.onAnimationEnd(drawable);
    }

    public void onAnimationStart(Drawable drawable) {
        this.this$0.onAnimationStart(drawable);
    }
}
