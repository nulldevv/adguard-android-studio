package lowered.androidx.fragment.app;

/** FragmentManagerViewModel.java (androidx.fragment.app.FragmentManagerViewModel) */
public final class FragmentManagerViewModel {
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object FACTORY;
    public static final String TAG = "FragmentManager";
    /** Ljava/util/HashMap; */
    public Object mChildNonConfigs;
    public boolean mHasBeenCleared;
    public boolean mHasSavedSnapshot;
    public boolean mIsStateSaved;
    /** Ljava/util/HashMap; */
    public Object mRetainedFragments;
    public boolean mStateAutomaticallySaved;
    /** Ljava/util/HashMap; */
    public Object mViewModelStores;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.FragmentManagerViewModel$1.$allocate();
        ((api.androidx.fragment.app.FragmentManagerViewModel$1) o0).$init();
        api.androidx.fragment.app.FragmentManagerViewModel.FACTORY = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasBeenCleared = i0;
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasSavedSnapshot = i0;
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mIsStateSaved = i0;
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mStateAutomaticallySaved = arg1;
        return;
    }

    /** clearNonConfigStateInternal(Ljava/lang/String;Z)V */
    public static void clearNonConfigStateInternal(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentManagerViewModel.class);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (arg2 == 0) { block = 5; continue; }
                case 2:
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) o0).mChildNonConfigs;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    ((api.java.util.ArrayList) oA2).addAll(o1);
                    oA2 = ((api.java.util.ArrayList) oA2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) oA2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o0).clearNonConfigState(o1, i2);
                    block = 3; continue;
                case 5:
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o0).onCleared();
                    oA2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    ((api.java.util.HashMap) oA2).remove(arg1);
                case 6:
                    oA2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    oA2 = ((api.java.util.HashMap) oA2).get(arg1);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.lifecycle.ViewModelStore.class);
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.lifecycle.ViewModelStore) oA2).clear();
                    oA2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    ((api.java.util.HashMap) oA2).remove(arg1);
                case 8:
                    return;
            }
        }
    }

    /** getInstance(Landroidx/lifecycle/ViewModelStore;)Landroidx/fragment/app/FragmentManagerViewModel; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider.$allocate();
        o1 = api.androidx.fragment.app.FragmentManagerViewModel.FACTORY;
        ((api.androidx.lifecycle.ViewModelProvider) o0).$init(arg1, o1);
        arg1 = api.androidx.fragment.app.FragmentManagerViewModel.class;
        arg1 = ((api.androidx.lifecycle.ViewModelProvider) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentManagerViewModel.class);
        return arg1;
    }

    /** addRetainedFragment(Landroidx/fragment/app/Fragment;)V */
    public static void addRetainedFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mIsStateSaved;
                    o1 = "FragmentManager";
                    i2 = 2;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = "Ignoring addRetainedFragment as the state is already saved";
                    api.android.util.Log.v(o1, arg1);
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    i0 = ((api.java.util.HashMap) o0).containsKey(o3);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.java.util.HashMap) o0).put(o3, arg1);
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Updating retained Fragments: Added ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** clearNonConfigState(Landroidx/fragment/app/Fragment;Z)V */
    public static void clearNonConfigState(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Clearing non-config state for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) self).clearNonConfigStateInternal(arg1, arg2);
                    return;
            }
        }
    }

    /** clearNonConfigState(Ljava/lang/String;Z)V */
    public static void clearNonConfigState$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Clearing non-config state for saved state of Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    ((api.androidx.fragment.app.FragmentManagerViewModel) self).clearNonConfigStateInternal(arg1, arg2);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.androidx.fragment.app.FragmentManagerViewModel.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentManagerViewModel.class);
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o3 = ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).mRetainedFragments;
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    o3 = ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).mChildNonConfigs;
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    arg1 = ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).mViewModelStores;
                    iA1 = ((api.java.lang.Object) o2).$equals(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
                case 11:
                    return i1;
            }
        }
    }

    /** findRetainedFragmentByWho(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findRetainedFragmentByWho(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.Fragment.class);
        return arg1;
    }

    /** getChildNonConfig(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentManagerViewModel; */
    public static Object getChildNonConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentManagerViewModel.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.FragmentManagerViewModel.$allocate();
                    i1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mStateAutomaticallySaved;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o0).$init(i1);
                    o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getRetainedFragments()Ljava/util/Collection; */
    public static Object getRetainedFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
        o1 = ((api.java.util.HashMap) o1).values();
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** getSnapshot()Landroidx/fragment/app/FragmentManagerNonConfig; */
    public static Object getSnapshot(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    o2 = ((api.java.util.HashMap) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getValue();
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentManagerViewModel.class);
                    o4 = ((api.androidx.fragment.app.FragmentManagerViewModel) o4).getSnapshot();
                    if (o4 == null) { block = 5; continue; }
                case 7:
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.java.util.HashMap) o0).put(o3, o4);
                    block = 5; continue;
                case 8:
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasSavedSnapshot = i2;
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    i2 = ((api.java.util.HashMap) o2).isEmpty();
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    i2 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    i2 = ((api.java.util.HashMap) o2).isEmpty();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    return o1;
                case 12:
                    o1 = api.androidx.fragment.app.FragmentManagerNonConfig.$allocate();
                    o2 = api.java.util.ArrayList.$allocate();
                    o3 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o3 = ((api.java.util.HashMap) o3).values();
                    ((api.java.util.ArrayList) o2).$init(o3);
                    o3 = api.java.util.HashMap.$allocate();
                    o4 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    ((api.java.util.HashMap) o3).$init(o4);
                    ((api.androidx.fragment.app.FragmentManagerNonConfig) o1).$init(o2, o0, o3);
                    return o1;
            }
        }
    }

    /** getViewModelStore(Landroidx/fragment/app/Fragment;)Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ViewModelStore.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ViewModelStore.$allocate();
                    ((api.androidx.lifecycle.ViewModelStore) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isCleared()Z */
    public static int isCleared(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasBeenCleared;
        return i0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "onCleared called for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasBeenCleared = i0;
                    return;
            }
        }
    }

    /** removeRetainedFragment(Landroidx/fragment/app/Fragment;)V */
    public static void removeRetainedFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mIsStateSaved;
                    o1 = "FragmentManager";
                    i2 = 2;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = "Ignoring removeRetainedFragment as the state is already saved";
                    api.android.util.Log.v(o1, arg1);
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.java.util.HashMap) o0).remove(o3);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Updating retained Fragments: Removed ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o1, arg1);
                case 7:
                    return;
            }
        }
    }

    /** restoreFromSnapshot(Landroidx/fragment/app/FragmentManagerNonConfig;)V */
    public static void restoreFromSnapshot(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    ((api.java.util.HashMap) o0).clear();
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    ((api.java.util.HashMap) o0).clear();
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    ((api.java.util.HashMap) o0).clear();
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManagerNonConfig) arg1).getFragments();
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 3; continue; }
                case 5:
                    o2 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o3 = ((api.androidx.fragment.app.Fragment) o1).mWho;
                    ((api.java.util.HashMap) o2).put(o3, o1);
                    block = 3; continue;
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentManagerNonConfig) arg1).getChildNonConfigs();
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = api.androidx.fragment.app.FragmentManagerViewModel.$allocate();
                    i3 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mStateAutomaticallySaved;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o2).$init(i3);
                    o3 = ((api.java.util.Map$Entry) o1).getValue();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentManagerNonConfig.class);
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o2).restoreFromSnapshot(o3);
                    o3 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.java.util.HashMap) o3).put(o1, o2);
                    block = 8; continue;
                case 10:
                    arg1 = ((api.androidx.fragment.app.FragmentManagerNonConfig) arg1).getViewModelStores();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    ((api.java.util.HashMap) o0).putAll(arg1);
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasSavedSnapshot = iA1;
                    return;
            }
        }
    }

    /** setIsStateSaved(Z)V */
    public static void setIsStateSaved(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentManagerViewModel) self).mIsStateSaved = arg1;
        return;
    }

    /** shouldDestroy(Landroidx/fragment/app/Fragment;)Z */
    public static int shouldDestroy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    iA1 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    i0 = 1;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mStateAutomaticallySaved;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasBeenCleared;
                    return iA1;
                case 4:
                    iA1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mHasSavedSnapshot;
                    iA1 = iA1 ^ i0;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "FragmentManagerViewModel{";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    i1 = api.java.lang.System.identityHashCode(self);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "} Fragments (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mRetainedFragments;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    o3 = ", ";
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    block = 1; continue;
                case 4:
                    o1 = ") Child Non Config (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mChildNonConfigs;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    block = 5; continue;
                case 8:
                    o1 = ") ViewModelStores (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentManagerViewModel) self).mViewModelStores;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    block = 9; continue;
                case 12:
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
