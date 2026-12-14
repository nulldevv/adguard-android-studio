package lowered.androidx.sqlite.db.framework;

/** androidx.sqlite.db.framework.FrameworkSQLiteDatabase */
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
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate = arg1;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) arg1).getAttachedDbs();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).attachedDbs = arg1;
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
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.t7.p) arg1).invoke(arg2, arg3, arg4, arg5);
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        return arg1;
    }

    /** query$lambda$1(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor; */
    public static Object query$lambda$1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg2 = "$query";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = api.androidx.sqlite.db.framework.FrameworkSQLiteProgram.$allocate();
        api.kotlin.jvm.internal.p.d(arg5);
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
    public static void beginTransactionWithListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).beginTransactionWithListener(arg1);
        return;
    }

    /** beginTransactionWithListenerNonExclusive(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListenerNonExclusive(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).beginTransactionWithListenerNonExclusive(arg1);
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
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteStatement.$allocate();
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) o1).compileStatement(arg1);
        o1 = "delegate.compileStatement(sql)";
        api.kotlin.jvm.internal.p.f(arg1, o1);
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteStatement) o0).$init(arg1);
        return o0;
    }

    /** delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int delete(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "table";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DELETE FROM ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.lang.CharSequence) arg2).length();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = " WHERE ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                case 4:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).compileStatement(arg1);
                    arg2 = api.androidx.sqlite.db.SimpleSQLiteQuery.Companion;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) arg2).bind(arg1, arg3);
                    iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) arg1).executeUpdateDelete();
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
    public static void execPerConnectionSQL(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sql";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl.INSTANCE;
                    o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl) o0).execPerConnectionSQL(o1, arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** execSQL(Ljava/lang/String;)V */
    public static void execSQL(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(arg1);
        return;
    }

    /** execSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execSQL$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).execSQL(arg1, arg2);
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
    public static long insert(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long lA1 = 0L;
        o0 = "table";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "values";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        i1 = 0;
        o1 = null;
        lA1 = ((api.android.database.sqlite.SQLiteDatabase) o0).insertWithOnConflict(arg1, o1, arg3, arg2);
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
    public static int isDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "sqLiteDatabase";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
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
    public static int needUpgrade(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) o0).needUpgrade(arg1);
        return arg1;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1.$allocate();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1) o0).$init(arg1);
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        o2 = api.androidx.sqlite.db.framework.b.$allocate();
        ((api.androidx.sqlite.db.framework.b) o2).$init(o0);
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).getSql();
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.EMPTY_STRING_ARRAY;
        i3 = 0;
        o3 = null;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) o1).rawQueryWithFactory(o2, arg1, o0, o3);
        o0 = "delegate.rawQueryWithFac\u2026EMPTY_STRING_ARRAY, null)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        o2 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).getSql();
        o3 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.EMPTY_STRING_ARRAY;
        api.kotlin.jvm.internal.p.d(arg2);
        o6 = api.androidx.sqlite.db.framework.a.$allocate();
        ((api.androidx.sqlite.db.framework.a) o6).$init(arg1);
        i4 = 0;
        o4 = null;
        o5 = arg2;
        arg1 = api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.rawQueryWithFactory(o1, o2, o3, o4, o5, o6);
        return arg1;
    }

    /** query(Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) o0).$init(arg1);
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).query(o0);
        return arg1;
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) o0).$init(arg1, arg2);
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).query(o0);
        return arg1;
    }

    /** setForeignKeyConstraintsEnabled(Z)V */
    public static void setForeignKeyConstraintsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.setForeignKeyConstraintsEnabled(o0, arg1);
        return;
    }

    /** setLocale(Ljava/util/Locale;)V */
    public static void setLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "locale";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setLocale(arg1);
        return;
    }

    /** setMaxSqlCacheSize(I)V */
    public static void setMaxSqlCacheSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setMaxSqlCacheSize(arg1);
        return;
    }

    /** setMaximumSize(J)J */
    public static long setMaximumSize(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        ((api.android.database.sqlite.SQLiteDatabase) o0).setMaximumSize(arg1);
        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) oA1).getMaximumSize();
        return arg1;
    }

    /** setMaximumSize(J)V */
    public static void setMaximumSize$2(Object self, long arg1) throws Throwable {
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
    public static int update(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "table";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "values";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = ((api.android.content.ContentValues) arg3).size();
                    if (i0 == 0) { block = 17; continue; }
                case 1:
                    i0 = ((api.android.content.ContentValues) arg3).size();
                    if (arg5 != null) { block = 3; continue; }
                case 2:
                    i1 = i0;
                    block = 4; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg5);
                    i1 = i1 + i0;
                case 4:
                    o2 = new api.java.lang.Object[i1];
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "UPDATE ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase.CONFLICT_VALUES;
                    oA2 = ((Object[]) o4)[arg2];
                    ((api.java.lang.StringBuilder) o3).append(oA2);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = " SET ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.android.content.ContentValues) arg3).keySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    arg2 = 0;
                    oA2 = null;
                case 5:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (arg2 <= 0) { block = 8; continue; }
                case 7:
                    o5 = ",";
                    block = 9; continue;
                case 8:
                    o5 = "";
                case 9:
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i5 = arg2 + 1;
                    o4 = ((api.android.content.ContentValues) arg3).get(o4);
                    ((Object[]) o2)[arg2] = o4;
                    oA2 = "=?";
                    ((api.java.lang.StringBuilder) o3).append(oA2);
                    arg2 = i5;
                    block = 5; continue;
                case 10:
                    if (arg5 == null) { block = 14; continue; }
                case 11:
                    iA1 = i0;
                case 12:
                    if (iA1 >= i1) { block = 14; continue; }
                case 13:
                    arg2 = iA1 - i0;
                    oA2 = ((Object[]) arg5)[arg2];
                    ((Object[]) o2)[iA1] = oA2;
                    iA1 = iA1 + 1;
                    block = 12; continue;
                case 14:
                    iA1 = api.android.text.TextUtils.isEmpty(arg4);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    arg1 = " WHERE ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append(arg4);
                case 16:
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    oA2 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.p.f(arg1, oA2);
                    arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).compileStatement(arg1);
                    oA2 = api.androidx.sqlite.db.SimpleSQLiteQuery.Companion;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) oA2).bind(arg1, o2);
                    iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) arg1).executeUpdateDelete();
                    return iA1;
                case 17:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Empty values";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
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
    public static int yieldIfContendedSafely$2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteDatabase) self).delegate;
        iA1 = ((api.android.database.sqlite.SQLiteDatabase) o0).yieldIfContendedSafely(arg1);
        return iA1;
    }
}
