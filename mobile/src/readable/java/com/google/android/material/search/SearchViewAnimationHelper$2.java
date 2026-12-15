package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchView$TransitionState;

/** SearchViewAnimationHelper.java */
class SearchViewAnimationHelper$2 extends AnimatorListenerAdapter {
    final SearchViewAnimationHelper this$0;

    public SearchViewAnimationHelper$2(SearchViewAnimationHelper this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        SearchViewAnimationHelper.access$100(this.this$0).setVisibility(8);
        if (!SearchViewAnimationHelper.access$000(this.this$0).isAdjustNothingSoftInputMode()) {
            SearchViewAnimationHelper.access$000(this.this$0).clearFocusAndHideKeyboard();
        }

        SearchViewAnimationHelper.access$000(this.this$0).setTransitionState(SearchView$TransitionState.HIDDEN);
    }

    public void onAnimationStart(Animator animator) {
        SearchViewAnimationHelper.access$000(this.this$0).setTransitionState(SearchView$TransitionState.HIDING);
    }
}
