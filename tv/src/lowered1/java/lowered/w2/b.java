package lowered.w2;

/** w2.b */
public final class b {
    /** Lw2/b$b; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lw2/e; */
    public Object a;
    /** Lw2/c; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Lw2/d; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w2.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w2.b$b) o0).$init(o1);
        api.w2.b.e = o0;
        o0 = api.F2.q.a;
        o1 = api.w2.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.w2.b.f = o0;
        return;
    }

    /** <init>(Lw2/e;Lw2/c;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.w2.b) self).a = arg1;
        ((api.w2.b) self).b = arg2;
        ((api.w2.b) self).c = arg3;
        arg1 = api.w2.d.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.w2.d) arg1).$init(arg2, iA3, arg2);
        ((api.w2.b) self).d = arg1;
        arg1 = api.w2.b.f;
        arg2 = "Crash Reporting Manager is initialized";
        ((api.F2.n) arg1).info(arg2);
        ((api.w2.b) self).c();
        return;
    }

    /** <init>(Lw2/e;Lw2/c;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "_sentryApi";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.w2.b$a.$allocate();
        o1 = "crash-reporting-manager";
        arg3 = ((api.p2.M) arg3).b(o1);
        ((api.w2.b$a) o0).$init(arg3);
        ((api.w2.b) self).$init(arg1, arg2, o0);
        return;
    }

    /** d(Lw2/b;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.w2.b) arg1).i();
        return;
    }

    /** e(Lw2/b;)Lw2/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.w2.b) arg1).k();
        return arg1;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.w2.b.f;
        return o0;
    }

    /** g(Lw2/b;)Lw2/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.w2.b) arg1).b;
        return arg1;
    }

    /** h(Lw2/b;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.w2.b) arg1).o();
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
        o0 = ((api.w2.b) self).c;
        o1 = api.w2.b$c.$allocate();
        ((api.w2.b$c) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.w2.b.f;
        o1 = "Sentry is being closed";
        ((api.F2.n) o0).info(o1);
        ((api.w2.b) self).b();
        o1 = ((api.w2.b) self).a;
        ((api.w2.e) o1).close();
        o1 = "Sentry closed successfully";
        ((api.F2.n) o0).info(o1);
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
                    o1 = ((api.w2.b) self).b;
                    o1 = ((api.w2.c) o1).a();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = api.A2.u.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = "developer.name";
                    ((api.java.util.Map) o0).put(o2, o1);
                case 3:
                    o0 = api.n6.L.b(o0);
                    o1 = ((api.w2.b) self).d;
                    o2 = ((api.w2.b) self).b;
                    o2 = ((api.w2.c) o2).b();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.w2.d.b(o1, o2, i5, i3, o4);
                    o2 = api.w2.a.$allocate();
                    ((api.w2.a) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** l()Ljava/util/Map; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.n6.L.c();
        o1 = ((api.w2.b) self).b;
        o1 = ((api.w2.c) o1).c();
        o2 = "version.title";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = ((api.w2.b) self).b;
        o1 = ((api.w2.c) o1).e();
        o2 = "version.code";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = ((api.w2.b) self).b;
        o1 = ((api.w2.c) o1).g();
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
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w2.b) self).a;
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
                    i0 = ((api.w2.b) self).p();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.w2.b.f;
                    o1 = "Sentry initialization skipped by platform validation";
                    ((api.F2.n) o0).info(o1);
                    return;
                case 2:
                    o0 = api.w2.b.f;
                    o1 = "Initializing Sentry";
                    ((api.F2.n) o0).info(o1);
                    o1 = ((api.w2.b) self).a;
                    o2 = api.w2.b$d.$allocate();
                    ((api.w2.b$d) o2).$init(self);
                    o3 = api.w2.b$e.$allocate();
                    ((api.w2.b$e) o3).$init(self);
                    ((api.w2.e) o1).b(o2, o3);
                    o1 = ((api.w2.b) self).a;
                    o2 = ((api.w2.b) self).l();
                    o3 = ((api.w2.b) self).j();
                    o2 = api.n6.L.o(o2, o3);
                    o3 = ((api.w2.b) self).m();
                    ((api.w2.e) o1).a(o2, o3);
                    ((api.w2.b) self).a();
                    o1 = "Sentry initialized successfully";
                    ((api.F2.n) o0).info(o1);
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
