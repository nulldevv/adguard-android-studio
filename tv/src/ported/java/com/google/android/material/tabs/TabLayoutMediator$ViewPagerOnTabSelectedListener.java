package com.google.android.material.tabs;

/** TabLayoutMediator.java */
class TabLayoutMediator$ViewPagerOnTabSelectedListener implements com.google.android.material.tabs.TabLayout$OnTabSelectedListener {
    private final boolean smoothScroll;
    private final androidx.viewpager2.widget.ViewPager2 viewPager;

    public TabLayoutMediator$ViewPagerOnTabSelectedListener(androidx.viewpager2.widget.ViewPager2 viewPager2, boolean flag) {
        this.viewPager = viewPager2;
        this.smoothScroll = flag;
    }

    public void onTabReselected(com.google.android.material.tabs.TabLayout$Tab tab) {

    }

    public void onTabSelected(com.google.android.material.tabs.TabLayout$Tab tab) {
        androidx.viewpager2.widget.ViewPager2 viewPager2 = this.viewPager;
        int value = tab.getPosition();
        boolean flag = this.smoothScroll;
        viewPager2.setCurrentItem(value, flag);
    }

    public void onTabUnselected(com.google.android.material.tabs.TabLayout$Tab tab) {

    }
}
