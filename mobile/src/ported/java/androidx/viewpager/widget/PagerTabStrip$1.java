package androidx.viewpager.widget;

/** PagerTabStrip.java */
class PagerTabStrip$1 implements android.view.View.OnClickListener {
    final androidx.viewpager.widget.PagerTabStrip this$0;

    public PagerTabStrip$1(androidx.viewpager.widget.PagerTabStrip pagerTabStrip) {
        this.this$0 = pagerTabStrip;
    }

    public void onClick(android.view.View view) {
        androidx.viewpager.widget.PagerTabStrip pagerTabStrip = this.this$0;
        androidx.viewpager.widget.ViewPager viewPager = ((androidx.viewpager.widget.PagerTitleStrip) pagerTabStrip).mPager;
        int value = viewPager.getCurrentItem();
        int value2 = (value + -1);
        viewPager.setCurrentItem(value2);
    }
}
