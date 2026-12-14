package lowered.io.sentry.android.sqlite;

/** io.sentry.android.sqlite.e */
public final class e {
    /** Landroidx/sqlite/db/SupportSQLiteStatement; */
    public Object e;
    /** Lio/sentry/android/sqlite/a; */
    public Object i;
    public String j;

    /** <init>(Landroidx/sqlite/db/SupportSQLiteStatement;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sqLiteSpanManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.e) self).e = arg1;
        ((api.io.sentry.android.sqlite.e) self).i = arg2;
        ((api.io.sentry.android.sqlite.e) self).j = arg3;
        return;
    }

    /** f(Lio/sentry/android/sqlite/e;)Landroidx/sqlite/db/SupportSQLiteStatement; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.e) arg1).e;
        return arg1;
    }

    /** bindBlob(I[B)V */
    public static void bindBlob(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindBlob(arg1, arg2);
        return;
    }

    /** bindDouble(ID)V */
    public static void bindDouble(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindDouble(arg1, Double.longBitsToDouble(bits2));
        return;
    }

    /** bindLong(IJ)V */
    public static void bindLong(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindLong(arg1, arg2);
        return;
    }

    /** bindNull(I)V */
    public static void bindNull(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindNull(arg1);
        return;
    }

    /** bindString(ILjava/lang/String;)V */
    public static void bindString(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).bindString(arg1, arg2);
        return;
    }

    /** clearBindings()V */
    public static void clearBindings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteProgram) o0).clearBindings();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).e;
        ((api.java.io.Closeable) o0).close();
        return;
    }

    /** execute()V */
    public static void execute(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).i;
        o1 = ((api.io.sentry.android.sqlite.e) self).j;
        o2 = api.io.sentry.android.sqlite.e$a.$allocate();
        ((api.io.sentry.android.sqlite.e$a) o2).$init(self);
        ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        return;
    }

    /** executeInsert()J */
    public static long executeInsert(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.sqlite.e) self).i;
        o1 = ((api.io.sentry.android.sqlite.e) self).j;
        o2 = api.io.sentry.android.sqlite.e$b.$allocate();
        ((api.io.sentry.android.sqlite.e$b) o2).$init(self);
        o0 = ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** executeUpdateDelete()I */
    public static int executeUpdateDelete(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.sqlite.e) self).i;
        o1 = ((api.io.sentry.android.sqlite.e) self).j;
        o2 = api.io.sentry.android.sqlite.e$c.$allocate();
        ((api.io.sentry.android.sqlite.e$c) o2).$init(self);
        o0 = ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        i0 = ((api.java.lang.Number) o0).intValue();
        return i0;
    }

    /** simpleQueryForLong()J */
    public static long simpleQueryForLong(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.sqlite.e) self).i;
        o1 = ((api.io.sentry.android.sqlite.e) self).j;
        o2 = api.io.sentry.android.sqlite.e$d.$allocate();
        ((api.io.sentry.android.sqlite.e$d) o2).$init(self);
        o0 = ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** simpleQueryForString()Ljava/lang/String; */
    public static Object simpleQueryForString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.io.sentry.android.sqlite.e) self).i;
        o1 = ((api.io.sentry.android.sqlite.e) self).j;
        o2 = api.io.sentry.android.sqlite.e$e.$allocate();
        ((api.io.sentry.android.sqlite.e$e) o2).$init(self);
        o0 = ((api.io.sentry.android.sqlite.a) o0).a(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }
}
