package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** FastScroller.java */
class FastScroller$AnimatorListener extends AnimatorListenerAdapter {
    private boolean mCanceled;
    final FastScroller this$0;

    public FastScroller$AnimatorListener(FastScroller this$0) {
        this.this$0 = this$0;
        this.mCanceled = false;
    }

    public void onAnimationCancel(Animator animator) {
        this.mCanceled = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (this.mCanceled) {
            this.mCanceled = false;
        } else {
            if ((Float)this.this$0.mShowHideAnimator.getAnimatedValue() == 0.0F) {
                FastScroller fastScroller = this.this$0;
                fastScroller.mAnimationState = 0;
                fastScroller.setState(0);
            } else {
                FastScroller fastScroller2 = this.this$0;
                fastScroller2.mAnimationState = 2;
                fastScroller2.requestRedraw();
            }
        }
    }
}
