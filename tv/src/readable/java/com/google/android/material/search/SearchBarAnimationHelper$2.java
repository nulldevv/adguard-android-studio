package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/** SearchBarAnimationHelper.java */
class SearchBarAnimationHelper$2 extends AnimatorListenerAdapter {
    final SearchBarAnimationHelper this$0;
    final View val$centerView;
    final Animator val$secondaryViewAnimator;

    public SearchBarAnimationHelper$2(SearchBarAnimationHelper this$0, View val$centerView, Animator val$secondaryViewAnimator) {
        this.this$0 = this$0;
        this.val$centerView = val$centerView;
        this.val$secondaryViewAnimator = val$secondaryViewAnimator;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$centerView.setVisibility(8);
        this.val$secondaryViewAnimator.start();
    }
}
