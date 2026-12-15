package lowered.androidx.lifecycle;

/** LiveData.java (androidx.lifecycle.LiveData) */
public final class LiveData {
    /** Ljava/lang/Object; */
    public static Object NOT_SET;
    public static final int START_VERSION = -1;
    public int mActiveCount;
    public boolean mChangingActiveState;
    /** Ljava/lang/Object; */
    public volatile Object mData;
    /** Ljava/lang/Object; */
    public Object mDataLock;
    public boolean mDispatchInvalidated;
    public boolean mDispatchingValue;
    /** Landroidx/arch/core/internal/SafeIterableMap; */
    public Object mObservers;
    /** Ljava/lang/Object; */
    public volatile Object mPendingData;
    /** Ljava/lang/Runnable; */
    public Object mPostValueRunnable;
    public int mVersion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.lifecycle.LiveData.NOT_SET = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.lifecycle.LiveData) self).mDataLock = o0;
        o0 = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
        ((api.androidx.arch.core.internal.SafeIterableMap) o0).$init();
        ((api.androidx.lifecycle.LiveData) self).mObservers = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.lifecycle.LiveData) self).mActiveCount = i0;
        o0 = api.androidx.lifecycle.LiveData.NOT_SET;
        ((api.androidx.lifecycle.LiveData) self).mPendingData = o0;
        o1 = api.androidx.lifecycle.LiveData$1.$allocate();
        ((api.androidx.lifecycle.LiveData$1) o1).$init(self);
        ((api.androidx.lifecycle.LiveData) self).mPostValueRunnable = o1;
        ((api.androidx.lifecycle.LiveData) self).mData = o0;
        i0 = -1;
        ((api.androidx.lifecycle.LiveData) self).mVersion = i0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.lifecycle.LiveData) self).mDataLock = o0;
        o0 = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
        ((api.androidx.arch.core.internal.SafeIterableMap) o0).$init();
        ((api.androidx.lifecycle.LiveData) self).mObservers = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.lifecycle.LiveData) self).mActiveCount = i0;
        o1 = api.androidx.lifecycle.LiveData.NOT_SET;
        ((api.androidx.lifecycle.LiveData) self).mPendingData = o1;
        o1 = api.androidx.lifecycle.LiveData$1.$allocate();
        ((api.androidx.lifecycle.LiveData$1) o1).$init(self);
        ((api.androidx.lifecycle.LiveData) self).mPostValueRunnable = o1;
        ((api.androidx.lifecycle.LiveData) self).mData = arg1;
        ((api.androidx.lifecycle.LiveData) self).mVersion = i0;
        return;
    }

    /** assertMainThread(Ljava/lang/String;)V */
    public static void assertMainThread(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
                    i0 = ((api.androidx.arch.core.executor.ArchTaskExecutor) o0).isMainThread();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot invoke ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " on a background thread";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** considerNotify(Landroidx/lifecycle/LiveData$ObserverWrapper;)V */
    public static void considerNotify(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).mActive;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).shouldBeActive();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).activeStateChanged(i0);
                    return;
                case 4:
                    i0 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).mLastVersion;
                    i1 = ((api.androidx.lifecycle.LiveData) self).mVersion;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).mLastVersion = i1;
                    arg1 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).mObserver;
                    o0 = ((api.androidx.lifecycle.LiveData) self).mData;
                    ((api.androidx.lifecycle.Observer) arg1).onChanged(o0);
                    return;
            }
        }
    }

    /** changeActiveCounter(I)V */
    public static void changeActiveCounter(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.LiveData) self).mActiveCount;
                    arg1 = arg1 + i0;
                    ((api.androidx.lifecycle.LiveData) self).mActiveCount = arg1;
                    arg1 = ((api.androidx.lifecycle.LiveData) self).mChangingActiveState;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = 1;
                    ((api.androidx.lifecycle.LiveData) self).mChangingActiveState = arg1;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    try {
                        i2 = ((api.androidx.lifecycle.LiveData) self).mActiveCount;
                        if (i0 == i2) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 5:
                    try {
                        if (i0 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 6:
                    try {
                        if (i2 <= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 7:
                    try {
                        i3 = arg1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 8:
                    try {
                        i3 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 9:
                    try {
                        if (i0 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 10:
                    try {
                        if (i2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 11:
                    try {
                        i0 = arg1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        i0 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        if (i3 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        ((api.androidx.lifecycle.LiveData) self).onActive();
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        oA1 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        if (i0 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        ((api.androidx.lifecycle.LiveData) self).onInactive();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    i0 = i2;
                    block = 3; continue;
                case 19:
                    ((api.androidx.lifecycle.LiveData) self).mChangingActiveState = i1;
                    return;
                case 20:
                    ((api.androidx.lifecycle.LiveData) self).mChangingActiveState = i1;
                    throw (Throwable) oA1;
            }
        }
    }

    /** dispatchingValue(Landroidx/lifecycle/LiveData$ObserverWrapper;)V */
    public static void dispatchingValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.LiveData) self).mDispatchingValue;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.LiveData) self).mDispatchInvalidated = i1;
                    return;
                case 2:
                    ((api.androidx.lifecycle.LiveData) self).mDispatchingValue = i1;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.lifecycle.LiveData) self).mDispatchInvalidated = i0;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.lifecycle.LiveData) self).considerNotify(arg1);
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 5:
                    o1 = ((api.androidx.lifecycle.LiveData) self).mObservers;
                    o1 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).iteratorWithAdditions();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LiveData$ObserverWrapper.class);
                    ((api.androidx.lifecycle.LiveData) self).considerNotify(o2);
                    i2 = ((api.androidx.lifecycle.LiveData) self).mDispatchInvalidated;
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    i1 = ((api.androidx.lifecycle.LiveData) self).mDispatchInvalidated;
                    if (i1 != 0) { block = 3; continue; }
                case 9:
                    ((api.androidx.lifecycle.LiveData) self).mDispatchingValue = i0;
                    return;
            }
        }
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LiveData) self).mData;
                    o1 = api.androidx.lifecycle.LiveData.NOT_SET;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getVersion()I */
    public static int getVersion(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.lifecycle.LiveData) self).mVersion;
        return i0;
    }

    /** hasActiveObservers()Z */
    public static int hasActiveObservers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.LiveData) self).mActiveCount;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasObservers()Z */
    public static int hasObservers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LiveData) self).mObservers;
                    i0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LiveData) self).mData;
                    o1 = api.androidx.lifecycle.LiveData.NOT_SET;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V */
    public static void observe(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observe";
                    api.androidx.lifecycle.LiveData.assertMainThread(o0);
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.lifecycle.LiveData$LifecycleBoundObserver.$allocate();
                    ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) o0).$init(self, arg1, arg2);
                    o1 = ((api.androidx.lifecycle.LiveData) self).mObservers;
                    arg2 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).putIfAbsent(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.lifecycle.LiveData$ObserverWrapper.class);
                    if (arg2 == null) { block = 6; continue; }
                case 3:
                    i1 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg2).isAttachedTo(arg1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Cannot add the same observer with different lifecycles";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) arg1).addObserver(o0);
                    return;
            }
        }
    }

    /** observeForever(Landroidx/lifecycle/Observer;)V */
    public static void observeForever(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observeForever";
                    api.androidx.lifecycle.LiveData.assertMainThread(o0);
                    o0 = api.androidx.lifecycle.LiveData$AlwaysActiveObserver.$allocate();
                    ((api.androidx.lifecycle.LiveData$AlwaysActiveObserver) o0).$init(self, arg1);
                    o1 = ((api.androidx.lifecycle.LiveData) self).mObservers;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).putIfAbsent(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LiveData$ObserverWrapper.class);
                    i1 = (arg1 instanceof api.androidx.lifecycle.LiveData$LifecycleBoundObserver ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    iA1 = 1;
                    ((api.androidx.lifecycle.LiveData$ObserverWrapper) o0).activeStateChanged(iA1);
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot add the same observer with different lifecycles";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActive()V */
    public static void onActive(Object self) throws Throwable {
        return;
    }

    /** onInactive()V */
    public static void onInactive(Object self) throws Throwable {
        return;
    }

    /** postValue(Ljava/lang/Object;)V */
    public static void postValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LiveData) self).mDataLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.lifecycle.LiveData) self).mPendingData;
                        o2 = api.androidx.lifecycle.LiveData.NOT_SET;
                        if (o1 != o2) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.lifecycle.LiveData) self).mPendingData = arg1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    arg1 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
                    o0 = ((api.androidx.lifecycle.LiveData) self).mPostValueRunnable;
                    ((api.androidx.arch.core.executor.ArchTaskExecutor) arg1).postToMainThread(o0);
                    return;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeObserver(Landroidx/lifecycle/Observer;)V */
    public static void removeObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "removeObserver";
                    api.androidx.lifecycle.LiveData.assertMainThread(o0);
                    o0 = ((api.androidx.lifecycle.LiveData) self).mObservers;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LiveData$ObserverWrapper.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).detachObserver();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.lifecycle.LiveData$ObserverWrapper) arg1).activeStateChanged(i0);
                    return;
            }
        }
    }

    /** removeObservers(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void removeObservers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "removeObservers";
                    api.androidx.lifecycle.LiveData.assertMainThread(o0);
                    o0 = ((api.androidx.lifecycle.LiveData) self).mObservers;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LiveData$ObserverWrapper.class);
                    i2 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) o2).isAttachedTo(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.Observer.class);
                    ((api.androidx.lifecycle.LiveData) self).removeObserver(o1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "setValue";
        api.androidx.lifecycle.LiveData.assertMainThread(o0);
        i0 = ((api.androidx.lifecycle.LiveData) self).mVersion;
        i0 = i0 + 1;
        ((api.androidx.lifecycle.LiveData) self).mVersion = i0;
        ((api.androidx.lifecycle.LiveData) self).mData = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.lifecycle.LiveData) self).dispatchingValue(arg1);
        return;
    }
}
