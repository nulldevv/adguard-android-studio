package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BottomAppBar.java */
class BottomAppBar$6 extends AnimatorListenerAdapter {
    final BottomAppBar this$0;

    public BottomAppBar$6(BottomAppBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        BottomAppBar.access$1700(this.this$0);
        BottomAppBar.access$002(this.this$0, false);
        BottomAppBar.access$2002(this.this$0, null);
    }

    public void onAnimationStart(Animator animator) {
        BottomAppBar.access$1600(this.this$0);
    }
}
