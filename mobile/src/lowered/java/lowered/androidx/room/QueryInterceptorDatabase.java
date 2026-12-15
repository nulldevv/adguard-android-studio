package lowered.androidx.room;

/** QueryInterceptorDatabase.kt (androidx.room.QueryInterceptorDatabase) */
public final class QueryInterceptorDatabase {
    /** Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public Object delegate;
    /** Landroidx/room/RoomDatabase$QueryCallback; */
    public Object queryCallback;
    /** Ljava/util/concurrent/Executor; */
    public Object queryCallbackExecutor;

    /** <init>(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V */
    public static void initialize(Object self, Object delegate, Object queryCallbackExecutor, Object queryCallback) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        o0 = "queryCallbackExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(queryCallbackExecutor, o0);
        o0 = "queryCallback";
        api.kotlin.jvm.internal.Intrinsics.g(queryCallback, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.QueryInterceptorDatabase) self).delegate = delegate;
        ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor = queryCallbackExecutor;
        ((api.androidx.room.QueryInterceptorDatabase) self).queryCallback = queryCallback;
        return;
    }

    /** D(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void D(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.beginTransactionNonExclusive$lambda$1(arg1);
        return;
    }

    /** K(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.query$lambda$7(arg1, arg2, arg3);
        return;
    }

    /** N(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void N(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.beginTransactionWithListener$lambda$2(arg1);
        return;
    }

    /** R(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.query$lambda$6(arg1, arg2);
        return;
    }

    /** X(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void X(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive$lambda$3(arg1);
        return;
    }

    /** beginTransaction$lambda$0(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void beginTransaction$lambda$0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = "BEGIN EXCLUSIVE TRANSACTION";
        o1 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(o0, o1);
        return;
    }

    /** beginTransactionNonExclusive$lambda$1(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void beginTransactionNonExclusive$lambda$1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = "BEGIN DEFERRED TRANSACTION";
        o1 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(o0, o1);
        return;
    }

    /** beginTransactionWithListener$lambda$2(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void beginTransactionWithListener$lambda$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = "BEGIN EXCLUSIVE TRANSACTION";
        o1 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(o0, o1);
        return;
    }

    /** beginTransactionWithListenerNonExclusive$lambda$3(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void beginTransactionWithListenerNonExclusive$lambda$3(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = "BEGIN DEFERRED TRANSACTION";
        o1 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(o0, o1);
        return;
    }

    /** endTransaction$lambda$4(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void endTransaction$lambda$4(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = "END TRANSACTION";
        o1 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(o0, o1);
        return;
    }

    /** execSQL$lambda$10(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;)V */
    public static void execSQL$lambda$10(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$sql";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(arg2, o0);
        return;
    }

    /** execSQL$lambda$11(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;Ljava/util/List;)V */
    public static void execSQL$lambda$11(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$sql";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$inputArguments";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(arg2, arg3);
        return;
    }

    /** f(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;Ljava/util/List;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.execSQL$lambda$11(arg1, arg2, arg3);
        return;
    }

    /** f0(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;)V */
    public static void f0(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.query$lambda$8(arg1, arg2, arg3);
        return;
    }

    /** i(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.execSQL$lambda$10(arg1, arg2);
        return;
    }

    /** l0(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;)V */
    public static void l0(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.query$lambda$9(arg1, arg2, arg3);
        return;
    }

    /** n(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void n(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.endTransaction$lambda$4(arg1);
        return;
    }

    /** p(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void p(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.setTransactionSuccessful$lambda$5(arg1);
        return;
    }

    /** query$lambda$6(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;)V */
    public static void query$lambda$6(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$query";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(arg2, o0);
        return;
    }

    /** query$lambda$7(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void query$lambda$7(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$query";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$bindArgs";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        arg3 = api.f7.i.y0(arg3);
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(arg2, arg3);
        return;
    }

    /** query$lambda$8(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;)V */
    public static void query$lambda$8(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$query";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$queryInterceptorProgram";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        arg2 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg2).getSql();
        arg3 = ((api.androidx.room.QueryInterceptorProgram) arg3).getBindArgsCache();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(arg2, arg3);
        return;
    }

    /** query$lambda$9(Landroidx/room/QueryInterceptorDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Landroidx/room/QueryInterceptorProgram;)V */
    public static void query$lambda$9(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$query";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$queryInterceptorProgram";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        arg2 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg2).getSql();
        arg3 = ((api.androidx.room.QueryInterceptorProgram) arg3).getBindArgsCache();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(arg2, arg3);
        return;
    }

    /** setTransactionSuccessful$lambda$5(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void setTransactionSuccessful$lambda$5(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.androidx.room.QueryInterceptorDatabase) arg1).queryCallback;
        o0 = "TRANSACTION SUCCESSFUL";
        o1 = api.f7.q.m();
        ((api.androidx.room.RoomDatabase$QueryCallback) arg1).onQuery(o0, o1);
        return;
    }

    /** v(Landroidx/room/QueryInterceptorDatabase;)V */
    public static void v(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorDatabase.beginTransaction$lambda$0(arg1);
        return;
    }

    /** beginTransaction()V */
    public static void beginTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.l.$allocate();
        ((api.androidx.room.l) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransaction();
        return;
    }

    /** beginTransactionNonExclusive()V */
    public static void beginTransactionNonExclusive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.n.$allocate();
        ((api.androidx.room.n) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionNonExclusive();
        return;
    }

    /** beginTransactionWithListener(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListener(Object self, Object transactionListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.Intrinsics.g(transactionListener, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.q.$allocate();
        ((api.androidx.room.q) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListener(transactionListener);
        return;
    }

    /** beginTransactionWithListenerNonExclusive(Landroid/database/sqlite/SQLiteTransactionListener;)V */
    public static void beginTransactionWithListenerNonExclusive(Object self, Object transactionListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "transactionListener";
        api.kotlin.jvm.internal.Intrinsics.g(transactionListener, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.h.$allocate();
        ((api.androidx.room.h) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).beginTransactionWithListenerNonExclusive(transactionListener);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.java.io.Closeable) o0).close();
        return;
    }

    /** compileStatement(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object compileStatement(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = api.androidx.room.QueryInterceptorStatement.$allocate();
        o1 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o1).compileStatement(sql);
        o2 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o3 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallback;
        ((api.androidx.room.QueryInterceptorStatement) o0).$init(o1, sql, o2, o3);
        return o0;
    }

    /** delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int delete(Object self, Object table, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.g(table, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).delete(table, whereClause, whereArgs);
        return iA1;
    }

    /** disableWriteAheadLogging()V */
    public static void disableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).disableWriteAheadLogging();
        return;
    }

    /** enableWriteAheadLogging()Z */
    public static int enableWriteAheadLogging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).enableWriteAheadLogging();
        return i0;
    }

    /** endTransaction()V */
    public static void endTransaction(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.g.$allocate();
        ((api.androidx.room.g) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).endTransaction();
        return;
    }

    /** execPerConnectionSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execPerConnectionSQL(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).execPerConnectionSQL(sql, bindArgs);
        return;
    }

    /** execSQL(Ljava/lang/String;)V */
    public static void execSQL(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.k.$allocate();
        ((api.androidx.room.k) o1).$init(self, sql);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).execSQL(sql);
        return;
    }

    /** execSQL(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void execSQL2(Object self, Object sql, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.g(bindArgs, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        bindArgs = api.f7.q.e(bindArgs);
        ((api.java.util.List) o0).addAll(bindArgs);
        bindArgs = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.o.$allocate();
        ((api.androidx.room.o) o1).$init(self, sql, o0);
        ((api.java.util.concurrent.Executor) bindArgs).execute(o1);
        bindArgs = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i1 = 1;
        o1 = new api.java.util.List[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) bindArgs).execSQL(sql, o1);
        return;
    }

    /** getAttachedDbs()Ljava/util/List; */
    public static Object getAttachedDbs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getAttachedDbs();
        return o0;
    }

    /** getMaximumSize()J */
    public static long getMaximumSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getMaximumSize();
        return l0;
    }

    /** getPageSize()J */
    public static long getPageSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getPageSize();
        return l0;
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getPath();
        return o0;
    }

    /** getVersion()I */
    public static int getVersion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).getVersion();
        return i0;
    }

    /** inTransaction()Z */
    public static int inTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).inTransaction();
        return i0;
    }

    /** insert(Ljava/lang/String;ILandroid/content/ContentValues;)J */
    public static long insert(Object self, Object table, int conflictAlgorithm, Object values) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.g(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.g(values, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        lA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).insert(table, conflictAlgorithm, values);
        return lA1;
    }

    /** isDatabaseIntegrityOk()Z */
    public static int isDatabaseIntegrityOk(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isDatabaseIntegrityOk();
        return i0;
    }

    /** isDbLockedByCurrentThread()Z */
    public static int isDbLockedByCurrentThread(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isDbLockedByCurrentThread();
        return i0;
    }

    /** isExecPerConnectionSQLSupported()Z */
    public static int isExecPerConnectionSQLSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isExecPerConnectionSQLSupported();
        return i0;
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isOpen();
        return i0;
    }

    /** isReadOnly()Z */
    public static int isReadOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isReadOnly();
        return i0;
    }

    /** isWriteAheadLoggingEnabled()Z */
    public static int isWriteAheadLoggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).isWriteAheadLoggingEnabled();
        return i0;
    }

    /** needUpgrade(I)Z */
    public static int needUpgrade(Object self, int newVersion) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        newVersion = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).needUpgrade(newVersion);
        return newVersion;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor; */
    public static Object query(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = api.androidx.room.QueryInterceptorProgram.$allocate();
        ((api.androidx.room.QueryInterceptorProgram) o0).$init();
        ((api.androidx.sqlite.db.SupportSQLiteQuery) query).bindTo(o0);
        o1 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o2 = api.androidx.room.p.$allocate();
        ((api.androidx.room.p) o2).$init(self, query, o0);
        ((api.java.util.concurrent.Executor) o1).execute(o2);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query(query);
        return query;
    }

    /** query(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query2(Object self, Object query, Object cancellationSignal) throws Throwable {
        Object o0 = null, o1 = null;
        cancellationSignal = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, cancellationSignal);
        cancellationSignal = api.androidx.room.QueryInterceptorProgram.$allocate();
        ((api.androidx.room.QueryInterceptorProgram) cancellationSignal).$init();
        ((api.androidx.sqlite.db.SupportSQLiteQuery) query).bindTo(cancellationSignal);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.r.$allocate();
        ((api.androidx.room.r) o1).$init(self, query, cancellationSignal);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        cancellationSignal = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) cancellationSignal).query(query);
        return query;
    }

    /** query(Ljava/lang/String;)Landroid/database/Cursor; */
    public static Object query3(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.i.$allocate();
        ((api.androidx.room.i) o1).$init(self, query);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query$2(query);
        return query;
    }

    /** query(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor; */
    public static Object query4(Object self, Object query, Object bindArgs) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = "bindArgs";
        api.kotlin.jvm.internal.Intrinsics.g(bindArgs, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.j.$allocate();
        ((api.androidx.room.j) o1).$init(self, query, bindArgs);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        query = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).query$2(query, bindArgs);
        return query;
    }

    /** setForeignKeyConstraintsEnabled(Z)V */
    public static void setForeignKeyConstraintsEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setForeignKeyConstraintsEnabled(enabled);
        return;
    }

    /** setLocale(Ljava/util/Locale;)V */
    public static void setLocale(Object self, Object locale) throws Throwable {
        Object o0 = null;
        o0 = "locale";
        api.kotlin.jvm.internal.Intrinsics.g(locale, o0);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setLocale(locale);
        return;
    }

    /** setMaxSqlCacheSize(I)V */
    public static void setMaxSqlCacheSize(Object self, int cacheSize) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setMaxSqlCacheSize(cacheSize);
        return;
    }

    /** setMaximumSize(J)J */
    public static long setMaximumSize(Object self, long numBytes) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        numBytes = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setMaximumSize(numBytes);
        return numBytes;
    }

    /** setPageSize(J)V */
    public static void setPageSize(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setPageSize(arg1);
        return;
    }

    /** setTransactionSuccessful()V */
    public static void setTransactionSuccessful(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).queryCallbackExecutor;
        o1 = api.androidx.room.m.$allocate();
        ((api.androidx.room.m) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setTransactionSuccessful();
        return;
    }

    /** setVersion(I)V */
    public static void setVersion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).setVersion(arg1);
        return;
    }

    /** update(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I */
    public static int update(Object self, Object table, int conflictAlgorithm, Object values, Object whereClause, Object whereArgs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, iA1 = 0;
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.g(table, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.g(values, o0);
        o1 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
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
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).yieldIfContendedSafely();
        return i0;
    }

    /** yieldIfContendedSafely(J)Z */
    public static int yieldIfContendedSafely2(Object self, long sleepAfterYieldDelayMillis) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.room.QueryInterceptorDatabase) self).delegate;
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o0).yieldIfContendedSafely(sleepAfterYieldDelayMillis);
        return iA1;
    }
}
