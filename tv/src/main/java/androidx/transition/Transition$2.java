package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.collection.ArrayMap;

/** Transition.java */
class Transition$2 extends AnimatorListenerAdapter {
    final Transition this$0;
    final ArrayMap val$runningAnimators;

    public Transition$2(Transition this$0, ArrayMap val$runningAnimators) {
        this.this$0 = this$0;
        this.val$runningAnimators = val$runningAnimators;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$runningAnimators.remove(animator);
        this.this$0.mCurrentAnimators.remove(animator);
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.mCurrentAnimators.add(animator);
    }
}
