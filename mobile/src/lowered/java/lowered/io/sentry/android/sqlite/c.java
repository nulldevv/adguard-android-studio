package lowered.io.sentry.android.sqlite;

/** io.sentry.android.sqlite.c */
public final class c {
    /** Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public Object e;
    /** Lio/sentry/android/sqlite/a; */
    public Object i;

    /** <init>(Landroidx/sqlite/db/SupportSQLiteDatabase;Lio/sentry/android/sqlite/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "sqLiteSpanManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.c) self).e = arg1;
        ((api.io.sentry.android.sqlite.c) self).i = arg2;
        return;
    }

    /** f(Lio/sentry/android/sqlite/c;)Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.c) arg1).e;
        return arg1;
    }

    /** beginTransaction()V */
    public static void beginTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransaction();
        return;
    }

    /** beginTransactionNonExclusive()V */
    public static void beginTransactionNonExclusive(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionNonExclusive();
        return;
    }

    /** beginTransactionWithListener(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListener(arg1);
        return;
    }

    /** beginTransactionWithListenerNonExclusive(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListenerNonExclusive(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListenerNonExclusive(arg1);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.java.io.Closeable) o0).close();
        return;
    }

    /** compileStatement(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object compileStatement(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.io.sentry.android.sqlite.e.$allocate();
        o1 = ((api.io.sentry.android.sqlite.c) self).e;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).compileStatement(arg1);
        o2 = ((api.io.sentry.android.sqlite.c) self).i;
        ((api.io.sentry.android.sqlite.e) o0).$init(o1, o2, arg1);
        return o0;
    }

    /** delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int delete(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).delete(arg1, arg2, arg3);
        return iA1;
    }

    /** disableWriteAheadLogging()V */
    public static void disableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).disableWriteAheadLogging();
        return;
    }

    /** enableWriteAheadLogging()Z */
    public static int enableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).enableWriteAheadLogging();
        return i0;
    }

    /** endTransaction()V */
    public static void endTransaction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).endTransaction();
        return;
    }

    /** execPerConnectionSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execPerConnectionSQL(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = api.io.sentry.android.sqlite.c$a.$allocate();
        ((api.io.sentry.android.sqlite.c$a) o1).$init(self, arg1, arg2);
        ((api.io.sentry.android.sqlite.a) o0).a(arg1, o1);
        return;
    }

    /** execSQL(Ljava/lang/String;)V */
    public static void execSQL(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = api.io.sentry.android.sqlite.c$b.$allocate();
        ((api.io.sentry.android.sqlite.c$b) o1).$init(self, arg1);
        ((api.io.sentry.android.sqlite.a) o0).a(arg1, o1);
        return;
    }

    /** execSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execSQL$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = api.io.sentry.android.sqlite.c$c.$allocate();
        ((api.io.sentry.android.sqlite.c$c) o1).$init(self, arg1, arg2);
        ((api.io.sentry.android.sqlite.a) o0).a(arg1, o1);
        return;
    }

    /** getAttachedDbs()Ljava/util/List; */
    public static Object getAttachedDbs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getAttachedDbs();
        return o0;
    }

    /** getMaximumSize()J */
    public static long getMaximumSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getMaximumSize();
        return l0;
    }

    /** getPageSize()J */
    public static long getPageSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getPageSize();
        return l0;
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getPath();
        return o0;
    }

    /** getVersion()I */
    public static int getVersion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getVersion();
        return i0;
    }

    /** inTransaction()Z */
    public static int inTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).inTransaction();
        return i0;
    }

    /** insert(Ljava/lang/String;ILandroid/content/ContentValues;)J */
    public static long insert(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "table";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "values";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        lA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).insert(arg1, arg2, arg3);
        return lA1;
    }

    /** isDatabaseIntegrityOk()Z */
    public static int isDatabaseIntegrityOk(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isDatabaseIntegrityOk();
        return i0;
    }

    /** isDbLockedByCurrentThread()Z */
    public static int isDbLockedByCurrentThread(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isDbLockedByCurrentThread();
        return i0;
    }

    /** isExecPerConnectionSQLSupported()Z */
    public static int isExecPerConnectionSQLSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isExecPerConnectionSQLSupported();
        return i0;
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isOpen();
        return i0;
    }

    /** isReadOnly()Z */
    public static int isReadOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isReadOnly();
        return i0;
    }

    /** isWriteAheadLoggingEnabled()Z */
    public static int isWriteAheadLoggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isWriteAheadLoggingEnabled();
        return i0;
    }

    /** needUpgrade(I)Z */
    public static int needUpgrade(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).needUpgrade(arg1);
        return arg1;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).getSql();
        o2 = api.io.sentry.android.sqlite.c$f.$allocate();
        ((api.io.sentry.android.sqlite.c$f) o2).$init(self, arg1);
        arg1 = ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        return arg1;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).getSql();
        o2 = api.io.sentry.android.sqlite.c$g.$allocate();
        ((api.io.sentry.android.sqlite.c$g) o2).$init(self, arg1, arg2);
        arg1 = ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        return arg1;
    }

    /** query(Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = api.io.sentry.android.sqlite.c$d.$allocate();
        ((api.io.sentry.android.sqlite.c$d) o1).$init(self, arg1);
        arg1 = ((api.io.sentry.android.sqlite.a) o0).a(arg1, o1);
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        return arg1;
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).i;
        o1 = api.io.sentry.android.sqlite.c$e.$allocate();
        ((api.io.sentry.android.sqlite.c$e) o1).$init(self, arg1, arg2);
        arg1 = ((api.io.sentry.android.sqlite.a) o0).a(arg1, o1);
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        return arg1;
    }

    /** setForeignKeyConstraintsEnabled(Z)V */
    public static void setForeignKeyConstraintsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setForeignKeyConstraintsEnabled(arg1);
        return;
    }

    /** setLocale(Ljava/util/Locale;)V */
    public static void setLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "locale";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setLocale(arg1);
        return;
    }

    /** setMaxSqlCacheSize(I)V */
    public static void setMaxSqlCacheSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setMaxSqlCacheSize(arg1);
        return;
    }

    /** setMaximumSize(J)J */
    public static long setMaximumSize(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setMaximumSize(arg1);
        return arg1;
    }

    /** setPageSize(J)V */
    public static void setPageSize(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setPageSize(arg1);
        return;
    }

    /** setTransactionSuccessful()V */
    public static void setTransactionSuccessful(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setTransactionSuccessful();
        return;
    }

    /** setVersion(I)V */
    public static void setVersion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setVersion(arg1);
        return;
    }

    /** update(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int update(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "values";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o1 = ((api.io.sentry.android.sqlite.c) self).e;
        o2 = arg1;
        i3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).update(o2, i3, o4, o5, o6);
        return iA1;
    }

    /** yieldIfContendedSafely()Z */
    public static int yieldIfContendedSafely(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).yieldIfContendedSafely();
        return i0;
    }

    /** yieldIfContendedSafely(J)Z */
    public static int yieldIfContendedSafely$2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.android.sqlite.c) self).e;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).yieldIfContendedSafely(arg1);
        return iA1;
    }
}
