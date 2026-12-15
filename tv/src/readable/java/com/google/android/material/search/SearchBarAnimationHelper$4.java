package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** SearchBarAnimationHelper.java */
class SearchBarAnimationHelper$4 extends AnimatorListenerAdapter {
    final SearchBarAnimationHelper this$0;
    final SearchBar val$searchBar;

    public SearchBarAnimationHelper$4(SearchBarAnimationHelper this$0, SearchBar val$searchBar) {
        this.this$0 = this$0;
        this.val$searchBar = val$searchBar;
    }

    public void onAnimationEnd(Animator animator) {
        SearchBarAnimationHelper.access$102(this.this$0, false);
    }

    public void onAnimationStart(Animator animator) {
        this.val$searchBar.setVisibility(4);
    }
}
