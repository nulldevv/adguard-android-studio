package lowered.androidx.fragment.app;

/** Fragment.java (androidx.fragment.app.Fragment) */
public final class Fragment {
    public static final int ACTIVITY_CREATED = 4;
    public static final int ATTACHED = 0;
    public static final int AWAITING_ENTER_EFFECTS = 6;
    public static final int AWAITING_EXIT_EFFECTS = 3;
    public static final int CREATED = 1;
    public static final int INITIALIZING = -1;
    public static final int RESUMED = 7;
    public static final int STARTED = 5;
    /** Ljava/lang/Object; */
    public static Object USE_DEFAULT_TRANSITION;
    public static final int VIEW_CREATED = 2;
    public boolean mAdded;
    /** Landroidx/fragment/app/Fragment$AnimationInfo; */
    public Object mAnimationInfo;
    /** Landroid/os/Bundle; */
    public Object mArguments;
    public int mBackStackNesting;
    public boolean mBeingSaved;
    public boolean mCalled;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mChildFragmentManager;
    /** Landroid/view/ViewGroup; */
    public Object mContainer;
    public int mContainerId;
    public int mContentLayoutId;
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public Object mDefaultFactory;
    public boolean mDeferStart;
    public boolean mDetached;
    public int mFragmentId;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;
    public boolean mFromLayout;
    public boolean mHasMenu;
    public boolean mHidden;
    public boolean mHiddenChanged;
    /** Landroidx/fragment/app/FragmentHostCallback; */
    public Object mHost;
    public boolean mInLayout;
    public boolean mIsCreated;
    /** Ljava/lang/Boolean; */
    public Object mIsPrimaryNavigationFragment;
    /** Landroid/view/LayoutInflater; */
    public Object mLayoutInflater;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object mLifecycleRegistry;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object mMaxState;
    public boolean mMenuVisible;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object mNextLocalRequestCode;
    /** Ljava/util/ArrayList; */
    public Object mOnPreAttachedListeners;
    /** Landroidx/fragment/app/Fragment; */
    public Object mParentFragment;
    public boolean mPerformedCreateView;
    /** Ljava/lang/Runnable; */
    public Object mPostponedDurationRunnable;
    /** Landroid/os/Handler; */
    public Object mPostponedHandler;
    public String mPreviousWho;
    public boolean mRemoving;
    public boolean mRestored;
    public boolean mRetainInstance;
    public boolean mRetainInstanceChangedWhileDetached;
    /** Landroid/os/Bundle; */
    public Object mSavedFragmentState;
    /** Landroidx/fragment/app/Fragment$OnPreAttachedListener; */
    public Object mSavedStateAttachListener;
    /** Landroidx/savedstate/SavedStateRegistryController; */
    public Object mSavedStateRegistryController;
    /** Ljava/lang/Boolean; */
    public Object mSavedUserVisibleHint;
    /** Landroid/os/Bundle; */
    public Object mSavedViewRegistryState;
    /** Landroid/util/SparseArray; */
    public Object mSavedViewState;
    public int mState;
    public String mTag;
    /** Landroidx/fragment/app/Fragment; */
    public Object mTarget;
    public int mTargetRequestCode;
    public String mTargetWho;
    public boolean mUserVisibleHint;
    /** Landroid/view/View; */
    public Object mView;
    /** Landroidx/fragment/app/FragmentViewLifecycleOwner; */
    public Object mViewLifecycleOwner;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object mViewLifecycleOwnerLiveData;
    public String mWho;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.fragment.app.Fragment) self).mState = i0;
        o0 = api.java.util.UUID.randomUUID();
        o0 = ((api.java.util.UUID) o0).$toString();
        ((api.androidx.fragment.app.Fragment) self).mWho = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.Fragment) self).mTargetWho = o0;
        ((api.androidx.fragment.app.Fragment) self).mIsPrimaryNavigationFragment = o0;
        o0 = api.androidx.fragment.app.FragmentManagerImpl.$allocate();
        ((api.androidx.fragment.app.FragmentManagerImpl) o0).$init();
        ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager = o0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mMenuVisible = i0;
        ((api.androidx.fragment.app.Fragment) self).mUserVisibleHint = i0;
        o0 = api.androidx.fragment.app.Fragment$1.$allocate();
        ((api.androidx.fragment.app.Fragment$1) o0).$init(self);
        ((api.androidx.fragment.app.Fragment) self).mPostponedDurationRunnable = o0;
        o0 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
        ((api.androidx.fragment.app.Fragment) self).mMaxState = o0;
        o0 = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) o0).$init();
        ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwnerLiveData = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init();
        ((api.androidx.fragment.app.Fragment) self).mNextLocalRequestCode = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.fragment.app.Fragment) self).mOnPreAttachedListeners = o0;
        o0 = api.androidx.fragment.app.Fragment$2.$allocate();
        ((api.androidx.fragment.app.Fragment$2) o0).$init(self);
        ((api.androidx.fragment.app.Fragment) self).mSavedStateAttachListener = o0;
        ((api.androidx.fragment.app.Fragment) self).initLifecycle();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$init();
        ((api.androidx.fragment.app.Fragment) self).mContentLayoutId = arg1;
        return;
    }

    /** ensureAnimationInfo()Landroidx/fragment/app/Fragment$AnimationInfo; */
    public static Object ensureAnimationInfo(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.Fragment$AnimationInfo.$allocate();
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).$init();
                    ((api.androidx.fragment.app.Fragment) self).mAnimationInfo = o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    return o0;
            }
        }
    }

    /** f(Landroidx/fragment/app/Fragment;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) arg1).lambda$performCreateView$0();
        return;
    }

    /** getMinimumMaxLifecycleState()I */
    public static int getMinimumMaxLifecycleState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mMaxState;
                    o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    o1 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
                    i1 = ((api.androidx.fragment.app.Fragment) o1).getMinimumMaxLifecycleState();
                    i0 = api.java.lang.Math.min(i0, i1);
                    return i0;
                case 4:
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    return i0;
            }
        }
    }

    /** getTargetFragment(Z)Landroidx/fragment/app/Fragment; */
    public static Object getTargetFragment(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onGetTargetFragmentUsage(self);
                case 2:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).mTarget;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    return oA1;
                case 4:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (oA1 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mTargetWho;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.fragment.app.FragmentManager) oA1).findActiveFragment(o0);
                    return oA1;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** initLifecycle()V */
    public static void initLifecycle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
                    ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry = o0;
                    o0 = api.androidx.savedstate.SavedStateRegistryController.create(self);
                    ((api.androidx.fragment.app.Fragment) self).mSavedStateRegistryController = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mDefaultFactory = o0;
                    o0 = ((api.androidx.fragment.app.Fragment) self).mOnPreAttachedListeners;
                    o1 = ((api.androidx.fragment.app.Fragment) self).mSavedStateAttachListener;
                    i0 = ((api.java.util.ArrayList) o0).contains(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedStateAttachListener;
                    ((api.androidx.fragment.app.Fragment) self).registerOnPreAttachListener(o0);
                case 2:
                    return;
            }
        }
    }

    /** instantiate(Landroid/content/Context;Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object instantiate(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.fragment.app.Fragment.instantiate(arg1, arg2, o0);
        return arg1;
    }

    /** instantiate(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment; */
    public static Object instantiate$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ": make sure class name exists, is public, and has an empty constructor that is public";
                    o1 = "Unable to instantiate fragment ";
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getClassLoader();
                        arg1 = api.androidx.fragment.app.FragmentFactory.loadFragmentClass(arg1, arg2);
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getConstructor(o2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(o2);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.Fragment.class);
                        if (arg3 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.java.lang.Object) arg1).$getClass();
                        o2 = ((api.java.lang.Class) o2).getClassLoader();
                        ((api.android.os.Bundle) arg3).setClassLoader(o2);
                        ((api.androidx.fragment.app.Fragment) arg1).setArguments(arg3);
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 8; continue;
                case 4:
                    arg1 = caughtError;
                    block = 9; continue;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    arg1 = caughtError;
                    block = 12; continue;
                case 8:
                    return arg1;
                case 9:
                    arg3 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ": calling Fragment constructor caused an exception";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) arg3).$init(arg2, arg1);
                    throw (Throwable) arg3;
                case 10:
                    arg3 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ": could not find Fragment constructor";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) arg3).$init(arg2, arg1);
                    throw (Throwable) arg3;
                case 11:
                    arg3 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) arg3).$init(arg2, arg1);
                    throw (Throwable) arg3;
                case 12:
                    arg3 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) arg3).$init(arg2, arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** lambda$performCreateView$0()V */
    public static void lambda$performCreateView$0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
        o1 = ((api.androidx.fragment.app.Fragment) self).mSavedViewRegistryState;
        ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).performRestore(o1);
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.Fragment) self).mSavedViewRegistryState = o0;
        return;
    }

    /** prepareCallInternal(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/arch/core/util/Function;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object prepareCallInternal(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mState;
                    i1 = 1;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
                    o1 = api.androidx.fragment.app.Fragment$9.$allocate();
                    o2 = o1;
                    o3 = self;
                    o4 = arg2;
                    o5 = o0;
                    o6 = arg1;
                    o7 = arg3;
                    ((api.androidx.fragment.app.Fragment$9) o2).$init(o3, o4, o5, o6, o7);
                    ((api.androidx.fragment.app.Fragment) self).registerOnPreAttachListener(o1);
                    arg2 = api.androidx.fragment.app.Fragment$10.$allocate();
                    ((api.androidx.fragment.app.Fragment$10) arg2).$init(self, o0, arg1);
                    return arg2;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Fragment ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(self);
                    arg3 = " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** registerOnPreAttachListener(Landroidx/fragment/app/Fragment$OnPreAttachedListener;)V */
    public static void registerOnPreAttachListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mState;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.Fragment$OnPreAttachedListener) arg1).onPreAttached();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mOnPreAttachedListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 3:
                    return;
            }
        }
    }

    /** restoreViewState()V */
    public static void restoreViewState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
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
                    o1 = "moveto RESTORE_VIEW_STATE: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.d(o1, o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = "savedInstanceState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o2);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    ((api.androidx.fragment.app.Fragment) self).restoreViewState(o0);
                case 7:
                    ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState = o1;
                    return;
            }
        }
    }

    /** callStartTransitionListener(Z)V */
    public static void callStartTransitionListener(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionPostponed = i1;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mContainer;
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o1 == null) { block = 10; continue; }
                case 5:
                    o0 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController(o0, o1);
                    ((api.androidx.fragment.app.SpecialEffectsController) o0).markPostponedState();
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    oA1 = ((api.androidx.fragment.app.FragmentHostCallback) oA1).getHandler();
                    o1 = api.androidx.fragment.app.Fragment$4.$allocate();
                    ((api.androidx.fragment.app.Fragment$4) o1).$init(self, o0);
                    ((api.android.os.Handler) oA1).post(o1);
                    block = 8; continue;
                case 7:
                    ((api.androidx.fragment.app.SpecialEffectsController) o0).executePendingOperations();
                case 8:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).mPostponedHandler;
                    if (oA1 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mPostponedDurationRunnable;
                    ((api.android.os.Handler) oA1).removeCallbacks(o0);
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.fragment.app.Fragment) self).mPostponedHandler = oA1;
                case 10:
                    return;
            }
        }
    }

    /** createFragmentContainer()Landroidx/fragment/app/FragmentContainer; */
    public static Object createFragmentContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.Fragment$5.$allocate();
        ((api.androidx.fragment.app.Fragment$5) o0).$init(self);
        return o0;
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mFragmentId=#";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mFragmentId;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = " mContainerId=#";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mContainerId;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = " mTag=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mTag;
                    ((api.java.io.PrintWriter) arg3).println(o0);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mState=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mState;
                    ((api.java.io.PrintWriter) arg3).print(i0);
                    o0 = " mWho=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mWho;
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = " mBackStackNesting=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mBackStackNesting;
                    ((api.java.io.PrintWriter) arg3).println$2(i0);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mAdded=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mAdded;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mRemoving=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mRemoving;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mFromLayout=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mFromLayout;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mInLayout=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mInLayout;
                    ((api.java.io.PrintWriter) arg3).println(i0);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mHidden=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mDetached=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mDetached;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mMenuVisible=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mHasMenu=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    ((api.java.io.PrintWriter) arg3).println(i0);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mRetainInstance=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mRetainInstance;
                    ((api.java.io.PrintWriter) arg3).print$2(i0);
                    o0 = " mUserVisibleHint=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mUserVisibleHint;
                    ((api.java.io.PrintWriter) arg3).println(i0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mFragmentManager=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mHost=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mParentFragment=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mArguments;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mArguments=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mArguments;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 8:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mSavedFragmentState=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 10:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedViewState;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mSavedViewState=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedViewState;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 12:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedViewRegistryState;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mSavedViewRegistryState=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedViewRegistryState;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 14:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getTargetFragment(i0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o1 = "mTarget=";
                    ((api.java.io.PrintWriter) arg3).print(o1);
                    ((api.java.io.PrintWriter) arg3).print$2(o0);
                    o0 = " mTargetRequestCode=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mTargetRequestCode;
                    ((api.java.io.PrintWriter) arg3).println$2(i0);
                case 16:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mPopDirection=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).getPopDirection();
                    ((api.java.io.PrintWriter) arg3).println(i0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).getEnterAnim();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "getEnterAnim=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).getEnterAnim();
                    ((api.java.io.PrintWriter) arg3).println$2(i0);
                case 18:
                    i0 = ((api.androidx.fragment.app.Fragment) self).getExitAnim();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "getExitAnim=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).getExitAnim();
                    ((api.java.io.PrintWriter) arg3).println$2(i0);
                case 20:
                    i0 = ((api.androidx.fragment.app.Fragment) self).getPopEnterAnim();
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "getPopEnterAnim=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).getPopEnterAnim();
                    ((api.java.io.PrintWriter) arg3).println$2(i0);
                case 22:
                    i0 = ((api.androidx.fragment.app.Fragment) self).getPopExitAnim();
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "getPopExitAnim=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).getPopExitAnim();
                    ((api.java.io.PrintWriter) arg3).println$2(i0);
                case 24:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mContainer;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mContainer=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mContainer;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 26:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mView=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 28:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getAnimatingAway();
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mAnimatingAway=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getAnimatingAway();
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                case 30:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    o0 = api.androidx.loader.app.LoaderManager.getInstance(self);
                    ((api.androidx.loader.app.LoaderManager) o0).dump(arg1, arg2, arg3, arg4);
                case 32:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Child ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ":";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.PrintWriter) arg3).println(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "  ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.FragmentManager) o0).dump(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.Object) self).$parent$$equals(arg1);
        return iA1;
    }

    /** findFragmentByWho(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentByWho(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mWho;
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentByWho(arg1);
                    return arg1;
            }
        }
    }

    /** generateActivityResultKey()Ljava/lang/String; */
    public static Object generateActivityResultKey(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "fragment_";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.fragment.app.Fragment) self).mWho;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "_rq#";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.fragment.app.Fragment) self).mNextLocalRequestCode;
        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).getAndIncrement();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getActivity()Landroidx/fragment/app/FragmentActivity; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getActivity();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentActivity.class);
                case 3:
                    return o0;
            }
        }
    }

    /** getAllowEnterTransitionOverlap()Z */
    public static int getAllowEnterTransitionOverlap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mAllowEnterTransitionOverlap;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** getAllowReturnTransitionOverlap()Z */
    public static int getAllowReturnTransitionOverlap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mAllowReturnTransitionOverlap;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** getAnimatingAway()Landroid/view/View; */
    public static Object getAnimatingAway(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mAnimatingAway;
                    return o0;
            }
        }
    }

    /** getArguments()Landroid/os/Bundle; */
    public static Object getArguments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mArguments;
        return o0;
    }

    /** getChildFragmentManager()Landroidx/fragment/app/FragmentManager; */
    public static Object getChildFragmentManager(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " has not been attached yet.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                case 3:
                    return o0;
            }
        }
    }

    /** getDefaultViewModelCreationExtras()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object getDefaultViewModelCreationExtras(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o0 = ((api.android.content.Context) o0).getApplicationContext();
                case 1:
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.android.app.Application ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Application.class);
                    block = 6; continue;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 != null) { block = 9; continue; }
                case 7:
                    i1 = 3;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find Application instance from Context ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o2 = ((api.android.content.Context) o2).getApplicationContext();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "FragmentManager";
                    api.android.util.Log.d(o2, o1);
                case 9:
                    o1 = api.androidx.lifecycle.viewmodel.MutableCreationExtras.$allocate();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).$init();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o2, o0);
                case 11:
                    o0 = api.androidx.lifecycle.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o0, self);
                    o0 = api.androidx.lifecycle.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o0, self);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = api.androidx.lifecycle.SavedStateHandleSupport.DEFAULT_ARGS_KEY;
                    o2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o1).set(o0, o2);
                case 13:
                    return o1;
            }
        }
    }

    /** getDefaultViewModelProviderFactory()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object getDefaultViewModelProviderFactory(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mDefaultFactory;
                    if (o0 != null) { block = 12; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o0 = ((api.android.content.Context) o0).getApplicationContext();
                case 3:
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    i1 = (o0 instanceof api.android.app.Application ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Application.class);
                    block = 8; continue;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 3; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    if (o0 != null) { block = 11; continue; }
                case 9:
                    i1 = 3;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i1);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find Application instance from Context ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o2 = ((api.android.content.Context) o2).getApplicationContext();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "FragmentManager";
                    api.android.util.Log.d(o2, o1);
                case 11:
                    o1 = api.androidx.lifecycle.SavedStateViewModelFactory.$allocate();
                    o2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    ((api.androidx.lifecycle.SavedStateViewModelFactory) o1).$init(o0, self, o2);
                    ((api.androidx.fragment.app.Fragment) self).mDefaultFactory = o1;
                case 12:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mDefaultFactory;
                    return o0;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Can\'t access ViewModels from detached fragment";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getEnterAnim()I */
    public static int getEnterAnim(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterAnim;
                    return i0;
            }
        }
    }

    /** getEnterTransition()Ljava/lang/Object; */
    public static Object getEnterTransition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransition;
                    return o0;
            }
        }
    }

    /** getEnterTransitionCallback()Landroidx/core/app/SharedElementCallback; */
    public static Object getEnterTransitionCallback(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionCallback;
                    return o0;
            }
        }
    }

    /** getExitAnim()I */
    public static int getExitAnim(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mExitAnim;
                    return i0;
            }
        }
    }

    /** getExitTransition()Ljava/lang/Object; */
    public static Object getExitTransition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mExitTransition;
                    return o0;
            }
        }
    }

    /** getExitTransitionCallback()Landroidx/core/app/SharedElementCallback; */
    public static Object getExitTransitionCallback(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mExitTransitionCallback;
                    return o0;
            }
        }
    }

    /** getFocusedView()Landroid/view/View; */
    public static Object getFocusedView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mFocusedView;
                    return o0;
            }
        }
    }

    /** getFragmentManager()Landroidx/fragment/app/FragmentManager; */
    public static Object getFragmentManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
        return o0;
    }

    /** getHost()Ljava/lang/Object; */
    public static Object getHost(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).onGetHost();
                case 3:
                    return o0;
            }
        }
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.Fragment) self).mFragmentId;
        return i0;
    }

    /** getLayoutInflater()Landroid/view/LayoutInflater; */
    public static Object getLayoutInflater(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mLayoutInflater;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.fragment.app.Fragment) self).performGetLayoutInflater(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater; */
    public static Object getLayoutInflater$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.FragmentHostCallback) arg1).onGetLayoutInflater();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLayoutInflaterFactory();
                    api.androidx.core.view.LayoutInflaterCompat.setFactory2(arg1, o0);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
        return o0;
    }

    /** getLoaderManager()Landroidx/loader/app/LoaderManager; */
    public static Object getLoaderManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.app.LoaderManager.getInstance(self);
        return o0;
    }

    /** getNextTransition()I */
    public static int getNextTransition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mNextTransition;
                    return i0;
            }
        }
    }

    /** getParentFragment()Landroidx/fragment/app/Fragment; */
    public static Object getParentFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
        return o0;
    }

    /** getParentFragmentManager()Landroidx/fragment/app/FragmentManager; */
    public static Object getParentFragmentManager(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " not associated with a fragment manager.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getPopDirection()Z */
    public static int getPopDirection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mIsPop;
                    return i0;
            }
        }
    }

    /** getPopEnterAnim()I */
    public static int getPopEnterAnim(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mPopEnterAnim;
                    return i0;
            }
        }
    }

    /** getPopExitAnim()I */
    public static int getPopExitAnim(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mPopExitAnim;
                    return i0;
            }
        }
    }

    /** getPostOnViewCreatedAlpha()F */
    public static float getPostOnViewCreatedAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mPostOnViewCreatedAlpha);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getReenterTransition()Ljava/lang/Object; */
    public static Object getReenterTransition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mReenterTransition;
                    o1 = api.androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getExitTransition();
                case 4:
                    return o0;
            }
        }
    }

    /** getResources()Landroid/content/res/Resources; */
    public static Object getResources(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        o0 = ((api.android.content.Context) o0).getResources();
        return o0;
    }

    /** getRetainInstance()Z */
    public static int getRetainInstance(Object self) throws Throwable {
        int i0 = 0;
        api.androidx.fragment.app.strictmode.FragmentStrictMode.onGetRetainInstanceUsage(self);
        i0 = ((api.androidx.fragment.app.Fragment) self).mRetainInstance;
        return i0;
    }

    /** getReturnTransition()Ljava/lang/Object; */
    public static Object getReturnTransition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mReturnTransition;
                    o1 = api.androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getEnterTransition();
                case 4:
                    return o0;
            }
        }
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mSavedStateRegistryController;
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) o0).getSavedStateRegistry();
        return o0;
    }

    /** getSharedElementEnterTransition()Ljava/lang/Object; */
    public static Object getSharedElementEnterTransition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementEnterTransition;
                    return o0;
            }
        }
    }

    /** getSharedElementReturnTransition()Ljava/lang/Object; */
    public static Object getSharedElementReturnTransition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementReturnTransition;
                    o1 = api.androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getSharedElementEnterTransition();
                case 4:
                    return o0;
            }
        }
    }

    /** getSharedElementSourceNames()Ljava/util/ArrayList; */
    public static Object getSharedElementSourceNames(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementSourceNames;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    return o0;
            }
        }
    }

    /** getSharedElementTargetNames()Ljava/util/ArrayList; */
    public static Object getSharedElementTargetNames(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementTargetNames;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    return o0;
            }
        }
    }

    /** getString(I)Ljava/lang/String; */
    public static Object getString(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        return oA1;
    }

    /** getString(I[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getString$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1, arg2);
        return oA1;
    }

    /** getTag()Ljava/lang/String; */
    public static Object getTag(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mTag;
        return o0;
    }

    /** getTargetFragment()Landroidx/fragment/app/Fragment; */
    public static Object getTargetFragment$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.androidx.fragment.app.Fragment) self).getTargetFragment(i0);
        return o0;
    }

    /** getTargetRequestCode()I */
    public static int getTargetRequestCode(Object self) throws Throwable {
        int i0 = 0;
        api.androidx.fragment.app.strictmode.FragmentStrictMode.onGetTargetFragmentRequestCodeUsage(self);
        i0 = ((api.androidx.fragment.app.Fragment) self).mTargetRequestCode;
        return i0;
    }

    /** getText(I)Ljava/lang/CharSequence; */
    public static Object getText(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
        return oA1;
    }

    /** getUserVisibleHint()Z */
    public static int getUserVisibleHint(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.Fragment) self).mUserVisibleHint;
        return i0;
    }

    /** getView()Landroid/view/View; */
    public static Object getView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mView;
        return o0;
    }

    /** getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner; */
    public static Object getViewLifecycleOwner(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t access the Fragment View\'s LifecycleOwner for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " when getView() is null i.e., before onCreateView() or after onDestroyView()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getViewLifecycleOwnerLiveData()Landroidx/lifecycle/LiveData; */
    public static Object getViewLifecycleOwnerLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwnerLiveData;
        return o0;
    }

    /** getViewModelStore()Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).getMinimumMaxLifecycleState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getViewModelStore(self);
                    return o0;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Can\'t access ViewModels from detached fragment";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hasOptionsMenu()Z */
    public static int hasOptionsMenu(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.lang.Object) self).$parent$$hashCode();
        return i0;
    }

    /** initState()V */
    public static void initState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).initLifecycle();
        o0 = ((api.androidx.fragment.app.Fragment) self).mWho;
        ((api.androidx.fragment.app.Fragment) self).mPreviousWho = o0;
        o0 = api.java.util.UUID.randomUUID();
        o0 = ((api.java.util.UUID) o0).$toString();
        ((api.androidx.fragment.app.Fragment) self).mWho = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.Fragment) self).mAdded = i0;
        ((api.androidx.fragment.app.Fragment) self).mRemoving = i0;
        ((api.androidx.fragment.app.Fragment) self).mFromLayout = i0;
        ((api.androidx.fragment.app.Fragment) self).mInLayout = i0;
        ((api.androidx.fragment.app.Fragment) self).mRestored = i0;
        ((api.androidx.fragment.app.Fragment) self).mBackStackNesting = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.Fragment) self).mFragmentManager = o1;
        o2 = api.androidx.fragment.app.FragmentManagerImpl.$allocate();
        ((api.androidx.fragment.app.FragmentManagerImpl) o2).$init();
        ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager = o2;
        ((api.androidx.fragment.app.Fragment) self).mHost = o1;
        ((api.androidx.fragment.app.Fragment) self).mFragmentId = i0;
        ((api.androidx.fragment.app.Fragment) self).mContainerId = i0;
        ((api.androidx.fragment.app.Fragment) self).mTag = o1;
        ((api.androidx.fragment.app.Fragment) self).mHidden = i0;
        ((api.androidx.fragment.app.Fragment) self).mDetached = i0;
        return;
    }

    /** isAdded()Z */
    public static int isAdded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mAdded;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isDetached()Z */
    public static int isDetached(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.Fragment) self).mDetached;
        return i0;
    }

    /** isHidden()Z */
    public static int isHidden(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isParentHidden(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isInBackStack()Z */
    public static int isInBackStack(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mBackStackNesting;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isInLayout()Z */
    public static int isInLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.Fragment) self).mInLayout;
        return i0;
    }

    /** isMenuVisible()Z */
    public static int isMenuVisible(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mParentFragment;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isParentMenuVisible(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** isPostponed()Z */
    public static int isPostponed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionPostponed;
                    return i0;
            }
        }
    }

    /** isRemoving()Z */
    public static int isRemoving(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.Fragment) self).mRemoving;
        return i0;
    }

    /** isResumed()Z */
    public static int isResumed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mState;
                    i1 = 7;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isStateSaved()Z */
    public static int isStateSaved(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    return i0;
            }
        }
    }

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).isAdded();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).isHidden();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.android.view.View) o0).getWindowToken();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** noteStateNotSaved()V */
    public static void noteStateNotSaved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
        ((api.androidx.fragment.app.FragmentManager) o0).noteStateNotSaved();
        return;
    }

    /** onActivityCreated(Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
        return;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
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
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " received the following in onActivityResult(): requestCode: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " resultCode: ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = " data: ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg3);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = "FragmentManager";
                    api.android.util.Log.v(oA2, oA1);
                case 2:
                    return;
            }
        }
    }

    /** onAttach(Landroid/app/Activity;)V */
    public static void onAttach(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
        return;
    }

    /** onAttach(Landroid/content/Context;)V */
    public static void onAttach$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.fragment.app.FragmentHostCallback) arg1).getActivity();
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onAttach(arg1);
                case 5:
                    return;
            }
        }
    }

    /** onAttachFragment(Landroidx/fragment/app/Fragment;)V */
    public static void onAttachFragment(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
        return;
    }

    /** onContextItemSelected(Landroid/view/MenuItem;)Z */
    public static int onContextItemSelected(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
                    ((api.androidx.fragment.app.Fragment) self).restoreChildFragmentState();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o0).isStateAtLeast(iA1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) arg1).dispatchCreate();
                case 2:
                    return;
            }
        }
    }

    /** onCreateAnimation(IZI)Landroid/view/animation/Animation; */
    public static Object onCreateAnimation(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return oA1;
    }

    /** onCreateAnimator(IZI)Landroid/animation/Animator; */
    public static Object onCreateAnimator(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return oA1;
    }

    /** onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V */
    public static void onCreateContextMenu(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).requireActivity();
        ((api.android.app.Activity) o0).onCreateContextMenu(arg1, arg2, arg3);
        return;
    }

    /** onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V */
    public static void onCreateOptionsMenu(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.androidx.fragment.app.Fragment) self).mContentLayoutId;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onDestroyOptionsMenu()V */
    public static void onDestroyOptionsMenu(Object self) throws Throwable {
        return;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onDetach()V */
    public static void onDetach(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater; */
    public static Object onGetLayoutInflater(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.Fragment) self).getLayoutInflater(arg1);
        return arg1;
    }

    /** onHiddenChanged(Z)V */
    public static void onHiddenChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V */
    public static void onInflate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
        return;
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V */
    public static void onInflate$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.fragment.app.FragmentHostCallback) arg1).getActivity();
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onInflate(arg1, arg2, arg3);
                case 5:
                    return;
            }
        }
    }

    /** onLowMemory()V */
    public static void onLowMemory(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onMultiWindowModeChanged(Z)V */
    public static void onMultiWindowModeChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onOptionsItemSelected(Landroid/view/MenuItem;)Z */
    public static int onOptionsItemSelected(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onOptionsMenuClosed(Landroid/view/Menu;)V */
    public static void onOptionsMenuClosed(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onPictureInPictureModeChanged(Z)V */
    public static void onPictureInPictureModeChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onPrepareOptionsMenu(Landroid/view/Menu;)V */
    public static void onPrepareOptionsMenu(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPrimaryNavigationFragmentChanged(Z)V */
    public static void onPrimaryNavigationFragmentChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.fragment.app.Fragment) self).mCalled = iA1;
        return;
    }

    /** performActivityCreated(Landroid/os/Bundle;)V */
    public static void performActivityCreated(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).noteStateNotSaved();
                    i0 = 3;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onActivityCreated(arg1);
                    iA1 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.Fragment) self).restoreViewState();
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) arg1).dispatchActivityCreated();
                    return;
                case 2:
                    arg1 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " did not call through to super.onActivityCreated()";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** performAttach()V */
    public static void performAttach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mOnPreAttachedListeners;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment$OnPreAttachedListener.class);
                    ((api.androidx.fragment.app.Fragment$OnPreAttachedListener) o1).onPreAttached();
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mOnPreAttachedListeners;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    o1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    o2 = ((api.androidx.fragment.app.Fragment) self).createFragmentContainer();
                    ((api.androidx.fragment.app.FragmentManager) o0).attachController(o1, o2, self);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    ((api.androidx.fragment.app.Fragment) self).onAttach$2(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchOnAttachFragment(self);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchAttach();
                    return;
                case 5:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onAttach()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void performConfigurationChanged(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).onConfigurationChanged(arg1);
        return;
    }

    /** performContextItemSelected(Landroid/view/MenuItem;)Z */
    public static int performContextItemSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).onContextItemSelected(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o0).dispatchContextItemSelected(arg1);
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** performCreate(Landroid/os/Bundle;)V */
    public static void performCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).noteStateNotSaved();
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i1;
                    o1 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o2 = api.androidx.fragment.app.Fragment$6.$allocate();
                    ((api.androidx.fragment.app.Fragment$6) o2).$init(self);
                    ((api.androidx.lifecycle.LifecycleRegistry) o1).addObserver(o2);
                    ((api.androidx.fragment.app.Fragment) self).onCreate(arg1);
                    ((api.androidx.fragment.app.Fragment) self).mIsCreated = i0;
                    iA1 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
                    ((api.androidx.lifecycle.LifecycleRegistry) arg1).handleLifecycleEvent(o0);
                    return;
                case 2:
                    arg1 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " did not call through to super.onCreate()";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** performCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)Z */
    public static int performCreateOptionsMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.Fragment) self).onCreateOptionsMenu(arg1, arg2);
                    i1 = 1;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o0).dispatchCreateOptionsMenu(arg1, arg2);
                    i1 = i1 | iA1;
                case 5:
                    return i1;
            }
        }
    }

    /** performCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V */
    public static void performCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).noteStateNotSaved();
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mPerformedCreateView = i0;
                    o0 = api.androidx.fragment.app.FragmentViewLifecycleOwner.$allocate();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewModelStore();
                    o2 = api.androidx.fragment.app.i.$allocate();
                    ((api.androidx.fragment.app.i) o2).$init(self);
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).$init(self, o1, o2);
                    ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner = o0;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).onCreateView(arg1, arg2, arg3);
                    ((api.androidx.fragment.app.Fragment) self).mView = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) arg1).initialize();
                    iA1 = 3;
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Setting ViewLifecycleOwner on View ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).mView;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " for Fragment ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "FragmentManager";
                    api.android.util.Log.d(arg2, arg1);
                case 3:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    arg2 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    api.androidx.lifecycle.ViewTreeLifecycleOwner.set(arg1, arg2);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    arg2 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    api.androidx.lifecycle.ViewTreeViewModelStoreOwner.set(arg1, arg2);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    arg2 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    api.androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(arg1, arg2);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwnerLiveData;
                    arg2 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).setValue(arg2);
                    block = 6; continue;
                case 4:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    iA1 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) arg1).isInitialized();
                    if (iA1 != 0) { block = 7; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner = arg1;
                case 6:
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Called getViewLifecycleOwner() but onCreateView() returned null";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** performDestroy()V */
    public static void performDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchDestroy();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).mIsCreated = i0;
                    ((api.androidx.fragment.app.Fragment) self).onDestroy();
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onDestroy()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performDestroyView()V */
    public static void performDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchDestroyView();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    o0 = ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    i0 = ((api.androidx.lifecycle.Lifecycle$State) o0).isAtLeast(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).handleLifecycleEvent(o1);
                case 3:
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onDestroyView();
                    i1 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.loader.app.LoaderManager.getInstance(self);
                    ((api.androidx.loader.app.LoaderManager) o1).markForRedelivery();
                    ((api.androidx.fragment.app.Fragment) self).mPerformedCreateView = i0;
                    return;
                case 5:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onDestroyView()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performDetach()V */
    public static void performDetach(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onDetach();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mLayoutInflater = o0;
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isDestroyed();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchDestroy();
                    o0 = api.androidx.fragment.app.FragmentManagerImpl.$allocate();
                    ((api.androidx.fragment.app.FragmentManagerImpl) o0).$init();
                    ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager = o0;
                case 3:
                    return;
                case 4:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onDetach()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater; */
    public static Object performGetLayoutInflater(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.Fragment) self).onGetLayoutInflater(arg1);
        ((api.androidx.fragment.app.Fragment) self).mLayoutInflater = arg1;
        return arg1;
    }

    /** performLowMemory()V */
    public static void performLowMemory(Object self) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).onLowMemory();
        return;
    }

    /** performMultiWindowModeChanged(Z)V */
    public static void performMultiWindowModeChanged(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).onMultiWindowModeChanged(arg1);
        return;
    }

    /** performOptionsItemSelected(Landroid/view/MenuItem;)Z */
    public static int performOptionsItemSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.fragment.app.Fragment) self).onOptionsItemSelected(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o0).dispatchOptionsItemSelected(arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** performOptionsMenuClosed(Landroid/view/Menu;)V */
    public static void performOptionsMenuClosed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.Fragment) self).onOptionsMenuClosed(arg1);
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchOptionsMenuClosed(arg1);
                case 5:
                    return;
            }
        }
    }

    /** performPause()V */
    public static void performPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchPause();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).handleLifecycleEvent(o1);
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    i0 = 6;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onPause();
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onPause()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performPictureInPictureModeChanged(Z)V */
    public static void performPictureInPictureModeChanged(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).onPictureInPictureModeChanged(arg1);
        return;
    }

    /** performPrepareOptionsMenu(Landroid/view/Menu;)Z */
    public static int performPrepareOptionsMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHidden;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.Fragment) self).onPrepareOptionsMenu(arg1);
                    i1 = 1;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o0).dispatchPrepareOptionsMenu(arg1);
                    i1 = i1 | iA1;
                case 5:
                    return i1;
            }
        }
    }

    /** performPrimaryNavigationFragmentChanged()V */
    public static void performPrimaryNavigationFragmentChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isPrimaryNavigation(self);
                    o1 = ((api.androidx.fragment.app.Fragment) self).mIsPrimaryNavigationFragment;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.Boolean.valueOf(i0);
                    ((api.androidx.fragment.app.Fragment) self).mIsPrimaryNavigationFragment = o1;
                    ((api.androidx.fragment.app.Fragment) self).onPrimaryNavigationFragmentChanged(i0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchPrimaryNavigationFragmentChanged();
                case 3:
                    return;
            }
        }
    }

    /** performResume()V */
    public static void performResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).noteStateNotSaved();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) o0).execPendingActions(i1);
                    i0 = 7;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onResume();
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).handleLifecycleEvent(o1);
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchResume();
                    return;
                case 4:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onResume()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performSaveInstanceState(Landroid/os/Bundle;)V */
    public static void performSaveInstanceState(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).onSaveInstanceState(arg1);
        return;
    }

    /** performStart()V */
    public static void performStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).noteStateNotSaved();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) o0).execPendingActions(i1);
                    i0 = 5;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onStart();
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).handleLifecycleEvent(o1);
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchStart();
                    return;
                case 4:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onStart()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performStop()V */
    public static void performStop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchStop();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) o0).handleLifecycleEvent(o1);
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mLifecycleRegistry;
                    o1 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).handleLifecycleEvent(o1);
                    i0 = 4;
                    ((api.androidx.fragment.app.Fragment) self).mState = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onStop();
                    i0 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not call through to super.onStop()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** performViewCreated()V */
    public static void performViewCreated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "savedInstanceState";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    ((api.androidx.fragment.app.Fragment) self).onViewCreated(o1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchViewCreated();
                    return;
            }
        }
    }

    /** postponeEnterTransition()V */
    public static void postponeEnterTransition(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        i1 = 1;
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionPostponed = i1;
        return;
    }

    /** postponeEnterTransition(JLjava/util/concurrent/TimeUnit;)V */
    public static void postponeEnterTransition$2(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    i1 = 1;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionPostponed = i1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).mPostponedHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mPostponedDurationRunnable;
                    ((api.android.os.Handler) o0).removeCallbacks(o1);
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getHost();
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getHandler();
                    ((api.androidx.fragment.app.Fragment) self).mPostponedHandler = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    ((api.androidx.fragment.app.Fragment) self).mPostponedHandler = o0;
                case 5:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mPostponedHandler;
                    o1 = ((api.androidx.fragment.app.Fragment) self).mPostponedDurationRunnable;
                    ((api.android.os.Handler) o0).removeCallbacks(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mPostponedHandler;
                    o1 = ((api.androidx.fragment.app.Fragment) self).mPostponedDurationRunnable;
                    arg1 = ((api.java.util.concurrent.TimeUnit) arg2).toMillis(arg1);
                    ((api.android.os.Handler) o0).postDelayed(o1, arg1);
                    return;
            }
        }
    }

    /** registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object registerForActivityResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.Fragment$7.$allocate();
        ((api.androidx.fragment.app.Fragment$7) o0).$init(self);
        arg1 = ((api.androidx.fragment.app.Fragment) self).prepareCallInternal(arg1, o0, arg2);
        return arg1;
    }

    /** registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultRegistry;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object registerForActivityResult$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.Fragment$8.$allocate();
        ((api.androidx.fragment.app.Fragment$8) o0).$init(self, arg2);
        arg1 = ((api.androidx.fragment.app.Fragment) self).prepareCallInternal(arg1, o0, arg3);
        return arg1;
    }

    /** registerForContextMenu(Landroid/view/View;)V */
    public static void registerForContextMenu(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) arg1).setOnCreateContextMenuListener(self);
        return;
    }

    /** requestPermissions([Ljava/lang/String;I)V */
    public static void requestPermissions(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    ((api.androidx.fragment.app.FragmentManager) o0).launchRequestPermissions(self, arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Fragment ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append$2(self);
                    o0 = " not attached to Activity";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** requireActivity()Landroidx/fragment/app/FragmentActivity; */
    public static Object requireActivity(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " not attached to an activity.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** requireArguments()Landroid/os/Bundle; */
    public static Object requireArguments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " does not have any arguments.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** requireContext()Landroid/content/Context; */
    public static Object requireContext(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " not attached to a context.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** requireFragmentManager()Landroidx/fragment/app/FragmentManager; */
    public static Object requireFragmentManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
        return o0;
    }

    /** requireHost()Ljava/lang/Object; */
    public static Object requireHost(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getHost();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " not attached to a host.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** requireParentFragment()Landroidx/fragment/app/Fragment; */
    public static Object requireParentFragment(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragment();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o1 = "Fragment ";
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(self);
                    o1 = " is not attached to any Fragment or host";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(self);
                    o1 = " is not a child Fragment, it is directly attached to ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    return o0;
            }
        }
    }

    /** requireView()Landroid/view/View; */
    public static Object requireView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " did not return a View from onCreateView() or this was called before onCreateView().";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** restoreChildFragmentState()V */
    public static void restoreChildFragmentState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = "childFragmentManager";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o1).restoreSaveStateInternal(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).dispatchCreate();
                case 3:
                    return;
            }
        }
    }

    /** restoreViewState(Landroid/os/Bundle;)V */
    public static void restoreViewState$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedViewState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    ((api.android.view.View) o1).restoreHierarchyState(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mSavedViewState = o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) self).mCalled = i0;
                    ((api.androidx.fragment.app.Fragment) self).onViewStateRestored(arg1);
                    iA1 = ((api.androidx.fragment.app.Fragment) self).mCalled;
                    if (iA1 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mViewLifecycleOwner;
                    o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
                    ((api.androidx.fragment.app.FragmentViewLifecycleOwner) arg1).handleLifecycleEvent(o0);
                case 5:
                    return;
                case 6:
                    arg1 = api.androidx.fragment.app.SuperNotCalledException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " did not call through to super.onViewStateRestored()";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.fragment.app.SuperNotCalledException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setAllowEnterTransitionOverlap(Z)V */
    public static void setAllowEnterTransitionOverlap(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mAllowEnterTransitionOverlap = oA1;
        return;
    }

    /** setAllowReturnTransitionOverlap(Z)V */
    public static void setAllowReturnTransitionOverlap(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mAllowReturnTransitionOverlap = oA1;
        return;
    }

    /** setAnimations(IIII)V */
    public static void setAnimations(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    if (arg1 != 0) { block = 6; continue; }
                case 2:
                    if (arg2 != 0) { block = 6; continue; }
                case 3:
                    if (arg3 != 0) { block = 6; continue; }
                case 4:
                    if (arg4 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterAnim = arg1;
                    oA1 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) oA1).mExitAnim = arg2;
                    oA1 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) oA1).mPopEnterAnim = arg3;
                    oA1 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) oA1).mPopExitAnim = arg4;
                    return;
            }
        }
    }

    /** setArguments(Landroid/os/Bundle;)V */
    public static void setArguments(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) self).isStateSaved();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Fragment already added and state has been saved";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.androidx.fragment.app.Fragment) self).mArguments = arg1;
                    return;
            }
        }
    }

    /** setEnterSharedElementCallback(Landroidx/core/app/SharedElementCallback;)V */
    public static void setEnterSharedElementCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionCallback = arg1;
        return;
    }

    /** setEnterTransition(Ljava/lang/Object;)V */
    public static void setEnterTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransition = arg1;
        return;
    }

    /** setExitSharedElementCallback(Landroidx/core/app/SharedElementCallback;)V */
    public static void setExitSharedElementCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mExitTransitionCallback = arg1;
        return;
    }

    /** setExitTransition(Ljava/lang/Object;)V */
    public static void setExitTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mExitTransition = arg1;
        return;
    }

    /** setFocusedView(Landroid/view/View;)V */
    public static void setFocusedView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mFocusedView = arg1;
        return;
    }

    /** setHasOptionsMenu(Z)V */
    public static void setHasOptionsMenu(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    if (i0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.androidx.fragment.app.Fragment) self).mHasMenu = arg1;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).isAdded();
                    if (arg1 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).isHidden();
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    ((api.androidx.fragment.app.FragmentHostCallback) oA1).onSupportInvalidateOptionsMenu();
                case 4:
                    return;
            }
        }
    }

    /** setInitialSavedState(Landroidx/fragment/app/Fragment$SavedState;)V */
    public static void setInitialSavedState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment$SavedState) arg1).mState;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState = arg1;
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Fragment already added";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setMenuVisibility(Z)V */
    public static void setMenuVisibility(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mMenuVisible;
                    if (i0 == arg1) { block = 5; continue; }
                case 1:
                    ((api.androidx.fragment.app.Fragment) self).mMenuVisible = arg1;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mHasMenu;
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).isAdded();
                    if (arg1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).isHidden();
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    ((api.androidx.fragment.app.FragmentHostCallback) oA1).onSupportInvalidateOptionsMenu();
                case 5:
                    return;
            }
        }
    }

    /** setNextTransition(I)V */
    public static void setNextTransition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mNextTransition = arg1;
                    return;
            }
        }
    }

    /** setPopDirection(Z)V */
    public static void setPopDirection(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mIsPop = arg1;
                    return;
            }
        }
    }

    /** setPostOnViewCreatedAlpha(F)V */
    public static void setPostOnViewCreatedAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mPostOnViewCreatedAlpha = Float.intBitsToFloat(bits1);
        return;
    }

    /** setReenterTransition(Ljava/lang/Object;)V */
    public static void setReenterTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mReenterTransition = arg1;
        return;
    }

    /** setRetainInstance(Z)V */
    public static void setRetainInstance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onSetRetainInstanceUsage(self);
                    ((api.androidx.fragment.app.Fragment) self).mRetainInstance = arg1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.FragmentManager) o0).addRetainedFragment(self);
                    block = 5; continue;
                case 3:
                    ((api.androidx.fragment.app.FragmentManager) o0).removeRetainedFragment(self);
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                    ((api.androidx.fragment.app.Fragment) self).mRetainInstanceChangedWhileDetached = arg1;
                case 5:
                    return;
            }
        }
    }

    /** setReturnTransition(Ljava/lang/Object;)V */
    public static void setReturnTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mReturnTransition = arg1;
        return;
    }

    /** setSharedElementEnterTransition(Ljava/lang/Object;)V */
    public static void setSharedElementEnterTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementEnterTransition = arg1;
        return;
    }

    /** setSharedElementNames(Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void setSharedElementNames(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementSourceNames = arg1;
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementTargetNames = arg2;
        return;
    }

    /** setSharedElementReturnTransition(Ljava/lang/Object;)V */
    public static void setSharedElementReturnTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
        ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mSharedElementReturnTransition = arg1;
        return;
    }

    /** setTargetFragment(Landroidx/fragment/app/Fragment;I)V */
    public static void setTargetFragment(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onSetTargetFragmentUsage(self, arg1, arg2);
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    block = 5; continue;
                case 4:
                    o2 = o1;
                case 5:
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    if (o0 != o2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " must share the same FragmentManager to be set as a target fragment";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 10:
                    o0 = arg1;
                case 11:
                    if (o0 == null) { block = 15; continue; }
                case 12:
                    i2 = ((api.androidx.fragment.app.Fragment) o0).$equals(self);
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getTargetFragment(i2);
                    block = 11; continue;
                case 14:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Setting ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " as the target of ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    arg1 = " would create a target cycle";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 15:
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    ((api.androidx.fragment.app.Fragment) self).mTargetWho = o1;
                    ((api.androidx.fragment.app.Fragment) self).mTarget = o1;
                    block = 21; continue;
                case 17:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.androidx.fragment.app.Fragment) self).mTargetWho = arg1;
                    ((api.androidx.fragment.app.Fragment) self).mTarget = o1;
                    block = 21; continue;
                case 20:
                    ((api.androidx.fragment.app.Fragment) self).mTargetWho = o1;
                    ((api.androidx.fragment.app.Fragment) self).mTarget = arg1;
                case 21:
                    ((api.androidx.fragment.app.Fragment) self).mTargetRequestCode = arg2;
                    return;
            }
        }
    }

    /** setUserVisibleHint(Z)V */
    public static void setUserVisibleHint(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onSetUserVisibleHint(self, arg1);
                    i0 = ((api.androidx.fragment.app.Fragment) self).mUserVisibleHint;
                    i1 = 5;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    if (arg1 == 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mState;
                    if (i0 >= i1) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.androidx.fragment.app.Fragment) self).isAdded();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.androidx.fragment.app.Fragment) self).mIsCreated;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mFragmentManager;
                    o2 = ((api.androidx.fragment.app.FragmentManager) o0).createOrGetFragmentStateManager(self);
                    ((api.androidx.fragment.app.FragmentManager) o0).performPendingDeferredStart(o2);
                case 7:
                    ((api.androidx.fragment.app.Fragment) self).mUserVisibleHint = arg1;
                    i0 = ((api.androidx.fragment.app.Fragment) self).mState;
                    if (i0 >= i1) { block = 10; continue; }
                case 8:
                    if (arg1 != 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    ((api.androidx.fragment.app.Fragment) self).mDeferStart = i0;
                    o0 = ((api.androidx.fragment.app.Fragment) self).mSavedFragmentState;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    ((api.androidx.fragment.app.Fragment) self).mSavedUserVisibleHint = oA1;
                case 13:
                    return;
            }
        }
    }

    /** shouldShowRequestPermissionRationale(Ljava/lang/String;)Z */
    public static int shouldShowRequestPermissionRationale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.fragment.app.FragmentHostCallback) o0).onShouldShowRequestPermissionRationale(arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** startActivity(Landroid/content/Intent;)V */
    public static void startActivity(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.Fragment) self).startActivity(arg1, o0);
        return;
    }

    /** startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void startActivity$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    ((api.androidx.fragment.app.FragmentHostCallback) o0).onStartActivityFromFragment(self, arg1, i1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Fragment ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(self);
                    o0 = " not attached to Activity";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** startActivityForResult(Landroid/content/Intent;I)V */
    public static void startActivityForResult(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.Fragment) self).startActivityForResult(arg1, arg2, o0);
        return;
    }

    /** startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V */
    public static void startActivityForResult$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    ((api.androidx.fragment.app.FragmentManager) o0).launchStartActivityForResult(self, arg1, arg2, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg3 = "Fragment ";
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    ((api.java.lang.StringBuilder) oA2).append$2(self);
                    arg3 = " not attached to Activity";
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V */
    public static void startIntentSenderForResult(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = ((api.androidx.fragment.app.Fragment) o9).mHost;
                    o1 = "Fragment ";
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " received the following in startIntentSenderForResult() requestCode: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i3 = arg2;
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = " IntentSender: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o2 = arg1;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " fillInIntent: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o4 = arg3;
                    ((api.java.lang.StringBuilder) o0).append$2(arg3);
                    o1 = " options: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o8 = arg7;
                    ((api.java.lang.StringBuilder) o0).append$2(o8);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                    block = 4; continue;
                case 3:
                    o2 = arg1;
                    i3 = arg2;
                    o4 = arg3;
                    o8 = arg7;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    i6 = arg5;
                    i7 = arg6;
                    o8 = arg7;
                    ((api.androidx.fragment.app.FragmentManager) o0).launchStartIntentSenderForResult(o1, o2, i3, o4, i5, i6, i7, o8);
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(self);
                    o1 = " not attached to Activity";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** startPostponedEnterTransition()V */
    public static void startPostponedEnterTransition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mAnimationInfo;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    i0 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionPostponed;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).ensureAnimationInfo();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o0).mEnterTransitionPostponed = i1;
                    block = 8; continue;
                case 5:
                    o0 = api.android.os.Looper.myLooper();
                    o1 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    o1 = ((api.androidx.fragment.app.FragmentHostCallback) o1).getHandler();
                    o1 = ((api.android.os.Handler) o1).getLooper();
                    if (o0 == o1) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) self).mHost;
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getHandler();
                    o1 = api.androidx.fragment.app.Fragment$3.$allocate();
                    ((api.androidx.fragment.app.Fragment$3) o1).$init(self);
                    ((api.android.os.Handler) o0).postAtFrontOfQueue(o1);
                    block = 8; continue;
                case 7:
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) self).callStartTransitionListener(i0);
                case 8:
                    return;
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
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = api.java.lang.System.identityHashCode(self);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).mWho;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.Fragment) self).mFragmentId;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = " id=0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.Fragment) self).mFragmentId;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).mTag;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = " tag=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.Fragment) self).mTag;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** unregisterForContextMenu(Landroid/view/View;)V */
    public static void unregisterForContextMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setOnCreateContextMenuListener(o0);
        return;
    }
}
