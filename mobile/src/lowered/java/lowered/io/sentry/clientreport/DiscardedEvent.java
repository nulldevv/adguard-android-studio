package lowered.io.sentry.clientreport;

/** DiscardedEvent.java (io.sentry.clientreport.g) */
public final class DiscardedEvent {
    public String e;
    public String i;
    /** Ljava/lang/Long; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.clientreport.DiscardedEvent) self).e = arg1;
        ((api.io.sentry.clientreport.DiscardedEvent) self).i = arg2;
        ((api.io.sentry.clientreport.DiscardedEvent) self).j = arg3;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.clientreport.DiscardedEvent) self).i;
        return o0;
    }

    /** b()Ljava/lang/Long; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.clientreport.DiscardedEvent) self).j;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.clientreport.DiscardedEvent) self).e;
        return o0;
    }

    /** d(Ljava/util/Map;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.clientreport.DiscardedEvent) self).k = arg1;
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
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = "reason";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.clientreport.DiscardedEvent) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "category";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.clientreport.DiscardedEvent) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "quantity";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.clientreport.DiscardedEvent) self).j;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                    o0 = ((api.io.sentry.clientreport.DiscardedEvent) self).k;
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
                    o2 = ((api.io.sentry.clientreport.DiscardedEvent) self).k;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "DiscardedEvent{reason=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.clientreport.DiscardedEvent) self).e;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 39;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o2 = ", category=\'";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.io.sentry.clientreport.DiscardedEvent) self).i;
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ", quantity=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.clientreport.DiscardedEvent) self).j;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
