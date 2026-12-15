package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;

/** ViewPager2.java */
class ViewPager2$2 extends ViewPager2$OnPageChangeCallback {
    final ViewPager2 this$0;

    public ViewPager2$2(ViewPager2 this$0) {
        this.this$0 = this$0;
    }

    public void onPageScrollStateChanged(int number) {
        if (number == 0) {
            this.this$0.updateCurrentItem();
        }
    }

    public void onPageSelected(int number) {
        ViewPager2 viewPager2 = this.this$0;
        if (viewPager2.mCurrentItem != number) {
            viewPager2.mCurrentItem = number;
            viewPager2.mAccessibilityProvider.onSetNewCurrentItem();
        }
    }
}
