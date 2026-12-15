package lowered.androidx.navigation;

/** Navigator.kt (androidx.navigation.Navigator) */
public abstract class Navigator {
    /** Landroidx/navigation/NavigatorState; */
    public Object _state;
    public boolean isAttached;

    /** createDestination()Landroidx/navigation/NavDestination; */
    public abstract Object createDestination();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getState()Landroidx/navigation/NavigatorState; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.Navigator) self)._state;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You cannot access the Navigator\'s state until the Navigator is attached";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isAttached()Z */
    public static int isAttached(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.Navigator) self).isAttached;
        return i0;
    }

    /** navigate(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Landroidx/navigation/NavDestination; */
    public static Object navigate(Object self, Object destination, Object args, Object navOptions, Object navigatorExtras) throws Throwable {
        args = "destination";
        api.kotlin.jvm.internal.Intrinsics.g(destination, args);
        return destination;
    }

    /** navigate(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate2(Object self, Object entries, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entries";
                    api.kotlin.jvm.internal.Intrinsics.g(entries, o0);
                    entries = api.f7.q.Z(entries);
                    o0 = api.androidx.navigation.Navigator$navigate$1.$allocate();
                    ((api.androidx.navigation.Navigator$navigate$1) o0).$init(self, navOptions, navigatorExtras);
                    entries = api.M8.k.y(entries, o0);
                    entries = api.M8.k.q(entries);
                    entries = ((api.M8.Sequence) entries).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) entries).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    navOptions = ((api.java.util.Iterator) entries).next();
                    navOptions = bridge.Runtime.cast(navOptions, api.androidx.navigation.NavBackStackEntry.class);
                    navigatorExtras = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) navigatorExtras).push(navOptions);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onAttach(Landroidx/navigation/NavigatorState;)V */
    public static void onAttach(Object self, Object state) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o0);
        ((api.androidx.navigation.Navigator) self)._state = state;
        iA1 = 1;
        ((api.androidx.navigation.Navigator) self).isAttached = iA1;
        return;
    }

    /** onLaunchSingleTop(Landroidx/navigation/NavBackStackEntry;)V */
    public static void onLaunchSingleTop(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.g(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getDestination();
                    i1 = (o0 instanceof api.androidx.navigation.NavDestination ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = api.androidx.navigation.Navigator$onLaunchSingleTop$1.INSTANCE;
                    o1 = api.androidx.navigation.NavOptionsBuilderKt.navOptions(o1);
                    ((api.androidx.navigation.Navigator) self).navigate(o0, o2, o1, o2);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) o0).onLaunchSingleTop(backStackEntry);
                    return;
            }
        }
    }

    /** onRestoreState(Landroid/os/Bundle;)V */
    public static void onRestoreState(Object self, Object savedState) throws Throwable {
        Object o0 = null;
        o0 = "savedState";
        api.kotlin.jvm.internal.Intrinsics.g(savedState, o0);
        return;
    }

    /** onSaveState()Landroid/os/Bundle; */
    public static Object onSaveState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** popBackStack(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void popBackStack(Object self, Object popUpTo, int savedState) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.g(popUpTo, o0);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.S8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).contains(popUpTo);
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i1 = ((api.java.util.List) o0).size();
                    o1 = ((api.java.util.List) o0).listIterator(i1);
                    i0 = 0;
                    o0 = null;
                case 2:
                    i2 = ((api.androidx.navigation.Navigator) self).popBackStack();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.java.util.ListIterator) o1).previous();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, popUpTo);
                    if (i2 == 0) { block = 2; continue; }
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    popUpTo = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) popUpTo).pop(o0, savedState);
                case 7:
                    return;
                case 8:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "popBackStack was called with ";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append$2(popUpTo);
                    popUpTo = " which does not exist in back stack ";
                    ((api.java.lang.StringBuilder) oA2).append(popUpTo);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    popUpTo = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    popUpTo = ((api.java.lang.Object) popUpTo).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(popUpTo);
                    throw (Throwable) oA2;
            }
        }
    }

    /** popBackStack()Z */
    public static int popBackStack2(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
