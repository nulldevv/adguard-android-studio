package lowered.io.sentry.profilemeasurements;

/** ProfileMeasurement.java (io.sentry.profilemeasurements.a) */
public final class ProfileMeasurement {
    /** Ljava/util/Map; */
    public Object e;
    public String i;
    /** Ljava/util/Collection; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = "unknown";
        ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).$init(o1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Collection;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).i = arg1;
        ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).j = arg2;
        return;
    }

    /** a(Lio/sentry/profilemeasurements/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.profilemeasurements.ProfileMeasurement) arg1).i = arg2;
        return arg2;
    }

    /** b(Lio/sentry/profilemeasurements/a;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.profilemeasurements.ProfileMeasurement) arg1).j = arg2;
        return arg2;
    }

    /** c(Ljava/util/Map;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).e = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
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
                    o3 = api.io.sentry.profilemeasurements.ProfileMeasurement.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.profilemeasurements.ProfileMeasurement.class);
                    o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).e;
                    o3 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).i;
                    o3 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) arg1).i;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = api.java.util.ArrayList.$allocate();
                    o3 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).j;
                    ((api.java.util.ArrayList) o2).$init(o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    arg1 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) arg1).j;
                    ((api.java.util.ArrayList) o3).$init(arg1);
                    iA1 = ((api.java.util.ArrayList) o2).$equals(o3);
                    if (iA1 == 0) { block = 9; continue; }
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
        o0 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).e;
        o1 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).i;
        o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).j;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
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
                    o0 = "unit";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "values";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).j;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).e;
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
                    o2 = ((api.io.sentry.profilemeasurements.ProfileMeasurement) self).e;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
