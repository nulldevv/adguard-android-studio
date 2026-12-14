package lowered.t3;

/** t3.b */
public final class b {
    /** Lt3/b$b; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** Lt3/e; */
    public Object a;
    /** Lt3/c; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Lt3/d; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t3.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t3.b$b) o0).$init(o1);
        api.t3.b.e = o0;
        o0 = api.C3.q.a;
        o1 = api.t3.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.t3.b.f = o0;
        return;
    }

    /** <init>(Lt3/e;Lt3/c;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.t3.b) self).a = arg1;
        ((api.t3.b) self).b = arg2;
        ((api.t3.b) self).c = arg3;
        arg1 = api.t3.d.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.t3.d) arg1).$init(arg2, iA3, arg2);
        ((api.t3.b) self).d = arg1;
        arg1 = api.t3.b.f;
        arg2 = "Crash Reporting Manager is initialized";
        ((api.C3.n) arg1).info(arg2);
        ((api.t3.b) self).c();
        return;
    }

    /** <init>(Lt3/e;Lt3/c;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "_sentryApi";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.t3.b$a.$allocate();
        o1 = "crash-reporting-manager";
        arg3 = ((api.m3.N) arg3).b(o1);
        ((api.t3.b$a) o0).$init(arg3);
        ((api.t3.b) self).$init(arg1, arg2, o0);
        return;
    }

    /** d(Lt3/b;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.t3.b) arg1).i();
        return;
    }

    /** e(Lt3/b;)Lt3/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.t3.b) arg1).k();
        return arg1;
    }

    /** f()LC3/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.t3.b.f;
        return o0;
    }

    /** g(Lt3/b;)Lt3/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.t3.b) arg1).b;
        return arg1;
    }

    /** h(Lt3/b;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.t3.b) arg1).o();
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
        o0 = ((api.t3.b) self).c;
        o1 = api.t3.b$c.$allocate();
        ((api.t3.b$c) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.t3.b.f;
        o1 = "Sentry is being closed";
        ((api.C3.n) o0).info(o1);
        ((api.t3.b) self).b();
        o1 = ((api.t3.b) self).a;
        ((api.t3.e) o1).close();
        o1 = "Sentry closed successfully";
        ((api.C3.n) o0).info(o1);
        return;
    }

    /** j()Ljava/util/Map; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.L.h();
        return o0;
    }

    /** k()Lt3/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.L.c();
                    o1 = ((api.t3.b) self).b;
                    o1 = ((api.t3.c) o1).a();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = api.x3.v.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = "developer.name";
                    ((api.java.util.Map) o0).put(o2, o1);
                case 3:
                    o0 = api.f7.L.b(o0);
                    o1 = ((api.t3.b) self).d;
                    o2 = ((api.t3.b) self).b;
                    o2 = ((api.t3.c) o2).b();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.t3.d.b(o1, o2, i5, i3, o4);
                    o2 = api.t3.a.$allocate();
                    ((api.t3.a) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** l()Ljava/util/Map; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.f7.L.c();
        o1 = ((api.t3.b) self).b;
        o1 = ((api.t3.c) o1).c();
        o2 = "version.title";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = ((api.t3.b) self).b;
        o1 = ((api.t3.c) o1).e();
        o2 = "version.code";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = ((api.t3.b) self).b;
        o1 = ((api.t3.c) o1).g();
        o2 = "version.multikit";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.f7.L.b(o0);
        return o0;
    }

    /** m()Ljava/util/Map; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.L.h();
        return o0;
    }

    /** n()Lt3/e; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t3.b) self).a;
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
                    i0 = ((api.t3.b) self).p();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.t3.b.f;
                    o1 = "Sentry initialization skipped by platform validation";
                    ((api.C3.n) o0).info(o1);
                    return;
                case 2:
                    o0 = api.t3.b.f;
                    o1 = "Initializing Sentry";
                    ((api.C3.n) o0).info(o1);
                    o1 = ((api.t3.b) self).a;
                    o2 = api.t3.b$d.$allocate();
                    ((api.t3.b$d) o2).$init(self);
                    o3 = api.t3.b$e.$allocate();
                    ((api.t3.b$e) o3).$init(self);
                    ((api.t3.e) o1).b(o2, o3);
                    o1 = ((api.t3.b) self).a;
                    o2 = ((api.t3.b) self).l();
                    o3 = ((api.t3.b) self).j();
                    o2 = api.f7.L.p(o2, o3);
                    o3 = ((api.t3.b) self).m();
                    ((api.t3.e) o1).a(o2, o3);
                    ((api.t3.b) self).a();
                    o1 = "Sentry initialized successfully";
                    ((api.C3.n) o0).info(o1);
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
