package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;

/** BottomAppBar.java */
class BottomAppBar$7 extends AnimatorListenerAdapter {
    public boolean cancelled;
    final BottomAppBar this$0;
    final ActionMenuView val$actionMenuView;
    final boolean val$targetAttached;
    final int val$targetMode;

    public BottomAppBar$7(BottomAppBar this$0, ActionMenuView val$actionMenuView, int val$targetMode, boolean val$targetAttached) {
        this.this$0 = this$0;
        this.val$actionMenuView = val$actionMenuView;
        this.val$targetMode = val$targetMode;
        this.val$targetAttached = val$targetAttached;
    }

    public void onAnimationCancel(Animator animator) {
        this.cancelled = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.cancelled) {
            boolean flag = BottomAppBar.access$2100(this.this$0) != 0;

            BottomAppBar bottomAppBar = this.this$0;
            bottomAppBar.replaceMenu(BottomAppBar.access$2100(bottomAppBar));
            BottomAppBar.access$2200(this.this$0, this.val$actionMenuView, this.val$targetMode, this.val$targetAttached, flag);
        }
    }
}
