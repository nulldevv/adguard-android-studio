package lowered.io.sentry;

/** io.sentry.D2$a */
public final class D2$a {
    /** Lio/sentry/D2; */
    public Object e;

    /** <init>(Lio/sentry/D2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.D2$a) self).e = arg1;
        ((api.java.util.TimerTask) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.D2$a) self).e;
        api.io.sentry.D2.D(o0);
        return;
    }
}
