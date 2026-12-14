package lowered.io.sentry;

/** io.sentry.d2 */
public final class d2 {
    /** Ljava/time/Instant; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.Instant.now();
        ((api.io.sentry.d2) self).$init(o0);
        return;
    }

    /** <init>(Ljava/time/Instant;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.z1) self).$init();
        ((api.io.sentry.d2) self).e = arg1;
        return;
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.io.sentry.d2) self).e;
        l0 = ((api.java.time.Instant) o0).getEpochSecond();
        l0 = api.io.sentry.j.m(l0);
        o2 = ((api.io.sentry.d2) self).e;
        i2 = ((api.java.time.Instant) o2).getNano();
        l2 = (long) i2;
        l0 = l0 + l2;
        return l0;
    }
}
