package lowered.io.sentry.android.sqlite;

/** SQLiteSpanManager.kt (io.sentry.android.sqlite.a) */
public final class SQLiteSpanManager {
    /** Lio/sentry/O; */
    public Object hub;
    public String databaseName;
    /** Lio/sentry/w2; */
    public Object stackTraceFactory;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Lio/sentry/O;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object hub, Object databaseName) throws Throwable {
        Object o0 = null;
        o0 = "hub";
        api.kotlin.jvm.internal.Intrinsics.f(hub, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).hub = hub;
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).databaseName = databaseName;
        databaseName = api.io.sentry.SentryStackTraceFactory.$allocate();
        hub = ((api.io.sentry.IHub) hub).v();
        ((api.io.sentry.SentryStackTraceFactory) databaseName).$init(hub);
        ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).stackTraceFactory = databaseName;
        hub = api.io.sentry.SentryIntegrationPackageStorage.c();
        databaseName = "SQLite";
        ((api.io.sentry.SentryIntegrationPackageStorage) hub).a(databaseName);
        return;
    }

    /** <init>(Lio/sentry/O;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.HubAdapter.a();
                    arg4 = "getInstance()";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg4);
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;LB6/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object sql, Object operation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "in-memory";
                    o1 = "db.name";
                    o2 = "sqlite";
                    o3 = "call_stack";
                    o4 = "blocked_main_thread";
                    o5 = "auto.db.sqlite";
                    o6 = "db.sql.query";
                    o7 = "db.system";
                    o8 = "sql";
                    api.kotlin.jvm.internal.Intrinsics.f(sql, o8);
                    o8 = "operation";
                    api.kotlin.jvm.internal.Intrinsics.f(operation, o8);
                    o8 = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).hub;
                    o8 = ((api.io.sentry.IHub) o8).v();
                    o8 = ((api.io.sentry.SentryOptions) o8).getDateProvider();
                    o8 = ((api.io.sentry.SentryDateProvider) o8).now();
                    i9 = 0;
                    o9 = null;
                case 1:
                    try {
                        operation = ((api.B6.Functions$a) operation).invoke();
                        i10 = (operation instanceof api.android.database.CrossProcessCursor ? 1 : 0);
                        if (i10 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o10 = api.io.sentry.android.sqlite.SentryCrossProcessCursor.$allocate();
                        operation = bridge.Runtime.cast(operation, api.android.database.CrossProcessCursor.class);
                        ((api.io.sentry.android.sqlite.SentryCrossProcessCursor) o10).$init(operation, self, sql);
                        return o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        operation = caughtError;
                        o10 = o9;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o10 = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).hub;
                        o10 = ((api.io.sentry.IHub) o10).i();
                        if (o10 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o11 = api.io.sentry.Instrumenter.SENTRY;
                        o10 = ((api.io.sentry.ISpan) o10).i(o6, sql, o8, o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o10 = o9;
                case 8:
                    if (o10 == null) { block = 11; continue; }
                case 9:
                    try {
                        o11 = ((api.io.sentry.ISpan) o10).q();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        operation = caughtError;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        o11 = o9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        if (o11 != null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        ((api.io.sentry.SpanContext) o11).m(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        if (o10 != null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        o11 = api.io.sentry.SpanStatus.OK;
                        ((api.io.sentry.ISpan) o10).a(o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    if (o10 == null) { block = 25; continue; }
                case 19:
                    sql = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).hub;
                    sql = ((api.io.sentry.IHub) sql).v();
                    sql = ((api.io.sentry.SentryOptions) sql).getMainThreadChecker();
                    iA1 = ((api.io.sentry.util.thread.IMainThreadChecker) sql).a();
                    o5 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.io.sentry.ISpan) o10).c(o4, o5);
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    sql = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).stackTraceFactory;
                    sql = ((api.io.sentry.SentryStackTraceFactory) sql).c();
                    ((api.io.sentry.ISpan) o10).c(o3, sql);
                case 21:
                    sql = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).databaseName;
                    if (sql == null) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.ISpan) o10).c(o7, o2);
                    sql = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).databaseName;
                    ((api.io.sentry.ISpan) o10).c(o1, sql);
                    block = 24; continue;
                case 23:
                    ((api.io.sentry.ISpan) o10).c(o7, o0);
                case 24:
                    ((api.io.sentry.ISpan) o10).j();
                case 25:
                    return operation;
                case 26:
                    try {
                        o11 = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).hub;
                        o11 = ((api.io.sentry.IHub) o11).i();
                        if (o11 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    try {
                        o12 = api.io.sentry.Instrumenter.SENTRY;
                        sql = ((api.io.sentry.ISpan) o11).i(o6, sql, o8, o12);
                        o10 = sql;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        sql = caughtError;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 29:
                    try {
                        o10 = o9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 30:
                    try {
                        if (o10 == null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 31:
                    try {
                        o9 = ((api.io.sentry.ISpan) o10).q();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 32:
                    try {
                        if (o9 != null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 33:
                    try {
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 34:
                    try {
                        ((api.io.sentry.SpanContext) o9).m(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 35:
                    try {
                        if (o10 != null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 36:
                    try {
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 37:
                    try {
                        sql = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.ISpan) o10).a(sql);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 38:
                    try {
                        if (o10 != null) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 39:
                    try {
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 40:
                    try {
                        ((api.io.sentry.ISpan) o10).g(operation);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 41:
                    try {
                        throw (Throwable) operation;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 42:
                    if (o10 == null) { block = 49; continue; }
                case 43:
                    operation = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).hub;
                    operation = ((api.io.sentry.IHub) operation).v();
                    operation = ((api.io.sentry.SentryOptions) operation).getMainThreadChecker();
                    iA2 = ((api.io.sentry.util.thread.IMainThreadChecker) operation).a();
                    o5 = api.java.lang.Boolean.valueOf(iA2);
                    ((api.io.sentry.ISpan) o10).c(o4, o5);
                    if (iA2 == 0) { block = 45; continue; }
                case 44:
                    operation = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).stackTraceFactory;
                    operation = ((api.io.sentry.SentryStackTraceFactory) operation).c();
                    ((api.io.sentry.ISpan) o10).c(o3, operation);
                case 45:
                    operation = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).databaseName;
                    if (operation == null) { block = 47; continue; }
                case 46:
                    ((api.io.sentry.ISpan) o10).c(o7, o2);
                    operation = ((api.io.sentry.android.sqlite.SQLiteSpanManager) self).databaseName;
                    ((api.io.sentry.ISpan) o10).c(o1, operation);
                    block = 48; continue;
                case 47:
                    ((api.io.sentry.ISpan) o10).c(o7, o0);
                case 48:
                    ((api.io.sentry.ISpan) o10).j();
                case 49:
                    throw (Throwable) sql;
            }
        }
    }
}
