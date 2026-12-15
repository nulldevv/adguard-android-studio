package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$6 extends AnimatorListenerAdapter {
    final DefaultItemAnimator this$0;
    final ViewPropertyAnimator val$animation;
    final int val$deltaX;
    final int val$deltaY;
    final RecyclerView$ViewHolder val$holder;
    final View val$view;

    public DefaultItemAnimator$6(DefaultItemAnimator this$0, RecyclerView$ViewHolder val$holder, int val$deltaX, View val$view, int val$deltaY, ViewPropertyAnimator val$animation) {
        this.this$0 = this$0;
        this.val$holder = val$holder;
        this.val$deltaX = val$deltaX;
        this.val$view = val$view;
        this.val$deltaY = val$deltaY;
        this.val$animation = val$animation;
    }

    public void onAnimationCancel(Animator animator) {
        if (this.val$deltaX != 0) {
            this.val$view.setTranslationX(0.0F);
        }

        if (this.val$deltaY != 0) {
            this.val$view.setTranslationY(0.0F);
        }
    }

    public void onAnimationEnd(Animator animator) {
        this.val$animation.setListener(null);
        this.this$0.dispatchMoveFinished(this.val$holder);
        this.this$0.mMoveAnimations.remove(this.val$holder);
        this.this$0.dispatchFinishedWhenDone();
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.dispatchMoveStarting(this.val$holder);
    }
}
