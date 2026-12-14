package lowered.io.sentry.profilemeasurements;

/** io.sentry.profilemeasurements.a$a */
public final class a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.profilemeasurements.a$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/profilemeasurements/a; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.profilemeasurements.a.$allocate();
                    ((api.io.sentry.profilemeasurements.a) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 11; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    o3 = "values";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 3:
                    o3 = "unit";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 7; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 6:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 7:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 8:
                    api.io.sentry.profilemeasurements.a.a(o0, o2);
                    block = 1; continue;
                case 9:
                    o2 = api.io.sentry.profilemeasurements.b$a.$allocate();
                    ((api.io.sentry.profilemeasurements.b$a) o2).$init();
                    o2 = ((api.io.sentry.M0) arg1).H0(arg2, o2);
                    if (o2 == null) { block = 1; continue; }
                case 10:
                    api.io.sentry.profilemeasurements.a.b(o0, o2);
                    block = 1; continue;
                case 11:
                    ((api.io.sentry.profilemeasurements.a) o0).c(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
