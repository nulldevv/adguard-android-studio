package lowered.io.sentry.transport;

/** io.sentry.transport.z$a */
public final class z$a {
    /** Lio/sentry/transport/z; */
    public Object e;

    /** <init>(Lio/sentry/transport/z;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.transport.z$a) self).e = arg1;
        ((api.java.util.TimerTask) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.z$a) self).e;
        api.io.sentry.transport.z.m(o0);
        return;
    }
}
