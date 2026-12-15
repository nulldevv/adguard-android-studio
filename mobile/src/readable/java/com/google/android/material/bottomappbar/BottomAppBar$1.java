package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BottomAppBar.java */
class BottomAppBar$1 extends AnimatorListenerAdapter {
    final BottomAppBar this$0;

    public BottomAppBar$1(BottomAppBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationStart(Animator animator) {
        if (!BottomAppBar.access$000(this.this$0)) {
            BottomAppBar bottomAppBar = this.this$0;
            BottomAppBar.access$300(bottomAppBar, BottomAppBar.access$100(bottomAppBar), BottomAppBar.access$200(this.this$0));
        }
    }
}
