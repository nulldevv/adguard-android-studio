package lowered.androidx.navigation;

/** androidx.navigation.NavGraphNavigator */
public final class NavGraphNavigator {
    /** Landroidx/navigation/NavigatorProvider; */
    public Object navigatorProvider;

    /** <init>(Landroidx/navigation/NavigatorProvider;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "navigatorProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.navigation.Navigator) self).$init();
        ((api.androidx.navigation.NavGraphNavigator) self).navigatorProvider = arg1;
        return;
    }

    /** navigate(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) arg1).getDestination();
                    o1 = "null cannot be cast to non-null type androidx.navigation.NavGraph";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavGraph.class);
                    arg1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getArguments();
                    i1 = ((api.androidx.navigation.NavGraph) o0).getStartDestinationId();
                    o2 = ((api.androidx.navigation.NavGraph) o0).getStartDestinationRoute();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "no start destination defined via app:startDestination for ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.androidx.navigation.NavGraph) o0).getDisplayName();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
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
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator$2(o2);
                    o2 = ((api.androidx.navigation.Navigator) self).getState();
                    arg1 = ((api.androidx.navigation.NavDestination) o1).addInDefaultArgs(arg1);
                    arg1 = ((api.androidx.navigation.NavigatorState) o2).createBackStackEntry(o1, arg1);
                    arg1 = api.f7.q.e(arg1);
                    ((api.androidx.navigation.Navigator) o0).navigate(arg1, arg2, arg3);
                    return;
                case 9:
                    arg1 = ((api.androidx.navigation.NavGraph) o0).getStartDestDisplayName();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "navigation destination ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " is not a direct child of this NavGraph";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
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
    public static Object createDestination$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavGraph.$allocate();
        ((api.androidx.navigation.NavGraph) o0).$init(self);
        return o0;
    }

    /** getBackStack()LS8/w; */
    public static Object getBackStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.Navigator) self).getState();
        o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
        return o0;
    }

    /** navigate(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entries";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    ((api.androidx.navigation.NavGraphNavigator) self).navigate(o0, arg2, arg3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
