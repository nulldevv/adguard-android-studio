package lowered.io.sentry.android.sqlite;

/** SentrySupportSQLiteOpenHelper.kt (io.sentry.android.sqlite.d) */
public final class SentrySupportSQLiteOpenHelper {
    /** Lio/sentry/android/sqlite/d$a; */
    public static Object l;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public Object delegate;
    /** Lio/sentry/android/sqlite/a; */
    public Object sqLiteSpanManager;
    /** Lm6/g; */
    public Object sentryWritableDatabase;
    /** Lm6/g; */
    public Object sentryReadableDatabase;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$a) o0).$init(o1);
        api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper.l = o0;
        return;
    }

    /** <init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)V */
    public static void initialize(Object self, Object delegate) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).delegate = delegate;
        o0 = api.io.sentry.android.sqlite.SQLiteSpanManager.$allocate();
        delegate = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) delegate).getDatabaseName();
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) o0).$init(o2, delegate, i1, o2);
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).sqLiteSpanManager = o0;
        delegate = api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$c.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$c) delegate).$init(self);
        delegate = api.m6.h.a(delegate);
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).sentryWritableDatabase = delegate;
        delegate = api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$b.$allocate();
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$b) delegate).$init(self);
        delegate = api.m6.h.a(delegate);
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).sentryReadableDatabase = delegate;
        return;
    }

    /** <init>(Landroidx/sqlite/db/SupportSQLiteOpenHelper;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).$init(arg1);
        return;
    }

    /** f(Lio/sentry/android/sqlite/d;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) arg1).delegate;
        return arg1;
    }

    /** i(Lio/sentry/android/sqlite/d;)Lio/sentry/android/sqlite/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) arg1).sqLiteSpanManager;
        return arg1;
    }

    /** m(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper.l;
        arg1 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$a) o0).a(arg1);
        return arg1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).close();
        return;
    }

    /** getDatabaseName()Ljava/lang/String; */
    public static Object getDatabaseName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).delegate;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getDatabaseName();
        return o0;
    }

    /** getReadableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getReadableDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).getSentryReadableDatabase();
        return o0;
    }

    /** getWritableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getWritableDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).getSentryWritableDatabase();
        return o0;
    }

    /** o()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getSentryReadableDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).sentryReadableDatabase;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        return o0;
    }

    /** setWriteAheadLoggingEnabled(Z)V */
    public static void setWriteAheadLoggingEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).delegate;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).setWriteAheadLoggingEnabled(enabled);
        return;
    }

    /** u()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getSentryWritableDatabase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) self).sentryWritableDatabase;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        return o0;
    }
}
