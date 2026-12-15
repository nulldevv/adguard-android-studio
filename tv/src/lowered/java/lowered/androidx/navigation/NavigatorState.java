package lowered.androidx.navigation;

/** NavigatorState.kt (androidx.navigation.NavigatorState) */
public abstract class NavigatorState {
    /** La8/o; */
    public Object _backStack;
    /** La8/o; */
    public Object _transitionsInProgress;
    /** La8/w; */
    public Object backStack;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object backStackLock;
    public boolean isNavigating;
    /** La8/w; */
    public Object transitionsInProgress;

    /** createBackStackEntry(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry; */
    public abstract Object createBackStackEntry(Object destination, Object arguments);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init(i1);
        ((api.androidx.navigation.NavigatorState) self).backStackLock = o0;
        o0 = api.n6.q.m();
        o0 = api.a8.StateFlow$y.a(o0);
        ((api.androidx.navigation.NavigatorState) self)._backStack = o0;
        o1 = api.n6.V.d();
        o1 = api.a8.StateFlow$y.a(o1);
        ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress = o1;
        o0 = api.a8.g.b(o0);
        ((api.androidx.navigation.NavigatorState) self).backStack = o0;
        o0 = api.a8.g.b(o1);
        ((api.androidx.navigation.NavigatorState) self).transitionsInProgress = o0;
        return;
    }

    /** getBackStack()La8/w; */
    public static Object getBackStack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavigatorState) self).backStack;
        return o0;
    }

    /** getTransitionsInProgress()La8/w; */
    public static Object getTransitionsInProgress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavigatorState) self).transitionsInProgress;
        return o0;
    }

    /** isNavigating()Z */
    public static int isNavigating(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavigatorState) self).isNavigating;
        return i0;
    }

    /** markTransitionComplete(Landroidx/navigation/NavBackStackEntry;)V */
    public static void markTransitionComplete(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "entry";
        api.kotlin.jvm.internal.Intrinsics.f(entry, o0);
        o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
        o1 = ((api.a8.StateFlow$o) o0).getValue();
        o1 = bridge.Runtime.cast(o1, api.java.util.Set.class);
        entry = api.n6.V.k(o1, entry);
        ((api.a8.StateFlow$o) o0).setValue(entry);
        return;
    }

    /** onLaunchSingleTop(Landroidx/navigation/NavBackStackEntry;)V */
    public static void onLaunchSingleTop(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStackLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.navigation.NavigatorState) self).backStack;
                        o1 = ((api.a8.StateFlow$w) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                        o1 = api.n6.q.b1(o1);
                        i2 = ((api.java.util.List) o1).size();
                        o2 = ((api.java.util.List) o1).listIterator(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.ListIterator) o2).hasPrevious();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.ListIterator) o2).previous();
                        o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                        o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getId();
                        o4 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                        i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.ListIterator) o2).nextIndex();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        backStackEntry = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = -1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.List) o1).set(i2, backStackEntry);
                        backStackEntry = ((api.androidx.navigation.NavigatorState) self)._backStack;
                        ((api.a8.StateFlow$o) backStackEntry).setValue(o1);
                        backStackEntry = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) backStackEntry;
            }
        }
    }

    /** onLaunchSingleTopWithTransition(Landroidx/navigation/NavBackStackEntry;)V */
    public static void onLaunchSingleTopWithTransition(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o1).getId();
                    o3 = ((api.androidx.navigation.NavBackStackEntry) backStackEntry).getId();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o2 = ((api.a8.StateFlow$o) o0).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Set.class);
                    o1 = api.n6.V.m(o2, o1);
                    o1 = api.n6.V.m(o1, backStackEntry);
                    ((api.a8.StateFlow$o) o0).setValue(o1);
                    ((api.androidx.navigation.NavigatorState) self).onLaunchSingleTop(backStackEntry);
                    return;
                case 4:
                    backStackEntry = api.java.util.NoSuchElementException.$allocate();
                    o0 = "List contains no element matching the predicate.";
                    ((api.java.util.NoSuchElementException) backStackEntry).$init(o0);
                    throw (Throwable) backStackEntry;
            }
        }
    }

    /** pop(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void pop(Object self, Object popUpTo, int saveState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.f(popUpTo, oA2);
                    oA2 = ((api.androidx.navigation.NavigatorState) self).backStackLock;
                    ((api.java.util.concurrent.locks.Lock) oA2).lock();
                case 1:
                    try {
                        o0 = ((api.androidx.navigation.NavigatorState) self)._backStack;
                        o1 = ((api.a8.StateFlow$o) o0).getValue();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Iterable.class);
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavBackStackEntry.class);
                        i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, popUpTo);
                        i4 = i4 ^ 1;
                        if (i4 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.ArrayList) o2).add(o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        popUpTo = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.a8.StateFlow$o) o0).setValue(o2);
                        popUpTo = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    ((api.java.util.concurrent.locks.Lock) oA2).unlock();
                    return;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) oA2).unlock();
                    throw (Throwable) popUpTo;
            }
        }
    }

    /** popWithTransition(Landroidx/navigation/NavBackStackEntry;Z)V */
    public static void popWithTransition(Object self, Object popUpTo, int saveState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "popUpTo";
                    api.kotlin.jvm.internal.Intrinsics.f(popUpTo, o0);
                    o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o0 = ((api.a8.StateFlow$o) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 != popUpTo) { block = 4; continue; }
                case 6:
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 != popUpTo) { block = 10; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    return;
                case 14:
                    o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o1 = ((api.a8.StateFlow$o) o0).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Set.class);
                    o1 = api.n6.V.m(o1, popUpTo);
                    ((api.a8.StateFlow$o) o0).setValue(o1);
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 15:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 19; continue; }
                case 16:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, popUpTo);
                    if (i3 != 0) { block = 15; continue; }
                case 17:
                    o3 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o3 = ((api.a8.StateFlow$w) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i2 = ((api.java.util.List) o3).lastIndexOf(o2);
                    o3 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o3 = ((api.a8.StateFlow$w) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = ((api.java.util.List) o3).lastIndexOf(popUpTo);
                    if (i2 >= i3) { block = 15; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i1 = 0;
                    o1 = null;
                case 20:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o2 = ((api.a8.StateFlow$o) o0).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Set.class);
                    o1 = api.n6.V.m(o2, o1);
                    ((api.a8.StateFlow$o) o0).setValue(o1);
                case 22:
                    ((api.androidx.navigation.NavigatorState) self).pop(popUpTo, saveState);
                    return;
            }
        }
    }

    /** prepareForTransition(Landroidx/navigation/NavBackStackEntry;)V */
    public static void prepareForTransition(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "entry";
        api.kotlin.jvm.internal.Intrinsics.f(entry, o0);
        o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
        o1 = ((api.a8.StateFlow$o) o0).getValue();
        o1 = bridge.Runtime.cast(o1, api.java.util.Set.class);
        entry = api.n6.V.m(o1, entry);
        ((api.a8.StateFlow$o) o0).setValue(entry);
        return;
    }

    /** push(Landroidx/navigation/NavBackStackEntry;)V */
    public static void push(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStackLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.androidx.navigation.NavigatorState) self)._backStack;
                        o2 = ((api.a8.StateFlow$o) o1).getValue();
                        o2 = bridge.Runtime.cast(o2, api.java.util.Collection.class);
                        backStackEntry = api.n6.q.I0(o2, backStackEntry);
                        ((api.a8.StateFlow$o) o1).setValue(backStackEntry);
                        backStackEntry = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    backStackEntry = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) backStackEntry;
            }
        }
    }

    /** pushWithTransition(Landroidx/navigation/NavBackStackEntry;)V */
    public static void pushWithTransition(Object self, Object backStackEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntry";
                    api.kotlin.jvm.internal.Intrinsics.f(backStackEntry, o0);
                    o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o0 = ((api.a8.StateFlow$o) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 != backStackEntry) { block = 4; continue; }
                case 6:
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 != backStackEntry) { block = 10; continue; }
                case 12:
                    return;
                case 13:
                    o0 = ((api.androidx.navigation.NavigatorState) self).backStack;
                    o0 = ((api.a8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o0 = api.n6.q.z0(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o2 = ((api.a8.StateFlow$o) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Set.class);
                    o0 = api.n6.V.m(o2, o0);
                    ((api.a8.StateFlow$o) o1).setValue(o0);
                case 15:
                    o0 = ((api.androidx.navigation.NavigatorState) self)._transitionsInProgress;
                    o1 = ((api.a8.StateFlow$o) o0).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Set.class);
                    o1 = api.n6.V.m(o1, backStackEntry);
                    ((api.a8.StateFlow$o) o0).setValue(o1);
                    ((api.androidx.navigation.NavigatorState) self).push(backStackEntry);
                    return;
            }
        }
    }

    /** setNavigating(Z)V */
    public static void setIsNavigating(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.NavigatorState) self).isNavigating = arg1;
        return;
    }
}
