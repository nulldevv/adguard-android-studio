package lowered.com.google.android.material.tabs;

/** com.google.android.material.tabs.TabLayoutMediator */
public final class TabLayoutMediator {
    /** Landroidx/recyclerview/widget/RecyclerView$Adapter; */
    public Object adapter;
    public boolean attached;
    public boolean autoRefresh;
    /** Lcom/google/android/material/tabs/TabLayoutMediator$TabLayoutOnPageChangeCallback; */
    public Object onPageChangeCallback;
    /** Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener; */
    public Object onTabSelectedListener;
    /** Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver; */
    public Object pagerAdapterObserver;
    public boolean smoothScroll;
    /** Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy; */
    public Object tabConfigurationStrategy;
    /** Lcom/google/android/material/tabs/TabLayout; */
    public Object tabLayout;
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object viewPager;

    /** <init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.tabs.TabLayoutMediator) self).$init(arg1, arg2, i0, arg3);
        return;
    }

    /** <init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        i4 = 1;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o5 = arg4;
        ((api.com.google.android.material.tabs.TabLayoutMediator) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZZLcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout = arg1;
        ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager = arg2;
        ((api.com.google.android.material.tabs.TabLayoutMediator) self).autoRefresh = arg3;
        ((api.com.google.android.material.tabs.TabLayoutMediator) self).smoothScroll = arg4;
        ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabConfigurationStrategy = arg5;
        return;
    }

    /** attach()V */
    public static void attach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).attached;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getAdapter();
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).adapter = o0;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = 1;
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).attached = i0;
                    o1 = api.com.google.android.material.tabs.TabLayoutMediator$TabLayoutOnPageChangeCallback.$allocate();
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    ((api.com.google.android.material.tabs.TabLayoutMediator$TabLayoutOnPageChangeCallback) o1).$init(o2);
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).onPageChangeCallback = o1;
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager;
                    ((api.androidx.viewpager2.widget.ViewPager2) o2).registerOnPageChangeCallback(o1);
                    o1 = api.com.google.android.material.tabs.TabLayoutMediator$ViewPagerOnTabSelectedListener.$allocate();
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager;
                    i3 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).smoothScroll;
                    ((api.com.google.android.material.tabs.TabLayoutMediator$ViewPagerOnTabSelectedListener) o1).$init(o2, i3);
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).onTabSelectedListener = o1;
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    ((api.com.google.android.material.tabs.TabLayout) o2).addOnTabSelectedListener$2(o1);
                    i1 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).autoRefresh;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver.$allocate();
                    ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) o1).$init(self);
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).pagerAdapterObserver = o1;
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).adapter;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o2).registerAdapterDataObserver(o1);
                case 4:
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).populateTabsFromPagerAdapter();
                    o1 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager;
                    i2 = ((api.androidx.viewpager2.widget.ViewPager2) o2).getCurrentItem();
                    i3 = 0;
                    o3 = null;
                    ((api.com.google.android.material.tabs.TabLayout) o1).setScrollPosition(i2, Float.intBitsToFloat(i3), i0);
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "TabLayoutMediator attached before ViewPager2 has an adapter";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "TabLayoutMediator is already attached";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** detach()V */
    public static void detach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).autoRefresh;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).adapter;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).pagerAdapterObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).unregisterAdapterDataObserver(o2);
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).pagerAdapterObserver = o1;
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).onTabSelectedListener;
                    ((api.com.google.android.material.tabs.TabLayout) o0).removeOnTabSelectedListener$2(o2);
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager;
                    o2 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).onPageChangeCallback;
                    ((api.androidx.viewpager2.widget.ViewPager2) o0).unregisterOnPageChangeCallback(o2);
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).onTabSelectedListener = o1;
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).onPageChangeCallback = o1;
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).adapter = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayoutMediator) self).attached = i0;
                    return;
            }
        }
    }

    /** isAttached()Z */
    public static int isAttached(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).attached;
        return i0;
    }

    /** populateTabsFromPagerAdapter()V */
    public static void populateTabsFromPagerAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    ((api.com.google.android.material.tabs.TabLayout) o0).removeAllTabs();
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).adapter;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    o3 = ((api.com.google.android.material.tabs.TabLayout) o3).newTab();
                    o4 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabConfigurationStrategy;
                    ((api.com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy) o4).onConfigureTab(o3, i2);
                    o4 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    ((api.com.google.android.material.tabs.TabLayout) o4).addTab(o3, i1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    if (i0 <= 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).getTabCount();
                    i0 = i0 + -1;
                    o1 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).viewPager;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o1).getCurrentItem();
                    i0 = api.java.lang.Math.min(i1, i0);
                    o1 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) o1).getSelectedTabPosition();
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.android.material.tabs.TabLayoutMediator) self).tabLayout;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o1).getTabAt(i0);
                    ((api.com.google.android.material.tabs.TabLayout) o1).selectTab(o0);
                case 7:
                    return;
            }
        }
    }
}
