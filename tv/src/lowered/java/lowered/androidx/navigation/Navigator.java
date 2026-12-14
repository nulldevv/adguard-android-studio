package lowered.androidx.navigation;

/** androidx.navigation.Navigator */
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
    public static Object navigate(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg2 = "destination";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** navigate(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V */
    public static void navigate$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entries";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = api.n6.q.Z(arg1);
                    o0 = api.androidx.navigation.Navigator$navigate$1.$allocate();
                    ((api.androidx.navigation.Navigator$navigate$1) o0).$init(self, arg2, arg3);
                    arg1 = api.U7.k.y(arg1, o0);
                    arg1 = api.U7.k.q(arg1);
                    arg1 = ((api.U7.h) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.navigation.NavBackStackEntry.class);
                    arg3 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) arg3).push(arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onAttach(Landroidx/navigation/NavigatorState;)V */
    public static void onAttach(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.navigation.Navigator) self)._state = arg1;
        iA1 = 1;
        ((api.androidx.navigation.Navigator) self).isAttached = iA1;
        return;
    }

    /** onLaunchSingleTop(Landroidx/navigation/NavBackStackEntry;)V */
    public static void onLaunchSingleTop(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) arg1).getDestination();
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
                    ((api.androidx.navigation.NavigatorState) o0).onLaunchSingleTop(arg1);
                    return;
            }
        }
    }

    /** onRestoreState(Landroid/os/Bundle;)V */
    public static void onRestoreState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "savedState";
        api.kotlin.jvm.internal.p.f(arg1, o0);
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
    public static void popBackStack(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.navigation.Navigator) self).getState();
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.a8.w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).contains(arg1);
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
                    i2 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (i2 == 0) { block = 2; continue; }
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.navigation.Navigator) self).getState();
                    ((api.androidx.navigation.NavigatorState) arg1).pop(o0, arg2);
                case 7:
                    return;
                case 8:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "popBackStack was called with ";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " which does not exist in back stack ";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** popBackStack()Z */
    public static int popBackStack$2(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
