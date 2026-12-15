package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** Transition.java */
class Transition$3 extends AnimatorListenerAdapter {
    final Transition this$0;

    public Transition$3(Transition this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.end();
        animator.removeListener(this);
    }
}
