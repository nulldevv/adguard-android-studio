package lowered.io.sentry;

/** SentryTracer.java (io.sentry.D2) */
public final class SentryTracer {
    /** Lio/sentry/protocol/r; */
    public Object a;
    /** Lio/sentry/K2; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** Lio/sentry/O; */
    public Object d;
    public String e;
    /** Lio/sentry/D2$c; */
    public Object f;
    /** Ljava/util/TimerTask; */
    public volatile Object g;
    /** Ljava/util/TimerTask; */
    public volatile Object h;
    /** Ljava/util/Timer; */
    public volatile Object i;
    /** Ljava/lang/Object; */
    public Object j;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object k;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object l;
    /** Lio/sentry/d; */
    public Object m;
    /** Lio/sentry/protocol/A; */
    public Object n;
    /** Lio/sentry/e0; */
    public Object o;
    /** Lio/sentry/protocol/c; */
    public Object p;
    /** Lio/sentry/b3; */
    public Object q;
    /** Lio/sentry/a3; */
    public Object r;

    /** <init>(Lio/sentry/Y2;Lio/sentry/O;Lio/sentry/a3;Lio/sentry/b3;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.io.sentry.protocol.SentryId.$allocate();
                    ((api.io.sentry.protocol.SentryId) o0).$init();
                    ((api.io.sentry.SentryTracer) self).a = o0;
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.io.sentry.SentryTracer) self).c = o0;
                    o0 = api.io.sentry.SentryTracer$c.c;
                    ((api.io.sentry.SentryTracer) self).f = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.SentryTracer) self).i = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.SentryTracer) self).j = o0;
                    o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
                    ((api.io.sentry.SentryTracer) self).k = o0;
                    o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
                    ((api.io.sentry.SentryTracer) self).l = o0;
                    o0 = api.io.sentry.protocol.Contexts.$allocate();
                    ((api.io.sentry.protocol.Contexts) o0).$init();
                    ((api.io.sentry.SentryTracer) self).p = o0;
                    o0 = "context is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = "hub is required";
                    api.io.sentry.util.Objects.c(arg2, o0);
                    o0 = api.io.sentry.Span.$allocate();
                    o5 = ((api.io.sentry.TransactionOptions) arg3).h();
                    o1 = o0;
                    o2 = arg1;
                    o3 = self;
                    o4 = arg2;
                    o6 = arg3;
                    ((api.io.sentry.Span) o1).$init(o2, o3, o4, o5, o6);
                    ((api.io.sentry.SentryTracer) self).b = o0;
                    o0 = ((api.io.sentry.TransactionContext) arg1).t();
                    ((api.io.sentry.SentryTracer) self).e = o0;
                    o0 = ((api.io.sentry.TransactionContext) arg1).s();
                    ((api.io.sentry.SentryTracer) self).o = o0;
                    ((api.io.sentry.SentryTracer) self).d = arg2;
                    ((api.io.sentry.SentryTracer) self).q = arg4;
                    o0 = ((api.io.sentry.TransactionContext) arg1).v();
                    ((api.io.sentry.SentryTracer) self).n = o0;
                    ((api.io.sentry.SentryTracer) self).r = arg3;
                    o0 = ((api.io.sentry.TransactionContext) arg1).r();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.TransactionContext) arg1).r();
                    ((api.io.sentry.SentryTracer) self).m = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.Baggage.$allocate();
                    arg2 = ((api.io.sentry.IHub) arg2).v();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    ((api.io.sentry.Baggage) arg1).$init(arg2);
                    ((api.io.sentry.SentryTracer) self).m = arg1;
                case 3:
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.TransactionPerformanceCollector) arg4).d(self);
                case 5:
                    arg1 = ((api.io.sentry.TransactionOptions) arg3).g();
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.TransactionOptions) arg3).f();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.java.util.Timer.$allocate();
                    iA2 = 1;
                    ((api.java.util.Timer) arg1).$init(iA2);
                    ((api.io.sentry.SentryTracer) self).i = arg1;
                    ((api.io.sentry.SentryTracer) self).c0();
                    ((api.io.sentry.SentryTracer) self).p();
                case 8:
                    return;
            }
        }
    }

    /** A(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/V;)V */
    public static void A(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.SentryTracer.Z(arg1, arg2, arg3);
        return;
    }

    /** B(Lio/sentry/D2;Lio/sentry/K2;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SentryTracer) arg1).V(arg2);
        return;
    }

    /** C(Lio/sentry/D2;Lio/sentry/M2;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/K2;)V */
    public static void C(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.SentryTracer) arg1).W(arg2, arg3, arg4);
        return;
    }

    /** D(Lio/sentry/D2;)V */
    public static void D(Object arg1) throws Throwable {
        ((api.io.sentry.SentryTracer) arg1).b0();
        return;
    }

    /** E(Lio/sentry/D2;)V */
    public static void E(Object arg1) throws Throwable {
        ((api.io.sentry.SentryTracer) arg1).a0();
        return;
    }

    /** Z(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/V;)V */
    public static void Z(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.IScope) arg3).z();
        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(o0);
        arg1 = ((api.io.sentry.IScope) arg3).l();
        ((api.java.util.concurrent.atomic.AtomicReference) arg2).set(arg1);
        return;
    }

    /** y(Lio/sentry/D2;Lio/sentry/V;Lio/sentry/b0;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.SentryTracer) arg1).X(arg2, arg3);
        return;
    }

    /** z(Lio/sentry/D2;Lio/sentry/V;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SentryTracer) arg1).Y(arg2);
        return;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SentryTracer) self).h;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SentryTracer) self).h;
                        ((api.java.util.TimerTask) o1).cancel();
                        o1 = ((api.io.sentry.SentryTracer) self).l;
                        i2 = 0;
                        o2 = null;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o1).set(i2);
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.SentryTracer) self).h = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SentryTracer) self).g;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SentryTracer) self).g;
                        ((api.java.util.TimerTask) o1).cancel();
                        o1 = ((api.io.sentry.SentryTracer) self).k;
                        i2 = 0;
                        o2 = null;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o1).set(i2);
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.SentryTracer) self).g = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** H(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object H(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, iA1 = 0, iA5 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    i0 = ((api.io.sentry.Span) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.SentryTracer) self).o;
                    iA5 = ((api.java.lang.Object) o0).$equals(arg5);
                    if (iA5 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
                case 4:
                    arg5 = ((api.io.sentry.SentryTracer) self).c;
                    iA5 = ((api.java.util.List) arg5).size();
                    o0 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    i0 = ((api.io.sentry.SentryOptions) o0).getMaxSpans();
                    if (iA5 >= i0) { block = 11; continue; }
                case 5:
                    arg5 = "parentSpanId is required";
                    api.io.sentry.util.Objects.c(arg1, arg5);
                    arg5 = "operation is required";
                    api.io.sentry.util.Objects.c(arg2, arg5);
                    ((api.io.sentry.SentryTracer) self).G();
                    arg5 = api.io.sentry.Span.$allocate();
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o1 = ((api.io.sentry.Span) o0).K();
                    o5 = ((api.io.sentry.SentryTracer) self).d;
                    o8 = api.io.sentry.A2.$allocate();
                    ((api.io.sentry.A2) o8).$init(self);
                    o0 = arg5;
                    o2 = arg1;
                    o3 = self;
                    o4 = arg2;
                    o6 = arg4;
                    o7 = arg6;
                    ((api.io.sentry.Span) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    ((api.io.sentry.Span) arg5).m(arg3);
                    arg1 = api.java.lang.Thread.currentThread();
                    lA1 = ((api.java.lang.Thread) arg1).getId();
                    arg1 = api.java.lang.String.valueOf(lA1);
                    arg2 = "thread.id";
                    ((api.io.sentry.Span) arg5).c(arg2, arg1);
                    arg1 = ((api.io.sentry.SentryTracer) self).d;
                    arg1 = ((api.io.sentry.IHub) arg1).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getMainThreadChecker();
                    iA1 = ((api.io.sentry.util.thread.IMainThreadChecker) arg1).a();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = "main";
                    block = 8; continue;
                case 7:
                    arg1 = api.java.lang.Thread.currentThread();
                    arg1 = ((api.java.lang.Thread) arg1).getName();
                case 8:
                    arg2 = "thread.name";
                    ((api.io.sentry.Span) arg5).c(arg2, arg1);
                    arg1 = ((api.io.sentry.SentryTracer) self).c;
                    ((api.java.util.List) arg1).add(arg5);
                    arg1 = ((api.io.sentry.SentryTracer) self).q;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.TransactionPerformanceCollector) arg1).b(arg5);
                case 10:
                    return arg5;
                case 11:
                    arg1 = ((api.io.sentry.SentryTracer) self).d;
                    arg1 = ((api.io.sentry.IHub) arg1).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg4 = api.io.sentry.SentryLevel.WARNING;
                    arg5 = "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg1).c(arg4, arg5, arg2);
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
            }
        }
    }

    /** I(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object I(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        i4 = 0;
        o4 = null;
        o5 = api.io.sentry.Instrumenter.SENTRY;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o6 = arg4;
        arg1 = ((api.io.sentry.SentryTracer) o0).H(o1, o2, o3, o4, o5, o6);
        return arg1;
    }

    /** J(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object J(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    i0 = ((api.io.sentry.Span) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.SentryTracer) self).o;
                    i0 = ((api.java.lang.Object) o0).$equals(arg4);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
                case 4:
                    o0 = ((api.io.sentry.SentryTracer) self).c;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.io.sentry.SentryTracer) self).d;
                    o1 = ((api.io.sentry.IHub) o1).v();
                    i1 = ((api.io.sentry.SentryOptions) o1).getMaxSpans();
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o2 = ((api.io.sentry.SentryTracer) self).b;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    arg1 = ((api.io.sentry.Span) o2).P(o3, o4, o5, o6, o7);
                    return arg1;
                case 6:
                    arg3 = ((api.io.sentry.SentryTracer) self).d;
                    arg3 = ((api.io.sentry.IHub) arg3).v();
                    arg3 = ((api.io.sentry.SentryOptions) arg3).getLogger();
                    arg4 = api.io.sentry.SentryLevel.WARNING;
                    arg5 = "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    ((api.io.sentry.ILogger) arg3).c(arg4, arg5, arg1);
                    arg1 = api.io.sentry.NoOpSpan.y();
                    return arg1;
            }
        }
    }

    /** K(Lio/sentry/P2;Lio/sentry/z1;ZLio/sentry/C;)V */
    public static void K(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o0 = ((api.io.sentry.Span) o0).s();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = o0;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.io.sentry.SentryTracer) self).d;
                    arg2 = ((api.io.sentry.IHub) arg2).v();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getDateProvider();
                    arg2 = ((api.io.sentry.SentryDateProvider) arg2).now();
                case 5:
                    o0 = ((api.io.sentry.SentryTracer) self).c;
                    o0 = ((api.java.util.List) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.Span.class);
                    o2 = ((api.io.sentry.Span) o1).E();
                    i2 = ((api.io.sentry.SpanOptions) o2).a();
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    o2 = arg1;
                    block = 11; continue;
                case 10:
                    o2 = ((api.io.sentry.SentryTracer) self).q();
                    o2 = ((api.io.sentry.SpanContext) o2).n;
                case 11:
                    ((api.io.sentry.Span) o1).u(o2, arg2);
                    block = 6; continue;
                case 12:
                    arg1 = api.io.sentry.SentryTracer$c.c(arg1);
                    ((api.io.sentry.SentryTracer) self).f = arg1;
                    arg1 = ((api.io.sentry.SentryTracer) self).b;
                    iA1 = ((api.io.sentry.Span) arg1).d();
                    if (iA1 != 0) { block = 34; continue; }
                case 13:
                    arg1 = ((api.io.sentry.SentryTracer) self).r;
                    iA1 = ((api.io.sentry.TransactionOptions) arg1).l();
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    iA1 = ((api.io.sentry.SentryTracer) self).S();
                    if (iA1 == 0) { block = 34; continue; }
                case 15:
                    arg1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReference) arg1).$init();
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o0 = ((api.io.sentry.Span) o0).H();
                    o1 = ((api.io.sentry.SentryTracer) self).b;
                    o2 = api.io.sentry.y2.$allocate();
                    ((api.io.sentry.y2) o2).$init(self, o0, arg1);
                    ((api.io.sentry.Span) o1).O(o2);
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o1 = ((api.io.sentry.SentryTracer) self).f;
                    o1 = api.io.sentry.SentryTracer$c.a(o1);
                    ((api.io.sentry.Span) o0).u(o1, arg2);
                    arg2 = api.java.lang.Boolean.TRUE;
                    o0 = ((api.io.sentry.SentryTracer) self).U();
                    i0 = ((api.java.lang.Boolean) arg2).$equals(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.io.sentry.SentryTracer) self).T();
                    iA2 = ((api.java.lang.Boolean) arg2).$equals(o0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    arg2 = ((api.io.sentry.SentryTracer) self).d;
                    arg2 = ((api.io.sentry.IHub) arg2).v();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getTransactionProfiler();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o2 = ((api.io.sentry.SentryTracer) self).d;
                    o2 = ((api.io.sentry.IHub) o2).v();
                    arg2 = ((api.io.sentry.ITransactionProfiler) arg2).a(self, o0, o2);
                    block = 19; continue;
                case 18:
                    arg2 = o1;
                case 19:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    ((api.java.util.List) arg1).clear();
                case 21:
                    arg1 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = api.io.sentry.z2.$allocate();
                    ((api.io.sentry.z2) o0).$init(self);
                    ((api.io.sentry.IHub) arg1).s(o0);
                    arg1 = api.io.sentry.protocol.SentryTransaction.$allocate();
                    ((api.io.sentry.protocol.SentryTransaction) arg1).$init(self);
                    o0 = ((api.io.sentry.SentryTracer) self).i;
                    if (o0 == null) { block = 29; continue; }
                case 22:
                    o0 = ((api.io.sentry.SentryTracer) self).j;
                    bridge.Runtime.lock(o0);
                case 23:
                    try {
                        o2 = ((api.io.sentry.SentryTracer) self).i;
                        if (o2 == null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    try {
                        ((api.io.sentry.SentryTracer) self).G();
                        ((api.io.sentry.SentryTracer) self).F();
                        o2 = ((api.io.sentry.SentryTracer) self).i;
                        ((api.java.util.Timer) o2).cancel();
                        ((api.io.sentry.SentryTracer) self).i = o1;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        arg1 = caughtError;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 26:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 27:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 28:
                    throw (Throwable) arg1;
                case 29:
                    if (arg3 == 0) { block = 33; continue; }
                case 30:
                    oA3 = ((api.io.sentry.SentryTracer) self).c;
                    arg3 = ((api.java.util.List) oA3).isEmpty();
                    if (arg3 == 0) { block = 33; continue; }
                case 31:
                    oA3 = ((api.io.sentry.SentryTracer) self).r;
                    oA3 = ((api.io.sentry.TransactionOptions) oA3).g();
                    if (oA3 == null) { block = 33; continue; }
                case 32:
                    arg1 = ((api.io.sentry.SentryTracer) self).d;
                    arg1 = ((api.io.sentry.IHub) arg1).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    oA3 = "Dropping idle transaction %s because it has no child spans";
                    arg4 = ((api.io.sentry.SentryTracer) self).e;
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    ((api.io.sentry.ILogger) arg1).c(arg2, oA3, arg4);
                    return;
                case 33:
                    oA3 = ((api.io.sentry.protocol.SentryTransaction) arg1).o0();
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o0 = ((api.io.sentry.Span) o0).C();
                    ((api.java.util.Map) oA3).putAll(o0);
                    oA3 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = ((api.io.sentry.SentryTracer) self).b();
                    ((api.io.sentry.IHub) oA3).y(arg1, o0, arg4, arg2);
                case 34:
                    return;
            }
        }
    }

    /** L()Ljava/util/List; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).c;
        return o0;
    }

    /** M()Lio/sentry/protocol/c; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).p;
        return o0;
    }

    /** N()Ljava/util/Map; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).z();
        return o0;
    }

    /** O()Lio/sentry/metrics/d; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).B();
        return o0;
    }

    /** P()Lio/sentry/K2; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        return o0;
    }

    /** Q()Lio/sentry/X2; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).G();
        return o0;
    }

    /** R()Ljava/util/List; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).c;
        return o0;
    }

    /** S()Z */
    public static int S(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.SentryTracer) self).c;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.Span.class);
                    i2 = ((api.io.sentry.Span) o1).d();
                    if (i2 != 0) { block = 2; continue; }
                case 4:
                    o1 = ((api.io.sentry.Span) o1).s();
                    if (o1 != null) { block = 2; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 6:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** T()Ljava/lang/Boolean; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).L();
        return o0;
    }

    /** U()Ljava/lang/Boolean; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).M();
        return o0;
    }

    /** V(Lio/sentry/K2;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.TransactionPerformanceCollector) o0).a(arg1);
                case 2:
                    arg1 = ((api.io.sentry.SentryTracer) self).f;
                    o0 = ((api.io.sentry.SentryTracer) self).r;
                    o0 = ((api.io.sentry.TransactionOptions) o0).g();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    arg1 = ((api.io.sentry.SentryTracer) self).r;
                    iA1 = ((api.io.sentry.TransactionOptions) arg1).l();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.io.sentry.SentryTracer) self).S();
                    if (iA1 == 0) { block = 8; continue; }
                case 5:
                    ((api.io.sentry.SentryTracer) self).p();
                    block = 8; continue;
                case 6:
                    i0 = api.io.sentry.SentryTracer$c.b(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.io.sentry.SentryTracer$c.a(arg1);
                    ((api.io.sentry.SentryTracer) self).h(arg1);
                case 8:
                    return;
            }
        }
    }

    /** W(Lio/sentry/M2;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/K2;)V */
    public static void W(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SpanFinishedCallback) arg1).a(arg3);
                case 2:
                    arg1 = ((api.io.sentry.SentryTracer) self).r;
                    arg1 = ((api.io.sentry.TransactionOptions) arg1).i();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.TransactionFinishedCallback) arg1).a(self);
                case 4:
                    arg1 = ((api.io.sentry.SentryTracer) self).q;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.io.sentry.TransactionPerformanceCollector) arg1).c(self);
                    ((api.java.util.concurrent.atomic.AtomicReference) arg2).set(arg1);
                case 6:
                    return;
            }
        }
    }

    /** X(Lio/sentry/V;Lio/sentry/b0;)V */
    public static void X(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != self) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.IScope) arg1).e();
                case 2:
                    return;
            }
        }
    }

    /** Y(Lio/sentry/V;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.C2.$allocate();
        ((api.io.sentry.C2) o0).$init(self, arg1);
        ((api.io.sentry.IScope) arg1).w(o0);
        return;
    }

    /** a(Lio/sentry/P2;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    i0 = ((api.io.sentry.Span) o0).d();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = "null";
                    block = 4; continue;
                case 3:
                    arg1 = ((api.java.lang.Enum) arg1).name();
                case 4:
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o2 = "The transaction is already finished. Status %s cannot be set";
                    ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
                    return;
                case 5:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    ((api.io.sentry.Span) o0).a(arg1);
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).r();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.SpanStatus.DEADLINE_EXCEEDED;
                case 3:
                    o1 = ((api.io.sentry.SentryTracer) self).r;
                    o1 = ((api.io.sentry.TransactionOptions) o1).g();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = 1;
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i3 = 0;
                    o3 = null;
                    ((api.io.sentry.SentryTracer) self).e(o0, i1, o3);
                    o0 = ((api.io.sentry.SentryTracer) self).l;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i2);
                    return;
            }
        }
    }

    /** b()Lio/sentry/V2; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    i0 = ((api.io.sentry.SentryOptions) o0).isTraceSampling();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryTracer) self).j0();
                    o0 = ((api.io.sentry.SentryTracer) self).m;
                    o0 = ((api.io.sentry.Baggage) o0).H();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).r();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.SpanStatus.OK;
                case 3:
                    ((api.io.sentry.SentryTracer) self).h(o0);
                    o0 = ((api.io.sentry.SentryTracer) self).k;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    i0 = ((api.io.sentry.Span) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.SentryTracer) self).d;
                    arg2 = ((api.io.sentry.IHub) arg2).v();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "The transaction is already finished. Data %s cannot be set";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    ((api.io.sentry.Span) o0).c(arg1, arg2);
                    return;
            }
        }
    }

    /** c0()V */
    public static void c0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).r;
                    o0 = ((api.io.sentry.TransactionOptions) o0).f();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o1 = ((api.io.sentry.SentryTracer) self).j;
                    bridge.Runtime.lock(o1);
                case 2:
                    try {
                        o2 = ((api.io.sentry.SentryTracer) self).i;
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        ((api.io.sentry.SentryTracer) self).F();
                        o2 = ((api.io.sentry.SentryTracer) self).l;
                        i3 = 1;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o2).set(i3);
                        o2 = api.io.sentry.SentryTracer$b.$allocate();
                        ((api.io.sentry.SentryTracer$b) o2).$init(self);
                        ((api.io.sentry.SentryTracer) self).h = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.io.sentry.SentryTracer) self).i;
                        o3 = ((api.io.sentry.SentryTracer) self).h;
                        l4 = ((api.java.lang.Long) o0).longValue();
                        ((api.java.util.Timer) o2).schedule(o3, l4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    try {
                        o2 = ((api.io.sentry.SentryTracer) self).d;
                        o2 = ((api.io.sentry.IHub) o2).v();
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Failed to schedule finish timer";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, o0);
                        ((api.io.sentry.SentryTracer) self).a0();
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    throw (Throwable) o0;
                case 12:
                    return;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        i0 = ((api.io.sentry.Span) o0).d();
        return i0;
    }

    /** d0(Ljava/lang/String;Ljava/lang/Number;)V */
    public static void d0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o0 = ((api.io.sentry.Span) o0).C();
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryTracer) self).t(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** e(Lio/sentry/P2;ZLio/sentry/C;)V */
    public static void e(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.SentryTracer) self).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    o0 = ((api.io.sentry.SentryOptions) o0).getDateProvider();
                    o0 = ((api.io.sentry.SentryDateProvider) o0).now();
                    o1 = ((api.io.sentry.SentryTracer) self).c;
                    i2 = ((api.java.util.List) o1).size();
                    o1 = ((api.java.util.List) o1).listIterator(i2);
                case 3:
                    i2 = ((api.java.util.ListIterator) o1).hasPrevious();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.ListIterator) o1).previous();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.Span.class);
                    i3 = 0;
                    o3 = null;
                    ((api.io.sentry.Span) o2).O(o3);
                    ((api.io.sentry.Span) o2).u(arg1, o0);
                    block = 3; continue;
                case 5:
                    ((api.io.sentry.SentryTracer) self).K(arg1, o0, arg2, arg3);
                    return;
            }
        }
    }

    /** e0(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V */
    public static void e0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    o0 = ((api.io.sentry.Span) o0).C();
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryTracer) self).k(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** f(Lio/sentry/z1;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        iA1 = ((api.io.sentry.Span) o0).f(arg1);
        return iA1;
    }

    /** f0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0; */
    public static Object f0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SpanOptions.$allocate();
        ((api.io.sentry.SpanOptions) o0).$init();
        arg1 = ((api.io.sentry.SentryTracer) self).h0(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** g(Ljava/lang/Throwable;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    i0 = ((api.io.sentry.Span) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryTracer) self).d;
                    arg1 = ((api.io.sentry.IHub) arg1).v();
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "The transaction is already finished. Throwable cannot be set";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    ((api.io.sentry.Span) o0).g(arg1);
                    return;
            }
        }
    }

    /** g0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object g0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.io.sentry.SentryTracer) self).H(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).getDescription();
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).e;
        return o0;
    }

    /** h(Lio/sentry/P2;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.SentryTracer) self).u(arg1, o0);
        return;
    }

    /** h0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object h0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.io.sentry.SentryTracer) self).I(arg1, arg2, arg3, arg4);
        return arg1;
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
        arg1 = ((api.io.sentry.SentryTracer) o0).i0(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** i0(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0; */
    public static Object i0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.io.sentry.SentryTracer) self).J(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).r();
        ((api.io.sentry.SentryTracer) self).h(o0);
        return;
    }

    /** j0()V */
    public static void j0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.SentryTracer) self).m;
                        i0 = ((api.io.sentry.Baggage) o0).r();
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
                        o1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                        ((api.java.util.concurrent.atomic.AtomicReference) o1).$init();
                        o2 = ((api.io.sentry.SentryTracer) self).d;
                        o3 = api.io.sentry.B2.$allocate();
                        ((api.io.sentry.B2) o3).$init(o0, o1);
                        ((api.io.sentry.IHub) o2).s(o3);
                        o4 = ((api.io.sentry.SentryTracer) self).m;
                        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                        o6 = o0;
                        o6 = bridge.Runtime.cast(o6, api.io.sentry.protocol.User.class);
                        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o7 = o0;
                        o7 = bridge.Runtime.cast(o7, api.io.sentry.protocol.SentryId.class);
                        o0 = ((api.io.sentry.SentryTracer) self).d;
                        o8 = ((api.io.sentry.IHub) o0).v();
                        o9 = ((api.io.sentry.SentryTracer) self).Q();
                        o5 = self;
                        ((api.io.sentry.Baggage) o4).G(o5, o6, o7, o8, o9);
                        o0 = ((api.io.sentry.SentryTracer) self).m;
                        ((api.io.sentry.Baggage) o0).a();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        ((api.io.sentry.Span) o0).k(arg1, arg2, arg3);
        return;
    }

    /** l()Lio/sentry/K2; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.SentryTracer) self).c;
                    ((api.java.util.ArrayList) o0).$init(o1);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                case 2:
                    if (i1 < 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.Span.class);
                    i2 = ((api.io.sentry.Span) o2).d();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.Span.class);
                    return o0;
                case 5:
                    i1 = i1 + -1;
                    block = 2; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    i0 = ((api.io.sentry.Span) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryTracer) self).d;
                    o0 = ((api.io.sentry.IHub) o0).v();
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "The transaction is already finished. Description %s cannot be set";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
                    return;
                case 2:
                    o0 = ((api.io.sentry.SentryTracer) self).b;
                    ((api.io.sentry.Span) o0).m(arg1);
                    return;
            }
        }
    }

    /** n()Lio/sentry/protocol/r; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).a;
        return o0;
    }

    /** o(Ljava/lang/String;)Lio/sentry/a0; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.SentryTracer) self).v(arg1, o0);
        return arg1;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryTracer) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SentryTracer) self).i;
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SentryTracer) self).r;
                        o1 = ((api.io.sentry.TransactionOptions) o1).g();
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        ((api.io.sentry.SentryTracer) self).G();
                        o2 = ((api.io.sentry.SentryTracer) self).k;
                        i3 = 1;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o2).set(i3);
                        o2 = api.io.sentry.SentryTracer$a.$allocate();
                        ((api.io.sentry.SentryTracer$a) o2).$init(self);
                        ((api.io.sentry.SentryTracer) self).g = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.io.sentry.SentryTracer) self).i;
                        o3 = ((api.io.sentry.SentryTracer) self).g;
                        l4 = ((api.java.lang.Long) o1).longValue();
                        ((api.java.util.Timer) o2).schedule(o3, l4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        o2 = ((api.io.sentry.SentryTracer) self).d;
                        o2 = ((api.io.sentry.IHub) o2).v();
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Failed to schedule finish timer";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                        ((api.io.sentry.SentryTracer) self).b0();
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    throw (Throwable) o1;
            }
        }
    }

    /** q()Lio/sentry/L2; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).q();
        return o0;
    }

    /** r()Lio/sentry/P2; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).r();
        return o0;
    }

    /** s()Lio/sentry/z1; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).s();
        return o0;
    }

    /** t(Ljava/lang/String;Ljava/lang/Number;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        ((api.io.sentry.Span) o0).t(arg1, arg2);
        return;
    }

    /** u(Lio/sentry/P2;Lio/sentry/z1;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.io.sentry.SentryTracer) self).K(arg1, arg2, i0, o1);
        return;
    }

    /** v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        o4 = api.io.sentry.Instrumenter.SENTRY;
        o5 = api.io.sentry.SpanOptions.$allocate();
        ((api.io.sentry.SpanOptions) o5).$init();
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        arg1 = ((api.io.sentry.SentryTracer) o0).i0(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** w()Lio/sentry/protocol/A; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).n;
        return o0;
    }

    /** x()Lio/sentry/z1; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryTracer) self).b;
        o0 = ((api.io.sentry.Span) o0).x();
        return o0;
    }
}
