package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$AdapterDataObserver;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver;
import com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy;
import com.google.android.material.tabs.TabLayoutMediator$TabLayoutOnPageChangeCallback;
import com.google.android.material.tabs.TabLayoutMediator$ViewPagerOnTabSelectedListener;

public final class TabLayoutMediator {
    private RecyclerView$Adapter adapter;
    private boolean attached;
    private final boolean autoRefresh;
    private TabLayoutMediator$TabLayoutOnPageChangeCallback onPageChangeCallback;
    private TabLayout$OnTabSelectedListener onTabSelectedListener;
    private RecyclerView$AdapterDataObserver pagerAdapterObserver;
    private final boolean smoothScroll;
    private final TabLayoutMediator$TabConfigurationStrategy tabConfigurationStrategy;
    private final TabLayout tabLayout;
    private final ViewPager2 viewPager;

    public TabLayoutMediator(TabLayout tabLayout, ViewPager2 viewPager2, TabLayoutMediator$TabConfigurationStrategy tabConfigurationStrategy) {
        this(tabLayout, viewPager2, true, tabConfigurationStrategy);
    }

    public TabLayoutMediator(TabLayout tabLayout, ViewPager2 viewPager2, boolean flag, TabLayoutMediator$TabConfigurationStrategy tabConfigurationStrategy) {
        this(tabLayout, viewPager2, flag, true, tabConfigurationStrategy);
    }

    public TabLayoutMediator(TabLayout tabLayout, ViewPager2 viewPager, boolean autoRefresh, boolean smoothScroll, TabLayoutMediator$TabConfigurationStrategy tabConfigurationStrategy) {
        this.tabLayout = tabLayout;
        this.viewPager = viewPager;
        this.autoRefresh = autoRefresh;
        this.smoothScroll = smoothScroll;
        this.tabConfigurationStrategy = tabConfigurationStrategy;
    }

    public void attach() {
        if (!this.attached) {
            RecyclerView$Adapter adapter2 = this.viewPager.getAdapter();
            this.adapter = adapter2;
            if (adapter2 != null) {
                this.attached = true;
                TabLayoutMediator$TabLayoutOnPageChangeCallback tabLayoutOnPageChangeCallback = new TabLayoutMediator$TabLayoutOnPageChangeCallback(this.tabLayout);
                this.onPageChangeCallback = tabLayoutOnPageChangeCallback;
                this.viewPager.registerOnPageChangeCallback(tabLayoutOnPageChangeCallback);
                TabLayoutMediator$ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = new TabLayoutMediator$ViewPagerOnTabSelectedListener(this.viewPager, this.smoothScroll);
                this.onTabSelectedListener = viewPagerOnTabSelectedListener;
                this.tabLayout.addOnTabSelectedListener(viewPagerOnTabSelectedListener);
                if (this.autoRefresh) {
                    TabLayoutMediator$PagerAdapterObserver pagerAdapterObserver = new TabLayoutMediator$PagerAdapterObserver(this);
                    this.pagerAdapterObserver = pagerAdapterObserver;
                    this.adapter.registerAdapterDataObserver(pagerAdapterObserver);
                }

                this.populateTabsFromPagerAdapter();
                this.tabLayout.setScrollPosition(this.viewPager.getCurrentItem(), 0.0F, true);
            } else {
                throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
            }
        } else {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
    }

    public void detach() {
        if (this.autoRefresh) {
            RecyclerView$Adapter adapter = this.adapter;
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.pagerAdapterObserver);
                this.pagerAdapterObserver = null;
            }
        }

        this.tabLayout.removeOnTabSelectedListener(this.onTabSelectedListener);
        this.viewPager.unregisterOnPageChangeCallback(this.onPageChangeCallback);
        this.onTabSelectedListener = null;
        this.onPageChangeCallback = null;
        this.adapter = null;
        this.attached = false;
    }

    public boolean isAttached() {
        return this.attached;
    }

    public void populateTabsFromPagerAdapter() {
        this.tabLayout.removeAllTabs();
        RecyclerView$Adapter adapter = this.adapter;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();

            for (int index = 0; index < itemCount; index++) {
                TabLayout$Tab tab = this.tabLayout.newTab();
                this.tabConfigurationStrategy.onConfigureTab(tab, index);
                this.tabLayout.addTab(tab, false);
            }

            if (itemCount > 0) {
                int tabCount = this.tabLayout.getTabCount();
                tabCount = Math.min(this.viewPager.getCurrentItem(), tabCount - 1);
                if (tabCount != this.tabLayout.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.tabLayout;
                    tabLayout.selectTab(tabLayout.getTabAt(tabCount));
                }
            }
        }
    }
}
