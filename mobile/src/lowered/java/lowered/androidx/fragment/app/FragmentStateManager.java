package lowered.androidx.fragment.app;

/** FragmentStateManager.java (androidx.fragment.app.FragmentStateManager) */
public final class FragmentStateManager {
    public static final String ARGUMENTS_KEY = "arguments";
    public static final String CHILD_FRAGMENT_MANAGER_KEY = "childFragmentManager";
    public static final String FRAGMENT_STATE_KEY = "state";
    public static final String REGISTRY_STATE_KEY = "registryState";
    public static final String SAVED_INSTANCE_STATE_KEY = "savedInstanceState";
    public static final String TAG = "FragmentManager";
    public static final String VIEW_REGISTRY_STATE_KEY = "viewRegistryState";
    public static final String VIEW_STATE_KEY = "viewState";
    /** Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher; */
    public Object mDispatcher;
    /** Landroidx/fragment/app/Fragment; */
    public Object mFragment;
    public int mFragmentManagerState;
    /** Landroidx/fragment/app/FragmentStore; */
    public Object mFragmentStore;
    public boolean mMovingToState;

    /** <init>(Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher;Landroidx/fragment/app/FragmentStore;Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState = i0;
        i0 = -1;
        ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState = i0;
        ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher = arg1;
        ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore = arg2;
        ((api.androidx.fragment.app.FragmentStateManager) self).mFragment = arg3;
        return;
    }

    /** <init>(Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher;Landroidx/fragment/app/FragmentStore;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState = i0;
                    i1 = -1;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState = i1;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher = arg1;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore = arg2;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mFragment = arg3;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.Fragment) arg3).mSavedViewState = arg1;
                    ((api.androidx.fragment.app.Fragment) arg3).mSavedViewRegistryState = arg1;
                    ((api.androidx.fragment.app.Fragment) arg3).mBackStackNesting = i0;
                    ((api.androidx.fragment.app.Fragment) arg3).mInLayout = i0;
                    ((api.androidx.fragment.app.Fragment) arg3).mAdded = i0;
                    arg2 = ((api.androidx.fragment.app.Fragment) arg3).mTarget;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).mWho;
                    block = 3; continue;
                case 2:
                    arg2 = arg1;
                case 3:
                    ((api.androidx.fragment.app.Fragment) arg3).mTargetWho = arg2;
                    ((api.androidx.fragment.app.Fragment) arg3).mTarget = arg1;
                    ((api.androidx.fragment.app.Fragment) arg3).mSavedFragmentState = arg4;
                    arg1 = "arguments";
                    arg1 = ((api.android.os.Bundle) arg4).getBundle(arg1);
                    ((api.androidx.fragment.app.Fragment) arg3).mArguments = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher;Landroidx/fragment/app/FragmentStore;Ljava/lang/ClassLoader;Landroidx/fragment/app/FragmentFactory;Landroid/os/Bundle;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState = i0;
                    i0 = -1;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState = i0;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher = arg1;
                    ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore = arg2;
                    arg1 = "state";
                    arg1 = ((api.android.os.Bundle) arg5).getParcelable(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentState.class);
                    arg1 = ((api.androidx.fragment.app.FragmentState) arg1).instantiate(arg4, arg3);
                    ((api.androidx.fragment.app.FragmentStateManager) self).mFragment = arg1;
                    ((api.androidx.fragment.app.Fragment) arg1).mSavedFragmentState = arg5;
                    arg2 = "arguments";
                    arg2 = ((api.android.os.Bundle) arg5).getBundle(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.os.Bundle) arg2).setClassLoader(arg3);
                case 2:
                    ((api.androidx.fragment.app.Fragment) arg1).setArguments(arg2);
                    iA2 = 2;
                    iA2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Instantiated fragment ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = "FragmentManager";
                    api.android.util.Log.v(arg2, arg1);
                case 4:
                    return;
            }
        }
    }

    /** isFragmentViewChild(Landroid/view/View;)Z */
    public static int isFragmentViewChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getParent();
                case 3:
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = ((api.android.view.ViewParent) arg1).getParent();
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** activityCreated()V */
    public static void activityCreated(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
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
                    o1 = "moveto ACTIVITY_CREATED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "savedInstanceState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).performActivityCreated(o0);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o1).dispatchOnFragmentActivityCreated(o2, o0, i3);
                    return;
            }
        }
    }

    /** addViewToContainer()V */
    public static void addViewToContainer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mContainer;
                    o0 = api.androidx.fragment.app.FragmentManager.findViewFragment(o0);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getParentFragment();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).$equals(o1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = ((api.androidx.fragment.app.Fragment) o1).mContainerId;
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onWrongNestedHierarchy(o1, o0, i2);
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = ((api.androidx.fragment.app.FragmentStore) o0).findFragmentIndexInContainer(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o2 = ((api.androidx.fragment.app.Fragment) o1).mContainer;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    ((api.android.view.ViewGroup) o2).addView(o1, i0);
                    return;
            }
        }
    }

    /** attach()V */
    public static void attach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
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
                    o1 = "moveto ATTACHED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mTarget;
                    i2 = 0;
                    o2 = null;
                    o3 = " that does not belong to this FragmentManager!";
                    o4 = " declared target fragment ";
                    o5 = "Fragment ";
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mWho;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragmentStateManager(o1);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o3 = ((api.androidx.fragment.app.Fragment) o1).mTarget;
                    o3 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                    ((api.androidx.fragment.app.Fragment) o1).mTargetWho = o3;
                    ((api.androidx.fragment.app.Fragment) o1).mTarget = o2;
                    o2 = o0;
                    block = 10; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mTarget;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mTargetWho;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o2 = ((api.androidx.fragment.app.FragmentStore) o1).getFragmentStateManager(o0);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mTargetWho;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.fragment.app.FragmentStateManager) o2).moveToExpectedState();
                case 12:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getHost();
                    ((api.androidx.fragment.app.Fragment) o0).mHost = o1;
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getParent();
                    ((api.androidx.fragment.app.Fragment) o0).mParentFragment = o1;
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentPreAttached(o1, i2);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performAttach();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentAttached(o1, i2);
                    return;
            }
        }
    }

    /** computeExpectedState()I */
    public static int computeExpectedState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mFragmentManager;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mState;
                    return i0;
                case 2:
                    i1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState;
                    o2 = api.androidx.fragment.app.FragmentStateManager$2.$SwitchMap$androidx$lifecycle$Lifecycle$State;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mMaxState;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    i2 = 5;
                    i3 = -1;
                    i4 = 3;
                    i5 = 4;
                    i6 = 2;
                    i7 = 1;
                    if (i0 == i7) { block = 10; continue; }
                case 3:
                    if (i0 == i6) { block = 9; continue; }
                case 4:
                    if (i0 == i4) { block = 8; continue; }
                case 5:
                    if (i0 == i5) { block = 7; continue; }
                case 6:
                    i1 = api.java.lang.Math.min(i1, i3);
                    block = 10; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    i1 = api.java.lang.Math.min(i1, i0);
                    block = 10; continue;
                case 8:
                    i1 = api.java.lang.Math.min(i1, i7);
                    block = 10; continue;
                case 9:
                    i1 = api.java.lang.Math.min(i1, i2);
                case 10:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i8 = ((api.androidx.fragment.app.Fragment) o0).mFromLayout;
                    if (i8 == 0) { block = 18; continue; }
                case 11:
                    i8 = ((api.androidx.fragment.app.Fragment) o0).mInLayout;
                    if (i8 == 0) { block = 15; continue; }
                case 12:
                    i0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState;
                    i1 = api.java.lang.Math.max(i0, i6);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (o0 == null) { block = 18; continue; }
                case 13:
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 18; continue; }
                case 14:
                    i1 = api.java.lang.Math.min(i1, i6);
                    block = 18; continue;
                case 15:
                    i8 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState;
                    if (i8 >= i5) { block = 17; continue; }
                case 16:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mState;
                    i1 = api.java.lang.Math.min(i1, i0);
                    block = 18; continue;
                case 17:
                    i1 = api.java.lang.Math.min(i1, i7);
                case 18:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mAdded;
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    i1 = api.java.lang.Math.min(i1, i7);
                case 20:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o8 = ((api.androidx.fragment.app.Fragment) o0).mContainer;
                    if (o8 == null) { block = 22; continue; }
                case 21:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController(o8, o0);
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) o0).getAwaitingCompletionLifecycleImpact(self);
                    block = 23; continue;
                case 22:
                    i0 = 0;
                    o0 = null;
                case 23:
                    o8 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                    if (o0 != o8) { block = 25; continue; }
                case 24:
                    i0 = 6;
                    i1 = api.java.lang.Math.min(i1, i0);
                    block = 31; continue;
                case 25:
                    o8 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
                    if (o0 != o8) { block = 27; continue; }
                case 26:
                    i1 = api.java.lang.Math.max(i1, i4);
                    block = 31; continue;
                case 27:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i4 = ((api.androidx.fragment.app.Fragment) o0).mRemoving;
                    if (i4 == 0) { block = 31; continue; }
                case 28:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).isInBackStack();
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    i1 = api.java.lang.Math.min(i1, i7);
                    block = 31; continue;
                case 30:
                    i1 = api.java.lang.Math.min(i1, i3);
                case 31:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = ((api.androidx.fragment.app.Fragment) o0).mDeferStart;
                    if (i3 == 0) { block = 34; continue; }
                case 32:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mState;
                    if (i0 >= i2) { block = 34; continue; }
                case 33:
                    i1 = api.java.lang.Math.min(i1, i5);
                case 34:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i6);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "computeExpectedState() of ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = "FragmentManager";
                    api.android.util.Log.v(o2, o0);
                case 36:
                    return i1;
            }
        }
    }

    /** create()V */
    public static void create(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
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
                    o1 = "moveto CREATED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "savedInstanceState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = ((api.androidx.fragment.app.Fragment) o1).mIsCreated;
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o2).dispatchOnFragmentPreCreated(o1, o0, i3);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).performCreate(o0);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o1).dispatchOnFragmentCreated(o2, o0, i3);
                    block = 8; continue;
                case 7:
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) o1).mState = i0;
                    ((api.androidx.fragment.app.Fragment) o1).restoreChildFragmentState();
                case 8:
                    return;
            }
        }
    }

    /** createView()V */
    public static void createView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mFromLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 3;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o2 = "FragmentManager";
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "moveto CREATE_VIEW: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o2, o1);
                case 4:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mSavedFragmentState;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o4 = "savedInstanceState";
                    o1 = ((api.android.os.Bundle) o1).getBundle(o4);
                    block = 7; continue;
                case 6:
                    o1 = o3;
                case 7:
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o4 = ((api.androidx.fragment.app.Fragment) o4).performGetLayoutInflater(o1);
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o6 = ((api.androidx.fragment.app.Fragment) o5).mContainer;
                    if (o6 == null) { block = 9; continue; }
                case 8:
                    o3 = o6;
                    block = 21; continue;
                case 9:
                    i6 = ((api.androidx.fragment.app.Fragment) o5).mContainerId;
                    if (i6 == 0) { block = 21; continue; }
                case 10:
                    i3 = -1;
                    if (i6 == i3) { block = 20; continue; }
                case 11:
                    o3 = ((api.androidx.fragment.app.Fragment) o5).mFragmentManager;
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getContainer();
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i5 = ((api.androidx.fragment.app.Fragment) o5).mContainerId;
                    o3 = ((api.androidx.fragment.app.FragmentContainer) o3).onFindViewById(i5);
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    if (o3 != null) { block = 18; continue; }
                case 12:
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i6 = ((api.androidx.fragment.app.Fragment) o5).mRestored;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    try {
                        o0 = ((api.androidx.fragment.app.Fragment) o5).getResources();
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i1 = ((api.androidx.fragment.app.Fragment) o1).mContainerId;
                        o0 = ((api.android.content.res.Resources) o0).getResourceName(i1);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = "unknown";
                case 17:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No view found for id 0x";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = ((api.androidx.fragment.app.Fragment) o3).mContainerId;
                    o3 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = " (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ") for fragment ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 18:
                    i5 = (o3 instanceof api.androidx.fragment.app.FragmentContainerView ? 1 : 0);
                    if (i5 != 0) { block = 21; continue; }
                case 19:
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onWrongFragmentContainer(o5, o3);
                    block = 21; continue;
                case 20:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot create fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " for a container view with no id";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 21:
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o5).mContainer = o3;
                    ((api.androidx.fragment.app.Fragment) o5).performCreateView(o4, o3, o1);
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o4 = ((api.androidx.fragment.app.Fragment) o4).mView;
                    i5 = 2;
                    if (o4 == null) { block = 37; continue; }
                case 22:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o4 = "moveto VIEW_CREATED: ";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o2, o0);
                case 24:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i4 = 0;
                    o4 = null;
                    ((api.android.view.View) o0).setSaveFromParentEnabled(i4);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o6 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i7 = api.androidx.fragment.R$id.fragment_container_view_tag;
                    ((api.android.view.View) o6).setTag(i7, o0);
                    if (o3 == null) { block = 26; continue; }
                case 25:
                    ((api.androidx.fragment.app.FragmentStateManager) self).addViewToContainer();
                case 26:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = ((api.androidx.fragment.app.Fragment) o0).mHidden;
                    if (i3 == 0) { block = 28; continue; }
                case 27:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i3 = 8;
                    ((api.android.view.View) o0).setVisibility(i3);
                case 28:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(o0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    api.androidx.core.view.ViewCompat.requestApplyInsets(o0);
                    block = 31; continue;
                case 30:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    o3 = api.androidx.fragment.app.FragmentStateManager$1.$allocate();
                    ((api.androidx.fragment.app.FragmentStateManager$1) o3).$init(self, o0);
                    ((api.android.view.View) o0).addOnAttachStateChangeListener(o3);
                case 31:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performViewCreated();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o6 = ((api.androidx.fragment.app.Fragment) o3).mView;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentViewCreated(o3, o6, o1, i4);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    i1 = Float.floatToRawIntBits(((api.android.view.View) o1).getAlpha());
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o3).setPostOnViewCreatedAlpha(Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o3 = ((api.androidx.fragment.app.Fragment) o1).mContainer;
                    if (o3 == null) { block = 37; continue; }
                case 32:
                    if (i0 != 0) { block = 37; continue; }
                case 33:
                    o0 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    o0 = ((api.android.view.View) o0).findFocus();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).setFocusedView(o0);
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "requestFocus: Saved focused view ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = " for Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o2, o0);
                case 36:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                case 37:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).mState = i5;
                    return;
            }
        }
    }

    /** destroy()V */
    public static void destroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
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
                    o1 = "movefrom CREATED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = ((api.androidx.fragment.app.Fragment) o0).mRemoving;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).isInBackStack();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i3;
                case 6:
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i5 = ((api.androidx.fragment.app.Fragment) o4).mBeingSaved;
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o4 = ((api.androidx.fragment.app.Fragment) o4).mWho;
                    ((api.androidx.fragment.app.FragmentStore) o5).setSavedState(o4, o1);
                case 9:
                    if (i0 != 0) { block = 17; continue; }
                case 10:
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o4 = ((api.androidx.fragment.app.FragmentStore) o4).getNonConfig();
                    o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i4 = ((api.androidx.fragment.app.FragmentManagerViewModel) o4).shouldDestroy(o5);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mTargetWho;
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o1).findActiveFragment(o0);
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).mRetainInstance;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).mTarget = o0;
                case 16:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).mState = i3;
                    block = 33; continue;
                case 17:
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o4 = ((api.androidx.fragment.app.Fragment) o4).mHost;
                    i5 = (o4 instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o2 = ((api.androidx.fragment.app.FragmentStore) o2).getNonConfig();
                    i2 = ((api.androidx.fragment.app.FragmentManagerViewModel) o2).isCleared();
                    block = 21; continue;
                case 19:
                    o5 = ((api.androidx.fragment.app.FragmentHostCallback) o4).getContext();
                    i5 = (o5 instanceof api.android.app.Activity ? 1 : 0);
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    o4 = ((api.androidx.fragment.app.FragmentHostCallback) o4).getContext();
                    o4 = bridge.Runtime.cast(o4, api.android.app.Activity.class);
                    i4 = ((api.android.app.Activity) o4).isChangingConfigurations();
                    i2 = i2 ^ i4;
                case 21:
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mBeingSaved;
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getNonConfig();
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o0).clearNonConfigState$2(o2, i3);
                case 25:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performDestroy();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentDestroyed(o2, i3);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragmentStateManagers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 26:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 30; continue; }
                case 27:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o2 == null) { block = 26; continue; }
                case 28:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o2).getFragment();
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o3 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                    o4 = ((api.androidx.fragment.app.Fragment) o2).mTargetWho;
                    i3 = ((api.java.lang.String) o3).$equals(o4);
                    if (i3 == 0) { block = 26; continue; }
                case 29:
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o2).mTarget = o3;
                    ((api.androidx.fragment.app.Fragment) o2).mTargetWho = o1;
                    block = 26; continue;
                case 30:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mTargetWho;
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.FragmentStore) o2).findActiveFragment(o1);
                    ((api.androidx.fragment.app.Fragment) o0).mTarget = o1;
                case 32:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o0).makeInactive(self);
                case 33:
                    return;
            }
        }
    }

    /** destroyFragmentView()V */
    public static void destroyFragmentView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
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
                    o1 = "movefrom CREATE_VIEW: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mContainer;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) o1).removeView(o0);
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performDestroyView();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentViewDestroyed(o1, i2);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) o0).mContainer = o1;
                    ((api.androidx.fragment.app.Fragment) o0).mView = o1;
                    ((api.androidx.fragment.app.Fragment) o0).mViewLifecycleOwner = o1;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mViewLifecycleOwnerLiveData;
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).mInLayout = i2;
                    return;
            }
        }
    }

    /** detach()V */
    public static void detach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o2 = "FragmentManager";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "movefrom ATTACHED: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o2, o1);
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).performDetach();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o1).dispatchOnFragmentDetached(o3, i4);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = -1;
                    ((api.androidx.fragment.app.Fragment) o1).mState = i3;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.fragment.app.Fragment) o1).mHost = o3;
                    ((api.androidx.fragment.app.Fragment) o1).mParentFragment = o3;
                    ((api.androidx.fragment.app.Fragment) o1).mFragmentManager = o3;
                    i3 = ((api.androidx.fragment.app.Fragment) o1).mRemoving;
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.androidx.fragment.app.Fragment) o1).isInBackStack();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.FragmentStore) o1).getNonConfig();
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = ((api.androidx.fragment.app.FragmentManagerViewModel) o1).shouldDestroy(o3);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "initState called for fragment: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o2, o0);
                case 8:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).initState();
                case 9:
                    return;
            }
        }
    }

    /** ensureInflatedView()V */
    public static void ensureInflatedView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = ((api.androidx.fragment.app.Fragment) o0).mFromLayout;
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).mInLayout;
                    if (i1 == 0) { block = 12; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mPerformedCreateView;
                    if (i0 != 0) { block = 12; continue; }
                case 3:
                    i0 = 3;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "moveto CREATE_VIEW: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = "savedInstanceState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o2);
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o3 = ((api.androidx.fragment.app.Fragment) o2).performGetLayoutInflater(o0);
                    ((api.androidx.fragment.app.Fragment) o2).performCreateView(o3, o1, o0);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o1).setSaveFromParentEnabled(i2);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o3 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    i4 = api.androidx.fragment.R$id.fragment_container_view_tag;
                    ((api.android.view.View) o3).setTag(i4, o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = ((api.androidx.fragment.app.Fragment) o1).mHidden;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    i3 = 8;
                    ((api.android.view.View) o1).setVisibility(i3);
                case 11:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).performViewCreated();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o4 = ((api.androidx.fragment.app.Fragment) o3).mView;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o1).dispatchOnFragmentViewCreated(o3, o4, o0, i2);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = 2;
                    ((api.androidx.fragment.app.Fragment) o0).mState = i1;
                case 12:
                    return;
            }
        }
    }

    /** getFragment()Landroidx/fragment/app/Fragment; */
    public static Object getFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
        return o0;
    }

    /** moveToExpectedState()V */
    public static void moveToExpectedState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState;
                    i1 = 2;
                    o2 = "FragmentManager";
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Ignoring re-entrant call to moveToExpectedState() for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).getFragment();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o2, o0);
                case 3:
                    return;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i3 = 1;
                case 5:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState = i3;
                        i4 = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i5 = ((api.androidx.fragment.app.FragmentStateManager) self).computeExpectedState();
                        o6 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i7 = ((api.androidx.fragment.app.Fragment) o6).mState;
                        i8 = 3;
                        if (i5 == i7) { block = 46; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        if (i5 <= i7) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i7 = i7 + 1;
                        switch (i7) {
                            case 0: block = 21; continue;
                            case 1: block = 20; continue;
                            case 2: block = 19; continue;
                            case 3: block = 18; continue;
                            case 4: block = 14; continue;
                            case 5: block = 13; continue;
                            case 6: block = 12; continue;
                            case 7: block = 10; continue;
                        }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).resume();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o1 = caughtError;
                        block = 66; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        i4 = 6;
                        ((api.androidx.fragment.app.Fragment) o6).mState = i4;
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).start();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.androidx.fragment.app.Fragment) o6).mView;
                        if (o4 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        o4 = ((api.androidx.fragment.app.Fragment) o6).mContainer;
                        if (o4 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        o5 = ((api.androidx.fragment.app.Fragment) o6).getParentFragmentManager();
                        o4 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController(o4, o5);
                        o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        o5 = ((api.androidx.fragment.app.Fragment) o5).mView;
                        i5 = ((api.android.view.View) o5).getVisibility();
                        o5 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.from(i5);
                        ((api.androidx.fragment.app.SpecialEffectsController) o4).enqueueAdd(o5, self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i5 = 4;
                        ((api.androidx.fragment.app.Fragment) o4).mState = i5;
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).activityCreated();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).ensureInflatedView();
                        ((api.androidx.fragment.app.FragmentStateManager) self).createView();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 20:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).create();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 21:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).attach();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        i7 = i7 + -1;
                        switch (i7) {
                            case -1: block = 44; continue;
                            case 0: block = 40; continue;
                            case 1: block = 39; continue;
                            case 2: block = 38; continue;
                            case 3: block = 27; continue;
                            case 4: block = 26; continue;
                            case 5: block = 25; continue;
                            case 6: block = 24; continue;
                        }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).pause();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    try {
                        i4 = 5;
                        ((api.androidx.fragment.app.Fragment) o6).mState = i4;
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 26:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).stop();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 27:
                    try {
                        i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i8);
                        if (i4 == 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 28:
                    try {
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "movefrom ACTIVITY_CREATED: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.java.lang.StringBuilder) o4).append$2(o5);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.android.util.Log.d(o2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 29:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i5 = ((api.androidx.fragment.app.Fragment) o4).mBeingSaved;
                        if (i5 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 30:
                    try {
                        o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                        o4 = ((api.androidx.fragment.app.Fragment) o4).mWho;
                        o6 = ((api.androidx.fragment.app.FragmentStateManager) self).saveState();
                        ((api.androidx.fragment.app.FragmentStore) o5).setSavedState(o4, o6);
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 31:
                    try {
                        o5 = ((api.androidx.fragment.app.Fragment) o4).mView;
                        if (o5 == null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 32:
                    try {
                        o4 = ((api.androidx.fragment.app.Fragment) o4).mSavedViewState;
                        if (o4 != null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 33:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).saveViewState();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 34:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        o5 = ((api.androidx.fragment.app.Fragment) o4).mView;
                        if (o5 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 35:
                    try {
                        o5 = ((api.androidx.fragment.app.Fragment) o4).mContainer;
                        if (o5 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 36:
                    try {
                        o4 = ((api.androidx.fragment.app.Fragment) o4).getParentFragmentManager();
                        o4 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController(o5, o4);
                        ((api.androidx.fragment.app.SpecialEffectsController) o4).enqueueRemove(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 37:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.androidx.fragment.app.Fragment) o4).mState = i8;
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 38:
                    try {
                        ((api.androidx.fragment.app.Fragment) o6).mInLayout = i0;
                        ((api.androidx.fragment.app.Fragment) o6).mState = i1;
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 39:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).destroyFragmentView();
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.androidx.fragment.app.Fragment) o4).mState = i3;
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 40:
                    try {
                        i4 = ((api.androidx.fragment.app.Fragment) o6).mBeingSaved;
                        if (i4 == 0) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 41:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                        o5 = ((api.androidx.fragment.app.Fragment) o6).mWho;
                        o4 = ((api.androidx.fragment.app.FragmentStore) o4).getSavedState(o5);
                        if (o4 != null) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 42:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                        o5 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        o5 = ((api.androidx.fragment.app.Fragment) o5).mWho;
                        o6 = ((api.androidx.fragment.app.FragmentStateManager) self).saveState();
                        ((api.androidx.fragment.app.FragmentStore) o4).setSavedState(o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 43:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).destroy();
                        block = 45; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 44:
                    try {
                        ((api.androidx.fragment.app.FragmentStateManager) self).detach();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 45:
                    try {
                        i4 = i3;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 46:
                    try {
                        if (i4 != 0) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 47:
                    try {
                        i1 = -1;
                        if (i7 != i1) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 48:
                    try {
                        i1 = ((api.androidx.fragment.app.Fragment) o6).mRemoving;
                        if (i1 == 0) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 49:
                    try {
                        i1 = ((api.androidx.fragment.app.Fragment) o6).isInBackStack();
                        if (i1 != 0) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 50:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i1 = ((api.androidx.fragment.app.Fragment) o1).mBeingSaved;
                        if (i1 != 0) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 51:
                    try {
                        i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i8);
                        if (i1 == 0) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 52:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o4 = "Cleaning up state of never attached fragment: ";
                        ((api.java.lang.StringBuilder) o1).append(o4);
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.java.lang.StringBuilder) o1).append$2(o4);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.android.util.Log.d(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 53:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                        o1 = ((api.androidx.fragment.app.FragmentStore) o1).getNonConfig();
                        o4 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).clearNonConfigState$2(o4, i3);
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                        ((api.androidx.fragment.app.FragmentStore) o1).makeInactive(self);
                        i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i8);
                        if (i1 == 0) { block = 55; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 54:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "initState called for fragment: ";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.java.lang.StringBuilder) o1).append$2(o3);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.android.util.Log.d(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 55:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.androidx.fragment.app.Fragment) o1).initState();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 56:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i2 = ((api.androidx.fragment.app.Fragment) o1).mHiddenChanged;
                        if (i2 == 0) { block = 65; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 57:
                    try {
                        o2 = ((api.androidx.fragment.app.Fragment) o1).mView;
                        if (o2 == null) { block = 62; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 58:
                    try {
                        o2 = ((api.androidx.fragment.app.Fragment) o1).mContainer;
                        if (o2 == null) { block = 62; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 59:
                    try {
                        o1 = ((api.androidx.fragment.app.Fragment) o1).getParentFragmentManager();
                        o1 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController(o2, o1);
                        o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        i2 = ((api.androidx.fragment.app.Fragment) o2).mHidden;
                        if (i2 == 0) { block = 61; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 60:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController) o1).enqueueHide(self);
                        block = 62; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 61:
                    try {
                        ((api.androidx.fragment.app.SpecialEffectsController) o1).enqueueShow(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 62:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        o2 = ((api.androidx.fragment.app.Fragment) o1).mFragmentManager;
                        if (o2 == null) { block = 64; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 63:
                    try {
                        ((api.androidx.fragment.app.FragmentManager) o2).invalidateMenuForFragment(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 64:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        ((api.androidx.fragment.app.Fragment) o1).mHiddenChanged = i0;
                        i2 = ((api.androidx.fragment.app.Fragment) o1).mHidden;
                        ((api.androidx.fragment.app.Fragment) o1).onHiddenChanged(i2);
                        o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                        o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                        ((api.androidx.fragment.app.FragmentManager) o1).dispatchOnHiddenChanged();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 65:
                    ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState = i0;
                    return;
                case 66:
                    ((api.androidx.fragment.app.FragmentStateManager) self).mMovingToState = i0;
                    throw (Throwable) o1;
            }
        }
    }

    /** pause()V */
    public static void pause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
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
                    o1 = "movefrom RESUMED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performPause();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentPaused(o1, i2);
                    return;
            }
        }
    }

    /** restoreState(Ljava/lang/ClassLoader;)V */
    public static void restoreState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.os.Bundle) o0).setClassLoader(arg1);
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mSavedFragmentState;
                    o0 = "savedInstanceState";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mSavedFragmentState;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    ((api.android.os.Bundle) arg1).putBundle(o0, o1);
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mSavedFragmentState;
                    o1 = "viewState";
                    o0 = ((api.android.os.Bundle) o0).getSparseParcelableArray(o1);
                    ((api.androidx.fragment.app.Fragment) arg1).mSavedViewState = o0;
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mSavedFragmentState;
                    o1 = "viewRegistryState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    ((api.androidx.fragment.app.Fragment) arg1).mSavedViewRegistryState = o0;
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mSavedFragmentState;
                    o0 = "state";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentState.class);
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.FragmentState) arg1).mTargetWho;
                    ((api.androidx.fragment.app.Fragment) o0).mTargetWho = o1;
                    i1 = ((api.androidx.fragment.app.FragmentState) arg1).mTargetRequestCode;
                    ((api.androidx.fragment.app.Fragment) o0).mTargetRequestCode = i1;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mSavedUserVisibleHint;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.androidx.fragment.app.Fragment) o0).mUserVisibleHint = iA1;
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).mSavedUserVisibleHint = o0;
                    block = 8; continue;
                case 7:
                    iA1 = ((api.androidx.fragment.app.FragmentState) arg1).mUserVisibleHint;
                    ((api.androidx.fragment.app.Fragment) o0).mUserVisibleHint = iA1;
                case 8:
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mUserVisibleHint;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) arg1).mDeferStart = i0;
                case 10:
                    return;
            }
        }
    }

    /** resume()V */
    public static void resume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o1 = "FragmentManager";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "moveto RESUMED: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getFocusedView();
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.FragmentStateManager) self).isFragmentViewChild(o0);
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    i2 = ((api.android.view.View) o0).requestFocus();
                    i3 = 2;
                    i3 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i3 == 0) { block = 9; continue; }
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "requestFocus: Restoring focused view ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = "succeeded";
                    block = 8; continue;
                case 7:
                    o0 = "failed";
                case 8:
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " on Fragment ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = " resulting in focused view ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    o0 = ((api.android.view.View) o0).findFocus();
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.android.util.Log.v(o1, o0);
                case 9:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) o0).setFocusedView(o1);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performResume();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentResumed(o2, i3);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentStore;
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mWho;
                    ((api.androidx.fragment.app.FragmentStore) o0).setSavedState(o2, o1);
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).mSavedFragmentState = o1;
                    ((api.androidx.fragment.app.Fragment) o0).mSavedViewState = o1;
                    ((api.androidx.fragment.app.Fragment) o0).mSavedViewRegistryState = o1;
                    return;
            }
        }
    }

    /** saveInstanceState()Landroidx/fragment/app/Fragment$SavedState; */
    public static Object saveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i0 = ((api.androidx.fragment.app.Fragment) o0).mState;
                    i1 = -1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.Fragment$SavedState.$allocate();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).saveState();
                    ((api.androidx.fragment.app.Fragment$SavedState) o0).$init(o1);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** saveState()Landroid/os/Bundle; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = ((api.androidx.fragment.app.Fragment) o1).mState;
                    i3 = -1;
                    if (i2 != i3) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mSavedFragmentState;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.os.Bundle) o0).putAll(o1);
                case 3:
                    o1 = api.androidx.fragment.app.FragmentState.$allocate();
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.FragmentState) o1).$init(o2);
                    o2 = "state";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i1 = ((api.androidx.fragment.app.Fragment) o1).mState;
                    if (i1 <= i3) { block = 16; continue; }
                case 4:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o2).performSaveInstanceState(o1);
                    i2 = ((api.android.os.BaseBundle) o1).isEmpty();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o2 = "savedInstanceState";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 6:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o2).dispatchOnFragmentSaveInstanceState(o3, o1, i4);
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mSavedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o2).performSave(o1);
                    i2 = ((api.android.os.BaseBundle) o1).isEmpty();
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o2 = "registryState";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 8:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).saveAllStateInternal();
                    i2 = ((api.android.os.BaseBundle) o1).isEmpty();
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = "childFragmentManager";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 10:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.fragment.app.FragmentStateManager) self).saveViewState();
                case 12:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mSavedViewState;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o2 = "viewState";
                    ((api.android.os.Bundle) o0).putSparseParcelableArray(o2, o1);
                case 14:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mSavedViewRegistryState;
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    o2 = "viewRegistryState";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 16:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mArguments;
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    o2 = "arguments";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 18:
                    return o0;
            }
        }
    }

    /** saveViewState()V */
    public static void saveViewState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Saving view state for fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " with view ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 4:
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    ((api.android.view.View) o1).saveHierarchyState(o0);
                    i1 = ((api.android.util.SparseArray) o0).size();
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).mSavedViewState = o0;
                case 6:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mViewLifecycleOwner;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o1).performSave(o0);
                    i1 = ((api.android.os.BaseBundle) o0).isEmpty();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o1).mSavedViewRegistryState = o0;
                case 8:
                    return;
            }
        }
    }

    /** setFragmentManagerState(I)V */
    public static void setFragmentManagerState(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentStateManager) self).mFragmentManagerState = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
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
                    o1 = "moveto STARTED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performStart();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentStarted(o1, i2);
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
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
                    o1 = "movefrom STARTED: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    ((api.androidx.fragment.app.Fragment) o0).performStop();
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) self).mDispatcher;
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) self).mFragment;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentStopped(o1, i2);
                    return;
            }
        }
    }
}
