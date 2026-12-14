package lowered.androidx.room;

/** androidx.room.InvalidationTracker */
public final class InvalidationTracker {
    public static final String CREATE_TRACKING_TABLE_SQL = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
    /** Landroidx/room/InvalidationTracker$Companion; */
    public static Object Companion;
    public static final String INVALIDATED_COLUMN_NAME = "invalidated";
    public static final String RESET_UPDATED_TABLES_SQL = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";
    public static final String SELECT_UPDATED_TABLES_SQL = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";
    public static final String TABLE_ID_COLUMN_NAME = "table_id";
    /** [Ljava/lang/String; */
    public static String[] TRIGGERS;
    public static final String UPDATE_TABLE_NAME = "room_table_modification_log";
    /** Landroidx/room/AutoCloser; */
    public Object autoCloser;
    /** Landroidx/sqlite/db/SupportSQLiteStatement; */
    public volatile Object cleanupStatement;
    /** Landroidx/room/RoomDatabase; */
    public Object database;
    public volatile boolean initialized;
    /** Landroidx/room/InvalidationLiveDataContainer; */
    public Object invalidationLiveDataContainer;
    /** Landroidx/room/MultiInstanceInvalidationClient; */
    public Object multiInstanceInvalidationClient;
    /** Landroidx/room/InvalidationTracker$ObservedTableTracker; */
    public Object observedTableTracker;
    /** Landroidx/arch/core/internal/SafeIterableMap; */
    public Object observerMap;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object pendingRefresh;
    /** Ljava/lang/Runnable; */
    public Object refreshRunnable;
    /** Ljava/util/Map; */
    public Object shadowTablesMap;
    /** Ljava/lang/Object; */
    public Object syncTriggersLock;
    /** Ljava/util/Map; */
    public Object tableIdLookup;
    /** [Ljava/lang/String; */
    public String[] tablesNames;
    /** Ljava/lang/Object; */
    public Object trackerLock;
    /** Ljava/util/Map; */
    public Object viewTables;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.androidx.room.InvalidationTracker$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.InvalidationTracker$Companion) o0).$init(o1);
        api.androidx.room.InvalidationTracker.Companion = o0;
        o0 = "DELETE";
        o1 = "INSERT";
        o2 = "UPDATE";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.room.InvalidationTracker.TRIGGERS = o0;
        return;
    }

    /** <init>(Landroidx/room/RoomDatabase;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "database";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "shadowTablesMap";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "viewTables";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "tableNames";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.room.InvalidationTracker) self).database = arg1;
                    ((api.androidx.room.InvalidationTracker) self).shadowTablesMap = arg2;
                    ((api.androidx.room.InvalidationTracker) self).viewTables = arg3;
                    arg2 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    iA3 = 0;
                    arg3 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) arg2).$init(iA3);
                    ((api.androidx.room.InvalidationTracker) self).pendingRefresh = arg2;
                    arg2 = api.androidx.room.InvalidationTracker$ObservedTableTracker.$allocate();
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    ((api.androidx.room.InvalidationTracker$ObservedTableTracker) arg2).$init(i0);
                    ((api.androidx.room.InvalidationTracker) self).observedTableTracker = arg2;
                    arg2 = api.androidx.room.InvalidationLiveDataContainer.$allocate();
                    ((api.androidx.room.InvalidationLiveDataContainer) arg2).$init(arg1);
                    ((api.androidx.room.InvalidationTracker) self).invalidationLiveDataContainer = arg2;
                    arg1 = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
                    ((api.androidx.arch.core.internal.SafeIterableMap) arg1).$init();
                    ((api.androidx.room.InvalidationTracker) self).observerMap = arg1;
                    arg1 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) arg1).$init();
                    ((api.androidx.room.InvalidationTracker) self).syncTriggersLock = arg1;
                    arg1 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) arg1).$init();
                    ((api.androidx.room.InvalidationTracker) self).trackerLock = arg1;
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init();
                    ((api.androidx.room.InvalidationTracker) self).tableIdLookup = arg1;
                    iA1 = java.lang.reflect.Array.getLength(arg4);
                    arg2 = new api.java.lang.String[iA1];
                case 1:
                    o0 = "this as java.lang.String).toLowerCase(locale)";
                    o1 = "US";
                    if (iA3 >= iA1) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) arg4)[iA3];
                    o3 = api.java.util.Locale.US;
                    api.kotlin.jvm.internal.p.e(o3, o1);
                    o2 = ((api.java.lang.String) o2).toLowerCase(o3);
                    api.kotlin.jvm.internal.p.e(o2, o0);
                    o4 = api.java.lang.Integer.valueOf(iA3);
                    o5 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    ((api.java.util.Map) o5).put(o2, o4);
                    o4 = ((api.androidx.room.InvalidationTracker) self).shadowTablesMap;
                    o5 = ((Object[]) arg4)[iA3];
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.e(o3, o1);
                    o1 = ((api.java.lang.String) o4).toLowerCase(o3);
                    api.kotlin.jvm.internal.p.e(o1, o0);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = o1;
                case 8:
                    ((Object[]) arg2)[iA3] = o2;
                    iA3 = iA3 + 1;
                    block = 1; continue;
                case 9:
                    ((api.androidx.room.InvalidationTracker) self).tablesNames = arg2;
                    arg1 = ((api.androidx.room.InvalidationTracker) self).shadowTablesMap;
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 10:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 13; continue; }
                case 11:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
                    arg3 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    arg4 = api.java.util.Locale.US;
                    api.kotlin.jvm.internal.p.e(arg4, o1);
                    arg3 = ((api.java.lang.String) arg3).toLowerCase(arg4);
                    api.kotlin.jvm.internal.p.e(arg3, o0);
                    o2 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    i2 = ((api.java.util.Map) o2).containsKey(arg3);
                    if (i2 == 0) { block = 10; continue; }
                case 12:
                    arg2 = ((api.java.util.Map$Entry) arg2).getKey();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    api.kotlin.jvm.internal.p.e(arg4, o1);
                    arg2 = ((api.java.lang.String) arg2).toLowerCase(arg4);
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    arg4 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    arg3 = api.n6.L.i(arg4, arg3);
                    ((api.java.util.Map) arg4).put(arg2, arg3);
                    block = 10; continue;
                case 13:
                    arg1 = api.androidx.room.InvalidationTracker$refreshRunnable$1.$allocate();
                    ((api.androidx.room.InvalidationTracker$refreshRunnable$1) arg1).$init(self);
                    ((api.androidx.room.InvalidationTracker) self).refreshRunnable = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/room/RoomDatabase;[Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "database";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "tableNames";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.n6.L.h();
        o1 = api.n6.L.h();
        i2 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, i2);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        ((api.androidx.room.InvalidationTracker) self).$init(arg1, o0, o1, arg2);
        return;
    }

    /** access$getAutoCloser$p(Landroidx/room/InvalidationTracker;)Landroidx/room/AutoCloser; */
    public static Object access$getAutoCloser$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.InvalidationTracker) arg1).autoCloser;
        return arg1;
    }

    /** getRefreshRunnable$annotations()V */
    public static void getRefreshRunnable$annotations() throws Throwable {
        return;
    }

    /** resolveViews([Ljava/lang/String;)[Ljava/lang/String; */
    public static Object resolveViews(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.V.b();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 6; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.androidx.room.InvalidationTracker) self).viewTables;
                    o6 = api.java.util.Locale.US;
                    o7 = "US";
                    api.kotlin.jvm.internal.p.e(o6, o7);
                    o8 = ((api.java.lang.String) o4).toLowerCase(o6);
                    o9 = "this as java.lang.String).toLowerCase(locale)";
                    api.kotlin.jvm.internal.p.e(o8, o9);
                    i5 = ((api.java.util.Map) o5).containsKey(o8);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = ((api.androidx.room.InvalidationTracker) self).viewTables;
                    api.kotlin.jvm.internal.p.e(o6, o7);
                    o4 = ((api.java.lang.String) o4).toLowerCase(o6);
                    api.kotlin.jvm.internal.p.e(o4, o9);
                    o4 = ((api.java.util.Map) o5).get(o4);
                    api.kotlin.jvm.internal.p.c(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.Collection.class);
                    ((api.java.util.Set) o0).addAll(o4);
                    block = 5; continue;
                case 4:
                    ((api.java.util.Set) o0).add(o4);
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = api.n6.V.a(o0);
                    o0 = new api.java.lang.String[i2];
                    arg1 = ((api.java.util.Collection) arg1).toArray(o0);
                    o0 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
            }
        }
    }

    /** startTrackingTable(Landroidx/sqlite/db/SupportSQLiteDatabase;I)V */
    public static void startTrackingTable(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = ", 0)";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).tablesNames;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = api.androidx.room.InvalidationTracker.TRIGGERS;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "CREATE TEMP TRIGGER IF NOT EXISTS ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = api.androidx.room.InvalidationTracker.Companion;
                    o6 = ((api.androidx.room.InvalidationTracker$Companion) o6).getTriggerName$room_runtime_release(o0, o4);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " AFTER ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " ON `";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o4 = "` BEGIN UPDATE ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "room_table_modification_log";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " SET ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "invalidated";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o6 = " = 1";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " WHERE ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = "table_id";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " = ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(arg2);
                    o6 = " AND ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " = 0";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "; END";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.p.e(o4, o5);
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** stopTrackingTable(Landroidx/sqlite/db/SupportSQLiteDatabase;I)V */
    public static void stopTrackingTable(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).tablesNames;
                    oA2 = ((Object[]) o0)[arg2];
                    o0 = api.androidx.room.InvalidationTracker.TRIGGERS;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "DROP TRIGGER IF EXISTS ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = api.androidx.room.InvalidationTracker.Companion;
                    o3 = ((api.androidx.room.InvalidationTracker$Companion) o5).getTriggerName$room_runtime_release(oA2, o3);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    o4 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** validateAndResolveTableNames([Ljava/lang/String;)[Ljava/lang/String; */
    public static Object validateAndResolveTableNames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.room.InvalidationTracker) self).resolveViews(arg1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    o4 = api.java.util.Locale.US;
                    o5 = "US";
                    api.kotlin.jvm.internal.p.e(o4, o5);
                    o4 = ((api.java.lang.String) o2).toLowerCase(o4);
                    o5 = "this as java.lang.String).toLowerCase(locale)";
                    api.kotlin.jvm.internal.p.e(o4, o5);
                    i3 = ((api.java.util.Map) o3).containsKey(o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "There is no table with name ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    return arg1;
            }
        }
    }

    /** addObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void addObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.InvalidationTracker$Observer) arg1).getTables$room_runtime_release();
                    o0 = ((api.androidx.room.InvalidationTracker) self).resolveViews(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    o6 = api.java.util.Locale.US;
                    o7 = "US";
                    api.kotlin.jvm.internal.p.e(o6, o7);
                    o6 = ((api.java.lang.String) o4).toLowerCase(o6);
                    o7 = "this as java.lang.String).toLowerCase(locale)";
                    api.kotlin.jvm.internal.p.e(o6, o7);
                    o5 = ((api.java.util.Map) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    if (o5 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "There is no table with name ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = api.n6.q.Y0(o1);
                    o2 = api.androidx.room.InvalidationTracker$ObserverWrapper.$allocate();
                    ((api.androidx.room.InvalidationTracker$ObserverWrapper) o2).$init(arg1, o1, o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                    bridge.Runtime.lock(o0);
                case 6:
                    try {
                        o3 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                        arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o3).putIfAbsent(arg1, o2);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    if (arg1 != null) { block = 10; continue; }
                case 8:
                    arg1 = ((api.androidx.room.InvalidationTracker) self).observedTableTracker;
                    i0 = java.lang.reflect.Array.getLength(o1);
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    iA1 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) arg1).onAdded(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers$room_runtime_release();
                case 10:
                    return;
                case 11:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addWeakObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void addWeakObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.androidx.room.InvalidationTracker$WeakObserver.$allocate();
        ((api.androidx.room.InvalidationTracker$WeakObserver) o0).$init(self, arg1);
        ((api.androidx.room.InvalidationTracker) self).addObserver(o0);
        return;
    }

    /** createLiveData([Ljava/lang/String;Ljava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData; */
    public static Object createLiveData(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "tableNames";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "computeFunction";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.room.InvalidationTracker) self).createLiveData(arg1, i0, arg2);
        return arg1;
    }

    /** createLiveData([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData; */
    public static Object createLiveData$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "tableNames";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "computeFunction";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = ((api.androidx.room.InvalidationTracker) self).invalidationLiveDataContainer;
        arg1 = ((api.androidx.room.InvalidationTracker) self).validateAndResolveTableNames(arg1);
        arg1 = ((api.androidx.room.InvalidationLiveDataContainer) o0).create(arg1, arg2, arg3);
        return arg1;
    }

    /** ensureInitialization$room_runtime_release()Z */
    public static int ensureInitialization$room_runtime_release(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).database;
                    i0 = ((api.androidx.room.RoomDatabase) o0).isOpen();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.room.InvalidationTracker) self).initialized;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.room.InvalidationTracker) self).database;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getOpenHelper();
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
                case 4:
                    i0 = ((api.androidx.room.InvalidationTracker) self).initialized;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "ROOM";
                    o2 = "database is not initialized even though it is open";
                    api.io.sentry.android.core.w0.d(o0, o2);
                    return i1;
                case 6:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** getCleanupStatement$room_runtime_release()Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object getCleanupStatement$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).cleanupStatement;
        return o0;
    }

    /** getDatabase$room_runtime_release()Landroidx/room/RoomDatabase; */
    public static Object getDatabase$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).database;
        return o0;
    }

    /** getObserverMap$room_runtime_release()Landroidx/arch/core/internal/SafeIterableMap; */
    public static Object getObserverMap$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).observerMap;
        return o0;
    }

    /** getPendingRefresh()Ljava/util/concurrent/atomic/AtomicBoolean; */
    public static Object getPendingRefresh(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).pendingRefresh;
        return o0;
    }

    /** getTableIdLookup$room_runtime_release()Ljava/util/Map; */
    public static Object getTableIdLookup$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
        return o0;
    }

    /** getTablesNames$room_runtime_release()[Ljava/lang/String; */
    public static Object getTablesNames$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).tablesNames;
        return o0;
    }

    /** internalInit$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void internalInit$room_runtime_release(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "database";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).trackerLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.room.InvalidationTracker) self).initialized;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = "ROOM";
                        o1 = "Invalidation tracker is initialized twice :/.";
                        api.io.sentry.android.core.w0.d(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o1 = "PRAGMA temp_store = MEMORY;";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o1);
                        o1 = "PRAGMA recursive_triggers=\'ON\';";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o1);
                        o1 = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o1);
                        ((api.androidx.room.InvalidationTracker) self).syncTriggers$room_runtime_release(arg1);
                        o1 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";
                        arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).compileStatement(o1);
                        ((api.androidx.room.InvalidationTracker) self).cleanupStatement = arg1;
                        iA1 = 1;
                        ((api.androidx.room.InvalidationTracker) self).initialized = iA1;
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** notifyObserversByTableNames([Ljava/lang/String;)V */
    public static void notifyObserversByTableNames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tables";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                        o3 = "(observer, wrapper)";
                        api.kotlin.jvm.internal.p.e(o2, o3);
                        o3 = ((api.java.util.Map$Entry) o2).getKey();
                        o3 = bridge.Runtime.cast(o3, api.androidx.room.InvalidationTracker$Observer.class);
                        o2 = ((api.java.util.Map$Entry) o2).getValue();
                        o2 = bridge.Runtime.cast(o2, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                        i3 = ((api.androidx.room.InvalidationTracker$Observer) o3).isRemote$room_runtime_release();
                        if (i3 != 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.room.InvalidationTracker$ObserverWrapper) o2).notifyByTableNames$room_runtime_release(arg1);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onAutoCloseCallback$room_runtime_release()V */
    public static void onAutoCloseCallback$room_runtime_release(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).trackerLock;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.room.InvalidationTracker) self).initialized = i1;
                        o1 = ((api.androidx.room.InvalidationTracker) self).observedTableTracker;
                        ((api.androidx.room.InvalidationTracker$ObservedTableTracker) o1).resetTriggerState();
                        o1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** refreshVersionsAsync()V */
    public static void refreshVersionsAsync(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).pendingRefresh;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.InvalidationTracker) self).autoCloser;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                case 3:
                    o0 = ((api.androidx.room.InvalidationTracker) self).database;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getQueryExecutor();
                    o1 = ((api.androidx.room.InvalidationTracker) self).refreshRunnable;
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                case 4:
                    return;
            }
        }
    }

    /** refreshVersionsSync()V */
    public static void refreshVersionsSync(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).autoCloser;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                case 2:
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers$room_runtime_release();
                    o0 = ((api.androidx.room.InvalidationTracker) self).refreshRunnable;
                    ((api.java.lang.Runnable) o0).run();
                    return;
            }
        }
    }

    /** removeObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void removeObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                        arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).remove(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.room.InvalidationTracker) self).observedTableTracker;
                    arg1 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) arg1).getTableIds$room_runtime_release();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, i1);
                    iA1 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) o0).onRemoved(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers$room_runtime_release();
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setAutoCloser$room_runtime_release(Landroidx/room/AutoCloser;)V */
    public static void setAutoCloser$room_runtime_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "autoCloser";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.room.InvalidationTracker) self).autoCloser = arg1;
        o0 = api.androidx.room.c.$allocate();
        ((api.androidx.room.c) o0).$init(self);
        ((api.androidx.room.AutoCloser) arg1).setAutoCloseCallback(o0);
        return;
    }

    /** setCleanupStatement$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteStatement;)V */
    public static void setCleanupStatement$room_runtime_release(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.InvalidationTracker) self).cleanupStatement = arg1;
        return;
    }

    /** startMultiInstanceInvalidation$room_runtime_release(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V */
    public static void startMultiInstanceInvalidation$room_runtime_release(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "serviceIntent";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.androidx.room.MultiInstanceInvalidationClient.$allocate();
        o1 = ((api.androidx.room.InvalidationTracker) self).database;
        o6 = ((api.androidx.room.RoomDatabase) o1).getQueryExecutor();
        o1 = o0;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = self;
        ((api.androidx.room.MultiInstanceInvalidationClient) o1).$init(o2, o3, o4, o5, o6);
        ((api.androidx.room.InvalidationTracker) self).multiInstanceInvalidationClient = o0;
        return;
    }

    /** stopMultiInstanceInvalidation$room_runtime_release()V */
    public static void stopMultiInstanceInvalidation$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).multiInstanceInvalidationClient;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.MultiInstanceInvalidationClient) o0).stop();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.room.InvalidationTracker) self).multiInstanceInvalidationClient = o0;
                    return;
            }
        }
    }

    /** syncTriggers$room_runtime_release()V */
    public static void syncTriggers$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).database;
                    i0 = ((api.androidx.room.RoomDatabase) o0).isOpen();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.room.InvalidationTracker) self).database;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getOpenHelper();
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers$room_runtime_release(o0);
                    return;
            }
        }
    }

    /** syncTriggers$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void syncTriggers$room_runtime_release$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "database";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).inTransaction();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o1 = ((api.androidx.room.InvalidationTracker) self).database;
                        o1 = ((api.androidx.room.RoomDatabase) o1).getCloseLock$room_runtime_release();
                        ((api.java.util.concurrent.locks.Lock) o1).lock();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.androidx.room.InvalidationTracker) self).syncTriggersLock;
                        bridge.Runtime.lock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.androidx.room.InvalidationTracker) self).observedTableTracker;
                        o3 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) o3).getTablesToSync();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 5:
                    if (o3 != null) { block = 12; continue; }
                case 6:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return;
                case 9:
                    arg1 = caughtError;
                    block = 31; continue;
                case 10:
                    arg1 = caughtError;
                    block = 32; continue;
                case 11:
                    arg1 = caughtError;
                    block = 30; continue;
                case 12:
                    try {
                        o4 = api.androidx.room.InvalidationTracker.Companion;
                        ((api.androidx.room.InvalidationTracker$Companion) o4).beginTransactionInternal$room_runtime_release(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 13:
                    try {
                        i4 = java.lang.reflect.Array.getLength(o3);
                        i5 = 0;
                        o5 = null;
                        i6 = i5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 14:
                    try {
                        if (i5 >= i4) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 15:
                    try {
                        i7 = ((int[]) o3)[i5];
                        i8 = i6 + 1;
                        if (i7 == i0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 16:
                    try {
                        i9 = 2;
                        if (i7 == i9) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    try {
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    try {
                        ((api.androidx.room.InvalidationTracker) self).stopTrackingTable(arg1, i6);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o0 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 20:
                    try {
                        ((api.androidx.room.InvalidationTracker) self).startTrackingTable(arg1, i6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 21:
                    try {
                        i5 = i5 + i0;
                        i6 = i8;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 22:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 23:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).endTransaction();
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 24:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    try {
                        ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    block = 33; continue;
                case 27:
                    arg1 = caughtError;
                    block = 29; continue;
                case 28:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).endTransaction();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 29:
                    try {
                        bridge.Runtime.unlock(o2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 30:
                    try {
                        ((api.java.util.concurrent.locks.Lock) o1).unlock();
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 31:
                    o0 = "ROOM";
                    o1 = "Cannot run invalidation tracker. Is the db closed?";
                    api.io.sentry.android.core.w0.e(o0, o1, arg1);
                    block = 33; continue;
                case 32:
                    o0 = "ROOM";
                    o1 = "Cannot run invalidation tracker. Is the db closed?";
                    api.io.sentry.android.core.w0.e(o0, o1, arg1);
                case 33:
                    return;
            }
        }
    }
}
