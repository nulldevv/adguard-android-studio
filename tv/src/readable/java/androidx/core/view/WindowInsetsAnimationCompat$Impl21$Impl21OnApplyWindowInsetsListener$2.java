package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.WindowInsetsAnimationCompat$Impl21;
import androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener;

/** WindowInsetsAnimationCompat.java */
class WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 extends AnimatorListenerAdapter {
    final WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener this$0;
    final WindowInsetsAnimationCompat val$anim;
    final View val$v;

    public WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2(
        WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener var1, WindowInsetsAnimationCompat var2, View var3
    ) {
        this.this$0 = var1;
        this.val$anim = var2;
        this.val$v = var3;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$anim.setFraction(1.0F);
        WindowInsetsAnimationCompat$Impl21.dispatchOnEnd(this.val$v, this.val$anim);
    }
}
