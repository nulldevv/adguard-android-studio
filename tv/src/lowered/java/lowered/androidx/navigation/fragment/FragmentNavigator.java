package lowered.androidx.navigation.fragment;

/** FragmentNavigator.kt (androidx.navigation.fragment.FragmentNavigator) */
public final class FragmentNavigator {
    /** Landroidx/navigation/fragment/FragmentNavigator$Companion; */
    public static Object Companion;
    public static final String KEY_SAVED_IDS = "androidx-nav-fragment:navigator:savedIds";
    public static final String TAG = "FragmentNavigator";
    public int containerId;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object fragmentManager;
    /** Landroidx/lifecycle/LifecycleEventObserver; */
    public Object fragmentObserver;
    /** Lkotlin/jvm/functions/Function1; */
    public Object fragmentViewObserver;
    /** Ljava/util/List; */
    public Object pendingOps;
    /** Ljava/util/Set; */
    public Object savedIds;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.fragment.FragmentNavigator$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.fragment.FragmentNavigator$Companion) o0).$init(o1);
        api.androidx.navigation.fragment.FragmentNavigator.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V */
    public static void initialize(Object self, Object context, Object fragmentManager, int containerId) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.f(fragmentManager, o0);
        ((api.androidx.navigation.Navigator) self).$init();
        ((api.androidx.navigation.fragment.FragmentNavigator) self).context = context;
        ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager = fragmentManager;
        ((api.androidx.navigation.fragment.FragmentNavigator) self).containerId = containerId;
        context = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) context).$init();
        ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.androidx.navigation.fragment.FragmentNavigator) self).pendingOps = context;
        context = api.androidx.navigation.fragment.b.$allocate();
        ((api.androidx.navigation.fragment.b) context).$init(self);
        ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentObserver = context;
        context = api.androidx.navigation.fragment.FragmentNavigator$fragmentViewObserver$1.$allocate();
        ((api.androidx.navigation.fragment.FragmentNavigator$fragmentViewObserver$1) context).$init(self);
        ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentViewObserver = context;
        return;
    }

    /** a(Landroidx/navigation/NavigatorState;Landroidx/navigation/fragment/FragmentNavigator;Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.androidx.navigation.fragment.FragmentNavigator.onAttach$lambda$3(arg1, arg2, arg3, arg4);
        return;
    }

    /** access$getFragmentViewObserver$p(Landroidx/navigation/fragment/FragmentNavigator;)Lkotlin/jvm/functions/Function1; */
    public static Object access$getFragmentViewObserver$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.fragment.FragmentNavigator) arg1).fragmentViewObserver;
        return arg1;
    }

    /** access$getState(Landroidx/navigation/fragment/FragmentNavigator;)Landroidx/navigation/NavigatorState; */
    public static Object access$getState(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.Navigator) arg1).getState();
        return arg1;
    }

    /** addPendingOps(Ljava/lang/String;ZZ)V */
    public static void addPendingOps(Object self, Object id, int isPop, int deduplicate) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (deduplicate == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.navigation.fragment.FragmentNavigator) self).pendingOps;
                    o0 = api.androidx.navigation.fragment.FragmentNavigator$addPendingOps$1.$allocate();
                    ((api.androidx.navigation.fragment.FragmentNavigator$addPendingOps$1) o0).$init(id);
                    api.n6.q.I(oA3, o0);
                case 2:
                    oA3 = ((api.androidx.navigation.fragment.FragmentNavigator) self).pendingOps;
                    oA2 = api.java.lang.Boolean.valueOf(isPop);
                    id = api.m6.Tuples$t.a(id, oA2);
                    ((api.java.util.List) oA3).add(id);
                    return;
            }
        }
    }

    /** addPendingOps$default(Landroidx/navigation/fragment/FragmentNavigator;Ljava/lang/String;ZZILjava/lang/Object;)V */
    public static void addPendingOps$default(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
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
                    arg4 = 1;
                case 5:
                    ((api.androidx.navigation.fragment.FragmentNavigator) arg1).addPendingOps(arg2, arg3, arg4);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: addPendingOps";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** attachObservers(Landroidx/navigation/NavBackStackEntry;Landroidx/fragment/app/Fragment;)V */
    public static void attachObservers(Object self, Object entry, Object fragment) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) fragment).getViewLifecycleOwnerLiveData();
        o1 = api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1.$allocate();
        ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) o1).$init(self, fragment, entry);
        entry = api.androidx.navigation.fragment.FragmentNavigator$sam$androidx_lifecycle_Observer$0.$allocate();
        ((api.androidx.navigation.fragment.FragmentNavigator$sam$androidx_lifecycle_Observer$0) entry).$init(o1);
        ((api.androidx.lifecycle.LiveData) o0).observe(fragment, entry);
        entry = ((api.androidx.fragment.app.Fragment) fragment).getLifecycle();
        fragment = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentObserver;
        ((api.androidx.lifecycle.Lifecycle) entry).addObserver(fragment);
        return;
    }

    /** b(Landroidx/navigation/fragment/FragmentNavigator;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.navigation.fragment.FragmentNavigator.fragmentObserver$lambda$1(arg1, arg2, arg3);
        return;
    }

    /** createFragmentTransaction(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object createFragmentTransaction(Object self, Object entry, Object navOptions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getDestination();
                    o1 = "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.FragmentNavigator$Destination.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) entry).getArguments();
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) o0).getClassName();
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.java.lang.String) o0).charAt(i2);
                    i4 = 46;
                    if (i3 != i4) { block = 2; continue; }
                case 1:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = ((api.androidx.navigation.fragment.FragmentNavigator) self).context;
                    o4 = ((api.android.content.Context) o4).getPackageName();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 2:
                    o3 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o3 = ((api.androidx.fragment.app.FragmentManager) o3).getFragmentFactory();
                    o4 = ((api.androidx.navigation.fragment.FragmentNavigator) self).context;
                    o4 = ((api.android.content.Context) o4).getClassLoader();
                    o0 = ((api.androidx.fragment.app.FragmentFactory) o3).instantiate(o4, o0);
                    o3 = "fragmentManager.fragment\u2026t.classLoader, className)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
                    ((api.androidx.fragment.app.Fragment) o0).setArguments(o1);
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).beginTransaction();
                    o3 = "fragmentManager.beginTransaction()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    i3 = -1;
                    if (navOptions == null) { block = 4; continue; }
                case 3:
                    i4 = ((api.androidx.navigation.NavOptions) navOptions).getEnterAnim();
                    block = 5; continue;
                case 4:
                    i4 = i3;
                case 5:
                    if (navOptions == null) { block = 7; continue; }
                case 6:
                    i5 = ((api.androidx.navigation.NavOptions) navOptions).getExitAnim();
                    block = 8; continue;
                case 7:
                    i5 = i3;
                case 8:
                    if (navOptions == null) { block = 10; continue; }
                case 9:
                    i6 = ((api.androidx.navigation.NavOptions) navOptions).getPopEnterAnim();
                    block = 11; continue;
                case 10:
                    i6 = i3;
                case 11:
                    if (navOptions == null) { block = 13; continue; }
                case 12:
                    iA2 = ((api.androidx.navigation.NavOptions) navOptions).getPopExitAnim();
                    block = 14; continue;
                case 13:
                    iA2 = i3;
                case 14:
                    if (i4 != i3) { block = 18; continue; }
                case 15:
                    if (i5 != i3) { block = 18; continue; }
                case 16:
                    if (i6 != i3) { block = 18; continue; }
                case 17:
                    if (iA2 == i3) { block = 30; continue; }
                case 18:
                    if (i4 == i3) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i4 = i2;
                case 21:
                    if (i5 == i3) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i5 = i2;
                case 24:
                    if (i6 == i3) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i6 = i2;
                case 27:
                    if (iA2 == i3) { block = 29; continue; }
                case 28:
                    i2 = iA2;
                case 29:
                    ((api.androidx.fragment.app.FragmentTransaction) o1).setCustomAnimations(i4, i5, i6, i2);
                case 30:
                    iA2 = ((api.androidx.navigation.fragment.FragmentNavigator) self).containerId;
                    entry = ((api.androidx.navigation.NavBackStackEntry) entry).getId();
                    ((api.androidx.fragment.app.FragmentTransaction) o1).replace(iA2, o0, entry);
                    ((api.androidx.fragment.app.FragmentTransaction) o1).setPrimaryNavigationFragment(o0);
                    iA1 = 1;
                    ((api.androidx.fragment.app.FragmentTransaction) o1).setReorderingAllowed(iA1);
                    return o1;
            }
        }
    }

    /** fragmentObserver$lambda$1(Landroidx/navigation/fragment/FragmentNavigator;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void fragmentObserver$lambda$1(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    if (arg3 != o0) { block = 9; continue; }
                case 1:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.fragment.app.Fragment.class);
                    o0 = ((api.androidx.navigation.Navigator) arg1).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getTransitionsInProgress();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getId();
                    o4 = ((api.androidx.fragment.app.Fragment) arg3).getTag();
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 == 0) { block = 2; continue; }
                case 4:
                    o1 = o2;
                    block = 2; continue;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    iA2 = 2;
                    iA2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA2);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Marking transition complete for entry ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(o1);
                    o0 = " due to fragment ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = " lifecycle reaching DESTROYED";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg3 = "FragmentNavigator";
                    api.android.util.Log.v(arg3, arg2);
                case 8:
                    arg1 = ((api.androidx.navigation.Navigator) arg1).getState();
                    ((api.androidx.navigation.NavigatorState) arg1).markTransitionComplete(o1);
                case 9:
                    return;
            }
        }
    }

    /** navigate(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate(Object self, Object arg1, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (navOptions == null) { block = 5; continue; }
                case 1:
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.androidx.navigation.NavOptions) navOptions).shouldRestoreState();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) arg1).getId();
                    i1 = ((api.java.util.Set) o1).remove(o2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getId();
                    ((api.androidx.fragment.app.FragmentManager) o0).restoreBackStack(o1);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o0).pushWithTransition(arg1);
                    return;
                case 5:
                    o6 = ((api.androidx.navigation.fragment.FragmentNavigator) self).createFragmentTransaction(arg1, navOptions);
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o0 = api.n6.q.z0(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o0, o1, i2, i3, i4, o5);
                case 8:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getId();
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o0, o1, i2, i3, i4, o5);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) arg1).getId();
                    ((api.androidx.fragment.app.FragmentTransaction) o6).addToBackStack(o0);
                case 9:
                    i0 = (navigatorExtras instanceof api.androidx.navigation.fragment.FragmentNavigator$Extras ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = navigatorExtras;
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.FragmentNavigator$Extras.class);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$Extras) o0).getSharedElements();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.androidx.fragment.app.FragmentTransaction) o6).addSharedElement(o2, o1);
                    block = 11; continue;
                case 13:
                    ((api.androidx.fragment.app.FragmentTransaction) o6).commit();
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Calling pushWithTransition via navigate() on entry ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "FragmentNavigator";
                    api.android.util.Log.v(o1, o0);
                case 15:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o0).pushWithTransition(arg1);
                    return;
            }
        }
    }

    /** onAttach$lambda$3(Landroidx/navigation/NavigatorState;Landroidx/navigation/fragment/FragmentNavigator;Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onAttach$lambda$3(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$state";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    arg3 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, arg3);
                    arg3 = ((api.androidx.navigation.NavigatorState) arg1).getBackStack();
                    arg3 = ((api.a8.StateFlow$w) arg3).getValue();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.List.class);
                    i0 = ((api.java.util.List) arg3).size();
                    arg3 = ((api.java.util.List) arg3).listIterator(i0);
                case 1:
                    i0 = ((api.java.util.ListIterator) arg3).hasPrevious();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.ListIterator) arg3).previous();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getId();
                    o2 = ((api.androidx.fragment.app.Fragment) arg4).getTag();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    iA2 = 2;
                    iA2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA2);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Attaching fragment ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg4);
                    o1 = " associated with entry ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append$2(o0);
                    o1 = " to FragmentManager ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator) arg2).fragmentManager;
                    ((api.java.lang.StringBuilder) arg3).append$2(o1);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    o1 = "FragmentNavigator";
                    api.android.util.Log.v(o1, arg3);
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.navigation.fragment.FragmentNavigator) arg2).attachObservers(o0, arg4);
                    ((api.androidx.navigation.fragment.FragmentNavigator) arg2).attachClearViewModel(arg4, o0, arg1);
                case 9:
                    return;
            }
        }
    }

    /** attachClearViewModel$navigation_fragment_release(Landroidx/fragment/app/Fragment;Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavigatorState;)V */
    public static void attachClearViewModel(Object self, Object arg1, Object entry, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "entry";
        api.kotlin.jvm.internal.Intrinsics.f(entry, o0);
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(state, o0);
        o0 = ((api.androidx.fragment.app.Fragment) arg1).getViewModelStore();
        o1 = "fragment.viewModelStore";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder.$allocate();
        ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) o1).$init();
        o2 = api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$viewModel$1$1.INSTANCE;
        o3 = api.androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o3);
        ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) o1).addInitializer(o4, o2);
        o1 = ((api.androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder) o1).build();
        o2 = api.androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
        o4 = api.androidx.lifecycle.ViewModelProvider.$allocate();
        ((api.androidx.lifecycle.ViewModelProvider) o4).$init(o0, o1, o2);
        o0 = ((api.androidx.lifecycle.ViewModelProvider) o4).get(o3);
        o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel.class);
        o1 = api.java.lang.ref.WeakReference.$allocate();
        o2 = api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1.$allocate();
        ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) o2).$init(entry, state, arg1);
        ((api.java.lang.ref.WeakReference) o1).$init(o2);
        ((api.androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel) o0).setCompleteTransition(o1);
        return;
    }

    /** createDestination()Landroidx/navigation/NavDestination; */
    public static Object createDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).createDestination();
        return o0;
    }

    /** createDestination()Landroidx/navigation/fragment/FragmentNavigator$Destination; */
    public static Object createDestination2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.fragment.FragmentNavigator$Destination.$allocate();
        ((api.androidx.navigation.fragment.FragmentNavigator$Destination) o0).$init(self);
        return o0;
    }

    /** getBackStack$navigation_fragment_release()La8/w; */
    public static Object getBackStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.Navigator) self).getState();
        o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
        return o0;
    }

    /** getPendingOps$navigation_fragment_release()Ljava/util/List; */
    public static Object getPendingOps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).pendingOps;
        return o0;
    }

    /** instantiateFragment(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment; */
    public static Object instantiateFragment(Object self, Object context, Object arg2, Object arg3, Object args) throws Throwable {
        args = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, args);
        args = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, args);
        args = "className";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, args);
        arg2 = ((api.androidx.fragment.app.FragmentManager) arg2).getFragmentFactory();
        context = ((api.android.content.Context) context).getClassLoader();
        context = ((api.androidx.fragment.app.FragmentFactory) arg2).instantiate(context, arg3);
        arg2 = "fragmentManager.fragment\u2026t.classLoader, className)";
        api.kotlin.jvm.internal.Intrinsics.e(context, arg2);
        return context;
    }

    /** navigate(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate2(Object self, Object entries, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entries";
                    api.kotlin.jvm.internal.Intrinsics.f(entries, o0);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    entries = "FragmentNavigator";
                    navOptions = "Ignoring navigate() call: FragmentManager has already saved its state";
                    api.android.util.Log.i(entries, navOptions);
                    return;
                case 2:
                    entries = ((api.java.util.List) entries).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) entries).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) entries).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    ((api.androidx.navigation.fragment.FragmentNavigator) self).navigate(o0, navOptions, navigatorExtras);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** onAttach(Landroidx/navigation/NavigatorState;)V */
    public static void onAttach(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    ((api.androidx.navigation.Navigator) self).onAttach2(state);
                    i0 = 2;
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "FragmentNavigator";
                    o1 = "onAttach";
                    api.android.util.Log.v(o0, o1);
                case 2:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o1 = api.androidx.navigation.fragment.c.$allocate();
                    ((api.androidx.navigation.fragment.c) o1).$init(state, self);
                    ((api.androidx.fragment.app.FragmentManager) o0).addFragmentOnAttachListener(o1);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o1 = api.androidx.navigation.fragment.FragmentNavigator$onAttach$2.$allocate();
                    ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) o1).$init(state, self);
                    ((api.androidx.fragment.app.FragmentManager) o0).addOnBackStackChangedListener(o1);
                    return;
            }
        }
    }

    /** onLaunchSingleTop(Landroidx/navigation/NavBackStackEntry;)V */
    public static void onLaunchSingleTop(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "FragmentNavigator";
                    o1 = "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state";
                    api.android.util.Log.i(o0, o1);
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o6 = ((api.androidx.navigation.fragment.FragmentNavigator) self).createFragmentTransaction(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).size();
                    i7 = 1;
                    if (i1 <= i7) { block = 6; continue; }
                case 3:
                    i1 = api.n6.q.o(o0);
                    i1 = i1 - i7;
                    o0 = api.n6.q.p0(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o0, o1, i2, i3, i4, o5);
                case 5:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o0, o1, i2, i3, i4, o5);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    ((api.androidx.fragment.app.FragmentManager) o0).popBackStack(o1, i7);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    i4 = 2;
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o0, o1, i2, i3, i4, o5);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    ((api.androidx.fragment.app.FragmentTransaction) o6).addToBackStack(o0);
                case 6:
                    ((api.androidx.fragment.app.FragmentTransaction) o6).commit();
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o0).onLaunchSingleTop(backStackEntry);
                    return;
            }
        }
    }

    /** onRestoreState(Landroid/os/Bundle;)V */
    public static void onRestoreState(Object self, Object savedState) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "savedState";
                    api.kotlin.jvm.internal.Intrinsics.f(savedState, o0);
                    o0 = "androidx-nav-fragment:navigator:savedIds";
                    savedState = ((api.android.os.Bundle) savedState).getStringArrayList(o0);
                    if (savedState == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds;
                    ((api.java.util.Set) o0).clear();
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds;
                    api.n6.q.C(o0, savedState);
                case 2:
                    return;
            }
        }
    }

    /** onSaveState()Landroid/os/Bundle; */
    public static Object onSaveState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    o1 = "androidx-nav-fragment:navigator:savedIds";
                    o0 = api.m6.Tuples$t.a(o1, o0);
                    o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o0};
                    o0 = api.androidx.core.os.BundleKt.bundleOf(o0);
                    return o0;
            }
        }
    }

    /** popBackStack(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void popBackStack(Object self, Object popUpTo, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.f(popUpTo, o0);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    o1 = "FragmentNavigator";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    popUpTo = "Ignoring popBackStack() call: FragmentManager has already saved its state";
                    api.android.util.Log.i(o1, popUpTo);
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i2 = ((api.java.util.List) o0).indexOf(popUpTo);
                    i3 = ((api.java.util.List) o0).size();
                    o3 = ((api.java.util.List) o0).subList(i2, i3);
                    o4 = api.n6.q.m0(o0);
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                    i5 = 1;
                    if (arg2 == 0) { block = 8; continue; }
                case 3:
                    o6 = api.n6.q.K0(o3);
                    o6 = ((api.java.util.List) o6).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 9; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.navigation.NavBackStackEntry.class);
                    i8 = api.kotlin.jvm.internal.Intrinsics.a(o7, o4);
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "FragmentManager cannot save the state of the initial destination ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append$2(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.i(o1, o7);
                    block = 4; continue;
                case 7:
                    o8 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o9 = ((api.androidx.navigation.NavBackStackEntry) o7).getId();
                    ((api.androidx.fragment.app.FragmentManager) o8).saveBackStack(o9);
                    o8 = ((api.androidx.navigation.fragment.FragmentNavigator) self).savedIds;
                    o7 = ((api.androidx.navigation.NavBackStackEntry) o7).getId();
                    ((api.java.util.Collection) o8).add(o7);
                    block = 4; continue;
                case 8:
                    o6 = ((api.androidx.navigation.fragment.FragmentNavigator) self).fragmentManager;
                    o7 = ((api.androidx.navigation.NavBackStackEntry) popUpTo).getId();
                    ((api.androidx.fragment.app.FragmentManager) o6).popBackStack(o7, i5);
                case 9:
                    i6 = 2;
                    i6 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i6);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Calling popWithTransition via popBackStack() on entry ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(popUpTo);
                    o7 = " with savedState ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$3(arg2);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    api.android.util.Log.v(o1, o6);
                case 11:
                    i2 = i2 - i5;
                    o0 = api.n6.q.p0(o0, i2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o6 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o5, o6, i7, i8, i9, o10);
                case 13:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o5 = ((api.androidx.navigation.fragment.FragmentNavigator) self).pendingOps;
                    o5 = api.n6.q.Z(o5);
                    o6 = api.androidx.navigation.fragment.FragmentNavigator$popBackStack$1$1.INSTANCE;
                    o5 = api.U7.k.y(o5, o6);
                    o6 = ((api.androidx.navigation.NavBackStackEntry) o3).getId();
                    i5 = api.U7.k.l(o5, o6);
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getId();
                    o5 = ((api.androidx.navigation.NavBackStackEntry) o4).getId();
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o5);
                    if (i3 != 0) { block = 14; continue; }
                case 17:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 14; continue;
                case 18:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 19:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o1).getId();
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    api.androidx.navigation.fragment.FragmentNavigator.addPendingOps$default(o2, o3, i4, i5, i6, o7);
                    block = 19; continue;
                case 21:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o0).popWithTransition(popUpTo, arg2);
                    return;
            }
        }
    }
}
