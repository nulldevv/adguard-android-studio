package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** DropdownMenuEndIconDelegate.java */
class DropdownMenuEndIconDelegate$1 extends AnimatorListenerAdapter {
    final DropdownMenuEndIconDelegate this$0;

    public DropdownMenuEndIconDelegate$1(DropdownMenuEndIconDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.refreshIconState();
        DropdownMenuEndIconDelegate.access$000(this.this$0).start();
    }
}
