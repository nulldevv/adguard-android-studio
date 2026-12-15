package lowered.io.sentry;

/** Baggage.java (io.sentry.d) */
public final class Baggage {
    /** Ljava/lang/Integer; */
    public static Object e;
    /** Ljava/lang/Integer; */
    public static Object f;
    /** Ljava/util/Map; */
    public Object a;
    public String b;
    public boolean c;
    /** Lio/sentry/ILogger; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 8192;
        o0 = api.java.lang.Integer.valueOf(i0);
        api.io.sentry.Baggage.e = o0;
        i0 = 64;
        o0 = api.java.lang.Integer.valueOf(i0);
        api.io.sentry.Baggage.f = o0;
        return;
    }

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.io.sentry.Baggage) self).$init(o0, o1, i2, arg1);
        return;
    }

    /** <init>(Lio/sentry/d;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.io.sentry.Baggage) arg1).a;
        o1 = ((api.io.sentry.Baggage) arg1).b;
        i2 = ((api.io.sentry.Baggage) arg1).c;
        arg1 = ((api.io.sentry.Baggage) arg1).d;
        ((api.io.sentry.Baggage) self).$init(o0, o1, i2, arg1);
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/lang/String;ZLio/sentry/ILogger;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.Baggage) self).a = arg1;
        ((api.io.sentry.Baggage) self).d = arg4;
        ((api.io.sentry.Baggage) self).c = arg3;
        ((api.io.sentry.Baggage) self).b = arg2;
        return;
    }

    /** b(Lio/sentry/a2;Lio/sentry/q2;)Lio/sentry/d; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Baggage.$allocate();
                    o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    ((api.io.sentry.Baggage) o0).$init(o1);
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = ((api.io.sentry.protocol.Contexts) o1).e();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.SpanContext) o1).k();
                    o1 = ((api.io.sentry.protocol.SentryId) o1).$toString();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    ((api.io.sentry.Baggage) o0).C(o1);
                    arg2 = ((api.io.sentry.SentryOptions) arg2).retrieveParsedDsn();
                    arg2 = ((api.io.sentry.Dsn) arg2).a();
                    ((api.io.sentry.Baggage) o0).x(arg2);
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).J();
                    ((api.io.sentry.Baggage) o0).y(arg2);
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).F();
                    ((api.io.sentry.Baggage) o0).w(arg2);
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).Q();
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg2 = api.io.sentry.Baggage.k(arg2);
                    block = 6; continue;
                case 5:
                    arg2 = o2;
                case 6:
                    ((api.io.sentry.Baggage) o0).E(arg2);
                    arg2 = ((api.io.sentry.SentryEvent) arg1).v0();
                    ((api.io.sentry.Baggage) o0).D(arg2);
                    ((api.io.sentry.Baggage) o0).A(o2);
                    ((api.io.sentry.Baggage) o0).B(o2);
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = "replay_id";
                    arg2 = ((api.java.util.AbstractMap) arg2).get(o1);
                    if (arg2 == null) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.lang.Object) arg2).$toString();
                    o3 = api.io.sentry.protocol.SentryId.i;
                    o3 = ((api.io.sentry.protocol.SentryId) o3).$toString();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.io.sentry.Baggage) o0).z(arg2);
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.java.util.AbstractMap) arg1).remove(o1);
                case 9:
                    ((api.io.sentry.Baggage) o0).a();
                    return o0;
            }
        }
    }

    /** k(Lio/sentry/protocol/B;)Ljava/lang/String; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.User) arg1).m();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.protocol.User) arg1).m();
                    return arg1;
                case 2:
                    arg1 = ((api.io.sentry.protocol.User) arg1).j();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = "segment";
                    arg1 = ((api.java.util.Map) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** q(Lio/sentry/protocol/A;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = api.io.sentry.protocol.TransactionNameSource.URL;
                    iA0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** s(Lio/sentry/X2;)Ljava/lang/Double; */
    public static Object s(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.io.sentry.TracesSamplingDecision) arg1).c();
                    return arg1;
            }
        }
    }

    /** t(Ljava/lang/Double;)Ljava/lang/String; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = api.io.sentry.util.SampleRateUtils.e(arg1, i0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.text.DecimalFormat.$allocate();
                    o1 = api.java.util.Locale.ROOT;
                    o1 = api.java.text.DecimalFormatSymbols.getInstance(o1);
                    o2 = "#.################";
                    ((api.java.text.DecimalFormat) o0).$init(o2, o1);
                    arg1 = ((api.java.text.Format) o0).format(arg1);
                    return arg1;
            }
        }
    }

    /** u(Lio/sentry/X2;)Ljava/lang/Boolean; */
    public static Object u(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.io.sentry.TracesSamplingDecision) arg1).d();
                    return arg1;
            }
        }
    }

    /** A(Ljava/lang/String;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-sample_rate";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** B(Ljava/lang/String;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-sampled";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** C(Ljava/lang/String;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-trace_id";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-transaction";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** E(Ljava/lang/String;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-user_segment";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** F(Lio/sentry/V;Lio/sentry/q2;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.IScope) arg1).m();
                    o1 = ((api.io.sentry.IScope) arg1).z();
                    arg1 = ((api.io.sentry.IScope) arg1).l();
                    o0 = ((api.io.sentry.PropagationContext) o0).e();
                    o0 = ((api.io.sentry.protocol.SentryId) o0).$toString();
                    ((api.io.sentry.Baggage) self).C(o0);
                    o0 = ((api.io.sentry.SentryOptions) arg2).retrieveParsedDsn();
                    o0 = ((api.io.sentry.Dsn) o0).a();
                    ((api.io.sentry.Baggage) self).x(o0);
                    o0 = ((api.io.sentry.SentryOptions) arg2).getRelease();
                    ((api.io.sentry.Baggage) self).y(o0);
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getEnvironment();
                    ((api.io.sentry.Baggage) self).w(arg2);
                    arg2 = api.io.sentry.protocol.SentryId.i;
                    iA2 = ((api.io.sentry.protocol.SentryId) arg2).$equals(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.protocol.SentryId) arg1).$toString();
                    ((api.io.sentry.Baggage) self).z(arg1);
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.io.sentry.Baggage.k(o1);
                    block = 5; continue;
                case 4:
                    arg2 = arg1;
                case 5:
                    ((api.io.sentry.Baggage) self).E(arg2);
                    ((api.io.sentry.Baggage) self).D(arg1);
                    ((api.io.sentry.Baggage) self).A(arg1);
                    ((api.io.sentry.Baggage) self).B(arg1);
                    return;
            }
        }
    }

    /** G(Lio/sentry/b0;Lio/sentry/protocol/B;Lio/sentry/protocol/r;Lio/sentry/q2;Lio/sentry/X2;)V */
    public static void G(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ISpan) arg1).q();
                    o0 = ((api.io.sentry.SpanContext) o0).k();
                    o0 = ((api.io.sentry.protocol.SentryId) o0).$toString();
                    ((api.io.sentry.Baggage) self).C(o0);
                    o0 = ((api.io.sentry.SentryOptions) arg4).retrieveParsedDsn();
                    o0 = ((api.io.sentry.Dsn) o0).a();
                    ((api.io.sentry.Baggage) self).x(o0);
                    o0 = ((api.io.sentry.SentryOptions) arg4).getRelease();
                    ((api.io.sentry.Baggage) self).y(o0);
                    arg4 = ((api.io.sentry.SentryOptions) arg4).getEnvironment();
                    ((api.io.sentry.Baggage) self).w(arg4);
                    iA4 = 0;
                    arg4 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.io.sentry.Baggage.k(arg2);
                    block = 3; continue;
                case 2:
                    arg2 = arg4;
                case 3:
                    ((api.io.sentry.Baggage) self).E(arg2);
                    arg2 = ((api.io.sentry.ITransaction) arg1).w();
                    iA2 = api.io.sentry.Baggage.q(arg2);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg4 = ((api.io.sentry.ITransaction) arg1).getName();
                case 5:
                    ((api.io.sentry.Baggage) self).D(arg4);
                    if (arg3 == null) { block = 8; continue; }
                case 6:
                    arg1 = api.io.sentry.protocol.SentryId.i;
                    iA1 = ((api.io.sentry.protocol.SentryId) arg1).$equals(arg3);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.io.sentry.protocol.SentryId) arg3).$toString();
                    ((api.io.sentry.Baggage) self).z(arg1);
                case 8:
                    arg1 = api.io.sentry.Baggage.s(arg5);
                    arg1 = api.io.sentry.Baggage.t(arg1);
                    ((api.io.sentry.Baggage) self).A(arg1);
                    arg1 = api.io.sentry.Baggage.u(arg5);
                    arg1 = api.io.sentry.util.StringUtils.h(arg1);
                    ((api.io.sentry.Baggage) self).B(arg1);
                    return;
            }
        }
    }

    /** H()Lio/sentry/V2; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Baggage) self).l();
                    o1 = ((api.io.sentry.Baggage) self).g();
                    o4 = ((api.io.sentry.Baggage) self).e();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (o4 == null) { block = 6; continue; }
                case 2:
                    o13 = api.io.sentry.TraceContext.$allocate();
                    o3 = api.io.sentry.protocol.SentryId.$allocate();
                    ((api.io.sentry.protocol.SentryId) o3).$init(o0);
                    o5 = ((api.io.sentry.Baggage) self).f();
                    o6 = ((api.io.sentry.Baggage) self).d();
                    o7 = ((api.io.sentry.Baggage) self).o();
                    o8 = ((api.io.sentry.Baggage) self).p();
                    o9 = ((api.io.sentry.Baggage) self).m();
                    o10 = ((api.io.sentry.Baggage) self).h();
                    o11 = ((api.io.sentry.Baggage) self).j();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o12 = o2;
                    block = 5; continue;
                case 4:
                    o0 = api.io.sentry.protocol.SentryId.$allocate();
                    ((api.io.sentry.protocol.SentryId) o0).$init(o1);
                    o12 = o0;
                case 5:
                    o2 = o13;
                    ((api.io.sentry.TraceContext) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    o0 = ((api.io.sentry.Baggage) self).n();
                    ((api.io.sentry.TraceContext) o13).b(o0);
                    return o13;
                case 6:
                    return o2;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.Baggage) self).c = i0;
        return;
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.Baggage) self).a;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-environment";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-public_key";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-release";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-replay_id";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-sample_rate";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** i()Ljava/lang/Double; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Baggage) self).h();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        l2 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                        i4 = 0;
                        o4 = null;
                        i0 = api.io.sentry.util.SampleRateUtils.e(o0, i4);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-sampled";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-trace_id";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-transaction";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** n()Ljava/util/Map; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    o1 = ((api.io.sentry.Baggage) self).a;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = api.io.sentry.Baggage$a.a;
                    i4 = ((api.java.util.List) o4).contains(o3);
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    if (o2 == null) { block = 1; continue; }
                case 4:
                    o4 = "sentry-";
                    o5 = "";
                    o3 = ((api.java.lang.String) o3).replaceFirst(o4, o5);
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-user_id";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** p()Ljava/lang/String; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sentry-user_segment";
        o0 = ((api.io.sentry.Baggage) self).c(o0);
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.Baggage) self).c;
        return i0;
    }

    /** v(Ljava/lang/String;Ljava/lang/String;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.Baggage) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.Baggage) self).a;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** w(Ljava/lang/String;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-environment";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** x(Ljava/lang/String;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-public_key";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** y(Ljava/lang/String;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-release";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }

    /** z(Ljava/lang/String;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sentry-replay_id";
        ((api.io.sentry.Baggage) self).v(o0, arg1);
        return;
    }
}
