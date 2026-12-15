package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/** IndicatorViewController.java */
class IndicatorViewController$1 extends AnimatorListenerAdapter {
    final IndicatorViewController this$0;
    final int val$captionToHide;
    final int val$captionToShow;
    final TextView val$captionViewToHide;
    final TextView val$captionViewToShow;

    public IndicatorViewController$1(IndicatorViewController this$0, int val$captionToShow, TextView val$captionViewToHide, int val$captionToHide, TextView val$captionViewToShow) {
        this.this$0 = this$0;
        this.val$captionToShow = val$captionToShow;
        this.val$captionViewToHide = val$captionViewToHide;
        this.val$captionToHide = val$captionToHide;
        this.val$captionViewToShow = val$captionViewToShow;
    }

    public void onAnimationEnd(Animator animator) {
        IndicatorViewController.access$002(this.this$0, this.val$captionToShow);
        IndicatorViewController.access$102(this.this$0, null);
        TextView textView = this.val$captionViewToHide;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.val$captionToHide == 1 && IndicatorViewController.access$200(this.this$0) != null) {
                IndicatorViewController.access$200(this.this$0).setText(null);
            }
        }

        TextView textView2 = this.val$captionViewToShow;
        if (textView2 != null) {
            textView2.setTranslationY(0.0F);
            this.val$captionViewToShow.setAlpha(1.0F);
        }
    }

    public void onAnimationStart(Animator animator) {
        TextView textView = this.val$captionViewToShow;
        if (textView != null) {
            textView.setVisibility(0);
            this.val$captionViewToShow.setAlpha(0.0F);
        }
    }
}
