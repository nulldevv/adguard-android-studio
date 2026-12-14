package androidx.appcompat.widget;

/** ActionBarOverlayLayout.java */
class ActionBarOverlayLayout$2 implements Runnable {
    final androidx.appcompat.widget.ActionBarOverlayLayout this$0;

    public ActionBarOverlayLayout$2(androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout) {
        this.this$0 = actionBarOverlayLayout;
    }

    public void run() {
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout = this.this$0;
        actionBarOverlayLayout.haltActionBarHideOffsetAnimations();
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout2 = this.this$0;
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = actionBarOverlayLayout2.mActionBarTop;
        android.view.ViewPropertyAnimator viewPropertyAnimator = ((android.view.View) actionBarContainer).animate();
        android.view.ViewPropertyAnimator viewPropertyAnimator2 = viewPropertyAnimator.translationY(0.0f);
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout3 = this.this$0;
        android.animation.AnimatorListenerAdapter animatorListenerAdapter = actionBarOverlayLayout3.mTopAnimatorListener;
        android.view.ViewPropertyAnimator viewPropertyAnimator3 = viewPropertyAnimator2.setListener((android.animation.Animator.AnimatorListener) animatorListenerAdapter);
        actionBarOverlayLayout2.mCurrentActionBarTopAnimator = viewPropertyAnimator3;
    }
}
