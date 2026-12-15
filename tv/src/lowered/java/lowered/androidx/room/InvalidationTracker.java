package lowered.androidx.room;

/** InvalidationTracker.kt (androidx.room.InvalidationTracker) */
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
    public static void initialize(Object self, Object database, Object shadowTablesMap, Object viewTables, Object tableNames) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "database";
                    api.kotlin.jvm.internal.Intrinsics.f(database, o0);
                    o0 = "shadowTablesMap";
                    api.kotlin.jvm.internal.Intrinsics.f(shadowTablesMap, o0);
                    o0 = "viewTables";
                    api.kotlin.jvm.internal.Intrinsics.f(viewTables, o0);
                    o0 = "tableNames";
                    api.kotlin.jvm.internal.Intrinsics.f(tableNames, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.room.InvalidationTracker) self).database = database;
                    ((api.androidx.room.InvalidationTracker) self).shadowTablesMap = shadowTablesMap;
                    ((api.androidx.room.InvalidationTracker) self).viewTables = viewTables;
                    shadowTablesMap = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    iA3 = 0;
                    viewTables = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) shadowTablesMap).$init(iA3);
                    ((api.androidx.room.InvalidationTracker) self).pendingRefresh = shadowTablesMap;
                    shadowTablesMap = api.androidx.room.InvalidationTracker$ObservedTableTracker.$allocate();
                    i0 = java.lang.reflect.Array.getLength(tableNames);
                    ((api.androidx.room.InvalidationTracker$ObservedTableTracker) shadowTablesMap).$init(i0);
                    ((api.androidx.room.InvalidationTracker) self).observedTableTracker = shadowTablesMap;
                    shadowTablesMap = api.androidx.room.InvalidationLiveDataContainer.$allocate();
                    ((api.androidx.room.InvalidationLiveDataContainer) shadowTablesMap).$init(database);
                    ((api.androidx.room.InvalidationTracker) self).invalidationLiveDataContainer = shadowTablesMap;
                    database = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
                    ((api.androidx.arch.core.internal.SafeIterableMap) database).$init();
                    ((api.androidx.room.InvalidationTracker) self).observerMap = database;
                    database = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) database).$init();
                    ((api.androidx.room.InvalidationTracker) self).syncTriggersLock = database;
                    database = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) database).$init();
                    ((api.androidx.room.InvalidationTracker) self).trackerLock = database;
                    database = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) database).$init();
                    ((api.androidx.room.InvalidationTracker) self).tableIdLookup = database;
                    iA1 = java.lang.reflect.Array.getLength(tableNames);
                    shadowTablesMap = new api.java.lang.String[iA1];
                case 1:
                    o0 = "this as java.lang.String).toLowerCase(locale)";
                    o1 = "US";
                    if (iA3 >= iA1) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) tableNames)[iA3];
                    o3 = api.java.util.Locale.US;
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    o2 = ((api.java.lang.String) o2).toLowerCase(o3);
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                    o4 = api.java.lang.Integer.valueOf(iA3);
                    o5 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    ((api.java.util.Map) o5).put(o2, o4);
                    o4 = ((api.androidx.room.InvalidationTracker) self).shadowTablesMap;
                    o5 = ((Object[]) tableNames)[iA3];
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    o1 = ((api.java.lang.String) o4).toLowerCase(o3);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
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
                    ((Object[]) shadowTablesMap)[iA3] = o2;
                    iA3 = iA3 + 1;
                    block = 1; continue;
                case 9:
                    ((api.androidx.room.InvalidationTracker) self).tablesNames = shadowTablesMap;
                    database = ((api.androidx.room.InvalidationTracker) self).shadowTablesMap;
                    database = ((api.java.util.Map) database).entrySet();
                    database = ((api.java.util.Set) database).iterator();
                case 10:
                    iA2 = ((api.java.util.Iterator) database).hasNext();
                    if (iA2 == 0) { block = 13; continue; }
                case 11:
                    shadowTablesMap = ((api.java.util.Iterator) database).next();
                    shadowTablesMap = bridge.Runtime.cast(shadowTablesMap, api.java.util.Map$Entry.class);
                    viewTables = ((api.java.util.Map$Entry) shadowTablesMap).getValue();
                    viewTables = bridge.Runtime.cast(viewTables, api.java.lang.String.class);
                    tableNames = api.java.util.Locale.US;
                    api.kotlin.jvm.internal.Intrinsics.e(tableNames, o1);
                    viewTables = ((api.java.lang.String) viewTables).toLowerCase(tableNames);
                    api.kotlin.jvm.internal.Intrinsics.e(viewTables, o0);
                    o2 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    i2 = ((api.java.util.Map) o2).containsKey(viewTables);
                    if (i2 == 0) { block = 10; continue; }
                case 12:
                    shadowTablesMap = ((api.java.util.Map$Entry) shadowTablesMap).getKey();
                    shadowTablesMap = bridge.Runtime.cast(shadowTablesMap, api.java.lang.String.class);
                    api.kotlin.jvm.internal.Intrinsics.e(tableNames, o1);
                    shadowTablesMap = ((api.java.lang.String) shadowTablesMap).toLowerCase(tableNames);
                    api.kotlin.jvm.internal.Intrinsics.e(shadowTablesMap, o0);
                    tableNames = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    viewTables = api.n6.L.i(tableNames, viewTables);
                    ((api.java.util.Map) tableNames).put(shadowTablesMap, viewTables);
                    block = 10; continue;
                case 13:
                    database = api.androidx.room.InvalidationTracker$refreshRunnable$1.$allocate();
                    ((api.androidx.room.InvalidationTracker$refreshRunnable$1) database).$init(self);
                    ((api.androidx.room.InvalidationTracker) self).refreshRunnable = database;
                    return;
            }
        }
    }

    /** <init>(Landroidx/room/RoomDatabase;[Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object database, Object tableNames) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "database";
        api.kotlin.jvm.internal.Intrinsics.f(database, o0);
        o0 = "tableNames";
        api.kotlin.jvm.internal.Intrinsics.f(tableNames, o0);
        o0 = api.n6.L.h();
        o1 = api.n6.L.h();
        i2 = java.lang.reflect.Array.getLength(tableNames);
        tableNames = api.java.util.Arrays.copyOf$2(tableNames, i2);
        tableNames = bridge.Runtime.cast(tableNames, api.java.lang.String[].class);
        ((api.androidx.room.InvalidationTracker) self).$init(database, o0, o1, tableNames);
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
    public static Object resolveViews(Object self, Object names) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.V.b();
                    i1 = java.lang.reflect.Array.getLength(names);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 6; continue; }
                case 2:
                    o4 = ((Object[]) names)[i3];
                    o5 = ((api.androidx.room.InvalidationTracker) self).viewTables;
                    o6 = api.java.util.Locale.US;
                    o7 = "US";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                    o8 = ((api.java.lang.String) o4).toLowerCase(o6);
                    o9 = "this as java.lang.String).toLowerCase(locale)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o9);
                    i5 = ((api.java.util.Map) o5).containsKey(o8);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = ((api.androidx.room.InvalidationTracker) self).viewTables;
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                    o4 = ((api.java.lang.String) o4).toLowerCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o9);
                    o4 = ((api.java.util.Map) o5).get(o4);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.Collection.class);
                    ((api.java.util.Set) o0).addAll(o4);
                    block = 5; continue;
                case 4:
                    ((api.java.util.Set) o0).add(o4);
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    names = api.n6.V.a(o0);
                    o0 = new api.java.lang.String[i2];
                    names = ((api.java.util.Collection) names).toArray(o0);
                    o0 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
                    api.kotlin.jvm.internal.Intrinsics.d(names, o0);
                    names = bridge.Runtime.cast(names, api.java.lang.String[].class);
                    return names;
            }
        }
    }

    /** startTrackingTable(Landroidx/sqlite/db/SupportSQLiteDatabase;I)V */
    public static void startTrackingTable(Object self, Object db, int tableId) throws Throwable {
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
                    ((api.java.lang.StringBuilder) o0).append(tableId);
                    o1 = ", 0)";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).execSQL(o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).tablesNames;
                    o0 = ((Object[]) o0)[tableId];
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
                    ((api.java.lang.StringBuilder) o5).append(tableId);
                    o6 = " AND ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " = 0";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "; END";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).execSQL(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** stopTrackingTable(Landroidx/sqlite/db/SupportSQLiteDatabase;I)V */
    public static void stopTrackingTable(Object self, Object db, int tableId) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.InvalidationTracker) self).tablesNames;
                    oA2 = ((Object[]) o0)[tableId];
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
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).execSQL(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** validateAndResolveTableNames([Ljava/lang/String;)[Ljava/lang/String; */
    public static Object validateAndResolveTableNames(Object self, Object tableNames) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    tableNames = ((api.androidx.room.InvalidationTracker) self).resolveViews(tableNames);
                    i0 = java.lang.reflect.Array.getLength(tableNames);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) tableNames)[i1];
                    o3 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
                    o4 = api.java.util.Locale.US;
                    o5 = "US";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o4 = ((api.java.lang.String) o2).toLowerCase(o4);
                    o5 = "this as java.lang.String).toLowerCase(locale)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    i3 = ((api.java.util.Map) o3).containsKey(o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    tableNames = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) tableNames).$init();
                    o0 = "There is no table with name ";
                    ((api.java.lang.StringBuilder) tableNames).append(o0);
                    ((api.java.lang.StringBuilder) tableNames).append(o2);
                    tableNames = ((api.java.lang.StringBuilder) tableNames).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    tableNames = ((api.java.lang.Object) tableNames).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(tableNames);
                    throw (Throwable) o0;
                case 5:
                    return tableNames;
            }
        }
    }

    /** addObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void addObserver(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.f(observer, o0);
                    o0 = ((api.androidx.room.InvalidationTracker$Observer) observer).getTables();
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
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                    o6 = ((api.java.lang.String) o4).toLowerCase(o6);
                    o7 = "this as java.lang.String).toLowerCase(locale)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                    o5 = ((api.java.util.Map) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    if (o5 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 4:
                    observer = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "There is no table with name ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) observer).$init(o0);
                    throw (Throwable) observer;
                case 5:
                    o1 = api.n6.q.Y0(o1);
                    o2 = api.androidx.room.InvalidationTracker$ObserverWrapper.$allocate();
                    ((api.androidx.room.InvalidationTracker$ObserverWrapper) o2).$init(observer, o1, o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                    bridge.Runtime.lock(o0);
                case 6:
                    try {
                        o3 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                        observer = ((api.androidx.arch.core.internal.SafeIterableMap) o3).putIfAbsent(observer, o2);
                        observer = bridge.Runtime.cast(observer, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    if (observer != null) { block = 10; continue; }
                case 8:
                    observer = ((api.androidx.room.InvalidationTracker) self).observedTableTracker;
                    i0 = java.lang.reflect.Array.getLength(o1);
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    iA1 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) observer).onAdded(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers();
                case 10:
                    return;
                case 11:
                    observer = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) observer;
            }
        }
    }

    /** addWeakObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void addWeakObserver(Object self, Object observer) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.Intrinsics.f(observer, o0);
        o0 = api.androidx.room.InvalidationTracker$WeakObserver.$allocate();
        ((api.androidx.room.InvalidationTracker$WeakObserver) o0).$init(self, observer);
        ((api.androidx.room.InvalidationTracker) self).addObserver(o0);
        return;
    }

    /** createLiveData([Ljava/lang/String;Ljava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData; */
    public static Object createLiveData(Object self, Object tableNames, Object computeFunction) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "tableNames";
        api.kotlin.jvm.internal.Intrinsics.f(tableNames, o0);
        o0 = "computeFunction";
        api.kotlin.jvm.internal.Intrinsics.f(computeFunction, o0);
        i0 = 0;
        o0 = null;
        tableNames = ((api.androidx.room.InvalidationTracker) self).createLiveData(tableNames, i0, computeFunction);
        return tableNames;
    }

    /** createLiveData([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData; */
    public static Object createLiveData2(Object self, Object tableNames, int inTransaction, Object computeFunction) throws Throwable {
        Object o0 = null;
        o0 = "tableNames";
        api.kotlin.jvm.internal.Intrinsics.f(tableNames, o0);
        o0 = "computeFunction";
        api.kotlin.jvm.internal.Intrinsics.f(computeFunction, o0);
        o0 = ((api.androidx.room.InvalidationTracker) self).invalidationLiveDataContainer;
        tableNames = ((api.androidx.room.InvalidationTracker) self).validateAndResolveTableNames(tableNames);
        tableNames = ((api.androidx.room.InvalidationLiveDataContainer) o0).create(tableNames, inTransaction, computeFunction);
        return tableNames;
    }

    /** ensureInitialization$room_runtime_release()Z */
    public static int ensureInitialization(Object self) throws Throwable {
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
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, o2);
                    return i1;
                case 6:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** getCleanupStatement$room_runtime_release()Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object getCleanupStatement(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).cleanupStatement;
        return o0;
    }

    /** getDatabase$room_runtime_release()Landroidx/room/RoomDatabase; */
    public static Object getDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).database;
        return o0;
    }

    /** getObserverMap$room_runtime_release()Landroidx/arch/core/internal/SafeIterableMap; */
    public static Object getObserverMap(Object self) throws Throwable {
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
    public static Object getTableIdLookup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).tableIdLookup;
        return o0;
    }

    /** getTablesNames$room_runtime_release()[Ljava/lang/String; */
    public static Object getTablesNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker) self).tablesNames;
        return o0;
    }

    /** internalInit$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void internalInit(Object self, Object database) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "database";
                    api.kotlin.jvm.internal.Intrinsics.f(database, o0);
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
                        database = "ROOM";
                        o1 = "Invalidation tracker is initialized twice :/.";
                        api.io.sentry.android.core.SentryLogcatAdapter.d(database, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    database = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o1 = "PRAGMA temp_store = MEMORY;";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).execSQL(o1);
                        o1 = "PRAGMA recursive_triggers=\'ON\';";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).execSQL(o1);
                        o1 = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).execSQL(o1);
                        ((api.androidx.room.InvalidationTracker) self).syncTriggers(database);
                        o1 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";
                        database = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).compileStatement(o1);
                        ((api.androidx.room.InvalidationTracker) self).cleanupStatement = database;
                        iA1 = 1;
                        ((api.androidx.room.InvalidationTracker) self).initialized = iA1;
                        database = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) database;
            }
        }
    }

    /** notifyObserversByTableNames([Ljava/lang/String;)V */
    public static void notifyObserversByTableNames(Object self, Object tables) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tables";
                    api.kotlin.jvm.internal.Intrinsics.f(tables, o0);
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
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                        o3 = ((api.java.util.Map$Entry) o2).getKey();
                        o3 = bridge.Runtime.cast(o3, api.androidx.room.InvalidationTracker$Observer.class);
                        o2 = ((api.java.util.Map$Entry) o2).getValue();
                        o2 = bridge.Runtime.cast(o2, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                        i3 = ((api.androidx.room.InvalidationTracker$Observer) o3).isRemote();
                        if (i3 != 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.room.InvalidationTracker$ObserverWrapper) o2).notifyByTableNames(tables);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        tables = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        tables = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) tables;
            }
        }
    }

    /** onAutoCloseCallback$room_runtime_release()V */
    public static void onAutoCloseCallback(Object self) throws Throwable {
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
                        o1 = api.m6.Unit.a;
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
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers();
                    o0 = ((api.androidx.room.InvalidationTracker) self).refreshRunnable;
                    ((api.java.lang.Runnable) o0).run();
                    return;
            }
        }
    }

    /** removeObserver(Landroidx/room/InvalidationTracker$Observer;)V */
    public static void removeObserver(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.f(observer, o0);
                    o0 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.room.InvalidationTracker) self).observerMap;
                        observer = ((api.androidx.arch.core.internal.SafeIterableMap) o1).remove(observer);
                        observer = bridge.Runtime.cast(observer, api.androidx.room.InvalidationTracker$ObserverWrapper.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    if (observer == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.room.InvalidationTracker) self).observedTableTracker;
                    observer = ((api.androidx.room.InvalidationTracker$ObserverWrapper) observer).getTableIds();
                    i1 = java.lang.reflect.Array.getLength(observer);
                    observer = api.java.util.Arrays.copyOf$4(observer, i1);
                    iA1 = ((api.androidx.room.InvalidationTracker$ObservedTableTracker) o0).onRemoved(observer);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers();
                case 5:
                    return;
                case 6:
                    observer = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) observer;
            }
        }
    }

    /** setAutoCloser$room_runtime_release(Landroidx/room/AutoCloser;)V */
    public static void setAutoCloser(Object self, Object autoCloser) throws Throwable {
        Object o0 = null;
        o0 = "autoCloser";
        api.kotlin.jvm.internal.Intrinsics.f(autoCloser, o0);
        ((api.androidx.room.InvalidationTracker) self).autoCloser = autoCloser;
        o0 = api.androidx.room.c.$allocate();
        ((api.androidx.room.c) o0).$init(self);
        ((api.androidx.room.AutoCloser) autoCloser).setAutoCloseCallback(o0);
        return;
    }

    /** setCleanupStatement$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteStatement;)V */
    public static void setCleanupStatement(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.InvalidationTracker) self).cleanupStatement = arg1;
        return;
    }

    /** startMultiInstanceInvalidation$room_runtime_release(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V */
    public static void startMultiInstanceInvalidation(Object self, Object context, Object name, Object serviceIntent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "serviceIntent";
        api.kotlin.jvm.internal.Intrinsics.f(serviceIntent, o0);
        o0 = api.androidx.room.MultiInstanceInvalidationClient.$allocate();
        o1 = ((api.androidx.room.InvalidationTracker) self).database;
        o6 = ((api.androidx.room.RoomDatabase) o1).getQueryExecutor();
        o1 = o0;
        o2 = context;
        o3 = name;
        o4 = serviceIntent;
        o5 = self;
        ((api.androidx.room.MultiInstanceInvalidationClient) o1).$init(o2, o3, o4, o5, o6);
        ((api.androidx.room.InvalidationTracker) self).multiInstanceInvalidationClient = o0;
        return;
    }

    /** stopMultiInstanceInvalidation$room_runtime_release()V */
    public static void stopMultiInstanceInvalidation(Object self) throws Throwable {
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
    public static void syncTriggers(Object self) throws Throwable {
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
                    ((api.androidx.room.InvalidationTracker) self).syncTriggers(o0);
                    return;
            }
        }
    }

    /** syncTriggers$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void syncTriggers2(Object self, Object database) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "database";
                    api.kotlin.jvm.internal.Intrinsics.f(database, o1);
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).inTransaction();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o1 = ((api.androidx.room.InvalidationTracker) self).database;
                        o1 = ((api.androidx.room.RoomDatabase) o1).getCloseLock();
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
                    database = caughtError;
                    block = 31; continue;
                case 10:
                    database = caughtError;
                    block = 32; continue;
                case 11:
                    database = caughtError;
                    block = 30; continue;
                case 12:
                    try {
                        o4 = api.androidx.room.InvalidationTracker.Companion;
                        ((api.androidx.room.InvalidationTracker$Companion) o4).beginTransactionInternal$room_runtime_release(database);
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
                        ((api.androidx.room.InvalidationTracker) self).stopTrackingTable(database, i6);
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
                        ((api.androidx.room.InvalidationTracker) self).startTrackingTable(database, i6);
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
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 23:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).endTransaction();
                        database = api.m6.Unit.a;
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
                    database = caughtError;
                    block = 29; continue;
                case 28:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).endTransaction();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 29:
                    try {
                        bridge.Runtime.unlock(o2);
                        throw (Throwable) database;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 30:
                    try {
                        ((api.java.util.concurrent.locks.Lock) o1).unlock();
                        throw (Throwable) database;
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
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o1, database);
                    block = 33; continue;
                case 32:
                    o0 = "ROOM";
                    o1 = "Cannot run invalidation tracker. Is the db closed?";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o1, database);
                case 33:
                    return;
            }
        }
    }
}
