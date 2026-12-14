package androidx.core.view;

/** WindowInsetsAnimationCompat.java */
class WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 implements android.animation.ValueAnimator.AnimatorUpdateListener {
    final androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener this$0;
    final androidx.core.view.WindowInsetsAnimationCompat val$anim;
    final int val$animationMask;
    final androidx.core.view.WindowInsetsCompat val$startingInsets;
    final androidx.core.view.WindowInsetsCompat val$targetInsets;
    final android.view.View val$v;

    public WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1(androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener impl21OnApplyWindowInsetsListener, androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat, androidx.core.view.WindowInsetsCompat windowInsetsCompat, androidx.core.view.WindowInsetsCompat windowInsetsCompat2, int value, android.view.View view) {
        this.this$0 = impl21OnApplyWindowInsetsListener;
        this.val$anim = windowInsetsAnimationCompat;
        this.val$targetInsets = windowInsetsCompat;
        this.val$startingInsets = windowInsetsCompat2;
        this.val$animationMask = value;
        this.val$v = view;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat = this.val$anim;
        float value = valueAnimator.getAnimatedFraction();
        windowInsetsAnimationCompat.setFraction(value);
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = this.val$targetInsets;
        androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = this.val$startingInsets;
        androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = this.val$anim;
        float value2 = windowInsetsAnimationCompat2.getInterpolatedFraction();
        int value3 = this.val$animationMask;
        androidx.core.view.WindowInsetsCompat windowInsetsCompat3 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.interpolateInsets(windowInsetsCompat, windowInsetsCompat2, value2, value3);
        androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat3 = this.val$anim;
        java.util.List list = java.util.Collections.singletonList((Object) windowInsetsAnimationCompat3);
        android.view.View view = this.val$v;
        androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnProgress(view, windowInsetsCompat3, list);
    }
}
