package lowered.androidx.navigation;

/** NavGraphNavigator.kt (androidx.navigation.NavGraphNavigator) */
public final class NavGraphNavigator {
    /** Landroidx/navigation/NavigatorProvider; */
    public Object navigatorProvider;

    /** <init>(Landroidx/navigation/NavigatorProvider;)V */
    public static void initialize(Object self, Object navigatorProvider) throws Throwable {
        Object o0 = null;
        o0 = "navigatorProvider";
        api.kotlin.jvm.internal.Intrinsics.f(navigatorProvider, o0);
        ((api.androidx.navigation.Navigator) self).$init();
        ((api.androidx.navigation.NavGraphNavigator) self).navigatorProvider = navigatorProvider;
        return;
    }

    /** navigate(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate(Object self, Object entry, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getDestination();
                    o1 = "null cannot be cast to non-null type androidx.navigation.NavGraph";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavGraph.class);
                    entry = ((api.androidx.navigation.NavBackStackEntry) entry).getArguments();
                    i1 = ((api.androidx.navigation.NavGraph) o0).getStartDestinationId();
                    o2 = ((api.androidx.navigation.NavGraph) o0).getStartDestinationRoute();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    entry = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) entry).$init();
                    navOptions = "no start destination defined via app:startDestination for ";
                    ((api.java.lang.StringBuilder) entry).append(navOptions);
                    navOptions = ((api.androidx.navigation.NavGraph) o0).getDisplayName();
                    ((api.java.lang.StringBuilder) entry).append(navOptions);
                    entry = ((api.java.lang.StringBuilder) entry).$toString();
                    navOptions = api.java.lang.IllegalStateException.$allocate();
                    entry = ((api.java.lang.Object) entry).$toString();
                    ((api.java.lang.IllegalStateException) navOptions).$init(entry);
                    throw (Throwable) navOptions;
                case 4:
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.navigation.NavGraph) o0).findNode(o2, i3);
                    block = 7; continue;
                case 6:
                    o1 = ((api.androidx.navigation.NavGraph) o0).findNode(i1, i3);
                case 7:
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.navigation.NavGraphNavigator) self).navigatorProvider;
                    o2 = ((api.androidx.navigation.NavDestination) o1).getNavigatorName();
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator2(o2);
                    o2 = ((api.androidx.navigation.Navigator) self).getState();
                    entry = ((api.androidx.navigation.NavDestination) o1).addInDefaultArgs(entry);
                    entry = ((api.androidx.navigation.NavigatorState) o2).createBackStackEntry(o1, entry);
                    entry = api.n6.q.e(entry);
                    ((api.androidx.navigation.Navigator) o0).navigate(entry, navOptions, navigatorExtras);
                    return;
                case 9:
                    entry = ((api.androidx.navigation.NavGraph) o0).getStartDestDisplayName();
                    navOptions = api.java.lang.IllegalArgumentException.$allocate();
                    navigatorExtras = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) navigatorExtras).$init();
                    o0 = "navigation destination ";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(o0);
                    ((api.java.lang.StringBuilder) navigatorExtras).append(entry);
                    entry = " is not a direct child of this NavGraph";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(entry);
                    entry = ((api.java.lang.StringBuilder) navigatorExtras).$toString();
                    ((api.java.lang.IllegalArgumentException) navOptions).$init(entry);
                    throw (Throwable) navOptions;
            }
        }
    }

    /** createDestination()Landroidx/navigation/NavDestination; */
    public static Object createDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraphNavigator) self).createDestination();
        return o0;
    }

    /** createDestination()Landroidx/navigation/NavGraph; */
    public static Object createDestination2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavGraph.$allocate();
        ((api.androidx.navigation.NavGraph) o0).$init(self);
        return o0;
    }

    /** getBackStack()La8/w; */
    public static Object getBackStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.Navigator) self).getState();
        o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
        return o0;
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
                    entries = ((api.java.util.List) entries).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) entries).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) entries).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    ((api.androidx.navigation.NavGraphNavigator) self).navigate(o0, navOptions, navigatorExtras);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
