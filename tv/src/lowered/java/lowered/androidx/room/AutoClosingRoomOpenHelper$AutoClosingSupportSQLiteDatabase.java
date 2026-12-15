package lowered.androidx.room;

/** AutoClosingRoomOpenHelper.kt (androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) */
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase {
    /** Landroidx/room/AutoCloser; */
    public Object autoCloser;

    /** <init>(Landroidx/room/AutoCloser;)V */
    public static void initialize(Object self, Object autoCloser) throws Throwable {
        Object o0 = null;
        o0 = "autoCloser";
        api.kotlin.jvm.internal.Intrinsics.f(autoCloser, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser = autoCloser;
        return;
    }

    /** beginTransaction()V */
    public static void beginTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                case 1:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransaction();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o1).decrementCountAndScheduleClose();
                    throw (Throwable) o0;
            }
        }
    }

    /** beginTransactionNonExclusive()V */
    public static void beginTransactionNonExclusive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                case 1:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionNonExclusive();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o1).decrementCountAndScheduleClose();
                    throw (Throwable) o0;
            }
        }
    }

    /** beginTransactionWithListener(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListener(Object self, Object transactionListener) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transactionListener";
                    api.kotlin.jvm.internal.Intrinsics.f(transactionListener, o0);
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                case 1:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListener(transactionListener);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    transactionListener = caughtError;
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                    throw (Throwable) transactionListener;
            }
        }
    }

    /** beginTransactionWithListenerNonExclusive(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListenerNonExclusive(Object self, Object transactionListener) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transactionListener";
                    api.kotlin.jvm.internal.Intrinsics.f(transactionListener, o0);
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                case 1:
                    try {
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListenerNonExclusive(transactionListener);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    transactionListener = caughtError;
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                    throw (Throwable) transactionListener;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        ((api.androidx.room.AutoCloser) o0).closeDatabaseIfOpen();
        return;
    }

    /** compileStatement(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object compileStatement(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement.$allocate();
        o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) o0).$init(sql, o1);
        return o0;
    }

    /** delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int delete(Object self, Object table, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$delete$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$delete$1) o1).$init(table, whereClause, whereArgs);
        table = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        table = bridge.Runtime.cast(table, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) table).intValue();
        return iA1;
    }

    /** disableWriteAheadLogging()V */
    public static void disableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Enable/disable write ahead logging on the OpenHelper instead of on the database directly.";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** enableWriteAheadLogging()Z */
    public static int enableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Enable/disable write ahead logging on the OpenHelper instead of on the database directly.";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** endTransaction()V */
    public static void endTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).getDelegateDatabase();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                        o0 = ((api.androidx.room.AutoCloser) o0).getDelegateDatabase();
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).endTransaction();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o1).decrementCountAndScheduleClose();
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "End transaction called but delegateDb is null";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** execSQL(Ljava/lang/String;)V */
    public static void execSQL(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$1) o1).$init(sql);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** execSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execSQL2(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.f(bindArgs, o0);
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$2.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$2) o1).$init(sql, bindArgs);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** getAttachedDbs()Ljava/util/List; */
    public static Object getAttachedDbs(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getMaximumSize()J */
    public static long getMaximumSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$maximumSize$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** getPageSize()J */
    public static long getPageSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** getVersion()I */
    public static int getVersion(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        i0 = ((api.java.lang.Number) o0).intValue();
        return i0;
    }

    /** inTransaction()Z */
    public static int inTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).getDelegateDatabase();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1.INSTANCE;
                    o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 3:
                    return i0;
            }
        }
    }

    /** insert(Ljava/lang/String;ILandroid/content/ContentValues;)J */
    public static long insert(Object self, Object table, int conflictAlgorithm, Object values) throws Throwable {
        Object o0 = null, o1 = null;
        long lA1 = 0L;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$insert$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$insert$1) o1).$init(table, conflictAlgorithm, values);
        table = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        table = bridge.Runtime.cast(table, api.java.lang.Number.class);
        lA1 = ((api.java.lang.Number) table).longValue();
        return lA1;
    }

    /** isDatabaseIntegrityOk()Z */
    public static int isDatabaseIntegrityOk(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDatabaseIntegrityOk$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** isDbLockedByCurrentThread()Z */
    public static int isDbLockedByCurrentThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).getDelegateDatabase();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDbLockedByCurrentThread$1.INSTANCE;
                    o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 3:
                    return i0;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).getDelegateDatabase();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isOpen();
                    return i0;
            }
        }
    }

    /** isReadOnly()Z */
    public static int isReadOnly(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isReadOnly$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** isWriteAheadLoggingEnabled()Z */
    public static int isWriteAheadLoggingEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** needUpgrade(I)Z */
    public static int needUpgrade(Object self, int newVersion) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$needUpgrade$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$needUpgrade$1) o1).$init(newVersion);
        oA1 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        newVersion = ((api.java.lang.Boolean) oA1).booleanValue();
        return newVersion;
    }

    /** pokeOpen()V */
    public static void pokeOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1.INSTANCE;
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.f(query, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                        o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query(query);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor.$allocate();
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor) o0).$init(query, o1);
                    return o0;
                case 3:
                    query = caughtError;
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                    throw (Throwable) query;
            }
        }
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query2(Object self, Object query, Object cancellationSignal) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.f(query, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                        o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query(query, cancellationSignal);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    cancellationSignal = api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor.$allocate();
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor) cancellationSignal).$init(query, o0);
                    return cancellationSignal;
                case 3:
                    query = caughtError;
                    cancellationSignal = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) cancellationSignal).decrementCountAndScheduleClose();
                    throw (Throwable) query;
            }
        }
    }

    /** query(Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query3(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.f(query, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                        o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query$2(query);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor.$allocate();
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor) o0).$init(query, o1);
                    return o0;
                case 3:
                    query = caughtError;
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) o0).decrementCountAndScheduleClose();
                    throw (Throwable) query;
            }
        }
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query4(Object self, Object query, Object bindArgs) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.f(query, o0);
                    o0 = "bindArgs";
                    api.kotlin.jvm.internal.Intrinsics.f(bindArgs, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                        o0 = ((api.androidx.room.AutoCloser) o0).incrementCountAndEnsureDbIsOpen();
                        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query$2(query, bindArgs);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bindArgs = api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor.$allocate();
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoClosingRoomOpenHelper$KeepAliveCursor) bindArgs).$init(query, o0);
                    return bindArgs;
                case 3:
                    query = caughtError;
                    bindArgs = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    ((api.androidx.room.AutoCloser) bindArgs).decrementCountAndScheduleClose();
                    throw (Throwable) query;
            }
        }
    }

    /** setForeignKeyConstraintsEnabled(Z)V */
    public static void setForeignKeyConstraintsEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setForeignKeyConstraintsEnabled$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setForeignKeyConstraintsEnabled$1) o1).$init(enabled);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** setLocale(Ljava/util/Locale;)V */
    public static void setLocale(Object self, Object locale) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "locale";
        api.kotlin.jvm.internal.Intrinsics.f(locale, o0);
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setLocale$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setLocale$1) o1).$init(locale);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** setMaxSqlCacheSize(I)V */
    public static void setMaxSqlCacheSize(Object self, int cacheSize) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaxSqlCacheSize$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaxSqlCacheSize$1) o1).$init(cacheSize);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** setMaximumSize(J)J */
    public static long setMaximumSize(Object self, long numBytes) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaximumSize$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaximumSize$1) o1).$init(numBytes);
        oA1 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Number.class);
        numBytes = ((api.java.lang.Number) oA1).longValue();
        return numBytes;
    }

    /** setPageSize(J)V */
    public static void setPageSize(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$2.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$2) o1).$init(arg1);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** setTransactionSuccessful()V */
    public static void setTransactionSuccessful(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
                    o0 = ((api.androidx.room.AutoCloser) o0).getDelegateDatabase();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setTransactionSuccessful();
                    o0 = api.m6.Unit.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "setTransactionSuccessful called but delegateDb is null";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setVersion(I)V */
    public static void setVersion(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$2.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$2) o1).$init(arg1);
        ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return;
    }

    /** update(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int update(Object self, Object table, int conflictAlgorithm, Object values, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o7 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$update$1.$allocate();
        o1 = o7;
        o2 = table;
        i3 = conflictAlgorithm;
        o4 = values;
        o5 = whereClause;
        o6 = whereArgs;
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$update$1) o1).$init(o2, i3, o4, o5, o6);
        table = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o7);
        table = bridge.Runtime.cast(table, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) table).intValue();
        return iA1;
    }

    /** yieldIfContendedSafely()Z */
    public static int yieldIfContendedSafely(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$1.INSTANCE;
        o0 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** yieldIfContendedSafely(J)Z */
    public static int yieldIfContendedSafely2(Object self, long sleepAfterYieldDelayMillis) throws Throwable {
        Object oA1 = null, oA2 = null;
        int iA1 = 0;
        oA1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase) self).autoCloser;
        oA2 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$2.INSTANCE;
        oA1 = ((api.androidx.room.AutoCloser) oA1).executeRefCountingFunction(oA2);
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) oA1).booleanValue();
        return iA1;
    }
}
