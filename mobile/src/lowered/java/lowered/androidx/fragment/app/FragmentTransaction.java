package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentTransaction */
public abstract class FragmentTransaction {
    public static final int OP_ADD = 1;
    public static final int OP_ATTACH = 7;
    public static final int OP_DETACH = 6;
    public static final int OP_HIDE = 4;
    public static final int OP_NULL = 0;
    public static final int OP_REMOVE = 3;
    public static final int OP_REPLACE = 2;
    public static final int OP_SET_MAX_LIFECYCLE = 10;
    public static final int OP_SET_PRIMARY_NAV = 8;
    public static final int OP_SHOW = 5;
    public static final int OP_UNSET_PRIMARY_NAV = 9;
    public static final int TRANSIT_ENTER_MASK = 4096;
    public static final int TRANSIT_EXIT_MASK = 8192;
    public static final int TRANSIT_FRAGMENT_CLOSE = 8194;
    public static final int TRANSIT_FRAGMENT_FADE = 4099;
    public static final int TRANSIT_FRAGMENT_MATCH_ACTIVITY_CLOSE = 8197;
    public static final int TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN = 4100;
    public static final int TRANSIT_FRAGMENT_OPEN = 4097;
    public static final int TRANSIT_NONE = 0;
    public static final int TRANSIT_UNSET = -1;
    public boolean mAddToBackStack;
    public boolean mAllowAddToBackStack;
    public int mBreadCrumbShortTitleRes;
    /** Ljava/lang/CharSequence; */
    public Object mBreadCrumbShortTitleText;
    public int mBreadCrumbTitleRes;
    /** Ljava/lang/CharSequence; */
    public Object mBreadCrumbTitleText;
    /** Ljava/lang/ClassLoader; */
    public Object mClassLoader;
    /** Ljava/util/ArrayList; */
    public Object mCommitRunnables;
    public int mEnterAnim;
    public int mExitAnim;
    /** Landroidx/fragment/app/FragmentFactory; */
    public Object mFragmentFactory;
    public String mName;
    /** Ljava/util/ArrayList; */
    public Object mOps;
    public int mPopEnterAnim;
    public int mPopExitAnim;
    public boolean mReorderingAllowed;
    /** Ljava/util/ArrayList; */
    public Object mSharedElementSourceNames;
    /** Ljava/util/ArrayList; */
    public Object mSharedElementTargetNames;
    public int mTransition;

    /** commit()I */
    public abstract int commit();

    /** commitAllowingStateLoss()I */
    public abstract int commitAllowingStateLoss();

    /** commitNow()V */
    public abstract void commitNow();

    /** commitNowAllowingStateLoss()V */
    public abstract void commitNowAllowingStateLoss();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentTransaction) self).mOps = o0;
        i0 = 1;
        ((api.androidx.fragment.app.FragmentTransaction) self).mAllowAddToBackStack = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mReorderingAllowed = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mFragmentFactory = o0;
        ((api.androidx.fragment.app.FragmentTransaction) self).mClassLoader = o0;
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentFactory;Ljava/lang/ClassLoader;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentTransaction) self).mOps = o0;
        i0 = 1;
        ((api.androidx.fragment.app.FragmentTransaction) self).mAllowAddToBackStack = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mReorderingAllowed = i0;
        ((api.androidx.fragment.app.FragmentTransaction) self).mFragmentFactory = arg1;
        ((api.androidx.fragment.app.FragmentTransaction) self).mClassLoader = arg2;
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentFactory;Ljava/lang/ClassLoader;Landroidx/fragment/app/FragmentTransaction;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentTransaction) self).$init(arg1, arg2);
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mOps;
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
                    o1 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o1).$init(arg2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 3:
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mEnterAnim;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mEnterAnim = iA1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mExitAnim;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mExitAnim = iA1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mPopEnterAnim;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mPopEnterAnim = iA1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mPopExitAnim;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mPopExitAnim = iA1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mTransition;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mTransition = iA1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mAddToBackStack;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mAddToBackStack = iA1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mAllowAddToBackStack;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mAllowAddToBackStack = iA1;
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mName;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mName = arg1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mBreadCrumbShortTitleRes;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes = iA1;
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mBreadCrumbShortTitleText;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleText = arg1;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mBreadCrumbTitleRes;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes = iA1;
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mBreadCrumbTitleText;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleText = arg1;
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mSharedElementSourceNames;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames = arg1;
                    arg2 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mSharedElementSourceNames;
                    ((api.java.util.ArrayList) arg1).addAll(arg2);
                case 5:
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mSharedElementTargetNames;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementTargetNames = arg1;
                    arg2 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mSharedElementTargetNames;
                    ((api.java.util.ArrayList) arg1).addAll(arg2);
                case 7:
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg3).mReorderingAllowed;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mReorderingAllowed = iA1;
                    return;
            }
        }
    }

    /** createFragment(Ljava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment; */
    public static Object createFragment(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mFragmentFactory;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) self).mClassLoader;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg1 = ((api.androidx.fragment.app.FragmentFactory) o0).instantiate(o1, arg1);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.Fragment) arg1).setArguments(arg2);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "The FragmentManager must be attached to itshost to create a Fragment";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** add(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.fragment.app.FragmentTransaction) self).doAddOp(arg1, arg2, o0, i1);
        return self;
    }

    /** add(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.FragmentTransaction) self).doAddOp(arg1, arg2, arg3, i0);
        return self;
    }

    /** add(ILjava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add$3(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        arg2 = ((api.androidx.fragment.app.FragmentTransaction) self).createFragment(arg2, arg3);
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).add(arg1, arg2);
        return oA1;
    }

    /** add(ILjava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add$4(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        arg2 = ((api.androidx.fragment.app.FragmentTransaction) self).createFragment(arg2, arg3);
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).add(arg1, arg2, arg4);
        return oA1;
    }

    /** add(Landroid/view/ViewGroup;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add$5(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.fragment.app.Fragment) arg2).mContainer = arg1;
        iA1 = ((api.android.view.View) arg1).getId();
        arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).add(iA1, arg2, arg3);
        return arg1;
    }

    /** add(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.fragment.app.FragmentTransaction) self).doAddOp(i0, arg1, arg2, i1);
        return self;
    }

    /** add(Ljava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object add$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).createFragment(arg1, arg2);
        arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).add(arg1, arg3);
        return arg1;
    }

    /** addOp(Landroidx/fragment/app/FragmentTransaction$Op;)V */
    public static void addOp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mOps;
        ((api.java.util.ArrayList) o0).add(arg1);
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mEnterAnim;
        ((api.androidx.fragment.app.FragmentTransaction$Op) arg1).mEnterAnim = i0;
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mExitAnim;
        ((api.androidx.fragment.app.FragmentTransaction$Op) arg1).mExitAnim = i0;
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mPopEnterAnim;
        ((api.androidx.fragment.app.FragmentTransaction$Op) arg1).mPopEnterAnim = i0;
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mPopExitAnim;
        ((api.androidx.fragment.app.FragmentTransaction$Op) arg1).mPopExitAnim = i0;
        return;
    }

    /** addSharedElement(Landroid/view/View;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object addSharedElement(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.fragment.app.FragmentTransition.supportsTransition();
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat.getTransitionName(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementTargetNames = o0;
                    block = 6; continue;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementTargetNames;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg2);
                    o1 = "\' has already been added to the transaction.";
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementSourceNames;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) self).mSharedElementTargetNames;
                    ((api.java.util.ArrayList) arg1).add(arg2);
                    block = 10; continue;
                case 7:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "A shared element with the source name \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "A shared element with the target name \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Unique transitionNames are required for all sharedElements";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    return self;
            }
        }
    }

    /** addToBackStack(Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object addToBackStack(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mAllowAddToBackStack;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mAddToBackStack = i0;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mName = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This FragmentTransaction is not allowed to be added to the back stack.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** attach(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object attach(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 7;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }

    /** detach(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object detach(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 6;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }

    /** disallowAddToBackStack()Landroidx/fragment/app/FragmentTransaction; */
    public static Object disallowAddToBackStack(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mAddToBackStack;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentTransaction) self).mAllowAddToBackStack = i0;
                    return self;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This transaction is already being added to the back stack";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** doAddOp(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V */
    public static void doAddOp(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA4 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg2).mPreviousWho;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onFragmentReuse(arg2, o0);
                case 2:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    i1 = ((api.java.lang.Class) o0).getModifiers();
                    i2 = ((api.java.lang.Class) o0).isAnonymousClass();
                    if (i2 != 0) { block = 21; continue; }
                case 3:
                    i2 = api.java.lang.reflect.Modifier.isPublic(i1);
                    if (i2 == 0) { block = 21; continue; }
                case 4:
                    i2 = ((api.java.lang.Class) o0).isMemberClass();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i1 = api.java.lang.reflect.Modifier.isStatic(i1);
                    if (i1 == 0) { block = 21; continue; }
                case 6:
                    o0 = " now ";
                    o1 = ": was ";
                    if (arg3 == null) { block = 12; continue; }
                case 7:
                    o2 = ((api.androidx.fragment.app.Fragment) arg2).mTag;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    i2 = ((api.java.lang.String) arg3).$equals(o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    o2 = "Can\'t change tag of fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(o2);
                    ((api.java.lang.StringBuilder) oA4).append$2(arg2);
                    ((api.java.lang.StringBuilder) oA4).append(o1);
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).mTag;
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 11:
                    ((api.androidx.fragment.app.Fragment) arg2).mTag = arg3;
                case 12:
                    if (arg1 == 0) { block = 20; continue; }
                case 13:
                    i2 = -1;
                    if (arg1 == i2) { block = 19; continue; }
                case 14:
                    iA3 = ((api.androidx.fragment.app.Fragment) arg2).mFragmentId;
                    if (iA3 == 0) { block = 18; continue; }
                case 15:
                    if (iA3 != arg1) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    o2 = "Can\'t change container ID of fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(o2);
                    ((api.java.lang.StringBuilder) oA4).append$2(arg2);
                    ((api.java.lang.StringBuilder) oA4).append(o1);
                    iA2 = ((api.androidx.fragment.app.Fragment) arg2).mFragmentId;
                    ((api.java.lang.StringBuilder) oA4).append(iA2);
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(oA1);
                    throw (Throwable) arg3;
                case 18:
                    ((api.androidx.fragment.app.Fragment) arg2).mFragmentId = arg1;
                    ((api.androidx.fragment.app.Fragment) arg2).mContainerId = arg1;
                    block = 20; continue;
                case 19:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    o0 = "Can\'t add fragment ";
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append$2(arg2);
                    arg2 = " with tag ";
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    ((api.java.lang.StringBuilder) oA4).append(arg3);
                    arg2 = " to container view with no id";
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 20:
                    oA1 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) oA1).$init(arg4, arg2);
                    ((api.androidx.fragment.app.FragmentTransaction) self).addOp(oA1);
                    return;
                case 21:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Fragment ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.java.lang.Class) o0).getCanonicalName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " must be a public static class to be  properly recreated from instance state.";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** hide(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object hide(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 4;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }

    /** isAddToBackStackAllowed()Z */
    public static int isAddToBackStackAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.FragmentTransaction) self).mAllowAddToBackStack;
        return i0;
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
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 3;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }

    /** replace(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object replace(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).replace(arg1, arg2, o0);
        return oA1;
    }

    /** replace(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object replace$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    ((api.androidx.fragment.app.FragmentTransaction) self).doAddOp(arg1, arg2, arg3, i0);
                    return self;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Must use non-zero containerViewId";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** replace(ILjava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object replace$3(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).replace(arg1, arg2, arg3, o0);
        return oA1;
    }

    /** replace(ILjava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object replace$4(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        arg2 = ((api.androidx.fragment.app.FragmentTransaction) self).createFragment(arg2, arg3);
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).replace(arg1, arg2, arg4);
        return oA1;
    }

    /** runOnCommit(Ljava/lang/Runnable;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object runOnCommit(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentTransaction) self).disallowAddToBackStack();
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables = o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) self).mCommitRunnables;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return self;
            }
        }
    }

    /** setAllowOptimization(Z)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setAllowOptimization(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).setReorderingAllowed(arg1);
        return oA1;
    }

    /** setBreadCrumbShortTitle(I)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setBreadCrumbShortTitle(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleText = oA1;
        return self;
    }

    /** setBreadCrumbShortTitle(Ljava/lang/CharSequence;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setBreadCrumbShortTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleRes = i0;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbShortTitleText = arg1;
        return self;
    }

    /** setBreadCrumbTitle(I)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setBreadCrumbTitle(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleText = oA1;
        return self;
    }

    /** setBreadCrumbTitle(Ljava/lang/CharSequence;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setBreadCrumbTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleRes = i0;
        ((api.androidx.fragment.app.FragmentTransaction) self).mBreadCrumbTitleText = arg1;
        return self;
    }

    /** setCustomAnimations(II)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setCustomAnimations(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.fragment.app.FragmentTransaction) self).setCustomAnimations(arg1, arg2, i0, i0);
        return oA1;
    }

    /** setCustomAnimations(IIII)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setCustomAnimations$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransaction) self).mEnterAnim = arg1;
        ((api.androidx.fragment.app.FragmentTransaction) self).mExitAnim = arg2;
        ((api.androidx.fragment.app.FragmentTransaction) self).mPopEnterAnim = arg3;
        ((api.androidx.fragment.app.FragmentTransaction) self).mPopExitAnim = arg4;
        return self;
    }

    /** setMaxLifecycle(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/Lifecycle$State;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setMaxLifecycle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 10;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1, arg2);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }

    /** setPrimaryNavigationFragment(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setPrimaryNavigationFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 8;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }

    /** setReorderingAllowed(Z)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setReorderingAllowed(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransaction) self).mReorderingAllowed = arg1;
        return self;
    }

    /** setTransition(I)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setTransition(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransaction) self).mTransition = arg1;
        return self;
    }

    /** setTransitionStyle(I)Landroidx/fragment/app/FragmentTransaction; */
    public static Object setTransitionStyle(Object self, int arg1) throws Throwable {
        return self;
    }

    /** show(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object show(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
        i1 = 5;
        ((api.androidx.fragment.app.FragmentTransaction$Op) o0).$init(i1, arg1);
        ((api.androidx.fragment.app.FragmentTransaction) self).addOp(o0);
        return self;
    }
}
