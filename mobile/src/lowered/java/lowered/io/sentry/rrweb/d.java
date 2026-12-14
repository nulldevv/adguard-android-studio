package lowered.io.sentry.rrweb;

/** io.sentry.rrweb.d */
public final class d {
    /** Lio/sentry/rrweb/d$b; */
    public Object j;

    /** <init>(Lio/sentry/rrweb/d$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.c.IncrementalSnapshot;
        ((api.io.sentry.rrweb.b) self).$init(o0);
        ((api.io.sentry.rrweb.d) self).j = arg1;
        return;
    }

    /** g(Lio/sentry/rrweb/d;)Lio/sentry/rrweb/d$b; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.d) arg1).j;
        return arg1;
    }

    /** h(Lio/sentry/rrweb/d;Lio/sentry/rrweb/d$b;)Lio/sentry/rrweb/d$b; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.d) arg1).j = arg2;
        return arg2;
    }
}
