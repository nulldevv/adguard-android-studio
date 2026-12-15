package lowered.io.sentry.protocol;

/** MeasurementValue.java (io.sentry.protocol.h) */
public final class MeasurementValue {
    /** Ljava/lang/Number; */
    public Object e;
    public String i;
    /** Ljava/util/Map; */
    public Object j;

    /** <init>(Ljava/lang/Number;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.protocol.MeasurementValue) self).e = arg1;
        ((api.io.sentry.protocol.MeasurementValue) self).i = arg2;
        return;
    }

    /** a(Ljava/util/Map;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.MeasurementValue) self).j = arg1;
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
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "value";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.MeasurementValue) self).e;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                    o0 = ((api.io.sentry.protocol.MeasurementValue) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "unit";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.MeasurementValue) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.MeasurementValue) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.MeasurementValue) self).j;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 4; continue;
                case 6:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
