package lowered.androidx.fragment.app;

/** FragmentStatePagerAdapter.java (androidx.fragment.app.FragmentStatePagerAdapter) */
public abstract class FragmentStatePagerAdapter {
    public static final int BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT = 1;
    public static final int BEHAVIOR_SET_USER_VISIBLE_HINT = 0;
    public static final boolean DEBUG = false;
    public static final String TAG = "FragmentStatePagerAdapt";
    public int mBehavior;
    /** Landroidx/fragment/app/FragmentTransaction; */
    public Object mCurTransaction;
    /** Landroidx/fragment/app/Fragment; */
    public Object mCurrentPrimaryItem;
    public boolean mExecutingFinishUpdate;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;
    /** Ljava/util/ArrayList; */
    public Object mFragments;
    /** Ljava/util/ArrayList; */
    public Object mSavedState;

    /** getItem(I)Landroidx/fragment/app/Fragment; */
    public abstract Object getItem(int arg1);

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentManager;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.androidx.viewpager.widget.PagerAdapter) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction = o0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments = o1;
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem = o0;
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager = arg1;
        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mBehavior = arg2;
        return;
    }

    /** destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V */
    public static void destroyItem(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.fragment.app.Fragment.class);
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction = arg1;
                case 2:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    i0 = 0;
                    o0 = null;
                    if (iA1 > arg2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    ((api.java.util.ArrayList) arg1).add(o0);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    i1 = ((api.androidx.fragment.app.Fragment) arg3).isAdded();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).saveFragmentInstanceState(arg3);
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    ((api.java.util.ArrayList) arg1).set(arg2, o1);
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    ((api.java.util.ArrayList) arg1).set(arg2, o0);
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).remove(arg3);
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem;
                    iA1 = ((api.androidx.fragment.app.Fragment) arg3).$equals(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem = o0;
                case 9:
                    return;
            }
        }
    }

    /** finishUpdate(Landroid/view/ViewGroup;)V */
    public static void finishUpdate(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mExecutingFinishUpdate;
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mExecutingFinishUpdate = i0;
                        ((api.androidx.fragment.app.FragmentTransaction) arg1).commitNowAllowingStateLoss();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mExecutingFinishUpdate = i1;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mExecutingFinishUpdate = i1;
                    throw (Throwable) arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction = arg1;
                case 7:
                    return;
            }
        }
    }

    /** instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object; */
    public static Object instantiateItem(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= arg2) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction = o0;
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).getItem(arg2);
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= arg2) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    o1 = ((api.java.util.ArrayList) o1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment$SavedState.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.fragment.app.Fragment) o0).setInitialSavedState(o1);
                case 8:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 > arg2) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 8; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) o0).setMenuVisibility(i1);
                    i2 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mBehavior;
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.fragment.app.Fragment) o0).setUserVisibleHint(i1);
                case 12:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    ((api.java.util.ArrayList) o1).set(arg2, o0);
                    oA2 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    iA1 = ((api.android.view.View) arg1).getId();
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).add(iA1, o0);
                    iA1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mBehavior;
                    arg2 = 1;
                    if (iA1 != arg2) { block = 14; continue; }
                case 13:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    oA2 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(o0, oA2);
                case 14:
                    return o0;
            }
        }
    }

    /** isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z */
    public static int isViewFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.fragment.app.Fragment.class);
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).getView();
                    if (arg2 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** restoreState(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V */
    public static void restoreState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    ((api.android.os.Bundle) arg1).setClassLoader(arg2);
                    arg2 = "states";
                    arg2 = ((api.android.os.Bundle) arg1).getParcelableArray(arg2);
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    ((api.java.util.ArrayList) o0).clear();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    i1 = i0;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    o3 = ((Object[]) arg2)[i1];
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment$SavedState.class);
                    ((api.java.util.ArrayList) o2).add(o3);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    arg2 = ((api.android.os.BaseBundle) arg1).keySet();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = "f";
                    i2 = ((api.java.lang.String) o1).startsWith(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    i2 = 1;
                    o2 = ((api.java.lang.String) o1).substring(i2);
                    i2 = api.java.lang.Integer.parseInt(o2);
                    o3 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getFragment(arg1, o1);
                    if (o3 == null) { block = 12; continue; }
                case 9:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 > i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    i4 = 0;
                    o4 = null;
                    ((api.java.util.ArrayList) o1).add(o4);
                    block = 9; continue;
                case 11:
                    ((api.androidx.fragment.app.Fragment) o3).setMenuVisibility(i0);
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    ((api.java.util.ArrayList) o1).set(i2, o3);
                    block = 6; continue;
                case 12:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Bad fragment at key ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "FragmentStatePagerAdapt";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, o1);
                    block = 6; continue;
                case 13:
                    return;
            }
        }
    }

    /** saveState()Landroid/os/Parcelable; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    o1 = new api.androidx.fragment.app.Fragment$SavedState[i1];
                    o2 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mSavedState;
                    ((api.java.util.ArrayList) o2).toArray(o1);
                    o2 = "states";
                    ((api.android.os.Bundle) o0).putParcelableArray(o2, o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 11; continue; }
                case 5:
                    o2 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragments;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    if (o2 == null) { block = 10; continue; }
                case 6:
                    i3 = ((api.androidx.fragment.app.Fragment) o2).isAdded();
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                case 9:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "f";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o4 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o4).putFragment(o0, o3, o2);
                case 10:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** setPrimaryItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V */
    public static void setPrimaryItem(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.fragment.app.Fragment.class);
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem;
                    if (arg3 == arg1) { block = 13; continue; }
                case 1:
                    arg2 = 1;
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).setMenuVisibility(i0);
                    iA1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mBehavior;
                    if (iA1 != arg2) { block = 6; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction = arg1;
                case 5:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    o0 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem;
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(o0, o1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem;
                    ((api.androidx.fragment.app.Fragment) arg1).setUserVisibleHint(i0);
                case 7:
                    ((api.androidx.fragment.app.Fragment) arg3).setMenuVisibility(arg2);
                    iA1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mBehavior;
                    if (iA1 != arg2) { block = 11; continue; }
                case 8:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction = arg1;
                case 10:
                    arg1 = ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurTransaction;
                    oA2 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(arg3, oA2);
                    block = 12; continue;
                case 11:
                    ((api.androidx.fragment.app.Fragment) arg3).setUserVisibleHint(arg2);
                case 12:
                    ((api.androidx.fragment.app.FragmentStatePagerAdapter) self).mCurrentPrimaryItem = arg3;
                case 13:
                    return;
            }
        }
    }

    /** startUpdate(Landroid/view/ViewGroup;)V */
    public static void startUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg1).getId();
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "ViewPager with adapter ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " requires a view id";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
