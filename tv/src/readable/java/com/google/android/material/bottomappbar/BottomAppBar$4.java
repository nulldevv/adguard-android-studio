package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BottomAppBar.java */
class BottomAppBar$4 extends AnimatorListenerAdapter {
    final BottomAppBar this$0;

    public BottomAppBar$4(BottomAppBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        BottomAppBar.access$1700(this.this$0);
        BottomAppBar.access$1802(this.this$0, null);
    }

    public void onAnimationStart(Animator animator) {
        BottomAppBar.access$1600(this.this$0);
    }
}
