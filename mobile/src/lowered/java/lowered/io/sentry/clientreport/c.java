package lowered.io.sentry.clientreport;

/** io.sentry.clientreport.c */
public final class c {
    /** Ljava/util/Date; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;

    /** <init>(Ljava/util/Date;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.clientreport.c) self).e = arg1;
        ((api.io.sentry.clientreport.c) self).i = arg2;
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.clientreport.c) self).i;
        return o0;
    }

    /** b(Ljava/util/Map;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.clientreport.c) self).j = arg1;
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
                    ((api.io.sentry.N0) arg1).m();
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.clientreport.c) self).e;
                    o1 = api.io.sentry.j.g(o1);
                    ((api.io.sentry.N0) o0).c(o1);
                    o0 = "discarded_events";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.clientreport.c) self).i;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.clientreport.c) self).j;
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
                    o2 = ((api.io.sentry.clientreport.c) self).j;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.N0) arg1).n(o1);
                    ((api.io.sentry.N0) o1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.N0) arg1).k();
                    return;
            }
        }
    }
}
