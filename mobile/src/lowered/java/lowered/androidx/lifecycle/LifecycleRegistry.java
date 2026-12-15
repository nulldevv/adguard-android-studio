package lowered.androidx.lifecycle;

/** LifecycleRegistry.kt (androidx.lifecycle.LifecycleRegistry) */
public final class LifecycleRegistry {
    /** Landroidx/lifecycle/LifecycleRegistry$Companion; */
    public static Object Companion;
    public int addingObserverCounter;
    public boolean enforceMainThread;
    public boolean handlingEvent;
    /** Ljava/lang/ref/WeakReference; */
    public Object lifecycleOwner;
    public boolean newEventOccurred;
    /** Landroidx/arch/core/internal/FastSafeIterableMap; */
    public Object observerMap;
    /** Ljava/util/ArrayList; */
    public Object parentStates;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.LifecycleRegistry$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.LifecycleRegistry$Companion) o0).$init(o1);
        api.androidx.lifecycle.LifecycleRegistry.Companion = o0;
        return;
    }

    /** <init>(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void initialize(Object self, Object provider) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.g(provider, o0);
        i0 = 1;
        ((api.androidx.lifecycle.LifecycleRegistry) self).$init(provider, i0);
        return;
    }

    /** <init>(Landroidx/lifecycle/LifecycleOwner;Z)V */
    public static void initialize$2(Object self, Object provider, int enforceMainThread) throws Throwable {
        Object oA2 = null;
        ((api.androidx.lifecycle.Lifecycle) self).$init();
        ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThread = enforceMainThread;
        oA2 = api.androidx.arch.core.internal.FastSafeIterableMap.$allocate();
        ((api.androidx.arch.core.internal.FastSafeIterableMap) oA2).$init();
        ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap = oA2;
        oA2 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
        ((api.androidx.lifecycle.LifecycleRegistry) self).state = oA2;
        oA2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA2).$init();
        ((api.androidx.lifecycle.LifecycleRegistry) self).parentStates = oA2;
        oA2 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) oA2).$init(provider);
        ((api.androidx.lifecycle.LifecycleRegistry) self).lifecycleOwner = oA2;
        return;
    }

    /** <init>(Landroidx/lifecycle/LifecycleOwner;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.lifecycle.LifecycleRegistry) self).$init(arg1, arg2);
        return;
    }

    /** backwardPass(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void backwardPass(Object self, Object lifecycleOwner) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).descendingIterator();
                    o1 = "observerMap.descendingIterator()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 2:
                    i1 = ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred;
                    if (i1 != 0) { block = 10; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = "next()";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LifecycleObserver.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                case 4:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    i3 = ((api.java.lang.Enum) o3).compareTo(o4);
                    if (i3 <= 0) { block = 1; continue; }
                case 5:
                    i3 = ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred;
                    if (i3 != 0) { block = 1; continue; }
                case 6:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    i3 = ((api.androidx.arch.core.internal.FastSafeIterableMap) o3).contains(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 7:
                    o3 = api.androidx.lifecycle.Lifecycle$Event.Companion;
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    o3 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o3).downFrom(o4);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o4 = ((api.androidx.lifecycle.Lifecycle$Event) o3).getTargetState();
                    ((api.androidx.lifecycle.LifecycleRegistry) self).pushParentState(o4);
                    ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).dispatchEvent(lifecycleOwner, o3);
                    ((api.androidx.lifecycle.LifecycleRegistry) self).popParentState();
                    block = 4; continue;
                case 9:
                    lifecycleOwner = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "no event down from ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) lifecycleOwner).$init(o0);
                    throw (Throwable) lifecycleOwner;
                case 10:
                    return;
            }
        }
    }

    /** calculateTargetState(Landroidx/lifecycle/LifecycleObserver;)Landroidx/lifecycle/Lifecycle$State; */
    public static Object calculateTargetState(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    observer = ((api.androidx.arch.core.internal.FastSafeIterableMap) o0).ceil(observer);
                    i0 = 0;
                    o0 = null;
                    if (observer == null) { block = 3; continue; }
                case 1:
                    observer = ((api.java.util.Map$Entry) observer).getValue();
                    observer = bridge.Runtime.cast(observer, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                    if (observer == null) { block = 3; continue; }
                case 2:
                    observer = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) observer).getState();
                    block = 4; continue;
                case 3:
                    observer = o0;
                case 4:
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry) self).parentStates;
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).parentStates;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Lifecycle$State.class);
                case 6:
                    o1 = api.androidx.lifecycle.LifecycleRegistry.Companion;
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    observer = ((api.androidx.lifecycle.LifecycleRegistry$Companion) o1).min(o2, observer);
                    observer = ((api.androidx.lifecycle.LifecycleRegistry$Companion) o1).min(observer, o0);
                    return observer;
            }
        }
    }

    /** createUnsafe(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleRegistry; */
    public static Object createUnsafe(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.LifecycleRegistry.Companion;
        arg1 = ((api.androidx.lifecycle.LifecycleRegistry$Companion) o0).createUnsafe(arg1);
        return arg1;
    }

    /** enforceMainThreadIfNeeded(Ljava/lang/String;)V */
    public static void enforceMainThreadIfNeeded(Object self, Object methodName) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThread;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
                    i0 = ((api.androidx.arch.core.executor.ArchTaskExecutor) o0).isMainThread();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Method ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(methodName);
                    methodName = " must be called on the main thread";
                    ((api.java.lang.StringBuilder) o0).append(methodName);
                    methodName = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    methodName = ((api.java.lang.Object) methodName).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(methodName);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** forwardPass(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void forwardPass(Object self, Object lifecycleOwner) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).iteratorWithAdditions();
                    o1 = "observerMap.iteratorWithAdditions()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 2:
                    i1 = ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred;
                    if (i1 != 0) { block = 10; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LifecycleObserver.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                case 4:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    i3 = ((api.java.lang.Enum) o3).compareTo(o4);
                    if (i3 >= 0) { block = 1; continue; }
                case 5:
                    i3 = ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred;
                    if (i3 != 0) { block = 1; continue; }
                case 6:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    i3 = ((api.androidx.arch.core.internal.FastSafeIterableMap) o3).contains(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 7:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    ((api.androidx.lifecycle.LifecycleRegistry) self).pushParentState(o3);
                    o3 = api.androidx.lifecycle.Lifecycle$Event.Companion;
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    o3 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o3).upFrom(o4);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).dispatchEvent(lifecycleOwner, o3);
                    ((api.androidx.lifecycle.LifecycleRegistry) self).popParentState();
                    block = 4; continue;
                case 9:
                    lifecycleOwner = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "no event up from ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) lifecycleOwner).$init(o0);
                    throw (Throwable) lifecycleOwner;
                case 10:
                    return;
            }
        }
    }

    /** isSynced()Z */
    public static int isSynced(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    i0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).size();
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).eldest();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).getState();
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o2 = ((api.androidx.arch.core.internal.SafeIterableMap) o2).newest();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o2).getState();
                    if (o0 != o2) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    if (o0 != o2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** min$lifecycle_runtime_release(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$State; */
    public static Object min$lifecycle_runtime_release(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.LifecycleRegistry.Companion;
        arg1 = ((api.androidx.lifecycle.LifecycleRegistry$Companion) o0).min(arg1, arg2);
        return arg1;
    }

    /** moveToState(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void moveToState(Object self, Object next) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    if (o0 != next) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                    if (o0 != o1) { block = 6; continue; }
                case 3:
                    o0 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (next == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    next = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) next).$init();
                    o0 = "no event down from ";
                    ((api.java.lang.StringBuilder) next).append(o0);
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    ((api.java.lang.StringBuilder) next).append$2(o0);
                    o0 = " in component ";
                    ((api.java.lang.StringBuilder) next).append(o0);
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).lifecycleOwner;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    ((api.java.lang.StringBuilder) next).append$2(o0);
                    next = ((api.java.lang.StringBuilder) next).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    next = ((api.java.lang.Object) next).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(next);
                    throw (Throwable) o0;
                case 6:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).state = next;
                    iA1 = ((api.androidx.lifecycle.LifecycleRegistry) self).handlingEvent;
                    i0 = 1;
                    if (iA1 != 0) { block = 12; continue; }
                case 7:
                    iA1 = ((api.androidx.lifecycle.LifecycleRegistry) self).addingObserverCounter;
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).handlingEvent = i0;
                    ((api.androidx.lifecycle.LifecycleRegistry) self).sync();
                    iA1 = 0;
                    next = null;
                    ((api.androidx.lifecycle.LifecycleRegistry) self).handlingEvent = iA1;
                    next = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    o0 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (next != o0) { block = 11; continue; }
                case 10:
                    next = api.androidx.arch.core.internal.FastSafeIterableMap.$allocate();
                    ((api.androidx.arch.core.internal.FastSafeIterableMap) next).$init();
                    ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap = next;
                case 11:
                    return;
                case 12:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred = i0;
                    return;
            }
        }
    }

    /** popParentState()V */
    public static void popParentState(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).parentStates;
        i1 = ((api.java.util.ArrayList) o0).size();
        i1 = i1 + -1;
        ((api.java.util.ArrayList) o0).remove(i1);
        return;
    }

    /** pushParentState(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void pushParentState(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).parentStates;
        ((api.java.util.ArrayList) o0).add(state);
        return;
    }

    /** sync()V */
    public static void sync(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).lifecycleOwner;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleOwner.class);
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.androidx.lifecycle.LifecycleRegistry) self).isSynced();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 8; continue; }
                case 2:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred = i2;
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o2 = ((api.androidx.arch.core.internal.SafeIterableMap) o2).eldest();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o2).getState();
                    i1 = ((api.java.lang.Enum) o1).compareTo(o2);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).backwardPass(o0);
                case 4:
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).newest();
                    i2 = ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred;
                    if (i2 != 0) { block = 1; continue; }
                case 5:
                    if (o1 == null) { block = 1; continue; }
                case 6:
                    o2 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o1).getState();
                    i1 = ((api.java.lang.Enum) o2).compareTo(o1);
                    if (i1 <= 0) { block = 1; continue; }
                case 7:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).forwardPass(o0);
                    block = 1; continue;
                case 8:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).newEventOccurred = i2;
                    return;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addObserver(Landroidx/lifecycle/LifecycleObserver;)V */
    public static void addObserver(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
                    o0 = "addObserver";
                    ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThreadIfNeeded(o0);
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.lifecycle.Lifecycle$State.INITIALIZED;
                case 3:
                    o0 = api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.$allocate();
                    ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).$init(observer, o1);
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    o1 = ((api.androidx.arch.core.internal.FastSafeIterableMap) o1).putIfAbsent(observer, o0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleRegistry$ObserverWithState.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.androidx.lifecycle.LifecycleRegistry) self).lifecycleOwner;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleOwner.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i2 = ((api.androidx.lifecycle.LifecycleRegistry) self).addingObserverCounter;
                    i3 = 1;
                    if (i2 != 0) { block = 11; continue; }
                case 8:
                    i2 = ((api.androidx.lifecycle.LifecycleRegistry) self).handlingEvent;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i2 = 0;
                    o2 = null;
                    block = 12; continue;
                case 11:
                    i2 = i3;
                case 12:
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry) self).calculateTargetState(observer);
                    i5 = ((api.androidx.lifecycle.LifecycleRegistry) self).addingObserverCounter;
                    i5 = i5 + i3;
                    ((api.androidx.lifecycle.LifecycleRegistry) self).addingObserverCounter = i5;
                case 13:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).getState();
                    i3 = ((api.java.lang.Enum) o3).compareTo(o4);
                    if (i3 >= 0) { block = 18; continue; }
                case 14:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
                    i3 = ((api.androidx.arch.core.internal.FastSafeIterableMap) o3).contains(observer);
                    if (i3 == 0) { block = 18; continue; }
                case 15:
                    o3 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).getState();
                    ((api.androidx.lifecycle.LifecycleRegistry) self).pushParentState(o3);
                    o3 = api.androidx.lifecycle.Lifecycle$Event.Companion;
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).getState();
                    o3 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o3).upFrom(o4);
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).dispatchEvent(o1, o3);
                    ((api.androidx.lifecycle.LifecycleRegistry) self).popParentState();
                    o4 = ((api.androidx.lifecycle.LifecycleRegistry) self).calculateTargetState(observer);
                    block = 13; continue;
                case 17:
                    observer = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no event up from ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.lifecycle.LifecycleRegistry$ObserverWithState) o0).getState();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) observer).$init(o0);
                    throw (Throwable) observer;
                case 18:
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.lifecycle.LifecycleRegistry) self).sync();
                case 20:
                    iA1 = ((api.androidx.lifecycle.LifecycleRegistry) self).addingObserverCounter;
                    iA1 = iA1 + -1;
                    ((api.androidx.lifecycle.LifecycleRegistry) self).addingObserverCounter = iA1;
                    return;
            }
        }
    }

    /** getCurrentState()Landroidx/lifecycle/Lifecycle$State; */
    public static Object getCurrentState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).state;
        return o0;
    }

    /** getObserverCount()I */
    public static int getObserverCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "getObserverCount";
        ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThreadIfNeeded(o0);
        o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
        i0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).size();
        return i0;
    }

    /** handleLifecycleEvent(Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void handleLifecycleEvent(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.g(event, o0);
        o0 = "handleLifecycleEvent";
        ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThreadIfNeeded(o0);
        event = ((api.androidx.lifecycle.Lifecycle$Event) event).getTargetState();
        ((api.androidx.lifecycle.LifecycleRegistry) self).moveToState(event);
        return;
    }

    /** markState(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void markState(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o0);
        o0 = "markState";
        ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThreadIfNeeded(o0);
        ((api.androidx.lifecycle.LifecycleRegistry) self).setCurrentState(state);
        return;
    }

    /** removeObserver(Landroidx/lifecycle/LifecycleObserver;)V */
    public static void removeObserver(Object self, Object observer) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
        o0 = "removeObserver";
        ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThreadIfNeeded(o0);
        o0 = ((api.androidx.lifecycle.LifecycleRegistry) self).observerMap;
        ((api.androidx.arch.core.internal.FastSafeIterableMap) o0).remove(observer);
        return;
    }

    /** setCurrentState(Landroidx/lifecycle/Lifecycle$State;)V */
    public static void setCurrentState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "setCurrentState";
        ((api.androidx.lifecycle.LifecycleRegistry) self).enforceMainThreadIfNeeded(o0);
        ((api.androidx.lifecycle.LifecycleRegistry) self).moveToState(arg1);
        return;
    }
}
