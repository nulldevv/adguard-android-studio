package lowered.androidx.room;

/** RoomTrackingLiveData.kt (androidx.room.RoomTrackingLiveData) */
public final class RoomTrackingLiveData {
    /** Ljava/util/concurrent/Callable; */
    public Object computeFunction;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object computing;
    /** Landroidx/room/InvalidationLiveDataContainer; */
    public Object container;
    /** Landroidx/room/RoomDatabase; */
    public Object database;
    public boolean inTransaction;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object invalid;
    /** Ljava/lang/Runnable; */
    public Object invalidationRunnable;
    /** Landroidx/room/InvalidationTracker$Observer; */
    public Object observer;
    /** Ljava/lang/Runnable; */
    public Object refreshRunnable;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object registeredObserver;

    /** <init>(Landroidx/room/RoomDatabase;Landroidx/room/InvalidationLiveDataContainer;ZLjava/util/concurrent/Callable;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object database, Object container, int inTransaction, Object computeFunction, Object tableNames) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "database";
        api.kotlin.jvm.internal.Intrinsics.f(database, o0);
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(container, o0);
        o0 = "computeFunction";
        api.kotlin.jvm.internal.Intrinsics.f(computeFunction, o0);
        o0 = "tableNames";
        api.kotlin.jvm.internal.Intrinsics.f(tableNames, o0);
        ((api.androidx.lifecycle.LiveData) self).$init();
        ((api.androidx.room.RoomTrackingLiveData) self).database = database;
        ((api.androidx.room.RoomTrackingLiveData) self).container = container;
        ((api.androidx.room.RoomTrackingLiveData) self).inTransaction = inTransaction;
        ((api.androidx.room.RoomTrackingLiveData) self).computeFunction = computeFunction;
        database = api.androidx.room.RoomTrackingLiveData$observer$1.$allocate();
        ((api.androidx.room.RoomTrackingLiveData$observer$1) database).$init(tableNames, self);
        ((api.androidx.room.RoomTrackingLiveData) self).observer = database;
        database = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) database).$init(iA2);
        ((api.androidx.room.RoomTrackingLiveData) self).invalid = database;
        database = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        container = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) database).$init(iA2);
        ((api.androidx.room.RoomTrackingLiveData) self).computing = database;
        database = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) database).$init(iA2);
        ((api.androidx.room.RoomTrackingLiveData) self).registeredObserver = database;
        database = api.androidx.room.x.$allocate();
        ((api.androidx.room.x) database).$init(self);
        ((api.androidx.room.RoomTrackingLiveData) self).refreshRunnable = database;
        database = api.androidx.room.y.$allocate();
        ((api.androidx.room.y) database).$init(self);
        ((api.androidx.room.RoomTrackingLiveData) self).invalidationRunnable = database;
        return;
    }

    /** a(Landroidx/room/RoomTrackingLiveData;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.room.RoomTrackingLiveData.invalidationRunnable$lambda$1(arg1);
        return;
    }

    /** b(Landroidx/room/RoomTrackingLiveData;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.room.RoomTrackingLiveData.refreshRunnable$lambda$0(arg1);
        return;
    }

    /** invalidationRunnable$lambda$1(Landroidx/room/RoomTrackingLiveData;)V */
    public static void invalidationRunnable$lambda$1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.androidx.lifecycle.LiveData) arg1).hasActiveObservers();
                    o1 = ((api.androidx.room.RoomTrackingLiveData) arg1).invalid;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o1).compareAndSet(i2, i3);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).getQueryExecutor();
                    arg1 = ((api.androidx.room.RoomTrackingLiveData) arg1).refreshRunnable;
                    ((api.java.util.concurrent.Executor) o0).execute(arg1);
                case 3:
                    return;
            }
        }
    }

    /** refreshRunnable$lambda$0(Landroidx/room/RoomTrackingLiveData;)V */
    public static void refreshRunnable$lambda$0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).registeredObserver;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).database;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getInvalidationTracker();
                    o3 = ((api.androidx.room.RoomTrackingLiveData) arg1).observer;
                    ((api.androidx.room.InvalidationTracker) o0).addWeakObserver(o3);
                case 2:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).computing;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 17; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    i3 = i1;
                case 4:
                    try {
                        o4 = ((api.androidx.room.RoomTrackingLiveData) arg1).invalid;
                        i4 = ((api.java.util.concurrent.atomic.AtomicBoolean) o4).compareAndSet(i2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (i4 == 0) { block = 11; continue; }
                case 6:
                    try {
                        o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).computeFunction;
                        o0 = ((api.java.util.concurrent.Callable) o0).call();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    i3 = i2;
                    block = 4; continue;
                case 8:
                    o0 = caughtError;
                    block = 16; continue;
                case 9:
                    o0 = caughtError;
                case 10:
                    try {
                        o2 = api.java.lang.RuntimeException.$allocate();
                        o3 = "Exception while computing database live data.";
                        ((api.java.lang.RuntimeException) o2).$init(o3, o0);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        if (i3 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        ((api.androidx.lifecycle.LiveData) arg1).postValue(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).computing;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    if (i3 == 0) { block = 17; continue; }
                case 14:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) arg1).invalid;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 != 0) { block = 2; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = ((api.androidx.room.RoomTrackingLiveData) arg1).computing;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(i1);
                    throw (Throwable) o0;
                case 17:
                    return;
            }
        }
    }

    /** getComputeFunction()Ljava/util/concurrent/Callable; */
    public static Object getComputeFunction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).computeFunction;
        return o0;
    }

    /** getComputing()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getComputing(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).computing;
        return o0;
    }

    /** getDatabase()Landroidx/room/RoomDatabase; */
    public static Object getDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).database;
        return o0;
    }

    /** getInTransaction()Z */
    public static int getInTransaction(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.RoomTrackingLiveData) self).inTransaction;
        return i0;
    }

    /** getInvalid()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getInvalid(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).invalid;
        return o0;
    }

    /** getInvalidationRunnable()Ljava/lang/Runnable; */
    public static Object getInvalidationRunnable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).invalidationRunnable;
        return o0;
    }

    /** getObserver()Landroidx/room/InvalidationTracker$Observer; */
    public static Object getObserver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).observer;
        return o0;
    }

    /** getQueryExecutor()Ljava/util/concurrent/Executor; */
    public static Object getQueryExecutor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.RoomTrackingLiveData) self).inTransaction;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) self).database;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getTransactionExecutor();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.room.RoomTrackingLiveData) self).database;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getQueryExecutor();
                case 3:
                    return o0;
            }
        }
    }

    /** getRefreshRunnable()Ljava/lang/Runnable; */
    public static Object getRefreshRunnable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).refreshRunnable;
        return o0;
    }

    /** getRegisteredObserver()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getRegisteredObserver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).registeredObserver;
        return o0;
    }

    /** onActive()V */
    public static void onActive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.lifecycle.LiveData) self).$parent$onActive();
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).container;
        o1 = "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>";
        api.kotlin.jvm.internal.Intrinsics.d(self, o1);
        ((api.androidx.room.InvalidationLiveDataContainer) o0).onActive(self);
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).getQueryExecutor();
        o1 = ((api.androidx.room.RoomTrackingLiveData) self).refreshRunnable;
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        return;
    }

    /** onInactive()V */
    public static void onInactive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.lifecycle.LiveData) self).$parent$onInactive();
        o0 = ((api.androidx.room.RoomTrackingLiveData) self).container;
        o1 = "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>";
        api.kotlin.jvm.internal.Intrinsics.d(self, o1);
        ((api.androidx.room.InvalidationLiveDataContainer) o0).onInactive(self);
        return;
    }
}
