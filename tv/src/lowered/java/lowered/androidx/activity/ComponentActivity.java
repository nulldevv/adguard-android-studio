package lowered.androidx.activity;

/** ComponentActivity.java (androidx.activity.ComponentActivity) */
public final class ComponentActivity {
    public static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    /** Landroidx/activity/result/ActivityResultRegistry; */
    public Object mActivityResultRegistry;
    public int mContentLayoutId;
    /** Landroidx/activity/contextaware/ContextAwareHelper; */
    public Object mContextAwareHelper;
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public Object mDefaultFactory;
    public boolean mDispatchingOnMultiWindowModeChanged;
    public boolean mDispatchingOnPictureInPictureModeChanged;
    /** Landroidx/activity/FullyDrawnReporter; */
    public Object mFullyDrawnReporter;
    /** Landroidx/lifecycle/LifecycleRegistry; */
    public Object mLifecycleRegistry;
    /** Landroidx/core/view/MenuHostHelper; */
    public Object mMenuHostHelper;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object mNextLocalRequestCode;
    /** Landroidx/activity/OnBackPressedDispatcher; */
    public Object mOnBackPressedDispatcher;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mOnConfigurationChangedListeners;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mOnMultiWindowModeChangedListeners;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mOnNewIntentListeners;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mOnPictureInPictureModeChangedListeners;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mOnTrimMemoryListeners;
    /** Landroidx/activity/ComponentActivity$ReportFullyDrawnExecutor; */
    public Object mReportFullyDrawnExecutor;
    /** Landroidx/savedstate/SavedStateRegistryController; */
    public Object mSavedStateRegistryController;
    /** Landroidx/lifecycle/ViewModelStore; */
    public Object mViewModelStore;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.ComponentActivity) self).$init();
                    o0 = api.androidx.activity.contextaware.ContextAwareHelper.$allocate();
                    ((api.androidx.activity.contextaware.ContextAwareHelper) o0).$init();
                    ((api.androidx.activity.ComponentActivity) self).mContextAwareHelper = o0;
                    o0 = api.androidx.core.view.MenuHostHelper.$allocate();
                    o1 = api.androidx.activity.a.$allocate();
                    ((api.androidx.activity.a) o1).$init(self);
                    ((api.androidx.core.view.MenuHostHelper) o0).$init(o1);
                    ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper = o0;
                    o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(self);
                    ((api.androidx.activity.ComponentActivity) self).mLifecycleRegistry = o0;
                    o0 = api.androidx.savedstate.SavedStateRegistryController.create(self);
                    ((api.androidx.activity.ComponentActivity) self).mSavedStateRegistryController = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.activity.ComponentActivity) self).mOnBackPressedDispatcher = o1;
                    o1 = ((api.androidx.activity.ComponentActivity) self).createFullyDrawnExecutor();
                    ((api.androidx.activity.ComponentActivity) self).mReportFullyDrawnExecutor = o1;
                    o2 = api.androidx.activity.FullyDrawnReporter.$allocate();
                    o3 = api.androidx.activity.b.$allocate();
                    ((api.androidx.activity.b) o3).$init(self);
                    ((api.androidx.activity.FullyDrawnReporter) o2).$init(o1, o3);
                    ((api.androidx.activity.ComponentActivity) self).mFullyDrawnReporter = o2;
                    o1 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicInteger) o1).$init();
                    ((api.androidx.activity.ComponentActivity) self).mNextLocalRequestCode = o1;
                    o1 = api.androidx.activity.ComponentActivity$1.$allocate();
                    ((api.androidx.activity.ComponentActivity$1) o1).$init(self);
                    ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry = o1;
                    o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
                    ((api.androidx.activity.ComponentActivity) self).mOnConfigurationChangedListeners = o1;
                    o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
                    ((api.androidx.activity.ComponentActivity) self).mOnTrimMemoryListeners = o1;
                    o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
                    ((api.androidx.activity.ComponentActivity) self).mOnNewIntentListeners = o1;
                    o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
                    ((api.androidx.activity.ComponentActivity) self).mOnMultiWindowModeChangedListeners = o1;
                    o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
                    ((api.androidx.activity.ComponentActivity) self).mOnPictureInPictureModeChangedListeners = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnMultiWindowModeChanged = i1;
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnPictureInPictureModeChanged = i1;
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    o2 = api.androidx.activity.ComponentActivity$2.$allocate();
                    ((api.androidx.activity.ComponentActivity$2) o2).$init(self);
                    ((api.androidx.lifecycle.Lifecycle) o1).addObserver(o2);
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    o2 = api.androidx.activity.ComponentActivity$3.$allocate();
                    ((api.androidx.activity.ComponentActivity$3) o2).$init(self);
                    ((api.androidx.lifecycle.Lifecycle) o1).addObserver(o2);
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    o2 = api.androidx.activity.ComponentActivity$4.$allocate();
                    ((api.androidx.activity.ComponentActivity$4) o2).$init(self);
                    ((api.androidx.lifecycle.Lifecycle) o1).addObserver(o2);
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performAttach();
                    api.androidx.lifecycle.SavedStateHandleSupport.enableSavedStateHandles(self);
                    o0 = ((api.androidx.activity.ComponentActivity) self).getSavedStateRegistry();
                    o1 = api.androidx.activity.c.$allocate();
                    ((api.androidx.activity.c) o1).$init(self);
                    o2 = "android:support:activity-result";
                    ((api.androidx.savedstate.SavedStateRegistry) o0).registerSavedStateProvider(o2, o1);
                    o0 = api.androidx.activity.d.$allocate();
                    ((api.androidx.activity.d) o0).$init(self);
                    ((api.androidx.activity.ComponentActivity) self).addOnContextAvailableListener(o0);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "getLifecycle() returned null in ComponentActivity\'s constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.androidx.activity.ComponentActivity) self).$init();
        ((api.androidx.activity.ComponentActivity) self).mContentLayoutId = arg1;
        return;
    }

    /** access$001(Landroidx/activity/ComponentActivity;)V */
    public static void access$001(Object arg1) throws Throwable {
        ((api.android.app.Activity) arg1).$parent$onBackPressed();
        return;
    }

    /** access$100(Landroidx/activity/ComponentActivity;)Landroidx/activity/OnBackPressedDispatcher; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.activity.ComponentActivity) arg1).mOnBackPressedDispatcher;
        return arg1;
    }

    /** c(Landroidx/activity/ComponentActivity;Landroid/content/Context;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.ComponentActivity) arg1).lambda$new$2(arg2);
        return;
    }

    /** createFullyDrawnExecutor()Landroidx/activity/ComponentActivity$ReportFullyDrawnExecutor; */
    public static Object createFullyDrawnExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.activity.ComponentActivity$ReportFullyDrawnExecutorApi16Impl.$allocate();
        ((api.androidx.activity.ComponentActivity$ReportFullyDrawnExecutorApi16Impl) o0).$init(self);
        return o0;
    }

    /** d(Landroidx/activity/ComponentActivity;)Landroid/os/Bundle; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.androidx.activity.ComponentActivity) arg1).lambda$new$1();
        return arg1;
    }

    /** e(Landroidx/activity/ComponentActivity;)Lm6/E; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.androidx.activity.ComponentActivity) arg1).lambda$new$0();
        return arg1;
    }

    /** lambda$new$0()Lm6/E; */
    public static Object lambda$new$0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.activity.ComponentActivity) self).reportFullyDrawn();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** lambda$new$1()Landroid/os/Bundle; */
    public static Object lambda$new$1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry;
        ((api.androidx.activity.result.ActivityResultRegistry) o1).onSaveInstanceState(o0);
        return o0;
    }

    /** lambda$new$2(Landroid/content/Context;)V */
    public static void lambda$new$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.activity.ComponentActivity) self).getSavedStateRegistry();
                    o0 = "android:support:activity-result";
                    arg1 = ((api.androidx.savedstate.SavedStateRegistry) arg1).consumeRestoredStateForKey(o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry;
                    ((api.androidx.activity.result.ActivityResultRegistry) o0).onRestoreInstanceState(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addContentView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.activity.ComponentActivity) self).mReportFullyDrawnExecutor;
        o1 = ((api.android.app.Activity) self).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        ((api.androidx.activity.ComponentActivity$ReportFullyDrawnExecutor) o0).viewCreated(o1);
        ((api.android.app.Activity) self).$parent$addContentView(arg1, arg2);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void addMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).addMenuProvider(arg1);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;)V */
    public static void addMenuProvider$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).addMenuProvider(arg1, arg2);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;)V */
    public static void addMenuProvider$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).addMenuProvider(arg1, arg2, arg3);
        return;
    }

    /** addOnConfigurationChangedListener(Landroidx/core/util/Consumer;)V */
    public static void addOnConfigurationChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnConfigurationChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** addOnContextAvailableListener(Landroidx/activity/contextaware/OnContextAvailableListener;)V */
    public static void addOnContextAvailableListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mContextAwareHelper;
        ((api.androidx.activity.contextaware.ContextAwareHelper) o0).addOnContextAvailableListener(arg1);
        return;
    }

    /** addOnMultiWindowModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void addOnMultiWindowModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnMultiWindowModeChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** addOnNewIntentListener(Landroidx/core/util/Consumer;)V */
    public static void addOnNewIntentListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnNewIntentListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** addOnPictureInPictureModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void addOnPictureInPictureModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnPictureInPictureModeChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** addOnTrimMemoryListener(Landroidx/core/util/Consumer;)V */
    public static void addOnTrimMemoryListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnTrimMemoryListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
        return;
    }

    /** ensureViewModelStore()V */
    public static void ensureViewModelStore(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mViewModelStore;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.app.Activity) self).getLastNonConfigurationInstance();
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.ComponentActivity$NonConfigurationInstances.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.activity.ComponentActivity$NonConfigurationInstances) o0).viewModelStore;
                    ((api.androidx.activity.ComponentActivity) self).mViewModelStore = o0;
                case 3:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mViewModelStore;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.lifecycle.ViewModelStore.$allocate();
                    ((api.androidx.lifecycle.ViewModelStore) o0).$init();
                    ((api.androidx.activity.ComponentActivity) self).mViewModelStore = o0;
                case 5:
                    return;
            }
        }
    }

    /** getActivityResultRegistry()Landroidx/activity/result/ActivityResultRegistry; */
    public static Object getActivityResultRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry;
        return o0;
    }

    /** getDefaultViewModelCreationExtras()Landroidx/lifecycle/viewmodel/CreationExtras; */
    public static Object getDefaultViewModelCreationExtras(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.viewmodel.MutableCreationExtras.$allocate();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).$init();
                    o1 = ((api.android.app.Activity) self).getApplication();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
                    o2 = ((api.android.app.Activity) self).getApplication();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, o2);
                case 2:
                    o1 = api.androidx.lifecycle.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, self);
                    o1 = api.androidx.lifecycle.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY;
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, self);
                    o1 = ((api.android.app.Activity) self).getIntent();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.android.app.Activity) self).getIntent();
                    o1 = ((api.android.content.Intent) o1).getExtras();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.lifecycle.SavedStateHandleSupport.DEFAULT_ARGS_KEY;
                    o2 = ((api.android.app.Activity) self).getIntent();
                    o2 = ((api.android.content.Intent) o2).getExtras();
                    ((api.androidx.lifecycle.viewmodel.MutableCreationExtras) o0).set(o1, o2);
                case 5:
                    return o0;
            }
        }
    }

    /** getDefaultViewModelProviderFactory()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object getDefaultViewModelProviderFactory(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mDefaultFactory;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.SavedStateViewModelFactory.$allocate();
                    o1 = ((api.android.app.Activity) self).getApplication();
                    o2 = ((api.android.app.Activity) self).getIntent();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.app.Activity) self).getIntent();
                    o2 = ((api.android.content.Intent) o2).getExtras();
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    ((api.androidx.lifecycle.SavedStateViewModelFactory) o0).$init(o1, self, o2);
                    ((api.androidx.activity.ComponentActivity) self).mDefaultFactory = o0;
                case 5:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mDefaultFactory;
                    return o0;
            }
        }
    }

    /** getFullyDrawnReporter()Landroidx/activity/FullyDrawnReporter; */
    public static Object getFullyDrawnReporter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mFullyDrawnReporter;
        return o0;
    }

    /** getLastCustomNonConfigurationInstance()Ljava/lang/Object; */
    public static Object getLastCustomNonConfigurationInstance(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getLastNonConfigurationInstance();
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.ComponentActivity$NonConfigurationInstances.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.activity.ComponentActivity$NonConfigurationInstances) o0).custom;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getLifecycle()Landroidx/lifecycle/Lifecycle; */
    public static Object getLifecycle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mLifecycleRegistry;
        return o0;
    }

    /** getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher; */
    public static Object getOnBackPressedDispatcher(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnBackPressedDispatcher;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.activity.OnBackPressedDispatcher.$allocate();
                    o1 = api.androidx.activity.ComponentActivity$5.$allocate();
                    ((api.androidx.activity.ComponentActivity$5) o1).$init(self);
                    ((api.androidx.activity.OnBackPressedDispatcher) o0).$init(o1);
                    ((api.androidx.activity.ComponentActivity) self).mOnBackPressedDispatcher = o0;
                    o0 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    o1 = api.androidx.activity.ComponentActivity$6.$allocate();
                    ((api.androidx.activity.ComponentActivity$6) o1).$init(self);
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(o1);
                case 2:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnBackPressedDispatcher;
                    return o0;
            }
        }
    }

    /** getSavedStateRegistry()Landroidx/savedstate/SavedStateRegistry; */
    public static Object getSavedStateRegistry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mSavedStateRegistryController;
        o0 = ((api.androidx.savedstate.SavedStateRegistryController) o0).getSavedStateRegistry();
        return o0;
    }

    /** getViewModelStore()Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getApplication();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.activity.ComponentActivity) self).ensureViewModelStore();
                    o0 = ((api.androidx.activity.ComponentActivity) self).mViewModelStore;
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Your activity is not yet attached to the Application instance. You can\'t request ViewModel before onCreate call.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** initializeViewTreeOwners()V */
    public static void initializeViewTreeOwners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.app.Activity) self).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.androidx.lifecycle.ViewTreeLifecycleOwner.set(o0, self);
        o0 = ((api.android.app.Activity) self).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.androidx.lifecycle.ViewTreeViewModelStoreOwner.set(o0, self);
        o0 = ((api.android.app.Activity) self).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(o0, self);
        o0 = ((api.android.app.Activity) self).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.androidx.activity.ViewTreeOnBackPressedDispatcherOwner.set(o0, self);
        o0 = ((api.android.app.Activity) self).getWindow();
        o0 = ((api.android.view.Window) o0).getDecorView();
        api.androidx.activity.ViewTreeFullyDrawnReporterOwner.set(o0, self);
        return;
    }

    /** invalidateMenu()V */
    public static void invalidateMenu(Object self) throws Throwable {
        ((api.android.app.Activity) self).invalidateOptionsMenu();
        return;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry;
                    i0 = ((api.androidx.activity.result.ActivityResultRegistry) o0).dispatchResult(arg1, arg2, arg3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).$parent$onActivityResult(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** onBackPressed()V */
    public static void onBackPressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
        ((api.androidx.activity.OnBackPressedDispatcher) o0).onBackPressed();
        return;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) self).$parent$onConfigurationChanged(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnConfigurationChangedListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    ((api.androidx.core.util.Consumer) o1).accept(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mSavedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performRestore(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).mContextAwareHelper;
                    ((api.androidx.activity.contextaware.ContextAwareHelper) o0).dispatchOnContextAvailable(self);
                    ((api.androidx.core.app.ComponentActivity) self).onCreate(arg1);
                    api.androidx.lifecycle.ReportFragment.injectIfNeededIn(self);
                    iA1 = ((api.androidx.activity.ComponentActivity) self).mContentLayoutId;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.activity.ComponentActivity) self).setContentView(iA1);
                case 2:
                    return;
            }
        }
    }

    /** onCreatePanelMenu(ILandroid/view/Menu;)Z */
    public static int onCreatePanelMenu(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).$parent$onCreatePanelMenu(arg1, arg2);
                    oA1 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
                    o0 = ((api.android.app.Activity) self).getMenuInflater();
                    ((api.androidx.core.view.MenuHostHelper) oA1).onCreateMenu(arg2, o0);
                case 2:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** onMenuItemSelected(ILandroid/view/MenuItem;)Z */
    public static int onMenuItemSelected(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.app.Activity) self).$parent$onMenuItemSelected(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
                    arg1 = ((api.androidx.core.view.MenuHostHelper) oA1).onMenuItemSelected(arg2);
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onMultiWindowModeChanged(Z)V */
    public static void onMultiWindowModeChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.activity.ComponentActivity) self).mDispatchingOnMultiWindowModeChanged;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnMultiWindowModeChangedListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    o2 = api.androidx.core.app.MultiWindowModeChangedInfo.$allocate();
                    ((api.androidx.core.app.MultiWindowModeChangedInfo) o2).$init(arg1);
                    ((api.androidx.core.util.Consumer) o1).accept(o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V */
    public static void onMultiWindowModeChanged$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnMultiWindowModeChanged = i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.android.app.Activity) self).$parent$onMultiWindowModeChanged(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnMultiWindowModeChanged = i0;
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnMultiWindowModeChangedListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    o2 = api.androidx.core.app.MultiWindowModeChangedInfo.$allocate();
                    ((api.androidx.core.app.MultiWindowModeChangedInfo) o2).$init(arg1, arg2);
                    ((api.androidx.core.util.Consumer) o1).accept(o2);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    oA1 = caughtError;
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnMultiWindowModeChanged = i0;
                    throw (Throwable) oA1;
            }
        }
    }

    /** onNewIntent(Landroid/content/Intent;)V */
    public static void onNewIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) self).$parent$onNewIntent(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnNewIntentListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    ((api.androidx.core.util.Consumer) o1).accept(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onPanelClosed(ILandroid/view/Menu;)V */
    public static void onPanelClosed(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).onMenuClosed(arg2);
        ((api.android.app.Activity) self).$parent$onPanelClosed(arg1, arg2);
        return;
    }

    /** onPictureInPictureModeChanged(Z)V */
    public static void onPictureInPictureModeChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.activity.ComponentActivity) self).mDispatchingOnPictureInPictureModeChanged;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnPictureInPictureModeChangedListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    o2 = api.androidx.core.app.PictureInPictureModeChangedInfo.$allocate();
                    ((api.androidx.core.app.PictureInPictureModeChangedInfo) o2).$init(arg1);
                    ((api.androidx.core.util.Consumer) o1).accept(o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V */
    public static void onPictureInPictureModeChanged$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnPictureInPictureModeChanged = i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.android.app.Activity) self).$parent$onPictureInPictureModeChanged(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnPictureInPictureModeChanged = i0;
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnPictureInPictureModeChangedListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    o2 = api.androidx.core.app.PictureInPictureModeChangedInfo.$allocate();
                    ((api.androidx.core.app.PictureInPictureModeChangedInfo) o2).$init(arg1, arg2);
                    ((api.androidx.core.util.Consumer) o1).accept(o2);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    oA1 = caughtError;
                    ((api.androidx.activity.ComponentActivity) self).mDispatchingOnPictureInPictureModeChanged = i0;
                    throw (Throwable) oA1;
            }
        }
    }

    /** onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z */
    public static int onPreparePanel(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).$parent$onPreparePanel(arg1, arg2, arg3);
                    oA1 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
                    ((api.androidx.core.view.MenuHostHelper) oA1).onPrepareMenu(arg3);
                case 2:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry;
                    o1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o1).$init();
                    o2 = "androidx.activity.result.contract.extra.PERMISSIONS";
                    o1 = ((api.android.content.Intent) o1).putExtra$3(o2, arg2);
                    o2 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";
                    o1 = ((api.android.content.Intent) o1).putExtra$4(o2, arg3);
                    i2 = -1;
                    i0 = ((api.androidx.activity.result.ActivityResultRegistry) o0).dispatchResult(arg1, i2, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).$parent$onRequestPermissionsResult(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** onRetainCustomNonConfigurationInstance()Ljava/lang/Object; */
    public static Object onRetainCustomNonConfigurationInstance(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onRetainNonConfigurationInstance()Ljava/lang/Object; */
    public static Object onRetainNonConfigurationInstance(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).onRetainCustomNonConfigurationInstance();
                    o1 = ((api.androidx.activity.ComponentActivity) self).mViewModelStore;
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o2 = ((api.android.app.Activity) self).getLastNonConfigurationInstance();
                    o2 = bridge.Runtime.cast(o2, api.androidx.activity.ComponentActivity$NonConfigurationInstances.class);
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.activity.ComponentActivity$NonConfigurationInstances) o2).viewModelStore;
                case 3:
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 6:
                    o2 = api.androidx.activity.ComponentActivity$NonConfigurationInstances.$allocate();
                    ((api.androidx.activity.ComponentActivity$NonConfigurationInstances) o2).$init();
                    ((api.androidx.activity.ComponentActivity$NonConfigurationInstances) o2).custom = o0;
                    ((api.androidx.activity.ComponentActivity$NonConfigurationInstances) o2).viewModelStore = o1;
                    return o2;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    i1 = (o0 instanceof api.androidx.lifecycle.LifecycleRegistry ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleRegistry.class);
                    o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    ((api.androidx.lifecycle.LifecycleRegistry) o0).setCurrentState(o1);
                case 2:
                    ((api.androidx.core.app.ComponentActivity) self).onSaveInstanceState(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).mSavedStateRegistryController;
                    ((api.androidx.savedstate.SavedStateRegistryController) o0).performSave(arg1);
                    return;
            }
        }
    }

    /** onTrimMemory(I)V */
    public static void onTrimMemory(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) self).$parent$onTrimMemory(arg1);
                    o0 = ((api.androidx.activity.ComponentActivity) self).mOnTrimMemoryListeners;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    o2 = api.java.lang.Integer.valueOf(arg1);
                    ((api.androidx.core.util.Consumer) o1).accept(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** peekAvailableContext()Landroid/content/Context; */
    public static Object peekAvailableContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mContextAwareHelper;
        o0 = ((api.androidx.activity.contextaware.ContextAwareHelper) o0).peekAvailableContext();
        return o0;
    }

    /** registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object registerForActivityResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mActivityResultRegistry;
        arg1 = ((api.androidx.activity.ComponentActivity) self).registerForActivityResult(arg1, o0, arg2);
        return arg1;
    }

    /** registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultRegistry;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object registerForActivityResult$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "activity_rq#";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.activity.ComponentActivity) self).mNextLocalRequestCode;
        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).getAndIncrement();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.androidx.activity.result.ActivityResultRegistry) arg2).register(o0, self, arg1, arg3);
        return arg1;
    }

    /** removeMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void removeMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).removeMenuProvider(arg1);
        return;
    }

    /** removeOnConfigurationChangedListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnConfigurationChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnConfigurationChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }

    /** removeOnContextAvailableListener(Landroidx/activity/contextaware/OnContextAvailableListener;)V */
    public static void removeOnContextAvailableListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mContextAwareHelper;
        ((api.androidx.activity.contextaware.ContextAwareHelper) o0).removeOnContextAvailableListener(arg1);
        return;
    }

    /** removeOnMultiWindowModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnMultiWindowModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnMultiWindowModeChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }

    /** removeOnNewIntentListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnNewIntentListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnNewIntentListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }

    /** removeOnPictureInPictureModeChangedListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnPictureInPictureModeChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnPictureInPictureModeChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }

    /** removeOnTrimMemoryListener(Landroidx/core/util/Consumer;)V */
    public static void removeOnTrimMemoryListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).mOnTrimMemoryListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
        return;
    }

    /** reportFullyDrawn()V */
    public static void reportFullyDrawn(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = api.androidx.tracing.Trace.isEnabled();
                        if (i0 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = "reportFullyDrawn() for ComponentActivity";
                        api.androidx.tracing.Trace.beginSection(o0);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        ((api.android.app.Activity) self).$parent$reportFullyDrawn();
                        o0 = ((api.androidx.activity.ComponentActivity) self).mFullyDrawnReporter;
                        ((api.androidx.activity.FullyDrawnReporter) o0).fullyDrawnReported();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    api.androidx.tracing.Trace.endSection();
                    return;
                case 5:
                    api.androidx.tracing.Trace.endSection();
                    throw (Throwable) o0;
            }
        }
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.activity.ComponentActivity) self).mReportFullyDrawnExecutor;
        o1 = ((api.android.app.Activity) self).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        ((api.androidx.activity.ComponentActivity$ReportFullyDrawnExecutor) o0).viewCreated(o1);
        ((api.android.app.Activity) self).$parent$setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.activity.ComponentActivity) self).mReportFullyDrawnExecutor;
        o1 = ((api.android.app.Activity) self).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        ((api.androidx.activity.ComponentActivity$ReportFullyDrawnExecutor) o0).viewCreated(o1);
        ((api.android.app.Activity) self).$parent$setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.activity.ComponentActivity) self).mReportFullyDrawnExecutor;
        o1 = ((api.android.app.Activity) self).getWindow();
        o1 = ((api.android.view.Window) o1).getDecorView();
        ((api.androidx.activity.ComponentActivity$ReportFullyDrawnExecutor) o0).viewCreated(o1);
        ((api.android.app.Activity) self).$parent$setContentView(arg1, arg2);
        return;
    }

    /** startActivityForResult(Landroid/content/Intent;I)V */
    public static void startActivityForResult(Object self, Object arg1, int arg2) throws Throwable {
        ((api.android.app.Activity) self).$parent$startActivityForResult(arg1, arg2);
        return;
    }

    /** startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V */
    public static void startActivityForResult$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.android.app.Activity) self).$parent$startActivityForResult(arg1, arg2, arg3);
        return;
    }

    /** startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V */
    public static void startIntentSenderForResult(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        ((api.android.app.Activity) self).$parent$startIntentSenderForResult(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V */
    public static void startIntentSenderForResult$2(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        ((api.android.app.Activity) self).$parent$startIntentSenderForResult(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }
}
