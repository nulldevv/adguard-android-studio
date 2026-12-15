package lowered.androidx.room;

/** RoomDatabase.kt (androidx.room.RoomDatabase) */
public abstract class RoomDatabase {
    /** Landroidx/room/RoomDatabase$Companion; */
    public static Object Companion;
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    public boolean allowMainThreadQueries;
    /** Landroidx/room/AutoCloser; */
    public Object autoCloser;
    /** Ljava/util/Map; */
    public Object autoMigrationSpecs;
    /** Ljava/util/Map; */
    public Object backingFieldMap;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public Object internalOpenHelper;
    /** Ljava/util/concurrent/Executor; */
    public Object internalQueryExecutor;
    /** Ljava/util/concurrent/Executor; */
    public Object internalTransactionExecutor;
    /** Landroidx/room/InvalidationTracker; */
    public Object invalidationTracker;
    /** Ljava/util/List; */
    public Object mCallbacks;
    /** Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public volatile Object mDatabase;
    /** Ljava/util/concurrent/locks/ReentrantReadWriteLock; */
    public Object readWriteLock;
    /** Ljava/lang/ThreadLocal; */
    public Object suspendingTransactionId;
    /** Ljava/util/Map; */
    public Object typeConverters;
    public boolean writeAheadLoggingEnabled;

    /** clearAllTables()V */
    public abstract void clearAllTables();

    /** createInvalidationTracker()Landroidx/room/InvalidationTracker; */
    public abstract Object createInvalidationTracker();

    /** createOpenHelper(Landroidx/room/DatabaseConfiguration;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public abstract Object createOpenHelper(Object config);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.RoomDatabase$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.RoomDatabase$Companion) o0).$init(o1);
        api.androidx.room.RoomDatabase.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.androidx.room.RoomDatabase) self).createInvalidationTracker();
        ((api.androidx.room.RoomDatabase) self).invalidationTracker = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.room.RoomDatabase) self).autoMigrationSpecs = o0;
        o0 = api.java.util.concurrent.locks.ReentrantReadWriteLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).$init();
        ((api.androidx.room.RoomDatabase) self).readWriteLock = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        ((api.androidx.room.RoomDatabase) self).suspendingTransactionId = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        o1 = "synchronizedMap(mutableMapOf())";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.androidx.room.RoomDatabase) self).backingFieldMap = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.room.RoomDatabase) self).typeConverters = o0;
        return;
    }

    /** access$internalBeginTransaction(Landroidx/room/RoomDatabase;)V */
    public static void access$internalBeginTransaction(Object arg1) throws Throwable {
        ((api.androidx.room.RoomDatabase) arg1).internalBeginTransaction();
        return;
    }

    /** access$internalEndTransaction(Landroidx/room/RoomDatabase;)V */
    public static void access$internalEndTransaction(Object arg1) throws Throwable {
        ((api.androidx.room.RoomDatabase) arg1).internalEndTransaction();
        return;
    }

    /** getMCallbacks$annotations()V */
    public static void getMCallbacks$annotations() throws Throwable {
        return;
    }

    /** getMDatabase$annotations()V */
    public static void getMDatabase$annotations() throws Throwable {
        return;
    }

    /** internalBeginTransaction()V */
    public static void internalBeginTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.room.RoomDatabase) self).assertNotMainThread();
                    o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
                    o1 = ((api.androidx.room.RoomDatabase) self).getInvalidationTracker();
                    ((api.androidx.room.InvalidationTracker) o1).syncTriggers(o0);
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isWriteAheadLoggingEnabled();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionNonExclusive();
                    block = 3; continue;
                case 2:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransaction();
                case 3:
                    return;
            }
        }
    }

    /** internalEndTransaction()V */
    public static void internalEndTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).endTransaction();
                    i0 = ((api.androidx.room.RoomDatabase) self).inTransaction();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomDatabase) self).getInvalidationTracker();
                    ((api.androidx.room.InvalidationTracker) o0).refreshVersionsAsync();
                case 2:
                    return;
            }
        }
    }

    /** isOpen$annotations()V */
    public static void isOpen$annotations() throws Throwable {
        return;
    }

    /** query$default(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor; */
    public static Object query$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).query(arg2, arg3);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: query";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** unwrapOpenHelper(Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Ljava/lang/Object; */
    public static Object unwrapOpenHelper(Object self, Object clazz, Object openHelper) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) clazz).isInstance(openHelper);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return openHelper;
                case 2:
                    i0 = (openHelper instanceof api.androidx.room.DelegatingOpenHelper ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    openHelper = bridge.Runtime.cast(openHelper, api.androidx.room.DelegatingOpenHelper.class);
                    openHelper = ((api.androidx.room.DelegatingOpenHelper) openHelper).getDelegate();
                    clazz = ((api.androidx.room.RoomDatabase) self).unwrapOpenHelper(clazz, openHelper);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    clazz = null;
                case 5:
                    return clazz;
            }
        }
    }

    /** assertNotMainThread()V */
    public static void assertNotMainThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.RoomDatabase) self).allowMainThreadQueries;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.room.RoomDatabase) self).isMainThread();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Cannot access database on the main thread since it may potentially lock the UI for a long period of time.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** assertNotSuspendingTransaction()V */
    public static void assertNotSuspendingTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.RoomDatabase) self).inTransaction();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomDatabase) self).suspendingTransactionId;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Cannot access database on a different coroutine context inherited from a suspending transaction.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** beginTransaction()V */
    public static void beginTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.room.RoomDatabase) self).assertNotMainThread();
                    o0 = ((api.androidx.room.RoomDatabase) self).autoCloser;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomDatabase) self).internalBeginTransaction();
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.room.RoomDatabase$beginTransaction$1.$allocate();
                    ((api.androidx.room.RoomDatabase$beginTransaction$1) o1).$init(self);
                    ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
                case 3:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.RoomDatabase) self).isOpen();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomDatabase) self).readWriteLock;
                    o0 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).writeLock();
                    o1 = "readWriteLock.writeLock()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 2:
                    try {
                        o1 = ((api.androidx.room.RoomDatabase) self).getInvalidationTracker();
                        ((api.androidx.room.InvalidationTracker) o1).stopMultiInstanceInvalidation();
                        o1 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
                case 5:
                    return;
            }
        }
    }

    /** compileStatement(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object compileStatement(Object self, Object sql) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        ((api.androidx.room.RoomDatabase) self).assertNotMainThread();
        ((api.androidx.room.RoomDatabase) self).assertNotSuspendingTransaction();
        o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
        sql = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).compileStatement(sql);
        return sql;
    }

    /** endTransaction()V */
    public static void endTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase) self).autoCloser;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomDatabase) self).internalEndTransaction();
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.room.RoomDatabase$endTransaction$1.$allocate();
                    ((api.androidx.room.RoomDatabase$endTransaction$1) o1).$init(self);
                    ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
                case 3:
                    return;
            }
        }
    }

    /** getAutoMigrationSpecs()Ljava/util/Map; */
    public static Object getAutoMigrationSpecs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomDatabase) self).autoMigrationSpecs;
        return o0;
    }

    /** getAutoMigrations(Ljava/util/Map;)Ljava/util/List; */
    public static Object getAutoMigrations(Object self, Object autoMigrationSpecs) throws Throwable {
        Object o0 = null;
        o0 = "autoMigrationSpecs";
        api.kotlin.jvm.internal.Intrinsics.f(autoMigrationSpecs, o0);
        autoMigrationSpecs = api.n6.q.m();
        return autoMigrationSpecs;
    }

    /** getBackingFieldMap()Ljava/util/Map; */
    public static Object getBackingFieldMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomDatabase) self).backingFieldMap;
        return o0;
    }

    /** getCloseLock$room_runtime_release()Ljava/util/concurrent/locks/Lock; */
    public static Object getCloseLock(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.RoomDatabase) self).readWriteLock;
        o0 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).readLock();
        o1 = "readWriteLock.readLock()";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** getInvalidationTracker()Landroidx/room/InvalidationTracker; */
    public static Object getInvalidationTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomDatabase) self).invalidationTracker;
        return o0;
    }

    /** getOpenHelper()Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object getOpenHelper(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase) self).internalOpenHelper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "internalOpenHelper";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** getQueryExecutor()Ljava/util/concurrent/Executor; */
    public static Object getQueryExecutor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase) self).internalQueryExecutor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "internalQueryExecutor";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** getRequiredAutoMigrationSpecs()Ljava/util/Set; */
    public static Object getRequiredAutoMigrationSpecs(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.V.d();
        return o0;
    }

    /** getRequiredTypeConverters()Ljava/util/Map; */
    public static Object getRequiredTypeConverters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.L.h();
        return o0;
    }

    /** getSuspendingTransactionId()Ljava/lang/ThreadLocal; */
    public static Object getSuspendingTransactionId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomDatabase) self).suspendingTransactionId;
        return o0;
    }

    /** getTransactionExecutor()Ljava/util/concurrent/Executor; */
    public static Object getTransactionExecutor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase) self).internalTransactionExecutor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "internalTransactionExecutor";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** getTypeConverter(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object getTypeConverter(Object self, Object klass) throws Throwable {
        Object o0 = null;
        o0 = "klass";
        api.kotlin.jvm.internal.Intrinsics.f(klass, o0);
        o0 = ((api.androidx.room.RoomDatabase) self).typeConverters;
        klass = ((api.java.util.Map) o0).get(klass);
        return klass;
    }

    /** inTransaction()Z */
    public static int inTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).inTransaction();
        return i0;
    }

    /** init(Landroidx/room/DatabaseConfiguration;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.room.RoomDatabase) self).createOpenHelper(arg1);
                    ((api.androidx.room.RoomDatabase) self).internalOpenHelper = o0;
                    o0 = ((api.androidx.room.RoomDatabase) self).getRequiredAutoMigrationSpecs();
                    o1 = api.java.util.BitSet.$allocate();
                    ((api.java.util.BitSet) o1).$init();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = -1;
                    if (i2 == 0) { block = 11; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class.class);
                    o4 = ((api.androidx.room.DatabaseConfiguration) arg1).autoMigrationSpecs;
                    i4 = ((api.java.util.List) o4).size();
                    i4 = i4 + i3;
                    if (i4 < 0) { block = 8; continue; }
                case 3:
                    i5 = i4 + -1;
                    o6 = ((api.androidx.room.DatabaseConfiguration) arg1).autoMigrationSpecs;
                    o6 = ((api.java.util.List) o6).get(i4);
                    o6 = ((api.java.lang.Object) o6).$getClass();
                    i6 = ((api.java.lang.Class) o2).isAssignableFrom(o6);
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.BitSet) o1).set(i4);
                    i3 = i4;
                    block = 8; continue;
                case 5:
                    if (i5 >= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i4 = i5;
                    block = 3; continue;
                case 8:
                    if (i3 < 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.room.RoomDatabase) self).autoMigrationSpecs;
                    o5 = ((api.androidx.room.DatabaseConfiguration) arg1).autoMigrationSpecs;
                    o3 = ((api.java.util.List) o5).get(i3);
                    ((api.java.util.Map) o4).put(o2, o3);
                    block = 1; continue;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "A required auto migration spec (";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.lang.Class) o2).getCanonicalName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ") is missing in the database configuration.";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 11:
                    o0 = ((api.androidx.room.DatabaseConfiguration) arg1).autoMigrationSpecs;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + i3;
                    if (i0 < 0) { block = 17; continue; }
                case 12:
                    i2 = i0 + -1;
                    i0 = ((api.java.util.BitSet) o1).get(i0);
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    if (i2 >= 0) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    i0 = i2;
                    block = 12; continue;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 17:
                    o0 = ((api.androidx.room.RoomDatabase) self).autoMigrationSpecs;
                    o0 = ((api.androidx.room.RoomDatabase) self).getAutoMigrations(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 18:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 19:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.room.migration.Migration.class);
                    o2 = ((api.androidx.room.DatabaseConfiguration) arg1).migrationContainer;
                    i4 = ((api.androidx.room.migration.Migration) o1).startVersion;
                    i5 = ((api.androidx.room.migration.Migration) o1).endVersion;
                    i2 = ((api.androidx.room.RoomDatabase$MigrationContainer) o2).contains(i4, i5);
                    if (i2 != 0) { block = 18; continue; }
                case 20:
                    o2 = ((api.androidx.room.DatabaseConfiguration) arg1).migrationContainer;
                    o1 = new api.androidx.room.migration.Migration[] {(api.androidx.room.migration.Migration) o1};
                    ((api.androidx.room.RoomDatabase$MigrationContainer) o2).addMigrations(o1);
                    block = 18; continue;
                case 21:
                    o0 = api.androidx.room.SQLiteCopyOpenHelper.class;
                    o1 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    o0 = ((api.androidx.room.RoomDatabase) self).unwrapOpenHelper(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.SQLiteCopyOpenHelper.class);
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    ((api.androidx.room.SQLiteCopyOpenHelper) o0).setDatabaseConfiguration(arg1);
                case 23:
                    o0 = api.androidx.room.AutoClosingRoomOpenHelper.class;
                    o1 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    o0 = ((api.androidx.room.RoomDatabase) self).unwrapOpenHelper(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.AutoClosingRoomOpenHelper.class);
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper) o0).autoCloser;
                    ((api.androidx.room.RoomDatabase) self).autoCloser = o1;
                    o1 = ((api.androidx.room.RoomDatabase) self).getInvalidationTracker();
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper) o0).autoCloser;
                    ((api.androidx.room.InvalidationTracker) o1).setAutoCloser(o0);
                case 25:
                    o0 = ((api.androidx.room.DatabaseConfiguration) arg1).journalMode;
                    o1 = api.androidx.room.RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING;
                    if (o0 != o1) { block = 27; continue; }
                case 26:
                    i0 = 1;
                    block = 28; continue;
                case 27:
                    i0 = 0;
                    o0 = null;
                case 28:
                    o1 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o1).setWriteAheadLoggingEnabled(i0);
                    o1 = ((api.androidx.room.DatabaseConfiguration) arg1).callbacks;
                    ((api.androidx.room.RoomDatabase) self).mCallbacks = o1;
                    o1 = ((api.androidx.room.DatabaseConfiguration) arg1).queryExecutor;
                    ((api.androidx.room.RoomDatabase) self).internalQueryExecutor = o1;
                    o1 = api.androidx.room.TransactionExecutor.$allocate();
                    o2 = ((api.androidx.room.DatabaseConfiguration) arg1).transactionExecutor;
                    ((api.androidx.room.TransactionExecutor) o1).$init(o2);
                    ((api.androidx.room.RoomDatabase) self).internalTransactionExecutor = o1;
                    i1 = ((api.androidx.room.DatabaseConfiguration) arg1).allowMainThreadQueries;
                    ((api.androidx.room.RoomDatabase) self).allowMainThreadQueries = i1;
                    ((api.androidx.room.RoomDatabase) self).writeAheadLoggingEnabled = i0;
                    o0 = ((api.androidx.room.DatabaseConfiguration) arg1).multiInstanceInvalidationServiceIntent;
                    if (o0 == null) { block = 32; continue; }
                case 29:
                    o0 = ((api.androidx.room.DatabaseConfiguration) arg1).name;
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    o0 = ((api.androidx.room.RoomDatabase) self).getInvalidationTracker();
                    o1 = ((api.androidx.room.DatabaseConfiguration) arg1).context;
                    o2 = ((api.androidx.room.DatabaseConfiguration) arg1).name;
                    o4 = ((api.androidx.room.DatabaseConfiguration) arg1).multiInstanceInvalidationServiceIntent;
                    ((api.androidx.room.InvalidationTracker) o0).startMultiInstanceInvalidation(o1, o2, o4);
                    block = 32; continue;
                case 31:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Required value was null.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 32:
                    o0 = ((api.androidx.room.RoomDatabase) self).getRequiredTypeConverters();
                    o1 = api.java.util.BitSet.$allocate();
                    ((api.java.util.BitSet) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 33:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 46; continue; }
                case 34:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o2).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.java.util.List) o2).iterator();
                case 35:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 33; continue; }
                case 36:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Class.class);
                    o6 = ((api.androidx.room.DatabaseConfiguration) arg1).typeConverters;
                    i6 = ((api.java.util.List) o6).size();
                    i6 = i6 + i3;
                    if (i6 < 0) { block = 42; continue; }
                case 37:
                    i7 = i6 + -1;
                    o8 = ((api.androidx.room.DatabaseConfiguration) arg1).typeConverters;
                    o8 = ((api.java.util.List) o8).get(i6);
                    o8 = ((api.java.lang.Object) o8).$getClass();
                    i8 = ((api.java.lang.Class) o5).isAssignableFrom(o8);
                    if (i8 == 0) { block = 39; continue; }
                case 38:
                    ((api.java.util.BitSet) o1).set(i6);
                    block = 43; continue;
                case 39:
                    if (i7 >= 0) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    i6 = i7;
                    block = 37; continue;
                case 42:
                    i6 = i3;
                case 43:
                    if (i6 < 0) { block = 45; continue; }
                case 44:
                    o7 = ((api.androidx.room.RoomDatabase) self).typeConverters;
                    o8 = ((api.androidx.room.DatabaseConfiguration) arg1).typeConverters;
                    o6 = ((api.java.util.List) o8).get(i6);
                    ((api.java.util.Map) o7).put(o5, o6);
                    block = 35; continue;
                case 45:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "A required type converter (";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o5);
                    o0 = ") for ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.lang.Class) o4).getCanonicalName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " is missing in the database configuration.";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 46:
                    o0 = ((api.androidx.room.DatabaseConfiguration) arg1).typeConverters;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + i3;
                    if (i0 < 0) { block = 52; continue; }
                case 47:
                    i2 = i0 + -1;
                    i3 = ((api.java.util.BitSet) o1).get(i0);
                    if (i3 == 0) { block = 51; continue; }
                case 48:
                    if (i2 >= 0) { block = 50; continue; }
                case 49:
                    block = 52; continue;
                case 50:
                    i0 = i2;
                    block = 47; continue;
                case 51:
                    arg1 = ((api.androidx.room.DatabaseConfiguration) arg1).typeConverters;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected type converter ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 52:
                    return;
            }
        }
    }

    /** internalInitInvalidationTracker(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void internalInitInvalidationTracker(Object self, Object db) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.f(db, o0);
        o0 = ((api.androidx.room.RoomDatabase) self).getInvalidationTracker();
        ((api.androidx.room.InvalidationTracker) o0).internalInit(db);
        return;
    }

    /** isMainThread$room_runtime_release()Z */
    public static int isMainThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Looper.getMainLooper();
                    o0 = ((api.android.os.Looper) o0).getThread();
                    o1 = api.java.lang.Thread.currentThread();
                    if (o0 != o1) { block = 2; continue; }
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

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase) self).autoCloser;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.room.AutoCloser) o0).isActive();
                case 2:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    block = 6; continue;
                case 3:
                    o0 = ((api.androidx.room.RoomDatabase) self).mDatabase;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isOpen();
                    block = 2; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    return i0;
            }
        }
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        arg1 = api.androidx.room.RoomDatabase.query$default(self, arg1, o0, i1, o0);
        return arg1;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query2(Object self, Object query, Object signal) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.f(query, o0);
                    ((api.androidx.room.RoomDatabase) self).assertNotMainThread();
                    ((api.androidx.room.RoomDatabase) self).assertNotSuspendingTransaction();
                    if (signal == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
                    query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query(query, signal);
                    block = 3; continue;
                case 2:
                    signal = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
                    signal = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) signal).getWritableDatabase();
                    query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) signal).query(query);
                case 3:
                    return query;
            }
        }
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query3(Object self, Object query, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
        o1 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) o1).$init(query, args);
        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query(o1);
        return query;
    }

    /** runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object; */
    public static Object runInTransaction(Object self, Object body) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "body";
                    api.kotlin.jvm.internal.Intrinsics.f(body, o0);
                    ((api.androidx.room.RoomDatabase) self).beginTransaction();
                case 1:
                    try {
                        body = ((api.java.util.concurrent.Callable) body).call();
                        ((api.androidx.room.RoomDatabase) self).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.RoomDatabase) self).endTransaction();
                    return body;
                case 3:
                    body = caughtError;
                    ((api.androidx.room.RoomDatabase) self).endTransaction();
                    throw (Throwable) body;
            }
        }
    }

    /** runInTransaction(Ljava/lang/Runnable;)V */
    public static void runInTransaction2(Object self, Object body) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "body";
                    api.kotlin.jvm.internal.Intrinsics.f(body, o0);
                    ((api.androidx.room.RoomDatabase) self).beginTransaction();
                case 1:
                    try {
                        ((api.java.lang.Runnable) body).run();
                        ((api.androidx.room.RoomDatabase) self).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.RoomDatabase) self).endTransaction();
                    return;
                case 3:
                    body = caughtError;
                    ((api.androidx.room.RoomDatabase) self).endTransaction();
                    throw (Throwable) body;
            }
        }
    }

    /** setAutoMigrationSpecs(Ljava/util/Map;)V */
    public static void setAutoMigrationSpecs(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.room.RoomDatabase) self).autoMigrationSpecs = arg1;
        return;
    }

    /** setTransactionSuccessful()V */
    public static void setTransactionSuccessful(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomDatabase) self).getOpenHelper();
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setTransactionSuccessful();
        return;
    }
}
