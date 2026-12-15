package lowered.io.sentry;

/** SentryAppStartProfilingOptions.java (io.sentry.s1) */
public final class SentryAppStartProfilingOptions {
    public boolean e;
    /** Ljava/lang/Double; */
    public Object i;
    public boolean j;
    /** Ljava/lang/Double; */
    public Object k;
    public String l;
    public boolean m;
    public int n;
    /** Ljava/util/Map; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).j = i0;
        i1 = 0;
        o1 = null;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).k = o1;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).e = i0;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).i = o1;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).l = o1;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).m = i0;
        ((api.io.sentry.SentryAppStartProfilingOptions) self).n = i0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/X2;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.TracesSamplingDecision) arg2).d();
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).j = i0;
        o0 = ((api.io.sentry.TracesSamplingDecision) arg2).c();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).k = o0;
        o0 = ((api.io.sentry.TracesSamplingDecision) arg2).b();
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).e = i0;
        arg2 = ((api.io.sentry.TracesSamplingDecision) arg2).a();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).i = arg2;
        arg2 = ((api.io.sentry.SentryOptions) arg1).getProfilingTracesDirPath();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).l = arg2;
        iA2 = ((api.io.sentry.SentryOptions) arg1).isProfilingEnabled();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).m = iA2;
        iA1 = ((api.io.sentry.SentryOptions) arg1).getProfilingTracesHz();
        ((api.io.sentry.SentryAppStartProfilingOptions) self).n = iA1;
        return;
    }

    /** a()Ljava/lang/Double; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).i;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).l;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).n;
        return i0;
    }

    /** d()Ljava/lang/Double; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).k;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).e;
        return i0;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).m;
        return i0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).j;
        return i0;
    }

    /** h(Ljava/util/Map;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryAppStartProfilingOptions) self).o = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "profile_sampled";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).e;
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "profile_sample_rate";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "trace_sampled";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).j;
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "trace_sample_rate";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).k;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "profiling_traces_dir_path";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "is_profiling_enabled";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).m;
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "profiling_traces_hz";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.SentryAppStartProfilingOptions) self).n;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.SentryAppStartProfilingOptions) self).o;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.SentryAppStartProfilingOptions) self).o;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
