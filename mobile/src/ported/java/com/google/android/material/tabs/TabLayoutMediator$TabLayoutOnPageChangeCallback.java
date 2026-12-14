package com.google.android.material.tabs;

/** TabLayoutMediator.java */
class TabLayoutMediator$TabLayoutOnPageChangeCallback extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    private int previousScrollState;
    private int scrollState;
    private final java.lang.ref.WeakReference tabLayoutRef;

    public TabLayoutMediator$TabLayoutOnPageChangeCallback(com.google.android.material.tabs.TabLayout tabLayout) {
        super();
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) tabLayout);
        this.tabLayoutRef = weakReference;
        this.reset();
    }

    public void onPageScrollStateChanged(int value) {
        int value2 = this.scrollState;
        this.previousScrollState = value2;
        this.scrollState = value;
        java.lang.ref.WeakReference weakReference = this.tabLayoutRef;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) object;
        if (tabLayout == null) {
            return;
        }
        int value3 = this.scrollState;
        tabLayout.updateViewPagerScrollState(value3);
    }

    public void onPageScrolled(int value, float value2, int value3) {
        java.lang.ref.WeakReference weakReference = this.tabLayoutRef;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) object;
        if (tabLayout == null) {
            return;
        }
        int value4 = this.scrollState;
        if (value4 != 2) {
            if (value4 != 2) {
                tabLayout.setScrollPosition(value, value2, true, true, false);
                return;
            }
            int value5 = this.previousScrollState;
            if (value5 == 0) {
                tabLayout.setScrollPosition(value, value2, true, false, false);
                return;
            }
            tabLayout.setScrollPosition(value, value2, true, true, false);
            return;
        }
        int value6 = this.previousScrollState;
        if (value6 != 1) {
            if (value4 != 2) {
                tabLayout.setScrollPosition(value, value2, false, true, false);
                return;
            }
            int value7 = this.previousScrollState;
            if (value7 == 0) {
                tabLayout.setScrollPosition(value, value2, false, false, false);
                return;
            }
            tabLayout.setScrollPosition(value, value2, false, true, false);
            return;
        }
        if (value4 != 2) {
            tabLayout.setScrollPosition(value, value2, true, true, false);
            return;
        }
        int value8 = this.previousScrollState;
        if (value8 == 0) {
            tabLayout.setScrollPosition(value, value2, true, false, false);
            return;
        }
        tabLayout.setScrollPosition(value, value2, true, true, false);
    }

    public void onPageSelected(int value) {
        java.lang.ref.WeakReference weakReference = this.tabLayoutRef;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) object;
        if (tabLayout == null) {
            return;
        }
        int value2 = tabLayout.getSelectedTabPosition();
        if (value2 == value) {
            return;
        }
        int value3 = tabLayout.getTabCount();
        if (value >= value3) {
            return;
        }
        int value4 = this.scrollState;
        if (value4 == 0) {
            com.google.android.material.tabs.TabLayout$Tab tab = tabLayout.getTabAt(value);
            tabLayout.selectTab(tab, true);
            return;
        }
        if (value4 != 2) {
            com.google.android.material.tabs.TabLayout$Tab tab2 = tabLayout.getTabAt(value);
            tabLayout.selectTab(tab2, false);
            return;
        }
        int value5 = this.previousScrollState;
        if (value5 != 0) {
            com.google.android.material.tabs.TabLayout$Tab tab3 = tabLayout.getTabAt(value);
            tabLayout.selectTab(tab3, false);
            return;
        }
        com.google.android.material.tabs.TabLayout$Tab tab4 = tabLayout.getTabAt(value);
        tabLayout.selectTab(tab4, true);
    }

    public void reset() {
        this.scrollState = 0;
        this.previousScrollState = 0;
    }
}
