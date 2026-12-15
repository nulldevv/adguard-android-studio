package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$4 extends AnimatorListenerAdapter {
    final DefaultItemAnimator this$0;
    final ViewPropertyAnimator val$animation;
    final RecyclerView$ViewHolder val$holder;
    final View val$view;

    public DefaultItemAnimator$4(DefaultItemAnimator this$0, RecyclerView$ViewHolder val$holder, ViewPropertyAnimator val$animation, View val$view) {
        this.this$0 = this$0;
        this.val$holder = val$holder;
        this.val$animation = val$animation;
        this.val$view = val$view;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$animation.setListener(null);
        this.val$view.setAlpha(1.0F);
        this.this$0.dispatchRemoveFinished(this.val$holder);
        this.this$0.mRemoveAnimations.remove(this.val$holder);
        this.this$0.dispatchFinishedWhenDone();
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.dispatchRemoveStarting(this.val$holder);
    }
}
