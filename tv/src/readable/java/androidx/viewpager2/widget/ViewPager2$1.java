package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2$DataSetChangeObserver;

/** ViewPager2.java */
class ViewPager2$1 extends ViewPager2$DataSetChangeObserver {
    final ViewPager2 this$0;

    public ViewPager2$1(ViewPager2 this$0) {
        super(null);
        this.this$0 = this$0;
    }

    public void onChanged() {
        ViewPager2 viewPager2 = this.this$0;
        viewPager2.mCurrentItemDirty = true;
        viewPager2.mScrollEventAdapter.notifyDataSetChangeHappened();
    }
}
