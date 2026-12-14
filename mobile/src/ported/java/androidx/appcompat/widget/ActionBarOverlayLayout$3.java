package androidx.appcompat.widget;

/** ActionBarOverlayLayout.java */
class ActionBarOverlayLayout$3 implements Runnable {
    final androidx.appcompat.widget.ActionBarOverlayLayout this$0;

    public ActionBarOverlayLayout$3(androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout) {
        this.this$0 = actionBarOverlayLayout;
    }

    public void run() {
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout = this.this$0;
        actionBarOverlayLayout.haltActionBarHideOffsetAnimations();
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout2 = this.this$0;
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = actionBarOverlayLayout2.mActionBarTop;
        android.view.ViewPropertyAnimator viewPropertyAnimator = ((android.view.View) actionBarContainer).animate();
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout3 = this.this$0;
        androidx.appcompat.widget.ActionBarContainer actionBarContainer2 = actionBarOverlayLayout3.mActionBarTop;
        int value = ((android.view.View) actionBarContainer2).getHeight();
        int value2 = -value;
        float value3 = (float) value2;
        android.view.ViewPropertyAnimator viewPropertyAnimator2 = viewPropertyAnimator.translationY(value3);
        androidx.appcompat.widget.ActionBarOverlayLayout actionBarOverlayLayout4 = this.this$0;
        android.animation.AnimatorListenerAdapter animatorListenerAdapter = actionBarOverlayLayout4.mTopAnimatorListener;
        android.view.ViewPropertyAnimator viewPropertyAnimator3 = viewPropertyAnimator2.setListener((android.animation.Animator.AnimatorListener) animatorListenerAdapter);
        actionBarOverlayLayout2.mCurrentActionBarTopAnimator = viewPropertyAnimator3;
    }
}
