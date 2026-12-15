package lowered.androidx.sqlite.db.framework;

/** FrameworkSQLiteDatabase.kt (androidx.sqlite.db.framework.FrameworkSQLiteDatabase) */
public final class FrameworkSQLiteDatabase {
    /** [Ljava/lang/String; */
    public static String[] CONFLICT_VALUES;
    /** Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase$Companion; */
    public static Object Companion;
    /** [Ljava/lang/String; */
    public static String[] EMPTY_STRING_ARRAY;
    /** Ljava/util/List; */
    public Object attachedDbs;
    /** Landroid/database/sqlite/SQLiteDatabase; */
    public Object delegate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Companion) o0).$init(o1);
        api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.Companion = o0;
        o6 = " OR IGNORE ";
        o7 = " OR REPLACE ";
        o2 = "";
        o3 = " OR ROLLBACK ";
        o4 = " OR ABORT ";
        o5 = " OR FAIL ";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.CONFLICT_VALUES = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[i0];
        api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.EMPTY_STRING_ARRAY = o0;
        return;
    }

    /** <init>(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void initialize(Object self, Object delegate) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate = delegate;
        delegate = ((api.android.database.sqlite.SQLiteDatabase) delegate).getAttachedDbs();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).attachedDbs = delegate;
        return;
    }

    /** f(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor; */
    public static Object f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.query$lambda$1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** i(Lt7/p;Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.query$lambda$0(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** query$lambda$0(Lt7/p;Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor; */
    public static Object query$lambda$0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.t7.Functions$p) arg1).invoke(arg2, arg3, arg4, arg5);
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        return arg1;
    }

    /** query$lambda$1(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor; */
    public static Object query$lambda$1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg2 = "$query";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = api.androidx.sqlite.db.framework.FrameworkSQLiteProgram.$allocate();
        api.kotlin.jvm.internal.Intrinsics.d(arg5);
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteProgram) arg2).$init(arg5);
        ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).bindTo(arg2);
        arg1 = api.android.database.sqlite.SQLiteCursor.$allocate();
        ((api.android.database.sqlite.SQLiteCursor) arg1).$init(arg3, arg4, arg5);
        return arg1;
    }

    /** beginTransaction()V */
    public static void beginTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).beginTransaction();
        return;
    }

    /** beginTransactionNonExclusive()V */
    public static void beginTransactionNonExclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).beginTransactionNonExclusive();
        return;
    }

    /** beginTransactionWithListener(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListener(Object self, Object transactionListener) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.Intrinsics.g(transactionListener, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).beginTransactionWithListener(transactionListener);
        return;
    }

    /** beginTransactionWithListenerNonExclusive(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListenerNonExclusive(Object self, Object transactionListener) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.Intrinsics.g(transactionListener, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).beginTransactionWithListenerNonExclusive(transactionListener);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteClosable) o0).close();
        return;
    }

    /** compileStatement(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object compileStatement(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteStatement.$allocate();
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) o1).compileStatement(arg1);
        o1 = "delegate.compileStatement(sql)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteStatement) o0).$init(arg1);
        return o0;
    }

    /** delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int delete(Object self, Object table, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "table";
                    api.kotlin.jvm.internal.Intrinsics.g(table, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DELETE FROM ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(table);
                    if (whereClause == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.lang.CharSequence) whereClause).length();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    table = " WHERE ";
                    ((api.java.lang.StringBuilder) o0).append(table);
                    ((api.java.lang.StringBuilder) o0).append(whereClause);
                case 4:
                    table = ((api.java.lang.StringBuilder) o0).$toString();
                    whereClause = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(table, whereClause);
                    table = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).compileStatement(table);
                    whereClause = api.androidx.sqlite.db.SimpleSQLiteQuery.Companion;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) whereClause).bind(table, whereArgs);
                    iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) table).executeUpdateDelete();
                    return iA1;
            }
        }
    }

    /** disableWriteAheadLogging()V */
    public static void disableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.disableWriteAheadLogging(o0);
        return;
    }

    /** enableWriteAheadLogging()Z */
    public static int enableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).enableWriteAheadLogging();
        return i0;
    }

    /** endTransaction()V */
    public static void endTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).endTransaction();
        return;
    }

    /** execPerConnectionSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execPerConnectionSQL(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sql";
                    api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl.INSTANCE;
                    o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl) o0).execPerConnectionSQL(o1, sql, bindArgs);
                    return;
                case 2:
                    sql = api.java.lang.UnsupportedOperationException.$allocate();
                    bindArgs = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) bindArgs).$init();
                    o1 = "execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: ";
                    ((api.java.lang.StringBuilder) bindArgs).append(o1);
                    ((api.java.lang.StringBuilder) bindArgs).append(i0);
                    bindArgs = ((api.java.lang.StringBuilder) bindArgs).$toString();
                    ((api.java.lang.UnsupportedOperationException) sql).$init(bindArgs);
                    throw (Throwable) sql;
            }
        }
    }

    /** execSQL(Ljava/lang/String;)V */
    public static void execSQL(Object self, Object sql) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(sql);
        return;
    }

    /** execSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execSQL2(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.g(bindArgs, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(sql, bindArgs);
        return;
    }

    /** getAttachedDbs()Ljava/util/List; */
    public static Object getAttachedDbs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).attachedDbs;
        return o0;
    }

    /** getMaximumSize()J */
    public static long getMaximumSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        l0 = ((api.android.database.sqlite.SQLiteDatabase) o0).getMaximumSize();
        return l0;
    }

    /** getPageSize()J */
    public static long getPageSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        l0 = ((api.android.database.sqlite.SQLiteDatabase) o0).getPageSize();
        return l0;
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        o0 = ((api.android.database.sqlite.SQLiteDatabase) o0).getPath();
        return o0;
    }

    /** getVersion()I */
    public static int getVersion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).getVersion();
        return i0;
    }

    /** inTransaction()Z */
    public static int inTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).inTransaction();
        return i0;
    }

    /** insert(Ljava/lang/String;ILandroid/content/ContentValues;)J */
    public static long insert(Object self, Object table, int conflictAlgorithm, Object values) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long lA1 = 0L;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.g(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.g(values, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i1 = 0;
        o1 = null;
        lA1 = ((api.android.database.sqlite.SQLiteDatabase) o0).insertWithOnConflict(table, o1, values, conflictAlgorithm);
        return lA1;
    }

    /** isDatabaseIntegrityOk()Z */
    public static int isDatabaseIntegrityOk(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).isDatabaseIntegrityOk();
        return i0;
    }

    /** isDbLockedByCurrentThread()Z */
    public static int isDbLockedByCurrentThread(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).isDbLockedByCurrentThread();
        return i0;
    }

    /** isDelegate(Landroid/database/sqlite/SQLiteDatabase;)Z */
    public static int isDelegate(Object self, Object sqLiteDatabase) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "sqLiteDatabase";
        api.kotlin.jvm.internal.Intrinsics.g(sqLiteDatabase, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, sqLiteDatabase);
        return iA1;
    }

    /** isExecPerConnectionSQLSupported()Z */
    public static int isExecPerConnectionSQLSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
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
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).isOpen();
        return i0;
    }

    /** isReadOnly()Z */
    public static int isReadOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).isReadOnly();
        return i0;
    }

    /** isWriteAheadLoggingEnabled()Z */
    public static int isWriteAheadLoggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.isWriteAheadLoggingEnabled(o0);
        return i0;
    }

    /** needUpgrade(I)Z */
    public static int needUpgrade(Object self, int newVersion) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        newVersion = ((api.android.database.sqlite.SQLiteDatabase) o0).needUpgrade(newVersion);
        return newVersion;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1.$allocate();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1) o0).$init(query);
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        o2 = api.androidx.sqlite.db.framework.b.$allocate();
        ((api.androidx.sqlite.db.framework.b) o2).$init(o0);
        query = ((api.androidx.sqlite.db.SupportSQLiteQuery) query).getSql();
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.EMPTY_STRING_ARRAY;
        i3 = 0;
        o3 = null;
        query = ((api.android.database.sqlite.SQLiteDatabase) o1).rawQueryWithFactory(o2, query, o0, o3);
        o0 = "delegate.rawQueryWithFac\u2026EMPTY_STRING_ARRAY, null)";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        return query;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query2(Object self, Object query, Object cancellationSignal) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        o2 = ((api.androidx.sqlite.db.SupportSQLiteQuery) query).getSql();
        o3 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.EMPTY_STRING_ARRAY;
        api.kotlin.jvm.internal.Intrinsics.d(cancellationSignal);
        o6 = api.androidx.sqlite.db.framework.a.$allocate();
        ((api.androidx.sqlite.db.framework.a) o6).$init(query);
        i4 = 0;
        o4 = null;
        o5 = cancellationSignal;
        query = api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.rawQueryWithFactory(o1, o2, o3, o4, o5, o6);
        return query;
    }

    /** query(Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query3(Object self, Object query) throws Throwable {
        Object o0 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) o0).$init(query);
        query = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).query(o0);
        return query;
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query4(Object self, Object query, Object bindArgs) throws Throwable {
        Object o0 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.g(bindArgs, o0);
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) o0).$init(query, bindArgs);
        query = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).query(o0);
        return query;
    }

    /** setForeignKeyConstraintsEnabled(Z)V */
    public static void setForeignKeyConstraintsEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.setForeignKeyConstraintsEnabled(o0, enabled);
        return;
    }

    /** setLocale(Ljava/util/Locale;)V */
    public static void setLocale(Object self, Object locale) throws Throwable {
        Object o0 = null;
        o0 = "locale";
        api.kotlin.jvm.internal.Intrinsics.g(locale, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setLocale(locale);
        return;
    }

    /** setMaxSqlCacheSize(I)V */
    public static void setMaxSqlCacheSize(Object self, int cacheSize) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setMaxSqlCacheSize(cacheSize);
        return;
    }

    /** setMaximumSize(J)J */
    public static long setMaximumSize(Object self, long numBytes) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setMaximumSize(numBytes);
        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        numBytes = ((api.android.database.sqlite.SQLiteDatabase) oA1).getMaximumSize();
        return numBytes;
    }

    /** setMaximumSize(J)V */
    public static void setMaximumSize2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setMaximumSize(arg1);
        return;
    }

    /** setPageSize(J)V */
    public static void setPageSize(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setPageSize(arg1);
        return;
    }

    /** setTransactionSuccessful()V */
    public static void setTransactionSuccessful(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setTransactionSuccessful();
        return;
    }

    /** setVersion(I)V */
    public static void setVersion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setVersion(arg1);
        return;
    }

    /** update(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int update(Object self, Object table, int conflictAlgorithm, Object arg3, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "table";
                    api.kotlin.jvm.internal.Intrinsics.g(table, o0);
                    o0 = "values";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = ((api.android.content.ContentValues) arg3).size();
                    if (i0 == 0) { block = 17; continue; }
                case 1:
                    i0 = ((api.android.content.ContentValues) arg3).size();
                    if (whereArgs != null) { block = 3; continue; }
                case 2:
                    i1 = i0;
                    block = 4; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(whereArgs);
                    i1 = i1 + i0;
                case 4:
                    o2 = new api.java.lang.Object[i1];
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "UPDATE ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.CONFLICT_VALUES;
                    oA2 = ((Object[]) o4)[conflictAlgorithm];
                    ((api.java.lang.StringBuilder) o3).append(oA2);
                    ((api.java.lang.StringBuilder) o3).append(table);
                    table = " SET ";
                    ((api.java.lang.StringBuilder) o3).append(table);
                    table = ((api.android.content.ContentValues) arg3).keySet();
                    table = ((api.java.util.Set) table).iterator();
                    conflictAlgorithm = 0;
                    oA2 = null;
                case 5:
                    i4 = ((api.java.util.Iterator) table).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) table).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (conflictAlgorithm <= 0) { block = 8; continue; }
                case 7:
                    o5 = ",";
                    block = 9; continue;
                case 8:
                    o5 = "";
                case 9:
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i5 = conflictAlgorithm + 1;
                    o4 = ((api.android.content.ContentValues) arg3).get(o4);
                    ((Object[]) o2)[conflictAlgorithm] = o4;
                    oA2 = "=?";
                    ((api.java.lang.StringBuilder) o3).append(oA2);
                    conflictAlgorithm = i5;
                    block = 5; continue;
                case 10:
                    if (whereArgs == null) { block = 14; continue; }
                case 11:
                    iA1 = i0;
                case 12:
                    if (iA1 >= i1) { block = 14; continue; }
                case 13:
                    conflictAlgorithm = iA1 - i0;
                    oA2 = ((Object[]) whereArgs)[conflictAlgorithm];
                    ((Object[]) o2)[iA1] = oA2;
                    iA1 = iA1 + 1;
                    block = 12; continue;
                case 14:
                    iA1 = api.android.text.TextUtils.isEmpty(whereClause);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    table = " WHERE ";
                    ((api.java.lang.StringBuilder) o3).append(table);
                    ((api.java.lang.StringBuilder) o3).append(whereClause);
                case 16:
                    table = ((api.java.lang.StringBuilder) o3).$toString();
                    oA2 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(table, oA2);
                    table = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).compileStatement(table);
                    oA2 = api.androidx.sqlite.db.SimpleSQLiteQuery.Companion;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) oA2).bind(table, o2);
                    iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) table).executeUpdateDelete();
                    return iA1;
                case 17:
                    table = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Empty values";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) table).$init(oA2);
                    throw (Throwable) table;
            }
        }
    }

    /** yieldIfContendedSafely()Z */
    public static int yieldIfContendedSafely(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i0 = ((api.android.database.sqlite.SQLiteDatabase) o0).yieldIfContendedSafely();
        return i0;
    }

    /** yieldIfContendedSafely(J)Z */
    public static int yieldIfContendedSafely2(Object self, long sleepAfterYieldDelayMillis) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        iA1 = ((api.android.database.sqlite.SQLiteDatabase) o0).yieldIfContendedSafely(sleepAfterYieldDelayMillis);
        return iA1;
    }
}
