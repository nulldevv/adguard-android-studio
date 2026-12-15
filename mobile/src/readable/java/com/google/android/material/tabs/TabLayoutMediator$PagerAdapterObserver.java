package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView$AdapterDataObserver;

/** TabLayoutMediator.java */
class TabLayoutMediator$PagerAdapterObserver extends RecyclerView$AdapterDataObserver {
    final TabLayoutMediator this$0;

    public TabLayoutMediator$PagerAdapterObserver(TabLayoutMediator this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeChanged(int number, int number2) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeChanged(int number, int number2, Object value) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeInserted(int number, int number2) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeMoved(int number, int number2, int number3) {
        this.this$0.populateTabsFromPagerAdapter();
    }

    public void onItemRangeRemoved(int number, int number2) {
        this.this$0.populateTabsFromPagerAdapter();
    }
}
