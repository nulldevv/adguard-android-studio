package lowered.io.sentry;

/** io.sentry.K2 */
public final class K2 {
    /** Lio/sentry/z1; */
    public Object a;
    /** Lio/sentry/z1; */
    public Object b;
    /** Lio/sentry/L2; */
    public Object c;
    /** Lio/sentry/D2; */
    public Object d;
    /** Ljava/lang/Throwable; */
    public Object e;
    /** Lio/sentry/O; */
    public Object f;
    public boolean g;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object h;
    /** Lio/sentry/O2; */
    public Object i;
    /** Lio/sentry/M2; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;
    /** Lio/sentry/util/m; */
    public Object m;

    /** <init>(Lio/sentry/Y2;Lio/sentry/D2;Lio/sentry/O;Lio/sentry/z1;Lio/sentry/O2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.K2) self).g = i0;
                    o1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o1).$init(i0);
                    ((api.io.sentry.K2) self).h = o1;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.K2) self).k = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.K2) self).l = o0;
                    o0 = api.io.sentry.util.m.$allocate();
                    o1 = api.io.sentry.J2.$allocate();
                    ((api.io.sentry.J2) o1).$init();
                    ((api.io.sentry.util.m) o0).$init(o1);
                    ((api.io.sentry.K2) self).m = o0;
                    o0 = "context is required";
                    arg1 = api.io.sentry.util.p.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.L2.class);
                    ((api.io.sentry.K2) self).c = arg1;
                    arg1 = "sentryTracer is required";
                    arg1 = api.io.sentry.util.p.c(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.D2.class);
                    ((api.io.sentry.K2) self).d = arg1;
                    arg1 = "hub is required";
                    arg1 = api.io.sentry.util.p.c(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.O.class);
                    ((api.io.sentry.K2) self).f = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.K2) self).j = arg1;
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.K2) self).a = arg4;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.O) arg3).v();
                    arg1 = ((api.io.sentry.q2) arg1).getDateProvider();
                    arg1 = ((api.io.sentry.A1) arg1).now();
                    ((api.io.sentry.K2) self).a = arg1;
                case 3:
                    ((api.io.sentry.K2) self).i = arg5;
                    return;
            }
        }
    }

    /** <init>(Lio/sentry/protocol/r;Lio/sentry/N2;Lio/sentry/D2;Ljava/lang/String;Lio/sentry/O;Lio/sentry/z1;Lio/sentry/O2;Lio/sentry/M2;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg6;
                    ((api.java.lang.Object) self).$init();
                    i2 = 0;
                    o2 = null;
                    ((api.io.sentry.K2) o0).g = i2;
                    o3 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o3).$init(i2);
                    ((api.io.sentry.K2) o0).h = o3;
                    o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
                    ((api.io.sentry.K2) o0).k = o2;
                    o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
                    ((api.io.sentry.K2) o0).l = o2;
                    o2 = api.io.sentry.util.m.$allocate();
                    o3 = api.io.sentry.J2.$allocate();
                    ((api.io.sentry.J2) o3).$init();
                    ((api.io.sentry.util.m) o2).$init(o3);
                    ((api.io.sentry.K2) o0).m = o2;
                    o2 = api.io.sentry.L2.$allocate();
                    o6 = api.io.sentry.N2.$allocate();
                    ((api.io.sentry.N2) o6).$init();
                    o9 = ((api.io.sentry.D2) arg3).Q();
                    o4 = o2;
                    o5 = arg1;
                    o7 = arg4;
                    o8 = arg2;
                    ((api.io.sentry.L2) o4).$init(o5, o6, o7, o8, o9);
                    ((api.io.sentry.K2) o0).c = o2;
                    o2 = "transaction is required";
                    o3 = arg3;
                    o2 = api.io.sentry.util.p.c(arg3, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.D2.class);
                    ((api.io.sentry.K2) o0).d = o2;
                    o2 = "hub is required";
                    o3 = arg5;
                    o2 = api.io.sentry.util.p.c(arg5, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.O.class);
                    ((api.io.sentry.K2) o0).f = o2;
                    o2 = arg7;
                    ((api.io.sentry.K2) o0).i = o2;
                    o2 = arg8;
                    ((api.io.sentry.K2) o0).j = o2;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.K2) o0).a = o1;
                    block = 3; continue;
                case 2:
                    o1 = ((api.io.sentry.O) arg5).v();
                    o1 = ((api.io.sentry.q2) o1).getDateProvider();
                    o1 = ((api.io.sentry.A1) o1).now();
                    ((api.io.sentry.K2) o0).a = o1;
                case 3:
                    return;
            }
        }
    }

    /** N()Lio/sentry/metrics/d; */
    public static Object N() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.metrics.d.$allocate();
        ((api.io.sentry.metrics.d) o0).$init();
        return o0;
    }

    /** y()Lio/sentry/metrics/d; */
    public static Object y() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.K2.N();
        return o0;
    }

    /** A()Ljava/util/List; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.io.sentry.K2) self).d;
                    o1 = ((api.io.sentry.D2) o1).R();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.K2.class);
                    o3 = ((api.io.sentry.K2) o2).F();
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o3 = ((api.io.sentry.K2) o2).F();
                    o4 = ((api.io.sentry.K2) self).I();
                    i3 = ((api.io.sentry.N2) o3).$equals(o4);
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** B()Lio/sentry/metrics/d; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).m;
        o0 = ((api.io.sentry.util.m) o0).a();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.metrics.d.class);
        return o0;
    }

    /** C()Ljava/util/Map; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).l;
        return o0;
    }

    /** D()Ljava/lang/String; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).b();
        return o0;
    }

    /** E()Lio/sentry/O2; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).i;
        return o0;
    }

    /** F()Lio/sentry/N2; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).d();
        return o0;
    }

    /** G()Lio/sentry/X2; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).g();
        return o0;
    }

    /** H()Lio/sentry/M2; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).j;
        return o0;
    }

    /** I()Lio/sentry/N2; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).h();
        return o0;
    }

    /** J()Ljava/util/Map; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).j();
        return o0;
    }

    /** K()Lio/sentry/protocol/r; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).k();
        return o0;
    }

    /** L()Ljava/lang/Boolean; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).e();
        return o0;
    }

    /** M()Ljava/lang/Boolean; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).f();
        return o0;
    }

    /** O(Lio/sentry/M2;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.K2) self).j = arg1;
        return;
    }

    /** P(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object P(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.K2) self).g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.H0.y();
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.K2) self).d;
                    o1 = ((api.io.sentry.K2) self).c;
                    o1 = ((api.io.sentry.L2) o1).h();
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    arg1 = ((api.io.sentry.D2) o0).g0(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** Q(Lio/sentry/z1;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.K2) self).a = arg1;
        return;
    }

    /** a(Lio/sentry/P2;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        ((api.io.sentry.L2) o0).o(arg1);
        return;
    }

    /** c(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).k;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.K2) self).g;
        return i0;
    }

    /** f(Lio/sentry/z1;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.K2) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.K2) self).b = arg1;
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** g(Ljava/lang/Throwable;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.K2) self).e = arg1;
        return;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).a();
        return o0;
    }

    /** h(Lio/sentry/P2;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).f;
        o0 = ((api.io.sentry.O) o0).v();
        o0 = ((api.io.sentry.q2) o0).getDateProvider();
        o0 = ((api.io.sentry.A1) o0).now();
        ((api.io.sentry.K2) self).u(arg1, o0);
        return;
    }

    /** i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o5 = api.io.sentry.O2.$allocate();
        ((api.io.sentry.O2) o5).$init();
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = ((api.io.sentry.K2) o0).P(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).i();
        ((api.io.sentry.K2) self).h(o0);
        return;
    }

    /** k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.K2) self).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.K2) self).f;
                    arg2 = ((api.io.sentry.O) arg2).v();
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    arg3 = api.io.sentry.h2.DEBUG;
                    o0 = "The span is already finished. Measurement %s cannot be set";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) arg2).c(arg3, o0, arg1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.K2) self).l;
                    o1 = api.io.sentry.protocol.h.$allocate();
                    o2 = ((api.io.sentry.u0) arg3).apiName();
                    ((api.io.sentry.protocol.h) o1).$init(arg2, o2);
                    ((api.java.util.Map) o0).put(arg1, o1);
                    o0 = ((api.io.sentry.K2) self).d;
                    o0 = ((api.io.sentry.D2) o0).P();
                    if (o0 == self) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.K2) self).d;
                    ((api.io.sentry.D2) o0).e0(arg1, arg2, arg3);
                case 4:
                    return;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        ((api.io.sentry.L2) o0).l(arg1);
        return;
    }

    /** o(Ljava/lang/String;)Lio/sentry/a0; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.K2) self).v(arg1, o0);
        return arg1;
    }

    /** q()Lio/sentry/L2; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        return o0;
    }

    /** r()Lio/sentry/P2; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).c;
        o0 = ((api.io.sentry.L2) o0).i();
        return o0;
    }

    /** s()Lio/sentry/z1; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).b;
        return o0;
    }

    /** t(Ljava/lang/String;Ljava/lang/Number;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.K2) self).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.K2) self).f;
                    arg2 = ((api.io.sentry.O) arg2).v();
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    o0 = api.io.sentry.h2.DEBUG;
                    o1 = "The span is already finished. Measurement %s cannot be set";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.K2) self).l;
                    o1 = api.io.sentry.protocol.h.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.io.sentry.protocol.h) o1).$init(arg2, o2);
                    ((api.java.util.Map) o0).put(arg1, o1);
                    o0 = ((api.io.sentry.K2) self).d;
                    o0 = ((api.io.sentry.D2) o0).P();
                    if (o0 == self) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.K2) self).d;
                    ((api.io.sentry.D2) o0).d0(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** u(Lio/sentry/P2;Lio/sentry/z1;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.K2) self).g;
                    if (i0 != 0) { block = 33; continue; }
                case 1:
                    o0 = ((api.io.sentry.K2) self).h;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 33; continue;
                case 3:
                    o0 = ((api.io.sentry.K2) self).c;
                    ((api.io.sentry.L2) o0).o(arg1);
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.K2) self).f;
                    arg1 = ((api.io.sentry.O) arg1).v();
                    arg1 = ((api.io.sentry.q2) arg1).getDateProvider();
                    arg2 = ((api.io.sentry.A1) arg1).now();
                case 5:
                    ((api.io.sentry.K2) self).b = arg2;
                    arg1 = ((api.io.sentry.K2) self).i;
                    iA1 = ((api.io.sentry.O2) arg1).c();
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.K2) self).i;
                    iA1 = ((api.io.sentry.O2) arg1).b();
                    if (iA1 == 0) { block = 28; continue; }
                case 7:
                    arg1 = ((api.io.sentry.K2) self).d;
                    arg1 = ((api.io.sentry.D2) arg1).P();
                    arg1 = ((api.io.sentry.K2) arg1).I();
                    arg2 = ((api.io.sentry.K2) self).I();
                    iA1 = ((api.io.sentry.N2) arg1).$equals(arg2);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.io.sentry.K2) self).d;
                    arg1 = ((api.io.sentry.D2) arg1).L();
                    block = 10; continue;
                case 9:
                    arg1 = ((api.io.sentry.K2) self).A();
                case 10:
                    arg1 = ((api.java.util.List) arg1).iterator();
                    iA2 = 0;
                    arg2 = null;
                    o0 = arg2;
                case 11:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.K2.class);
                    if (arg2 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.io.sentry.K2) o1).x();
                    i3 = ((api.io.sentry.z1) o3).f(arg2);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.io.sentry.K2) o1).x();
                case 15:
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o3 = ((api.io.sentry.K2) o1).s();
                    if (o3 == null) { block = 11; continue; }
                case 17:
                    o3 = ((api.io.sentry.K2) o1).s();
                    i3 = ((api.io.sentry.z1) o3).e(o0);
                    if (i3 == 0) { block = 11; continue; }
                case 18:
                    o0 = ((api.io.sentry.K2) o1).s();
                    block = 11; continue;
                case 19:
                    arg1 = ((api.io.sentry.K2) self).i;
                    iA1 = ((api.io.sentry.O2) arg1).c();
                    if (iA1 == 0) { block = 23; continue; }
                case 20:
                    if (arg2 == null) { block = 23; continue; }
                case 21:
                    arg1 = ((api.io.sentry.K2) self).a;
                    iA1 = ((api.io.sentry.z1) arg1).f(arg2);
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.K2) self).Q(arg2);
                case 23:
                    arg1 = ((api.io.sentry.K2) self).i;
                    iA1 = ((api.io.sentry.O2) arg1).b();
                    if (iA1 == 0) { block = 28; continue; }
                case 24:
                    if (o0 == null) { block = 28; continue; }
                case 25:
                    arg1 = ((api.io.sentry.K2) self).b;
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    iA1 = ((api.io.sentry.z1) arg1).e(o0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    ((api.io.sentry.K2) self).f(o0);
                case 28:
                    arg1 = ((api.io.sentry.K2) self).e;
                    if (arg1 == null) { block = 30; continue; }
                case 29:
                    arg2 = ((api.io.sentry.K2) self).f;
                    o0 = ((api.io.sentry.K2) self).d;
                    o0 = ((api.io.sentry.D2) o0).getName();
                    ((api.io.sentry.O) arg2).u(arg1, self, o0);
                case 30:
                    arg1 = ((api.io.sentry.K2) self).j;
                    if (arg1 == null) { block = 32; continue; }
                case 31:
                    ((api.io.sentry.M2) arg1).a(self);
                case 32:
                    ((api.io.sentry.K2) self).g = i2;
                case 33:
                    return;
            }
        }
    }

    /** v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.K2) self).g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.H0.y();
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.K2) self).d;
                    o1 = ((api.io.sentry.K2) self).c;
                    o1 = ((api.io.sentry.L2) o1).h();
                    arg1 = ((api.io.sentry.D2) o0).f0(o1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** x()Lio/sentry/z1; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).a;
        return o0;
    }

    /** z()Ljava/util/Map; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.K2) self).k;
        return o0;
    }
}
