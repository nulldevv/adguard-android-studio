package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** ViewPropertyAnimatorCompat.java */
class ViewPropertyAnimatorCompat$1 extends AnimatorListenerAdapter {
    final ViewPropertyAnimatorCompat this$0;
    final ViewPropertyAnimatorListener val$listener;
    final View val$view;

    public ViewPropertyAnimatorCompat$1(ViewPropertyAnimatorCompat this$0, ViewPropertyAnimatorListener val$listener, View val$view) {
        this.this$0 = this$0;
        this.val$listener = val$listener;
        this.val$view = val$view;
    }

    public void onAnimationCancel(Animator animator) {
        this.val$listener.onAnimationCancel(this.val$view);
    }

    public void onAnimationEnd(Animator animator) {
        this.val$listener.onAnimationEnd(this.val$view);
    }

    public void onAnimationStart(Animator animator) {
        this.val$listener.onAnimationStart(this.val$view);
    }
}
