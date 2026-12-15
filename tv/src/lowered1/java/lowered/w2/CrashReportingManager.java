package lowered.w2;

/** CrashReportingManager.kt (w2.b) */
public final class CrashReportingManager {
    /** Lw2/b$b; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lw2/e; */
    public Object _sentryApi;
    /** Lw2/c; */
    public Object storage;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runSerially;
    /** Lw2/d; */
    public Object logPagesCollector;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w2.CrashReportingManager$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w2.CrashReportingManager$b) o0).$init(o1);
        api.w2.CrashReportingManager.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.w2.CrashReportingManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.w2.CrashReportingManager.f = o0;
        return;
    }

    /** <init>(Lw2/e;Lw2/c;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object _sentryApi, Object storage, Object runSerially) throws Throwable {
        int iA2 = 0, iA3 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.w2.CrashReportingManager) self)._sentryApi = _sentryApi;
        ((api.w2.CrashReportingManager) self).storage = storage;
        ((api.w2.CrashReportingManager) self).runSerially = runSerially;
        _sentryApi = api.w2.LogPagesCollector.$allocate();
        iA2 = 0;
        storage = null;
        iA3 = 1;
        ((api.w2.LogPagesCollector) _sentryApi).$init(storage, iA3, storage);
        ((api.w2.CrashReportingManager) self).logPagesCollector = _sentryApi;
        _sentryApi = api.w2.CrashReportingManager.f;
        storage = "Crash Reporting Manager is initialized";
        ((api.F2.Logger) _sentryApi).info(storage);
        ((api.w2.CrashReportingManager) self).c();
        return;
    }

    /** <init>(Lw2/e;Lw2/c;Lp2/M;)V */
    public static void initialize$2(Object self, Object _sentryApi, Object storage, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "_sentryApi";
        api.kotlin.jvm.internal.Intrinsics.f(_sentryApi, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.w2.CrashReportingManager$a.$allocate();
        o1 = "crash-reporting-manager";
        threading = ((api.p2.Threading) threading).b(o1);
        ((api.w2.CrashReportingManager$a) o0).$init(threading);
        ((api.w2.CrashReportingManager) self).$init(_sentryApi, storage, o0);
        return;
    }

    /** d(Lw2/b;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.w2.CrashReportingManager) arg1).i();
        return;
    }

    /** e(Lw2/b;)Lw2/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.w2.CrashReportingManager) arg1).k();
        return arg1;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.w2.CrashReportingManager.f;
        return o0;
    }

    /** g(Lw2/b;)Lw2/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.w2.CrashReportingManager) arg1).storage;
        return arg1;
    }

    /** h(Lw2/b;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.w2.CrashReportingManager) arg1).o();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.w2.CrashReportingManager) self).runSerially;
        o1 = api.w2.CrashReportingManager$c.$allocate();
        ((api.w2.CrashReportingManager$c) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.w2.CrashReportingManager.f;
        o1 = "Sentry is being closed";
        ((api.F2.Logger) o0).info(o1);
        ((api.w2.CrashReportingManager) self).b();
        o1 = ((api.w2.CrashReportingManager) self)._sentryApi;
        ((api.w2.SentryApi) o1).close();
        o1 = "Sentry closed successfully";
        ((api.F2.Logger) o0).info(o1);
        return;
    }

    /** j()Ljava/util/Map; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.L.h();
        return o0;
    }

    /** k()Lw2/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.L.c();
                    o1 = ((api.w2.CrashReportingManager) self).storage;
                    o1 = ((api.w2.CrashReportingManagerStorage) o1).a();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = api.A2.StringExtensions.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = "developer.name";
                    ((api.java.util.Map) o0).put(o2, o1);
                case 3:
                    o0 = api.n6.L.b(o0);
                    o1 = ((api.w2.CrashReportingManager) self).logPagesCollector;
                    o2 = ((api.w2.CrashReportingManager) self).storage;
                    o2 = ((api.w2.CrashReportingManagerStorage) o2).b();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.w2.LogPagesCollector.b(o1, o2, i5, i3, o4);
                    o2 = api.w2.BeforeSendData.$allocate();
                    ((api.w2.BeforeSendData) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** l()Ljava/util/Map; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.n6.L.c();
        o1 = ((api.w2.CrashReportingManager) self).storage;
        o1 = ((api.w2.CrashReportingManagerStorage) o1).c();
        o2 = "version.title";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = ((api.w2.CrashReportingManager) self).storage;
        o1 = ((api.w2.CrashReportingManagerStorage) o1).e();
        o2 = "version.code";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = ((api.w2.CrashReportingManager) self).storage;
        o1 = ((api.w2.CrashReportingManagerStorage) o1).g();
        o2 = "version.multikit";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.n6.L.b(o0);
        return o0;
    }

    /** m()Ljava/util/Map; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.L.h();
        return o0;
    }

    /** n()Lw2/e; */
    public static Object get_sentryApi(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w2.CrashReportingManager) self)._sentryApi;
        return o0;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.w2.CrashReportingManager) self).p();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.w2.CrashReportingManager.f;
                    o1 = "Sentry initialization skipped by platform validation";
                    ((api.F2.Logger) o0).info(o1);
                    return;
                case 2:
                    o0 = api.w2.CrashReportingManager.f;
                    o1 = "Initializing Sentry";
                    ((api.F2.Logger) o0).info(o1);
                    o1 = ((api.w2.CrashReportingManager) self)._sentryApi;
                    o2 = api.w2.CrashReportingManager$d.$allocate();
                    ((api.w2.CrashReportingManager$d) o2).$init(self);
                    o3 = api.w2.CrashReportingManager$e.$allocate();
                    ((api.w2.CrashReportingManager$e) o3).$init(self);
                    ((api.w2.SentryApi) o1).b(o2, o3);
                    o1 = ((api.w2.CrashReportingManager) self)._sentryApi;
                    o2 = ((api.w2.CrashReportingManager) self).l();
                    o3 = ((api.w2.CrashReportingManager) self).j();
                    o2 = api.n6.L.o(o2, o3);
                    o3 = ((api.w2.CrashReportingManager) self).m();
                    ((api.w2.SentryApi) o1).a(o2, o3);
                    ((api.w2.CrashReportingManager) self).a();
                    o1 = "Sentry initialized successfully";
                    ((api.F2.Logger) o0).info(o1);
                    return;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
