package lowered.io.sentry;

/** io.sentry.m$b */
public final class m$b {
    /** Lio/sentry/m; */
    public Object e;

    /** <init>(Lio/sentry/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.m$b) self).e = arg1;
        ((api.java.util.TimerTask) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = ((api.io.sentry.m$b) self).e;
                    l2 = api.io.sentry.m.g(o2);
                    l2 = l0 - l2;
                    l4 = 10L;
                    i2 = Long.compare(l2, l4);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.io.sentry.m$b) self).e;
                    api.io.sentry.m.h(o2, l0);
                    o0 = api.io.sentry.S0.$allocate();
                    ((api.io.sentry.S0) o0).$init();
                    o1 = ((api.io.sentry.m$b) self).e;
                    o1 = api.io.sentry.m.f(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.U.class);
                    ((api.io.sentry.U) o2).c(o0);
                    block = 3; continue;
                case 5:
                    o1 = ((api.io.sentry.m$b) self).e;
                    o1 = api.io.sentry.m.i(o1);
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    ((api.java.util.List) o2).add(o0);
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }
}
