package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2$DataSetChangeObserver;
import androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider;

/** ViewPager2.java */
class ViewPager2$PageAwareAccessibilityProvider$3 extends ViewPager2$DataSetChangeObserver {
    final ViewPager2$PageAwareAccessibilityProvider this$1;

    public ViewPager2$PageAwareAccessibilityProvider$3(ViewPager2$PageAwareAccessibilityProvider this$1) {
        super(null);
        this.this$1 = this$1;
    }

    public void onChanged() {
        this.this$1.updatePageAccessibilityActions();
    }
}
