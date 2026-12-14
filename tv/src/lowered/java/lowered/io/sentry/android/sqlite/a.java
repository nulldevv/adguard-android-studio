package lowered.io.sentry.android.sqlite;

/** io.sentry.android.sqlite.a */
public final class a {
    /** Lio/sentry/O; */
    public Object a;
    public String b;
    /** Lio/sentry/w2; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.io.sentry.android.sqlite.a) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Lio/sentry/O;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "hub";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.sqlite.a) self).a = arg1;
        ((api.io.sentry.android.sqlite.a) self).b = arg2;
        arg2 = api.io.sentry.w2.$allocate();
        arg1 = ((api.io.sentry.O) arg1).v();
        ((api.io.sentry.w2) arg2).$init(arg1);
        ((api.io.sentry.android.sqlite.a) self).c = arg2;
        arg1 = api.io.sentry.f2.c();
        arg2 = "SQLite";
        ((api.io.sentry.f2) arg1).a(arg2);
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
                    arg1 = api.io.sentry.K.a();
                    arg4 = "getInstance()";
                    api.kotlin.jvm.internal.p.e(arg1, arg4);
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    ((api.io.sentry.android.sqlite.a) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;LB6/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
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
                    api.kotlin.jvm.internal.p.f(arg1, o8);
                    o8 = "operation";
                    api.kotlin.jvm.internal.p.f(arg2, o8);
                    o8 = ((api.io.sentry.android.sqlite.a) self).a;
                    o8 = ((api.io.sentry.O) o8).v();
                    o8 = ((api.io.sentry.q2) o8).getDateProvider();
                    o8 = ((api.io.sentry.A1) o8).now();
                    i9 = 0;
                    o9 = null;
                case 1:
                    try {
                        arg2 = ((api.B6.a) arg2).invoke();
                        i10 = (arg2 instanceof api.android.database.CrossProcessCursor ? 1 : 0);
                        if (i10 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o10 = api.io.sentry.android.sqlite.b.$allocate();
                        arg2 = bridge.Runtime.cast(arg2, api.android.database.CrossProcessCursor.class);
                        ((api.io.sentry.android.sqlite.b) o10).$init(arg2, self, arg1);
                        return o10;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        o10 = o9;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o10 = ((api.io.sentry.android.sqlite.a) self).a;
                        o10 = ((api.io.sentry.O) o10).i();
                        if (o10 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o11 = api.io.sentry.e0.SENTRY;
                        o10 = ((api.io.sentry.a0) o10).i(o6, arg1, o8, o11);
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
                        o11 = ((api.io.sentry.a0) o10).q();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg2 = caughtError;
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
                        ((api.io.sentry.L2) o11).m(o5);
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
                        o11 = api.io.sentry.P2.OK;
                        ((api.io.sentry.a0) o10).a(o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    if (o10 == null) { block = 25; continue; }
                case 19:
                    arg1 = ((api.io.sentry.android.sqlite.a) self).a;
                    arg1 = ((api.io.sentry.O) arg1).v();
                    arg1 = ((api.io.sentry.q2) arg1).getMainThreadChecker();
                    iA1 = ((api.io.sentry.util.thread.a) arg1).a();
                    o5 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.io.sentry.a0) o10).c(o4, o5);
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.io.sentry.android.sqlite.a) self).c;
                    arg1 = ((api.io.sentry.w2) arg1).c();
                    ((api.io.sentry.a0) o10).c(o3, arg1);
                case 21:
                    arg1 = ((api.io.sentry.android.sqlite.a) self).b;
                    if (arg1 == null) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.a0) o10).c(o7, o2);
                    arg1 = ((api.io.sentry.android.sqlite.a) self).b;
                    ((api.io.sentry.a0) o10).c(o1, arg1);
                    block = 24; continue;
                case 23:
                    ((api.io.sentry.a0) o10).c(o7, o0);
                case 24:
                    ((api.io.sentry.a0) o10).j();
                case 25:
                    return arg2;
                case 26:
                    try {
                        o11 = ((api.io.sentry.android.sqlite.a) self).a;
                        o11 = ((api.io.sentry.O) o11).i();
                        if (o11 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    try {
                        o12 = api.io.sentry.e0.SENTRY;
                        arg1 = ((api.io.sentry.a0) o11).i(o6, arg1, o8, o12);
                        o10 = arg1;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        arg1 = caughtError;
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
                        o9 = ((api.io.sentry.a0) o10).q();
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
                        ((api.io.sentry.L2) o9).m(o5);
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
                        arg1 = api.io.sentry.P2.INTERNAL_ERROR;
                        ((api.io.sentry.a0) o10).a(arg1);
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
                        ((api.io.sentry.a0) o10).g(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 41:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 42:
                    if (o10 == null) { block = 49; continue; }
                case 43:
                    arg2 = ((api.io.sentry.android.sqlite.a) self).a;
                    arg2 = ((api.io.sentry.O) arg2).v();
                    arg2 = ((api.io.sentry.q2) arg2).getMainThreadChecker();
                    iA2 = ((api.io.sentry.util.thread.a) arg2).a();
                    o5 = api.java.lang.Boolean.valueOf(iA2);
                    ((api.io.sentry.a0) o10).c(o4, o5);
                    if (iA2 == 0) { block = 45; continue; }
                case 44:
                    arg2 = ((api.io.sentry.android.sqlite.a) self).c;
                    arg2 = ((api.io.sentry.w2) arg2).c();
                    ((api.io.sentry.a0) o10).c(o3, arg2);
                case 45:
                    arg2 = ((api.io.sentry.android.sqlite.a) self).b;
                    if (arg2 == null) { block = 47; continue; }
                case 46:
                    ((api.io.sentry.a0) o10).c(o7, o2);
                    arg2 = ((api.io.sentry.android.sqlite.a) self).b;
                    ((api.io.sentry.a0) o10).c(o1, arg2);
                    block = 48; continue;
                case 47:
                    ((api.io.sentry.a0) o10).c(o7, o0);
                case 48:
                    ((api.io.sentry.a0) o10).j();
                case 49:
                    throw (Throwable) arg1;
            }
        }
    }
}
