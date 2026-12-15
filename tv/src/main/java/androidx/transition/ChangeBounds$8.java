package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;

/** ChangeBounds.java */
class ChangeBounds$8 extends AnimatorListenerAdapter {
    private boolean mIsCanceled;
    final ChangeBounds this$0;
    final int val$endBottom;
    final int val$endLeft;
    final int val$endRight;
    final int val$endTop;
    final Rect val$finalClip;
    final View val$view;

    public ChangeBounds$8(ChangeBounds this$0, View val$view, Rect val$finalClip, int val$endLeft, int val$endTop, int val$endRight, int val$endBottom) {
        this.this$0 = this$0;
        this.val$view = val$view;
        this.val$finalClip = val$finalClip;
        this.val$endLeft = val$endLeft;
        this.val$endTop = val$endTop;
        this.val$endRight = val$endRight;
        this.val$endBottom = val$endBottom;
    }

    public void onAnimationCancel(Animator animator) {
        this.mIsCanceled = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.mIsCanceled) {
            ViewCompat.setClipBounds(this.val$view, this.val$finalClip);
            ViewUtils.setLeftTopRightBottom(this.val$view, this.val$endLeft, this.val$endTop, this.val$endRight, this.val$endBottom);
        }
    }
}
