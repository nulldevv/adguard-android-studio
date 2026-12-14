package androidx.preference;

/** PreferenceHeaderFragmentCompat.kt */
final class PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback extends androidx.activity.OnBackPressedCallback implements androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener {
    private final androidx.preference.PreferenceHeaderFragmentCompat caller;

    public PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback(androidx.preference.PreferenceHeaderFragmentCompat caller) {
        super(true);
        kotlin.jvm.internal.p.f((Object) caller, "caller");
        this.caller = caller;
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout = caller.getSlidingPaneLayout();
        slidingPaneLayout.addPanelSlideListener((androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener) this);
    }

    public void handleOnBackPressed() {
        androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat = this.caller;
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout = preferenceHeaderFragmentCompat.getSlidingPaneLayout();
        slidingPaneLayout.closePane();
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
