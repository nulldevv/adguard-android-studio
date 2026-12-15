package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** SearchViewAnimationHelper.java */
class SearchViewAnimationHelper$5 extends AnimatorListenerAdapter {
    final SearchViewAnimationHelper this$0;
    final boolean val$show;

    public SearchViewAnimationHelper$5(SearchViewAnimationHelper this$0, boolean val$show) {
        this.this$0 = this$0;
        this.val$show = val$show;
    }

    public void onAnimationEnd(Animator animator) {
        SearchViewAnimationHelper searchViewAnimationHelper = this.this$0;
        float amount;
        if (this.val$show) {
            amount = 1.0F;
        } else {
            amount = 0.0F;
        }

        SearchViewAnimationHelper.access$200(searchViewAnimationHelper, amount);
        if (this.val$show) {
            SearchViewAnimationHelper.access$100(this.this$0).resetClipBoundsAndCornerRadius();
        }
    }

    public void onAnimationStart(Animator animator) {
        SearchViewAnimationHelper searchViewAnimationHelper = this.this$0;
        float amount;
        if (this.val$show) {
            amount = 0.0F;
        } else {
            amount = 1.0F;
        }

        SearchViewAnimationHelper.access$200(searchViewAnimationHelper, amount);
    }
}
