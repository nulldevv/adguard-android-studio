package lowered.io.sentry.internal.modules;

/** io.sentry.internal.modules.a */
public final class a {
    /** Ljava/util/List; */
    public Object d;

    /** <init>(Ljava/util/List;Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.internal.modules.d) self).$init(arg2);
        ((api.io.sentry.internal.modules.a) self).d = arg1;
        return;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    o1 = ((api.io.sentry.internal.modules.a) self).d;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.internal.modules.b.class);
                    o2 = ((api.io.sentry.internal.modules.b) o2).a();
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.TreeMap) o0).putAll(o2);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }
}
