package lowered.androidx.room;

/** androidx.room.QueryInterceptorStatement */
public final class QueryInterceptorStatement {
    /** Ljava/util/List; */
    public Object bindArgsCache;
    /** Landroidx/sqlite/db/SupportSQLiteStatement; */
    public Object delegate;
    /** Landroidx/room/RoomDatabase$QueryCallback; */
    public Object queryCallback;
    /** Ljava/util/concurrent/Executor; */
    public Object queryCallbackExecutor;
    public String sqlStatement;

    /** <init>(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sqlStatement";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "queryCallbackExecutor";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "queryCallback";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.QueryInterceptorStatement) self).delegate = arg1;
        ((api.androidx.room.QueryInterceptorStatement) self).sqlStatement = arg2;
        ((api.androidx.room.QueryInterceptorStatement) self).queryCallbackExecutor = arg3;
        ((api.androidx.room.QueryInterceptorStatement) self).queryCallback = arg4;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache = arg1;
        return;
    }

    /** execute$lambda$0(Landroidx/room/QueryInterceptorStatement;)V */
    public static void execute$lambda$0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) arg1).queryCallback;
        o1 = ((api.androidx.room.QueryInterceptorStatement) arg1).sqlStatement;
        arg1 = ((api.androidx.room.QueryInterceptorStatement) arg1).bindArgsCache;
        ((api.androidx.room.RoomDatabase$QueryCallback) o0).onQuery(o1, arg1);
        return;
    }

    /** executeInsert$lambda$2(Landroidx/room/QueryInterceptorStatement;)V */
    public static void executeInsert$lambda$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) arg1).queryCallback;
        o1 = ((api.androidx.room.QueryInterceptorStatement) arg1).sqlStatement;
        arg1 = ((api.androidx.room.QueryInterceptorStatement) arg1).bindArgsCache;
        ((api.androidx.room.RoomDatabase$QueryCallback) o0).onQuery(o1, arg1);
        return;
    }

    /** executeUpdateDelete$lambda$1(Landroidx/room/QueryInterceptorStatement;)V */
    public static void executeUpdateDelete$lambda$1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) arg1).queryCallback;
        o1 = ((api.androidx.room.QueryInterceptorStatement) arg1).sqlStatement;
        arg1 = ((api.androidx.room.QueryInterceptorStatement) arg1).bindArgsCache;
        ((api.androidx.room.RoomDatabase$QueryCallback) o0).onQuery(o1, arg1);
        return;
    }

    /** f(Landroidx/room/QueryInterceptorStatement;)V */
    public static void f(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorStatement.simpleQueryForString$lambda$4(arg1);
        return;
    }

    /** i(Landroidx/room/QueryInterceptorStatement;)V */
    public static void i(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorStatement.simpleQueryForLong$lambda$3(arg1);
        return;
    }

    /** m(Landroidx/room/QueryInterceptorStatement;)V */
    public static void m(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorStatement.execute$lambda$0(arg1);
        return;
    }

    /** o(Landroidx/room/QueryInterceptorStatement;)V */
    public static void o(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorStatement.executeInsert$lambda$2(arg1);
        return;
    }

    /** saveArgsToCache(ILjava/lang/Object;)V */
    public static void saveArgsToCache(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + -1;
                    o0 = ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 < i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = arg1 - i0;
                    i0 = i0 + 1;
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache;
                    i3 = 0;
                    o3 = null;
                    ((api.java.util.List) o2).add(o3);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache;
                    ((api.java.util.List) o0).set(arg1, arg2);
                    return;
            }
        }
    }

    /** simpleQueryForLong$lambda$3(Landroidx/room/QueryInterceptorStatement;)V */
    public static void simpleQueryForLong$lambda$3(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) arg1).queryCallback;
        o1 = ((api.androidx.room.QueryInterceptorStatement) arg1).sqlStatement;
        arg1 = ((api.androidx.room.QueryInterceptorStatement) arg1).bindArgsCache;
        ((api.androidx.room.RoomDatabase$QueryCallback) o0).onQuery(o1, arg1);
        return;
    }

    /** simpleQueryForString$lambda$4(Landroidx/room/QueryInterceptorStatement;)V */
    public static void simpleQueryForString$lambda$4(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) arg1).queryCallback;
        o1 = ((api.androidx.room.QueryInterceptorStatement) arg1).sqlStatement;
        arg1 = ((api.androidx.room.QueryInterceptorStatement) arg1).bindArgsCache;
        ((api.androidx.room.RoomDatabase$QueryCallback) o0).onQuery(o1, arg1);
        return;
    }

    /** u(Landroidx/room/QueryInterceptorStatement;)V */
    public static void u(Object arg1) throws Throwable {
        api.androidx.room.QueryInterceptorStatement.executeUpdateDelete$lambda$1(arg1);
        return;
    }

    /** bindBlob(I[B)V */
    public static void bindBlob(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.room.QueryInterceptorStatement) self).saveArgsToCache(arg1, arg2);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindBlob(arg1, arg2);
        return;
    }

    /** bindDouble(ID)V */
    public static void bindDouble(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits2));
        ((api.androidx.room.QueryInterceptorStatement) self).saveArgsToCache(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindDouble(arg1, Double.longBitsToDouble(bits2));
        return;
    }

    /** bindLong(IJ)V */
    public static void bindLong(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Long.valueOf(arg2);
        ((api.androidx.room.QueryInterceptorStatement) self).saveArgsToCache(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindLong(arg1, arg2);
        return;
    }

    /** bindNull(I)V */
    public static void bindNull(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o1);
        o1 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
        api.kotlin.jvm.internal.p.d(o0, o1);
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        ((api.androidx.room.QueryInterceptorStatement) self).saveArgsToCache(arg1, o0);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindNull(arg1);
        return;
    }

    /** bindString(ILjava/lang/String;)V */
    public static void bindString(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.room.QueryInterceptorStatement) self).saveArgsToCache(arg1, arg2);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindString(arg1, arg2);
        return;
    }

    /** clearBindings()V */
    public static void clearBindings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).bindArgsCache;
        ((api.java.util.List) o0).clear();
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).clearBindings();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.java.io.Closeable) o0).close();
        return;
    }

    /** execute()V */
    public static void execute(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).queryCallbackExecutor;
        o1 = api.androidx.room.v.$allocate();
        ((api.androidx.room.v) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).execute();
        return;
    }

    /** executeInsert()J */
    public static long executeInsert(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).queryCallbackExecutor;
        o1 = api.androidx.room.t.$allocate();
        ((api.androidx.room.t) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
        return l0;
    }

    /** executeUpdateDelete()I */
    public static int executeUpdateDelete(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).queryCallbackExecutor;
        o1 = api.androidx.room.w.$allocate();
        ((api.androidx.room.w) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        i0 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeUpdateDelete();
        return i0;
    }

    /** simpleQueryForLong()J */
    public static long simpleQueryForLong(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).queryCallbackExecutor;
        o1 = api.androidx.room.s.$allocate();
        ((api.androidx.room.s) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        l0 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).simpleQueryForLong();
        return l0;
    }

    /** simpleQueryForString()Ljava/lang/String; */
    public static Object simpleQueryForString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).queryCallbackExecutor;
        o1 = api.androidx.room.u.$allocate();
        ((api.androidx.room.u) o1).$init(self);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        o0 = ((api.androidx.room.QueryInterceptorStatement) self).delegate;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).simpleQueryForString();
        return o0;
    }
}
