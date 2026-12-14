package androidx.navigation.fragment;

/** AbstractListDetailFragment.kt */
final class AbstractListDetailFragment$InnerOnBackPressedCallback extends androidx.activity.OnBackPressedCallback implements androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener {
    private final androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout;

    public AbstractListDetailFragment$InnerOnBackPressedCallback(androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout) {
        super(true);
        kotlin.jvm.internal.p.f((Object) slidingPaneLayout, "slidingPaneLayout");
        this.slidingPaneLayout = slidingPaneLayout;
        slidingPaneLayout.addPanelSlideListener((androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener) this);
    }

    public void handleOnBackPressed() {
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout2 = this.slidingPaneLayout;
        slidingPaneLayout2.closePane();
    }

    public void onPanelClosed(android.view.View panel) {
        kotlin.jvm.internal.p.f((Object) panel, "panel");
        this.setEnabled(false);
    }

    public void onPanelOpened(android.view.View panel) {
        kotlin.jvm.internal.p.f((Object) panel, "panel");
        this.setEnabled(true);
    }

    public void onPanelSlide(android.view.View panel, float value) {
        kotlin.jvm.internal.p.f((Object) panel, "panel");
    }
}
