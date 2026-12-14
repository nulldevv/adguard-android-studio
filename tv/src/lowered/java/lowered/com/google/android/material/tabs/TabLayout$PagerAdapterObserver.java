package lowered.com.google.android.material.tabs;

/** com.google.android.material.tabs.TabLayout$PagerAdapterObserver */
public final class TabLayout$PagerAdapterObserver {
    /** Lcom/google/android/material/tabs/TabLayout; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/tabs/TabLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout$PagerAdapterObserver) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayout) o0).populateFromPagerAdapter();
        return;
    }

    /** onInvalidated()V */
    public static void onInvalidated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout$PagerAdapterObserver) self).this$0;
        ((api.com.google.android.material.tabs.TabLayout) o0).populateFromPagerAdapter();
        return;
    }
}
