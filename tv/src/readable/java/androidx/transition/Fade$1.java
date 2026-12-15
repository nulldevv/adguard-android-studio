package androidx.transition;

import android.view.View;

/** Fade.java */
class Fade$1 extends TransitionListenerAdapter {
    final Fade this$0;
    final View val$view;

    public Fade$1(Fade this$0, View val$view) {
        this.this$0 = this$0;
        this.val$view = val$view;
    }

    public void onTransitionEnd(Transition transition) {
        ViewUtils.setTransitionAlpha(this.val$view, 1.0F);
        ViewUtils.clearNonTransitionAlpha(this.val$view);
        transition.removeListener(this);
    }
}
