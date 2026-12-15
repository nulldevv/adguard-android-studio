package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/** BottomAppBar.java */
class BottomAppBar$9 extends AnimatorListenerAdapter {
    final BottomAppBar this$0;

    public BottomAppBar$9(BottomAppBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationStart(Animator animator) {
        this.this$0.fabAnimationListener.onAnimationStart(animator);
        FloatingActionButton floatingActionButton = BottomAppBar.access$2300(this.this$0);
        if (floatingActionButton != null) {
            floatingActionButton.setTranslationX(BottomAppBar.access$2400(this.this$0));
        }
    }
}
