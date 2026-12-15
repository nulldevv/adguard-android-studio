package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

/** ScrollingTabContainerView.java */
public class ScrollingTabContainerView$VisibilityAnimListener extends AnimatorListenerAdapter {
    private boolean mCanceled;
    private int mFinalVisibility;
    final ScrollingTabContainerView this$0;

    public ScrollingTabContainerView$VisibilityAnimListener(ScrollingTabContainerView this$0) {
        this.this$0 = this$0;
        this.mCanceled = false;
    }

    public void onAnimationCancel(Animator animator) {
        this.mCanceled = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.mCanceled) {
            ScrollingTabContainerView scrollingTabContainerView = this.this$0;
            scrollingTabContainerView.mVisibilityAnim = null;
            scrollingTabContainerView.setVisibility(this.mFinalVisibility);
        }
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.setVisibility(0);
        this.mCanceled = false;
    }

    public ScrollingTabContainerView$VisibilityAnimListener withFinalVisibility(ViewPropertyAnimator viewPropertyAnimator, int mFinalVisibility) {
        this.mFinalVisibility = mFinalVisibility;
        this.this$0.mVisibilityAnim = viewPropertyAnimator;
        return this;
    }
}
