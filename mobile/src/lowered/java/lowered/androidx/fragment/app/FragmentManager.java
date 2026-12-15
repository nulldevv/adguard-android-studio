package lowered.androidx.fragment.app;

/** FragmentManager.java (androidx.fragment.app.FragmentManager) */
public final class FragmentManager {
    public static boolean DEBUG;
    public static final String EXTRA_CREATED_FILLIN_INTENT = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    public static final String FRAGMENT_KEY_PREFIX = "fragment_";
    public static final String FRAGMENT_MANAGER_STATE_KEY = "state";
    public static final int POP_BACK_STACK_INCLUSIVE = 1;
    public static final String RESULT_KEY_PREFIX = "result_";
    public static final String SAVED_STATE_KEY = "android:support:fragments";
    public static final String TAG = "FragmentManager";
    /** Ljava/util/ArrayList; */
    public Object mBackStack;
    /** Ljava/util/ArrayList; */
    public Object mBackStackChangeListeners;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object mBackStackIndex;
    /** Ljava/util/Map; */
    public Object mBackStackStates;
    /** Landroidx/fragment/app/FragmentContainer; */
    public Object mContainer;
    /** Ljava/util/ArrayList; */
    public Object mCreatedMenus;
    public int mCurState;
    /** Landroidx/fragment/app/SpecialEffectsControllerFactory; */
    public Object mDefaultSpecialEffectsControllerFactory;
    public boolean mDestroyed;
    /** Ljava/lang/Runnable; */
    public Object mExecCommit;
    public boolean mExecutingActions;
    /** Landroidx/fragment/app/FragmentFactory; */
    public Object mFragmentFactory;
    /** Landroidx/fragment/app/FragmentStore; */
    public Object mFragmentStore;
    public boolean mHavePendingDeferredStart;
    /** Landroidx/fragment/app/FragmentHostCallback; */
    public Object mHost;
    /** Landroidx/fragment/app/FragmentFactory; */
    public Object mHostFragmentFactory;
    /** Ljava/util/ArrayDeque; */
    public Object mLaunchedFragments;
    /** Landroidx/fragment/app/FragmentLayoutInflaterFactory; */
    public Object mLayoutInflaterFactory;
    /** Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher; */
    public Object mLifecycleCallbacksDispatcher;
    /** Landroidx/core/view/MenuProvider; */
    public Object mMenuProvider;
    public boolean mNeedMenuInvalidate;
    /** Landroidx/fragment/app/FragmentManagerViewModel; */
    public Object mNonConfig;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mOnAttachListeners;
    /** Landroidx/activity/OnBackPressedCallback; */
    public Object mOnBackPressedCallback;
    /** Landroidx/activity/OnBackPressedDispatcher; */
    public Object mOnBackPressedDispatcher;
    /** Landroidx/core/util/Consumer; */
    public Object mOnConfigurationChangedListener;
    /** Landroidx/core/util/Consumer; */
    public Object mOnMultiWindowModeChangedListener;
    /** Landroidx/core/util/Consumer; */
    public Object mOnPictureInPictureModeChangedListener;
    /** Landroidx/core/util/Consumer; */
    public Object mOnTrimMemoryListener;
    /** Landroidx/fragment/app/Fragment; */
    public Object mParent;
    /** Ljava/util/ArrayList; */
    public Object mPendingActions;
    /** Landroidx/fragment/app/Fragment; */
    public Object mPrimaryNav;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object mRequestPermissions;
    /** Ljava/util/Map; */
    public Object mResultListeners;
    /** Ljava/util/Map; */
    public Object mResults;
    /** Landroidx/fragment/app/SpecialEffectsControllerFactory; */
    public Object mSpecialEffectsControllerFactory;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object mStartActivityForResult;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object mStartIntentSenderForResult;
    public boolean mStateSaved;
    public boolean mStopped;
    /** Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy; */
    public Object mStrictModePolicy;
    /** Ljava/util/ArrayList; */
    public Object mTmpAddedFragments;
    /** Ljava/util/ArrayList; */
    public Object mTmpIsPop;
    /** Ljava/util/ArrayList; */
    public Object mTmpRecords;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentManager) self).mPendingActions = o0;
        o0 = api.androidx.fragment.app.FragmentStore.$allocate();
        ((api.androidx.fragment.app.FragmentStore) o0).$init();
        ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore = o0;
        o0 = api.androidx.fragment.app.FragmentLayoutInflaterFactory.$allocate();
        ((api.androidx.fragment.app.FragmentLayoutInflaterFactory) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mLayoutInflaterFactory = o0;
        o0 = api.androidx.fragment.app.FragmentManager$1.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.FragmentManager$1) o0).$init(self, i1);
        ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedCallback = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init();
        ((api.androidx.fragment.app.FragmentManager) self).mBackStackIndex = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        ((api.androidx.fragment.app.FragmentManager) self).mBackStackStates = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        ((api.androidx.fragment.app.FragmentManager) self).mResults = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        ((api.androidx.fragment.app.FragmentManager) self).mResultListeners = o0;
        o0 = api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher.$allocate();
        ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentManager) self).mOnAttachListeners = o0;
        o0 = api.androidx.fragment.app.o.$allocate();
        ((api.androidx.fragment.app.o) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mOnConfigurationChangedListener = o0;
        o0 = api.androidx.fragment.app.p.$allocate();
        ((api.androidx.fragment.app.p) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mOnTrimMemoryListener = o0;
        o0 = api.androidx.fragment.app.q.$allocate();
        ((api.androidx.fragment.app.q) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mOnMultiWindowModeChangedListener = o0;
        o0 = api.androidx.fragment.app.r.$allocate();
        ((api.androidx.fragment.app.r) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mOnPictureInPictureModeChangedListener = o0;
        o0 = api.androidx.fragment.app.FragmentManager$2.$allocate();
        ((api.androidx.fragment.app.FragmentManager$2) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mMenuProvider = o0;
        i0 = -1;
        ((api.androidx.fragment.app.FragmentManager) self).mCurState = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mFragmentFactory = o0;
        o1 = api.androidx.fragment.app.FragmentManager$3.$allocate();
        ((api.androidx.fragment.app.FragmentManager$3) o1).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mHostFragmentFactory = o1;
        ((api.androidx.fragment.app.FragmentManager) self).mSpecialEffectsControllerFactory = o0;
        o0 = api.androidx.fragment.app.FragmentManager$4.$allocate();
        ((api.androidx.fragment.app.FragmentManager$4) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mDefaultSpecialEffectsControllerFactory = o0;
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.androidx.fragment.app.FragmentManager) self).mLaunchedFragments = o0;
        o0 = api.androidx.fragment.app.FragmentManager$5.$allocate();
        ((api.androidx.fragment.app.FragmentManager$5) o0).$init(self);
        ((api.androidx.fragment.app.FragmentManager) self).mExecCommit = o0;
        return;
    }

    /** a(Landroidx/fragment/app/FragmentManager;Ljava/lang/Integer;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) arg1).lambda$new$1(arg2);
        return;
    }

    /** access$000(Landroidx/fragment/app/FragmentManager;)Ljava/util/Map; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).mResults;
        return arg1;
    }

    /** access$100(Landroidx/fragment/app/FragmentManager;)Ljava/util/Map; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).mResultListeners;
        return arg1;
    }

    /** access$200(Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/FragmentStore; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).mFragmentStore;
        return arg1;
    }

    /** b(Landroidx/fragment/app/FragmentManager;)Landroid/os/Bundle; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).lambda$attachController$4();
        return arg1;
    }

    /** c(Landroidx/fragment/app/FragmentManager;Landroidx/core/app/PictureInPictureModeChangedInfo;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) arg1).lambda$new$3(arg2);
        return;
    }

    /** checkStateLoss()V */
    public static void checkStateLoss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isStateSaved();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Can not perform this action after onSaveInstanceState";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** cleanupExec()V */
    public static void cleanupExec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = i0;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
        ((api.java.util.ArrayList) o0).clear();
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
        ((api.java.util.ArrayList) o0).clear();
        return;
    }

    /** clearBackStackStateViewModels()V */
    public static void clearBackStackStateViewModels(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = (o0 instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getNonConfig();
                    i0 = ((api.androidx.fragment.app.FragmentManagerViewModel) o0).isCleared();
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    i0 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    i0 = ((api.android.app.Activity) o0).isChangingConfigurations();
                    i0 = i0 ^ 1;
                case 4:
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackStates;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.BackStackState.class);
                    o1 = ((api.androidx.fragment.app.BackStackState) o1).mFragments;
                    o1 = ((api.java.util.List) o1).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o3 = ((api.androidx.fragment.app.FragmentStore) o3).getNonConfig();
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o3).clearNonConfigState(o2, i4);
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** collectAllSpecialEffectsController()Ljava/util/Set; */
    public static Object collectAllSpecialEffectsController(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.FragmentStore) o1).getActiveFragmentStateManagers();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentStateManager.class);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o2).getFragment();
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mContainer;
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).getSpecialEffectsControllerFactory();
                    o2 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController$2(o2, o3);
                    ((api.java.util.Set) o0).add(o2);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** collectChangedControllers(Ljava/util/ArrayList;II)Ljava/util/Set; */
    public static Object collectChangedControllers(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                case 1:
                    if (arg2 >= arg3) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.ArrayList) arg1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.BackStackRecord.class);
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) o1).mOps;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mContainer;
                    if (o2 == null) { block = 3; continue; }
                case 6:
                    o2 = api.androidx.fragment.app.SpecialEffectsController.getOrCreateController(o2, self);
                    ((api.java.util.Set) o0).add(o2);
                    block = 3; continue;
                case 7:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** d(Landroidx/fragment/app/FragmentManager;Landroidx/core/app/MultiWindowModeChangedInfo;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) arg1).lambda$new$2(arg2);
        return;
    }

    /** dispatchParentPrimaryNavigationFragmentChanged(Landroidx/fragment/app/Fragment;)V */
    public static void dispatchParentPrimaryNavigationFragmentChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).findActiveFragment(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.Fragment) arg1).performPrimaryNavigationFragmentChanged();
                case 3:
                    return;
            }
        }
    }

    /** dispatchStateChange(I)V */
    public static void dispatchStateChange(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = i0;
                        o2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                        ((api.androidx.fragment.app.FragmentStore) o2).dispatchStateChange(arg1);
                        ((api.androidx.fragment.app.FragmentManager) self).moveToState(arg1, i1);
                        oA1 = ((api.androidx.fragment.app.FragmentManager) self).collectAllSpecialEffectsController();
                        oA1 = ((api.java.util.Set) oA1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) oA1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) oA1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.SpecialEffectsController.class);
                        ((api.androidx.fragment.app.SpecialEffectsController) o2).forceCompleteAllOperations();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    oA1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = i1;
                    ((api.androidx.fragment.app.FragmentManager) self).execPendingActions(i0);
                    return;
                case 7:
                    ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = i1;
                    throw (Throwable) oA1;
            }
        }
    }

    /** doPendingDeferredStart()V */
    public static void doPendingDeferredStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mHavePendingDeferredStart;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).mHavePendingDeferredStart = i0;
                    ((api.androidx.fragment.app.FragmentManager) self).startPendingDeferredFragments();
                case 2:
                    return;
            }
        }
    }

    /** e(Landroidx/fragment/app/FragmentManager;Landroid/content/res/Configuration;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) arg1).lambda$new$0(arg2);
        return;
    }

    /** enableDebugLogging(Z)V */
    public static void enableDebugLogging(int arg1) throws Throwable {
        api.androidx.fragment.app.FragmentManager.DEBUG = arg1;
        return;
    }

    /** endAnimatingAwayFragments()V */
    public static void endAnimatingAwayFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).collectAllSpecialEffectsController();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController.class);
                    ((api.androidx.fragment.app.SpecialEffectsController) o1).forceCompleteAllOperations();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** ensureExecReady(Z)V */
    public static void ensureExecReady(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions;
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mDestroyed;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "FragmentManager has been destroyed";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "FragmentManager has not been attached to a host.";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 5:
                    o0 = api.android.os.Looper.myLooper();
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o1 = ((api.androidx.fragment.app.FragmentHostCallback) o1).getHandler();
                    o1 = ((api.android.os.Handler) o1).getLooper();
                    if (o0 != o1) { block = 11; continue; }
                case 6:
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.fragment.app.FragmentManager) self).checkStateLoss();
                case 8:
                    oA1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA1).$init();
                    ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords = oA1;
                    oA1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA1).$init();
                    ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop = oA1;
                case 10:
                    return;
                case 11:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Must be called from main thread of fragment host";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 12:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "FragmentManager is already executing transactions";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** executeOps(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V */
    public static void executeOps(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.util.ArrayList) arg1).get(arg3);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.BackStackRecord.class);
                    o1 = ((api.java.util.ArrayList) arg2).get(arg3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = -1;
                    ((api.androidx.fragment.app.BackStackRecord) o0).bumpBackStackNesting(i1);
                    ((api.androidx.fragment.app.BackStackRecord) o0).executePopOps();
                    block = 4; continue;
                case 3:
                    i1 = 1;
                    ((api.androidx.fragment.app.BackStackRecord) o0).bumpBackStackNesting(i1);
                    ((api.androidx.fragment.app.BackStackRecord) o0).executeOps();
                case 4:
                    arg3 = arg3 + 1;
                    block = 0; continue;
                case 5:
                    return;
            }
        }
    }

    /** executeOpsTogether(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V */
    public static void executeOpsTogether(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.ArrayList) arg1).get(arg3);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.BackStackRecord.class);
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) o0).mReorderingAllowed;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpAddedFragments;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.fragment.app.FragmentManager) self).mTmpAddedFragments = o1;
                    block = 3; continue;
                case 2:
                    ((api.java.util.ArrayList) o1).clear();
                case 3:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpAddedFragments;
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o2 = ((api.androidx.fragment.app.FragmentStore) o2).getFragments();
                    ((api.java.util.ArrayList) o1).addAll(o2);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).getPrimaryNavigationFragment();
                    i2 = 0;
                    o2 = null;
                    i3 = arg3;
                    i4 = i2;
                case 4:
                    i5 = 1;
                    if (i3 >= arg4) { block = 14; continue; }
                case 5:
                    o6 = ((api.java.util.ArrayList) arg1).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.androidx.fragment.app.BackStackRecord.class);
                    o7 = ((api.java.util.ArrayList) arg2).get(i3);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Boolean.class);
                    i7 = ((api.java.lang.Boolean) o7).booleanValue();
                    if (i7 != 0) { block = 7; continue; }
                case 6:
                    o7 = ((api.androidx.fragment.app.FragmentManager) self).mTmpAddedFragments;
                    o1 = ((api.androidx.fragment.app.BackStackRecord) o6).expandOps(o7, o1);
                    block = 8; continue;
                case 7:
                    o7 = ((api.androidx.fragment.app.FragmentManager) self).mTmpAddedFragments;
                    o1 = ((api.androidx.fragment.app.BackStackRecord) o6).trackAddedFragmentsInPop(o7, o1);
                case 8:
                    if (i4 != 0) { block = 12; continue; }
                case 9:
                    i4 = ((api.androidx.fragment.app.FragmentTransaction) o6).mAddToBackStack;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i4 = i2;
                    block = 13; continue;
                case 12:
                    i4 = i5;
                case 13:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 14:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpAddedFragments;
                    ((api.java.util.ArrayList) o1).clear();
                    if (i0 != 0) { block = 24; continue; }
                case 15:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    if (i0 < i5) { block = 24; continue; }
                case 16:
                    i0 = arg3;
                case 17:
                    if (i0 >= arg4) { block = 24; continue; }
                case 18:
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.BackStackRecord.class);
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) o1).mOps;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 19:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 20:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    if (o2 == null) { block = 19; continue; }
                case 21:
                    o3 = ((api.androidx.fragment.app.Fragment) o2).mFragmentManager;
                    if (o3 == null) { block = 19; continue; }
                case 22:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).createOrGetFragmentStateManager(o2);
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o3).makeActive(o2);
                    block = 19; continue;
                case 23:
                    i0 = i0 + 1;
                    block = 17; continue;
                case 24:
                    api.androidx.fragment.app.FragmentManager.executeOps(arg1, arg2, arg3, arg4);
                    i0 = arg4 + -1;
                    o0 = ((api.java.util.ArrayList) arg2).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i4 == 0) { block = 40; continue; }
                case 25:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    if (o1 == null) { block = 40; continue; }
                case 26:
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 != 0) { block = 40; continue; }
                case 27:
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o2 = ((api.java.util.ArrayList) arg1).iterator();
                case 28:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 30; continue; }
                case 29:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.BackStackRecord.class);
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).fragmentsFromRecord(o3);
                    ((api.java.util.Set) o1).addAll(o3);
                    block = 28; continue;
                case 30:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 31:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 35; continue; }
                case 32:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentManager$OnBackStackChangedListener.class);
                    o6 = ((api.java.util.Set) o1).iterator();
                case 33:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 31; continue; }
                case 34:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.Fragment.class);
                    ((api.androidx.fragment.app.FragmentManager$OnBackStackChangedListener) o3).onBackStackChangeStarted(o7, i0);
                    block = 33; continue;
                case 35:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 36:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 40; continue; }
                case 37:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentManager$OnBackStackChangedListener.class);
                    o6 = ((api.java.util.Set) o1).iterator();
                case 38:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 36; continue; }
                case 39:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.Fragment.class);
                    ((api.androidx.fragment.app.FragmentManager$OnBackStackChangedListener) o3).onBackStackChangeCommitted(o7, i0);
                    block = 38; continue;
                case 40:
                    i1 = arg3;
                case 41:
                    if (i1 >= arg4) { block = 53; continue; }
                case 42:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.BackStackRecord.class);
                    if (i0 == 0) { block = 48; continue; }
                case 43:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) o2).mOps;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i3 = i3 - i5;
                case 44:
                    if (i3 < 0) { block = 52; continue; }
                case 45:
                    o6 = ((api.androidx.fragment.app.FragmentTransaction) o2).mOps;
                    o6 = ((api.java.util.ArrayList) o6).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o6).mFragment;
                    if (o6 == null) { block = 47; continue; }
                case 46:
                    o6 = ((api.androidx.fragment.app.FragmentManager) self).createOrGetFragmentStateManager(o6);
                    ((api.androidx.fragment.app.FragmentStateManager) o6).moveToExpectedState();
                case 47:
                    i3 = i3 + -1;
                    block = 44; continue;
                case 48:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) o2).mOps;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 49:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 52; continue; }
                case 50:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFragment;
                    if (o3 == null) { block = 49; continue; }
                case 51:
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).createOrGetFragmentStateManager(o3);
                    ((api.androidx.fragment.app.FragmentStateManager) o3).moveToExpectedState();
                    block = 49; continue;
                case 52:
                    i1 = i1 + 1;
                    block = 41; continue;
                case 53:
                    i1 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    ((api.androidx.fragment.app.FragmentManager) self).moveToState(i1, i5);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).collectChangedControllers(arg1, arg3, arg4);
                    o1 = ((api.java.util.Set) o1).iterator();
                case 54:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 56; continue; }
                case 55:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.SpecialEffectsController.class);
                    ((api.androidx.fragment.app.SpecialEffectsController) o2).updateOperationDirection(i0);
                    ((api.androidx.fragment.app.SpecialEffectsController) o2).markPostponedState();
                    ((api.androidx.fragment.app.SpecialEffectsController) o2).executePendingOperations();
                    block = 54; continue;
                case 56:
                    if (arg3 >= arg4) { block = 61; continue; }
                case 57:
                    o0 = ((api.java.util.ArrayList) arg1).get(arg3);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.BackStackRecord.class);
                    o1 = ((api.java.util.ArrayList) arg2).get(arg3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 60; continue; }
                case 58:
                    i1 = ((api.androidx.fragment.app.BackStackRecord) o0).mIndex;
                    if (i1 < 0) { block = 60; continue; }
                case 59:
                    i1 = -1;
                    ((api.androidx.fragment.app.BackStackRecord) o0).mIndex = i1;
                case 60:
                    ((api.androidx.fragment.app.BackStackRecord) o0).runOnCommitRunnables();
                    arg3 = arg3 + 1;
                    block = 56; continue;
                case 61:
                    if (i4 == 0) { block = 63; continue; }
                case 62:
                    ((api.androidx.fragment.app.FragmentManager) self).reportBackStackChanged();
                case 63:
                    return;
            }
        }
    }

    /** findBackStackIndex(Ljava/lang/String;IZ)I */
    public static int findBackStackIndex(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    i1 = -1;
                    if (o0 == null) { block = 30; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 30; continue;
                case 3:
                    if (arg1 != null) { block = 8; continue; }
                case 4:
                    if (arg2 >= 0) { block = 8; continue; }
                case 5:
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    iA1 = iA1 + -1;
                    return iA1;
                case 8:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 9:
                    if (i0 < 0) { block = 17; continue; }
                case 10:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.BackStackRecord.class);
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    o3 = ((api.androidx.fragment.app.BackStackRecord) o2).getName();
                    i3 = ((api.java.lang.String) arg1).$equals(o3);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    if (arg2 < 0) { block = 16; continue; }
                case 14:
                    i2 = ((api.androidx.fragment.app.BackStackRecord) o2).mIndex;
                    if (arg2 != i2) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = i0 + -1;
                    block = 9; continue;
                case 17:
                    if (i0 >= 0) { block = 19; continue; }
                case 18:
                    return i0;
                case 19:
                    if (arg3 == 0) { block = 26; continue; }
                case 20:
                    if (i0 <= 0) { block = 29; continue; }
                case 21:
                    oA3 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    i1 = i0 + -1;
                    oA3 = ((api.java.util.ArrayList) oA3).get(i1);
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.fragment.app.BackStackRecord.class);
                    if (arg1 == null) { block = 23; continue; }
                case 22:
                    o1 = ((api.androidx.fragment.app.BackStackRecord) oA3).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 != 0) { block = 25; continue; }
                case 23:
                    if (arg2 < 0) { block = 29; continue; }
                case 24:
                    arg3 = ((api.androidx.fragment.app.BackStackRecord) oA3).mIndex;
                    if (arg2 != arg3) { block = 29; continue; }
                case 25:
                    i0 = i0 + -1;
                    block = 20; continue;
                case 26:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    iA1 = iA1 + -1;
                    if (i0 != iA1) { block = 28; continue; }
                case 27:
                    return i1;
                case 28:
                    i0 = i0 + 1;
                case 29:
                    return i0;
                case 30:
                    return i1;
            }
        }
    }

    /** findFragment(Landroid/view/View;)Landroidx/fragment/app/Fragment; */
    public static Object findFragment(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.FragmentManager.findViewFragment(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " does not have a Fragment set";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** findFragmentManager(Landroid/view/View;)Landroidx/fragment/app/FragmentManager; */
    public static Object findFragmentManager(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.FragmentManager.findViewFragment(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment) o0).getChildFragmentManager();
                    block = 12; continue;
                case 3:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The Fragment ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " that owns View ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = " has already been destroyed. Nested fragments should always use the child FragmentManager.";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 4:
                    o0 = ((api.android.view.View) arg1).getContext();
                case 5:
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    i1 = (o0 instanceof api.androidx.fragment.app.FragmentActivity ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentActivity.class);
                    block = 10; continue;
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 5; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    arg1 = ((api.androidx.fragment.app.FragmentActivity) o0).getSupportFragmentManager();
                case 12:
                    return arg1;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not within a subclass of FragmentActivity.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** findViewFragment(Landroid/view/View;)Landroidx/fragment/app/Fragment; */
    public static Object findViewFragment(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o1 = api.androidx.fragment.app.FragmentManager.getViewFragment(arg1);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i1 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 0; continue;
                case 5:
                    arg1 = o0;
                    block = 0; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** forcePostponedTransactions()V */
    public static void forcePostponedTransactions(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).collectAllSpecialEffectsController();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController.class);
                    ((api.androidx.fragment.app.SpecialEffectsController) o1).forcePostponedExecutePendingOperations();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** fragmentsFromRecord(Landroidx/fragment/app/BackStackRecord;)Ljava/util/Set; */
    public static Object fragmentsFromRecord(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mOps;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mOps;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o2 = ((api.androidx.fragment.app.FragmentTransaction$Op) o2).mFragment;
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mAddToBackStack;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.Set) o0).add(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** generateOpsForPendingActions(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z */
    public static int generateOpsForPendingActions(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        i1 = ((api.java.util.ArrayList) o1).isEmpty();
                        i2 = 0;
                        o2 = null;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return i2;
                case 4:
                    arg1 = caughtError;
                    block = 12; continue;
                case 5:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        i1 = ((api.java.util.ArrayList) o1).size();
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (i2 >= i1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        o4 = ((api.java.util.ArrayList) o4).get(i2);
                        o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentManager$OpGenerator.class);
                        i4 = ((api.androidx.fragment.app.FragmentManager$OpGenerator) o4).generateOps(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    i3 = i3 | i4;
                    i2 = i2 + 1;
                    block = 6; continue;
                case 9:
                    arg1 = caughtError;
                    block = 11; continue;
                case 10:
                    try {
                        arg1 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        ((api.java.util.ArrayList) arg1).clear();
                        arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                        arg1 = ((api.androidx.fragment.app.FragmentHostCallback) arg1).getHandler();
                        arg2 = ((api.androidx.fragment.app.FragmentManager) self).mExecCommit;
                        ((api.android.os.Handler) arg1).removeCallbacks(arg2);
                        bridge.Runtime.unlock(o0);
                        return i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        arg2 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        ((api.java.util.ArrayList) arg2).clear();
                        arg2 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                        arg2 = ((api.androidx.fragment.app.FragmentHostCallback) arg2).getHandler();
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mExecCommit;
                        ((api.android.os.Handler) arg2).removeCallbacks(o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getChildNonConfig(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentManagerViewModel; */
    public static Object getChildNonConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        arg1 = ((api.androidx.fragment.app.FragmentManagerViewModel) o0).getChildNonConfig(arg1);
        return arg1;
    }

    /** getFragmentContainer(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup; */
    public static Object getFragmentContainer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mContainer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mContainerId;
                    i1 = 0;
                    o1 = null;
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mContainer;
                    i0 = ((api.androidx.fragment.app.FragmentContainer) o0).onHasView();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mContainer;
                    iA1 = ((api.androidx.fragment.app.Fragment) arg1).mContainerId;
                    arg1 = ((api.androidx.fragment.app.FragmentContainer) o0).onFindViewById(iA1);
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** getViewFragment(Landroid/view/View;)Landroidx/fragment/app/Fragment; */
    public static Object getViewFragment(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.fragment.R$id.fragment_container_view_tag;
                    arg1 = ((api.android.view.View) arg1).getTag(i0);
                    i0 = (arg1 instanceof api.androidx.fragment.app.Fragment ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.Fragment.class);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isLoggingEnabled(I)Z */
    public static int isLoggingEnabled(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.fragment.app.FragmentManager.DEBUG;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "FragmentManager";
                    arg1 = api.android.util.Log.isLoggable(o0, arg1);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** isMenuAvailable(Landroidx/fragment/app/Fragment;)Z */
    public static int isMenuAvailable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mHasMenu;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mMenuVisible;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mChildFragmentManager;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) arg1).checkForMenus();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** isParentAdded()Z */
    public static int isParentAdded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) o0).isAdded();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isParentAdded();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** lambda$attachController$4()Landroid/os/Bundle; */
    public static Object lambda$attachController$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).saveAllStateInternal();
        return o0;
    }

    /** lambda$new$0(Landroid/content/res/Configuration;)V */
    public static void lambda$new$0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isParentAdded();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchConfigurationChanged(arg1, i0);
                case 2:
                    return;
            }
        }
    }

    /** lambda$new$1(Ljava/lang/Integer;)V */
    public static void lambda$new$1(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isParentAdded();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    i0 = 80;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchLowMemory(iA1);
                case 3:
                    return;
            }
        }
    }

    /** lambda$new$2(Landroidx/core/app/MultiWindowModeChangedInfo;)V */
    public static void lambda$new$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isParentAdded();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.core.app.MultiWindowModeChangedInfo) arg1).isInMultiWindowMode();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchMultiWindowModeChanged(iA1, i0);
                case 2:
                    return;
            }
        }
    }

    /** lambda$new$3(Landroidx/core/app/PictureInPictureModeChangedInfo;)V */
    public static void lambda$new$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isParentAdded();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.core.app.PictureInPictureModeChangedInfo) arg1).isInPictureInPictureMode();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchPictureInPictureModeChanged(iA1, i0);
                case 2:
                    return;
            }
        }
    }

    /** popBackStackImmediate(Ljava/lang/String;II)Z */
    public static int popBackStackImmediate(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).execPendingActions(i0);
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).ensureExecReady(i0);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav;
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    if (arg2 >= 0) { block = 5; continue; }
                case 2:
                    if (arg1 != null) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getChildFragmentManager();
                    i1 = ((api.androidx.fragment.app.FragmentManager) o1).popBackStackImmediate();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                    o4 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
                    o2 = self;
                    o5 = arg1;
                    i6 = arg2;
                    i7 = arg3;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o2).popBackStackState(o3, o4, o5, i6, i7);
                    if (iA1 == 0) { block = 10; continue; }
                case 6:
                    ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = i0;
                case 7:
                    try {
                        oA2 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                        oA3 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
                        ((api.androidx.fragment.app.FragmentManager) self).removeRedundantOperationsAndExecute(oA2, oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.androidx.fragment.app.FragmentManager) self).cleanupExec();
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    ((api.androidx.fragment.app.FragmentManager) self).cleanupExec();
                    throw (Throwable) arg1;
                case 10:
                    ((api.androidx.fragment.app.FragmentManager) self).updateOnBackPressedCallbackEnabled();
                    ((api.androidx.fragment.app.FragmentManager) self).doPendingDeferredStart();
                    oA2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) oA2).burpActive();
                    return iA1;
            }
        }
    }

    /** removeRedundantOperationsAndExecute(Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void removeRedundantOperationsAndExecute(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = ((api.java.util.ArrayList) arg2).size();
                    if (i0 != i1) { block = 18; continue; }
                case 3:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 15; continue; }
                case 5:
                    o3 = ((api.java.util.ArrayList) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.BackStackRecord.class);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction) o3).mReorderingAllowed;
                    if (i3 != 0) { block = 14; continue; }
                case 6:
                    if (i2 == i1) { block = 8; continue; }
                case 7:
                    ((api.androidx.fragment.app.FragmentManager) self).executeOpsTogether(arg1, arg2, i2, i1);
                case 8:
                    i2 = i1 + 1;
                    o3 = ((api.java.util.ArrayList) arg2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 13; continue; }
                case 9:
                    if (i2 >= i0) { block = 13; continue; }
                case 10:
                    o3 = ((api.java.util.ArrayList) arg2).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 13; continue; }
                case 11:
                    o3 = ((api.java.util.ArrayList) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.BackStackRecord.class);
                    i3 = ((api.androidx.fragment.app.FragmentTransaction) o3).mReorderingAllowed;
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 13:
                    ((api.androidx.fragment.app.FragmentManager) self).executeOpsTogether(arg1, arg2, i1, i2);
                    i1 = i2 + -1;
                case 14:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 15:
                    if (i2 == i0) { block = 17; continue; }
                case 16:
                    ((api.androidx.fragment.app.FragmentManager) self).executeOpsTogether(arg1, arg2, i2, i0);
                case 17:
                    return;
                case 18:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Internal error with the back stack records";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** reportBackStackChanged()V */
    public static void reportBackStackChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentManager$OnBackStackChangedListener.class);
                    ((api.androidx.fragment.app.FragmentManager$OnBackStackChangedListener) o1).onBackStackChanged();
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** reverseTransit(I)I */
    public static int reverseTransit(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8194;
                    i1 = 4097;
                    if (arg1 == i1) { block = 8; continue; }
                case 1:
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 4100;
                    i1 = 8197;
                    if (arg1 == i1) { block = 8; continue; }
                case 3:
                    i2 = 4099;
                    if (arg1 == i2) { block = 7; continue; }
                case 4:
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 8; continue;
                case 6:
                    i0 = i1;
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** setVisibleRemovingFragment(Landroidx/fragment/app/Fragment;)V */
    public static void setVisibleRemovingFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).getFragmentContainer(arg1);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).getEnterAnim();
                    i2 = ((api.androidx.fragment.app.Fragment) arg1).getExitAnim();
                    i1 = i1 + i2;
                    i2 = ((api.androidx.fragment.app.Fragment) arg1).getPopEnterAnim();
                    i1 = i1 + i2;
                    i2 = ((api.androidx.fragment.app.Fragment) arg1).getPopExitAnim();
                    i1 = i1 + i2;
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    i1 = api.androidx.fragment.R$id.visible_removing_fragment_view_tag;
                    o1 = ((api.android.view.View) o0).getTag(i1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i1 = api.androidx.fragment.R$id.visible_removing_fragment_view_tag;
                    ((api.android.view.View) o0).setTag(i1, arg1);
                case 4:
                    i1 = api.androidx.fragment.R$id.visible_removing_fragment_view_tag;
                    o0 = ((api.android.view.View) o0).getTag(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    iA1 = ((api.androidx.fragment.app.Fragment) arg1).getPopDirection();
                    ((api.androidx.fragment.app.Fragment) o0).setPopDirection(iA1);
                case 5:
                    return;
            }
        }
    }

    /** startPendingDeferredFragments()V */
    public static void startPendingDeferredFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragmentStateManagers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    ((api.androidx.fragment.app.FragmentManager) self).performPendingDeferredStart(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** throwException(Ljava/lang/RuntimeException;)V */
    public static void throwException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg1).getMessage();
                    o1 = "FragmentManager";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    o0 = "Activity state:";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    o0 = api.androidx.fragment.app.LogWriter.$allocate();
                    ((api.androidx.fragment.app.LogWriter) o0).$init(o1);
                    o2 = api.java.io.PrintWriter.$allocate();
                    ((api.java.io.PrintWriter) o2).$init(o0);
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o3 = "Failed dumping state";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = "  ";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o4 = new api.java.lang.String[i4];
                        ((api.androidx.fragment.app.FragmentHostCallback) o0).onDump(o6, o5, o2, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = caughtError;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o3, o0);
                    block = 7; continue;
                case 4:
                    try {
                        o0 = new api.java.lang.String[i4];
                        ((api.androidx.fragment.app.FragmentManager) self).dump(o6, o5, o2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o3, o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateOnBackPressedCallbackEnabled()V */
    public static void updateOnBackPressedCallbackEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        i1 = ((api.java.util.ArrayList) o1).isEmpty();
                        i2 = 1;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedCallback;
                        ((api.androidx.activity.OnBackPressedCallback) o1).setIsEnabled(i2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedCallback;
                    i1 = ((api.androidx.fragment.app.FragmentManager) self).getBackStackEntryCount();
                    if (i1 <= 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    i1 = ((api.androidx.fragment.app.FragmentManager) self).isPrimaryNavigation(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    ((api.androidx.activity.OnBackPressedCallback) o0).setIsEnabled(i2);
                    return;
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) o1;
            }
        }
    }

    /** addBackStackState(Landroidx/fragment/app/BackStackRecord;)V */
    public static void addBackStackState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentManager) self).mBackStack = o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** addFragment(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentStateManager; */
    public static Object addFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mPreviousWho;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.fragment.app.strictmode.FragmentStrictMode.onFragmentReuse(arg1, o0);
                case 2:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "add: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).createOrGetFragmentStateManager(arg1);
                    ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager = self;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o1).makeActive(o0);
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).mDetached;
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o1).addFragment(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).mRemoving = i1;
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).mView;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.fragment.app.Fragment) arg1).mHiddenChanged = i1;
                case 7:
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).isMenuAvailable(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate = iA1;
                case 9:
                    return o0;
            }
        }
    }

    /** addFragmentOnAttachListener(Landroidx/fragment/app/FragmentOnAttachListener;)V */
    public static void addFragmentOnAttachListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mOnAttachListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** addOnBackStackChangedListener(Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;)V */
    public static void addOnBackStackChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners = o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** addRetainedFragment(Landroidx/fragment/app/Fragment;)V */
    public static void addRetainedFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o0).addRetainedFragment(arg1);
        return;
    }

    /** allocBackStackIndex()I */
    public static int allocBackStackIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackIndex;
        i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).getAndIncrement();
        return i0;
    }

    /** attachController(Landroidx/fragment/app/FragmentHostCallback;Landroidx/fragment/app/FragmentContainer;Landroidx/fragment/app/Fragment;)V */
    public static void attachController(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o0 != null) { block = 37; continue; }
                case 1:
                    ((api.androidx.fragment.app.FragmentManager) self).mHost = arg1;
                    ((api.androidx.fragment.app.FragmentManager) self).mContainer = arg2;
                    ((api.androidx.fragment.app.FragmentManager) self).mParent = arg3;
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    arg2 = api.androidx.fragment.app.FragmentManager$7.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$7) arg2).$init(self, arg3);
                    ((api.androidx.fragment.app.FragmentManager) self).addFragmentOnAttachListener(arg2);
                    block = 5; continue;
                case 3:
                    iA2 = (arg1 instanceof api.androidx.fragment.app.FragmentOnAttachListener ? 1 : 0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.fragment.app.FragmentOnAttachListener.class);
                    ((api.androidx.fragment.app.FragmentManager) self).addFragmentOnAttachListener(arg2);
                case 5:
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.fragment.app.FragmentManager) self).updateOnBackPressedCallbackEnabled();
                case 7:
                    iA2 = (arg1 instanceof api.androidx.activity.OnBackPressedDispatcherOwner ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.activity.OnBackPressedDispatcherOwner.class);
                    o0 = ((api.androidx.activity.OnBackPressedDispatcherOwner) arg2).getOnBackPressedDispatcher();
                    ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedDispatcher = o0;
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    arg2 = arg3;
                case 10:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedCallback;
                    ((api.androidx.activity.OnBackPressedDispatcher) o0).addCallback(arg2, o1);
                case 11:
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg3).mFragmentManager;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).getChildNonConfig(arg3);
                    ((api.androidx.fragment.app.FragmentManager) self).mNonConfig = arg1;
                    block = 16; continue;
                case 13:
                    iA2 = (arg1 instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ViewModelStoreOwner.class);
                    arg1 = ((api.androidx.lifecycle.ViewModelStoreOwner) arg1).getViewModelStore();
                    arg1 = api.androidx.fragment.app.FragmentManagerViewModel.getInstance(arg1);
                    ((api.androidx.fragment.app.FragmentManager) self).mNonConfig = arg1;
                    block = 16; continue;
                case 15:
                    arg1 = api.androidx.fragment.app.FragmentManagerViewModel.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).$init(iA2);
                    ((api.androidx.fragment.app.FragmentManager) self).mNonConfig = arg1;
                case 16:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    iA2 = ((api.androidx.fragment.app.FragmentManager) self).isStateSaved();
                    ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).setIsStateSaved(iA2);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentStore) arg1).setNonConfig(arg2);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.savedstate.SavedStateRegistryOwner ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 17:
                    if (arg3 != null) { block = 20; continue; }
                case 18:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.savedstate.SavedStateRegistryOwner.class);
                    arg1 = ((api.androidx.savedstate.SavedStateRegistryOwner) arg1).getSavedStateRegistry();
                    arg2 = api.androidx.fragment.app.s.$allocate();
                    ((api.androidx.fragment.app.s) arg2).$init(self);
                    o0 = "android:support:fragments";
                    ((api.androidx.savedstate.SavedStateRegistry) arg1).registerSavedStateProvider(o0, arg2);
                    arg1 = ((api.androidx.savedstate.SavedStateRegistry) arg1).consumeRestoredStateForKey(o0);
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    ((api.androidx.fragment.app.FragmentManager) self).restoreSaveStateInternal(arg1);
                case 20:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.activity.result.ActivityResultRegistryOwner ? 1 : 0);
                    if (iA2 == 0) { block = 25; continue; }
                case 21:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.activity.result.ActivityResultRegistryOwner.class);
                    arg1 = ((api.androidx.activity.result.ActivityResultRegistryOwner) arg1).getActivityResultRegistry();
                    if (arg3 == null) { block = 23; continue; }
                case 22:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = ((api.androidx.fragment.app.Fragment) arg3).mWho;
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ":";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 24; continue;
                case 23:
                    arg2 = "";
                case 24:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "FragmentManager:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = "StartActivityForResult";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult.$allocate();
                    ((api.androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult) o1).$init();
                    o2 = api.androidx.fragment.app.FragmentManager$8.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$8) o2).$init(self);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) arg1).register(o0, o1, o2);
                    ((api.androidx.fragment.app.FragmentManager) self).mStartActivityForResult = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = "StartIntentSenderForResult";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.androidx.fragment.app.FragmentManager$FragmentIntentSenderContract.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$FragmentIntentSenderContract) o1).$init();
                    o2 = api.androidx.fragment.app.FragmentManager$9.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$9) o2).$init(self);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) arg1).register(o0, o1, o2);
                    ((api.androidx.fragment.app.FragmentManager) self).mStartIntentSenderForResult = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "RequestPermissions";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions.$allocate();
                    ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions) o0).$init();
                    o1 = api.androidx.fragment.app.FragmentManager$10.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$10) o1).$init(self);
                    arg1 = ((api.androidx.activity.result.ActivityResultRegistry) arg1).register(arg2, o0, o1);
                    ((api.androidx.fragment.app.FragmentManager) self).mRequestPermissions = arg1;
                case 25:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.core.content.OnConfigurationChangedProvider ? 1 : 0);
                    if (iA2 == 0) { block = 27; continue; }
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.content.OnConfigurationChangedProvider.class);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mOnConfigurationChangedListener;
                    ((api.androidx.core.content.OnConfigurationChangedProvider) arg1).addOnConfigurationChangedListener(arg2);
                case 27:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.core.content.OnTrimMemoryProvider ? 1 : 0);
                    if (iA2 == 0) { block = 29; continue; }
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.content.OnTrimMemoryProvider.class);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mOnTrimMemoryListener;
                    ((api.androidx.core.content.OnTrimMemoryProvider) arg1).addOnTrimMemoryListener(arg2);
                case 29:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.core.app.OnMultiWindowModeChangedProvider ? 1 : 0);
                    if (iA2 == 0) { block = 31; continue; }
                case 30:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.OnMultiWindowModeChangedProvider.class);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mOnMultiWindowModeChangedListener;
                    ((api.androidx.core.app.OnMultiWindowModeChangedProvider) arg1).addOnMultiWindowModeChangedListener(arg2);
                case 31:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.core.app.OnPictureInPictureModeChangedProvider ? 1 : 0);
                    if (iA2 == 0) { block = 33; continue; }
                case 32:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.app.OnPictureInPictureModeChangedProvider.class);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mOnPictureInPictureModeChangedListener;
                    ((api.androidx.core.app.OnPictureInPictureModeChangedProvider) arg1).addOnPictureInPictureModeChangedListener(arg2);
                case 33:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    iA2 = (arg1 instanceof api.androidx.core.view.MenuHost ? 1 : 0);
                    if (iA2 == 0) { block = 36; continue; }
                case 34:
                    if (arg3 != null) { block = 36; continue; }
                case 35:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.MenuHost.class);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mMenuProvider;
                    ((api.androidx.core.view.MenuHost) arg1).addMenuProvider(arg2);
                case 36:
                    return;
                case 37:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Already attached";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** attachFragment(Landroidx/fragment/app/Fragment;)V */
    public static void attachFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o2 = "FragmentManager";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "attach: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o2, o1);
                case 2:
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).mDetached;
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).mDetached = i1;
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).mAdded;
                    if (i1 != 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o1).addFragment(arg1);
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "add from attach: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o2, o0);
                case 6:
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).isMenuAvailable(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate = iA1;
                case 8:
                    return;
            }
        }
    }

    /** beginTransaction()Landroidx/fragment/app/FragmentTransaction; */
    public static Object beginTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.BackStackRecord.$allocate();
        ((api.androidx.fragment.app.BackStackRecord) o0).$init(self);
        return o0;
    }

    /** checkForMenus()Z */
    public static int checkForMenus(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.FragmentManager) self).isMenuAvailable(o3);
                case 4:
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** clearBackStack(Ljava/lang/String;)V */
    public static void clearBackStack(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.fragment.app.FragmentManager$ClearBackStackState.$allocate();
        ((api.androidx.fragment.app.FragmentManager$ClearBackStackState) o0).$init(self, arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.FragmentManager) self).enqueueAction(o0, iA1);
        return;
    }

    /** clearBackStackState(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z */
    public static int clearBackStackState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).restoreBackStackState(arg1, arg2, arg3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i4 = -1;
                    i5 = 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) o0).popBackStackState(o1, o2, o3, i4, i5);
                    return iA1;
            }
        }
    }

    /** clearFragmentResult(Ljava/lang/String;)V */
    public static void clearFragmentResult(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mResults;
                    ((api.java.util.Map) o0).remove(arg1);
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Clearing fragment result with key ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.v(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** clearFragmentResultListener(Ljava/lang/String;)V */
    public static void clearFragmentResultListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mResultListeners;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener) o0).removeObserver();
                case 2:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Clearing FragmentResultListener for key ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.v(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** createOrGetFragmentStateManager(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentStateManager; */
    public static Object createOrGetFragmentStateManager(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragmentStateManager(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.androidx.fragment.app.FragmentStateManager.$allocate();
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStateManager) o0).$init(o1, o2, arg1);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    arg1 = ((api.androidx.fragment.app.FragmentHostCallback) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getClassLoader();
                    ((api.androidx.fragment.app.FragmentStateManager) o0).restoreState(arg1);
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    ((api.androidx.fragment.app.FragmentStateManager) o0).setFragmentManagerState(iA1);
                    return o0;
            }
        }
    }

    /** detachFragment(Landroidx/fragment/app/Fragment;)V */
    public static void detachFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o2 = "FragmentManager";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "detach: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o2, o1);
                case 2:
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).mDetached;
                    if (i1 != 0) { block = 9; continue; }
                case 3:
                    i1 = 1;
                    ((api.androidx.fragment.app.Fragment) arg1).mDetached = i1;
                    i3 = ((api.androidx.fragment.app.Fragment) arg1).mAdded;
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "remove from detach: ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o2, o0);
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o0).removeFragment(arg1);
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isMenuAvailable(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate = i1;
                case 8:
                    ((api.androidx.fragment.app.FragmentManager) self).setVisibleRemovingFragment(arg1);
                case 9:
                    return;
            }
        }
    }

    /** dispatchActivityCreated()V */
    public static void dispatchActivityCreated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i0;
        ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
        o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
        i0 = 4;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchAttach()V */
    public static void dispatchAttach(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i0;
        ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
        o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchConfigurationChanged(Landroid/content/res/Configuration;Z)V */
    public static void dispatchConfigurationChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.core.content.OnConfigurationChangedProvider ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.androidx.fragment.app.Fragment) o1).performConfigurationChanged(arg1);
                    if (arg2 == 0) { block = 4; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentManager) o1).dispatchConfigurationChanged(arg1, i2);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** dispatchContextItemSelected(Landroid/view/MenuItem;)Z */
    public static int dispatchContextItemSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    i3 = ((api.androidx.fragment.app.Fragment) o3).performContextItemSelected(arg1);
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    return i2;
                case 7:
                    return i1;
            }
        }
    }

    /** dispatchCreate()V */
    public static void dispatchCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i0;
        ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
        o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
        i0 = 1;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)Z */
    public static int dispatchCreateOptionsMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                    i3 = 0;
                    o3 = null;
                    i4 = i1;
                case 3:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.Fragment.class);
                    if (o5 == null) { block = 3; continue; }
                case 5:
                    i6 = ((api.androidx.fragment.app.FragmentManager) self).isParentMenuVisible(o5);
                    if (i6 == 0) { block = 3; continue; }
                case 6:
                    i6 = ((api.androidx.fragment.app.Fragment) o5).performCreateOptionsMenu(arg1, arg2);
                    if (i6 == 0) { block = 3; continue; }
                case 7:
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                case 9:
                    ((api.java.util.ArrayList) o3).add(o5);
                    i4 = i2;
                    block = 3; continue;
                case 10:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mCreatedMenus;
                    if (arg1 == null) { block = 16; continue; }
                case 11:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mCreatedMenus;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    if (i1 >= iA1) { block = 16; continue; }
                case 12:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mCreatedMenus;
                    arg1 = ((api.java.util.ArrayList) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.Fragment.class);
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    iA2 = ((api.java.util.ArrayList) o3).contains(arg1);
                    if (iA2 != 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.fragment.app.Fragment) arg1).onDestroyOptionsMenu();
                case 15:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 16:
                    ((api.androidx.fragment.app.FragmentManager) self).mCreatedMenus = o3;
                    return i4;
            }
        }
    }

    /** dispatchDestroy()V */
    public static void dispatchDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mDestroyed = i0;
                    ((api.androidx.fragment.app.FragmentManager) self).execPendingActions(i0);
                    ((api.androidx.fragment.app.FragmentManager) self).endAnimatingAwayFragments();
                    ((api.androidx.fragment.app.FragmentManager) self).clearBackStackStateViewModels();
                    i0 = -1;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = (o0 instanceof api.androidx.core.content.OnTrimMemoryProvider ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.OnTrimMemoryProvider.class);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnTrimMemoryListener;
                    ((api.androidx.core.content.OnTrimMemoryProvider) o0).removeOnTrimMemoryListener(o1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = (o0 instanceof api.androidx.core.content.OnConfigurationChangedProvider ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.OnConfigurationChangedProvider.class);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnConfigurationChangedListener;
                    ((api.androidx.core.content.OnConfigurationChangedProvider) o0).removeOnConfigurationChangedListener(o1);
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = (o0 instanceof api.androidx.core.app.OnMultiWindowModeChangedProvider ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.OnMultiWindowModeChangedProvider.class);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnMultiWindowModeChangedListener;
                    ((api.androidx.core.app.OnMultiWindowModeChangedProvider) o0).removeOnMultiWindowModeChangedListener(o1);
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = (o0 instanceof api.androidx.core.app.OnPictureInPictureModeChangedProvider ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.OnPictureInPictureModeChangedProvider.class);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnPictureInPictureModeChangedListener;
                    ((api.androidx.core.app.OnPictureInPictureModeChangedProvider) o0).removeOnPictureInPictureModeChangedListener(o1);
                case 8:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = (o0 instanceof api.androidx.core.view.MenuHost ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.MenuHost.class);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mMenuProvider;
                    ((api.androidx.core.view.MenuHost) o0).removeMenuProvider(o1);
                case 11:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).mHost = o0;
                    ((api.androidx.fragment.app.FragmentManager) self).mContainer = o0;
                    ((api.androidx.fragment.app.FragmentManager) self).mParent = o0;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedDispatcher;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedCallback;
                    ((api.androidx.activity.OnBackPressedCallback) o1).remove();
                    ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedDispatcher = o0;
                case 13:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mStartActivityForResult;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.androidx.activity.result.ActivityResultLauncher) o0).unregister();
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mStartIntentSenderForResult;
                    ((api.androidx.activity.result.ActivityResultLauncher) o0).unregister();
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mRequestPermissions;
                    ((api.androidx.activity.result.ActivityResultLauncher) o0).unregister();
                case 15:
                    return;
            }
        }
    }

    /** dispatchDestroyView()V */
    public static void dispatchDestroyView(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchLowMemory(Z)V */
    public static void dispatchLowMemory(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.core.content.OnTrimMemoryProvider ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.androidx.fragment.app.Fragment) o1).performLowMemory();
                    if (arg1 == 0) { block = 4; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentManager) o1).dispatchLowMemory(i2);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** dispatchMultiWindowModeChanged(ZZ)V */
    public static void dispatchMultiWindowModeChanged(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.core.app.OnMultiWindowModeChangedProvider ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.androidx.fragment.app.Fragment) o1).performMultiWindowModeChanged(arg1);
                    if (arg2 == 0) { block = 4; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentManager) o1).dispatchMultiWindowModeChanged(arg1, i2);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** dispatchOnAttachFragment(Landroidx/fragment/app/Fragment;)V */
    public static void dispatchOnAttachFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mOnAttachListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentOnAttachListener.class);
                    ((api.androidx.fragment.app.FragmentOnAttachListener) o1).onAttachFragment(self, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** dispatchOnHiddenChanged()V */
    public static void dispatchOnHiddenChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.Fragment) o1).isHidden();
                    ((api.androidx.fragment.app.Fragment) o1).onHiddenChanged(i2);
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o1).dispatchOnHiddenChanged();
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** dispatchOptionsItemSelected(Landroid/view/MenuItem;)Z */
    public static int dispatchOptionsItemSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    i3 = ((api.androidx.fragment.app.Fragment) o3).performOptionsItemSelected(arg1);
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    return i2;
                case 7:
                    return i1;
            }
        }
    }

    /** dispatchOptionsMenuClosed(Landroid/view/Menu;)V */
    public static void dispatchOptionsMenuClosed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    i1 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 3; continue; }
                case 5:
                    ((api.androidx.fragment.app.Fragment) o1).performOptionsMenuClosed(arg1);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** dispatchPause()V */
    public static void dispatchPause(Object self) throws Throwable {
        int i0 = 0;
        i0 = 5;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchPictureInPictureModeChanged(ZZ)V */
    public static void dispatchPictureInPictureModeChanged(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.core.app.OnPictureInPictureModeChangedProvider ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.androidx.fragment.app.Fragment) o1).performPictureInPictureModeChanged(arg1);
                    if (arg2 == 0) { block = 4; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mChildFragmentManager;
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentManager) o1).dispatchPictureInPictureModeChanged(arg1, i2);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** dispatchPrepareOptionsMenu(Landroid/view/Menu;)Z */
    public static int dispatchPrepareOptionsMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    i4 = ((api.androidx.fragment.app.FragmentManager) self).isParentMenuVisible(o3);
                    if (i4 == 0) { block = 3; continue; }
                case 6:
                    i3 = ((api.androidx.fragment.app.Fragment) o3).performPrepareOptionsMenu(arg1);
                    if (i3 == 0) { block = 3; continue; }
                case 7:
                    i1 = i2;
                    block = 3; continue;
                case 8:
                    return i1;
            }
        }
    }

    /** dispatchPrimaryNavigationFragmentChanged()V */
    public static void dispatchPrimaryNavigationFragmentChanged(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).updateOnBackPressedCallbackEnabled();
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchParentPrimaryNavigationFragmentChanged(o0);
        return;
    }

    /** dispatchResume()V */
    public static void dispatchResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i0;
        ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
        o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
        i0 = 7;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchStart()V */
    public static void dispatchStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i0;
        ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
        o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
        i0 = 5;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchStop()V */
    public static void dispatchStop(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
        o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
        i0 = 4;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dispatchViewCreated()V */
    public static void dispatchViewCreated(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.androidx.fragment.app.FragmentManager) self).dispatchStateChange(i0);
        return;
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "    ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o1).dump(arg1, arg2, arg3, arg4);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mCreatedMenus;
                    iA4 = 0;
                    arg4 = null;
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    iA2 = ((api.java.util.ArrayList) arg2).size();
                    if (iA2 <= 0) { block = 5; continue; }
                case 2:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o1 = "Fragments Created Menus:";
                    ((api.java.io.PrintWriter) arg3).println(o1);
                    i1 = iA4;
                case 3:
                    if (i1 >= iA2) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mCreatedMenus;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o3 = "  #";
                    ((api.java.io.PrintWriter) arg3).print(o3);
                    ((api.java.io.PrintWriter) arg3).print(i1);
                    o3 = ": ";
                    ((api.java.io.PrintWriter) arg3).print(o3);
                    o2 = ((api.androidx.fragment.app.Fragment) o2).$toString();
                    ((api.java.io.PrintWriter) arg3).println(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    if (arg2 == null) { block = 10; continue; }
                case 6:
                    iA2 = ((api.java.util.ArrayList) arg2).size();
                    if (iA2 <= 0) { block = 10; continue; }
                case 7:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o1 = "Back Stack:";
                    ((api.java.io.PrintWriter) arg3).println(o1);
                    i1 = iA4;
                case 8:
                    if (i1 >= iA2) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.BackStackRecord.class);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o3 = "  #";
                    ((api.java.io.PrintWriter) arg3).print(o3);
                    ((api.java.io.PrintWriter) arg3).print(i1);
                    o3 = ": ";
                    ((api.java.io.PrintWriter) arg3).print(o3);
                    o3 = ((api.androidx.fragment.app.BackStackRecord) o2).$toString();
                    ((api.java.io.PrintWriter) arg3).println(o3);
                    ((api.androidx.fragment.app.BackStackRecord) o2).dump(o0, arg3);
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Back Stack Index: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackIndex;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.io.PrintWriter) arg3).println(arg2);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                    bridge.Runtime.lock(arg2);
                case 11:
                    try {
                        o0 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        i0 = ((api.java.util.ArrayList) o0).size();
                        if (i0 <= 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.PrintWriter) arg3).print(arg1);
                        o1 = "Pending Actions:";
                        ((api.java.io.PrintWriter) arg3).println(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        if (iA4 >= i0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        o1 = ((api.java.util.ArrayList) o1).get(iA4);
                        o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentManager$OpGenerator.class);
                        ((api.java.io.PrintWriter) arg3).print(arg1);
                        o2 = "  #";
                        ((api.java.io.PrintWriter) arg3).print(o2);
                        ((api.java.io.PrintWriter) arg3).print(iA4);
                        o2 = ": ";
                        ((api.java.io.PrintWriter) arg3).print(o2);
                        ((api.java.io.PrintWriter) arg3).println$2(o1);
                        iA4 = iA4 + 1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "FragmentManager misc state:";
                    ((api.java.io.PrintWriter) arg3).println(arg2);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "  mHost=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    ((api.java.io.PrintWriter) arg3).println$2(arg2);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "  mContainer=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mContainer;
                    ((api.java.io.PrintWriter) arg3).println$2(arg2);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    if (arg2 == null) { block = 19; continue; }
                case 18:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "  mParent=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    ((api.java.io.PrintWriter) arg3).println$2(arg2);
                case 19:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "  mCurState=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    iA2 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    ((api.java.io.PrintWriter) arg3).print(iA2);
                    arg2 = " mStateSaved=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    iA2 = ((api.androidx.fragment.app.FragmentManager) self).mStateSaved;
                    ((api.java.io.PrintWriter) arg3).print$2(iA2);
                    arg2 = " mStopped=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    iA2 = ((api.androidx.fragment.app.FragmentManager) self).mStopped;
                    ((api.java.io.PrintWriter) arg3).print$2(iA2);
                    arg2 = " mDestroyed=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    iA2 = ((api.androidx.fragment.app.FragmentManager) self).mDestroyed;
                    ((api.java.io.PrintWriter) arg3).println(iA2);
                    iA2 = ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate;
                    if (iA2 == 0) { block = 21; continue; }
                case 20:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg1 = "  mNeedMenuInvalidate=";
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate;
                    ((api.java.io.PrintWriter) arg3).println(iA1);
                case 21:
                    return;
                case 22:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    throw (Throwable) arg1;
            }
        }
    }

    /** enqueueAction(Landroidx/fragment/app/FragmentManager$OpGenerator;Z)V */
    public static void enqueueAction(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).mDestroyed;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "FragmentManager has been destroyed";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "FragmentManager has not been attached to a host.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.androidx.fragment.app.FragmentManager) self).checkStateLoss();
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                    bridge.Runtime.lock(o0);
                case 7:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                        if (o1 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        if (arg2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        oA2 = "Activity has been destroyed";
                        ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        oA2 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        ((api.java.util.ArrayList) oA2).add(arg1);
                        ((api.androidx.fragment.app.FragmentManager) self).scheduleCommit();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    throw (Throwable) arg1;
            }
        }
    }

    /** execPendingActions(Z)Z */
    public static int execPendingActions(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentManager) self).ensureExecReady(arg1);
                    arg1 = 0;
                    oA1 = null;
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).generateOpsForPendingActions(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = arg1;
                case 3:
                    try {
                        o0 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
                        ((api.androidx.fragment.app.FragmentManager) self).removeRedundantOperationsAndExecute(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.androidx.fragment.app.FragmentManager) self).cleanupExec();
                    block = 1; continue;
                case 5:
                    oA1 = caughtError;
                    ((api.androidx.fragment.app.FragmentManager) self).cleanupExec();
                    throw (Throwable) oA1;
                case 6:
                    ((api.androidx.fragment.app.FragmentManager) self).updateOnBackPressedCallbackEnabled();
                    ((api.androidx.fragment.app.FragmentManager) self).doPendingDeferredStart();
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o0).burpActive();
                    return arg1;
            }
        }
    }

    /** execSingleAction(Landroidx/fragment/app/FragmentManager$OpGenerator;Z)V */
    public static void execSingleAction(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mDestroyed;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.fragment.app.FragmentManager) self).ensureExecReady(arg2);
                    oA2 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
                    iA1 = ((api.androidx.fragment.app.FragmentManager$OpGenerator) arg1).generateOps(oA2, o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    iA1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions = iA1;
                case 6:
                    try {
                        arg1 = ((api.androidx.fragment.app.FragmentManager) self).mTmpRecords;
                        oA2 = ((api.androidx.fragment.app.FragmentManager) self).mTmpIsPop;
                        ((api.androidx.fragment.app.FragmentManager) self).removeRedundantOperationsAndExecute(arg1, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    ((api.androidx.fragment.app.FragmentManager) self).cleanupExec();
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    ((api.androidx.fragment.app.FragmentManager) self).cleanupExec();
                    throw (Throwable) arg1;
                case 9:
                    ((api.androidx.fragment.app.FragmentManager) self).updateOnBackPressedCallbackEnabled();
                    ((api.androidx.fragment.app.FragmentManager) self).doPendingDeferredStart();
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) arg1).burpActive();
                    return;
            }
        }
    }

    /** executePendingTransactions()Z */
    public static int executePendingTransactions(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        i0 = ((api.androidx.fragment.app.FragmentManager) self).execPendingActions(i0);
        ((api.androidx.fragment.app.FragmentManager) self).forcePostponedTransactions();
        return i0;
    }

    /** findActiveFragment(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findActiveFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        arg1 = ((api.androidx.fragment.app.FragmentStore) o0).findActiveFragment(arg1);
        return arg1;
    }

    /** findFragmentById(I)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        oA1 = ((api.androidx.fragment.app.FragmentStore) o0).findFragmentById(arg1);
        return oA1;
    }

    /** findFragmentByTag(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentByTag(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        arg1 = ((api.androidx.fragment.app.FragmentStore) o0).findFragmentByTag(arg1);
        return arg1;
    }

    /** findFragmentByWho(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentByWho(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        arg1 = ((api.androidx.fragment.app.FragmentStore) o0).findFragmentByWho(arg1);
        return arg1;
    }

    /** getActiveFragmentCount()I */
    public static int getActiveFragmentCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        i0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragmentCount();
        return i0;
    }

    /** getActiveFragments()Ljava/util/List; */
    public static Object getActiveFragments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        o0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragments();
        return o0;
    }

    /** getBackStackEntryAt(I)Landroidx/fragment/app/FragmentManager$BackStackEntry; */
    public static Object getBackStackEntryAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.fragment.app.FragmentManager$BackStackEntry.class);
        return oA1;
    }

    /** getBackStackEntryCount()I */
    public static int getBackStackEntryCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getContainer()Landroidx/fragment/app/FragmentContainer; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mContainer;
        return o0;
    }

    /** getFragment(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object getFragment(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).findActiveFragment(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Fragment no longer exists for key ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": unique id ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(arg1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o1);
                case 4:
                    return o0;
            }
        }
    }

    /** getFragmentFactory()Landroidx/fragment/app/FragmentFactory; */
    public static Object getFragmentFactory(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentFactory;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragmentFactory();
                    return o0;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHostFragmentFactory;
                    return o0;
            }
        }
    }

    /** getFragmentStore()Landroidx/fragment/app/FragmentStore; */
    public static Object getFragmentStore(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        return o0;
    }

    /** getFragments()Ljava/util/List; */
    public static Object getFragments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
        o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
        return o0;
    }

    /** getHost()Landroidx/fragment/app/FragmentHostCallback; */
    public static Object getHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
        return o0;
    }

    /** getLayoutInflaterFactory()Landroid/view/LayoutInflater$Factory2; */
    public static Object getLayoutInflaterFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mLayoutInflaterFactory;
        return o0;
    }

    /** getLifecycleCallbacksDispatcher()Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher; */
    public static Object getLifecycleCallbacksDispatcher(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
        return o0;
    }

    /** getParent()Landroidx/fragment/app/Fragment; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
        return o0;
    }

    /** getPrimaryNavigationFragment()Landroidx/fragment/app/Fragment; */
    public static Object getPrimaryNavigationFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav;
        return o0;
    }

    /** getSpecialEffectsControllerFactory()Landroidx/fragment/app/SpecialEffectsControllerFactory; */
    public static Object getSpecialEffectsControllerFactory(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mSpecialEffectsControllerFactory;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getSpecialEffectsControllerFactory();
                    return o0;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mDefaultSpecialEffectsControllerFactory;
                    return o0;
            }
        }
    }

    /** getStrictModePolicy()Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy; */
    public static Object getStrictModePolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mStrictModePolicy;
        return o0;
    }

    /** getViewModelStore(Landroidx/fragment/app/Fragment;)Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        arg1 = ((api.androidx.fragment.app.FragmentManagerViewModel) o0).getViewModelStore(arg1);
        return arg1;
    }

    /** handleOnBackPressed()V */
    public static void handleOnBackPressed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).execPendingActions(i0);
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedCallback;
                    i0 = ((api.androidx.activity.OnBackPressedCallback) o0).isEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.fragment.app.FragmentManager) self).popBackStackImmediate();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mOnBackPressedDispatcher;
                    ((api.androidx.activity.OnBackPressedDispatcher) o0).onBackPressed();
                case 3:
                    return;
            }
        }
    }

    /** hideFragment(Landroidx/fragment/app/Fragment;)V */
    public static void hideFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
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
                    o1 = "hide: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mHidden;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) arg1).mHidden = i0;
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).mHiddenChanged;
                    i0 = i0 ^ i1;
                    ((api.androidx.fragment.app.Fragment) arg1).mHiddenChanged = i0;
                    ((api.androidx.fragment.app.FragmentManager) self).setVisibleRemovingFragment(arg1);
                case 4:
                    return;
            }
        }
    }

    /** invalidateMenuForFragment(Landroidx/fragment/app/Fragment;)V */
    public static void invalidateMenuForFragment(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mAdded;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).isMenuAvailable(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate = iA1;
                case 3:
                    return;
            }
        }
    }

    /** isDestroyed()Z */
    public static int isDestroyed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.FragmentManager) self).mDestroyed;
        return i0;
    }

    /** isParentHidden(Landroidx/fragment/app/Fragment;)Z */
    public static int isParentHidden(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.fragment.app.Fragment) arg1).isHidden();
                    return iA1;
            }
        }
    }

    /** isParentMenuVisible(Landroidx/fragment/app/Fragment;)Z */
    public static int isParentMenuVisible(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.fragment.app.Fragment) arg1).isMenuVisible();
                    return iA1;
            }
        }
    }

    /** isPrimaryNavigation(Landroidx/fragment/app/Fragment;)Z */
    public static int isPrimaryNavigation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    o2 = ((api.androidx.fragment.app.FragmentManager) o1).getPrimaryNavigationFragment();
                    iA1 = ((api.androidx.fragment.app.Fragment) arg1).$equals(o2);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) o1).mParent;
                    iA1 = ((api.androidx.fragment.app.FragmentManager) self).isPrimaryNavigation(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** isStateAtLeast(I)Z */
    public static int isStateAtLeast(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    if (i0 < arg1) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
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
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mStateSaved;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).mStopped;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** launchRequestPermissions(Landroidx/fragment/app/Fragment;[Ljava/lang/String;I)V */
    public static void launchRequestPermissions(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mRequestPermissions;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo.$allocate();
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo) o0).$init(arg1, arg3);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mLaunchedFragments;
                    ((api.java.util.ArrayDeque) arg1).addLast(o0);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mRequestPermissions;
                    ((api.androidx.activity.result.ActivityResultLauncher) arg1).launch(arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    ((api.androidx.fragment.app.FragmentHostCallback) o0).onRequestPermissionsFromFragment(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** launchStartActivityForResult(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V */
    public static void launchStartActivityForResult(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mStartActivityForResult;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo.$allocate();
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    ((api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo) o0).$init(arg1, arg3);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mLaunchedFragments;
                    ((api.java.util.ArrayDeque) arg1).addLast(o0);
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    arg1 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";
                    ((api.android.content.Intent) arg2).putExtra$8(arg1, arg4);
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mStartActivityForResult;
                    ((api.androidx.activity.result.ActivityResultLauncher) arg1).launch(arg2);
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    ((api.androidx.fragment.app.FragmentHostCallback) o0).onStartActivityFromFragment(arg1, arg2, arg3, arg4);
                case 5:
                    return;
            }
        }
    }

    /** launchStartIntentSenderForResult(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V */
    public static void launchStartIntentSenderForResult(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o2 = arg1;
                    o9 = arg8;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o0).mStartIntentSenderForResult;
                    if (o1 == null) { block = 12; continue; }
                case 1:
                    o1 = "FragmentManager";
                    i3 = 2;
                    if (o9 == null) { block = 8; continue; }
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o4).$init();
                    o5 = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
                    i6 = 1;
                    ((api.android.content.Intent) o4).putExtra$2(o5, i6);
                    block = 5; continue;
                case 4:
                    o4 = arg4;
                case 5:
                    i5 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "ActivityOptions ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o9);
                    o6 = " were added to fillInIntent ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o4);
                    o6 = " for fragment ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(arg1);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.android.util.Log.v(o1, o5);
                case 7:
                    o5 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";
                    ((api.android.content.Intent) o4).putExtra$8(o5, o9);
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    o5 = api.androidx.activity.result.IntentSenderRequest$Builder.$allocate();
                    o6 = arg2;
                    ((api.androidx.activity.result.IntentSenderRequest$Builder) o5).$init(arg2);
                    o4 = ((api.androidx.activity.result.IntentSenderRequest$Builder) o5).setFillInIntent(o4);
                    i7 = arg5;
                    i8 = arg6;
                    o4 = ((api.androidx.activity.result.IntentSenderRequest$Builder) o4).setFlags(i8, i7);
                    o4 = ((api.androidx.activity.result.IntentSenderRequest$Builder) o4).build();
                    o5 = api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo.$allocate();
                    o6 = ((api.androidx.fragment.app.Fragment) o2).mWho;
                    i10 = arg3;
                    ((api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo) o5).$init(o6, arg3);
                    o6 = ((api.androidx.fragment.app.FragmentManager) o0).mLaunchedFragments;
                    ((api.java.util.ArrayDeque) o6).addLast(o5);
                    i3 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "Fragment ";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    o2 = "is launching an IntentSender for result ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.android.util.Log.v(o1, o2);
                case 11:
                    o1 = ((api.androidx.fragment.app.FragmentManager) o0).mStartIntentSenderForResult;
                    ((api.androidx.activity.result.ActivityResultLauncher) o1).launch(o4);
                    block = 13; continue;
                case 12:
                    o6 = arg2;
                    i10 = arg3;
                    i7 = arg5;
                    i8 = arg6;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o0).mHost;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    o5 = arg4;
                    i6 = arg5;
                    i7 = arg6;
                    i8 = arg7;
                    o9 = arg8;
                    ((api.androidx.fragment.app.FragmentHostCallback) o1).onStartIntentSenderFromFragment(o2, o3, i4, o5, i6, i7, i8, o9);
                case 13:
                    return;
            }
        }
    }

    /** moveToState(IZ)V */
    public static void moveToState(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = -1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "No activity";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    if (arg2 != 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    if (arg1 != arg2) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.androidx.fragment.app.FragmentManager) self).mCurState = arg1;
                    oA1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) oA1).moveToExpectedState();
                    ((api.androidx.fragment.app.FragmentManager) self).startPendingDeferredFragments();
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate;
                    if (arg1 == 0) { block = 11; continue; }
                case 8:
                    oA1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (oA1 == null) { block = 11; continue; }
                case 9:
                    arg2 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    i0 = 7;
                    if (arg2 != i0) { block = 11; continue; }
                case 10:
                    ((api.androidx.fragment.app.FragmentHostCallback) oA1).onSupportInvalidateOptionsMenu();
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate = arg1;
                case 11:
                    return;
            }
        }
    }

    /** noteStateNotSaved()V */
    public static void noteStateNotSaved(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i0;
                    ((api.androidx.fragment.app.FragmentManager) self).mStopped = i0;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o1).setIsStateSaved(i0);
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragments();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 3; continue; }
                case 5:
                    ((api.androidx.fragment.app.Fragment) o1).noteStateNotSaved();
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** onContainerAvailable(Landroidx/fragment/app/FragmentContainerView;)V */
    public static void onContainerAvailable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getActiveFragmentStateManagers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o1).getFragment();
                    i3 = ((api.androidx.fragment.app.Fragment) o2).mContainerId;
                    i4 = ((api.android.view.View) arg1).getId();
                    if (i3 != i4) { block = 1; continue; }
                case 3:
                    o3 = ((api.androidx.fragment.app.Fragment) o2).mView;
                    if (o3 == null) { block = 1; continue; }
                case 4:
                    o3 = ((api.android.view.View) o3).getParent();
                    if (o3 != null) { block = 1; continue; }
                case 5:
                    ((api.androidx.fragment.app.Fragment) o2).mContainer = arg1;
                    ((api.androidx.fragment.app.FragmentStateManager) o1).addViewToContainer();
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** openTransaction()Landroidx/fragment/app/FragmentTransaction; */
    public static Object openTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).beginTransaction();
        return o0;
    }

    /** performPendingDeferredStart(Landroidx/fragment/app/FragmentStateManager;)V */
    public static void performPendingDeferredStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) arg1).getFragment();
                    i1 = ((api.androidx.fragment.app.Fragment) o0).mDeferStart;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.FragmentManager) self).mExecutingActions;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).mHavePendingDeferredStart = iA1;
                    return;
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) o0).mDeferStart = i1;
                    ((api.androidx.fragment.app.FragmentStateManager) arg1).moveToExpectedState();
                case 4:
                    return;
            }
        }
    }

    /** popBackStack()V */
    public static void popBackStack(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.androidx.fragment.app.FragmentManager$PopBackStackState.$allocate();
        i1 = 0;
        o1 = null;
        i2 = -1;
        i3 = 0;
        o3 = null;
        ((api.androidx.fragment.app.FragmentManager$PopBackStackState) o0).$init(self, o1, i2, i3);
        ((api.androidx.fragment.app.FragmentManager) self).enqueueAction(o0, i3);
        return;
    }

    /** popBackStack(II)V */
    public static void popBackStack$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentManager) self).popBackStack(arg1, arg2, i0);
        return;
    }

    /** popBackStack(IIZ)V */
    public static void popBackStack$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.FragmentManager$PopBackStackState.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.FragmentManager$PopBackStackState) o0).$init(self, o1, arg1, arg2);
                    ((api.androidx.fragment.app.FragmentManager) self).enqueueAction(o0, arg3);
                    return;
                case 2:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Bad id: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** popBackStack(Ljava/lang/String;I)V */
    public static void popBackStack$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.androidx.fragment.app.FragmentManager$PopBackStackState.$allocate();
        i1 = -1;
        ((api.androidx.fragment.app.FragmentManager$PopBackStackState) o0).$init(self, arg1, i1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.FragmentManager) self).enqueueAction(o0, iA1);
        return;
    }

    /** popBackStackImmediate()Z */
    public static int popBackStackImmediate$2(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = -1;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i0 = ((api.androidx.fragment.app.FragmentManager) self).popBackStackImmediate(o2, i0, i1);
        return i0;
    }

    /** popBackStackImmediate(II)Z */
    public static int popBackStackImmediate$3(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).popBackStackImmediate(o0, arg1, arg2);
                    return arg1;
                case 2:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Bad id: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** popBackStackImmediate(Ljava/lang/String;I)Z */
    public static int popBackStackImmediate$4(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = -1;
        iA1 = ((api.androidx.fragment.app.FragmentManager) self).popBackStackImmediate(arg1, i0, arg2);
        return iA1;
    }

    /** popBackStackState(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z */
    public static int popBackStackState(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg5 = arg5 & i0;
                    i1 = 0;
                    o1 = null;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg5 = i0;
                    block = 3; continue;
                case 2:
                    arg5 = i1;
                case 3:
                    iA3 = ((api.androidx.fragment.app.FragmentManager) self).findBackStackIndex(arg3, arg4, arg5);
                    if (iA3 >= 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    oA4 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    arg4 = ((api.java.util.ArrayList) oA4).size();
                    arg4 = arg4 - i0;
                case 6:
                    if (arg4 < iA3) { block = 8; continue; }
                case 7:
                    oA5 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    oA5 = ((api.java.util.ArrayList) oA5).remove(arg4);
                    oA5 = bridge.Runtime.cast(oA5, api.androidx.fragment.app.BackStackRecord.class);
                    ((api.java.util.ArrayList) arg1).add(oA5);
                    oA5 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.ArrayList) arg2).add(oA5);
                    arg4 = arg4 + -1;
                    block = 6; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** putFragment(Landroid/os/Bundle;Ljava/lang/String;Landroidx/fragment/app/Fragment;)V */
    public static void putFragment(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg3).mFragmentManager;
                    if (o0 == self) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    o2 = " is not currently in the FragmentManager";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 2:
                    arg3 = ((api.androidx.fragment.app.Fragment) arg3).mWho;
                    ((api.android.os.BaseBundle) arg1).putString(arg2, arg3);
                    return;
            }
        }
    }

    /** registerFragmentLifecycleCallbacks(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;Z)V */
    public static void registerFragmentLifecycleCallbacks(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
        ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).registerFragmentLifecycleCallbacks(arg1, arg2);
        return;
    }

    /** removeFragment(Landroidx/fragment/app/Fragment;)V */
    public static void removeFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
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
                    o1 = "remove: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " nesting=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.Fragment) arg1).mBackStackNesting;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).isInBackStack();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    i2 = ((api.androidx.fragment.app.Fragment) arg1).mDetached;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o0).removeFragment(arg1);
                    i0 = ((api.androidx.fragment.app.FragmentManager) self).isMenuAvailable(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.fragment.app.FragmentManager) self).mNeedMenuInvalidate = i1;
                case 6:
                    ((api.androidx.fragment.app.Fragment) arg1).mRemoving = i1;
                    ((api.androidx.fragment.app.FragmentManager) self).setVisibleRemovingFragment(arg1);
                case 7:
                    return;
            }
        }
    }

    /** removeFragmentOnAttachListener(Landroidx/fragment/app/FragmentOnAttachListener;)V */
    public static void removeFragmentOnAttachListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mOnAttachListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }

    /** removeOnBackStackChangedListener(Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;)V */
    public static void removeOnBackStackChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackChangeListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                case 2:
                    return;
            }
        }
    }

    /** removeRetainedFragment(Landroidx/fragment/app/Fragment;)V */
    public static void removeRetainedFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
        ((api.androidx.fragment.app.FragmentManagerViewModel) o0).removeRetainedFragment(arg1);
        return;
    }

    /** restoreAllState(Landroid/os/Parcelable;Landroidx/fragment/app/FragmentManagerNonConfig;)V */
    public static void restoreAllState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o0).restoreFromSnapshot(arg2);
                    ((api.androidx.fragment.app.FragmentManager) self).restoreSaveStateInternal(arg1);
                    return;
            }
        }
    }

    /** restoreBackStack(Ljava/lang/String;)V */
    public static void restoreBackStack(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.fragment.app.FragmentManager$RestoreBackStackState.$allocate();
        ((api.androidx.fragment.app.FragmentManager$RestoreBackStackState) o0).$init(self, arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.FragmentManager) self).enqueueAction(o0, iA1);
        return;
    }

    /** restoreBackStackState(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z */
    public static int restoreBackStackState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackStates;
                    arg3 = ((api.java.util.Map) o0).remove(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.fragment.app.BackStackState.class);
                    i0 = 0;
                    o0 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o2 = ((api.java.util.ArrayList) arg1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.BackStackRecord.class);
                    i4 = ((api.androidx.fragment.app.BackStackRecord) o3).mBeingSaved;
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) o3).mOps;
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o4 = ((api.androidx.fragment.app.FragmentTransaction$Op) o4).mFragment;
                    if (o4 == null) { block = 6; continue; }
                case 8:
                    o5 = ((api.androidx.fragment.app.Fragment) o4).mWho;
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    block = 6; continue;
                case 9:
                    arg3 = ((api.androidx.fragment.app.BackStackState) arg3).instantiate(self, o1);
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 10:
                    i1 = i0;
                case 11:
                    i2 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) arg3).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.BackStackRecord.class);
                    i2 = ((api.androidx.fragment.app.BackStackRecord) o2).generateOps(arg1, arg2);
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    if (i1 == 0) { block = 10; continue; }
                case 14:
                    i1 = 1;
                    block = 11; continue;
                case 15:
                    return i1;
            }
        }
    }

    /** restoreSaveState(Landroid/os/Parcelable;)V */
    public static void restoreSaveState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.savedstate.SavedStateRegistryOwner ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 2:
                    ((api.androidx.fragment.app.FragmentManager) self).restoreSaveStateInternal(arg1);
                    return;
            }
        }
    }

    /** restoreSaveStateInternal(Landroid/os/Parcelable;)V */
    public static void restoreSaveStateInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    o0 = ((api.android.os.BaseBundle) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = "result_";
                    i2 = ((api.java.lang.String) o1).startsWith(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = ((api.android.os.Bundle) arg1).getBundle(o1);
                    if (o2 == null) { block = 3; continue; }
                case 6:
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o3 = ((api.androidx.fragment.app.FragmentHostCallback) o3).getContext();
                    o3 = ((api.android.content.Context) o3).getClassLoader();
                    ((api.android.os.Bundle) o2).setClassLoader(o3);
                    i3 = 7;
                    o1 = ((api.java.lang.String) o1).substring(i3);
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mResults;
                    ((api.java.util.Map) o3).put(o1, o2);
                    block = 3; continue;
                case 7:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.android.os.BaseBundle) arg1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = "fragment_";
                    i3 = ((api.java.lang.String) o2).startsWith(o3);
                    if (i3 == 0) { block = 8; continue; }
                case 10:
                    o3 = ((api.android.os.Bundle) arg1).getBundle(o2);
                    if (o3 == null) { block = 8; continue; }
                case 11:
                    o4 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o4 = ((api.androidx.fragment.app.FragmentHostCallback) o4).getContext();
                    o4 = ((api.android.content.Context) o4).getClassLoader();
                    ((api.android.os.Bundle) o3).setClassLoader(o4);
                    i4 = 9;
                    o2 = ((api.java.lang.String) o2).substring(i4);
                    ((api.java.util.HashMap) o0).put(o2, o3);
                    block = 8; continue;
                case 12:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o1).restoreSaveState(o0);
                    o0 = "state";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentManagerState.class);
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o1).resetActiveFragments();
                    o1 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mActive;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    o3 = "): ";
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    o6 = "FragmentManager";
                    if (i2 == 0) { block = 25; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o7 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o2 = ((api.androidx.fragment.app.FragmentStore) o7).setSavedState(o2, o4);
                    if (o2 == null) { block = 15; continue; }
                case 17:
                    o4 = ((api.android.os.Bundle) o2).getParcelable(o0);
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentState.class);
                    o7 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    o4 = ((api.androidx.fragment.app.FragmentState) o4).mWho;
                    o4 = ((api.androidx.fragment.app.FragmentManagerViewModel) o7).findRetainedFragmentByWho(o4);
                    if (o4 == null) { block = 21; continue; }
                case 18:
                    i7 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "restoreSaveState: re-attaching retained ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.android.util.Log.v(o6, o7);
                case 20:
                    o7 = api.androidx.fragment.app.FragmentStateManager.$allocate();
                    o8 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
                    o9 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStateManager) o7).$init(o8, o9, o4, o2);
                    block = 22; continue;
                case 21:
                    o7 = api.androidx.fragment.app.FragmentStateManager.$allocate();
                    o9 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
                    o10 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o4 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o4 = ((api.androidx.fragment.app.FragmentHostCallback) o4).getContext();
                    o11 = ((api.android.content.Context) o4).getClassLoader();
                    o12 = ((api.androidx.fragment.app.FragmentManager) self).getFragmentFactory();
                    o8 = o7;
                    o13 = o2;
                    ((api.androidx.fragment.app.FragmentStateManager) o8).$init(o9, o10, o11, o12, o13);
                case 22:
                    o4 = ((api.androidx.fragment.app.FragmentStateManager) o7).getFragment();
                    ((api.androidx.fragment.app.Fragment) o4).mSavedFragmentState = o2;
                    ((api.androidx.fragment.app.Fragment) o4).mFragmentManager = self;
                    i2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o5 = "restoreSaveState: active (";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o5 = ((api.androidx.fragment.app.Fragment) o4).mWho;
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(o6, o2);
                case 24:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    o2 = ((api.androidx.fragment.app.FragmentHostCallback) o2).getContext();
                    o2 = ((api.android.content.Context) o2).getClassLoader();
                    ((api.androidx.fragment.app.FragmentStateManager) o7).restoreState(o2);
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStore) o2).makeActive(o7);
                    i2 = ((api.androidx.fragment.app.FragmentManager) self).mCurState;
                    ((api.androidx.fragment.app.FragmentStateManager) o7).setFragmentManagerState(i2);
                    block = 15; continue;
                case 25:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) o0).getRetainedFragments();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 26:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 31; continue; }
                case 27:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o7 = ((api.androidx.fragment.app.Fragment) o1).mWho;
                    i2 = ((api.androidx.fragment.app.FragmentStore) o2).containsActiveFragment(o7);
                    if (i2 != 0) { block = 26; continue; }
                case 28:
                    i2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i2 == 0) { block = 30; continue; }
                case 29:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o7 = "Discarding retained Fragment ";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o7 = " that was not found in the set of active Fragments ";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o7 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mActive;
                    ((api.java.lang.StringBuilder) o2).append$2(o7);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(o6, o2);
                case 30:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o2).removeRetainedFragment(o1);
                    ((api.androidx.fragment.app.Fragment) o1).mFragmentManager = self;
                    o2 = api.androidx.fragment.app.FragmentStateManager.$allocate();
                    o7 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
                    o8 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    ((api.androidx.fragment.app.FragmentStateManager) o2).$init(o7, o8, o1);
                    i7 = 1;
                    ((api.androidx.fragment.app.FragmentStateManager) o2).setFragmentManagerState(i7);
                    ((api.androidx.fragment.app.FragmentStateManager) o2).moveToExpectedState();
                    ((api.androidx.fragment.app.Fragment) o1).mRemoving = i7;
                    ((api.androidx.fragment.app.FragmentStateManager) o2).moveToExpectedState();
                    block = 26; continue;
                case 31:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mAdded;
                    ((api.androidx.fragment.app.FragmentStore) o0).restoreAddedFragments(o1);
                    o0 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mBackStack;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 37; continue; }
                case 32:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mBackStack;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    ((api.androidx.fragment.app.FragmentManager) self).mBackStack = o0;
                    i0 = i1;
                case 33:
                    o2 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mBackStack;
                    i4 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i4) { block = 38; continue; }
                case 34:
                    o2 = ((Object[]) o2)[i0];
                    o2 = ((api.androidx.fragment.app.BackStackRecordState) o2).instantiate(self);
                    i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i4 == 0) { block = 36; continue; }
                case 35:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o7 = "restoreAllState: back stack #";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o7 = " (index ";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    i7 = ((api.androidx.fragment.app.BackStackRecord) o2).mIndex;
                    ((api.java.lang.StringBuilder) o4).append(i7);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.android.util.Log.v(o6, o4);
                    o4 = api.androidx.fragment.app.LogWriter.$allocate();
                    ((api.androidx.fragment.app.LogWriter) o4).$init(o6);
                    o7 = api.java.io.PrintWriter.$allocate();
                    ((api.java.io.PrintWriter) o7).$init(o4);
                    o4 = "  ";
                    ((api.androidx.fragment.app.BackStackRecord) o2).dump(o4, o7, i1);
                    ((api.java.io.PrintWriter) o7).close();
                case 36:
                    o4 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    ((api.java.util.ArrayList) o4).add(o2);
                    i0 = i0 + 1;
                    block = 33; continue;
                case 37:
                    ((api.androidx.fragment.app.FragmentManager) self).mBackStack = o4;
                case 38:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackIndex;
                    i2 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mBackStackIndex;
                    ((api.java.util.concurrent.atomic.AtomicInteger) o0).set(i2);
                    o0 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mPrimaryNavActiveWho;
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).findActiveFragment(o0);
                    ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav = o0;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchParentPrimaryNavigationFragmentChanged(o0);
                case 40:
                    o0 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mBackStackStateKeys;
                    if (o0 == null) { block = 43; continue; }
                case 41:
                    i2 = ((api.java.util.ArrayList) o0).size();
                    if (i1 >= i2) { block = 43; continue; }
                case 42:
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackStates;
                    o3 = ((api.java.util.ArrayList) o0).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mBackStackStates;
                    o4 = ((api.java.util.ArrayList) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.BackStackState.class);
                    ((api.java.util.Map) o2).put(o3, o4);
                    i1 = i1 + 1;
                    block = 41; continue;
                case 43:
                    o0 = api.java.util.ArrayDeque.$allocate();
                    arg1 = ((api.androidx.fragment.app.FragmentManagerState) arg1).mLaunchedFragments;
                    ((api.java.util.ArrayDeque) o0).$init(arg1);
                    ((api.androidx.fragment.app.FragmentManager) self).mLaunchedFragments = o0;
                    return;
            }
        }
    }

    /** retainNonConfig()Landroidx/fragment/app/FragmentManagerNonConfig; */
    public static Object retainNonConfig(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.lifecycle.ViewModelStoreOwner ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    o0 = ((api.androidx.fragment.app.FragmentManagerViewModel) o0).getSnapshot();
                    return o0;
            }
        }
    }

    /** saveAllState()Landroid/os/Parcelable; */
    public static Object saveAllState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i0 = (o0 instanceof api.androidx.savedstate.SavedStateRegistryOwner ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o0);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).saveAllStateInternal();
                    i1 = ((api.android.os.BaseBundle) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** saveAllStateInternal()Landroid/os/Bundle; */
    public static Object saveAllStateInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.androidx.fragment.app.FragmentManager) self).forcePostponedTransactions();
                    ((api.androidx.fragment.app.FragmentManager) self).endAnimatingAwayFragments();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentManager) self).execPendingActions(i1);
                    ((api.androidx.fragment.app.FragmentManager) self).mStateSaved = i1;
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o2).setIsStateSaved(i1);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.FragmentStore) o1).saveActiveFragments();
                    o2 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o2 = ((api.androidx.fragment.app.FragmentStore) o2).getAllSavedState();
                    i3 = ((api.java.util.HashMap) o2).isEmpty();
                    o4 = "FragmentManager";
                    i5 = 2;
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i1 == 0) { block = 19; continue; }
                case 2:
                    o1 = "saveAllState: no fragments!";
                    api.android.util.Log.v(o4, o1);
                    block = 19; continue;
                case 3:
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o3 = ((api.androidx.fragment.app.FragmentStore) o3).saveAddedFragments();
                    o6 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    if (o6 == null) { block = 10; continue; }
                case 4:
                    i6 = ((api.java.util.ArrayList) o6).size();
                    if (i6 <= 0) { block = 10; continue; }
                case 5:
                    o7 = new api.androidx.fragment.app.BackStackRecordState[i6];
                    i8 = 0;
                    o8 = null;
                case 6:
                    if (i8 >= i6) { block = 11; continue; }
                case 7:
                    o9 = api.androidx.fragment.app.BackStackRecordState.$allocate();
                    o10 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    o10 = ((api.java.util.ArrayList) o10).get(i8);
                    o10 = bridge.Runtime.cast(o10, api.androidx.fragment.app.BackStackRecord.class);
                    ((api.androidx.fragment.app.BackStackRecordState) o9).$init(o10);
                    ((Object[]) o7)[i8] = o9;
                    i9 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i9 == 0) { block = 9; continue; }
                case 8:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "saveAllState: adding back stack #";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(i8);
                    o10 = ": ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    o10 = ((api.androidx.fragment.app.FragmentManager) self).mBackStack;
                    o10 = ((api.java.util.ArrayList) o10).get(i8);
                    ((api.java.lang.StringBuilder) o9).append$2(o10);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    api.android.util.Log.v(o4, o9);
                case 9:
                    i8 = i8 + 1;
                    block = 6; continue;
                case 10:
                    i7 = 0;
                    o7 = null;
                case 11:
                    o4 = api.androidx.fragment.app.FragmentManagerState.$allocate();
                    ((api.androidx.fragment.app.FragmentManagerState) o4).$init();
                    ((api.androidx.fragment.app.FragmentManagerState) o4).mActive = o1;
                    ((api.androidx.fragment.app.FragmentManagerState) o4).mAdded = o3;
                    ((api.androidx.fragment.app.FragmentManagerState) o4).mBackStack = o7;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackIndex;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).get();
                    ((api.androidx.fragment.app.FragmentManagerState) o4).mBackStackIndex = i1;
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mWho;
                    ((api.androidx.fragment.app.FragmentManagerState) o4).mPrimaryNavActiveWho = o1;
                case 13:
                    o1 = ((api.androidx.fragment.app.FragmentManagerState) o4).mBackStackStateKeys;
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackStates;
                    o3 = ((api.java.util.Map) o3).keySet();
                    ((api.java.util.ArrayList) o1).addAll(o3);
                    o1 = ((api.androidx.fragment.app.FragmentManagerState) o4).mBackStackStates;
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mBackStackStates;
                    o3 = ((api.java.util.Map) o3).values();
                    ((api.java.util.ArrayList) o1).addAll(o3);
                    o1 = api.java.util.ArrayList.$allocate();
                    o3 = ((api.androidx.fragment.app.FragmentManager) self).mLaunchedFragments;
                    ((api.java.util.ArrayList) o1).$init(o3);
                    ((api.androidx.fragment.app.FragmentManagerState) o4).mLaunchedFragments = o1;
                    o1 = "state";
                    ((api.android.os.Bundle) o0).putParcelable(o1, o4);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mResults;
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "result_";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = ((api.androidx.fragment.app.FragmentManager) self).mResults;
                    o3 = ((api.java.util.Map) o5).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                    ((api.android.os.Bundle) o0).putBundle(o4, o3);
                    block = 14; continue;
                case 16:
                    o1 = ((api.java.util.HashMap) o2).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 17:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "fragment_";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o3 = ((api.java.util.HashMap) o2).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                    ((api.android.os.Bundle) o0).putBundle(o4, o3);
                    block = 17; continue;
                case 19:
                    return o0;
            }
        }
    }

    /** saveBackStack(Ljava/lang/String;)V */
    public static void saveBackStack(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.fragment.app.FragmentManager$SaveBackStackState.$allocate();
        ((api.androidx.fragment.app.FragmentManager$SaveBackStackState) o0).$init(self, arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.fragment.app.FragmentManager) self).enqueueAction(o0, iA1);
        return;
    }

    /** saveBackStackState(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z */
    public static int saveBackStackState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg3;
                    i2 = -1;
                    i3 = 1;
                    i2 = ((api.androidx.fragment.app.FragmentManager) o0).findBackStackIndex(o1, i2, i3);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    return i1;
                case 2:
                    i4 = i2;
                case 3:
                    o5 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    o6 = "saveBackStack(\"";
                    if (i4 >= i5) { block = 7; continue; }
                case 4:
                    o5 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.BackStackRecord.class);
                    i7 = ((api.androidx.fragment.app.FragmentTransaction) o5).mReorderingAllowed;
                    if (i7 != 0) { block = 6; continue; }
                case 5:
                    o7 = api.java.lang.IllegalArgumentException.$allocate();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append(o1);
                    o6 = "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found ";
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append$2(o5);
                    o5 = " that did not use setReorderingAllowed(true).";
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.java.lang.IllegalArgumentException) o7).$init(o5);
                    ((api.androidx.fragment.app.FragmentManager) o0).throwException(o7);
                case 6:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 7:
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init();
                    i5 = i2;
                case 8:
                    o7 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    i7 = ((api.java.util.ArrayList) o7).size();
                    if (i5 >= i7) { block = 27; continue; }
                case 9:
                    o7 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    o7 = ((api.java.util.ArrayList) o7).get(i5);
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.BackStackRecord.class);
                    o8 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o8).$init();
                    o9 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o9).$init();
                    o10 = ((api.androidx.fragment.app.FragmentTransaction) o7).mOps;
                    o10 = ((api.java.util.ArrayList) o10).iterator();
                case 10:
                    i11 = ((api.java.util.Iterator) o10).hasNext();
                    if (i11 == 0) { block = 21; continue; }
                case 11:
                    o11 = ((api.java.util.Iterator) o10).next();
                    o11 = bridge.Runtime.cast(o11, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o12 = ((api.androidx.fragment.app.FragmentTransaction$Op) o11).mFragment;
                    if (o12 != null) { block = 13; continue; }
                case 12:
                    block = 10; continue;
                case 13:
                    i13 = ((api.androidx.fragment.app.FragmentTransaction$Op) o11).mFromExpandedOp;
                    i14 = 2;
                    if (i13 == 0) { block = 17; continue; }
                case 14:
                    i13 = ((api.androidx.fragment.app.FragmentTransaction$Op) o11).mCmd;
                    if (i13 == i3) { block = 17; continue; }
                case 15:
                    if (i13 == i14) { block = 17; continue; }
                case 16:
                    i15 = 8;
                    if (i13 != i15) { block = 18; continue; }
                case 17:
                    ((api.java.util.HashSet) o4).add(o12);
                    ((api.java.util.HashSet) o8).add(o12);
                case 18:
                    i11 = ((api.androidx.fragment.app.FragmentTransaction$Op) o11).mCmd;
                    if (i11 == i3) { block = 20; continue; }
                case 19:
                    if (i11 != i14) { block = 10; continue; }
                case 20:
                    ((api.java.util.HashSet) o9).add(o12);
                    block = 10; continue;
                case 21:
                    ((api.java.util.AbstractCollection) o8).removeAll(o9);
                    i9 = ((api.java.util.HashSet) o8).isEmpty();
                    if (i9 != 0) { block = 26; continue; }
                case 22:
                    o9 = api.java.lang.IllegalArgumentException.$allocate();
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    ((api.java.lang.StringBuilder) o10).append(o6);
                    ((api.java.lang.StringBuilder) o10).append(o1);
                    o11 = "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment";
                    ((api.java.lang.StringBuilder) o10).append(o11);
                    i11 = ((api.java.util.HashSet) o8).size();
                    if (i11 != i3) { block = 24; continue; }
                case 23:
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    o12 = " ";
                    ((api.java.lang.StringBuilder) o11).append(o12);
                    o8 = ((api.java.util.HashSet) o8).iterator();
                    o8 = ((api.java.util.Iterator) o8).next();
                    ((api.java.lang.StringBuilder) o11).append$2(o8);
                    o8 = ((api.java.lang.StringBuilder) o11).$toString();
                    block = 25; continue;
                case 24:
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    o12 = "s ";
                    ((api.java.lang.StringBuilder) o11).append(o12);
                    ((api.java.lang.StringBuilder) o11).append$2(o8);
                    o8 = ((api.java.lang.StringBuilder) o11).$toString();
                case 25:
                    ((api.java.lang.StringBuilder) o10).append(o8);
                    o8 = " in ";
                    ((api.java.lang.StringBuilder) o10).append(o8);
                    ((api.java.lang.StringBuilder) o10).append$2(o7);
                    o7 = " that were previously added to the FragmentManager through a separate FragmentTransaction.";
                    ((api.java.lang.StringBuilder) o10).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o10).$toString();
                    ((api.java.lang.IllegalArgumentException) o9).$init(o7);
                    ((api.androidx.fragment.app.FragmentManager) o0).throwException(o9);
                case 26:
                    i5 = i5 + 1;
                    block = 8; continue;
                case 27:
                    o5 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o5).$init(o4);
                case 28:
                    i7 = ((api.java.util.ArrayDeque) o5).isEmpty();
                    if (i7 != 0) { block = 38; continue; }
                case 29:
                    o7 = ((api.java.util.ArrayDeque) o5).removeFirst();
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.Fragment.class);
                    i8 = ((api.androidx.fragment.app.Fragment) o7).mRetainInstance;
                    if (i8 == 0) { block = 34; continue; }
                case 30:
                    o8 = api.java.lang.IllegalArgumentException.$allocate();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o6);
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    o10 = "\") must not contain retained fragments. Found ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    i10 = ((api.java.util.HashSet) o4).contains(o7);
                    if (i10 == 0) { block = 32; continue; }
                case 31:
                    o10 = "direct reference to retained ";
                    block = 33; continue;
                case 32:
                    o10 = "retained child ";
                case 33:
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    o10 = "fragment ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append$2(o7);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.java.lang.IllegalArgumentException) o8).$init(o9);
                    ((api.androidx.fragment.app.FragmentManager) o0).throwException(o8);
                case 34:
                    o7 = ((api.androidx.fragment.app.Fragment) o7).mChildFragmentManager;
                    o7 = ((api.androidx.fragment.app.FragmentManager) o7).getActiveFragments();
                    o7 = ((api.java.util.List) o7).iterator();
                case 35:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 28; continue; }
                case 36:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.fragment.app.Fragment.class);
                    if (o8 == null) { block = 35; continue; }
                case 37:
                    ((api.java.util.ArrayDeque) o5).addLast(o8);
                    block = 35; continue;
                case 38:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 39:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 41; continue; }
                case 40:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.fragment.app.Fragment.class);
                    o6 = ((api.androidx.fragment.app.Fragment) o6).mWho;
                    ((api.java.util.ArrayList) o5).add(o6);
                    block = 39; continue;
                case 41:
                    o4 = api.java.util.ArrayList.$allocate();
                    o6 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    i6 = ((api.java.util.ArrayList) o6).size();
                    i6 = i6 - i2;
                    ((api.java.util.ArrayList) o4).$init(i6);
                    i6 = i2;
                case 42:
                    o7 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    i7 = ((api.java.util.ArrayList) o7).size();
                    if (i6 >= i7) { block = 44; continue; }
                case 43:
                    i7 = 0;
                    o7 = null;
                    ((api.java.util.ArrayList) o4).add(o7);
                    i6 = i6 + 1;
                    block = 42; continue;
                case 44:
                    o6 = api.androidx.fragment.app.BackStackState.$allocate();
                    ((api.androidx.fragment.app.BackStackState) o6).$init(o5, o4);
                    o5 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    i5 = i5 - i3;
                case 45:
                    if (i5 < i2) { block = 47; continue; }
                case 46:
                    o7 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStack;
                    o7 = ((api.java.util.ArrayList) o7).remove(i5);
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.BackStackRecord.class);
                    o8 = api.androidx.fragment.app.BackStackRecord.$allocate();
                    ((api.androidx.fragment.app.BackStackRecord) o8).$init$2(o7);
                    ((api.androidx.fragment.app.BackStackRecord) o8).collapseOps();
                    o9 = api.androidx.fragment.app.BackStackRecordState.$allocate();
                    ((api.androidx.fragment.app.BackStackRecordState) o9).$init(o8);
                    i8 = i5 - i2;
                    ((api.java.util.ArrayList) o4).set(i8, o9);
                    ((api.androidx.fragment.app.BackStackRecord) o7).mBeingSaved = i3;
                    o8 = arg1;
                    ((api.java.util.ArrayList) o8).add(o7);
                    o7 = api.java.lang.Boolean.TRUE;
                    o9 = arg2;
                    ((api.java.util.ArrayList) o9).add(o7);
                    i5 = i5 + -1;
                    block = 45; continue;
                case 47:
                    o2 = ((api.androidx.fragment.app.FragmentManager) o0).mBackStackStates;
                    ((api.java.util.Map) o2).put(o1, o6);
                    return i3;
            }
        }
    }

    /** saveFragmentInstanceState(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment$SavedState; */
    public static Object saveFragmentInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mFragmentStore;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.androidx.fragment.app.FragmentStore) o0).getFragmentStateManager(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) o0).getFragment();
                    i1 = ((api.androidx.fragment.app.Fragment) o1).$equals(arg1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Fragment ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = " is not currently in the FragmentManager";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(arg1);
                    ((api.androidx.fragment.app.FragmentManager) self).throwException(o1);
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) o0).saveInstanceState();
                    return arg1;
            }
        }
    }

    /** scheduleCommit()V */
    public static void scheduleCommit(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mPendingActions;
                        i1 = ((api.java.util.ArrayList) o1).size();
                        i2 = 1;
                        if (i1 != i2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                        o1 = ((api.androidx.fragment.app.FragmentHostCallback) o1).getHandler();
                        o2 = ((api.androidx.fragment.app.FragmentManager) self).mExecCommit;
                        ((api.android.os.Handler) o1).removeCallbacks(o2);
                        o1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                        o1 = ((api.androidx.fragment.app.FragmentHostCallback) o1).getHandler();
                        o2 = ((api.androidx.fragment.app.FragmentManager) self).mExecCommit;
                        ((api.android.os.Handler) o1).post(o2);
                        ((api.androidx.fragment.app.FragmentManager) self).updateOnBackPressedCallbackEnabled();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** setExitAnimationOrder(Landroidx/fragment/app/Fragment;Z)V */
    public static void setExitAnimationOrder(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).getFragmentContainer(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.androidx.fragment.app.FragmentContainerView ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentContainerView.class);
                    arg2 = arg2 ^ 1;
                    ((api.androidx.fragment.app.FragmentContainerView) arg1).setDrawDisappearingViewsLast(arg2);
                case 3:
                    return;
            }
        }
    }

    /** setFragmentFactory(Landroidx/fragment/app/FragmentFactory;)V */
    public static void setFragmentFactory(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) self).mFragmentFactory = arg1;
        return;
    }

    /** setFragmentResult(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void setFragmentResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mResultListeners;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i1 = ((api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener) o0).isAtLeast(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener) o0).onFragmentResult(arg1, arg2);
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mResults;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 4:
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Setting fragment result with key ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " and result ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "FragmentManager";
                    api.android.util.Log.v(arg2, arg1);
                case 6:
                    return;
            }
        }
    }

    /** setFragmentResultListener(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Landroidx/fragment/app/FragmentResultListener;)V */
    public static void setFragmentResultListener(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.lifecycle.LifecycleOwner) arg2).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg2).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.fragment.app.FragmentManager$6.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$6) o0).$init(self, arg1, arg3, arg2);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mResultListeners;
                    o2 = api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener.$allocate();
                    ((api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener) o2).$init(arg2, arg3, o0);
                    o1 = ((api.java.util.Map) o1).put(arg1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.FragmentManager$LifecycleAwareResultListener) o1).removeObserver();
                case 4:
                    i1 = 2;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Setting FragmentResultListener with key ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " lifecycleOwner ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = " and listener ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg3 = "FragmentManager";
                    api.android.util.Log.v(arg3, arg1);
                case 6:
                    ((api.androidx.lifecycle.Lifecycle) arg2).addObserver(o0);
                    return;
            }
        }
    }

    /** setMaxLifecycle(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/Lifecycle$State;)V */
    public static void setMaxLifecycle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).findActiveFragment(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).$equals(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mHost;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 != self) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.Fragment) arg1).mMaxState = arg2;
                    return;
                case 4:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " is not an active fragment of FragmentManager ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** setPrimaryNavigationFragment(Landroidx/fragment/app/Fragment;)V */
    public static void setPrimaryNavigationFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).findActiveFragment(o0);
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mHost;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentManager;
                    if (o0 != self) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not an active fragment of FragmentManager ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav;
                    ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav = arg1;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchParentPrimaryNavigationFragmentChanged(o0);
                    arg1 = ((api.androidx.fragment.app.FragmentManager) self).mPrimaryNav;
                    ((api.androidx.fragment.app.FragmentManager) self).dispatchParentPrimaryNavigationFragmentChanged(arg1);
                    return;
            }
        }
    }

    /** setSpecialEffectsControllerFactory(Landroidx/fragment/app/SpecialEffectsControllerFactory;)V */
    public static void setSpecialEffectsControllerFactory(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) self).mSpecialEffectsControllerFactory = arg1;
        return;
    }

    /** setStrictModePolicy(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;)V */
    public static void setStrictModePolicy(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager) self).mStrictModePolicy = arg1;
        return;
    }

    /** showFragment(Landroidx/fragment/app/Fragment;)V */
    public static void showFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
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
                    o1 = "show: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mHidden;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).mHidden = i0;
                    i0 = ((api.androidx.fragment.app.Fragment) arg1).mHiddenChanged;
                    i0 = i0 ^ 1;
                    ((api.androidx.fragment.app.Fragment) arg1).mHiddenChanged = i0;
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 128;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "FragmentManager{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = api.java.lang.System.identityHashCode(self);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    o2 = "}";
                    o3 = "{";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mParent;
                    i1 = api.java.lang.System.identityHashCode(o1);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 5; continue;
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o1 = ((api.androidx.fragment.app.FragmentManager) self).mHost;
                    i1 = api.java.lang.System.identityHashCode(o1);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 5; continue;
                case 4:
                    o1 = "null";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 5:
                    o1 = "}}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** unregisterFragmentLifecycleCallbacks(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;)V */
    public static void unregisterFragmentLifecycleCallbacks(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentManager) self).mLifecycleCallbacksDispatcher;
        ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).unregisterFragmentLifecycleCallbacks(arg1);
        return;
    }
}
