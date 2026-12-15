package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** LinearIndeterminateContiguousAnimatorDelegate.java */
class LinearIndeterminateContiguousAnimatorDelegate$1 extends AnimatorListenerAdapter {
    final LinearIndeterminateContiguousAnimatorDelegate this$0;

    public LinearIndeterminateContiguousAnimatorDelegate$1(LinearIndeterminateContiguousAnimatorDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate = this.this$0;
        LinearIndeterminateContiguousAnimatorDelegate.access$002(
            linearIndeterminateContiguousAnimatorDelegate,
            (LinearIndeterminateContiguousAnimatorDelegate.access$000(linearIndeterminateContiguousAnimatorDelegate) + 1)
                % LinearIndeterminateContiguousAnimatorDelegate.access$100(this.this$0).indicatorColors.length
        );
        LinearIndeterminateContiguousAnimatorDelegate.access$202(this.this$0, true);
    }
}
