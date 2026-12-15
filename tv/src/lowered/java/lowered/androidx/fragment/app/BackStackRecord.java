package lowered.androidx.fragment.app;

/** BackStackRecord.java (androidx.fragment.app.BackStackRecord) */
public final class BackStackRecord {
    public static final String TAG = "FragmentManager";
    public boolean mBeingSaved;
    public boolean mCommitted;
    public int mIndex;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mManager;

    /** <init>(Landroidx/fragment/app/BackStackRecord;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.BackStackRecord) arg1).mManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragmentFactory();
                    o1 = ((api.androidx.fragment.app.BackStackRecord) arg1).mManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getHost();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) arg1).mManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getHost();
                    o1 = ((api.androidx.fragment.app.FragmentHostCallback) o1).getContext();
                    o1 = ((api.android.content.Context) o1).getClassLoader();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.androidx.fragment.app.FragmentTransaction) self).$init(o0, o1, arg1);
                    i0 = -1;
                    ((api.androidx.fragment.app.BackStackRecord) self).mIndex = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.BackStackRecord) self).mBeingSaved = i0;
                    o0 = ((api.androidx.fragment.app.BackStackRecord) arg1).mManager;
                    ((api.androidx.fragment.app.BackStackRecord) self).mManager = o0;
                    i0 = ((api.androidx.fragment.app.BackStackRecord) arg1).mCommitted;
                    ((api.androidx.fragment.app.BackStackRecord) self).mCommitted = i0;
                    i0 = ((api.androidx.fragment.app.BackStackRecord) arg1).mIndex;
                    ((api.androidx.fragment.app.BackStackRecord) self).mIndex = i0;
                    iA1 = ((api.androidx.fragment.app.BackStackRecord) arg1).mBeingSaved;
                    ((api.androidx.fragment.app.BackStackRecord) self).mBeingSaved = iA1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) arg1).getFragmentFactory();
                    o1 = ((api.androidx.fragment.app.FragmentManager) arg1).getHost();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.FragmentManager) arg1).getHost();
                    o1 = ((api.androidx.fragment.app.FragmentHostCallback) o1).getContext();
                    o1 = ((api.android.content.Context) o1).getClassLoader();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.androidx.fragment.app.FragmentTransaction) self).$init(o0, o1);
                    i0 = -1;
                    ((api.androidx.fragment.app.BackStackRecord) self).mIndex = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.BackStackRecord) self).mBeingSaved = i0;
                    ((api.androidx.fragment.app.BackStackRecord) self).mManager = arg1;
                    return;
            }
        }
    }

    /** bumpBackStackNesting(I)V */
    public static void bumpBackStackNesting(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mAddToBackStack;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 2;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o2 = "FragmentManager";
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Bump nesting in ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o3 = " by ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o2, o1);
                case 4:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (i3 >= i1) { block = 10; continue; }
                case 6:
                    o4 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o4).mFragment;
                    if (o5 == null) { block = 9; continue; }
                case 7:
                    i6 = ((api.androidx.fragment.app.Fragment) o5).mBackStackNesting;
                    i6 = i6 + arg1;
                    ((api.androidx.fragment.app.Fragment) o5).mBackStackNesting = i6;
                    i5 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Bump nesting of ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o4).mFragment;
                    ((api.java.lang.StringBuilder) o5).append$2(o6);
                    o6 = " to ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o4).mFragment;
                    i4 = ((api.androidx.fragment.app.Fragment) o4).mBackStackNesting;
                    ((api.java.lang.StringBuilder) o5).append(i4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.android.util.Log.v(o2, o4);
                case 9:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }

    /** collapseOps()V */
    public static void collapseOps(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 13; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mFromExpandedOp;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mCmd;
                    i3 = 8;
                    i4 = 0;
                    o4 = null;
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mFromExpandedOp = i4;
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i2 = i0 + -1;
                    ((api.java.util.ArrayList) o1).remove(i2);
                    i0 = i0 + -1;
                    block = 12; continue;
                case 6:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mFragment;
                    i2 = ((api.androidx.fragment.app.Fragment) o2).mContainerId;
                    i3 = 2;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mCmd = i3;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mFromExpandedOp = i4;
                    i1 = i0 + -1;
                case 7:
                    if (i1 < 0) { block = 12; continue; }
                case 8:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFromExpandedOp;
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFragment;
                    i3 = ((api.androidx.fragment.app.Fragment) o3).mContainerId;
                    if (i3 != i2) { block = 11; continue; }
                case 10:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    ((api.java.util.ArrayList) o3).remove(i1);
                    i0 = i0 + -1;
                case 11:
                    i1 = i1 + -1;
                    block = 7; continue;
                case 12:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 13:
                    return;
            }
        }
    }

    /** commit()I */
    public static int commit(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.androidx.fragment.app.BackStackRecord) self).commitInternal(i0);
        return i0;
    }

    /** commitAllowingStateLoss()I */
    public static int commitAllowingStateLoss(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        i0 = ((api.androidx.fragment.app.BackStackRecord) self).commitInternal(i0);
        return i0;
    }

    /** commitInternal(Z)I */
    public static int commitInternal(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.BackStackRecord) self).mCommitted;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Commit: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                    o0 = api.androidx.fragment.app.LogWriter.$allocate();
                    ((api.androidx.fragment.app.LogWriter) o0).$init(o1);
                    o1 = api.java.io.PrintWriter.$allocate();
                    ((api.java.io.PrintWriter) o1).$init(o0);
                    o0 = "  ";
                    ((api.androidx.fragment.app.BackStackRecord) self).dump(o0, o1);
                    ((api.java.io.PrintWriter) o1).close();
                case 3:
                    i0 = 1;
                    ((api.androidx.fragment.app.BackStackRecord) self).mCommitted = i0;
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mAddToBackStack;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).allocBackStackIndex();
                    ((api.androidx.fragment.app.BackStackRecord) self).mIndex = i0;
                    block = 6; continue;
                case 5:
                    i0 = -1;
                    ((api.androidx.fragment.app.BackStackRecord) self).mIndex = i0;
                case 6:
                    o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).enqueueAction(self, arg1);
                    arg1 = ((api.androidx.fragment.app.BackStackRecord) self).mIndex;
                    return arg1;
                case 7:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "commit already called";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** commitNow()V */
    public static void commitNow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.FragmentTransaction) self).disallowAddToBackStack();
        o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.FragmentManager) o0).execSingleAction(self, i1);
        return;
    }

    /** commitNowAllowingStateLoss()V */
    public static void commitNowAllowingStateLoss(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.FragmentTransaction) self).disallowAddToBackStack();
        o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
        i1 = 1;
        ((api.androidx.fragment.app.FragmentManager) o0).execSingleAction(self, i1);
        return;
    }

    /** detach(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object detach(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot detach Fragment attached to a different FragmentManager. Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).$toString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is already attached to a FragmentManager.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).$parent$detach(arg1);
                    return arg1;
            }
        }
    }

    /** doAddOp(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V */
    public static void doAddOp(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA1 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).$parent$doAddOp(arg1, arg2, arg3, arg4);
        oA1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
        ((api.androidx.fragment.app.Fragment) arg2).mFragmentManager = oA1;
        return;
    }

    /** dump(Ljava/lang/String;Ljava/io/PrintWriter;)V */
    public static void dump(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.BackStackRecord) self).dump(arg1, arg2, i0);
        return;
    }

    /** dump(Ljava/lang/String;Ljava/io/PrintWriter;Z)V */
    public static void dump$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 15; continue; }
                case 1:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "mName=";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mName;
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = " mIndex=";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.BackStackRecord) self).mIndex;
                    ((api.java.io.PrintWriter) arg2).print(i0);
                    o0 = " mCommitted=";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.BackStackRecord) self).mCommitted;
                    ((api.java.io.PrintWriter) arg2).println(i0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mTransition;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "mTransition=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mTransition;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).print(o0);
                case 3:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mEnterAnim;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mExitAnim;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "mEnterAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mEnterAnim;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = " mExitAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mExitAnim;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).println(o0);
                case 6:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mPopEnterAnim;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mPopExitAnim;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "mPopEnterAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mPopEnterAnim;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = " mPopExitAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mPopExitAnim;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).println(o0);
                case 9:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes;
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleText;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "mBreadCrumbTitleRes=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = " mBreadCrumbTitleText=";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleText;
                    ((api.java.io.PrintWriter) arg2).println$2(o0);
                case 12:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes;
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleText;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "mBreadCrumbShortTitleRes=#";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = " mBreadCrumbShortTitleText=";
                    ((api.java.io.PrintWriter) arg2).print(o0);
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleText;
                    ((api.java.io.PrintWriter) arg2).println$2(o0);
                case 15:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 39; continue; }
                case 16:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o0 = "Operations:";
                    ((api.java.io.PrintWriter) arg2).println(o0);
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 17:
                    if (i1 >= i0) { block = 39; continue; }
                case 18:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mCmd;
                    switch (i3) {
                        case 0: block = 30; continue;
                        case 1: block = 29; continue;
                        case 2: block = 28; continue;
                        case 3: block = 27; continue;
                        case 4: block = 26; continue;
                        case 5: block = 25; continue;
                        case 6: block = 24; continue;
                        case 7: block = 23; continue;
                        case 8: block = 22; continue;
                        case 9: block = 21; continue;
                        case 10: block = 20; continue;
                    }
                case 19:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "cmd=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mCmd;
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 31; continue;
                case 20:
                    o3 = "OP_SET_MAX_LIFECYCLE";
                    block = 31; continue;
                case 21:
                    o3 = "UNSET_PRIMARY_NAV";
                    block = 31; continue;
                case 22:
                    o3 = "SET_PRIMARY_NAV";
                    block = 31; continue;
                case 23:
                    o3 = "ATTACH";
                    block = 31; continue;
                case 24:
                    o3 = "DETACH";
                    block = 31; continue;
                case 25:
                    o3 = "SHOW";
                    block = 31; continue;
                case 26:
                    o3 = "HIDE";
                    block = 31; continue;
                case 27:
                    o3 = "REMOVE";
                    block = 31; continue;
                case 28:
                    o3 = "REPLACE";
                    block = 31; continue;
                case 29:
                    o3 = "ADD";
                    block = 31; continue;
                case 30:
                    o3 = "NULL";
                case 31:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o4 = "  Op #";
                    ((api.java.io.PrintWriter) arg2).print(o4);
                    ((api.java.io.PrintWriter) arg2).print(i1);
                    o4 = ": ";
                    ((api.java.io.PrintWriter) arg2).print(o4);
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    o3 = " ";
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    ((api.java.io.PrintWriter) arg2).println$2(o3);
                    if (arg3 == 0) { block = 38; continue; }
                case 32:
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    if (i3 != 0) { block = 34; continue; }
                case 33:
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    if (i3 == 0) { block = 35; continue; }
                case 34:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o3 = "enterAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    o3 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    o3 = " exitAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    o3 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.io.PrintWriter) arg2).println(o3);
                case 35:
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    if (i3 != 0) { block = 37; continue; }
                case 36:
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    if (i3 == 0) { block = 38; continue; }
                case 37:
                    ((api.java.io.PrintWriter) arg2).print(arg1);
                    o3 = "popEnterAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    o3 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    o3 = " popExitAnim=#";
                    ((api.java.io.PrintWriter) arg2).print(o3);
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    o2 = api.java.lang.Integer.toHexString(i2);
                    ((api.java.io.PrintWriter) arg2).println(o2);
                case 38:
                    i1 = i1 + 1;
                    block = 17; continue;
                case 39:
                    return;
            }
        }
    }

    /** executeOps()V */
    public static void executeOps(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 16; continue; }
                case 2:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFragment;
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    i5 = ((api.androidx.fragment.app.BackStackRecord) self).mBeingSaved;
                    ((api.androidx.fragment.app.Fragment) o4).mBeingSaved = i5;
                    ((api.androidx.fragment.app.Fragment) o4).setPopDirection(i1);
                    i5 = ((api.androidx.fragment.app.FragmentTransaction) self).mTransition;
                    ((api.androidx.fragment.app.Fragment) o4).setNextTransition(i5);
                    o5 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames;
                    o6 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementTargetNames;
                    ((api.androidx.fragment.app.Fragment) o4).setSharedElementNames(o5, o6);
                case 4:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCmd;
                    switch (i5) {
                        case 1: block = 14; continue;
                        case 2: block = 5; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                    }
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown cmd: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCmd;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o5 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCurrentMaxState;
                    ((api.androidx.fragment.app.FragmentManager) o5).setMaxLifecycle(o4, o3);
                    block = 15; continue;
                case 7:
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.fragment.app.FragmentManager) o3).setPrimaryNavigationFragment(o4);
                    block = 15; continue;
                case 8:
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).setPrimaryNavigationFragment(o4);
                    block = 15; continue;
                case 9:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o4).setAnimations(i5, i6, i7, i3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).setExitAnimationOrder(o4, i1);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).attachFragment(o4);
                    block = 15; continue;
                case 10:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o4).setAnimations(i5, i6, i7, i3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).detachFragment(o4);
                    block = 15; continue;
                case 11:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o4).setAnimations(i5, i6, i7, i3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).setExitAnimationOrder(o4, i1);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).showFragment(o4);
                    block = 15; continue;
                case 12:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o4).setAnimations(i5, i6, i7, i3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).hideFragment(o4);
                    block = 15; continue;
                case 13:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o4).setAnimations(i5, i6, i7, i3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).removeFragment(o4);
                    block = 15; continue;
                case 14:
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o4).setAnimations(i5, i6, i7, i3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).setExitAnimationOrder(o4, i1);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o3).addFragment(o4);
                case 15:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** executePopOps()V */
    public static void executePopOps(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 16; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i4 = ((api.androidx.fragment.app.BackStackRecord) self).mBeingSaved;
                    ((api.androidx.fragment.app.Fragment) o3).mBeingSaved = i4;
                    ((api.androidx.fragment.app.Fragment) o3).setPopDirection(i1);
                    i4 = ((api.androidx.fragment.app.FragmentTransaction) self).mTransition;
                    i4 = api.androidx.fragment.app.FragmentManager.reverseTransit(i4);
                    ((api.androidx.fragment.app.Fragment) o3).setNextTransition(i4);
                    o4 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementTargetNames;
                    o5 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames;
                    ((api.androidx.fragment.app.Fragment) o3).setSharedElementNames(o4, o5);
                case 4:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mCmd;
                    switch (i4) {
                        case 1: block = 14; continue;
                        case 2: block = 5; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                    }
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Unknown cmd: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mCmd;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o4 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mOldMaxState;
                    ((api.androidx.fragment.app.FragmentManager) o4).setMaxLifecycle(o3, o2);
                    block = 15; continue;
                case 7:
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).setPrimaryNavigationFragment(o3);
                    block = 15; continue;
                case 8:
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.fragment.app.FragmentManager) o2).setPrimaryNavigationFragment(o3);
                    block = 15; continue;
                case 9:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o3).setAnimations(i4, i5, i6, i2);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).setExitAnimationOrder(o3, i1);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).detachFragment(o3);
                    block = 15; continue;
                case 10:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o3).setAnimations(i4, i5, i6, i2);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).attachFragment(o3);
                    block = 15; continue;
                case 11:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o3).setAnimations(i4, i5, i6, i2);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).setExitAnimationOrder(o3, i1);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).hideFragment(o3);
                    block = 15; continue;
                case 12:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o3).setAnimations(i4, i5, i6, i2);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).showFragment(o3);
                    block = 15; continue;
                case 13:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o3).setAnimations(i4, i5, i6, i2);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).addFragment(o3);
                    block = 15; continue;
                case 14:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mEnterAnim;
                    i5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mExitAnim;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopEnterAnim;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment) o3).setAnimations(i4, i5, i6, i2);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).setExitAnimationOrder(o3, i1);
                    o2 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) o2).removeFragment(o3);
                case 15:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** expandOps(Ljava/util/ArrayList;Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment; */
    public static Object expandOps(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o3 = arg2;
                    i4 = 0;
                    o4 = null;
                case 1:
                    o5 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (i4 >= i5) { block = 26; continue; }
                case 2:
                    o5 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mCmd;
                    i7 = 1;
                    if (i6 == i7) { block = 24; continue; }
                case 3:
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i10 = 3;
                    i11 = 9;
                    if (i6 == i8) { block = 12; continue; }
                case 4:
                    if (i6 == i10) { block = 10; continue; }
                case 5:
                    i8 = 6;
                    if (i6 == i8) { block = 10; continue; }
                case 6:
                    i8 = 7;
                    if (i6 == i8) { block = 24; continue; }
                case 7:
                    i8 = 8;
                    if (i6 == i8) { block = 9; continue; }
                case 8:
                    block = 25; continue;
                case 9:
                    o6 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    o8 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o8).$init(i11, o3, i7);
                    ((api.java.util.ArrayList) o6).add(i4, o8);
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFromExpandedOp = i7;
                    i4 = i4 + 1;
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFragment;
                    block = 25; continue;
                case 10:
                    o6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFragment;
                    ((api.java.util.ArrayList) o1).remove(o6);
                    o5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFragment;
                    if (o5 != o3) { block = 25; continue; }
                case 11:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    o6 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o6).$init(i11, o5);
                    ((api.java.util.ArrayList) o3).add(i4, o6);
                    i4 = i4 + 1;
                    o3 = o9;
                    block = 25; continue;
                case 12:
                    o6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFragment;
                    i8 = ((api.androidx.fragment.app.Fragment) o6).mContainerId;
                    i12 = ((api.java.util.ArrayList) arg1).size();
                    i12 = i12 - i7;
                    i13 = 0;
                    o13 = null;
                case 13:
                    if (i12 < 0) { block = 21; continue; }
                case 14:
                    o14 = ((api.java.util.ArrayList) o1).get(i12);
                    o14 = bridge.Runtime.cast(o14, api.androidx.fragment.app.Fragment.class);
                    i15 = ((api.androidx.fragment.app.Fragment) o14).mContainerId;
                    if (i15 != i8) { block = 20; continue; }
                case 15:
                    if (o14 != o6) { block = 17; continue; }
                case 16:
                    i13 = i7;
                    block = 20; continue;
                case 17:
                    if (o14 != o3) { block = 19; continue; }
                case 18:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    o15 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o15).$init(i11, o14, i7);
                    ((api.java.util.ArrayList) o3).add(i4, o15);
                    i4 = i4 + 1;
                    o3 = o9;
                case 19:
                    o15 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o15).$init(i10, o14, i7);
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mEnterAnim;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o15).mEnterAnim = i2;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mPopEnterAnim;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o15).mPopEnterAnim = i2;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mExitAnim;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o15).mExitAnim = i2;
                    i2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mPopExitAnim;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o15).mPopExitAnim = i2;
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    ((api.java.util.ArrayList) o2).add(i4, o15);
                    ((api.java.util.ArrayList) o1).remove(o14);
                    i4 = i4 + i7;
                case 20:
                    i12 = i12 + -1;
                    block = 13; continue;
                case 21:
                    if (i13 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    ((api.java.util.ArrayList) o2).remove(i4);
                    i4 = i4 + -1;
                    block = 25; continue;
                case 23:
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mCmd = i7;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFromExpandedOp = i7;
                    ((api.java.util.ArrayList) o1).add(o6);
                    block = 25; continue;
                case 24:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o5).mFragment;
                    ((api.java.util.ArrayList) o1).add(o2);
                case 25:
                    i4 = i4 + i7;
                    block = 1; continue;
                case 26:
                    return o3;
            }
        }
    }

    /** generateOps(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z */
    public static int generateOps(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Run: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    ((api.java.util.ArrayList) arg1).add(self);
                    arg1 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.ArrayList) arg2).add(arg1);
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) self).mAddToBackStack;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.androidx.fragment.app.FragmentManager) arg1).addBackStackState(self);
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getBreadCrumbShortTitle()Ljava/lang/CharSequence; */
    public static Object getBreadCrumbShortTitle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getHost();
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    i1 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes;
                    o0 = ((api.android.content.Context) o0).getText(i1);
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleText;
                    return o0;
            }
        }
    }

    /** getBreadCrumbShortTitleRes()I */
    public static int getBreadCrumbShortTitleRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes;
        return i0;
    }

    /** getBreadCrumbTitle()Ljava/lang/CharSequence; */
    public static Object getBreadCrumbTitle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getHost();
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    i1 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes;
                    o0 = ((api.android.content.Context) o0).getText(i1);
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleText;
                    return o0;
            }
        }
    }

    /** getBreadCrumbTitleRes()I */
    public static int getBreadCrumbTitleRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes;
        return i0;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.BackStackRecord) self).mIndex;
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mName;
        return o0;
    }

    /** hide(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object hide(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot hide Fragment attached to a different FragmentManager. Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).$toString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is already attached to a FragmentManager.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).$parent$hide(arg1);
                    return arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
        i0 = ((api.java.util.ArrayList) o0).isEmpty();
        return i0;
    }

    /** remove(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot remove Fragment attached to a different FragmentManager. Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).$toString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is already attached to a FragmentManager.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).$parent$remove(arg1);
                    return arg1;
            }
        }
    }

    /** runOnCommitRunnables()V */
    public static void runOnCommitRunnables(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Runnable.class);
                    ((api.java.lang.Runnable) o1).run();
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables = o0;
                case 5:
                    return;
            }
        }
    }

    /** setMaxLifecycle(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/Lifecycle$State;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setMaxLifecycle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    if (o0 != o1) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    o1 = "Cannot set maximum Lifecycle to ";
                    if (arg2 != o0) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mState;
                    i2 = -1;
                    if (i0 > i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = " after the Fragment has been created";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    o0 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (arg2 == o0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).$parent$setMaxLifecycle(arg1, arg2);
                    return arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setPrimaryNavigationFragment(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setPrimaryNavigationFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).$toString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is already attached to a FragmentManager.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).$parent$setPrimaryNavigationFragment(arg1);
                    return arg1;
            }
        }
    }

    /** show(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object show(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) self).mManager;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot show Fragment attached to a different FragmentManager. Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).$toString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is already attached to a FragmentManager.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).$parent$show(arg1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 128;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "BackStackEntry{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = api.java.lang.System.identityHashCode(self);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.BackStackRecord) self).mIndex;
                    if (i1 < 0) { block = 2; continue; }
                case 1:
                    o1 = " #";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.BackStackRecord) self).mIndex;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mName;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mName;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** trackAddedFragmentsInPop(Ljava/util/ArrayList;Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment; */
    public static Object trackAddedFragmentsInPop(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mCmd;
                    if (i3 == i1) { block = 10; continue; }
                case 3:
                    i4 = 3;
                    if (i3 == i4) { block = 9; continue; }
                case 4:
                    switch (i3) {
                        case 6: block = 9; continue;
                        case 7: block = 10; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                    }
                case 5:
                    block = 11; continue;
                case 6:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mOldMaxState;
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mCurrentMaxState = o3;
                    block = 11; continue;
                case 7:
                    arg2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    block = 11; continue;
                case 8:
                    iA2 = 0;
                    arg2 = null;
                    block = 11; continue;
                case 9:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    ((api.java.util.ArrayList) arg1).add(o2);
                    block = 11; continue;
                case 10:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    ((api.java.util.ArrayList) arg1).remove(o2);
                case 11:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 12:
                    return arg2;
            }
        }
    }
}
