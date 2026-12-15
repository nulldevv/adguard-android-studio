package lowered.io.sentry;

/** NoOpSpan.java (io.sentry.H0) */
public final class NoOpSpan {
    /** Lio/sentry/H0; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.NoOpSpan.$allocate();
        ((api.io.sentry.NoOpSpan) o0).$init();
        api.io.sentry.NoOpSpan.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** y()Lio/sentry/H0; */
    public static Object y() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.NoOpSpan.a;
        return o0;
    }

    /** a(Lio/sentry/P2;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        return;
    }

    /** c(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** f(Lio/sentry/z1;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** g(Ljava/lang/Throwable;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** h(Lio/sentry/P2;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        return;
    }

    /** i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.io.sentry.NoOpSpan.y();
        return arg1;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        return;
    }

    /** k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        return;
    }

    /** o(Ljava/lang/String;)Lio/sentry/a0; */
    public static Object o(Object self, Object arg1) throws Throwable {
        arg1 = api.io.sentry.NoOpSpan.y();
        return arg1;
    }

    /** q()Lio/sentry/L2; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        o6 = api.io.sentry.SpanContext.$allocate();
        o1 = api.io.sentry.protocol.SentryId.i;
        o2 = api.io.sentry.SpanId.i;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o3 = "op";
        o0 = o6;
        ((api.io.sentry.SpanContext) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** r()Lio/sentry/P2; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** s()Lio/sentry/z1; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryNanotimeDate.$allocate();
        ((api.io.sentry.SentryNanotimeDate) o0).$init();
        return o0;
    }

    /** t(Ljava/lang/String;Ljava/lang/Number;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** u(Lio/sentry/P2;Lio/sentry/z1;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.io.sentry.NoOpSpan.y();
        return arg1;
    }

    /** x()Lio/sentry/z1; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryNanotimeDate.$allocate();
        ((api.io.sentry.SentryNanotimeDate) o0).$init();
        return o0;
    }
}
