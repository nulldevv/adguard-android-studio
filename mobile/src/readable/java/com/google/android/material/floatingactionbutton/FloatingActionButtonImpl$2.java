package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$2 extends AnimatorListenerAdapter {
    final FloatingActionButtonImpl this$0;
    final boolean val$fromUser;
    final FloatingActionButtonImpl$InternalVisibilityChangedListener val$listener;

    public FloatingActionButtonImpl$2(FloatingActionButtonImpl this$0, boolean val$fromUser, FloatingActionButtonImpl$InternalVisibilityChangedListener val$listener) {
        this.this$0 = this$0;
        this.val$fromUser = val$fromUser;
        this.val$listener = val$listener;
    }

    public void onAnimationEnd(Animator animator) {
        FloatingActionButtonImpl.access$002(this.this$0, 0);
        FloatingActionButtonImpl.access$102(this.this$0, null);
        FloatingActionButtonImpl$InternalVisibilityChangedListener internalVisibilityChangedListener = this.val$listener;
        if (internalVisibilityChangedListener != null) {
            internalVisibilityChangedListener.onShown();
        }
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.view.internalSetVisibility(0, this.val$fromUser);
        FloatingActionButtonImpl.access$002(this.this$0, 2);
        FloatingActionButtonImpl.access$102(this.this$0, animator);
    }
}
