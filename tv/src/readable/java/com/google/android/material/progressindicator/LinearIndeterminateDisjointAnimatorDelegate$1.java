package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** LinearIndeterminateDisjointAnimatorDelegate.java */
class LinearIndeterminateDisjointAnimatorDelegate$1 extends AnimatorListenerAdapter {
    final LinearIndeterminateDisjointAnimatorDelegate this$0;

    public LinearIndeterminateDisjointAnimatorDelegate$1(LinearIndeterminateDisjointAnimatorDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = this.this$0;
        LinearIndeterminateDisjointAnimatorDelegate.access$002(
            linearIndeterminateDisjointAnimatorDelegate,
            (LinearIndeterminateDisjointAnimatorDelegate.access$000(linearIndeterminateDisjointAnimatorDelegate) + 1)
                % LinearIndeterminateDisjointAnimatorDelegate.access$100(this.this$0).indicatorColors.length
        );
        LinearIndeterminateDisjointAnimatorDelegate.access$202(this.this$0, true);
    }
}
