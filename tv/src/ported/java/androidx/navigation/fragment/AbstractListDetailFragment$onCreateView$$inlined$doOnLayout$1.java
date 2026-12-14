package androidx.navigation.fragment;

/** View.kt */
public final class AbstractListDetailFragment$onCreateView$$inlined$doOnLayout$1 implements android.view.View.OnLayoutChangeListener {
    final androidx.slidingpanelayout.widget.SlidingPaneLayout $slidingPaneLayout$inlined;
    final androidx.navigation.fragment.AbstractListDetailFragment this$0;

    public AbstractListDetailFragment$onCreateView$$inlined$doOnLayout$1(androidx.navigation.fragment.AbstractListDetailFragment abstractListDetailFragment, androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout) {
        this.this$0 = abstractListDetailFragment;
        this.$slidingPaneLayout$inlined = slidingPaneLayout;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        androidx.navigation.fragment.AbstractListDetailFragment abstractListDetailFragment = this.this$0;
        androidx.activity.OnBackPressedCallback onBackPressedCallback = androidx.navigation.fragment.AbstractListDetailFragment.access$getOnBackPressedCallback$p(abstractListDetailFragment);
        kotlin.jvm.internal.p.c((Object) onBackPressedCallback);
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout = this.$slidingPaneLayout$inlined;
        boolean flag = slidingPaneLayout.isSlideable();
        if (!flag) {
            onBackPressedCallback.setEnabled(false);
            return;
        }
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout2 = this.$slidingPaneLayout$inlined;
        boolean flag2 = slidingPaneLayout2.isOpen();
        if (!flag2) {
            onBackPressedCallback.setEnabled(false);
            return;
        }
        onBackPressedCallback.setEnabled(true);
    }
}
