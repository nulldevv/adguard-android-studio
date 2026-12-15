package com.google.android.material.tabs;

import android.database.DataSetObserver;

/** TabLayout.java */
class TabLayout$PagerAdapterObserver extends DataSetObserver {
    final TabLayout this$0;

    public TabLayout$PagerAdapterObserver(TabLayout this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        this.this$0.populateFromPagerAdapter();
    }

    public void onInvalidated() {
        this.this$0.populateFromPagerAdapter();
    }
}
