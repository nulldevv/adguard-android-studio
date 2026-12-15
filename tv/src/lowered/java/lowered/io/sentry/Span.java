package lowered.io.sentry;

/** Span.java (io.sentry.K2) */
public final class Span {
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
                    ((api.io.sentry.Span) self).g = i0;
                    o1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o1).$init(i0);
                    ((api.io.sentry.Span) self).h = o1;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.Span) self).k = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.Span) self).l = o0;
                    o0 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o1 = api.io.sentry.J2.$allocate();
                    ((api.io.sentry.J2) o1).$init();
                    ((api.io.sentry.util.LazyEvaluator) o0).$init(o1);
                    ((api.io.sentry.Span) self).m = o0;
                    o0 = "context is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SpanContext.class);
                    ((api.io.sentry.Span) self).c = arg1;
                    arg1 = "sentryTracer is required";
                    arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryTracer.class);
                    ((api.io.sentry.Span) self).d = arg1;
                    arg1 = "hub is required";
                    arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.IHub.class);
                    ((api.io.sentry.Span) self).f = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.Span) self).j = arg1;
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.Span) self).a = arg4;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.IHub) arg3).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getDateProvider();
                    arg1 = ((api.io.sentry.SentryDateProvider) arg1).now();
                    ((api.io.sentry.Span) self).a = arg1;
                case 3:
                    ((api.io.sentry.Span) self).i = arg5;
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
                    ((api.io.sentry.Span) o0).g = i2;
                    o3 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o3).$init(i2);
                    ((api.io.sentry.Span) o0).h = o3;
                    o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
                    ((api.io.sentry.Span) o0).k = o2;
                    o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
                    ((api.io.sentry.Span) o0).l = o2;
                    o2 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o3 = api.io.sentry.J2.$allocate();
                    ((api.io.sentry.J2) o3).$init();
                    ((api.io.sentry.util.LazyEvaluator) o2).$init(o3);
                    ((api.io.sentry.Span) o0).m = o2;
                    o2 = api.io.sentry.SpanContext.$allocate();
                    o6 = api.io.sentry.SpanId.$allocate();
                    ((api.io.sentry.SpanId) o6).$init();
                    o9 = ((api.io.sentry.SentryTracer) arg3).Q();
                    o4 = o2;
                    o5 = arg1;
                    o7 = arg4;
                    o8 = arg2;
                    ((api.io.sentry.SpanContext) o4).$init(o5, o6, o7, o8, o9);
                    ((api.io.sentry.Span) o0).c = o2;
                    o2 = "transaction is required";
                    o3 = arg3;
                    o2 = api.io.sentry.util.Objects.c(arg3, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.SentryTracer.class);
                    ((api.io.sentry.Span) o0).d = o2;
                    o2 = "hub is required";
                    o3 = arg5;
                    o2 = api.io.sentry.util.Objects.c(arg5, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.IHub.class);
                    ((api.io.sentry.Span) o0).f = o2;
                    o2 = arg7;
                    ((api.io.sentry.Span) o0).i = o2;
                    o2 = arg8;
                    ((api.io.sentry.Span) o0).j = o2;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.Span) o0).a = o1;
                    block = 3; continue;
                case 2:
                    o1 = ((api.io.sentry.IHub) arg5).v();
                    o1 = ((api.io.sentry.SentryOptions) o1).getDateProvider();
                    o1 = ((api.io.sentry.SentryDateProvider) o1).now();
                    ((api.io.sentry.Span) o0).a = o1;
                case 3:
                    return;
            }
        }
    }

    /** N()Lio/sentry/metrics/d; */
    public static Object N() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.metrics.LocalMetricsAggregator.$allocate();
        ((api.io.sentry.metrics.LocalMetricsAggregator) o0).$init();
        return o0;
    }

    /** y()Lio/sentry/metrics/d; */
    public static Object y() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Span.N();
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
                    o1 = ((api.io.sentry.Span) self).d;
                    o1 = ((api.io.sentry.SentryTracer) o1).R();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.Span.class);
                    o3 = ((api.io.sentry.Span) o2).F();
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o3 = ((api.io.sentry.Span) o2).F();
                    o4 = ((api.io.sentry.Span) self).I();
                    i3 = ((api.io.sentry.SpanId) o3).$equals(o4);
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
        o0 = ((api.io.sentry.Span) self).m;
        o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.metrics.LocalMetricsAggregator.class);
        return o0;
    }

    /** C()Ljava/util/Map; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).l;
        return o0;
    }

    /** D()Ljava/lang/String; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).b();
        return o0;
    }

    /** E()Lio/sentry/O2; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).i;
        return o0;
    }

    /** F()Lio/sentry/N2; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).d();
        return o0;
    }

    /** G()Lio/sentry/X2; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).g();
        return o0;
    }

    /** H()Lio/sentry/M2; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).j;
        return o0;
    }

    /** I()Lio/sentry/N2; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).h();
        return o0;
    }

    /** J()Ljava/util/Map; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).j();
        return o0;
    }

    /** K()Lio/sentry/protocol/r; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).k();
        return o0;
    }

    /** L()Ljava/lang/Boolean; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).e();
        return o0;
    }

    /** M()Ljava/lang/Boolean; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).f();
        return o0;
    }

    /** O(Lio/sentry/M2;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Span) self).j = arg1;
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
                    i0 = ((api.io.sentry.Span) self).g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.Span) self).d;
                    o1 = ((api.io.sentry.Span) self).c;
                    o1 = ((api.io.sentry.SpanContext) o1).h();
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    arg1 = ((api.io.sentry.SentryTracer) o0).g0(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** Q(Lio/sentry/z1;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Span) self).a = arg1;
        return;
    }

    /** a(Lio/sentry/P2;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        ((api.io.sentry.SpanContext) o0).o(arg1);
        return;
    }

    /** c(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).k;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.Span) self).g;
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
                    o0 = ((api.io.sentry.Span) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.Span) self).b = arg1;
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
        ((api.io.sentry.Span) self).e = arg1;
        return;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).a();
        return o0;
    }

    /** h(Lio/sentry/P2;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).f;
        o0 = ((api.io.sentry.IHub) o0).v();
        o0 = ((api.io.sentry.SentryOptions) o0).getDateProvider();
        o0 = ((api.io.sentry.SentryDateProvider) o0).now();
        ((api.io.sentry.Span) self).u(arg1, o0);
        return;
    }

    /** i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o5 = api.io.sentry.SpanOptions.$allocate();
        ((api.io.sentry.SpanOptions) o5).$init();
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = ((api.io.sentry.Span) o0).P(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).i();
        ((api.io.sentry.Span) self).h(o0);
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
                    i0 = ((api.io.sentry.Span) self).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.Span) self).f;
                    arg2 = ((api.io.sentry.IHub) arg2).v();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = "The span is already finished. Measurement %s cannot be set";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) arg2).c(arg3, o0, arg1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.Span) self).l;
                    o1 = api.io.sentry.protocol.MeasurementValue.$allocate();
                    o2 = ((api.io.sentry.MeasurementUnit) arg3).apiName();
                    ((api.io.sentry.protocol.MeasurementValue) o1).$init(arg2, o2);
                    ((api.java.util.Map) o0).put(arg1, o1);
                    o0 = ((api.io.sentry.Span) self).d;
                    o0 = ((api.io.sentry.SentryTracer) o0).P();
                    if (o0 == self) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.Span) self).d;
                    ((api.io.sentry.SentryTracer) o0).e0(arg1, arg2, arg3);
                case 4:
                    return;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        ((api.io.sentry.SpanContext) o0).l(arg1);
        return;
    }

    /** o(Ljava/lang/String;)Lio/sentry/a0; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.Span) self).v(arg1, o0);
        return arg1;
    }

    /** q()Lio/sentry/L2; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        return o0;
    }

    /** r()Lio/sentry/P2; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).c;
        o0 = ((api.io.sentry.SpanContext) o0).i();
        return o0;
    }

    /** s()Lio/sentry/z1; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).b;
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
                    i0 = ((api.io.sentry.Span) self).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.Span) self).f;
                    arg2 = ((api.io.sentry.IHub) arg2).v();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "The span is already finished. Measurement %s cannot be set";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.Span) self).l;
                    o1 = api.io.sentry.protocol.MeasurementValue.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.io.sentry.protocol.MeasurementValue) o1).$init(arg2, o2);
                    ((api.java.util.Map) o0).put(arg1, o1);
                    o0 = ((api.io.sentry.Span) self).d;
                    o0 = ((api.io.sentry.SentryTracer) o0).P();
                    if (o0 == self) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.Span) self).d;
                    ((api.io.sentry.SentryTracer) o0).d0(arg1, arg2);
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
                    i0 = ((api.io.sentry.Span) self).g;
                    if (i0 != 0) { block = 33; continue; }
                case 1:
                    o0 = ((api.io.sentry.Span) self).h;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 33; continue;
                case 3:
                    o0 = ((api.io.sentry.Span) self).c;
                    ((api.io.sentry.SpanContext) o0).o(arg1);
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.Span) self).f;
                    arg1 = ((api.io.sentry.IHub) arg1).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getDateProvider();
                    arg2 = ((api.io.sentry.SentryDateProvider) arg1).now();
                case 5:
                    ((api.io.sentry.Span) self).b = arg2;
                    arg1 = ((api.io.sentry.Span) self).i;
                    iA1 = ((api.io.sentry.SpanOptions) arg1).c();
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.Span) self).i;
                    iA1 = ((api.io.sentry.SpanOptions) arg1).b();
                    if (iA1 == 0) { block = 28; continue; }
                case 7:
                    arg1 = ((api.io.sentry.Span) self).d;
                    arg1 = ((api.io.sentry.SentryTracer) arg1).P();
                    arg1 = ((api.io.sentry.Span) arg1).I();
                    arg2 = ((api.io.sentry.Span) self).I();
                    iA1 = ((api.io.sentry.SpanId) arg1).$equals(arg2);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.io.sentry.Span) self).d;
                    arg1 = ((api.io.sentry.SentryTracer) arg1).L();
                    block = 10; continue;
                case 9:
                    arg1 = ((api.io.sentry.Span) self).A();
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
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.Span.class);
                    if (arg2 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.io.sentry.Span) o1).x();
                    i3 = ((api.io.sentry.SentryDate) o3).g(arg2);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.io.sentry.Span) o1).x();
                case 15:
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o3 = ((api.io.sentry.Span) o1).s();
                    if (o3 == null) { block = 11; continue; }
                case 17:
                    o3 = ((api.io.sentry.Span) o1).s();
                    i3 = ((api.io.sentry.SentryDate) o3).f(o0);
                    if (i3 == 0) { block = 11; continue; }
                case 18:
                    o0 = ((api.io.sentry.Span) o1).s();
                    block = 11; continue;
                case 19:
                    arg1 = ((api.io.sentry.Span) self).i;
                    iA1 = ((api.io.sentry.SpanOptions) arg1).c();
                    if (iA1 == 0) { block = 23; continue; }
                case 20:
                    if (arg2 == null) { block = 23; continue; }
                case 21:
                    arg1 = ((api.io.sentry.Span) self).a;
                    iA1 = ((api.io.sentry.SentryDate) arg1).g(arg2);
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    ((api.io.sentry.Span) self).Q(arg2);
                case 23:
                    arg1 = ((api.io.sentry.Span) self).i;
                    iA1 = ((api.io.sentry.SpanOptions) arg1).b();
                    if (iA1 == 0) { block = 28; continue; }
                case 24:
                    if (o0 == null) { block = 28; continue; }
                case 25:
                    arg1 = ((api.io.sentry.Span) self).b;
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    iA1 = ((api.io.sentry.SentryDate) arg1).f(o0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    ((api.io.sentry.Span) self).f(o0);
                case 28:
                    arg1 = ((api.io.sentry.Span) self).e;
                    if (arg1 == null) { block = 30; continue; }
                case 29:
                    arg2 = ((api.io.sentry.Span) self).f;
                    o0 = ((api.io.sentry.Span) self).d;
                    o0 = ((api.io.sentry.SentryTracer) o0).getName();
                    ((api.io.sentry.IHub) arg2).u(arg1, self, o0);
                case 30:
                    arg1 = ((api.io.sentry.Span) self).j;
                    if (arg1 == null) { block = 32; continue; }
                case 31:
                    ((api.io.sentry.SpanFinishedCallback) arg1).a(self);
                case 32:
                    ((api.io.sentry.Span) self).g = i2;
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
                    i0 = ((api.io.sentry.Span) self).g;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.Span) self).d;
                    o1 = ((api.io.sentry.Span) self).c;
                    o1 = ((api.io.sentry.SpanContext) o1).h();
                    arg1 = ((api.io.sentry.SentryTracer) o0).f0(o1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** x()Lio/sentry/z1; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).a;
        return o0;
    }

    /** z()Ljava/util/Map; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) self).k;
        return o0;
    }
}
