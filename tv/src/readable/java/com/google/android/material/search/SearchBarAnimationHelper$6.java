package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** SearchBarAnimationHelper.java */
class SearchBarAnimationHelper$6 extends AnimatorListenerAdapter {
    final SearchBarAnimationHelper this$0;
    final SearchBar val$searchBar;

    public SearchBarAnimationHelper$6(SearchBarAnimationHelper this$0, SearchBar val$searchBar) {
        this.this$0 = this$0;
        this.val$searchBar = val$searchBar;
    }

    public void onAnimationEnd(Animator animator) {
        this.val$searchBar.setVisibility(0);
        SearchBarAnimationHelper.access$302(this.this$0, false);
    }

    public void onAnimationStart(Animator animator) {
        this.val$searchBar.stopOnLoadAnimation();
    }
}
