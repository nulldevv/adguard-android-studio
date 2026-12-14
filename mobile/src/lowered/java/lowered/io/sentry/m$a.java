package lowered.io.sentry;

/** io.sentry.m$a */
public final class m$a {
    /** Lio/sentry/m; */
    public Object e;

    /** <init>(Lio/sentry/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.m$a) self).e = arg1;
        ((api.java.util.TimerTask) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.m$a) self).e;
                    o0 = api.io.sentry.m.f(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.U.class);
                    ((api.io.sentry.U) o1).e();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
