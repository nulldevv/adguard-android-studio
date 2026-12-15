package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$7 extends AnimatorListenerAdapter {
    final DefaultItemAnimator this$0;
    final DefaultItemAnimator$ChangeInfo val$changeInfo;
    final ViewPropertyAnimator val$oldViewAnim;
    final View val$view;

    public DefaultItemAnimator$7(DefaultItemAnimator this$0, DefaultItemAnimator$ChangeInfo val$changeInfo, ViewPropertyAnimator val$oldViewAnim, View val$view) {
        this.this$0 = this$0;
        this.val$changeInfo = val$changeInfo;
        this.val$oldViewAnim = val$oldViewAnim;
        this.val$view = val$view;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$oldViewAnim.setListener(null);
        this.val$view.setAlpha(1.0F);
        this.val$view.setTranslationX(0.0F);
        this.val$view.setTranslationY(0.0F);
        this.this$0.dispatchChangeFinished(this.val$changeInfo.oldHolder, true);
        this.this$0.mChangeAnimations.remove(this.val$changeInfo.oldHolder);
        this.this$0.dispatchFinishedWhenDone();
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.dispatchChangeStarting(this.val$changeInfo.oldHolder, true);
    }
}
