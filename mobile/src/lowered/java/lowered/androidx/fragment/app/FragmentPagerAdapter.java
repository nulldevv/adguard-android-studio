package lowered.androidx.fragment.app;

/** FragmentPagerAdapter.java (androidx.fragment.app.FragmentPagerAdapter) */
public abstract class FragmentPagerAdapter {
    public static final int BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT = 1;
    public static final int BEHAVIOR_SET_USER_VISIBLE_HINT = 0;
    public static final boolean DEBUG = false;
    public static final String TAG = "FragmentPagerAdapter";
    public int mBehavior;
    /** Landroidx/fragment/app/FragmentTransaction; */
    public Object mCurTransaction;
    /** Landroidx/fragment/app/Fragment; */
    public Object mCurrentPrimaryItem;
    public boolean mExecutingFinishUpdate;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;

    /** getItem(I)Landroidx/fragment/app/Fragment; */
    public abstract Object getItem(int arg1);

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentPagerAdapter) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentManager;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.viewpager.widget.PagerAdapter) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction = o0;
        ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem = o0;
        ((api.androidx.fragment.app.FragmentPagerAdapter) self).mFragmentManager = arg1;
        ((api.androidx.fragment.app.FragmentPagerAdapter) self).mBehavior = arg2;
        return;
    }

    /** makeFragmentName(IJ)Ljava/lang/String; */
    public static Object makeFragmentName(int arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "android:switcher:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA0 = ":";
        ((api.java.lang.StringBuilder) o0).append(oA0);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA0;
    }

    /** destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V */
    public static void destroyItem(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.fragment.app.Fragment.class);
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction = arg1;
                case 2:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).detach(arg3);
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem;
                    iA1 = ((api.androidx.fragment.app.Fragment) arg3).$equals(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem = arg1;
                case 4:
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
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mExecutingFinishUpdate;
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        ((api.androidx.fragment.app.FragmentPagerAdapter) self).mExecutingFinishUpdate = i0;
                        ((api.androidx.fragment.app.FragmentTransaction) arg1).commitNowAllowingStateLoss();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mExecutingFinishUpdate = i1;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mExecutingFinishUpdate = i1;
                    throw (Throwable) arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction = arg1;
                case 7:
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

    /** instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object; */
    public static Object instantiateItem(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction = o0;
                case 2:
                    l0 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).getItemId(arg2);
                    i2 = ((api.android.view.View) arg1).getId();
                    o2 = api.androidx.fragment.app.FragmentPagerAdapter.makeFragmentName(i2, l0);
                    o3 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mFragmentManager;
                    o2 = ((api.androidx.fragment.app.FragmentManager) o3).findFragmentByTag(o2);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).attach(o2);
                    block = 5; continue;
                case 4:
                    o2 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).getItem(arg2);
                    oA2 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    i3 = ((api.android.view.View) arg1).getId();
                    iA1 = ((api.android.view.View) arg1).getId();
                    arg1 = api.androidx.fragment.app.FragmentPagerAdapter.makeFragmentName(iA1, l0);
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).add(i3, o2, arg1);
                case 5:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem;
                    if (o2 == arg1) { block = 9; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.Fragment) o2).setMenuVisibility(iA1);
                    arg2 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mBehavior;
                    i0 = 1;
                    if (arg2 != i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    oA2 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(o2, oA2);
                    block = 9; continue;
                case 8:
                    ((api.androidx.fragment.app.Fragment) o2).setUserVisibleHint(iA1);
                case 9:
                    return o2;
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
        return;
    }

    /** saveState()Landroid/os/Parcelable; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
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
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem;
                    if (arg3 == arg1) { block = 13; continue; }
                case 1:
                    arg2 = 1;
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).setMenuVisibility(i0);
                    iA1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mBehavior;
                    if (iA1 != arg2) { block = 6; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction = arg1;
                case 5:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    o0 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem;
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(o0, o1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem;
                    ((api.androidx.fragment.app.Fragment) arg1).setUserVisibleHint(i0);
                case 7:
                    ((api.androidx.fragment.app.Fragment) arg3).setMenuVisibility(arg2);
                    iA1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mBehavior;
                    if (iA1 != arg2) { block = 11; continue; }
                case 8:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction = arg1;
                case 10:
                    arg1 = ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurTransaction;
                    oA2 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).setMaxLifecycle(arg3, oA2);
                    block = 12; continue;
                case 11:
                    ((api.androidx.fragment.app.Fragment) arg3).setUserVisibleHint(arg2);
                case 12:
                    ((api.androidx.fragment.app.FragmentPagerAdapter) self).mCurrentPrimaryItem = arg3;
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
