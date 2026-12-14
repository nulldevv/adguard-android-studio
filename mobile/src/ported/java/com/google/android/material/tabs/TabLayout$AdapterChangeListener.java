package com.google.android.material.tabs;

/** TabLayout.java */
class TabLayout$AdapterChangeListener implements androidx.viewpager.widget.ViewPager$OnAdapterChangeListener {
    private boolean autoRefresh;
    final com.google.android.material.tabs.TabLayout this$0;

    public TabLayout$AdapterChangeListener(com.google.android.material.tabs.TabLayout tabLayout) {
        this.this$0 = tabLayout;
    }

    public void onAdapterChanged(androidx.viewpager.widget.ViewPager viewPager, androidx.viewpager.widget.PagerAdapter pagerAdapter, androidx.viewpager.widget.PagerAdapter pagerAdapter2) {
        com.google.android.material.tabs.TabLayout tabLayout = this.this$0;
        androidx.viewpager.widget.ViewPager viewPager2 = tabLayout.viewPager;
        if (viewPager2 != viewPager) {
            return;
        }
        boolean flag = this.autoRefresh;
        tabLayout.setPagerAdapter(pagerAdapter2, flag);
    }

    public void setAutoRefresh(boolean flag) {
        this.autoRefresh = flag;
    }
}
