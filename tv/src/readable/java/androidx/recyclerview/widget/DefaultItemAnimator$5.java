package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$5 extends AnimatorListenerAdapter {
    final DefaultItemAnimator this$0;
    final ViewPropertyAnimator val$animation;
    final RecyclerView$ViewHolder val$holder;
    final View val$view;

    public DefaultItemAnimator$5(DefaultItemAnimator this$0, RecyclerView$ViewHolder val$holder, View val$view, ViewPropertyAnimator val$animation) {
        this.this$0 = this$0;
        this.val$holder = val$holder;
        this.val$view = val$view;
        this.val$animation = val$animation;
    }

    public void onAnimationCancel(Animator animator) {
        this.val$view.setAlpha(1.0F);
    }

    public void onAnimationEnd(Animator animator) {
        this.val$animation.setListener(null);
        this.this$0.dispatchAddFinished(this.val$holder);
        this.this$0.mAddAnimations.remove(this.val$holder);
        this.this$0.dispatchFinishedWhenDone();
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.dispatchAddStarting(this.val$holder);
    }
}
