package lowered.androidx.navigation;

/** NavController.kt (androidx.navigation.NavController) */
public final class NavController {
    /** Landroidx/navigation/NavController$Companion; */
    public static Object Companion;
    public static final String KEY_BACK_STACK = "android-support-nav:controller:backStack";
    public static final String KEY_BACK_STACK_DEST_IDS = "android-support-nav:controller:backStackDestIds";
    public static final String KEY_BACK_STACK_IDS = "android-support-nav:controller:backStackIds";
    public static final String KEY_BACK_STACK_STATES_IDS = "android-support-nav:controller:backStackStates";
    public static final String KEY_BACK_STACK_STATES_PREFIX = "android-support-nav:controller:backStackStates:";
    public static final String KEY_DEEP_LINK_ARGS = "android-support-nav:controller:deepLinkArgs";
    public static final String KEY_DEEP_LINK_EXTRAS = "android-support-nav:controller:deepLinkExtras";
    public static final String KEY_DEEP_LINK_HANDLED = "android-support-nav:controller:deepLinkHandled";
    public static final String KEY_DEEP_LINK_IDS = "android-support-nav:controller:deepLinkIds";
    public static final String KEY_DEEP_LINK_INTENT = "android-support-nav:controller:deepLinkIntent";
    public static final String KEY_NAVIGATOR_STATE = "android-support-nav:controller:navigatorState";
    public static final String KEY_NAVIGATOR_STATE_NAMES = "android-support-nav:controller:navigatorState:names";
    public static final String TAG = "NavController";
    public static boolean deepLinkSaveState;
    /** LS8/o; */
    public Object _currentBackStack;
    /** LS8/n; */
    public Object _currentBackStackEntryFlow;
    /** Landroidx/navigation/NavGraph; */
    public Object _graph;
    /** Landroidx/navigation/NavigatorProvider; */
    public Object _navigatorProvider;
    /** LS8/o; */
    public Object _visibleEntries;
    /** Landroid/app/Activity; */
    public Object activity;
    /** Lkotlin/jvm/functions/Function1; */
    public Object addToBackStackHandler;
    /** Lf7/h; */
    public Object backQueue;
    /** Ljava/util/List; */
    public Object backStackEntriesToDispatch;
    /** Ljava/util/Map; */
    public Object backStackMap;
    /** Ljava/util/Map; */
    public Object backStackStates;
    /** [Landroid/os/Parcelable; */
    public Object[] backStackToRestore;
    /** Ljava/util/Map; */
    public Object childToParentEntries;
    /** Landroid/content/Context; */
    public Object context;
    /** LS8/w; */
    public Object currentBackStack;
    /** LS8/e; */
    public Object currentBackStackEntryFlow;
    public boolean deepLinkHandled;
    public int dispatchReentrantCount;
    public boolean enableOnBackPressedCallback;
    /** Ljava/util/Map; */
    public Object entrySavedState;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object hostLifecycleState;
    /** Landroidx/navigation/NavInflater; */
    public Object inflater;
    /** Landroidx/lifecycle/LifecycleObserver; */
    public Object lifecycleObserver;
    /** Landroidx/lifecycle/LifecycleOwner; */
    public Object lifecycleOwner;
    /** Le7/g; */
    public Object navInflater;
    /** Ljava/util/Map; */
    public Object navigatorState;
    /** Landroid/os/Bundle; */
    public Object navigatorStateToRestore;
    /** Landroidx/activity/OnBackPressedCallback; */
    public Object onBackPressedCallback;
    /** Landroidx/activity/OnBackPressedDispatcher; */
    public Object onBackPressedDispatcher;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object onDestinationChangedListeners;
    /** Ljava/util/Map; */
    public Object parentToChildCount;
    /** Lkotlin/jvm/functions/Function1; */
    public Object popFromBackStackHandler;
    /** Landroidx/navigation/NavControllerViewModel; */
    public Object viewModel;
    /** LS8/w; */
    public Object visibleEntries;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.androidx.navigation.NavController$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavController$Companion) o0).$init(o1);
        api.androidx.navigation.NavController.Companion = o0;
        i0 = 1;
        api.androidx.navigation.NavController.deepLinkSaveState = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.navigation.NavController) self).context = context;
                    o0 = api.androidx.navigation.NavController$activity$1.INSTANCE;
                    context = api.M8.k.h(context, o0);
                    context = ((api.M8.Sequence) context).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) context).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) context).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.content.Context.class);
                    i2 = (o2 instanceof api.android.app.Activity ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    ((api.androidx.navigation.NavController) self).activity = o0;
                    context = api.f7.ArrayDeque.$allocate();
                    ((api.f7.ArrayDeque) context).$init();
                    ((api.androidx.navigation.NavController) self).backQueue = context;
                    context = api.f7.q.m();
                    context = api.S8.StateFlow$y.a(context);
                    ((api.androidx.navigation.NavController) self)._currentBackStack = context;
                    context = api.S8.g.b(context);
                    ((api.androidx.navigation.NavController) self).currentBackStack = context;
                    context = api.f7.q.m();
                    context = api.S8.StateFlow$y.a(context);
                    ((api.androidx.navigation.NavController) self)._visibleEntries = context;
                    context = api.S8.g.b(context);
                    ((api.androidx.navigation.NavController) self).visibleEntries = context;
                    context = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) context).$init();
                    ((api.androidx.navigation.NavController) self).childToParentEntries = context;
                    context = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) context).$init();
                    ((api.androidx.navigation.NavController) self).parentToChildCount = context;
                    context = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) context).$init();
                    ((api.androidx.navigation.NavController) self).backStackMap = context;
                    context = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) context).$init();
                    ((api.androidx.navigation.NavController) self).backStackStates = context;
                    context = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) context).$init();
                    ((api.androidx.navigation.NavController) self).onDestinationChangedListeners = context;
                    context = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    ((api.androidx.navigation.NavController) self).hostLifecycleState = context;
                    context = api.androidx.navigation.a.$allocate();
                    ((api.androidx.navigation.a) context).$init(self);
                    ((api.androidx.navigation.NavController) self).lifecycleObserver = context;
                    context = api.androidx.navigation.NavController$onBackPressedCallback$1.$allocate();
                    ((api.androidx.navigation.NavController$onBackPressedCallback$1) context).$init(self);
                    ((api.androidx.navigation.NavController) self).onBackPressedCallback = context;
                    iA1 = 1;
                    ((api.androidx.navigation.NavController) self).enableOnBackPressedCallback = iA1;
                    o0 = api.androidx.navigation.NavigatorProvider.$allocate();
                    ((api.androidx.navigation.NavigatorProvider) o0).$init();
                    ((api.androidx.navigation.NavController) self)._navigatorProvider = o0;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.androidx.navigation.NavController) self).navigatorState = o0;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.androidx.navigation.NavController) self).entrySavedState = o0;
                    o0 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o2 = api.androidx.navigation.NavGraphNavigator.$allocate();
                    ((api.androidx.navigation.NavGraphNavigator) o2).$init(o0);
                    ((api.androidx.navigation.NavigatorProvider) o0).addNavigator(o2);
                    o0 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o2 = api.androidx.navigation.ActivityNavigator.$allocate();
                    o3 = ((api.androidx.navigation.NavController) self).context;
                    ((api.androidx.navigation.ActivityNavigator) o2).$init(o3);
                    ((api.androidx.navigation.NavigatorProvider) o0).addNavigator(o2);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.navigation.NavController) self).backStackEntriesToDispatch = o0;
                    o0 = api.androidx.navigation.NavController$navInflater$2.$allocate();
                    ((api.androidx.navigation.NavController$navInflater$2) o0).$init(self);
                    o0 = api.e7.h.b(o0);
                    ((api.androidx.navigation.NavController) self).navInflater = o0;
                    o0 = api.R8.BufferOverflow.DROP_OLDEST;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    context = api.S8.SharedFlow$u.b(iA1, i3, o0, i2, o1);
                    ((api.androidx.navigation.NavController) self)._currentBackStackEntryFlow = context;
                    context = api.S8.g.a(context);
                    ((api.androidx.navigation.NavController) self).currentBackStackEntryFlow = context;
                    return;
            }
        }
    }

    /** a(Landroidx/navigation/NavController;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.navigation.NavController.lifecycleObserver$lambda$2(arg1, arg2, arg3);
        return;
    }

    /** access$addEntryToBackStack(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavBackStackEntry;Ljava/util/List;)V */
    public static void access$addEntryToBackStack(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.navigation.NavController) arg1).addEntryToBackStack(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$getAddToBackStackHandler$p(Landroidx/navigation/NavController;)Lkotlin/jvm/functions/Function1; */
    public static Object access$getAddToBackStackHandler$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).addToBackStackHandler;
        return arg1;
    }

    /** access$getBackQueue$p(Landroidx/navigation/NavController;)Lf7/h; */
    public static Object access$getBackQueue$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).backQueue;
        return arg1;
    }

    /** access$getBackStackMap$p(Landroidx/navigation/NavController;)Ljava/util/Map; */
    public static Object access$getBackStackMap$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).backStackMap;
        return arg1;
    }

    /** access$getDeepLinkSaveState$cp()Z */
    public static int access$getDeepLinkSaveState$cp() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.navigation.NavController.deepLinkSaveState;
        return i0;
    }

    /** access$getEntrySavedState$p(Landroidx/navigation/NavController;)Ljava/util/Map; */
    public static Object access$getEntrySavedState$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).entrySavedState;
        return arg1;
    }

    /** access$getInflater$p(Landroidx/navigation/NavController;)Landroidx/navigation/NavInflater; */
    public static Object access$getInflater$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).inflater;
        return arg1;
    }

    /** access$getNavigatorState$p(Landroidx/navigation/NavController;)Ljava/util/Map; */
    public static Object access$getNavigatorState$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).navigatorState;
        return arg1;
    }

    /** access$getPopFromBackStackHandler$p(Landroidx/navigation/NavController;)Lkotlin/jvm/functions/Function1; */
    public static Object access$getPopFromBackStackHandler$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).popFromBackStackHandler;
        return arg1;
    }

    /** access$getViewModel$p(Landroidx/navigation/NavController;)Landroidx/navigation/NavControllerViewModel; */
    public static Object access$getViewModel$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1).viewModel;
        return arg1;
    }

    /** access$get_currentBackStack$p(Landroidx/navigation/NavController;)LS8/o; */
    public static Object access$get_currentBackStack$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1)._currentBackStack;
        return arg1;
    }

    /** access$get_navigatorProvider$p(Landroidx/navigation/NavController;)Landroidx/navigation/NavigatorProvider; */
    public static Object access$get_navigatorProvider$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1)._navigatorProvider;
        return arg1;
    }

    /** access$get_visibleEntries$p(Landroidx/navigation/NavController;)LS8/o; */
    public static Object access$get_visibleEntries$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavController) arg1)._visibleEntries;
        return arg1;
    }

    /** access$popEntryFromBackStack(Landroidx/navigation/NavController;Landroidx/navigation/NavBackStackEntry;ZLf7/h;)V */
    public static void access$popEntryFromBackStack(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.androidx.navigation.NavController) arg1).popEntryFromBackStack(arg2, arg3, arg4);
        return;
    }

    /** access$setDeepLinkSaveState$cp(Z)V */
    public static void access$setDeepLinkSaveState$cp(int arg1) throws Throwable {
        api.androidx.navigation.NavController.deepLinkSaveState = arg1;
        return;
    }

    /** addEntryToBackStack(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavBackStackEntry;Ljava/util/List;)V */
    public static void addEntryToBackStack(Object self, Object node, Object finalArgs, Object backStackEntry, Object restoredEntries) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o30 = null, o31 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = node;
                    o15 = finalArgs;
                    o14 = backStackEntry;
                    o13 = restoredEntries;
                    o12 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getDestination();
                    i0 = (o12 instanceof api.androidx.navigation.FloatingWindow ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    i0 = (o0 instanceof api.androidx.navigation.FloatingWindow ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    i1 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i0 = api.androidx.navigation.NavController.popBackStackInternal$default(o0, i1, i2, i3, i4, o5);
                    if (i0 != 0) { block = 1; continue; }
                case 4:
                    o5 = api.f7.ArrayDeque.$allocate();
                    ((api.f7.ArrayDeque) o5).$init();
                    i0 = (o7 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    i4 = 1;
                    i18 = 0;
                    o18 = null;
                    if (i0 == 0) { block = 24; continue; }
                case 5:
                    o0 = o12;
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o3 = ((api.androidx.navigation.NavDestination) o0).getParent();
                    if (o3 == null) { block = 19; continue; }
                case 7:
                    i0 = ((api.java.util.List) restoredEntries).size();
                    o0 = ((api.java.util.List) o13).listIterator(i0);
                case 8:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = o18;
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    o8 = api.androidx.navigation.NavBackStackEntry.Companion;
                    o9 = ((api.androidx.navigation.NavController) o6).context;
                    o0 = ((api.androidx.navigation.NavController) self).getHostLifecycleState();
                    o1 = ((api.androidx.navigation.NavController) o6).viewModel;
                    i16 = 96;
                    i17 = 0;
                    o17 = null;
                    i2 = 0;
                    o2 = null;
                    i19 = 0;
                    o19 = null;
                    o10 = o3;
                    o11 = finalArgs;
                    o20 = o12;
                    o12 = o0;
                    o0 = o13;
                    o13 = o1;
                    o1 = o14;
                    o14 = o2;
                    o2 = o15;
                    o15 = o19;
                    o8 = api.androidx.navigation.NavBackStackEntry$Companion.create$default(o8, o9, o10, o11, o12, o13, o14, o15, i16, o17);
                    o31 = o8;
                    o8 = o1;
                    o1 = o31;
                    block = 15; continue;
                case 14:
                    o20 = o12;
                    o0 = o13;
                    o8 = o14;
                    o2 = o15;
                case 15:
                    ((api.f7.ArrayDeque) o5).addFirst(o1);
                    o1 = ((api.androidx.navigation.NavController) o6).backQueue;
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    o1 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o1 = ((api.f7.ArrayDeque) o1).l();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    if (o1 != o3) { block = 18; continue; }
                case 17:
                    o1 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o1 = ((api.f7.ArrayDeque) o1).l();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o13 = o0;
                    o0 = self;
                    o14 = o2;
                    i2 = i11;
                    o11 = o3;
                    o3 = o12;
                    i12 = i4;
                    i4 = i9;
                    o9 = o5;
                    o5 = o10;
                    api.androidx.navigation.NavController.popEntryFromBackStack$default(o0, o1, i2, o3, i4, o5);
                    block = 20; continue;
                case 18:
                    o13 = o0;
                    o14 = o2;
                    o11 = o3;
                    i12 = i4;
                    o9 = o5;
                    block = 20; continue;
                case 19:
                    o11 = o3;
                    o9 = o5;
                    o20 = o12;
                    o8 = o14;
                    o14 = o15;
                    i12 = i4;
                case 20:
                    if (o11 == null) { block = 25; continue; }
                case 21:
                    if (o11 != o7) { block = 23; continue; }
                case 22:
                    block = 25; continue;
                case 23:
                    o5 = o9;
                    o0 = o11;
                    i4 = i12;
                    o15 = o14;
                    o12 = o20;
                    o14 = o8;
                    block = 6; continue;
                case 24:
                    o9 = o5;
                    o20 = o12;
                    o8 = o14;
                    o14 = o15;
                    i12 = i4;
                case 25:
                    i0 = ((api.f7.ArrayDeque) o9).isEmpty();
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = o20;
                    block = 28; continue;
                case 27:
                    o0 = ((api.f7.ArrayDeque) o9).h();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                case 28:
                    if (o0 == null) { block = 43; continue; }
                case 29:
                    i1 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o1 = ((api.androidx.navigation.NavController) o6).findDestination(i1);
                    if (o1 == o0) { block = 43; continue; }
                case 30:
                    o0 = ((api.androidx.navigation.NavDestination) o0).getParent();
                    if (o0 == null) { block = 28; continue; }
                case 31:
                    if (o14 == null) { block = 34; continue; }
                case 32:
                    i1 = ((api.android.os.BaseBundle) finalArgs).isEmpty();
                    if (i1 != i12) { block = 34; continue; }
                case 33:
                    o15 = o18;
                    block = 35; continue;
                case 34:
                    o15 = o14;
                case 35:
                    i1 = ((api.java.util.List) restoredEntries).size();
                    o1 = ((api.java.util.List) o13).listIterator(i1);
                case 36:
                    i2 = ((api.java.util.ListIterator) o1).hasPrevious();
                    if (i2 == 0) { block = 39; continue; }
                case 37:
                    o2 = ((api.java.util.ListIterator) o1).previous();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getDestination();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o0);
                    if (i3 == 0) { block = 36; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    o2 = o18;
                case 40:
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    if (o2 != null) { block = 42; continue; }
                case 41:
                    o21 = api.androidx.navigation.NavBackStackEntry.Companion;
                    o1 = ((api.androidx.navigation.NavController) o6).context;
                    o24 = ((api.androidx.navigation.NavDestination) o0).addInDefaultArgs(o15);
                    o25 = ((api.androidx.navigation.NavController) self).getHostLifecycleState();
                    o2 = ((api.androidx.navigation.NavController) o6).viewModel;
                    i29 = 96;
                    i30 = 0;
                    o30 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o22 = o1;
                    o23 = o0;
                    o26 = o2;
                    o2 = api.androidx.navigation.NavBackStackEntry$Companion.create$default(o21, o22, o23, o24, o25, o26, o27, o28, i29, o30);
                case 42:
                    ((api.f7.ArrayDeque) o9).addFirst(o2);
                    block = 28; continue;
                case 43:
                    i0 = ((api.f7.ArrayDeque) o9).isEmpty();
                    if (i0 == 0) { block = 45; continue; }
                case 44:
                    o12 = o20;
                    block = 46; continue;
                case 45:
                    o0 = ((api.f7.ArrayDeque) o9).h();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o12 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                case 46:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 != 0) { block = 50; continue; }
                case 47:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    i0 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i0 == 0) { block = 50; continue; }
                case 48:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    o1 = "null cannot be cast to non-null type androidx.navigation.NavGraph";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavGraph.class);
                    i1 = ((api.androidx.navigation.NavDestination) o12).getId();
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.androidx.navigation.NavGraph) o0).findNode(i1, i2);
                    if (o0 != null) { block = 50; continue; }
                case 49:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    api.androidx.navigation.NavController.popEntryFromBackStack$default(o0, o1, i2, o3, i4, o5);
                    block = 46; continue;
                case 50:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 != null) { block = 52; continue; }
                case 51:
                    o0 = ((api.f7.ArrayDeque) o9).j();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                case 52:
                    if (o0 == null) { block = 54; continue; }
                case 53:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    block = 55; continue;
                case 54:
                    o0 = o18;
                case 55:
                    o1 = ((api.androidx.navigation.NavController) o6)._graph;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 63; continue; }
                case 56:
                    i0 = ((api.java.util.List) restoredEntries).size();
                    o0 = ((api.java.util.List) o13).listIterator(i0);
                case 57:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 60; continue; }
                case 58:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    o3 = ((api.androidx.navigation.NavController) o6)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 57; continue; }
                case 59:
                    o18 = o1;
                case 60:
                    o18 = bridge.Runtime.cast(o18, api.androidx.navigation.NavBackStackEntry.class);
                    if (o18 != null) { block = 62; continue; }
                case 61:
                    o19 = api.androidx.navigation.NavBackStackEntry.Companion;
                    o0 = ((api.androidx.navigation.NavController) o6).context;
                    o1 = ((api.androidx.navigation.NavController) o6)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o2 = ((api.androidx.navigation.NavController) o6)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o22 = ((api.androidx.navigation.NavDestination) o2).addInDefaultArgs(o14);
                    o23 = ((api.androidx.navigation.NavController) self).getHostLifecycleState();
                    o2 = ((api.androidx.navigation.NavController) o6).viewModel;
                    i27 = 96;
                    i28 = 0;
                    o28 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o20 = o0;
                    o21 = o1;
                    o24 = o2;
                    o18 = api.androidx.navigation.NavBackStackEntry$Companion.create$default(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                case 62:
                    o0 = o18;
                    ((api.f7.ArrayDeque) o9).addFirst(o0);
                case 63:
                    o0 = ((api.java.lang.Iterable) o9).iterator();
                case 64:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 68; continue; }
                case 65:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavController) o6)._navigatorProvider;
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    o3 = ((api.androidx.navigation.NavDestination) o3).getNavigatorName();
                    o2 = ((api.androidx.navigation.NavigatorProvider) o2).getNavigator2(o3);
                    o3 = ((api.androidx.navigation.NavController) o6).navigatorState;
                    o2 = ((api.java.util.Map) o3).get(o2);
                    if (o2 == null) { block = 67; continue; }
                case 66:
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o2).addInternal(o1);
                    block = 64; continue;
                case 67:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "NavigatorBackStack for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDestination) node).getNavigatorName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " should already be created";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 68:
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    ((api.f7.ArrayDeque) o0).addAll(o9);
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    ((api.f7.ArrayDeque) o0).add(o8);
                    o0 = api.f7.q.I0(o9, o8);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 69:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 72; continue; }
                case 70:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    o2 = ((api.androidx.navigation.NavDestination) o2).getParent();
                    if (o2 == null) { block = 69; continue; }
                case 71:
                    i2 = ((api.androidx.navigation.NavDestination) o2).getId();
                    o2 = ((api.androidx.navigation.NavController) o6).getBackStackEntry(i2);
                    ((api.androidx.navigation.NavController) o6).linkChildToParent(o1, o2);
                    block = 69; continue;
                case 72:
                    return;
            }
        }
    }

    /** addEntryToBackStack$default(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavBackStackEntry;Ljava/util/List;ILjava/lang/Object;)V */
    public static void addEntryToBackStack$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg7 != null) { block = 4; continue; }
                case 1:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 3; continue; }
                case 2:
                    arg5 = api.f7.q.m();
                case 3:
                    ((api.androidx.navigation.NavController) arg1).addEntryToBackStack(arg2, arg3, arg4, arg5);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: addEntryToBackStack";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** clearBackStackInternal(I)Z */
    public static int clearBackStackInternal(Object self, int destinationId) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavigatorState) o1).setIsNavigating(i2);
                    block = 1; continue;
                case 3:
                    o0 = api.androidx.navigation.NavController$clearBackStackInternal$restored$1.INSTANCE;
                    o0 = api.androidx.navigation.NavOptionsBuilderKt.navOptions(o0);
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.androidx.navigation.NavController) self).restoreStateInternal(destinationId, o1, o0, o1);
                    o1 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavigatorState) o3).setIsNavigating(i4);
                    block = 4; continue;
                case 6:
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    destinationId = ((api.androidx.navigation.NavController) self).popBackStackInternal(destinationId, i2, i4);
                    if (destinationId == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = i4;
                case 10:
                    return i2;
            }
        }
    }

    /** clearBackStackInternal(Ljava/lang/String;)Z */
    public static int clearBackStackInternal2(Object self, Object route) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavigatorState) o1).setIsNavigating(i2);
                    block = 1; continue;
                case 3:
                    i0 = ((api.androidx.navigation.NavController) self).restoreStateInternal(route);
                    o1 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavigatorState) o3).setIsNavigating(i4);
                    block = 4; continue;
                case 6:
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    iA1 = ((api.androidx.navigation.NavController) self).popBackStackInternal(route, i2, i4);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = i4;
                case 10:
                    return i2;
            }
        }
    }

    /** dispatchOnDestinationChanged()Z */
    public static int dispatchOnDestinationChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    i0 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.androidx.navigation.NavController.popEntryFromBackStack$default(o1, o2, i3, o4, i5, o6);
                    block = 0; continue;
                case 3:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).m();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.navigation.NavController) self).backStackEntriesToDispatch;
                    ((api.java.util.Collection) o1).add(o0);
                case 5:
                    i1 = ((api.androidx.navigation.NavController) self).dispatchReentrantCount;
                    i2 = 1;
                    i1 = i1 + i2;
                    ((api.androidx.navigation.NavController) self).dispatchReentrantCount = i1;
                    ((api.androidx.navigation.NavController) self).updateBackStackLifecycle();
                    i1 = ((api.androidx.navigation.NavController) self).dispatchReentrantCount;
                    i1 = i1 + -1;
                    ((api.androidx.navigation.NavController) self).dispatchReentrantCount = i1;
                    if (i1 != 0) { block = 13; continue; }
                case 6:
                    o1 = ((api.androidx.navigation.NavController) self).backStackEntriesToDispatch;
                    o1 = api.f7.q.b1(o1);
                    o3 = ((api.androidx.navigation.NavController) self).backStackEntriesToDispatch;
                    ((api.java.util.List) o3).clear();
                    o1 = ((api.java.util.List) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o4 = ((api.androidx.navigation.NavController) self).onDestinationChangedListeners;
                    o4 = ((api.java.util.concurrent.CopyOnWriteArrayList) o4).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavController$OnDestinationChangedListener.class);
                    o6 = ((api.androidx.navigation.NavBackStackEntry) o3).getDestination();
                    o7 = ((api.androidx.navigation.NavBackStackEntry) o3).getArguments();
                    ((api.androidx.navigation.NavController$OnDestinationChangedListener) o5).onDestinationChanged(self, o6, o7);
                    block = 9; continue;
                case 11:
                    o4 = ((api.androidx.navigation.NavController) self)._currentBackStackEntryFlow;
                    ((api.S8.SharedFlow$n) o4).a(o3);
                    block = 7; continue;
                case 12:
                    o1 = ((api.androidx.navigation.NavController) self)._currentBackStack;
                    o3 = ((api.androidx.navigation.NavController) self).backQueue;
                    o3 = api.f7.q.b1(o3);
                    ((api.S8.SharedFlow$n) o1).a(o3);
                    o1 = ((api.androidx.navigation.NavController) self)._visibleEntries;
                    o3 = ((api.androidx.navigation.NavController) self).populateVisibleEntries();
                    ((api.S8.SharedFlow$n) o1).a(o3);
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = 0;
                    o2 = null;
                case 16:
                    return i2;
            }
        }
    }

    /** enableDeepLinkSaveState(Z)V */
    public static void enableDeepLinkSaveState(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavController.Companion;
        ((api.androidx.navigation.NavController$Companion) o0).enableDeepLinkSaveState(arg1);
        return;
    }

    /** executePopOperations(Ljava/util/List;Landroidx/navigation/NavDestination;ZZ)Z */
    public static int executePopOperations(Object self, Object popOperations, Object foundDestination, int inclusive, int saveState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i7 = saveState;
                    o8 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o8).$init();
                    o9 = api.f7.ArrayDeque.$allocate();
                    ((api.f7.ArrayDeque) o9).$init();
                    o10 = ((api.java.util.List) popOperations).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o10).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o10).next();
                    o11 = o0;
                    o11 = bridge.Runtime.cast(o11, api.androidx.navigation.Navigator.class);
                    o12 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o12).$init();
                    o0 = ((api.androidx.navigation.NavController) o6).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o13 = o0;
                    o13 = bridge.Runtime.cast(o13, api.androidx.navigation.NavBackStackEntry.class);
                    o14 = api.androidx.navigation.NavController$executePopOperations$1.$allocate();
                    o0 = o14;
                    o1 = o12;
                    o2 = o8;
                    o3 = self;
                    i4 = saveState;
                    o5 = o9;
                    ((api.androidx.navigation.NavController$executePopOperations$1) o0).$init(o1, o2, o3, i4, o5);
                    ((api.androidx.navigation.NavController) self).popBackStackInternal(o11, o13, i7, o14);
                    i0 = ((api.kotlin.jvm.internal.Ref$D) o12).e;
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    if (i7 == 0) { block = 17; continue; }
                case 4:
                    if (inclusive != 0) { block = 11; continue; }
                case 5:
                    o0 = api.androidx.navigation.NavController$executePopOperations$2.INSTANCE;
                    o1 = foundDestination;
                    o0 = api.M8.k.h(o1, o0);
                    o1 = api.androidx.navigation.NavController$executePopOperations$3.$allocate();
                    ((api.androidx.navigation.NavController$executePopOperations$3) o1).$init(self);
                    o0 = api.M8.k.D(o0, o1);
                    o0 = ((api.M8.Sequence) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDestination.class);
                    o2 = ((api.androidx.navigation.NavController) o6).backStackMap;
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.f7.ArrayDeque) o9).j();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntryState.class);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o3 = ((api.androidx.navigation.NavBackStackEntryState) o3).getId();
                    block = 10; continue;
                case 9:
                    i3 = 0;
                    o3 = null;
                case 10:
                    ((api.java.util.Map) o2).put(o1, o3);
                    block = 6; continue;
                case 11:
                    i0 = ((api.java.util.Collection) o9).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 17; continue; }
                case 12:
                    o0 = ((api.f7.ArrayDeque) o9).h();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntryState.class);
                    i1 = ((api.androidx.navigation.NavBackStackEntryState) o0).getDestinationId();
                    o1 = ((api.androidx.navigation.NavController) self).findDestination(i1);
                    o2 = api.androidx.navigation.NavController$executePopOperations$5.INSTANCE;
                    o1 = api.M8.k.h(o1, o2);
                    o2 = api.androidx.navigation.NavController$executePopOperations$6.$allocate();
                    ((api.androidx.navigation.NavController$executePopOperations$6) o2).$init(self);
                    o1 = api.M8.k.D(o1, o2);
                    o1 = ((api.M8.Sequence) o1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavDestination.class);
                    o3 = ((api.androidx.navigation.NavController) o6).backStackMap;
                    i2 = ((api.androidx.navigation.NavDestination) o2).getId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o4 = ((api.androidx.navigation.NavBackStackEntryState) o0).getId();
                    ((api.java.util.Map) o3).put(o2, o4);
                    block = 13; continue;
                case 15:
                    o1 = ((api.androidx.navigation.NavController) o6).backStackMap;
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = ((api.androidx.navigation.NavBackStackEntryState) o0).getId();
                    i1 = ((api.java.util.Collection) o1).contains(o2);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = ((api.androidx.navigation.NavController) o6).backStackStates;
                    o0 = ((api.androidx.navigation.NavBackStackEntryState) o0).getId();
                    ((api.java.util.Map) o1).put(o0, o9);
                case 17:
                    ((api.androidx.navigation.NavController) self).updateOnBackPressedCallbackEnabled();
                    i0 = ((api.kotlin.jvm.internal.Ref$D) o8).e;
                    return i0;
            }
        }
    }

    /** executeRestoreState(Ljava/util/List;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Z */
    public static int executeRestoreState(Object self, Object entries, Object args, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) entries).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                    o4 = ((api.androidx.navigation.NavBackStackEntry) o4).getDestination();
                    i4 = (o4 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 4:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = api.f7.q.y0(o0);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 10; continue; }
                case 7:
                    o4 = api.f7.q.w0(o3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                    if (o4 == null) { block = 10; continue; }
                case 8:
                    o4 = ((api.androidx.navigation.NavBackStackEntry) o4).getDestination();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.navigation.NavDestination) o4).getNavigatorName();
                    block = 11; continue;
                case 10:
                    i4 = 0;
                    o4 = null;
                case 11:
                    o5 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    o5 = ((api.androidx.navigation.NavDestination) o5).getNavigatorName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    ((api.java.util.Collection) o3).add(o2);
                    block = 5; continue;
                case 13:
                    o2 = new api.androidx.navigation.NavBackStackEntry[] {(api.androidx.navigation.NavBackStackEntry) o2};
                    o2 = api.f7.q.s(o2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 14:
                    o1 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o1).$init();
                    o0 = ((api.java.util.List) o0).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o3 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o4 = api.f7.q.l0(o2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                    o4 = ((api.androidx.navigation.NavBackStackEntry) o4).getDestination();
                    o4 = ((api.androidx.navigation.NavDestination) o4).getNavigatorName();
                    o9 = ((api.androidx.navigation.NavigatorProvider) o3).getNavigator2(o4);
                    o6 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o6).$init();
                    o10 = api.androidx.navigation.NavController$executeRestoreState$3.$allocate();
                    o3 = o10;
                    o4 = o1;
                    o5 = entries;
                    o7 = self;
                    o8 = args;
                    ((api.androidx.navigation.NavController$executeRestoreState$3) o3).$init(o4, o5, o6, o7, o8);
                    o3 = self;
                    o4 = o9;
                    o5 = o2;
                    o6 = navOptions;
                    o7 = navigatorExtras;
                    o8 = o10;
                    ((api.androidx.navigation.NavController) o3).navigateInternal(o4, o5, o6, o7, o8);
                    block = 15; continue;
                case 17:
                    iA1 = ((api.kotlin.jvm.internal.Ref$D) o1).e;
                    return iA1;
            }
        }
    }

    /** findDestination(Landroidx/navigation/NavDestination;I)Landroidx/navigation/NavDestination; */
    public static Object findDestination(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavDestination) arg1).getId();
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavGraph.class);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.navigation.NavDestination) arg1).getParent();
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                case 5:
                    arg1 = ((api.androidx.navigation.NavGraph) arg1).findNode(arg2);
                    return arg1;
            }
        }
    }

    /** findInvalidDestinationDisplayNameInDeepLink([I)Ljava/lang/String; */
    public static Object findInvalidDestinationDisplayNameInDeepLink(Object self, Object deepLink) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    i1 = java.lang.reflect.Array.getLength(deepLink);
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i2 >= i1) { block = 15; continue; }
                case 2:
                    i4 = ((int[]) deepLink)[i2];
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    o5 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    i5 = ((api.androidx.navigation.NavDestination) o5).getId();
                    if (i5 != i4) { block = 6; continue; }
                case 4:
                    o3 = ((api.androidx.navigation.NavController) self)._graph;
                    block = 6; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o3 = ((api.androidx.navigation.NavGraph) o0).findNode(i4);
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    deepLink = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavController) self).context;
                    deepLink = ((api.androidx.navigation.NavDestination$Companion) deepLink).getDisplayName(o0, i4);
                    return deepLink;
                case 8:
                    i4 = java.lang.reflect.Array.getLength(deepLink);
                    i4 = i4 + -1;
                    if (i2 == i4) { block = 14; continue; }
                case 9:
                    i4 = (o3 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavGraph.class);
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i0 = ((api.androidx.navigation.NavGraph) o3).getStartDestinationId();
                    o0 = ((api.androidx.navigation.NavGraph) o3).findNode(i0);
                    i0 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    i0 = ((api.androidx.navigation.NavGraph) o3).getStartDestinationId();
                    o0 = ((api.androidx.navigation.NavGraph) o3).findNode(i0);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavGraph.class);
                    block = 11; continue;
                case 13:
                    o0 = o3;
                case 14:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 15:
                    return o3;
            }
        }
    }

    /** getDestinationCountOnBackStack()I */
    public static int getDestinationCountOnBackStack(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    i1 = (o1 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = i2 + 1;
                    if (i2 >= 0) { block = 4; continue; }
                case 7:
                    api.f7.q.v();
                    block = 4; continue;
                case 8:
                    return i2;
            }
        }
    }

    /** instantiateBackStack(Lf7/h;)Ljava/util/List; */
    public static Object instantiateBackStack(Object self, Object backStackState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.navigation.NavController) self).backQueue;
                    o1 = ((api.f7.ArrayDeque) o1).m();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.navigation.NavController) self).getGraph();
                case 3:
                    if (backStackState == null) { block = 9; continue; }
                case 4:
                    backStackState = ((api.java.lang.Iterable) backStackState).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) backStackState).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) backStackState).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntryState.class);
                    i3 = ((api.androidx.navigation.NavBackStackEntryState) o2).getDestinationId();
                    o3 = ((api.androidx.navigation.NavController) self).findDestination(o1, i3);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.navigation.NavController) self).context;
                    o4 = ((api.androidx.navigation.NavController) self).getHostLifecycleState();
                    o5 = ((api.androidx.navigation.NavController) self).viewModel;
                    o1 = ((api.androidx.navigation.NavBackStackEntryState) o2).instantiate(o1, o3, o4, o5);
                    ((api.java.util.Collection) o0).add(o1);
                    o1 = o3;
                    block = 5; continue;
                case 8:
                    backStackState = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavController) self).context;
                    i2 = ((api.androidx.navigation.NavBackStackEntryState) o2).getDestinationId();
                    backStackState = ((api.androidx.navigation.NavDestination$Companion) backStackState).getDisplayName(o0, i2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Restore State failed: destination ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(backStackState);
                    backStackState = " cannot be found from the current destination ";
                    ((api.java.lang.StringBuilder) o0).append(backStackState);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    backStackState = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    backStackState = ((api.java.lang.Object) backStackState).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(backStackState);
                    throw (Throwable) o0;
                case 9:
                    return o0;
            }
        }
    }

    /** launchSingleTopInternal(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Z */
    public static int launchSingleTopInternal(Object self, Object node, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).getCurrentBackStackEntry();
                    i1 = (node instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.navigation.NavGraph.Companion;
                    o2 = node;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavGraph.class);
                    o1 = ((api.androidx.navigation.NavGraph$Companion) o1).findStartDestination(o2);
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    block = 3; continue;
                case 2:
                    i1 = ((api.androidx.navigation.NavDestination) node).getId();
                case 3:
                    if (o0 == null) { block = 22; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    if (o0 == null) { block = 22; continue; }
                case 5:
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    if (i1 != i0) { block = 22; continue; }
                case 6:
                    o0 = api.f7.ArrayDeque.$allocate();
                    ((api.f7.ArrayDeque) o0).$init();
                    o1 = ((api.androidx.navigation.NavController) self).backQueue;
                    i2 = ((api.java.util.List) o1).size();
                    o1 = ((api.java.util.List) o1).listIterator(i2);
                case 7:
                    i2 = ((api.java.util.ListIterator) o1).hasPrevious();
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.java.util.ListIterator) o1).previous();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    if (o2 != node) { block = 7; continue; }
                case 9:
                    iA1 = ((api.java.util.ListIterator) o1).nextIndex();
                    block = 11; continue;
                case 10:
                    iA1 = -1;
                case 11:
                    o1 = ((api.androidx.navigation.NavController) self).backQueue;
                    i1 = api.f7.q.o(o1);
                    if (i1 < iA1) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.navigation.NavController) self).backQueue;
                    o1 = ((api.f7.ArrayDeque) o1).removeLast();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    ((api.androidx.navigation.NavController) self).unlinkChildFromParent(o1);
                    o2 = api.androidx.navigation.NavBackStackEntry.$allocate();
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    o3 = ((api.androidx.navigation.NavDestination) o3).addInDefaultArgs(args);
                    ((api.androidx.navigation.NavBackStackEntry) o2).$init(o1, o3);
                    ((api.f7.ArrayDeque) o0).addFirst(o2);
                    block = 11; continue;
                case 13:
                    node = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    iA2 = ((api.java.util.Iterator) node).hasNext();
                    if (iA2 == 0) { block = 18; continue; }
                case 15:
                    args = ((api.java.util.Iterator) node).next();
                    args = bridge.Runtime.cast(args, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) args).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination) o1).getParent();
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    i1 = ((api.androidx.navigation.NavDestination) o1).getId();
                    o1 = ((api.androidx.navigation.NavController) self).getBackStackEntry(i1);
                    ((api.androidx.navigation.NavController) self).linkChildToParent(args, o1);
                case 17:
                    o1 = ((api.androidx.navigation.NavController) self).backQueue;
                    ((api.f7.ArrayDeque) o1).add(args);
                    block = 14; continue;
                case 18:
                    node = ((api.java.lang.Iterable) o0).iterator();
                case 19:
                    iA2 = ((api.java.util.Iterator) node).hasNext();
                    if (iA2 == 0) { block = 21; continue; }
                case 20:
                    args = ((api.java.util.Iterator) node).next();
                    args = bridge.Runtime.cast(args, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) args).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination) o1).getNavigatorName();
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator2(o1);
                    ((api.androidx.navigation.Navigator) o0).onLaunchSingleTop(args);
                    block = 19; continue;
                case 21:
                    iA1 = 1;
                    return iA1;
                case 22:
                    iA1 = 0;
                    node = null;
                    return iA1;
            }
        }
    }

    /** lifecycleObserver$lambda$2(Landroidx/navigation/NavController;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void lifecycleObserver$lambda$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    arg2 = ((api.androidx.lifecycle.Lifecycle$Event) arg3).getTargetState();
                    ((api.androidx.navigation.NavController) arg1).hostLifecycleState = arg2;
                    arg2 = ((api.androidx.navigation.NavController) arg1)._graph;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.navigation.NavController) arg1).backQueue;
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 2:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.navigation.NavBackStackEntry.class);
                    ((api.androidx.navigation.NavBackStackEntry) arg2).handleLifecycleEvent(arg3);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** linkChildToParent(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavBackStackEntry;)V */
    public static void linkChildToParent(Object self, Object child, Object parent) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).childToParentEntries;
                    ((api.java.util.Map) o0).put(child, parent);
                    child = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    child = ((api.java.util.Map) child).get(parent);
                    if (child != null) { block = 2; continue; }
                case 1:
                    child = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
                    ((api.java.util.Map) child).put(parent, o0);
                case 2:
                    child = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    child = ((api.java.util.Map) child).get(parent);
                    api.kotlin.jvm.internal.Intrinsics.d(child);
                    child = bridge.Runtime.cast(child, api.java.util.concurrent.atomic.AtomicInteger.class);
                    ((api.java.util.concurrent.atomic.AtomicInteger) child).incrementAndGet();
                    return;
            }
        }
    }

    /** navigate(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate(Object self, Object node, Object args, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i8 = 0, i9 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o3 = navOptions;
                    o0 = ((api.androidx.navigation.NavController) o6).navigatorState;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavigatorState) o1).setIsNavigating(i2);
                    block = 1; continue;
                case 3:
                    o7 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o7).$init();
                    i8 = 0;
                    o8 = null;
                    if (o3 == null) { block = 9; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.NavOptions) navOptions).getPopUpToRoute();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavOptions) navOptions).getPopUpToRoute();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.androidx.navigation.NavOptions) navOptions).isPopUpToInclusive();
                    i4 = ((api.androidx.navigation.NavOptions) navOptions).shouldPopUpToSaveState();
                    i0 = ((api.androidx.navigation.NavController) o6).popBackStackInternal(o0, i1, i4);
                case 6:
                    i9 = i0;
                    block = 10; continue;
                case 7:
                    i0 = ((api.androidx.navigation.NavOptions) navOptions).getPopUpToId();
                    i1 = -1;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    i0 = ((api.androidx.navigation.NavOptions) navOptions).getPopUpToId();
                    i1 = ((api.androidx.navigation.NavOptions) navOptions).isPopUpToInclusive();
                    i4 = ((api.androidx.navigation.NavOptions) navOptions).shouldPopUpToSaveState();
                    i0 = ((api.androidx.navigation.NavController) o6).popBackStackInternal(i0, i1, i4);
                    block = 6; continue;
                case 9:
                    i9 = i8;
                case 10:
                    o0 = ((api.androidx.navigation.NavDestination) node).addInDefaultArgs(args);
                    if (o3 == null) { block = 14; continue; }
                case 11:
                    i1 = ((api.androidx.navigation.NavOptions) navOptions).shouldRestoreState();
                    if (i1 != i2) { block = 14; continue; }
                case 12:
                    o1 = ((api.androidx.navigation.NavController) o6).backStackMap;
                    i4 = ((api.androidx.navigation.NavDestination) node).getId();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.java.util.Map) o1).containsKey(o4);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = ((api.androidx.navigation.NavDestination) node).getId();
                    o4 = navigatorExtras;
                    i0 = ((api.androidx.navigation.NavController) o6).restoreStateInternal(i1, o0, o3, o4);
                    ((api.kotlin.jvm.internal.Ref$D) o7).e = i0;
                    i20 = i8;
                    block = 21; continue;
                case 14:
                    o4 = navigatorExtras;
                    if (o3 == null) { block = 18; continue; }
                case 15:
                    i1 = ((api.androidx.navigation.NavOptions) navOptions).shouldLaunchSingleTop();
                    if (i1 != i2) { block = 18; continue; }
                case 16:
                    i1 = ((api.androidx.navigation.NavController) self).launchSingleTopInternal(node, args);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i20 = i2;
                    block = 19; continue;
                case 18:
                    i20 = i8;
                case 19:
                    if (i20 != 0) { block = 21; continue; }
                case 20:
                    o10 = api.androidx.navigation.NavBackStackEntry.Companion;
                    o11 = ((api.androidx.navigation.NavController) o6).context;
                    o14 = ((api.androidx.navigation.NavController) self).getHostLifecycleState();
                    o15 = ((api.androidx.navigation.NavController) o6).viewModel;
                    i18 = 96;
                    i19 = 0;
                    o19 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o12 = node;
                    o13 = o0;
                    o1 = api.androidx.navigation.NavBackStackEntry$Companion.create$default(o10, o11, o12, o13, o14, o15, o16, o17, i18, o19);
                    o2 = ((api.androidx.navigation.NavController) o6)._navigatorProvider;
                    o5 = ((api.androidx.navigation.NavDestination) node).getNavigatorName();
                    o2 = ((api.androidx.navigation.NavigatorProvider) o2).getNavigator2(o5);
                    o5 = api.f7.q.e(o1);
                    o10 = api.androidx.navigation.NavController$navigate$5.$allocate();
                    o1 = node;
                    ((api.androidx.navigation.NavController$navigate$5) o10).$init(o7, o6, o1, o0);
                    o0 = self;
                    o1 = o2;
                    o2 = o5;
                    o3 = navOptions;
                    o4 = navigatorExtras;
                    o5 = o10;
                    ((api.androidx.navigation.NavController) o0).navigateInternal(o1, o2, o3, o4, o5);
                case 21:
                    ((api.androidx.navigation.NavController) self).updateOnBackPressedCallbackEnabled();
                    o0 = ((api.androidx.navigation.NavController) o6).navigatorState;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 22:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavigatorState) o1).setIsNavigating(i8);
                    block = 22; continue;
                case 24:
                    if (i9 != 0) { block = 29; continue; }
                case 25:
                    i0 = ((api.kotlin.jvm.internal.Ref$D) o7).e;
                    if (i0 != 0) { block = 29; continue; }
                case 26:
                    if (i20 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    ((api.androidx.navigation.NavController) self).updateBackStackLifecycle();
                    block = 30; continue;
                case 29:
                    ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                case 30:
                    return;
            }
        }
    }

    /** navigate$default(Landroidx/navigation/NavController;Ljava/lang/String;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;ILjava/lang/Object;)V */
    public static void navigate$default(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != null) { block = 6; continue; }
                case 1:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    arg3 = o0;
                case 3:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 5; continue; }
                case 4:
                    arg4 = o0;
                case 5:
                    ((api.androidx.navigation.NavController) arg1).navigate(arg2, arg3, arg4);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: navigate";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** navigateInternal(Landroidx/navigation/Navigator;Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;Lkotlin/jvm/functions/Function1;)V */
    public static void navigateInternal(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.NavController) self).addToBackStackHandler = arg5;
        ((api.androidx.navigation.Navigator) arg1).navigate(arg2, arg3, arg4);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.navigation.NavController) self).addToBackStackHandler = arg1;
        return;
    }

    /** navigateInternal$default(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void navigateInternal$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg8 != null) { block = 4; continue; }
                case 1:
                    arg7 = arg7 & 8;
                    if (arg7 == 0) { block = 3; continue; }
                case 2:
                    arg6 = api.androidx.navigation.NavController$navigateInternal$1.INSTANCE;
                case 3:
                    o5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    ((api.androidx.navigation.NavController) o0).navigateInternal(o1, o2, o3, o4, o5);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: navigateInternal";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onGraphCreated(Landroid/os/Bundle;)V */
    public static void onGraphCreated(Object self, Object startDestinationArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).navigatorStateToRestore;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = "android-support-nav:controller:navigatorState:names";
                    o1 = ((api.android.os.Bundle) o0).getStringArrayList(o1);
                    if (o1 == null) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o4 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o3 = ((api.androidx.navigation.NavigatorProvider) o3).getNavigator2(o2);
                    o2 = ((api.android.os.Bundle) o0).getBundle(o2);
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    ((api.androidx.navigation.Navigator) o3).onRestoreState(o2);
                    block = 3; continue;
                case 6:
                    o0 = ((api.androidx.navigation.NavController) self).backStackToRestore;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 17; continue; }
                case 7:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 8:
                    if (i3 >= i2) { block = 16; continue; }
                case 9:
                    o4 = ((Object[]) o0)[i3];
                    o5 = "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntryState.class);
                    i5 = ((api.androidx.navigation.NavBackStackEntryState) o4).getDestinationId();
                    o5 = ((api.androidx.navigation.NavController) self).findDestination(i5);
                    if (o5 == null) { block = 15; continue; }
                case 10:
                    o6 = ((api.androidx.navigation.NavController) self).context;
                    o7 = ((api.androidx.navigation.NavController) self).getHostLifecycleState();
                    o8 = ((api.androidx.navigation.NavController) self).viewModel;
                    o4 = ((api.androidx.navigation.NavBackStackEntryState) o4).instantiate(o6, o5, o7, o8);
                    o6 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o5 = ((api.androidx.navigation.NavDestination) o5).getNavigatorName();
                    o5 = ((api.androidx.navigation.NavigatorProvider) o6).getNavigator2(o5);
                    o6 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o7 = ((api.java.util.Map) o6).get(o5);
                    if (o7 != null) { block = 12; continue; }
                case 11:
                    o7 = api.androidx.navigation.NavController$NavControllerNavigatorState.$allocate();
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o7).$init(self, o5);
                    ((api.java.util.Map) o6).put(o5, o7);
                case 12:
                    o7 = bridge.Runtime.cast(o7, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    o5 = ((api.androidx.navigation.NavController) self).backQueue;
                    ((api.f7.ArrayDeque) o5).add(o4);
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o7).addInternal(o4);
                    o5 = ((api.androidx.navigation.NavBackStackEntry) o4).getDestination();
                    o5 = ((api.androidx.navigation.NavDestination) o5).getParent();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    i5 = ((api.androidx.navigation.NavDestination) o5).getId();
                    o5 = ((api.androidx.navigation.NavController) self).getBackStackEntry(i5);
                    ((api.androidx.navigation.NavController) self).linkChildToParent(o4, o5);
                case 14:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 15:
                    startDestinationArgs = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavController) self).context;
                    i1 = ((api.androidx.navigation.NavBackStackEntryState) o4).getDestinationId();
                    startDestinationArgs = ((api.androidx.navigation.NavDestination$Companion) startDestinationArgs).getDisplayName(o0, i1);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Restoring the Navigation back stack failed: destination ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(startDestinationArgs);
                    startDestinationArgs = " cannot be found from the current destination ";
                    ((api.java.lang.StringBuilder) o1).append(startDestinationArgs);
                    startDestinationArgs = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o1).append$2(startDestinationArgs);
                    startDestinationArgs = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(startDestinationArgs);
                    throw (Throwable) o0;
                case 16:
                    ((api.androidx.navigation.NavController) self).updateOnBackPressedCallbackEnabled();
                    ((api.androidx.navigation.NavController) self).backStackToRestore = o1;
                case 17:
                    o0 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigators();
                    o0 = ((api.java.util.Map) o0).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 18:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 21; continue; }
                case 19:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.Navigator.class);
                    i4 = ((api.androidx.navigation.Navigator) o4).isAttached();
                    if (i4 != 0) { block = 18; continue; }
                case 20:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 18; continue;
                case 21:
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 22:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 26; continue; }
                case 23:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.Navigator.class);
                    o3 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o4 = ((api.java.util.Map) o3).get(o2);
                    if (o4 != null) { block = 25; continue; }
                case 24:
                    o4 = api.androidx.navigation.NavController$NavControllerNavigatorState.$allocate();
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o4).$init(self, o2);
                    ((api.java.util.Map) o3).put(o2, o4);
                case 25:
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.Navigator) o2).onAttach(o4);
                    block = 22; continue;
                case 26:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    if (o0 == null) { block = 33; continue; }
                case 27:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 == 0) { block = 33; continue; }
                case 28:
                    i0 = ((api.androidx.navigation.NavController) self).deepLinkHandled;
                    if (i0 != 0) { block = 32; continue; }
                case 29:
                    o0 = ((api.androidx.navigation.NavController) self).activity;
                    if (o0 == null) { block = 32; continue; }
                case 30:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.android.app.Activity) o0).getIntent();
                    i0 = ((api.androidx.navigation.NavController) self).handleDeepLink(o0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    block = 34; continue;
                case 32:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.androidx.navigation.NavController) self).navigate(o0, startDestinationArgs, o1, o1);
                    block = 34; continue;
                case 33:
                    ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                case 34:
                    return;
            }
        }
    }

    /** popBackStack$default(Landroidx/navigation/NavController;Ljava/lang/String;ZZILjava/lang/Object;)Z */
    public static int popBackStack$default(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != null) { block = 4; continue; }
                case 1:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 3; continue; }
                case 2:
                    arg4 = 0;
                    oA3 = null;
                case 3:
                    iA0 = ((api.androidx.navigation.NavController) arg1).popBackStack(arg2, arg3, arg4);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: popBackStack";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** popBackStackInternal(Landroidx/navigation/Navigator;Landroidx/navigation/NavBackStackEntry;ZLkotlin/jvm/functions/Function1;)V */
    public static void popBackStackInternal(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.NavController) self).popFromBackStackHandler = arg4;
        ((api.androidx.navigation.Navigator) arg1).popBackStack(arg2, arg3);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.navigation.NavController) self).popFromBackStackHandler = arg1;
        return;
    }

    /** popBackStackInternal(IZZ)Z */
    public static int popBackStackInternal2(Object self, int destinationId, int inclusive, int saveState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o2 = ((api.androidx.navigation.NavController) self).backQueue;
                    o2 = api.f7.q.K0(o2);
                    o2 = ((api.java.util.List) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getDestination();
                    o4 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o5 = ((api.androidx.navigation.NavDestination) o3).getNavigatorName();
                    o4 = ((api.androidx.navigation.NavigatorProvider) o4).getNavigator2(o5);
                    if (inclusive != 0) { block = 6; continue; }
                case 5:
                    i5 = ((api.androidx.navigation.NavDestination) o3).getId();
                    if (i5 == destinationId) { block = 7; continue; }
                case 6:
                    ((api.java.util.List) o0).add(o4);
                case 7:
                    i4 = ((api.androidx.navigation.NavDestination) o3).getId();
                    if (i4 != destinationId) { block = 3; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i3 = 0;
                    o3 = null;
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    oA2 = api.androidx.navigation.NavDestination.Companion;
                    oA3 = ((api.androidx.navigation.NavController) self).context;
                    oA1 = ((api.androidx.navigation.NavDestination$Companion) oA2).getDisplayName(oA3, destinationId);
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Ignoring popBackStack to destination ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = " as it was not found on the current back stack";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "NavController";
                    api.android.util.Log.i(oA2, oA1);
                    return i1;
                case 12:
                    destinationId = ((api.androidx.navigation.NavController) self).executePopOperations(o0, o3, inclusive, saveState);
                    return destinationId;
            }
        }
    }

    /** popBackStackInternal(Ljava/lang/String;ZZ)Z */
    public static int popBackStackInternal3(Object self, Object arg1, int inclusive, int saveState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o2 = ((api.androidx.navigation.NavController) self).backQueue;
                    i3 = ((api.java.util.List) o2).size();
                    o2 = ((api.java.util.List) o2).listIterator(i3);
                case 3:
                    i3 = ((api.java.util.ListIterator) o2).hasPrevious();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o3 = ((api.java.util.ListIterator) o2).previous();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavBackStackEntry.class);
                    o6 = ((api.androidx.navigation.NavBackStackEntry) o5).getDestination();
                    o7 = ((api.androidx.navigation.NavBackStackEntry) o5).getArguments();
                    i6 = ((api.androidx.navigation.NavDestination) o6).hasRoute(arg1, o7);
                    if (inclusive != 0) { block = 6; continue; }
                case 5:
                    if (i6 != 0) { block = 7; continue; }
                case 6:
                    o7 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o5 = ((api.androidx.navigation.NavBackStackEntry) o5).getDestination();
                    o5 = ((api.androidx.navigation.NavDestination) o5).getNavigatorName();
                    o5 = ((api.androidx.navigation.NavigatorProvider) o7).getNavigator2(o5);
                    ((api.java.util.List) o0).add(o5);
                case 7:
                    if (i6 == 0) { block = 3; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o3 = o4;
                case 10:
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    o4 = ((api.androidx.navigation.NavBackStackEntry) o3).getDestination();
                case 12:
                    if (o4 != null) { block = 14; continue; }
                case 13:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Ignoring popBackStack to route ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " as it was not found on the current back stack";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "NavController";
                    api.android.util.Log.i(oA2, arg1);
                    return i1;
                case 14:
                    iA1 = ((api.androidx.navigation.NavController) self).executePopOperations(o0, o4, inclusive, saveState);
                    return iA1;
            }
        }
    }

    /** popBackStackInternal$default(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;Landroidx/navigation/NavBackStackEntry;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void popBackStackInternal$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg7 != null) { block = 4; continue; }
                case 1:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 3; continue; }
                case 2:
                    arg5 = api.androidx.navigation.NavController$popBackStackInternal$1.INSTANCE;
                case 3:
                    ((api.androidx.navigation.NavController) arg1).popBackStackInternal(arg2, arg3, arg4, arg5);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: popBackStackInternal";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** popBackStackInternal$default(Landroidx/navigation/NavController;IZZILjava/lang/Object;)Z */
    public static int popBackStackInternal$default$2(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA1 = null, oA3 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != null) { block = 4; continue; }
                case 1:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 3; continue; }
                case 2:
                    arg4 = 0;
                    oA3 = null;
                case 3:
                    iA0 = ((api.androidx.navigation.NavController) arg1).popBackStackInternal(arg2, arg3, arg4);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: popBackStackInternal";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** popEntryFromBackStack(Landroidx/navigation/NavBackStackEntry;ZLf7/h;)V */
    public static void popEntryFromBackStack(Object self, Object popUpTo, int saveState, Object savedState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, popUpTo);
                    if (i1 == 0) { block = 20; continue; }
                case 1:
                    popUpTo = ((api.androidx.navigation.NavController) self).backQueue;
                    ((api.f7.ArrayDeque) popUpTo).removeLast();
                    popUpTo = ((api.androidx.navigation.NavController) self).getNavigatorProvider();
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination) o1).getNavigatorName();
                    popUpTo = ((api.androidx.navigation.NavigatorProvider) popUpTo).getNavigator2(o1);
                    o1 = ((api.androidx.navigation.NavController) self).navigatorState;
                    popUpTo = ((api.java.util.Map) o1).get(popUpTo);
                    popUpTo = bridge.Runtime.cast(popUpTo, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    i1 = 1;
                    if (popUpTo == null) { block = 6; continue; }
                case 2:
                    popUpTo = ((api.androidx.navigation.NavigatorState) popUpTo).getTransitionsInProgress();
                    if (popUpTo == null) { block = 6; continue; }
                case 3:
                    popUpTo = ((api.S8.StateFlow$w) popUpTo).getValue();
                    popUpTo = bridge.Runtime.cast(popUpTo, api.java.util.Set.class);
                    if (popUpTo == null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.util.Set) popUpTo).contains(o0);
                    if (iA1 != i1) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    popUpTo = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    iA1 = ((api.java.util.Map) popUpTo).containsKey(o0);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    popUpTo = ((api.androidx.navigation.NavBackStackEntry) o0).getLifecycle();
                    popUpTo = ((api.androidx.lifecycle.Lifecycle) popUpTo).getCurrentState();
                    o2 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    iA1 = ((api.androidx.lifecycle.Lifecycle$State) popUpTo).isAtLeast(o2);
                    if (iA1 == 0) { block = 15; continue; }
                case 10:
                    if (saveState == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.navigation.NavBackStackEntry) o0).setMaxLifecycle(o2);
                    popUpTo = api.androidx.navigation.NavBackStackEntryState.$allocate();
                    ((api.androidx.navigation.NavBackStackEntryState) popUpTo).$init(o0);
                    ((api.f7.ArrayDeque) savedState).addFirst(popUpTo);
                case 12:
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    popUpTo = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    ((api.androidx.navigation.NavBackStackEntry) o0).setMaxLifecycle(popUpTo);
                    ((api.androidx.navigation.NavController) self).unlinkChildFromParent(o0);
                    block = 15; continue;
                case 14:
                    ((api.androidx.navigation.NavBackStackEntry) o0).setMaxLifecycle(o2);
                case 15:
                    if (saveState != 0) { block = 19; continue; }
                case 16:
                    if (i1 != 0) { block = 19; continue; }
                case 17:
                    popUpTo = ((api.androidx.navigation.NavController) self).viewModel;
                    if (popUpTo == null) { block = 19; continue; }
                case 18:
                    oA2 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    ((api.androidx.navigation.NavControllerViewModel) popUpTo).clear(oA2);
                case 19:
                    return;
                case 20:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    savedState = "Attempted to pop ";
                    ((api.java.lang.StringBuilder) oA2).append(savedState);
                    popUpTo = ((api.androidx.navigation.NavBackStackEntry) popUpTo).getDestination();
                    ((api.java.lang.StringBuilder) oA2).append$2(popUpTo);
                    popUpTo = ", which is not the top of the back stack (";
                    ((api.java.lang.StringBuilder) oA2).append(popUpTo);
                    popUpTo = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    ((api.java.lang.StringBuilder) oA2).append$2(popUpTo);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) oA2).append$3(iA1);
                    popUpTo = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    popUpTo = ((api.java.lang.Object) popUpTo).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(popUpTo);
                    throw (Throwable) oA2;
            }
        }
    }

    /** popEntryFromBackStack$default(Landroidx/navigation/NavController;Landroidx/navigation/NavBackStackEntry;ZLf7/h;ILjava/lang/Object;)V */
    public static void popEntryFromBackStack$default(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != null) { block = 6; continue; }
                case 1:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    arg3 = 0;
                    oA2 = null;
                case 3:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 5; continue; }
                case 4:
                    arg4 = api.f7.ArrayDeque.$allocate();
                    ((api.f7.ArrayDeque) arg4).$init();
                case 5:
                    ((api.androidx.navigation.NavController) arg1).popEntryFromBackStack(arg2, arg3, arg4);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: popEntryFromBackStack";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** restoreStateInternal(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Z */
    public static int restoreStateInternal(Object self, int id, Object args, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o1 = api.java.lang.Integer.valueOf(id);
                    i0 = ((api.java.util.Map) o0).containsKey(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    id = 0;
                    oA1 = null;
                    return id;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).backStackMap;
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    o0 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = api.androidx.navigation.NavController$restoreStateInternal$1.$allocate();
                    ((api.androidx.navigation.NavController$restoreStateInternal$1) o1).$init(oA1);
                    api.f7.q.H(o0, o1);
                    o0 = ((api.androidx.navigation.NavController) self).backStackStates;
                    o0 = api.kotlin.jvm.internal.TypeIntrinsics.d(o0);
                    oA1 = ((api.java.util.Map) o0).remove(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.f7.ArrayDeque.class);
                    oA1 = ((api.androidx.navigation.NavController) self).instantiateBackStack(oA1);
                    id = ((api.androidx.navigation.NavController) self).executeRestoreState(oA1, args, navOptions, navigatorExtras);
                    return id;
            }
        }
    }

    /** restoreStateInternal(Ljava/lang/String;)Z */
    public static int restoreStateInternal2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).createRoute(arg1);
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    o1 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.util.Map) o1).containsKey(o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.navigation.NavController) self).restoreStateInternal(i0, o2, o2, o2);
                    block = 10; continue;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).findDestination(arg1);
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    i1 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o3 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.java.util.Map) o3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o3 = ((api.java.util.Map) o3).values();
                    o4 = api.androidx.navigation.NavController$restoreStateInternal$3.$allocate();
                    ((api.androidx.navigation.NavController$restoreStateInternal$3) o4).$init(o1);
                    api.f7.q.H(o3, o4);
                    o3 = ((api.androidx.navigation.NavController) self).backStackStates;
                    o3 = api.kotlin.jvm.internal.TypeIntrinsics.d(o3);
                    o1 = ((api.java.util.Map) o3).remove(o1);
                    o1 = bridge.Runtime.cast(o1, api.f7.ArrayDeque.class);
                    arg1 = ((api.androidx.navigation.NavDestination) o0).matchDeepLink(arg1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.f7.ArrayDeque) o1).j();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntryState.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavBackStackEntryState) o0).getArgs();
                    block = 7; continue;
                case 6:
                    o0 = o2;
                case 7:
                    iA1 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) arg1).hasMatchingArgs(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 9:
                    arg1 = ((api.androidx.navigation.NavController) self).instantiateBackStack(o1);
                    iA1 = ((api.androidx.navigation.NavController) self).executeRestoreState(arg1, o2, o2, o2);
                case 10:
                    return iA1;
                case 11:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Restore State failed: route ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " cannot be found from the current destination ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** tryRelaunchUpToExplicitStack()Z */
    public static int tryRelaunchUpToExplicitStack(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavController) self).deepLinkHandled;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).activity;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.android.app.Activity) o0).getIntent();
                    o2 = ((api.android.content.Intent) o0).getExtras();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o3 = "android-support-nav:controller:deepLinkIds";
                    o3 = ((api.android.os.BaseBundle) o2).getIntArray(o3);
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o3 = api.f7.i.F0(o3);
                    o4 = "android-support-nav:controller:deepLinkArgs";
                    o4 = ((api.android.os.Bundle) o2).getParcelableArrayList(o4);
                    o5 = api.f7.q.L(o3);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o6 = api.f7.q.L(o4);
                    o6 = bridge.Runtime.cast(o6, api.android.os.Bundle.class);
                case 4:
                    i6 = ((api.java.util.List) o3).isEmpty();
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o6 = ((api.androidx.navigation.NavController) self).getGraph();
                    o6 = ((api.androidx.navigation.NavController) self).findDestination(o6, i5);
                    i7 = (o6 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o5 = api.androidx.navigation.NavGraph.Companion;
                    o6 = bridge.Runtime.cast(o6, api.androidx.navigation.NavGraph.class);
                    o5 = ((api.androidx.navigation.NavGraph$Companion) o5).findStartDestination(o6);
                    i5 = ((api.androidx.navigation.NavDestination) o5).getId();
                case 8:
                    o6 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    if (o6 == null) { block = 23; continue; }
                case 9:
                    i6 = ((api.androidx.navigation.NavDestination) o6).getId();
                    if (i5 != i6) { block = 23; continue; }
                case 10:
                    o5 = ((api.androidx.navigation.NavController) self).createDeepLink();
                    o6 = "android-support-nav:controller:deepLinkIntent";
                    o0 = api.e7.Tuples$t.a(o6, o0);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = api.androidx.core.os.BundleKt.bundleOf(o0);
                    o6 = "android-support-nav:controller:deepLinkExtras";
                    o2 = ((api.android.os.Bundle) o2).getBundle(o6);
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.android.os.Bundle) o0).putAll(o2);
                case 12:
                    ((api.androidx.navigation.NavDeepLinkBuilder) o5).setArguments(o0);
                    o0 = ((api.java.lang.Iterable) o3).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 16; continue; }
                case 15:
                    api.f7.q.w();
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    o1 = ((api.java.util.ArrayList) o4).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                    block = 19; continue;
                case 18:
                    i1 = 0;
                    o1 = null;
                case 19:
                    ((api.androidx.navigation.NavDeepLinkBuilder) o5).addDestination(i2, o1);
                    i1 = i3;
                    block = 13; continue;
                case 20:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) o5).createTaskStackBuilder();
                    ((api.androidx.core.app.TaskStackBuilder) o0).startActivities();
                    o0 = ((api.androidx.navigation.NavController) self).activity;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    ((api.android.app.Activity) o0).finish();
                case 22:
                    i0 = 1;
                    return i0;
                case 23:
                    return i1;
            }
        }
    }

    /** tryRelaunchUpToGeneratedStack()Z */
    public static int tryRelaunchUpToGeneratedStack(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o0 = ((api.androidx.navigation.NavDestination) o0).getParent();
                case 1:
                    if (o0 == null) { block = 15; continue; }
                case 2:
                    i2 = ((api.androidx.navigation.NavGraph) o0).getStartDestinationId();
                    if (i2 == i1) { block = 14; continue; }
                case 3:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.androidx.navigation.NavController) self).activity;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 11; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.android.app.Activity) o2).getIntent();
                    if (o2 == null) { block = 11; continue; }
                case 5:
                    o2 = ((api.androidx.navigation.NavController) self).activity;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.android.app.Activity) o2).getIntent();
                    o2 = ((api.android.content.Intent) o2).getData();
                    if (o2 == null) { block = 11; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.NavController) self).activity;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.android.app.Activity) o2).getIntent();
                    o4 = "android-support-nav:controller:deepLinkIntent";
                    ((api.android.os.Bundle) o1).putParcelable(o4, o2);
                    o2 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o4 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
                    o5 = ((api.androidx.navigation.NavController) self).activity;
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.android.app.Activity) o5).getIntent();
                    o6 = "activity!!.intent";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    ((api.androidx.navigation.NavDeepLinkRequest) o4).$init(o5);
                    o2 = ((api.androidx.navigation.NavGraph) o2).matchDeepLink(o4);
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o2).getMatchingArgs();
                    block = 9; continue;
                case 8:
                    o4 = o3;
                case 9:
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    o4 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o2).getDestination();
                    o2 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o2).getMatchingArgs();
                    o2 = ((api.androidx.navigation.NavDestination) o4).addInDefaultArgs(o2);
                    ((api.android.os.Bundle) o1).putAll(o2);
                case 11:
                    o2 = api.androidx.navigation.NavDeepLinkBuilder.$allocate();
                    ((api.androidx.navigation.NavDeepLinkBuilder) o2).$init(self);
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i4 = 2;
                    o0 = api.androidx.navigation.NavDeepLinkBuilder.setDestination$default(o2, i0, o3, i4, o3);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) o0).setArguments(o1);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) o0).createTaskStackBuilder();
                    ((api.androidx.core.app.TaskStackBuilder) o0).startActivities();
                    o0 = ((api.androidx.navigation.NavController) self).activity;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.android.app.Activity) o0).finish();
                case 13:
                    i0 = 1;
                    return i0;
                case 14:
                    i1 = ((api.androidx.navigation.NavDestination) o0).getId();
                    o0 = ((api.androidx.navigation.NavDestination) o0).getParent();
                    block = 1; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** updateOnBackPressedCallbackEnabled()V */
    public static void updateOnBackPressedCallbackEnabled(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).onBackPressedCallback;
                    i1 = ((api.androidx.navigation.NavController) self).enableOnBackPressedCallback;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.navigation.NavController) self).getDestinationCountOnBackStack();
                    i2 = 1;
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    ((api.androidx.activity.OnBackPressedCallback) o0).setIsEnabled(i2);
                    return;
            }
        }
    }

    /** addOnDestinationChangedListener(Landroidx/navigation/NavController$OnDestinationChangedListener;)V */
    public static void addOnDestinationChangedListener(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.androidx.navigation.NavController) self).onDestinationChangedListeners;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(listener);
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getArguments();
                    ((api.androidx.navigation.NavController$OnDestinationChangedListener) listener).onDestinationChanged(self, o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** clearBackStack(I)Z */
    public static int clearBackStack(Object self, int destinationId) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    destinationId = ((api.androidx.navigation.NavController) self).clearBackStackInternal(destinationId);
                    if (destinationId == 0) { block = 3; continue; }
                case 1:
                    destinationId = ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                    if (destinationId == 0) { block = 3; continue; }
                case 2:
                    destinationId = 1;
                    block = 4; continue;
                case 3:
                    destinationId = 0;
                    oA1 = null;
                case 4:
                    return destinationId;
            }
        }
    }

    /** clearBackStack(Ljava/lang/String;)Z */
    public static int clearBackStack2(Object self, Object route) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.g(route, o0);
                    iA1 = ((api.androidx.navigation.NavController) self).clearBackStackInternal(route);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    route = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** createDeepLink()Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object createDeepLink(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLinkBuilder.$allocate();
        ((api.androidx.navigation.NavDeepLinkBuilder) o0).$init(self);
        return o0;
    }

    /** enableOnBackPressed(Z)V */
    public static void enableOnBackPressed(Object self, int enabled) throws Throwable {
        ((api.androidx.navigation.NavController) self).enableOnBackPressedCallback = enabled;
        ((api.androidx.navigation.NavController) self).updateOnBackPressedCallbackEnabled();
        return;
    }

    /** findDestination(I)Landroidx/navigation/NavDestination; */
    public static Object findDestination2(Object self, int destinationId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    destinationId = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    if (i0 != destinationId) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.navigation.NavController) self)._graph;
                    return oA1;
                case 4:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).m();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 7:
                    oA1 = ((api.androidx.navigation.NavController) self).findDestination(o0, destinationId);
                    return oA1;
            }
        }
    }

    /** findDestination(Ljava/lang/String;)Landroidx/navigation/NavDestination; */
    public static Object findDestination3(Object self, Object route) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.g(route, o0);
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    route = null;
                    return route;
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.androidx.navigation.NavDestination) o0).getRoute();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, route);
                    if (i0 != 0) { block = 12; continue; }
                case 3:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.androidx.navigation.NavDestination) o0).matchDeepLink(route);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).m();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 8:
                    i1 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavGraph.class);
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.navigation.NavDestination) o0).getParent();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 11:
                    route = ((api.androidx.navigation.NavGraph) o0).findNode(route);
                    return route;
                case 12:
                    route = ((api.androidx.navigation.NavController) self)._graph;
                    return route;
            }
        }
    }

    /** getBackStackEntry(I)Landroidx/navigation/NavBackStackEntry; */
    public static Object getBackStackEntry(Object self, int destinationId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    i2 = ((api.androidx.navigation.NavDestination) o2).getId();
                    if (i2 != destinationId) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No destination with ID ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(destinationId);
                    oA1 = " is on the NavController\'s back stack. The current destination is ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o0).append$2(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getBackStackEntry(Ljava/lang/String;)Landroidx/navigation/NavBackStackEntry; */
    public static Object getBackStackEntry2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getArguments();
                    i2 = ((api.androidx.navigation.NavDestination) o3).hasRoute(arg1, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No destination with route ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " is on the NavController\'s back stack. The current destination is ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self).context;
        return o0;
    }

    /** getCurrentBackStack()LS8/w; */
    public static Object getCurrentBackStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self).currentBackStack;
        return o0;
    }

    /** getCurrentBackStackEntry()Landroidx/navigation/NavBackStackEntry; */
    public static Object getCurrentBackStackEntry(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self).backQueue;
        o0 = ((api.f7.ArrayDeque) o0).m();
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
        return o0;
    }

    /** getCurrentBackStackEntryFlow()LS8/e; */
    public static Object getCurrentBackStackEntryFlow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self).currentBackStackEntryFlow;
        return o0;
    }

    /** getCurrentDestination()Landroidx/navigation/NavDestination; */
    public static Object getCurrentDestination(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).getCurrentBackStackEntry();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getGraph()Landroidx/navigation/NavGraph; */
    public static Object getGraph(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "null cannot be cast to non-null type androidx.navigation.NavGraph";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must call setGraph() before calling getGraph()";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getHostLifecycleState$navigation_runtime_release()Landroidx/lifecycle/Lifecycle$State; */
    public static Object getHostLifecycleState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleOwner;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).hostLifecycleState;
                case 3:
                    return o0;
            }
        }
    }

    /** getNavInflater()Landroidx/navigation/NavInflater; */
    public static Object getNavInflater(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self).navInflater;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavInflater.class);
        return o0;
    }

    /** getNavigatorProvider()Landroidx/navigation/NavigatorProvider; */
    public static Object getNavigatorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
        return o0;
    }

    /** getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry; */
    public static Object getPreviousBackStackEntry(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = api.f7.q.K0(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.util.Iterator) o0).next();
                case 2:
                    o0 = api.M8.k.c(o0);
                    o0 = ((api.M8.Sequence) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getDestination();
                    i2 = (o2 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    return o1;
            }
        }
    }

    /** getViewModelStoreOwner(I)Landroidx/lifecycle/ViewModelStoreOwner; */
    public static Object getViewModelStoreOwner(Object self, int navGraphId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).viewModel;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) self).getBackStackEntry(navGraphId);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    i1 = (o1 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No NavGraph with ID ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(navGraphId);
                    oA1 = " is on the NavController\'s back stack";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "You must call setViewModelStore() before calling getViewModelStoreOwner().";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** getVisibleEntries()LS8/w; */
    public static Object getVisibleEntries(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController) self).visibleEntries;
        return o0;
    }

    /** handleDeepLink(Landroid/content/Intent;)Z */
    public static int handleDeepLink(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o16 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o1 = arg1;
                    i8 = 0;
                    o8 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return i8;
                case 2:
                    o2 = ((api.android.content.Intent) arg1).getExtras();
                    o3 = "NavController";
                    i9 = 0;
                    o9 = null;
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    try {
                        o0 = "android-support-nav:controller:deepLinkIds";
                        o0 = ((api.android.os.BaseBundle) o2).getIntArray(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    o0 = caughtError;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "handleDeepLink() could not extract deepLink from ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, o0);
                case 6:
                    o0 = o9;
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o4 = "android-support-nav:controller:deepLinkArgs";
                    o4 = ((api.android.os.Bundle) o2).getParcelableArrayList(o4);
                    block = 10; continue;
                case 9:
                    o4 = o9;
                case 10:
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o6 = "android-support-nav:controller:deepLinkExtras";
                    o2 = ((api.android.os.Bundle) o2).getBundle(o6);
                    block = 13; continue;
                case 12:
                    o2 = o9;
                case 13:
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    ((api.android.os.Bundle) o5).putAll(o2);
                case 15:
                    i10 = 1;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 != 0) { block = 21; continue; }
                case 17:
                    o2 = ((api.androidx.navigation.NavController) o7)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o6 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
                    ((api.androidx.navigation.NavDeepLinkRequest) o6).$init(o1);
                    o2 = ((api.androidx.navigation.NavGraph) o2).matchDeepLink(o6);
                    if (o2 == null) { block = 21; continue; }
                case 18:
                    o0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o2).getDestination();
                    o4 = api.androidx.navigation.NavDestination.buildDeepLinkIds$default(o0, o9, i10, o9);
                    o2 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o2).getMatchingArgs();
                    o0 = ((api.androidx.navigation.NavDestination) o0).addInDefaultArgs(o2);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.android.os.Bundle) o5).putAll(o0);
                case 20:
                    o0 = o4;
                    o4 = o9;
                case 21:
                    if (o0 == null) { block = 61; continue; }
                case 22:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 != 0) { block = 24; continue; }
                case 23:
                    block = 61; continue;
                case 24:
                    o2 = ((api.androidx.navigation.NavController) o7).findInvalidDestinationDisplayNameInDeepLink(o0);
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o4 = "Could not find destination ";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = " in the navigation graph, ignoring the deep link from ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.i(o3, o0);
                    return i8;
                case 26:
                    o2 = "android-support-nav:controller:deepLinkIntent";
                    ((api.android.os.Bundle) o5).putParcelable(o2, o1);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o11 = new api.android.os.Bundle[i2];
                    i3 = i8;
                case 27:
                    if (i3 >= i2) { block = 32; continue; }
                case 28:
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    ((api.android.os.Bundle) o6).putAll(o5);
                    if (o4 == null) { block = 31; continue; }
                case 29:
                    o12 = ((api.java.util.ArrayList) o4).get(i3);
                    o12 = bridge.Runtime.cast(o12, api.android.os.Bundle.class);
                    if (o12 == null) { block = 31; continue; }
                case 30:
                    ((api.android.os.Bundle) o6).putAll(o12);
                case 31:
                    ((Object[]) o11)[i3] = o6;
                    i3 = i3 + 1;
                    block = 27; continue;
                case 32:
                    i2 = ((api.android.content.Intent) arg1).getFlags();
                    i3 = 0x10000000;
                    i3 = i3 & i2;
                    if (i3 == 0) { block = 37; continue; }
                case 33:
                    i4 = 32768;
                    i2 = i2 & i4;
                    if (i2 != 0) { block = 37; continue; }
                case 34:
                    ((api.android.content.Intent) o1).addFlags(i4);
                    o0 = ((api.androidx.navigation.NavController) o7).context;
                    o0 = api.androidx.core.app.TaskStackBuilder.create(o0);
                    o0 = ((api.androidx.core.app.TaskStackBuilder) o0).addNextIntentWithParentStack(o1);
                    o1 = "create(context)\n        \u2026ntWithParentStack(intent)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.androidx.core.app.TaskStackBuilder) o0).startActivities();
                    o0 = ((api.androidx.navigation.NavController) o7).activity;
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    ((api.android.app.Activity) o0).finish();
                    ((api.android.app.Activity) o0).overridePendingTransition(i8, i8);
                case 36:
                    return i10;
                case 37:
                    o12 = "Deep Linking failed: destination ";
                    if (i3 == 0) { block = 45; continue; }
                case 38:
                    o1 = ((api.androidx.navigation.NavController) o7).backQueue;
                    i1 = ((api.f7.ArrayDeque) o1).isEmpty();
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    o1 = ((api.androidx.navigation.NavController) o7)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = ((api.androidx.navigation.NavDestination) o1).getId();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.androidx.navigation.NavController.popBackStackInternal$default(o1, i2, i3, i4, i5, o6);
                case 40:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i8 >= i1) { block = 44; continue; }
                case 41:
                    i1 = ((int[]) o0)[i8];
                    i2 = i8 + 1;
                    o3 = ((Object[]) o11)[i8];
                    o4 = ((api.androidx.navigation.NavController) o7).findDestination(i1);
                    if (o4 == null) { block = 43; continue; }
                case 42:
                    o1 = api.androidx.navigation.NavController$handleDeepLink$2.$allocate();
                    ((api.androidx.navigation.NavController$handleDeepLink$2) o1).$init(o4, o7);
                    o1 = api.androidx.navigation.NavOptionsBuilderKt.navOptions(o1);
                    ((api.androidx.navigation.NavController) o7).navigate(o4, o3, o1, o9);
                    i8 = i2;
                    block = 40; continue;
                case 43:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o2 = ((api.androidx.navigation.NavController) o7).context;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(o2, i1);
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o12);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " cannot be found from the current destination ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 44:
                    ((api.androidx.navigation.NavController) o7).deepLinkHandled = i10;
                    return i10;
                case 45:
                    o1 = ((api.androidx.navigation.NavController) o7)._graph;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = i8;
                case 46:
                    if (i3 >= i2) { block = 60; continue; }
                case 47:
                    i4 = ((int[]) o0)[i3];
                    o5 = ((Object[]) o11)[i3];
                    if (i3 != 0) { block = 49; continue; }
                case 48:
                    o6 = ((api.androidx.navigation.NavController) o7)._graph;
                    block = 50; continue;
                case 49:
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o6 = ((api.androidx.navigation.NavGraph) o1).findNode(i4);
                case 50:
                    if (o6 == null) { block = 59; continue; }
                case 51:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    i4 = i4 - i10;
                    if (i3 == i4) { block = 57; continue; }
                case 52:
                    i4 = (o6 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i4 == 0) { block = 58; continue; }
                case 53:
                    o6 = bridge.Runtime.cast(o6, api.androidx.navigation.NavGraph.class);
                case 54:
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    i1 = ((api.androidx.navigation.NavGraph) o6).getStartDestinationId();
                    o1 = ((api.androidx.navigation.NavGraph) o6).findNode(i1);
                    i1 = (o1 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 56; continue; }
                case 55:
                    i1 = ((api.androidx.navigation.NavGraph) o6).getStartDestinationId();
                    o1 = ((api.androidx.navigation.NavGraph) o6).findNode(i1);
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.androidx.navigation.NavGraph.class);
                    block = 54; continue;
                case 56:
                    o1 = o6;
                    block = 58; continue;
                case 57:
                    o13 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o13).$init();
                    o4 = ((api.androidx.navigation.NavController) o7)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    i14 = ((api.androidx.navigation.NavDestination) o4).getId();
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    i15 = 1;
                    i16 = 0;
                    o16 = null;
                    o4 = api.androidx.navigation.NavOptions$Builder.setPopUpTo$default(o13, i14, i15, i16, i17, o18);
                    o4 = ((api.androidx.navigation.NavOptions$Builder) o4).setEnterAnim(i8);
                    o4 = ((api.androidx.navigation.NavOptions$Builder) o4).setExitAnim(i8);
                    o4 = ((api.androidx.navigation.NavOptions$Builder) o4).build();
                    ((api.androidx.navigation.NavController) o7).navigate(o6, o5, o4, o9);
                case 58:
                    i3 = i3 + 1;
                    block = 46; continue;
                case 59:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o2 = ((api.androidx.navigation.NavController) o7).context;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(o2, i4);
                    o2 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o12);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " cannot be found in graph ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalStateException) o2).$init(o0);
                    throw (Throwable) o2;
                case 60:
                    ((api.androidx.navigation.NavController) o7).deepLinkHandled = i10;
                    return i10;
                case 61:
                    return i8;
            }
        }
    }

    /** navigate(I)V */
    public static void navigate2(Object self, int resId) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).navigate(resId, o0);
        return;
    }

    /** navigate(ILandroid/os/Bundle;)V */
    public static void navigate3(Object self, int resId, Object args) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).navigate(resId, args, o0);
        return;
    }

    /** navigate(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;)V */
    public static void navigate4(Object self, int resId, Object args, Object navOptions) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).navigate(resId, args, navOptions, o0);
        return;
    }

    /** navigate(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate5(Object self, int resId, Object args, Object arg3, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o0).l();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                case 3:
                    if (o0 == null) { block = 30; continue; }
                case 4:
                    o1 = ((api.androidx.navigation.NavDestination) o0).getAction(resId);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 9; continue; }
                case 5:
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    arg3 = ((api.androidx.navigation.NavAction) o1).getNavOptions();
                case 7:
                    i3 = ((api.androidx.navigation.NavAction) o1).getDestinationId();
                    o4 = ((api.androidx.navigation.NavAction) o1).getDefaultArguments();
                    if (o4 == null) { block = 10; continue; }
                case 8:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    ((api.android.os.Bundle) o2).putAll(o4);
                    block = 10; continue;
                case 9:
                    i3 = resId;
                case 10:
                    if (args == null) { block = 14; continue; }
                case 11:
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 13:
                    ((api.android.os.Bundle) o2).putAll(args);
                case 14:
                    if (i3 != 0) { block = 23; continue; }
                case 15:
                    if (arg3 == null) { block = 23; continue; }
                case 16:
                    iA2 = ((api.androidx.navigation.NavOptions) arg3).getPopUpToId();
                    i4 = -1;
                    if (iA2 != i4) { block = 18; continue; }
                case 17:
                    args = ((api.androidx.navigation.NavOptions) arg3).getPopUpToRoute();
                    if (args == null) { block = 23; continue; }
                case 18:
                    oA1 = ((api.androidx.navigation.NavOptions) arg3).getPopUpToRoute();
                    if (oA1 == null) { block = 20; continue; }
                case 19:
                    o6 = ((api.androidx.navigation.NavOptions) arg3).getPopUpToRoute();
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    i7 = ((api.androidx.navigation.NavOptions) arg3).isPopUpToInclusive();
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    api.androidx.navigation.NavController.popBackStack$default(o5, o6, i7, i8, i9, o10);
                    block = 22; continue;
                case 20:
                    resId = ((api.androidx.navigation.NavOptions) arg3).getPopUpToId();
                    if (resId == i4) { block = 22; continue; }
                case 21:
                    resId = ((api.androidx.navigation.NavOptions) arg3).getPopUpToId();
                    iA2 = ((api.androidx.navigation.NavOptions) arg3).isPopUpToInclusive();
                    ((api.androidx.navigation.NavController) self).popBackStack(resId, iA2);
                case 22:
                    return;
                case 23:
                    if (i3 == 0) { block = 29; continue; }
                case 24:
                    args = ((api.androidx.navigation.NavController) self).findDestination(i3);
                    if (args != null) { block = 28; continue; }
                case 25:
                    args = api.androidx.navigation.NavDestination.Companion;
                    arg3 = ((api.androidx.navigation.NavController) self).context;
                    arg3 = ((api.androidx.navigation.NavDestination$Companion) args).getDisplayName(arg3, i3);
                    navigatorExtras = " cannot be found from the current destination ";
                    if (o1 != null) { block = 27; continue; }
                case 26:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    args = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) args).$init();
                    o1 = "Navigation action/destination ";
                    ((api.java.lang.StringBuilder) args).append(o1);
                    ((api.java.lang.StringBuilder) args).append(arg3);
                    ((api.java.lang.StringBuilder) args).append(navigatorExtras);
                    ((api.java.lang.StringBuilder) args).append$2(o0);
                    args = ((api.java.lang.StringBuilder) args).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(args);
                    throw (Throwable) oA1;
                case 27:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Navigation destination ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg3 = " referenced from action ";
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg3 = ((api.androidx.navigation.NavController) self).context;
                    oA1 = ((api.androidx.navigation.NavDestination$Companion) args).getDisplayName(arg3, resId);
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(navigatorExtras);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    args = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) args).$init(oA1);
                    throw (Throwable) args;
                case 28:
                    ((api.androidx.navigation.NavController) self).navigate(args, o2, arg3, navigatorExtras);
                    return;
                case 29:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    args = "Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo";
                    args = ((api.java.lang.Object) args).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(args);
                    throw (Throwable) oA1;
                case 30:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    args = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) args).$init();
                    arg3 = "No current destination found. Ensure a navigation graph has been set for NavController ";
                    ((api.java.lang.StringBuilder) args).append(arg3);
                    ((api.java.lang.StringBuilder) args).append$2(self);
                    iA3 = 46;
                    ((api.java.lang.StringBuilder) args).append$3(iA3);
                    args = ((api.java.lang.StringBuilder) args).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(args);
                    throw (Throwable) oA1;
            }
        }
    }

    /** navigate(Landroid/net/Uri;)V */
    public static void navigate6(Object self, Object deepLink) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "deepLink";
        api.kotlin.jvm.internal.Intrinsics.g(deepLink, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest) o0).$init(deepLink, o1, o1);
        ((api.androidx.navigation.NavController) self).navigate(o0);
        return;
    }

    /** navigate(Landroid/net/Uri;Landroidx/navigation/NavOptions;)V */
    public static void navigate7(Object self, Object deepLink, Object navOptions) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "deepLink";
        api.kotlin.jvm.internal.Intrinsics.g(deepLink, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest) o0).$init(deepLink, o1, o1);
        ((api.androidx.navigation.NavController) self).navigate2(o0, navOptions, o1);
        return;
    }

    /** navigate(Landroid/net/Uri;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate8(Object self, Object deepLink, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "deepLink";
        api.kotlin.jvm.internal.Intrinsics.g(deepLink, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest) o0).$init(deepLink, o1, o1);
        ((api.androidx.navigation.NavController) self).navigate2(o0, navOptions, navigatorExtras);
        return;
    }

    /** navigate(Landroidx/navigation/NavDeepLinkRequest;)V */
    public static void navigate9(Object self, Object request) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).navigate(request, o0);
        return;
    }

    /** navigate(Landroidx/navigation/NavDeepLinkRequest;Landroidx/navigation/NavOptions;)V */
    public static void navigate10(Object self, Object request, Object navOptions) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).navigate2(request, navOptions, o0);
        return;
    }

    /** navigate(Landroidx/navigation/NavDeepLinkRequest;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate11(Object self, Object arg1, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "request";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.androidx.navigation.NavGraph) o0).matchDeepLink(arg1);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o0).getDestination();
                    o2 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o0).getMatchingArgs();
                    o1 = ((api.androidx.navigation.NavDestination) o1).addInDefaultArgs(o2);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                case 4:
                    o0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o0).getDestination();
                    o2 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o2).$init();
                    o3 = ((api.androidx.navigation.NavDeepLinkRequest) arg1).getUri();
                    o4 = ((api.androidx.navigation.NavDeepLinkRequest) arg1).getMimeType();
                    ((api.android.content.Intent) o2).setDataAndType(o3, o4);
                    arg1 = ((api.androidx.navigation.NavDeepLinkRequest) arg1).getAction();
                    ((api.android.content.Intent) o2).setAction(arg1);
                    arg1 = "android-support-nav:controller:deepLinkIntent";
                    ((api.android.os.Bundle) o1).putParcelable(arg1, o2);
                    ((api.androidx.navigation.NavController) self).navigate(o0, o1, navOptions, navigatorExtras);
                    return;
                case 5:
                    navOptions = api.java.lang.IllegalArgumentException.$allocate();
                    navigatorExtras = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) navigatorExtras).$init();
                    o0 = "Navigation destination that matches request ";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(o0);
                    ((api.java.lang.StringBuilder) navigatorExtras).append$2(arg1);
                    arg1 = " cannot be found in the navigation graph ";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(arg1);
                    arg1 = ((api.androidx.navigation.NavController) self)._graph;
                    ((api.java.lang.StringBuilder) navigatorExtras).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) navigatorExtras).$toString();
                    ((api.java.lang.IllegalArgumentException) navOptions).$init(arg1);
                    throw (Throwable) navOptions;
                case 6:
                    navOptions = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) navOptions).$init();
                    navigatorExtras = "Cannot navigate to ";
                    ((api.java.lang.StringBuilder) navOptions).append(navigatorExtras);
                    ((api.java.lang.StringBuilder) navOptions).append$2(arg1);
                    arg1 = ". Navigation graph has not been set for NavController ";
                    ((api.java.lang.StringBuilder) navOptions).append(arg1);
                    ((api.java.lang.StringBuilder) navOptions).append$2(self);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) navOptions).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) navOptions).$toString();
                    navOptions = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) navOptions).$init(arg1);
                    throw (Throwable) navOptions;
            }
        }
    }

    /** navigate(Landroidx/navigation/NavDirections;)V */
    public static void navigate12(Object self, Object directions) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "directions";
        api.kotlin.jvm.internal.Intrinsics.g(directions, o0);
        i0 = ((api.androidx.navigation.NavDirections) directions).getActionId();
        directions = ((api.androidx.navigation.NavDirections) directions).getArguments();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavController) self).navigate(i0, directions, o1);
        return;
    }

    /** navigate(Landroidx/navigation/NavDirections;Landroidx/navigation/NavOptions;)V */
    public static void navigate13(Object self, Object directions, Object navOptions) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "directions";
        api.kotlin.jvm.internal.Intrinsics.g(directions, o0);
        i0 = ((api.androidx.navigation.NavDirections) directions).getActionId();
        directions = ((api.androidx.navigation.NavDirections) directions).getArguments();
        ((api.androidx.navigation.NavController) self).navigate(i0, directions, navOptions);
        return;
    }

    /** navigate(Landroidx/navigation/NavDirections;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate14(Object self, Object directions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "directions";
        api.kotlin.jvm.internal.Intrinsics.g(directions, o0);
        o0 = "navigatorExtras";
        api.kotlin.jvm.internal.Intrinsics.g(navigatorExtras, o0);
        i0 = ((api.androidx.navigation.NavDirections) directions).getActionId();
        directions = ((api.androidx.navigation.NavDirections) directions).getArguments();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavController) self).navigate(i0, directions, o1, navigatorExtras);
        return;
    }

    /** navigate(Ljava/lang/String;)V */
    public static void navigate$15(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        api.androidx.navigation.NavController.navigate$default(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** navigate(Ljava/lang/String;Landroidx/navigation/NavOptions;)V */
    public static void navigate$16(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        api.androidx.navigation.NavController.navigate$default(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** navigate(Ljava/lang/String;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate15(Object self, Object route, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(route, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.Companion;
        o1 = api.androidx.navigation.NavDestination.Companion;
        route = ((api.androidx.navigation.NavDestination$Companion) o1).createRoute(route);
        route = api.android.net.Uri.parse(route);
        o1 = "Uri.parse(this)";
        api.kotlin.jvm.internal.Intrinsics.c(route, o1);
        route = ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) o0).fromUri(route);
        route = ((api.androidx.navigation.NavDeepLinkRequest$Builder) route).build();
        ((api.androidx.navigation.NavController) self).navigate2(route, navOptions, navigatorExtras);
        return;
    }

    /** navigate(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void navigate16(Object self, Object route, Object builder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(route, o0);
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        o3 = api.androidx.navigation.NavOptionsBuilderKt.navOptions(builder);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = route;
        api.androidx.navigation.NavController.navigate$default(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** navigateUp()Z */
    public static int navigateUp(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavController) self).getDestinationCountOnBackStack();
                    i1 = 1;
                    if (i0 != i1) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) self).activity;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.android.app.Activity) o0).getIntent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.content.Intent) o0).getExtras();
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = "android-support-nav:controller:deepLinkIds";
                    o1 = ((api.android.os.BaseBundle) o0).getIntArray(o1);
                case 7:
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.androidx.navigation.NavController) self).tryRelaunchUpToExplicitStack();
                    return i0;
                case 9:
                    i0 = ((api.androidx.navigation.NavController) self).tryRelaunchUpToGeneratedStack();
                    return i0;
                case 10:
                    i0 = ((api.androidx.navigation.NavController) self).popBackStack();
                    return i0;
            }
        }
    }

    /** popBackStack()Z */
    public static int popBackStack(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).getCurrentDestination();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i1 = 1;
                    i0 = ((api.androidx.navigation.NavController) self).popBackStack(i0, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** popBackStack(IZ)Z */
    public static int popBackStack2(Object self, int destinationId, int inclusive) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        destinationId = ((api.androidx.navigation.NavController) self).popBackStack(destinationId, inclusive, i0);
        return destinationId;
    }

    /** popBackStack(IZZ)Z */
    public static int popBackStack3(Object self, int destinationId, int inclusive, int saveState) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    destinationId = ((api.androidx.navigation.NavController) self).popBackStackInternal(destinationId, inclusive, saveState);
                    if (destinationId == 0) { block = 3; continue; }
                case 1:
                    destinationId = ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                    if (destinationId == 0) { block = 3; continue; }
                case 2:
                    destinationId = 1;
                    block = 4; continue;
                case 3:
                    destinationId = 0;
                    oA1 = null;
                case 4:
                    return destinationId;
            }
        }
    }

    /** popBackStack(Ljava/lang/String;Z)Z */
    public static int popBackStack$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        i3 = arg2;
        iA1 = api.androidx.navigation.NavController.popBackStack$default(o1, o2, i3, i4, i5, o6);
        return iA1;
    }

    /** popBackStack(Ljava/lang/String;ZZ)Z */
    public static int popBackStack4(Object self, Object route, int inclusive, int saveState) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.g(route, o0);
                    iA1 = ((api.androidx.navigation.NavController) self).popBackStackInternal(route, inclusive, saveState);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    route = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** popBackStackFromNavigator$navigation_runtime_release(Landroidx/navigation/NavBackStackEntry;Lt7/a;)V */
    public static void popBackStackFromNavigator(Object self, Object popUpTo, Object onComplete) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.g(popUpTo, o0);
                    o0 = "onComplete";
                    api.kotlin.jvm.internal.Intrinsics.g(onComplete, o0);
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).indexOf(popUpTo);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    onComplete = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) onComplete).$init();
                    o0 = "Ignoring pop of ";
                    ((api.java.lang.StringBuilder) onComplete).append(o0);
                    ((api.java.lang.StringBuilder) onComplete).append$2(popUpTo);
                    popUpTo = " as it was not found on the current back stack";
                    ((api.java.lang.StringBuilder) onComplete).append(popUpTo);
                    popUpTo = ((api.java.lang.StringBuilder) onComplete).$toString();
                    onComplete = "NavController";
                    api.android.util.Log.i(onComplete, popUpTo);
                    return;
                case 2:
                    i1 = 1;
                    i0 = i0 + i1;
                    o2 = ((api.androidx.navigation.NavController) self).backQueue;
                    i2 = ((api.f7.AbstractMutableList) o2).size();
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = ((api.f7.ArrayDeque) o2).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    i0 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.navigation.NavController) self).popBackStackInternal(i0, i1, i2);
                case 4:
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    o4 = popUpTo;
                    api.androidx.navigation.NavController.popEntryFromBackStack$default(o3, o4, i5, o6, i7, o8);
                    ((api.t7.Functions$a) onComplete).invoke();
                    ((api.androidx.navigation.NavController) self).updateOnBackPressedCallbackEnabled();
                    ((api.androidx.navigation.NavController) self).dispatchOnDestinationChanged();
                    return;
            }
        }
    }

    /** populateVisibleEntries$navigation_runtime_release()Ljava/util/List; */
    public static Object populateVisibleEntries(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    o2 = ((api.androidx.navigation.NavigatorState) o2).getTransitionsInProgress();
                    o2 = ((api.S8.StateFlow$w) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Iterable.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavBackStackEntry.class);
                    i6 = ((api.java.util.List) o0).contains(o5);
                    if (i6 != 0) { block = 3; continue; }
                case 5:
                    o5 = ((api.androidx.navigation.NavBackStackEntry) o5).getMaxLifecycle();
                    o6 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i5 = ((api.androidx.lifecycle.Lifecycle$State) o5).isAtLeast(o6);
                    if (i5 != 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 3; continue;
                case 7:
                    api.f7.q.C(o0, o3);
                    block = 1; continue;
                case 8:
                    o1 = ((api.androidx.navigation.NavController) self).backQueue;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                    i5 = ((api.java.util.List) o0).contains(o4);
                    if (i5 != 0) { block = 9; continue; }
                case 11:
                    o4 = ((api.androidx.navigation.NavBackStackEntry) o4).getMaxLifecycle();
                    o5 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i4 = ((api.androidx.lifecycle.Lifecycle$State) o4).isAtLeast(o5);
                    if (i4 == 0) { block = 9; continue; }
                case 12:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 13:
                    api.f7.q.C(o0, o2);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getDestination();
                    i3 = (o3 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 14; continue; }
                case 16:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 14; continue;
                case 17:
                    return o1;
            }
        }
    }

    /** removeOnDestinationChangedListener(Landroidx/navigation/NavController$OnDestinationChangedListener;)V */
    public static void removeOnDestinationChangedListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.androidx.navigation.NavController) self).onDestinationChangedListeners;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(listener);
        return;
    }

    /** restoreState(Landroid/os/Bundle;)V */
    public static void restoreState(Object self, Object navState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (navState != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).context;
                    o0 = ((api.android.content.Context) o0).getClassLoader();
                    ((api.android.os.Bundle) navState).setClassLoader(o0);
                    o0 = "android-support-nav:controller:navigatorState";
                    o0 = ((api.android.os.Bundle) navState).getBundle(o0);
                    ((api.androidx.navigation.NavController) self).navigatorStateToRestore = o0;
                    o0 = "android-support-nav:controller:backStack";
                    o0 = ((api.android.os.Bundle) navState).getParcelableArray(o0);
                    ((api.androidx.navigation.NavController) self).backStackToRestore = o0;
                    o0 = ((api.androidx.navigation.NavController) self).backStackStates;
                    ((api.java.util.Map) o0).clear();
                    o0 = "android-support-nav:controller:backStackDestIds";
                    o0 = ((api.android.os.BaseBundle) navState).getIntArray(o0);
                    o1 = "android-support-nav:controller:backStackIds";
                    o1 = ((api.android.os.Bundle) navState).getStringArrayList(o1);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 5:
                    if (i3 >= i2) { block = 7; continue; }
                case 6:
                    i5 = ((int[]) o0)[i3];
                    i6 = i4 + 1;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o7 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o4 = ((api.java.util.ArrayList) o1).get(i4);
                    ((api.java.util.Map) o7).put(o5, o4);
                    i3 = i3 + 1;
                    i4 = i6;
                    block = 5; continue;
                case 7:
                    o0 = "android-support-nav:controller:backStackStates";
                    o0 = ((api.android.os.Bundle) navState).getStringArrayList(o0);
                    if (o0 == null) { block = 15; continue; }
                case 8:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "android-support-nav:controller:backStackStates:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = ((api.android.os.Bundle) navState).getParcelableArray(o2);
                    if (o2 == null) { block = 9; continue; }
                case 11:
                    o3 = ((api.androidx.navigation.NavController) self).backStackStates;
                    o4 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    o4 = api.f7.ArrayDeque.$allocate();
                    i5 = java.lang.reflect.Array.getLength(o2);
                    ((api.f7.ArrayDeque) o4).$init(i5);
                    o2 = api.kotlin.jvm.internal.ArrayIterator$c.a(o2);
                case 12:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.android.os.Parcelable.class);
                    o6 = "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavBackStackEntryState.class);
                    ((api.f7.ArrayDeque) o4).add(o5);
                    block = 12; continue;
                case 14:
                    ((api.java.util.Map) o3).put(o1, o4);
                    block = 9; continue;
                case 15:
                    o0 = "android-support-nav:controller:deepLinkHandled";
                    iA1 = ((api.android.os.BaseBundle) navState).getBoolean(o0);
                    ((api.androidx.navigation.NavController) self).deepLinkHandled = iA1;
                    return;
            }
        }
    }

    /** saveState()Landroid/os/Bundle; */
    public static Object saveState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o2 = ((api.androidx.navigation.NavigatorProvider) o2).getNavigators();
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.Navigator.class);
                    o3 = ((api.androidx.navigation.Navigator) o3).onSaveState();
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(o4);
                    ((api.android.os.Bundle) o1).putBundle(o4, o3);
                    block = 1; continue;
                case 4:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = "android-support-nav:controller:navigatorState:names";
                    ((api.android.os.Bundle) o1).putStringArrayList(o3, o0);
                    o0 = "android-support-nav:controller:navigatorState";
                    ((api.android.os.Bundle) o2).putBundle(o0, o1);
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 10:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.AbstractMutableList) o0).size();
                    o0 = new api.android.os.Parcelable[i0];
                    o3 = ((api.androidx.navigation.NavController) self).backQueue;
                    o3 = ((api.java.util.AbstractCollection) o3).iterator();
                    i4 = i1;
                case 11:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavBackStackEntry.class);
                    i6 = i4 + 1;
                    o7 = api.androidx.navigation.NavBackStackEntryState.$allocate();
                    ((api.androidx.navigation.NavBackStackEntryState) o7).$init(o5);
                    ((Object[]) o0)[i4] = o7;
                    i4 = i6;
                    block = 11; continue;
                case 13:
                    o3 = "android-support-nav:controller:backStack";
                    ((api.android.os.Bundle) o2).putParcelableArray(o3, o0);
                case 14:
                    o0 = ((api.androidx.navigation.NavController) self).backStackMap;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 21; continue; }
                case 15:
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 17:
                    o0 = ((api.androidx.navigation.NavController) self).backStackMap;
                    i0 = ((api.java.util.Map) o0).size();
                    o0 = new int[i0];
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                    i5 = i1;
                case 18:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o6).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o6 = ((api.java.util.Map$Entry) o6).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    i8 = i5 + 1;
                    ((int[]) o0)[i5] = i7;
                    ((api.java.util.Collection) o3).add(o6);
                    i5 = i8;
                    block = 18; continue;
                case 20:
                    o4 = "android-support-nav:controller:backStackDestIds";
                    ((api.android.os.BaseBundle) o2).putIntArray(o4, o0);
                    o0 = "android-support-nav:controller:backStackIds";
                    ((api.android.os.Bundle) o2).putStringArrayList(o0, o3);
                case 21:
                    o0 = ((api.androidx.navigation.NavController) self).backStackStates;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 33; continue; }
                case 22:
                    if (o2 != null) { block = 24; continue; }
                case 23:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 24:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o3 = ((api.androidx.navigation.NavController) self).backStackStates;
                    o3 = ((api.java.util.Map) o3).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 25:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 32; continue; }
                case 26:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.f7.ArrayDeque.class);
                    ((api.java.util.Collection) o0).add(o5);
                    i6 = ((api.f7.AbstractMutableList) o4).size();
                    o6 = new api.android.os.Parcelable[i6];
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                    i7 = i1;
                case 27:
                    i8 = ((api.java.util.Iterator) o4).hasNext();
                    if (i8 == 0) { block = 31; continue; }
                case 28:
                    o8 = ((api.java.util.Iterator) o4).next();
                    i9 = i7 + 1;
                    if (i7 >= 0) { block = 30; continue; }
                case 29:
                    api.f7.q.w();
                case 30:
                    o8 = bridge.Runtime.cast(o8, api.androidx.navigation.NavBackStackEntryState.class);
                    ((Object[]) o6)[i7] = o8;
                    i7 = i9;
                    block = 27; continue;
                case 31:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o7 = "android-support-nav:controller:backStackStates:";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.android.os.Bundle) o2).putParcelableArray(o4, o6);
                    block = 25; continue;
                case 32:
                    o1 = "android-support-nav:controller:backStackStates";
                    ((api.android.os.Bundle) o2).putStringArrayList(o1, o0);
                case 33:
                    i0 = ((api.androidx.navigation.NavController) self).deepLinkHandled;
                    if (i0 == 0) { block = 37; continue; }
                case 34:
                    if (o2 != null) { block = 36; continue; }
                case 35:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 36:
                    o0 = "android-support-nav:controller:deepLinkHandled";
                    i1 = ((api.androidx.navigation.NavController) self).deepLinkHandled;
                    ((api.android.os.BaseBundle) o2).putBoolean(o0, i1);
                case 37:
                    return o2;
            }
        }
    }

    /** setGraph(I)V */
    public static void setGraph(Object self, int graphResId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.androidx.navigation.NavController) self).getNavInflater();
        oA1 = ((api.androidx.navigation.NavInflater) o0).inflate(graphResId);
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).setGraph(oA1, o0);
        return;
    }

    /** setGraph(ILandroid/os/Bundle;)V */
    public static void setGraph2(Object self, int graphResId, Object startDestinationArgs) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.navigation.NavController) self).getNavInflater();
        oA1 = ((api.androidx.navigation.NavInflater) o0).inflate(graphResId);
        ((api.androidx.navigation.NavController) self).setGraph(oA1, startDestinationArgs);
        return;
    }

    /** setGraph(Landroidx/navigation/NavGraph;)V */
    public static void setGraph3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "graph";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavController) self).setGraph(arg1, o0);
        return;
    }

    /** setGraph(Landroidx/navigation/NavGraph;Landroid/os/Bundle;)V */
    public static void setGraph4(Object self, Object graph, Object startDestinationArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "graph";
                    api.kotlin.jvm.internal.Intrinsics.g(graph, o0);
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, graph);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) self)._graph;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.androidx.navigation.NavController) self).backStackMap;
                    o2 = ((api.java.util.Map) o2).keySet();
                    ((api.java.util.ArrayList) o1).$init(o2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    o3 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.androidx.navigation.NavController) self).clearBackStackInternal(i2);
                    block = 3; continue;
                case 5:
                    i4 = ((api.androidx.navigation.NavDestination) o0).getId();
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    api.androidx.navigation.NavController.popBackStackInternal$default(o3, i4, i5, i6, i7, o8);
                case 6:
                    ((api.androidx.navigation.NavController) self)._graph = graph;
                    ((api.androidx.navigation.NavController) self).onGraphCreated(startDestinationArgs);
                    block = 20; continue;
                case 7:
                    startDestinationArgs = ((api.androidx.navigation.NavGraph) graph).getNodes();
                    iA2 = ((api.androidx.collection.SparseArrayCompat) startDestinationArgs).size();
                    i0 = 0;
                    o0 = null;
                case 8:
                    if (i0 >= iA2) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.navigation.NavGraph) graph).getNodes();
                    o1 = ((api.androidx.collection.SparseArrayCompat) o1).valueAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDestination.class);
                    o2 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.androidx.navigation.NavGraph) o2).getNodes();
                    i2 = ((api.androidx.collection.SparseArrayCompat) o2).keyAt(i0);
                    o3 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o3 = ((api.androidx.navigation.NavGraph) o3).getNodes();
                    ((api.androidx.collection.SparseArrayCompat) o3).replace(i2, o1);
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    startDestinationArgs = ((api.androidx.navigation.NavController) self).backQueue;
                    startDestinationArgs = ((api.java.lang.Iterable) startDestinationArgs).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) startDestinationArgs).hasNext();
                    if (i0 == 0) { block = 20; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) startDestinationArgs).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = api.androidx.navigation.NavDestination.Companion;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o0).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination$Companion) o1).getHierarchy(o2);
                    o1 = api.M8.k.F(o1);
                    o1 = api.f7.q.S(o1);
                    o2 = ((api.androidx.navigation.NavController) self)._graph;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDestination.class);
                    o4 = ((api.androidx.navigation.NavController) self)._graph;
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 17; continue; }
                case 15:
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o2, graph);
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    block = 13; continue;
                case 17:
                    i4 = (o2 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i4 == 0) { block = 13; continue; }
                case 18:
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavGraph.class);
                    i3 = ((api.androidx.navigation.NavDestination) o3).getId();
                    o2 = ((api.androidx.navigation.NavGraph) o2).findNode(i3);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    block = 13; continue;
                case 19:
                    ((api.androidx.navigation.NavBackStackEntry) o0).setDestination(o2);
                    block = 11; continue;
                case 20:
                    return;
            }
        }
    }

    /** setHostLifecycleState$navigation_runtime_release(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void setHostLifecycleState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.navigation.NavController) self).hostLifecycleState = arg1;
        return;
    }

    /** setLifecycleOwner(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void setLifecycleOwner(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleOwner;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(owner, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleOwner;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.navigation.NavController) self).lifecycleObserver;
                    ((api.androidx.lifecycle.Lifecycle) o0).removeObserver(o1);
                case 5:
                    ((api.androidx.navigation.NavController) self).lifecycleOwner = owner;
                    owner = ((api.androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleObserver;
                    ((api.androidx.lifecycle.Lifecycle) owner).addObserver(o0);
                    return;
            }
        }
    }

    /** setNavigatorProvider(Landroidx/navigation/NavigatorProvider;)V */
    public static void setNavigatorProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navigatorProvider";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) self)._navigatorProvider = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "NavigatorProvider must be set before setGraph call";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setOnBackPressedDispatcher(Landroidx/activity/OnBackPressedDispatcher;)V */
    public static void setOnBackPressedDispatcher(Object self, Object dispatcher) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dispatcher";
                    api.kotlin.jvm.internal.Intrinsics.g(dispatcher, o0);
                    o0 = ((api.androidx.navigation.NavController) self).onBackPressedDispatcher;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(dispatcher, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleOwner;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.navigation.NavController) self).onBackPressedCallback;
                    ((api.androidx.activity.OnBackPressedCallback) o1).remove();
                    ((api.androidx.navigation.NavController) self).onBackPressedDispatcher = dispatcher;
                    o1 = ((api.androidx.navigation.NavController) self).onBackPressedCallback;
                    ((api.androidx.activity.OnBackPressedDispatcher) dispatcher).addCallback(o0, o1);
                    dispatcher = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleObserver;
                    ((api.androidx.lifecycle.Lifecycle) dispatcher).removeObserver(o0);
                    o0 = ((api.androidx.navigation.NavController) self).lifecycleObserver;
                    ((api.androidx.lifecycle.Lifecycle) dispatcher).addObserver(o0);
                    return;
                case 4:
                    dispatcher = api.java.lang.IllegalStateException.$allocate();
                    o0 = "You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) dispatcher).$init(o0);
                    throw (Throwable) dispatcher;
            }
        }
    }

    /** setViewModelStore(Landroidx/lifecycle/ViewModelStore;)V */
    public static void setViewModelStore(Object self, Object viewModelStore) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "viewModelStore";
                    api.kotlin.jvm.internal.Intrinsics.g(viewModelStore, o0);
                    o0 = ((api.androidx.navigation.NavController) self).viewModel;
                    o1 = api.androidx.navigation.NavControllerViewModel.Companion;
                    o2 = ((api.androidx.navigation.NavControllerViewModel$Companion) o1).getInstance(viewModelStore);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    i0 = ((api.f7.ArrayDeque) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    viewModelStore = ((api.androidx.navigation.NavControllerViewModel$Companion) o1).getInstance(viewModelStore);
                    ((api.androidx.navigation.NavController) self).viewModel = viewModelStore;
                    return;
                case 4:
                    viewModelStore = api.java.lang.IllegalStateException.$allocate();
                    o0 = "ViewModelStore should be set before setGraph call";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) viewModelStore).$init(o0);
                    throw (Throwable) viewModelStore;
            }
        }
    }

    /** unlinkChildFromParent$navigation_runtime_release(Landroidx/navigation/NavBackStackEntry;)Landroidx/navigation/NavBackStackEntry; */
    public static Object unlinkChildFromParent(Object self, Object child) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    o0 = ((api.androidx.navigation.NavController) self).childToParentEntries;
                    child = ((api.java.util.Map) o0).remove(child);
                    child = bridge.Runtime.cast(child, api.androidx.navigation.NavBackStackEntry.class);
                    i0 = 0;
                    o0 = null;
                    if (child != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    o1 = ((api.java.util.Map) o1).get(child);
                    o1 = bridge.Runtime.cast(o1, api.java.util.concurrent.atomic.AtomicInteger.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).decrementAndGet();
                    o0 = api.java.lang.Integer.valueOf(i0);
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.navigation.NavController) self)._navigatorProvider;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) child).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination) o1).getNavigatorName();
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator2(o1);
                    o1 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o0 = ((api.java.util.Map) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o0).markTransitionComplete(child);
                case 9:
                    o0 = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    ((api.java.util.Map) o0).remove(child);
                case 10:
                    return child;
            }
        }
    }

    /** updateBackStackLifecycle$navigation_runtime_release()V */
    public static void updateBackStackLifecycle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavController) self).backQueue;
                    o0 = api.f7.q.b1(o0);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.f7.q.w0(o0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getDestination();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    i3 = (o1 instanceof api.androidx.navigation.FloatingWindow ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    o3 = api.f7.q.K0(o0);
                    o3 = ((api.java.util.List) o3).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                    o4 = ((api.androidx.navigation.NavBackStackEntry) o4).getDestination();
                    ((api.java.util.List) o2).add(o4);
                    i5 = (o4 instanceof api.androidx.navigation.FloatingWindow ? 1 : 0);
                    if (i5 != 0) { block = 4; continue; }
                case 6:
                    i4 = (o4 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i4 != 0) { block = 4; continue; }
                case 7:
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = api.f7.q.K0(o0);
                    o4 = ((api.java.util.List) o4).iterator();
                case 8:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 37; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavBackStackEntry.class);
                    o6 = ((api.androidx.navigation.NavBackStackEntry) o5).getMaxLifecycle();
                    o7 = ((api.androidx.navigation.NavBackStackEntry) o5).getDestination();
                    if (o1 == null) { block = 27; continue; }
                case 10:
                    i8 = ((api.androidx.navigation.NavDestination) o7).getId();
                    i9 = ((api.androidx.navigation.NavDestination) o1).getId();
                    if (i8 != i9) { block = 27; continue; }
                case 11:
                    o8 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    if (o6 == o8) { block = 23; continue; }
                case 12:
                    o6 = ((api.androidx.navigation.NavController) self).getNavigatorProvider();
                    o9 = ((api.androidx.navigation.NavBackStackEntry) o5).getDestination();
                    o9 = ((api.androidx.navigation.NavDestination) o9).getNavigatorName();
                    o6 = ((api.androidx.navigation.NavigatorProvider) o6).getNavigator2(o9);
                    o9 = ((api.androidx.navigation.NavController) self).navigatorState;
                    o6 = ((api.java.util.Map) o9).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    if (o6 == null) { block = 16; continue; }
                case 13:
                    o6 = ((api.androidx.navigation.NavigatorState) o6).getTransitionsInProgress();
                    if (o6 == null) { block = 16; continue; }
                case 14:
                    o6 = ((api.S8.StateFlow$w) o6).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.util.Set.class);
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    i6 = ((api.java.util.Set) o6).contains(o5);
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    block = 17; continue;
                case 16:
                    i6 = 0;
                    o6 = null;
                case 17:
                    o9 = api.java.lang.Boolean.TRUE;
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o9);
                    if (i6 != 0) { block = 22; continue; }
                case 18:
                    o6 = ((api.androidx.navigation.NavController) self).parentToChildCount;
                    o6 = ((api.java.util.Map) o6).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.java.util.concurrent.atomic.AtomicInteger.class);
                    if (o6 == null) { block = 21; continue; }
                case 19:
                    i6 = ((api.java.util.concurrent.atomic.AtomicInteger) o6).get();
                    if (i6 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    ((api.java.util.Map) o3).put(o5, o8);
                    block = 23; continue;
                case 22:
                    o6 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.java.util.Map) o3).put(o5, o6);
                case 23:
                    o5 = api.f7.q.n0(o2);
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavDestination.class);
                    if (o5 == null) { block = 26; continue; }
                case 24:
                    i5 = ((api.androidx.navigation.NavDestination) o5).getId();
                    i6 = ((api.androidx.navigation.NavDestination) o7).getId();
                    if (i5 != i6) { block = 26; continue; }
                case 25:
                    api.f7.q.J(o2);
                case 26:
                    o1 = ((api.androidx.navigation.NavDestination) o1).getParent();
                    block = 8; continue;
                case 27:
                    i8 = ((api.java.util.Collection) o2).isEmpty();
                    i8 = i8 ^ 1;
                    if (i8 == 0) { block = 36; continue; }
                case 28:
                    i7 = ((api.androidx.navigation.NavDestination) o7).getId();
                    o8 = api.f7.q.l0(o2);
                    o8 = bridge.Runtime.cast(o8, api.androidx.navigation.NavDestination.class);
                    i8 = ((api.androidx.navigation.NavDestination) o8).getId();
                    if (i7 != i8) { block = 36; continue; }
                case 29:
                    o7 = api.f7.q.J(o2);
                    o7 = bridge.Runtime.cast(o7, api.androidx.navigation.NavDestination.class);
                    o8 = api.androidx.lifecycle.Lifecycle$State.RESUMED;
                    if (o6 != o8) { block = 31; continue; }
                case 30:
                    o6 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.navigation.NavBackStackEntry) o5).setMaxLifecycle(o6);
                    block = 33; continue;
                case 31:
                    o8 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    if (o6 == o8) { block = 33; continue; }
                case 32:
                    ((api.java.util.Map) o3).put(o5, o8);
                case 33:
                    o5 = ((api.androidx.navigation.NavDestination) o7).getParent();
                    if (o5 == null) { block = 8; continue; }
                case 34:
                    i6 = ((api.java.util.List) o2).contains(o5);
                    if (i6 != 0) { block = 8; continue; }
                case 35:
                    ((api.java.util.List) o2).add(o5);
                    block = 8; continue;
                case 36:
                    o6 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    ((api.androidx.navigation.NavBackStackEntry) o5).setMaxLifecycle(o6);
                    block = 8; continue;
                case 37:
                    o0 = ((api.java.util.List) o0).iterator();
                case 38:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 42; continue; }
                case 39:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.java.util.HashMap) o3).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.Lifecycle$State.class);
                    if (o2 == null) { block = 41; continue; }
                case 40:
                    ((api.androidx.navigation.NavBackStackEntry) o1).setMaxLifecycle(o2);
                    block = 38; continue;
                case 41:
                    ((api.androidx.navigation.NavBackStackEntry) o1).updateState();
                    block = 38; continue;
                case 42:
                    return;
            }
        }
    }
}
