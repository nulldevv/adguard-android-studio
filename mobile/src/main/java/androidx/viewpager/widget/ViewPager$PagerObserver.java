package androidx.viewpager.widget;

import android.database.DataSetObserver;

/** ViewPager.java */
class ViewPager$PagerObserver extends DataSetObserver {
    final ViewPager this$0;

    public ViewPager$PagerObserver(ViewPager this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        this.this$0.dataSetChanged();
    }

    public void onInvalidated() {
        this.this$0.dataSetChanged();
    }
}
