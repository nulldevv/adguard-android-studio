package lowered.androidx.viewpager2.adapter;

/** FragmentStateAdapter.java (androidx.viewpager2.adapter.FragmentStateAdapter) */
public abstract class FragmentStateAdapter {
    public static final long GRACE_WINDOW_TIME_MS = 10000L;
    public static final String KEY_PREFIX_FRAGMENT = "f#";
    public static final String KEY_PREFIX_STATE = "s#";
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;
    /** Landroidx/viewpager2/adapter/FragmentStateAdapter$FragmentMaxLifecycleEnforcer; */
    public Object mFragmentMaxLifecycleEnforcer;
    /** Landroidx/collection/LongSparseArray; */
    public Object mFragments;
    public boolean mHasStaleFragments;
    public boolean mIsInGracePeriod;
    /** Landroidx/collection/LongSparseArray; */
    public Object mItemIdToViewHolder;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object mLifecycle;
    /** Landroidx/collection/LongSparseArray; */
    public Object mSavedStates;

    /** createFragment(I)Landroidx/fragment/app/Fragment; */
    public abstract Object createFragment(int arg1);

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) arg1).getChildFragmentManager();
        arg1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).$init(o0, arg1);
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentActivity) arg1).getSupportFragmentManager();
        arg1 = ((api.androidx.activity.ComponentActivity) arg1).getLifecycle();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).$init(o0, arg1);
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).$init();
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        ((api.androidx.collection.LongSparseArray) o0).$init();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments = o0;
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        ((api.androidx.collection.LongSparseArray) o0).$init();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates = o0;
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        ((api.androidx.collection.LongSparseArray) o0).$init();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mIsInGracePeriod = i0;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mHasStaleFragments = i0;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager = arg1;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mLifecycle = arg2;
        iA1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).$parent$setHasStableIds(iA1);
        return;
    }

    /** createKey(Ljava/lang/String;J)Ljava/lang/String; */
    public static Object createKey(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** ensureFragment(I)V */
    public static void ensureFragment(Object self, int arg1) throws Throwable {
        Object o2 = null, oA1 = null;
        int i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).getItemId(arg1);
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    i2 = ((api.androidx.collection.LongSparseArray) o2).containsKey(l0);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).createFragment(arg1);
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    o2 = ((api.androidx.collection.LongSparseArray) o2).get(l0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment$SavedState.class);
                    ((api.androidx.fragment.app.Fragment) oA1).setInitialSavedState(o2);
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    ((api.androidx.collection.LongSparseArray) o2).put(l0, oA1);
                case 2:
                    return;
            }
        }
    }

    /** isFragmentViewBound(J)Z */
    public static int isFragmentViewBound(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    i0 = ((api.androidx.collection.LongSparseArray) o0).containsKey(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    oA1 = ((api.androidx.collection.LongSparseArray) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.fragment.app.Fragment.class);
                    iA2 = 0;
                    oA2 = null;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    return iA2;
                case 4:
                    oA1 = ((api.androidx.fragment.app.Fragment) oA1).getView();
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    return iA2;
                case 6:
                    oA1 = ((api.android.view.View) oA1).getParent();
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = iA2;
                case 9:
                    return i1;
            }
        }
    }

    /** isValidKey(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int isValidKey(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).startsWith(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).length();
                    iA1 = ((api.java.lang.String) arg2).length();
                    if (iA0 <= iA1) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** itemForViewHolder(I)Ljava/lang/Long; */
    public static Object itemForViewHolder(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    i2 = ((api.androidx.collection.LongSparseArray) o2).size();
                    if (i1 >= i2) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    o2 = ((api.androidx.collection.LongSparseArray) o2).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != arg1) { block = 6; continue; }
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    l2 = ((api.androidx.collection.LongSparseArray) o0).keyAt(i1);
                    o0 = api.java.lang.Long.valueOf(l2);
                    block = 6; continue;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Design assumption violated: a ViewHolder can only be bound to one item at a time.";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** parseIdFromKey(Ljava/lang/String;Ljava/lang/String;)J */
    public static long parseIdFromKey(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        long lA0 = 0L;
        iA1 = ((api.java.lang.String) arg2).length();
        arg1 = ((api.java.lang.String) arg1).substring(iA1);
        lA0 = api.java.lang.Long.parseLong(arg1);
        return lA0;
    }

    /** removeFragment(J)V */
    public static void removeFragment(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    o0 = ((api.androidx.collection.LongSparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    o1 = ((api.android.view.View) o1).getParent();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout.class);
                    ((api.android.view.ViewGroup) o1).removeAllViews();
                case 5:
                    i1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).containsItem(arg1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    ((api.androidx.collection.LongSparseArray) o1).remove(arg1);
                case 7:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    ((api.androidx.collection.LongSparseArray) o0).remove(arg1);
                    return;
                case 9:
                    i1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).shouldDelayFragmentTransactions();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    iA1 = 1;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mHasStaleFragments = iA1;
                    return;
                case 11:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    i1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).containsItem(arg1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
                    o2 = ((api.androidx.fragment.app.FragmentManager) o2).saveFragmentInstanceState(o0);
                    ((api.androidx.collection.LongSparseArray) o1).put(arg1, o2);
                case 14:
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o1).remove(o0);
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commitNow();
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    ((api.androidx.collection.LongSparseArray) o0).remove(arg1);
                    return;
            }
        }
    }

    /** scheduleGracePeriodEnd()V */
    public static void scheduleGracePeriodEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l2 = 0L;
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) o0).$init(o1);
        o1 = api.androidx.viewpager2.adapter.FragmentStateAdapter$4.$allocate();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$4) o1).$init(self);
        o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mLifecycle;
        o3 = api.androidx.viewpager2.adapter.FragmentStateAdapter$5.$allocate();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$5) o3).$init(self, o0, o1);
        ((api.androidx.lifecycle.Lifecycle) o2).addObserver(o3);
        l2 = 10000L;
        ((api.android.os.Handler) o0).postDelayed(o1, l2);
        return;
    }

    /** scheduleViewAttach(Landroidx/fragment/app/Fragment;Landroid/widget/FrameLayout;)V */
    public static void scheduleViewAttach(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
        o1 = api.androidx.viewpager2.adapter.FragmentStateAdapter$3.$allocate();
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$3) o1).$init(self, arg1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.FragmentManager) o0).registerFragmentLifecycleCallbacks(o1, iA1);
        return;
    }

    /** addViewToContainer(Landroid/view/View;Landroid/widget/FrameLayout;)V */
    public static void addViewToContainer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    i1 = 1;
                    if (i0 > i1) { block = 8; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 != arg2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) arg2).removeAllViews();
                case 5:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 7:
                    ((api.android.view.ViewGroup) arg2).addView(arg1);
                    return;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Design assumption violated.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** containsItem(J)Z */
    public static int containsItem(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).getItemCount();
                    l0 = (long) i0;
                    iA1 = Long.compare(arg1, l0);
                    if (iA1 >= 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    oA1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** gcFragments()V */
    public static void gcFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mHasStaleFragments;
                    if (i0 == 0) { block = 17; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).shouldDelayFragmentTransactions();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 17; continue;
                case 3:
                    o0 = api.androidx.collection.ArraySet.$allocate();
                    ((api.androidx.collection.ArraySet) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 4:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    i3 = ((api.androidx.collection.LongSparseArray) o3).size();
                    if (i2 >= i3) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    l3 = ((api.androidx.collection.LongSparseArray) o3).keyAt(i2);
                    i5 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).containsItem(l3);
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o5 = api.java.lang.Long.valueOf(l3);
                    ((api.java.util.Set) o0).add(o5);
                    o5 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    ((api.androidx.collection.LongSparseArray) o5).remove(l3);
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    i2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mIsInGracePeriod;
                    if (i2 != 0) { block = 14; continue; }
                case 9:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mHasStaleFragments = i1;
                case 10:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    i2 = ((api.androidx.collection.LongSparseArray) o2).size();
                    if (i1 >= i2) { block = 14; continue; }
                case 11:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    l2 = ((api.androidx.collection.LongSparseArray) o2).keyAt(i1);
                    i4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).isFragmentViewBound(l2);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o2 = api.java.lang.Long.valueOf(l2);
                    ((api.java.util.Set) o0).add(o2);
                case 13:
                    i1 = i1 + 1;
                    block = 10; continue;
                case 14:
                    o0 = ((api.java.util.Set) o0).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).removeFragment(l1);
                    block = 15; continue;
                case 17:
                    return;
            }
        }
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg1;
        return l0;
    }

    /** onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onAttachedToRecyclerView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentMaxLifecycleEnforcer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.core.util.Preconditions.checkArgument(i0);
                    o0 = api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer.$allocate();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) o0).$init(self);
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentMaxLifecycleEnforcer = o0;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) o0).register(arg1);
                    return;
            }
        }
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager2.adapter.FragmentViewHolder.class);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).onBindViewHolder(arg1, arg2);
        return;
    }

    /** onBindViewHolder(Landroidx/viewpager2/adapter/FragmentViewHolder;I)V */
    public static void onBindViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemId();
                    o2 = ((api.androidx.viewpager2.adapter.FragmentViewHolder) arg1).getContainer();
                    i2 = ((api.android.view.View) o2).getId();
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).itemForViewHolder(i2);
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    l4 = ((api.java.lang.Long) o3).longValue();
                    i4 = Long.compare(l4, l0);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    l4 = ((api.java.lang.Long) o3).longValue();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).removeFragment(l4);
                    o4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    l5 = ((api.java.lang.Long) o3).longValue();
                    ((api.androidx.collection.LongSparseArray) o4).remove(l5);
                case 3:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.androidx.collection.LongSparseArray) o3).put(l0, o2);
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).ensureFragment(arg2);
                    oA2 = ((api.androidx.viewpager2.adapter.FragmentViewHolder) arg1).getContainer();
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(oA2);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.android.view.View) oA2).getParent();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.viewpager2.adapter.FragmentStateAdapter$1.$allocate();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter$1) o0).$init(self, oA2, arg1);
                    ((api.android.view.View) oA2).addOnLayoutChangeListener(o0);
                    block = 7; continue;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Design assumption violated.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 7:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).gcFragments();
                    return;
            }
        }
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).onCreateViewHolder(arg1, arg2);
        return arg1;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/viewpager2/adapter/FragmentViewHolder; */
    public static Object onCreateViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.androidx.viewpager2.adapter.FragmentViewHolder.create(arg1);
        return arg1;
    }

    /** onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onDetachedFromRecyclerView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentMaxLifecycleEnforcer;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) o0).unregister(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentMaxLifecycleEnforcer = arg1;
        return;
    }

    /** onFailedToRecycleView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int onFailedToRecycleView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager2.adapter.FragmentViewHolder.class);
        iA1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).onFailedToRecycleView(arg1);
        return iA1;
    }

    /** onFailedToRecycleView(Landroidx/viewpager2/adapter/FragmentViewHolder;)Z */
    public static int onFailedToRecycleView$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** onViewAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewAttachedToWindow(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager2.adapter.FragmentViewHolder.class);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).onViewAttachedToWindow(arg1);
        return;
    }

    /** onViewAttachedToWindow(Landroidx/viewpager2/adapter/FragmentViewHolder;)V */
    public static void onViewAttachedToWindow$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).placeFragmentInViewHolder(arg1);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).gcFragments();
        return;
    }

    /** onViewRecycled(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewRecycled(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager2.adapter.FragmentViewHolder.class);
        ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).onViewRecycled(arg1);
        return;
    }

    /** onViewRecycled(Landroidx/viewpager2/adapter/FragmentViewHolder;)V */
    public static void onViewRecycled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.viewpager2.adapter.FragmentViewHolder) arg1).getContainer();
                    iA1 = ((api.android.view.View) arg1).getId();
                    arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).itemForViewHolder(iA1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).removeFragment(l0);
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mItemIdToViewHolder;
                    l1 = ((api.java.lang.Long) arg1).longValue();
                    ((api.androidx.collection.LongSparseArray) o0).remove(l1);
                case 2:
                    return;
            }
        }
    }

    /** placeFragmentInViewHolder(Landroidx/viewpager2/adapter/FragmentViewHolder;)V */
    public static void placeFragmentInViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    l1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemId();
                    o0 = ((api.androidx.collection.LongSparseArray) o0).get(l1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    o1 = "Design assumption violated.";
                    if (o0 == null) { block = 21; continue; }
                case 1:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentViewHolder) arg1).getContainer();
                    o3 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    i4 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i4 != 0) { block = 5; continue; }
                case 2:
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o1);
                    throw (Throwable) arg1;
                case 5:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).scheduleViewAttach(o0, o2);
                    return;
                case 8:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    o1 = ((api.android.view.View) o3).getParent();
                    if (o1 == null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.android.view.View) o3).getParent();
                    if (arg1 == o2) { block = 12; continue; }
                case 11:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).addViewToContainer(o3, o2);
                case 12:
                    return;
                case 13:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).addViewToContainer(o3, o2);
                    return;
                case 15:
                    i1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).shouldDelayFragmentTransactions();
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).scheduleViewAttach(o0, o2);
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "f";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    l3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemId();
                    ((api.java.lang.StringBuilder) o2).append(l3);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) o1).add(o0, arg1);
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(o0, o1);
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).commitNow();
                    arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentMaxLifecycleEnforcer;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer) arg1).updateFragmentMaxLifecycle(i0);
                    block = 20; continue;
                case 17:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isDestroyed();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mLifecycle;
                    o1 = api.androidx.viewpager2.adapter.FragmentStateAdapter$2.$allocate();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter$2) o1).$init(self, arg1);
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(o1);
                case 20:
                    return;
                case 21:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** restoreState(Landroid/os/Parcelable;)V */
    public static void restoreState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    i0 = ((api.androidx.collection.LongSparseArray) o0).isEmpty();
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    i0 = ((api.androidx.collection.LongSparseArray) o0).isEmpty();
                    if (i0 == 0) { block = 15; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    o0 = ((api.android.os.Bundle) arg1).getClassLoader();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    ((api.android.os.Bundle) arg1).setClassLoader(o0);
                case 4:
                    o0 = ((api.android.os.BaseBundle) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = "f#";
                    i3 = api.androidx.viewpager2.adapter.FragmentStateAdapter.isValidKey(o1, o2);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    l2 = api.androidx.viewpager2.adapter.FragmentStateAdapter.parseIdFromKey(o1, o2);
                    o4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o4).getFragment(arg1, o1);
                    o4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    ((api.androidx.collection.LongSparseArray) o4).put(l2, o1);
                    block = 5; continue;
                case 8:
                    o2 = "s#";
                    i3 = api.androidx.viewpager2.adapter.FragmentStateAdapter.isValidKey(o1, o2);
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    l2 = api.androidx.viewpager2.adapter.FragmentStateAdapter.parseIdFromKey(o1, o2);
                    o1 = ((api.android.os.Bundle) arg1).getParcelable(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment$SavedState.class);
                    i4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).containsItem(l2);
                    if (i4 == 0) { block = 5; continue; }
                case 10:
                    o4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    ((api.androidx.collection.LongSparseArray) o4).put(l2, o1);
                    block = 5; continue;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Unexpected key in savedState: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    iA1 = ((api.androidx.collection.LongSparseArray) arg1).isEmpty();
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    iA1 = 1;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mHasStaleFragments = iA1;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mIsInGracePeriod = iA1;
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).gcFragments();
                    ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).scheduleGracePeriodEnd();
                case 14:
                    return;
                case 15:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Expected the adapter to be \'fresh\' while restoring state.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** saveState()Landroid/os/Parcelable; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    o1 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    i1 = ((api.androidx.collection.LongSparseArray) o1).size();
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    i2 = ((api.androidx.collection.LongSparseArray) o2).size();
                    i1 = i1 + i2;
                    ((api.android.os.Bundle) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    i3 = ((api.androidx.collection.LongSparseArray) o3).size();
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    l3 = ((api.androidx.collection.LongSparseArray) o3).keyAt(i2);
                    o5 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragments;
                    o5 = ((api.androidx.collection.LongSparseArray) o5).get(l3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.Fragment.class);
                    if (o5 == null) { block = 5; continue; }
                case 3:
                    i6 = ((api.androidx.fragment.app.Fragment) o5).isAdded();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = "f#";
                    o3 = api.androidx.viewpager2.adapter.FragmentStateAdapter.createKey(o6, l3);
                    o4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o4).putFragment(o0, o3, o5);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    i2 = ((api.androidx.collection.LongSparseArray) o2).size();
                    if (i1 >= i2) { block = 10; continue; }
                case 7:
                    o2 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    l2 = ((api.androidx.collection.LongSparseArray) o2).keyAt(i1);
                    i4 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).containsItem(l2);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = "s#";
                    o4 = api.androidx.viewpager2.adapter.FragmentStateAdapter.createKey(o4, l2);
                    o5 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mSavedStates;
                    o2 = ((api.androidx.collection.LongSparseArray) o5).get(l2);
                    o2 = bridge.Runtime.cast(o2, api.android.os.Parcelable.class);
                    ((api.android.os.Bundle) o0).putParcelable(o4, o2);
                case 9:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** setHasStableIds(Z)V */
    public static void setHasStableIds(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** shouldDelayFragmentTransactions()Z */
    public static int shouldDelayFragmentTransactions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.adapter.FragmentStateAdapter) self).mFragmentManager;
        i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
        return i0;
    }
}
