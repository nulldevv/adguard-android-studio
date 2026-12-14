package lowered.com.google.android.material.tabs;

/** com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver */
public final class TabLayoutMediator$PagerAdapterObserver {
    /** Lcom/google/android/material/tabs/TabLayoutMediator; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/tabs/TabLayoutMediator;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayoutMediator) o0).populateTabsFromPagerAdapter();
        return;
    }

    /** onItemRangeChanged(II)V */
    public static void onItemRangeChanged(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayoutMediator) oA1).populateTabsFromPagerAdapter();
        return;
    }

    /** onItemRangeChanged(IILjava/lang/Object;)V */
    public static void onItemRangeChanged$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayoutMediator) oA1).populateTabsFromPagerAdapter();
        return;
    }

    /** onItemRangeInserted(II)V */
    public static void onItemRangeInserted(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayoutMediator) oA1).populateTabsFromPagerAdapter();
        return;
    }

    /** onItemRangeMoved(III)V */
    public static void onItemRangeMoved(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayoutMediator) oA1).populateTabsFromPagerAdapter();
        return;
    }

    /** onItemRangeRemoved(II)V */
    public static void onItemRangeRemoved(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.tabs.TabLayoutMediator$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayoutMediator) oA1).populateTabsFromPagerAdapter();
        return;
    }
}
