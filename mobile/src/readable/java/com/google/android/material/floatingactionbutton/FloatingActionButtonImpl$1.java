package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$1 extends AnimatorListenerAdapter {
    private boolean cancelled;
    final FloatingActionButtonImpl this$0;
    final boolean val$fromUser;
    final FloatingActionButtonImpl$InternalVisibilityChangedListener val$listener;

    public FloatingActionButtonImpl$1(FloatingActionButtonImpl this$0, boolean val$fromUser, FloatingActionButtonImpl$InternalVisibilityChangedListener val$listener) {
        this.this$0 = this$0;
        this.val$fromUser = val$fromUser;
        this.val$listener = val$listener;
    }

    public void onAnimationCancel(Animator animator) {
        this.cancelled = true;
    }

    public void onAnimationEnd(Animator animator) {
        FloatingActionButtonImpl.access$002(this.this$0, 0);
        FloatingActionButtonImpl.access$102(this.this$0, null);
        if (!this.cancelled) {
            FloatingActionButton floatingActionButton = this.this$0.view;
            boolean flag = this.val$fromUser;
            byte octet;
            if (flag) {
                octet = 8;
            } else {
                octet = 4;
            }

            floatingActionButton.internalSetVisibility(octet, flag);
            FloatingActionButtonImpl$InternalVisibilityChangedListener internalVisibilityChangedListener = this.val$listener;
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.onHidden();
            }
        }
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.view.internalSetVisibility(0, this.val$fromUser);
        FloatingActionButtonImpl.access$002(this.this$0, 1);
        FloatingActionButtonImpl.access$102(this.this$0, animator);
        this.cancelled = false;
    }
}
