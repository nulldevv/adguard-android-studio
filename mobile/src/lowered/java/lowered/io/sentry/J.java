package lowered.io.sentry;

/** io.sentry.J */
public final class J {
    /** Lio/sentry/protocol/r; */
    public volatile Object e;
    /** Lio/sentry/q2; */
    public Object i;
    public volatile boolean j;
    /** Lio/sentry/R2; */
    public Object k;
    /** Lio/sentry/W2; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Lio/sentry/b3; */
    public Object n;
    /** Lio/sentry/metrics/g; */
    public Object o;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.J.E(arg1);
        ((api.io.sentry.J) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/R2$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.R2.$allocate();
        o1 = ((api.io.sentry.q2) arg1).getLogger();
        ((api.io.sentry.R2) o0).$init(o1, arg2);
        ((api.io.sentry.J) self).$init$2(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/R2;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        ((api.io.sentry.J) self).m = o0;
        api.io.sentry.J.J(arg1);
        ((api.io.sentry.J) self).i = arg1;
        o0 = api.io.sentry.W2.$allocate();
        ((api.io.sentry.W2) o0).$init(arg1);
        ((api.io.sentry.J) self).l = o0;
        ((api.io.sentry.J) self).k = arg2;
        arg2 = api.io.sentry.protocol.r.i;
        ((api.io.sentry.J) self).e = arg2;
        arg1 = ((api.io.sentry.q2) arg1).getTransactionPerformanceCollector();
        ((api.io.sentry.J) self).n = arg1;
        iA1 = 1;
        ((api.io.sentry.J) self).j = iA1;
        arg1 = api.io.sentry.metrics.g.$allocate();
        ((api.io.sentry.metrics.g) arg1).$init(self);
        ((api.io.sentry.J) self).o = arg1;
        return;
    }

    /** E(Lio/sentry/q2;)Lio/sentry/R2$a; */
    public static Object E(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        api.io.sentry.J.J(arg1);
        o0 = api.io.sentry.e1.$allocate();
        ((api.io.sentry.e1) o0).$init(arg1);
        o1 = api.io.sentry.x1.$allocate();
        ((api.io.sentry.x1) o1).$init(arg1);
        o2 = api.io.sentry.R2$a.$allocate();
        ((api.io.sentry.R2$a) o2).$init(arg1, o1, o0);
        return o2;
    }

    /** G(Lio/sentry/V;)V */
    public static void G(Object arg1) throws Throwable {
        ((api.io.sentry.V) arg1).clear();
        return;
    }

    /** I(Lio/sentry/b0;Lio/sentry/V;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.V) arg2).x(arg1);
        return;
    }

    /** J(Lio/sentry/q2;)V */
    public static void J(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SentryOptions is required.";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = ((api.io.sentry.q2) arg1).getDsn();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.io.sentry.q2) arg1).getDsn();
                    iA0 = ((api.java.lang.String) arg1).isEmpty();
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Hub requires a DSN to be instantiated. Considering using the NoOpHub if no DSN is available.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Lio/sentry/J;Lio/sentry/Y;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.J) arg1).H(arg2);
        return;
    }

    /** c(Lio/sentry/b0;Lio/sentry/V;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.J.I(arg1, arg2);
        return;
    }

    /** f(Lio/sentry/V;)V */
    public static void f(Object arg1) throws Throwable {
        api.io.sentry.J.G(arg1);
        return;
    }

    /** A(Lio/sentry/a2;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.J) self).i;
                    i0 = ((api.io.sentry.q2) o0).isTracingEnabled();
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.io.sentry.u1) arg1).O();
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    o0 = ((api.io.sentry.J) self).m;
                    o1 = ((api.io.sentry.u1) arg1).O();
                    o1 = api.io.sentry.util.d.a(o1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.util.q.class);
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    o1 = ((api.io.sentry.util.q) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.io.sentry.u1) arg1).C();
                    o2 = ((api.io.sentry.protocol.c) o2).e();
                    if (o2 != null) { block = 7; continue; }
                case 4:
                    if (o1 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.a0.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.io.sentry.u1) arg1).C();
                    o1 = ((api.io.sentry.a0) o1).q();
                    ((api.io.sentry.protocol.c) o2).m(o1);
                case 7:
                    o0 = ((api.io.sentry.util.q) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.io.sentry.a2) arg1).v0();
                    if (o1 != null) { block = 10; continue; }
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.a2) arg1).G0(o0);
                case 10:
                    return;
            }
        }
    }

    /** B(Lio/sentry/V;Lio/sentry/f1;)Lio/sentry/V; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.io.sentry.V) arg1).j();
                        ((api.io.sentry.f1) arg2).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    arg2 = caughtError;
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error in the \'ScopeCallback\' callback.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** C(Lio/sentry/a2;Lio/sentry/C;Lio/sentry/f1;)Lio/sentry/protocol/r; */
    public static Object C(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.r.i;
                    i1 = ((api.io.sentry.J) self).isEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    arg3 = "Instance is disabled and this \'captureEvent\' call is a no-op.";
                    o1 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg3, o1);
                    block = 7; continue;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    arg3 = "captureEvent called with null parameter.";
                    o1 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg3, o1);
                    block = 7; continue;
                case 4:
                    try {
                        ((api.io.sentry.J) self).A(arg1);
                        o1 = ((api.io.sentry.J) self).k;
                        o1 = ((api.io.sentry.R2) o1).a();
                        o2 = ((api.io.sentry.R2$a) o1).c();
                        arg3 = ((api.io.sentry.J) self).B(o2, arg3);
                        o1 = ((api.io.sentry.R2$a) o1).a();
                        o0 = ((api.io.sentry.X) o1).i(arg1, arg3, arg2);
                        ((api.io.sentry.J) self).e = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = caughtError;
                    arg3 = ((api.io.sentry.J) self).i;
                    arg3 = ((api.io.sentry.q2) arg3).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error while capturing event with id: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.io.sentry.u1) arg1).G();
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.ILogger) arg3).b(o1, arg1, arg2);
                case 7:
                    return o0;
            }
        }
    }

    /** D(Ljava/lang/Throwable;Lio/sentry/C;Lio/sentry/f1;)Lio/sentry/protocol/r; */
    public static Object D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.r.i;
                    i1 = ((api.io.sentry.J) self).isEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    arg3 = "Instance is disabled and this \'captureException\' call is a no-op.";
                    o1 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg3, o1);
                    block = 7; continue;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    arg3 = "captureException called with null parameter.";
                    o1 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg3, o1);
                    block = 7; continue;
                case 4:
                    try {
                        o1 = ((api.io.sentry.J) self).k;
                        o1 = ((api.io.sentry.R2) o1).a();
                        o2 = api.io.sentry.a2.$allocate();
                        ((api.io.sentry.a2) o2).$init(arg1);
                        ((api.io.sentry.J) self).A(o2);
                        o3 = ((api.io.sentry.R2$a) o1).c();
                        arg3 = ((api.io.sentry.J) self).B(o3, arg3);
                        o1 = ((api.io.sentry.R2$a) o1).a();
                        o0 = ((api.io.sentry.X) o1).i(o2, arg3, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = caughtError;
                    arg3 = ((api.io.sentry.J) self).i;
                    arg3 = ((api.io.sentry.q2) arg3).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error while capturing exception: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.io.sentry.ILogger) arg3).b(o1, arg1, arg2);
                case 7:
                    ((api.io.sentry.J) self).e = o0;
                    return o0;
            }
        }
    }

    /** F(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0; */
    public static Object F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transactionContext is required";
                    api.io.sentry.util.p.c(arg1, o0);
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    o0 = api.io.sentry.h2.WARNING;
                    o2 = "Instance is disabled and this \'startTransaction\' returns a no-op.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    arg1 = api.io.sentry.I0.y();
                    block = 13; continue;
                case 2:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getInstrumenter();
                    o2 = ((api.io.sentry.Y2) arg1).s();
                    i0 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
                    arg1 = ((api.io.sentry.Y2) arg1).s();
                    o2 = ((api.io.sentry.J) self).i;
                    o2 = ((api.io.sentry.q2) o2).getInstrumenter();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o2};
                    o2 = "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
                    arg1 = api.io.sentry.I0.y();
                    block = 13; continue;
                case 4:
                    o0 = ((api.io.sentry.J) self).i;
                    i0 = ((api.io.sentry.q2) o0).isTracingEnabled();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    o0 = api.io.sentry.h2.INFO;
                    o2 = "Tracing is disabled and this \'startTransaction\' returns a no-op.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    arg1 = api.io.sentry.I0.y();
                    block = 13; continue;
                case 6:
                    o0 = api.io.sentry.d1.$allocate();
                    o1 = ((api.io.sentry.a3) arg2).e();
                    ((api.io.sentry.d1) o0).$init(arg1, o1);
                    o1 = ((api.io.sentry.J) self).l;
                    o0 = ((api.io.sentry.W2) o1).b(o0);
                    ((api.io.sentry.L2) arg1).n(o0);
                    o1 = api.io.sentry.D2.$allocate();
                    o2 = ((api.io.sentry.J) self).n;
                    ((api.io.sentry.D2) o1).$init(arg1, self, arg2, o2);
                    arg1 = ((api.io.sentry.X2) o0).d();
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 == 0) { block = 12; continue; }
                case 7:
                    arg1 = ((api.io.sentry.X2) o0).b();
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getTransactionProfiler();
                    i0 = ((api.io.sentry.c0) arg1).isRunning();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.c0) arg1).start();
                    ((api.io.sentry.c0) arg1).b(o1);
                    block = 12; continue;
                case 10:
                    i0 = ((api.io.sentry.a3) arg2).j();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.io.sentry.c0) arg1).b(o1);
                case 12:
                    arg1 = o1;
                case 13:
                    iA2 = ((api.io.sentry.a3) arg2).k();
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg2 = api.io.sentry.I.$allocate();
                    ((api.io.sentry.I) arg2).$init(arg1);
                    ((api.io.sentry.J) self).s(arg2);
                case 15:
                    return arg1;
            }
        }
    }

    /** H(Lio/sentry/Y;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.J) self).i;
        l0 = ((api.io.sentry.q2) o0).getShutdownTimeoutMillis();
        ((api.io.sentry.Y) arg1).a(l0);
        return;
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.io.sentry.J) self).i;
                    oA1 = ((api.io.sentry.q2) oA1).getLogger();
                    o0 = api.io.sentry.h2.WARNING;
                    o2 = "Instance is disabled and this \'close\' call is a no-op.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) oA1).c(o0, o2, o1);
                    block = 18; continue;
                case 2:
                    try {
                        o0 = ((api.io.sentry.J) self).i;
                        o0 = ((api.io.sentry.q2) o0).getIntegrations();
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o0).hasNext();
                        if (i2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        o2 = bridge.Runtime.cast(o2, api.io.sentry.f0.class);
                        i3 = (o2 instanceof api.java.io.Closeable ? 1 : 0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.java.io.Closeable.class);
                        ((api.java.io.Closeable) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 3; continue;
                case 8:
                    oA1 = caughtError;
                    block = 16; continue;
                case 9:
                    o3 = caughtError;
                case 10:
                    try {
                        o4 = ((api.io.sentry.J) self).i;
                        o4 = ((api.io.sentry.q2) o4).getLogger();
                        o5 = api.io.sentry.h2.WARNING;
                        o6 = "Failed to close the integration {}.";
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o4).c(o5, o6, o2);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o0 = api.io.sentry.G.$allocate();
                        ((api.io.sentry.G) o0).$init();
                        ((api.io.sentry.J) self).s(o0);
                        o0 = ((api.io.sentry.J) self).i;
                        o0 = ((api.io.sentry.q2) o0).getTransactionProfiler();
                        ((api.io.sentry.c0) o0).close();
                        o0 = ((api.io.sentry.J) self).i;
                        o0 = ((api.io.sentry.q2) o0).getTransactionPerformanceCollector();
                        ((api.io.sentry.b3) o0).close();
                        o0 = ((api.io.sentry.J) self).i;
                        o0 = ((api.io.sentry.q2) o0).getExecutorService();
                        if (arg1 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o2 = api.io.sentry.H.$allocate();
                        ((api.io.sentry.H) o2).$init(self, o0);
                        ((api.io.sentry.Y) o0).submit(o2);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.io.sentry.J) self).i;
                        l2 = ((api.io.sentry.q2) o2).getShutdownTimeoutMillis();
                        ((api.io.sentry.Y) o0).a(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        o0 = ((api.io.sentry.J) self).k;
                        o0 = ((api.io.sentry.R2) o0).a();
                        o0 = ((api.io.sentry.R2$a) o0).a();
                        ((api.io.sentry.X) o0).b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.ERROR;
                    o3 = "Error while closing the Hub.";
                    ((api.io.sentry.ILogger) o0).b(o2, o3, oA1);
                case 17:
                    ((api.io.sentry.J) self).j = i1;
                case 18:
                    return;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.J) self).j();
        return o0;
    }

    /** d()Lio/sentry/transport/z; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.J) self).k;
        o0 = ((api.io.sentry.R2) o0).a();
        o0 = ((api.io.sentry.R2$a) o0).a();
        o0 = ((api.io.sentry.X) o0).d();
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.J) self).k;
        o0 = ((api.io.sentry.R2) o0).a();
        o0 = ((api.io.sentry.R2$a) o0).a();
        i0 = ((api.io.sentry.X) o0).e();
        return i0;
    }

    /** g(J)V */
    public static void g(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.io.sentry.J) self).i;
                    oA1 = ((api.io.sentry.q2) oA1).getLogger();
                    oA2 = api.io.sentry.h2.WARNING;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Instance is disabled and this \'flush\' call is a no-op.";
                    ((api.io.sentry.ILogger) oA1).c(oA2, o1, o0);
                    block = 5; continue;
                case 2:
                    try {
                        o0 = ((api.io.sentry.J) self).k;
                        o0 = ((api.io.sentry.R2) o0).a();
                        o0 = ((api.io.sentry.R2$a) o0).a();
                        ((api.io.sentry.X) o0).g(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    oA2 = ((api.io.sentry.J) self).i;
                    oA2 = ((api.io.sentry.q2) oA2).getLogger();
                    o0 = api.io.sentry.h2.ERROR;
                    o1 = "Error in the \'client.flush\'.";
                    ((api.io.sentry.ILogger) oA2).b(o0, o1, oA1);
                case 5:
                    return;
            }
        }
    }

    /** h(Lio/sentry/e;Lio/sentry/C;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    o0 = "Instance is disabled and this \'addBreadcrumb\' call is a no-op.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    block = 5; continue;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    o0 = "addBreadcrumb called with null parameter.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.io.sentry.J) self).k;
                    o0 = ((api.io.sentry.R2) o0).a();
                    o0 = ((api.io.sentry.R2$a) o0).c();
                    ((api.io.sentry.V) o0).h(arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** i()Lio/sentry/a0; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.WARNING;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Instance is disabled and this \'getSpan\' call is a no-op.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.io.sentry.J) self).k;
                    o0 = ((api.io.sentry.R2) o0).a();
                    o0 = ((api.io.sentry.R2$a) o0).c();
                    o0 = ((api.io.sentry.V) o0).i();
                case 3:
                    return o0;
            }
        }
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.J) self).j;
        return i0;
    }

    /** j()Lio/sentry/O; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.WARNING;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Disabled Hub cloned.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 2:
                    o0 = api.io.sentry.J.$allocate();
                    o1 = ((api.io.sentry.J) self).i;
                    o2 = api.io.sentry.R2.$allocate();
                    o3 = ((api.io.sentry.J) self).k;
                    ((api.io.sentry.R2) o2).$init(o3);
                    ((api.io.sentry.J) o0).$init$2(o1, o2);
                    return o0;
            }
        }
    }

    /** k()Lio/sentry/b0; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.WARNING;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Instance is disabled and this \'getTransaction\' call is a no-op.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.io.sentry.J) self).k;
                    o0 = ((api.io.sentry.R2) o0).a();
                    o0 = ((api.io.sentry.R2$a) o0).c();
                    o0 = ((api.io.sentry.V) o0).k();
                case 3:
                    return o0;
            }
        }
    }

    /** l(Lio/sentry/e;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.C.$allocate();
        ((api.io.sentry.C) o0).$init();
        ((api.io.sentry.J) self).h(arg1, o0);
        return;
    }

    /** m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SentryEnvelope is required.";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = api.io.sentry.protocol.r.i;
                    i1 = ((api.io.sentry.J) self).isEnabled();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Instance is disabled and this \'captureEnvelope\' call is a no-op.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o2, o1);
                    block = 6; continue;
                case 2:
                    try {
                        o1 = ((api.io.sentry.J) self).k;
                        o1 = ((api.io.sentry.R2) o1).a();
                        o1 = ((api.io.sentry.R2$a) o1).a();
                        arg1 = ((api.io.sentry.X) o1).m(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = arg1;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error while capturing envelope.";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                case 6:
                    return o0;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.WARNING;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Instance is disabled and this \'endSession\' call is a no-op.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    block = 4; continue;
                case 2:
                    o0 = ((api.io.sentry.J) self).k;
                    o0 = ((api.io.sentry.R2) o0).a();
                    o1 = ((api.io.sentry.R2$a) o0).c();
                    o1 = ((api.io.sentry.V) o1).n();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.io.sentry.hints.m.$allocate();
                    ((api.io.sentry.hints.m) o2).$init();
                    o2 = api.io.sentry.util.j.e(o2);
                    o0 = ((api.io.sentry.R2$a) o0).a();
                    ((api.io.sentry.X) o0).a(o1, o2);
                case 4:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.WARNING;
                    o3 = "Instance is disabled and this \'startSession\' call is a no-op.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    block = 7; continue;
                case 2:
                    o0 = ((api.io.sentry.J) self).k;
                    o0 = ((api.io.sentry.R2) o0).a();
                    o2 = ((api.io.sentry.R2$a) o0).c();
                    o2 = ((api.io.sentry.V) o2).p();
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.io.sentry.e1$d) o2).b();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.io.sentry.hints.m.$allocate();
                    ((api.io.sentry.hints.m) o1).$init();
                    o1 = api.io.sentry.util.j.e(o1);
                    o3 = ((api.io.sentry.R2$a) o0).a();
                    o4 = ((api.io.sentry.e1$d) o2).b();
                    ((api.io.sentry.X) o3).a(o4, o1);
                case 5:
                    o1 = api.io.sentry.hints.o.$allocate();
                    ((api.io.sentry.hints.o) o1).$init();
                    o1 = api.io.sentry.util.j.e(o1);
                    o0 = ((api.io.sentry.R2$a) o0).a();
                    o2 = ((api.io.sentry.e1$d) o2).a();
                    ((api.io.sentry.X) o0).a(o2, o1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o2 = api.io.sentry.h2.WARNING;
                    o3 = "Session could not be started.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                case 7:
                    return;
            }
        }
    }

    /** q(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.J) self).F(arg1, arg2);
        return arg1;
    }

    /** s(Lio/sentry/f1;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.J) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    o0 = api.io.sentry.h2.WARNING;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Instance is disabled and this \'configureScope\' call is a no-op.";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    block = 5; continue;
                case 2:
                    try {
                        o0 = ((api.io.sentry.J) self).k;
                        o0 = ((api.io.sentry.R2) o0).a();
                        o0 = ((api.io.sentry.R2$a) o0).c();
                        ((api.io.sentry.f1) arg1).a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.J) self).i;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error in the \'configureScope\' callback.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 5:
                    return;
            }
        }
    }

    /** t(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.r.i;
                    i1 = ((api.io.sentry.J) self).isEnabled();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Instance is disabled and this \'captureReplay\' call is a no-op.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o2, o1);
                    block = 5; continue;
                case 2:
                    try {
                        o1 = ((api.io.sentry.J) self).k;
                        o1 = ((api.io.sentry.R2) o1).a();
                        o2 = ((api.io.sentry.R2$a) o1).a();
                        o1 = ((api.io.sentry.R2$a) o1).c();
                        o0 = ((api.io.sentry.X) o2).c(arg1, o1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error while capturing replay";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** u(Ljava/lang/Throwable;Lio/sentry/a0;Ljava/lang/String;)V */
    public static void u(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "throwable is required";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = "span is required";
                    api.io.sentry.util.p.c(arg2, o0);
                    o0 = "transactionName is required";
                    api.io.sentry.util.p.c(arg3, o0);
                    arg1 = api.io.sentry.util.d.a(arg1);
                    o0 = ((api.io.sentry.J) self).m;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.J) self).m;
                    o1 = api.io.sentry.util.q.$allocate();
                    o2 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o2).$init(arg2);
                    ((api.io.sentry.util.q) o1).$init(o2, arg3);
                    ((api.java.util.Map) o0).put(arg1, o1);
                case 2:
                    return;
            }
        }
    }

    /** v()Lio/sentry/q2; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.J) self).k;
        o0 = ((api.io.sentry.R2) o0).a();
        o0 = ((api.io.sentry.R2$a) o0).b();
        return o0;
    }

    /** x(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.J) self).D(arg1, arg2, o0);
        return arg1;
    }

    /** y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r; */
    public static Object y(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transaction is required";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = api.io.sentry.protocol.r.i;
                    i1 = ((api.io.sentry.J) self).isEnabled();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.J) self).i;
                    arg1 = ((api.io.sentry.q2) arg1).getLogger();
                    arg2 = api.io.sentry.h2.WARNING;
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA3];
                    arg4 = "Instance is disabled and this \'captureTransaction\' call is a no-op.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg4, arg3);
                    block = 11; continue;
                case 2:
                    i1 = ((api.io.sentry.protocol.y) arg1).r0();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    arg3 = api.io.sentry.h2.WARNING;
                    arg1 = ((api.io.sentry.u1) arg1).G();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg4 = "Transaction: %s is not finished and this \'captureTransaction\' call is a no-op.";
                    ((api.io.sentry.ILogger) arg2).c(arg3, arg4, arg1);
                    block = 11; continue;
                case 4:
                    o1 = api.java.lang.Boolean.TRUE;
                    i2 = ((api.io.sentry.protocol.y) arg1).s0();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    i1 = ((api.java.lang.Boolean) o1).$equals(o2);
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    arg3 = api.io.sentry.h2.DEBUG;
                    arg4 = ((api.io.sentry.u1) arg1).G();
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    o1 = "Transaction %s was dropped due to sampling decision.";
                    ((api.io.sentry.ILogger) arg2).c(arg3, o1, arg4);
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getBackpressureMonitor();
                    iA2 = ((api.io.sentry.backpressure.b) arg2).a();
                    if (iA2 <= 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getClientReportRecorder();
                    arg3 = api.io.sentry.clientreport.f.BACKPRESSURE;
                    arg4 = api.io.sentry.i.Transaction;
                    ((api.io.sentry.clientreport.h) arg2).a(arg3, arg4);
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getClientReportRecorder();
                    arg4 = api.io.sentry.i.Span;
                    arg1 = ((api.io.sentry.protocol.y) arg1).q0();
                    iA1 = ((api.java.util.List) arg1).size();
                    iA1 = iA1 + 1;
                    l1 = (long) iA1;
                    ((api.io.sentry.clientreport.h) arg2).c(arg3, arg4, l1);
                    block = 11; continue;
                case 7:
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getClientReportRecorder();
                    arg3 = api.io.sentry.clientreport.f.SAMPLE_RATE;
                    arg4 = api.io.sentry.i.Transaction;
                    ((api.io.sentry.clientreport.h) arg2).a(arg3, arg4);
                    arg2 = ((api.io.sentry.J) self).i;
                    arg2 = ((api.io.sentry.q2) arg2).getClientReportRecorder();
                    arg4 = api.io.sentry.i.Span;
                    arg1 = ((api.io.sentry.protocol.y) arg1).q0();
                    iA1 = ((api.java.util.List) arg1).size();
                    iA1 = iA1 + 1;
                    l1 = (long) iA1;
                    ((api.io.sentry.clientreport.h) arg2).c(arg3, arg4, l1);
                    block = 11; continue;
                case 8:
                    try {
                        o1 = ((api.io.sentry.J) self).k;
                        o1 = ((api.io.sentry.R2) o1).a();
                        o2 = ((api.io.sentry.R2$a) o1).a();
                        o5 = ((api.io.sentry.R2$a) o1).c();
                        o3 = arg1;
                        o4 = arg2;
                        o6 = arg3;
                        o7 = arg4;
                        o0 = ((api.io.sentry.X) o2).h(o3, o4, o5, o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = caughtError;
                    arg3 = ((api.io.sentry.J) self).i;
                    arg3 = ((api.io.sentry.q2) arg3).getLogger();
                    arg4 = api.io.sentry.h2.ERROR;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error while capturing transaction with id: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.io.sentry.u1) arg1).G();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.io.sentry.ILogger) arg3).b(arg4, arg1, arg2);
                case 11:
                    return o0;
            }
        }
    }

    /** z(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.J) self).C(arg1, arg2, o0);
        return arg1;
    }
}
