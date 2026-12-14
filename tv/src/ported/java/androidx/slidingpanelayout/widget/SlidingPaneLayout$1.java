package androidx.slidingpanelayout.widget;

/** SlidingPaneLayout.java */
class SlidingPaneLayout$1 implements androidx.slidingpanelayout.widget.FoldingFeatureObserver$OnFoldingFeatureChangeListener {
    final androidx.slidingpanelayout.widget.SlidingPaneLayout this$0;

    public SlidingPaneLayout$1(androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout) {
        this.this$0 = slidingPaneLayout;
    }

    public void onFoldingFeatureChange(androidx.window.layout.FoldingFeature foldingFeature) {
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout = this.this$0;
        slidingPaneLayout.mFoldingFeature = foldingFeature;
        androidx.transition.ChangeBounds changeBounds = new androidx.transition.ChangeBounds();
        ((androidx.transition.Transition) changeBounds).setDuration(300L);
        android.view.animation.Interpolator interpolator = androidx.core.view.animation.PathInterpolatorCompat.create(0.20000000298023224f, 0.0f, 0.0f, 1.0f);
        ((androidx.transition.Transition) changeBounds).setInterpolator((android.animation.TimeInterpolator) interpolator);
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout2 = this.this$0;
        androidx.transition.TransitionManager.beginDelayedTransition((android.view.ViewGroup) slidingPaneLayout2, (androidx.transition.Transition) changeBounds);
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout3 = this.this$0;
        ((android.view.View) slidingPaneLayout3).requestLayout();
    }
}
