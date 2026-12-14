package androidx.core.view;

/** R8$$SyntheticClass */
public final class I implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final androidx.core.view.ViewPropertyAnimatorUpdateListener a;
    public final android.view.View b;

    public I(androidx.core.view.ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener, android.view.View view) {
        this.a = viewPropertyAnimatorUpdateListener;
        this.b = view;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        androidx.core.view.ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener = this.a;
        android.view.View view = this.b;
        androidx.core.view.ViewPropertyAnimatorCompat.a(viewPropertyAnimatorUpdateListener, view, valueAnimator);
    }
}
