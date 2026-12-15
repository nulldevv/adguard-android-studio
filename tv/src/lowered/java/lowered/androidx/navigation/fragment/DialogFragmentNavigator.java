package lowered.androidx.navigation.fragment;

/** DialogFragmentNavigator.kt (androidx.navigation.fragment.DialogFragmentNavigator) */
public final class DialogFragmentNavigator {
    /** Landroidx/navigation/fragment/DialogFragmentNavigator$Companion; */
    public static Object Companion;
    public static final String TAG = "DialogFragmentNavigator";
    /** Landroid/content/Context; */
    public Object context;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object fragmentManager;
    /** Landroidx/navigation/fragment/DialogFragmentNavigator$observer$1; */
    public Object observer;
    /** Ljava/util/Set; */
    public Object restoredTagsAwaitingAttach;
    /** Ljava/util/Map; */
    public Object transitioningFragments;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.fragment.DialogFragmentNavigator$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.fragment.DialogFragmentNavigator$Companion) o0).$init(o1);
        api.androidx.navigation.fragment.DialogFragmentNavigator.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object context, Object fragmentManager) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "fragmentManager";
        api.kotlin.jvm.internal.Intrinsics.f(fragmentManager, o0);
        ((api.androidx.navigation.Navigator) self).$init();
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).context = context;
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager = fragmentManager;
        context = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) context).$init();
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).restoredTagsAwaitingAttach = context;
        context = api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1.$allocate();
        ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) context).$init(self);
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).observer = context;
        context = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) context).$init();
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).transitioningFragments = context;
        return;
    }

    /** a(Landroidx/navigation/fragment/DialogFragmentNavigator;Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.navigation.fragment.DialogFragmentNavigator.onAttach$lambda$1(arg1, arg2, arg3);
        return;
    }

    /** access$getState(Landroidx/navigation/fragment/DialogFragmentNavigator;)Landroidx/navigation/NavigatorState; */
    public static Object access$getState(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.Navigator) arg1).getState();
        return arg1;
    }

    /** access$popWithTransition(Landroidx/navigation/fragment/DialogFragmentNavigator;ILandroidx/navigation/NavBackStackEntry;Z)V */
    public static void access$popWithTransition(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        ((api.androidx.navigation.fragment.DialogFragmentNavigator) arg1).popWithTransition(arg2, arg3, arg4);
        return;
    }

    /** createDialogFragment(Landroidx/navigation/NavBackStackEntry;)Landroidx/fragment/app/DialogFragment; */
    public static Object createDialogFragment(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getDestination();
                    o1 = "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.DialogFragmentNavigator$Destination.class);
                    o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$Destination) o0).getClassName();
                    i2 = 0;
                    o2 = null;
                    i2 = ((api.java.lang.String) o1).charAt(i2);
                    i3 = 46;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).context;
                    o3 = ((api.android.content.Context) o3).getPackageName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 2:
                    o2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o2 = ((api.androidx.fragment.app.FragmentManager) o2).getFragmentFactory();
                    o3 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).context;
                    o3 = ((api.android.content.Context) o3).getClassLoader();
                    o1 = ((api.androidx.fragment.app.FragmentFactory) o2).instantiate(o3, o1);
                    o2 = "fragmentManager.fragment\u2026ader, className\n        )";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    o3 = api.androidx.fragment.app.DialogFragment.class;
                    i2 = ((api.java.lang.Class) o3).isAssignableFrom(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.DialogFragment.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getArguments();
                    ((api.androidx.fragment.app.Fragment) o1).setArguments(o0);
                    o0 = ((api.androidx.fragment.app.Fragment) o1).getLifecycle();
                    o2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).observer;
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(o2);
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).transitioningFragments;
                    entry = ((api.androidx.navigation.NavBackStackEntry) entry).getId();
                    ((api.java.util.Map) o0).put(entry, o1);
                    return o1;
                case 4:
                    entry = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) entry).$init();
                    o1 = "Dialog destination ";
                    ((api.java.lang.StringBuilder) entry).append(o1);
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$Destination) o0).getClassName();
                    ((api.java.lang.StringBuilder) entry).append(o0);
                    o0 = " is not an instance of DialogFragment";
                    ((api.java.lang.StringBuilder) entry).append(o0);
                    entry = ((api.java.lang.StringBuilder) entry).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    entry = ((api.java.lang.Object) entry).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(entry);
                    throw (Throwable) o0;
            }
        }
    }

    /** navigate(Landroidx/navigation/NavBackStackEntry;)V */
    public static void navigate(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).createDialogFragment(entry);
                    o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) entry).getId();
                    ((api.androidx.fragment.app.DialogFragment) o0).show(o1, o2);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o0 = api.n6.q.z0(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.Navigator) self).getState();
                    o1 = ((api.androidx.navigation.NavigatorState) o1).getTransitionsInProgress();
                    o1 = ((api.a8.StateFlow$w) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Iterable.class);
                    i1 = api.n6.q.b0(o1, o0);
                    o2 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o2).pushWithTransition(entry);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    entry = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) entry).markTransitionComplete(o0);
                case 3:
                    return;
            }
        }
    }

    /** onAttach$lambda$1(Landroidx/navigation/fragment/DialogFragmentNavigator;Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V */
    public static void onAttach$lambda$1(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = "childFragment";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg2);
                    arg2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) arg1).restoredTagsAwaitingAttach;
                    o0 = ((api.androidx.fragment.app.Fragment) arg3).getTag();
                    arg2 = api.kotlin.jvm.internal.TypeIntrinsics.a(arg2);
                    iA1 = ((api.java.util.Collection) arg2).remove(o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.fragment.app.Fragment) arg3).getLifecycle();
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) arg1).observer;
                    ((api.androidx.lifecycle.Lifecycle) arg2).addObserver(o0);
                case 2:
                    arg1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) arg1).transitioningFragments;
                    arg2 = ((api.androidx.fragment.app.Fragment) arg3).getTag();
                    arg1 = api.kotlin.jvm.internal.TypeIntrinsics.d(arg1);
                    ((api.java.util.Map) arg1).remove(arg2);
                    return;
            }
        }
    }

    /** popWithTransition(ILandroidx/navigation/NavBackStackEntry;Z)V */
    public static void popWithTransition(Object self, int popUpToIndex, Object popUpTo, int savedState) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    popUpToIndex = popUpToIndex + -1;
                    oA1 = api.n6.q.p0(o0, popUpToIndex);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getTransitionsInProgress();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    i0 = api.n6.q.b0(o0, oA1);
                    o1 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o1).popWithTransition(popUpTo, savedState);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    popUpTo = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) popUpTo).markTransitionComplete(oA1);
                case 3:
                    return;
            }
        }
    }

    /** createDestination()Landroidx/navigation/NavDestination; */
    public static Object createDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).createDestination();
        return o0;
    }

    /** createDestination()Landroidx/navigation/fragment/DialogFragmentNavigator$Destination; */
    public static Object createDestination2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.fragment.DialogFragmentNavigator$Destination.$allocate();
        ((api.androidx.navigation.fragment.DialogFragmentNavigator$Destination) o0).$init(self);
        return o0;
    }

    /** getBackStack$navigation_fragment_release()La8/w; */
    public static Object getBackStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.Navigator) self).getState();
        o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
        return o0;
    }

    /** navigate(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate2(Object self, Object entries, Object navOptions, Object navigatorExtras) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    navOptions = "entries";
                    api.kotlin.jvm.internal.Intrinsics.f(entries, navOptions);
                    navOptions = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    iA2 = ((api.androidx.fragment.app.FragmentManager) navOptions).isStateSaved();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    entries = "DialogFragmentNavigator";
                    navOptions = "Ignoring navigate() call: FragmentManager has already saved its state";
                    api.android.util.Log.i(entries, navOptions);
                    return;
                case 2:
                    entries = ((api.java.util.List) entries).iterator();
                case 3:
                    iA2 = ((api.java.util.Iterator) entries).hasNext();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    navOptions = ((api.java.util.Iterator) entries).next();
                    navOptions = bridge.Runtime.cast(navOptions, api.androidx.navigation.NavBackStackEntry.class);
                    ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).navigate(navOptions);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** onAttach(Landroidx/navigation/NavigatorState;)V */
    public static void onAttach(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    ((api.androidx.navigation.Navigator) self).onAttach2(state);
                    state = ((api.androidx.navigation.NavigatorState) state).getBackStack();
                    state = ((api.a8.StateFlow$w) state).getValue();
                    state = bridge.Runtime.cast(state, api.java.util.List.class);
                    state = ((api.java.util.List) state).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) state).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) state).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).findFragmentByTag(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.DialogFragment.class);
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getLifecycle();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).observer;
                    ((api.androidx.lifecycle.Lifecycle) o1).addObserver(o0);
                    block = 1; continue;
                case 5:
                    o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).restoredTagsAwaitingAttach;
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    ((api.java.util.Set) o1).add(o0);
                    block = 1; continue;
                case 6:
                    state = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o0 = api.androidx.navigation.fragment.a.$allocate();
                    ((api.androidx.navigation.fragment.a) o0).$init(self);
                    ((api.androidx.fragment.app.FragmentManager) state).addFragmentOnAttachListener(o0);
                    return;
            }
        }
    }

    /** onLaunchSingleTop(Landroidx/navigation/NavBackStackEntry;)V */
    public static void onLaunchSingleTop(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    backStackEntry = "DialogFragmentNavigator";
                    o0 = "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state";
                    api.android.util.Log.i(backStackEntry, o0);
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).transitioningFragments;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.DialogFragment.class);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o1 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentByTag(o1);
                    i1 = (o0 instanceof api.androidx.fragment.app.DialogFragment ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.DialogFragment.class);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getLifecycle();
                    o2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).observer;
                    ((api.androidx.lifecycle.Lifecycle) o1).removeObserver(o2);
                    ((api.androidx.fragment.app.DialogFragment) o0).dismiss();
                case 8:
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).createDialogFragment(backStackEntry);
                    o1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    ((api.androidx.fragment.app.DialogFragment) o0).show(o1, o2);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o0).onLaunchSingleTopWithTransition(backStackEntry);
                    return;
            }
        }
    }

    /** popBackStack(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void popBackStack(Object self, Object popUpTo, int savedState) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.f(popUpTo, o0);
                    o0 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    i0 = ((api.androidx.fragment.app.FragmentManager) o0).isStateSaved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    popUpTo = "DialogFragmentNavigator";
                    oA2 = "Ignoring popBackStack() call: FragmentManager has already saved its state";
                    api.android.util.Log.i(popUpTo, oA2);
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).indexOf(popUpTo);
                    i2 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).subList(i1, i2);
                    o0 = api.n6.q.K0(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).fragmentManager;
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getId();
                    o2 = ((api.androidx.fragment.app.FragmentManager) o3).findFragmentByTag(o2);
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.DialogFragment.class);
                    ((api.androidx.fragment.app.DialogFragment) o2).dismiss();
                    block = 3; continue;
                case 6:
                    ((api.androidx.navigation.fragment.DialogFragmentNavigator) self).popWithTransition(i1, popUpTo, savedState);
                    return;
            }
        }
    }
}
