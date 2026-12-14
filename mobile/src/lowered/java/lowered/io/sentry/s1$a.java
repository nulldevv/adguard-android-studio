package lowered.io.sentry;

/** io.sentry.s1$a */
public final class s1$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.s1$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/s1; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.s1.$allocate();
                    ((api.io.sentry.s1) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 43; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case -566246656: block = 22; continue;
                        case -450071601: block = 19; continue;
                        case -116896685: block = 16; continue;
                        case -69617820: block = 13; continue;
                        case 1583866442: block = 10; continue;
                        case 1653938779: block = 7; continue;
                        case 2140552383: block = 4; continue;
                    }
                case 3:
                    block = 25; continue;
                case 4:
                    o3 = "profile_sample_rate";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 25; continue;
                case 6:
                    i4 = 6;
                    block = 25; continue;
                case 7:
                    o3 = "trace_sample_rate";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 25; continue;
                case 9:
                    i4 = 5;
                    block = 25; continue;
                case 10:
                    o3 = "profiling_traces_hz";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 25; continue;
                case 12:
                    i4 = 4;
                    block = 25; continue;
                case 13:
                    o3 = "profile_sampled";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 25; continue;
                case 15:
                    i4 = 3;
                    block = 25; continue;
                case 16:
                    o3 = "is_profiling_enabled";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 25; continue;
                case 18:
                    i4 = 2;
                    block = 25; continue;
                case 19:
                    o3 = "profiling_traces_dir_path";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 25; continue;
                case 21:
                    i4 = 1;
                    block = 25; continue;
                case 22:
                    o3 = "trace_sampled";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i4 = 0;
                    o4 = null;
                case 25:
                    switch (i4) {
                        case 0: block = 41; continue;
                        case 1: block = 39; continue;
                        case 2: block = 37; continue;
                        case 3: block = 35; continue;
                        case 4: block = 33; continue;
                        case 5: block = 31; continue;
                        case 6: block = 29; continue;
                    }
                case 26:
                    if (o1 != null) { block = 28; continue; }
                case 27:
                    o1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o1).$init();
                case 28:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 29:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    if (o2 == null) { block = 1; continue; }
                case 30:
                    ((api.io.sentry.s1) o0).i = o2;
                    block = 1; continue;
                case 31:
                    o2 = ((api.io.sentry.M0) arg1).Y();
                    if (o2 == null) { block = 1; continue; }
                case 32:
                    ((api.io.sentry.s1) o0).k = o2;
                    block = 1; continue;
                case 33:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    if (o2 == null) { block = 1; continue; }
                case 34:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.io.sentry.s1) o0).n = i2;
                    block = 1; continue;
                case 35:
                    o2 = ((api.io.sentry.M0) arg1).h0();
                    if (o2 == null) { block = 1; continue; }
                case 36:
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    ((api.io.sentry.s1) o0).e = i2;
                    block = 1; continue;
                case 37:
                    o2 = ((api.io.sentry.M0) arg1).h0();
                    if (o2 == null) { block = 1; continue; }
                case 38:
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    ((api.io.sentry.s1) o0).m = i2;
                    block = 1; continue;
                case 39:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    if (o2 == null) { block = 1; continue; }
                case 40:
                    ((api.io.sentry.s1) o0).l = o2;
                    block = 1; continue;
                case 41:
                    o2 = ((api.io.sentry.M0) arg1).h0();
                    if (o2 == null) { block = 1; continue; }
                case 42:
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    ((api.io.sentry.s1) o0).j = i2;
                    block = 1; continue;
                case 43:
                    ((api.io.sentry.s1) o0).h(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
