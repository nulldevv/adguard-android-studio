package lowered.androidx.viewpager2.adapter;

/** FragmentStateAdapter.java (androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) */
public final class FragmentStateAdapter$FragmentMaxLifecycleEnforcer {
    /** Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver; */
    public Object mDataObserver;
    /** Landroidx/lifecycle/LifecycleEventObserver; */
    public Object mLifecycleObserver;
    /** Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback; */
    public Object mPageChangeCallback;
    public long mPrimaryItemId;
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object mViewPager;
    /** Landroidx/viewpager2/adapter/FragmentStateAdapter; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/adapter/FragmentStateAdapter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        l0 = -1L;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPrimaryItemId = l0;
        return;
    }

    /** inferViewPager(Landroidx/recyclerview/widget/RecyclerView;)Landroidx/viewpager2/widget/ViewPager2; */
    public static Object inferViewPager(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i0 = (arg1 instanceof api.androidx.viewpager2.widget.ViewPager2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager2.widget.ViewPager2.class);
                    return arg1;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected ViewPager2 instance. Got: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** register(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void register(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).inferViewPager(arg1);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mViewPager = arg1;
        arg1 = api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1.$allocate();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1) arg1).$init(self);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPageChangeCallback = arg1;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mViewPager;
        ((api.androidx.viewpager2.widget.ViewPager2) o0).registerOnPageChangeCallback(arg1);
        arg1 = api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2.$allocate();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2) arg1).$init(self);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mDataObserver = arg1;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).registerAdapterDataObserver(arg1);
        arg1 = api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3.$allocate();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3) arg1).$init(self);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mLifecycleObserver = arg1;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o0).mLifecycle;
        ((api.androidx.lifecycle.Lifecycle) o0).addObserver(arg1);
        return;
    }

    /** unregister(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void unregister(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).inferViewPager(arg1);
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPageChangeCallback;
        ((api.androidx.viewpager2.widget.ViewPager2) arg1).unregisterOnPageChangeCallback(o0);
        arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mDataObserver;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).unregisterAdapterDataObserver(o0);
        arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
        arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) arg1).mLifecycle;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mLifecycleObserver;
        ((api.androidx.lifecycle.Lifecycle) arg1).removeObserver(o0);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mViewPager = arg1;
        return;
    }

    /** updateFragmentMaxLifecycle(Z)V */
    public static void updateFragmentMaxLifecycle(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    i0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o0).shouldDelayFragmentTransactions();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mViewPager;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getScrollState();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o0).mFragments;
                    i0 = ((api.androidx.collection.LongSparseArray) o0).isEmpty();
                    if (i0 != 0) { block = 31; continue; }
                case 5:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 31; continue;
                case 7:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mViewPager;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getCurrentItem();
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).getItemCount();
                    if (i0 < i1) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    l0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o1).getItemId(i0);
                    l2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPrimaryItemId;
                    i2 = Long.compare(l0, l2);
                    if (i2 != 0) { block = 12; continue; }
                case 10:
                    if (arg1 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) oA1).mFragments;
                    oA1 = ((api.androidx.collection.LongSparseArray) oA1).get(l0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.fragment.app.Fragment.class);
                    if (oA1 == null) { block = 31; continue; }
                case 13:
                    arg1 = ((api.androidx.fragment.app.Fragment) oA1).isAdded();
                    if (arg1 != 0) { block = 15; continue; }
                case 14:
                    block = 31; continue;
                case 15:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPrimaryItemId = l0;
                    oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) oA1).mFragmentManager;
                    oA1 = ((api.androidx.fragment.app.FragmentManager) oA1).beginTransaction();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = i0;
                case 16:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o3).mFragments;
                    i3 = ((api.androidx.collection.LongSparseArray) o3).size();
                    if (i2 >= i3) { block = 27; continue; }
                case 17:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o3).mFragments;
                    l3 = ((api.androidx.collection.LongSparseArray) o3).keyAt(i2);
                    o5 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).this$0;
                    o5 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) o5).mFragments;
                    o5 = ((api.androidx.collection.LongSparseArray) o5).valueAt(i2);
                    o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.Fragment.class);
                    i6 = ((api.androidx.fragment.app.Fragment) o5).isAdded();
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    block = 26; continue;
                case 19:
                    l6 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPrimaryItemId;
                    i6 = Long.compare(l3, l6);
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    o6 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.fragment.app.FragmentTransaction) oA1).setMaxLifecycle(o5, o6);
                    block = 22; continue;
                case 21:
                    o1 = o5;
                case 22:
                    l6 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) self).mPrimaryItemId;
                    i3 = Long.compare(l3, l6);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    i3 = 1;
                    block = 25; continue;
                case 24:
                    i3 = i0;
                case 25:
                    ((api.androidx.fragment.app.Fragment) o5).setMenuVisibility(i3);
                case 26:
                    i2 = i2 + 1;
                    block = 16; continue;
                case 27:
                    if (o1 == null) { block = 29; continue; }
                case 28:
                    o0 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    ((api.androidx.fragment.app.FragmentTransaction) oA1).setMaxLifecycle(o1, o0);
                case 29:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) oA1).isEmpty();
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    ((api.androidx.fragment.app.FragmentTransaction) oA1).commitNow();
                case 31:
                    return;
            }
        }
    }
}
