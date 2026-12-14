package lowered.io.sentry;

/** io.sentry.D2$b */
public final class D2$b {
    /** Lio/sentry/D2; */
    public Object e;

    /** <init>(Lio/sentry/D2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.D2$b) self).e = arg1;
        ((api.java.util.TimerTask) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.D2$b) self).e;
        api.io.sentry.D2.E(o0);
        return;
    }
}
