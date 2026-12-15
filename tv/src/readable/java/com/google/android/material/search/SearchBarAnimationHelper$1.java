package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** SearchBarAnimationHelper.java */
class SearchBarAnimationHelper$1 extends AnimatorListenerAdapter {
    final SearchBarAnimationHelper this$0;

    public SearchBarAnimationHelper$1(SearchBarAnimationHelper this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        SearchBarAnimationHelper.access$000(this.this$0, new h());
    }
}
