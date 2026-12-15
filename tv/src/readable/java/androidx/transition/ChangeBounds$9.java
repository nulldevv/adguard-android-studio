package androidx.transition;

import android.view.ViewGroup;

/** ChangeBounds.java */
class ChangeBounds$9 extends TransitionListenerAdapter {
    boolean mCanceled;
    final ChangeBounds this$0;
    final ViewGroup val$parent;

    public ChangeBounds$9(ChangeBounds this$0, ViewGroup val$parent) {
        this.this$0 = this$0;
        this.val$parent = val$parent;
        this.mCanceled = false;
    }

    public void onTransitionCancel(Transition transition) {
        ViewGroupUtils.suppressLayout(this.val$parent, false);
        this.mCanceled = true;
    }

    public void onTransitionEnd(Transition transition) {
        if (!this.mCanceled) {
            ViewGroupUtils.suppressLayout(this.val$parent, false);
        }

        transition.removeListener(this);
    }

    public void onTransitionPause(Transition transition) {
        ViewGroupUtils.suppressLayout(this.val$parent, false);
    }

    public void onTransitionResume(Transition transition) {
        ViewGroupUtils.suppressLayout(this.val$parent, true);
    }
}
