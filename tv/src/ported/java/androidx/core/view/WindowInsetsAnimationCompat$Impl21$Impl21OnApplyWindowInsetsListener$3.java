package androidx.core.view;

/** WindowInsetsAnimationCompat.java */
class WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 implements Runnable {
    final androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener this$0;
    final androidx.core.view.WindowInsetsAnimationCompat val$anim;
    final androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat val$animationBounds;
    final android.animation.ValueAnimator val$animator;
    final android.view.View val$v;

    public WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3(androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener impl21OnApplyWindowInsetsListener, android.view.View view, androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat, androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat boundsCompat, android.animation.ValueAnimator valueAnimator) {
        this.this$0 = impl21OnApplyWindowInsetsListener;
        this.val$v = view;
        this.val$anim = windowInsetsAnimationCompat;
        this.val$animationBounds = boundsCompat;
        this.val$animator = valueAnimator;
    }

    public void run() {
        android.view.View view = this.val$v;
        androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat = this.val$anim;
        androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat boundsCompat = this.val$animationBounds;
        androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnStart(view, windowInsetsAnimationCompat, boundsCompat);
        android.animation.ValueAnimator valueAnimator = this.val$animator;
        valueAnimator.start();
    }
}
