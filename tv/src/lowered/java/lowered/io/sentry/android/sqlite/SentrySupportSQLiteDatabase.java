package lowered.io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt (io.sentry.android.sqlite.c) */
public final class SentrySupportSQLiteDatabase {
    /** Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public Object delegate;
    /** Lio/sentry/android/sqlite/a; */
    public Object sqLiteSpanManager;

    /** <init>(Landroidx/sqlite/db/SupportSQLiteDatabase;Lio/sentry/android/sqlite/a;)V */
    public static void initialize(Object self, Object delegate, Object sqLiteSpanManager) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.f(delegate, o0);
        o0 = "sqLiteSpanManager";
        api.kotlin.jvm.internal.Intrinsics.f(sqLiteSpanManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate = delegate;
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager = sqLiteSpanManager;
        return;
    }

    /** f(Lio/sentry/android/sqlite/c;)Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) arg1).delegate;
        return arg1;
    }

    /** beginTransaction()V */
    public static void beginTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransaction();
        return;
    }

    /** beginTransactionNonExclusive()V */
    public static void beginTransactionNonExclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionNonExclusive();
        return;
    }

    /** beginTransactionWithListener(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListener(Object self, Object transactionListener) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.Intrinsics.f(transactionListener, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListener(transactionListener);
        return;
    }

    /** beginTransactionWithListenerNonExclusive(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListenerNonExclusive(Object self, Object transactionListener) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.Intrinsics.f(transactionListener, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListenerNonExclusive(transactionListener);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.java.io.Closeable) o0).close();
        return;
    }

    /** compileStatement(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object compileStatement(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = api.io.sentry.android.sqlite.SentrySupportSQLiteStatement.$allocate();
        o1 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).compileStatement(sql);
        o2 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteStatement) o0).$init(o1, o2, sql);
        return o0;
    }

    /** delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int delete(Object self, Object table, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).delete(table, whereClause, whereArgs);
        return iA1;
    }

    /** disableWriteAheadLogging()V */
    public static void disableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).disableWriteAheadLogging();
        return;
    }

    /** enableWriteAheadLogging()Z */
    public static int enableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).enableWriteAheadLogging();
        return i0;
    }

    /** endTransaction()V */
    public static void endTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).endTransaction();
        return;
    }

    /** execPerConnectionSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execPerConnectionSQL(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$a.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$a) o1).$init(self, sql, bindArgs);
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(sql, o1);
        return;
    }

    /** execSQL(Ljava/lang/String;)V */
    public static void execSQL(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$b.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$b) o1).$init(self, sql);
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(sql, o1);
        return;
    }

    /** execSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execSQL2(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.f(bindArgs, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$c.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$c) o1).$init(self, sql, bindArgs);
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(sql, o1);
        return;
    }

    /** getAttachedDbs()Ljava/util/List; */
    public static Object getAttachedDbs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getAttachedDbs();
        return o0;
    }

    /** getMaximumSize()J */
    public static long getMaximumSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getMaximumSize();
        return l0;
    }

    /** getPageSize()J */
    public static long getPageSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getPageSize();
        return l0;
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getPath();
        return o0;
    }

    /** getVersion()I */
    public static int getVersion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getVersion();
        return i0;
    }

    /** inTransaction()Z */
    public static int inTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).inTransaction();
        return i0;
    }

    /** insert(Ljava/lang/String;ILandroid/content/ContentValues;)J */
    public static long insert(Object self, Object table, int conflictAlgorithm, Object values) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        lA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).insert(table, conflictAlgorithm, values);
        return lA1;
    }

    /** isDatabaseIntegrityOk()Z */
    public static int isDatabaseIntegrityOk(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isDatabaseIntegrityOk();
        return i0;
    }

    /** isDbLockedByCurrentThread()Z */
    public static int isDbLockedByCurrentThread(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isDbLockedByCurrentThread();
        return i0;
    }

    /** isExecPerConnectionSQLSupported()Z */
    public static int isExecPerConnectionSQLSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isExecPerConnectionSQLSupported();
        return i0;
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isOpen();
        return i0;
    }

    /** isReadOnly()Z */
    public static int isReadOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isReadOnly();
        return i0;
    }

    /** isWriteAheadLoggingEnabled()Z */
    public static int isWriteAheadLoggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isWriteAheadLoggingEnabled();
        return i0;
    }

    /** needUpgrade(I)Z */
    public static int needUpgrade(Object self, int newVersion) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        newVersion = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).needUpgrade(newVersion);
        return newVersion;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteQuery) query).getSql();
        o2 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$f.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$f) o2).$init(self, query);
        query = ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(o1, o2);
        query = bridge.Runtime.cast(query, api.android.database.Cursor.class);
        return query;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query2(Object self, Object query, Object cancellationSignal) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteQuery) query).getSql();
        o2 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$g.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$g) o2).$init(self, query, cancellationSignal);
        query = ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(o1, o2);
        query = bridge.Runtime.cast(query, api.android.database.Cursor.class);
        return query;
    }

    /** query(Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query3(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$d.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$d) o1).$init(self, query);
        query = ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(query, o1);
        query = bridge.Runtime.cast(query, api.android.database.Cursor.class);
        return query;
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query4(Object self, Object query, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.f(bindArgs, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).sqLiteSpanManager;
        o1 = api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$e.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase$e) o1).$init(self, query, bindArgs);
        query = ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).a(query, o1);
        query = bridge.Runtime.cast(query, api.android.database.Cursor.class);
        return query;
    }

    /** setForeignKeyConstraintsEnabled(Z)V */
    public static void setForeignKeyConstraintsEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setForeignKeyConstraintsEnabled(enabled);
        return;
    }

    /** setLocale(Ljava/util/Locale;)V */
    public static void setLocale(Object self, Object locale) throws Throwable {
        Object o0 = null;
        o0 = "locale";
        api.kotlin.jvm.internal.Intrinsics.f(locale, o0);
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setLocale(locale);
        return;
    }

    /** setMaxSqlCacheSize(I)V */
    public static void setMaxSqlCacheSize(Object self, int cacheSize) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setMaxSqlCacheSize(cacheSize);
        return;
    }

    /** setMaximumSize(J)J */
    public static long setMaximumSize(Object self, long numBytes) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        numBytes = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setMaximumSize(numBytes);
        return numBytes;
    }

    /** setPageSize(J)V */
    public static void setPageSize(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setPageSize(arg1);
        return;
    }

    /** setTransactionSuccessful()V */
    public static void setTransactionSuccessful(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setTransactionSuccessful();
        return;
    }

    /** setVersion(I)V */
    public static void setVersion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setVersion(arg1);
        return;
    }

    /** update(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int update(Object self, Object table, int conflictAlgorithm, Object values, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        o1 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        o2 = table;
        i3 = conflictAlgorithm;
        o4 = values;
        o5 = whereClause;
        o6 = whereArgs;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).update(o2, i3, o4, o5, o6);
        return iA1;
    }

    /** yieldIfContendedSafely()Z */
    public static int yieldIfContendedSafely(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).yieldIfContendedSafely();
        return i0;
    }

    /** yieldIfContendedSafely(J)Z */
    public static int yieldIfContendedSafely2(Object self, long sleepAfterYieldDelayMillis) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteDatabase) self).delegate;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).yieldIfContendedSafely(sleepAfterYieldDelayMillis);
        return iA1;
    }
}
