package com.google.android.material.tabs;

/** TabLayout.java */
public class TabLayout$ViewPagerOnTabSelectedListener implements com.google.android.material.tabs.TabLayout$OnTabSelectedListener {
    private final androidx.viewpager.widget.ViewPager viewPager;

    public TabLayout$ViewPagerOnTabSelectedListener(androidx.viewpager.widget.ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    public void onTabReselected(com.google.android.material.tabs.TabLayout$Tab tab) {

    }

    public void onTabSelected(com.google.android.material.tabs.TabLayout$Tab tab) {
        androidx.viewpager.widget.ViewPager viewPager2 = this.viewPager;
        int value = tab.getPosition();
        viewPager2.setCurrentItem(value);
    }

    public void onTabUnselected(com.google.android.material.tabs.TabLayout$Tab tab) {

    }
}
