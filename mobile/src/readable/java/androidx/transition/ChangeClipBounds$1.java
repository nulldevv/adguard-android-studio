package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.ViewCompat;

/** ChangeClipBounds.java */
class ChangeClipBounds$1 extends AnimatorListenerAdapter {
    final ChangeClipBounds this$0;
    final View val$endView;

    public ChangeClipBounds$1(ChangeClipBounds this$0, View val$endView) {
        this.this$0 = this$0;
        this.val$endView = val$endView;
    }

    public void onAnimationEnd(Animator animator) {
        ViewCompat.setClipBounds(this.val$endView, null);
    }
}
