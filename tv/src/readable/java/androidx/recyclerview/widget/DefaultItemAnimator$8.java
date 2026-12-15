package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$8 extends AnimatorListenerAdapter {
    final DefaultItemAnimator this$0;
    final DefaultItemAnimator$ChangeInfo val$changeInfo;
    final View val$newView;
    final ViewPropertyAnimator val$newViewAnimation;

    public DefaultItemAnimator$8(DefaultItemAnimator this$0, DefaultItemAnimator$ChangeInfo val$changeInfo, ViewPropertyAnimator val$newViewAnimation, View val$newView) {
        this.this$0 = this$0;
        this.val$changeInfo = val$changeInfo;
        this.val$newViewAnimation = val$newViewAnimation;
        this.val$newView = val$newView;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$newViewAnimation.setListener(null);
        this.val$newView.setAlpha(1.0F);
        this.val$newView.setTranslationX(0.0F);
        this.val$newView.setTranslationY(0.0F);
        this.this$0.dispatchChangeFinished(this.val$changeInfo.newHolder, false);
        this.this$0.mChangeAnimations.remove(this.val$changeInfo.newHolder);
        this.this$0.dispatchFinishedWhenDone();
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.dispatchChangeStarting(this.val$changeInfo.newHolder, false);
    }
}
