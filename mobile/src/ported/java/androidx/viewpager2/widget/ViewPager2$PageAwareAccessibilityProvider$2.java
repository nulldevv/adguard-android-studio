package androidx.viewpager2.widget;

/** ViewPager2.java */
class ViewPager2$PageAwareAccessibilityProvider$2 implements androidx.core.view.accessibility.AccessibilityViewCommand {
    final androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider this$1;

    public ViewPager2$PageAwareAccessibilityProvider$2(androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider pageAwareAccessibilityProvider) {
        this.this$1 = pageAwareAccessibilityProvider;
    }

    public boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        androidx.viewpager2.widget.ViewPager2 viewPager2 = (androidx.viewpager2.widget.ViewPager2) view;
        androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider pageAwareAccessibilityProvider = this.this$1;
        int value = viewPager2.getCurrentItem();
        int value2 = (value - 1);
        pageAwareAccessibilityProvider.setCurrentItemFromAccessibilityCommand(value2);
        return true;
    }
}
