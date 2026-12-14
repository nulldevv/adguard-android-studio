package androidx.preference;

/** View.kt */
public final class PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1 implements android.view.View.OnLayoutChangeListener {
    final androidx.preference.PreferenceHeaderFragmentCompat this$0;

    public PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1(androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat) {
        this.this$0 = preferenceHeaderFragmentCompat;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat = this.this$0;
        androidx.activity.OnBackPressedCallback onBackPressedCallback = androidx.preference.PreferenceHeaderFragmentCompat.access$getOnBackPressedCallback$p(preferenceHeaderFragmentCompat);
        kotlin.jvm.internal.p.c((Object) onBackPressedCallback);
        androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat2 = this.this$0;
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout = preferenceHeaderFragmentCompat2.getSlidingPaneLayout();
        boolean flag = slidingPaneLayout.isSlideable();
        if (!flag) {
            onBackPressedCallback.setEnabled(false);
            return;
        }
        androidx.preference.PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat3 = this.this$0;
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout2 = preferenceHeaderFragmentCompat3.getSlidingPaneLayout();
        boolean flag2 = slidingPaneLayout2.isOpen();
        if (!flag2) {
            onBackPressedCallback.setEnabled(false);
            return;
        }
        onBackPressedCallback.setEnabled(true);
    }
}
