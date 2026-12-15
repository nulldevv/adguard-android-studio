package lowered.io.sentry.profilemeasurements;

/** ProfileMeasurementValue.java (io.sentry.profilemeasurements.b) */
public final class ProfileMeasurementValue {
    /** Ljava/util/Map; */
    public Object e;
    public String i;
    public double j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        l0 = 0L;
        o0 = api.java.lang.Long.valueOf(l0);
        i1 = 0;
        o1 = null;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/lang/Long;Ljava/lang/Number;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        long lA1 = 0L;
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.java.lang.Long) arg1).$toString();
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).i = arg1;
        lA1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg2).doubleValue());
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).j = Double.longBitsToDouble(lA1);
        return;
    }

    /** a(Lio/sentry/profilemeasurements/b;D)D */
    public static double a(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) arg1).j = Double.longBitsToDouble(bits1);
        return Double.longBitsToDouble(bits1);
    }

    /** b(Lio/sentry/profilemeasurements/b;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) arg1).i = arg2;
        return arg2;
    }

    /** c(Ljava/util/Map;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).e = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.profilemeasurements.ProfileMeasurementValue.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.profilemeasurements.ProfileMeasurementValue.class);
                    o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).e;
                    o3 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).i;
                    o3 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) arg1).i;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    l2 = Double.doubleToRawLongBits(((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).j);
                    l4 = Double.doubleToRawLongBits(((api.io.sentry.profilemeasurements.ProfileMeasurementValue) arg1).j);
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
                case 11:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l2 = 0L;
        o0 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).e;
        o1 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).i;
        l2 = Double.doubleToRawLongBits(((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).j);
        o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "value";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).j);
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "elapsed_since_start_ns";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).e;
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
                    o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurementValue) self).e;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
