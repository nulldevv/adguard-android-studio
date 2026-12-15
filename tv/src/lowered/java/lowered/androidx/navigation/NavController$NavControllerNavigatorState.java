package lowered.androidx.navigation;

/** NavController.kt (androidx.navigation.NavController$NavControllerNavigatorState) */
public final class NavController$NavControllerNavigatorState {
    /** Landroidx/navigation/Navigator; */
    public Object navigator;
    /** Landroidx/navigation/NavController; */
    public Object this$0;

    /** <init>(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0 = arg1;
        ((api.androidx.navigation.NavigatorState) self).$init();
        ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).navigator = arg2;
        return;
    }

    /** access$pop$s261051546(Landroidx/navigation/NavController$NavControllerNavigatorState;Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void access$pop$s261051546(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.navigation.NavigatorState) arg1).pop2(arg2, arg3);
        return;
    }

    /** addInternal(Landroidx/navigation/NavBackStackEntry;)V */
    public static void addInternal(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null;
        o0 = "backStackEntry";
        api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
        ((api.androidx.navigation.NavigatorState) self).push2(backStackEntry);
        return;
    }

    /** createBackStackEntry(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry; */
    public static Object createBackStackEntry(Object self, Object destination, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "destination";
        api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
        o1 = api.androidx.navigation.NavBackStackEntry.Companion;
        o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
        o2 = ((api.androidx.navigation.NavController) o0).getContext();
        o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
        o5 = ((api.androidx.navigation.NavController) o0).getHostLifecycleState();
        o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
        o6 = api.androidx.navigation.NavController.access$getViewModel$p(o0);
        i9 = 96;
        i10 = 0;
        o10 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o3 = destination;
        o4 = arguments;
        destination = api.androidx.navigation.NavBackStackEntry$Companion.create$default(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
        return destination;
    }

    /** getNavigator()Landroidx/navigation/Navigator; */
    public static Object getNavigator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).navigator;
        return o0;
    }

    /** markTransitionComplete(Landroidx/navigation/NavBackStackEntry;)V */
    public static void markTransitionComplete(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entry";
                    api.kotlin.jvm.internal.Intrinsics.f(entry, o0);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$getEntrySavedState$p(o0);
                    o0 = ((api.java.util.Map) o0).get(entry);
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    ((api.androidx.navigation.NavigatorState) self).markTransitionComplete2(entry);
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o1 = api.androidx.navigation.NavController.access$getEntrySavedState$p(o1);
                    ((api.java.util.Map) o1).remove(entry);
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o1 = api.androidx.navigation.NavController.access$getBackQueue$p(o1);
                    i1 = ((api.n6.ArrayDeque) o1).contains(entry);
                    if (i1 != 0) { block = 14; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    ((api.androidx.navigation.NavController) o1).unlinkChildFromParent(entry);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) entry).getLifecycle();
                    o1 = ((api.androidx.lifecycle.Lifecycle) o1).getCurrentState();
                    o2 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    i1 = ((api.androidx.lifecycle.Lifecycle$State) o1).isAtLeast(o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    ((api.androidx.navigation.NavBackStackEntry) entry).setMaxLifecycle(o1);
                case 3:
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o1 = api.androidx.navigation.NavController.access$getBackQueue$p(o1);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getId();
                    o3 = ((api.androidx.navigation.NavBackStackEntry) entry).getId();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 7; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$getViewModel$p(o0);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    entry = ((api.androidx.navigation.NavBackStackEntry) entry).getId();
                    ((api.androidx.navigation.NavControllerViewModel) o0).clear(entry);
                case 13:
                    entry = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    ((api.androidx.navigation.NavController) entry).updateBackStackLifecycle();
                    entry = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    entry = api.androidx.navigation.NavController.access$get_visibleEntries$p(entry);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = ((api.androidx.navigation.NavController) o0).populateVisibleEntries();
                    ((api.a8.SharedFlow$n) entry).a(o0);
                    block = 16; continue;
                case 14:
                    iA1 = ((api.androidx.navigation.NavigatorState) self).isNavigating();
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    entry = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    ((api.androidx.navigation.NavController) entry).updateBackStackLifecycle();
                    entry = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    entry = api.androidx.navigation.NavController.access$get_currentBackStack$p(entry);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$getBackQueue$p(o0);
                    o0 = api.n6.q.b1(o0);
                    ((api.a8.SharedFlow$n) entry).a(o0);
                    entry = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    entry = api.androidx.navigation.NavController.access$get_visibleEntries$p(entry);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = ((api.androidx.navigation.NavController) o0).populateVisibleEntries();
                    ((api.a8.SharedFlow$n) entry).a(o0);
                case 16:
                    return;
            }
        }
    }

    /** pop(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void pop(Object self, Object popUpTo, int saveState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.f(popUpTo, o0);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$get_navigatorProvider$p(o0);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) popUpTo).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination) o1).getNavigatorName();
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator2(o1);
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).navigator;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$getPopFromBackStackHandler$p(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(popUpTo);
                    ((api.androidx.navigation.NavigatorState) self).pop2(popUpTo, saveState);
                    block = 5; continue;
                case 3:
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o1 = api.androidx.navigation.NavController$NavControllerNavigatorState$pop$1.$allocate();
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState$pop$1) o1).$init(self, popUpTo, saveState);
                    ((api.androidx.navigation.NavController) o0).popBackStackFromNavigator(popUpTo, o1);
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o1 = api.androidx.navigation.NavController.access$getNavigatorState$p(o1);
                    o0 = ((api.java.util.Map) o1).get(o0);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o0).pop(popUpTo, saveState);
                case 5:
                    return;
            }
        }
    }

    /** popWithTransition(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void popWithTransition(Object self, Object popUpTo, int saveState) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "popUpTo";
        api.kotlin.jvm.internal.Intrinsics.f(popUpTo, o0);
        ((api.androidx.navigation.NavigatorState) self).popWithTransition2(popUpTo, saveState);
        oA2 = api.java.lang.Boolean.valueOf(saveState);
        o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
        o0 = api.androidx.navigation.NavController.access$getEntrySavedState$p(o0);
        ((api.java.util.Map) o0).put(popUpTo, oA2);
        return;
    }

    /** prepareForTransition(Landroidx/navigation/NavBackStackEntry;)V */
    public static void prepareForTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entry";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.androidx.navigation.NavigatorState) self).prepareForTransition2(arg1);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$getBackQueue$p(o0);
                    i0 = ((api.n6.ArrayDeque) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    ((api.androidx.navigation.NavBackStackEntry) arg1).setMaxLifecycle(o0);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Cannot transition entry that is not in the back stack";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** push(Landroidx/navigation/NavBackStackEntry;)V */
    public static void push(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$get_navigatorProvider$p(o0);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getDestination();
                    o1 = ((api.androidx.navigation.NavDestination) o1).getNavigatorName();
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator2(o1);
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).navigator;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o0 = api.androidx.navigation.NavController.access$getAddToBackStackHandler$p(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(backStackEntry);
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).addInternal(backStackEntry);
                    block = 6; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Ignoring add of destination ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    backStackEntry = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getDestination();
                    ((api.java.lang.StringBuilder) o0).append$2(backStackEntry);
                    backStackEntry = " outside of the call to navigate(). ";
                    ((api.java.lang.StringBuilder) o0).append(backStackEntry);
                    backStackEntry = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "NavController";
                    api.android.util.Log.i(o0, backStackEntry);
                    block = 6; continue;
                case 4:
                    o1 = ((api.androidx.navigation.NavController$NavControllerNavigatorState) self).this$0;
                    o1 = api.androidx.navigation.NavController.access$getNavigatorState$p(o1);
                    o0 = ((api.java.util.Map) o1).get(o0);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavController$NavControllerNavigatorState.class);
                    ((api.androidx.navigation.NavController$NavControllerNavigatorState) o0).push(backStackEntry);
                case 6:
                    return;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "NavigatorBackStack for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    backStackEntry = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getDestination();
                    backStackEntry = ((api.androidx.navigation.NavDestination) backStackEntry).getNavigatorName();
                    ((api.java.lang.StringBuilder) o0).append(backStackEntry);
                    backStackEntry = " should already be created";
                    ((api.java.lang.StringBuilder) o0).append(backStackEntry);
                    backStackEntry = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    backStackEntry = ((api.java.lang.Object) backStackEntry).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(backStackEntry);
                    throw (Throwable) o0;
            }
        }
    }
}
