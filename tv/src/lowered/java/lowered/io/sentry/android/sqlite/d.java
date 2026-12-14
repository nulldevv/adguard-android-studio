package lowered.io.sentry.android.sqlite;

/** io.sentry.android.sqlite.d */
public final class d {
    /** Lio/sentry/android/sqlite/d$a; */
    public static Object l;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public Object e;
    /** Lio/sentry/android/sqlite/a; */
    public Object i;
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.sqlite.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.sqlite.d$a) o0).$init(o1);
        api.io.sentry.android.sqlite.d.l = o0;
        return;
    }

    /** <init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.d) self).e = arg1;
        o0 = api.io.sentry.android.sqlite.a.$allocate();
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) arg1).getDatabaseName();
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((api.io.sentry.android.sqlite.a) o0).$init(o2, arg1, i1, o2);
        ((api.io.sentry.android.sqlite.d) self).i = o0;
        arg1 = api.io.sentry.android.sqlite.d$c.$allocate();
        ((api.io.sentry.android.sqlite.d$c) arg1).$init(self);
        arg1 = api.m6.h.a(arg1);
        ((api.io.sentry.android.sqlite.d) self).j = arg1;
        arg1 = api.io.sentry.android.sqlite.d$b.$allocate();
        ((api.io.sentry.android.sqlite.d$b) arg1).$init(self);
        arg1 = api.m6.h.a(arg1);
        ((api.io.sentry.android.sqlite.d) self).k = arg1;
        return;
    }

    /** <init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.sqlite.d) self).$init(arg1);
        return;
    }

    /** f(Lio/sentry/android/sqlite/d;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.d) arg1).e;
        return arg1;
    }

    /** i(Lio/sentry/android/sqlite/d;)Lio/sentry/android/sqlite/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.d) arg1).i;
        return arg1;
    }

    /** m(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.sqlite.d.l;
        arg1 = ((api.io.sentry.android.sqlite.d$a) o0).a(arg1);
        return arg1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).close();
        return;
    }

    /** getDatabaseName()Ljava/lang/String; */
    public static Object getDatabaseName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).e;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getDatabaseName();
        return o0;
    }

    /** getReadableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getReadableDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).o();
        return o0;
    }

    /** getWritableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getWritableDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).u();
        return o0;
    }

    /** o()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        return o0;
    }

    /** setWriteAheadLoggingEnabled(Z)V */
    public static void setWriteAheadLoggingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).e;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).setWriteAheadLoggingEnabled(arg1);
        return;
    }

    /** u()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.d) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        return o0;
    }
}
