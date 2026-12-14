package lowered.io.sentry;

/** io.sentry.V2$c$a */
public final class V2$c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.V2$c$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/V2$c; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                case 1:
                    o4 = ((api.io.sentry.M0) arg1).peek();
                    o5 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o4 != o5) { block = 9; continue; }
                case 2:
                    o4 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o4).$hashCode();
                    o5 = "id";
                    i5 = ((api.java.lang.String) o4).$equals(o5);
                    if (i5 != 0) { block = 8; continue; }
                case 3:
                    o5 = "segment";
                    i5 = ((api.java.lang.String) o4).$equals(o5);
                    if (i5 != 0) { block = 7; continue; }
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o3).$init();
                case 6:
                    ((api.io.sentry.M0) arg1).T(arg2, o3, o4);
                    block = 1; continue;
                case 7:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    block = 1; continue;
                case 8:
                    o1 = ((api.io.sentry.M0) arg1).P();
                    block = 1; continue;
                case 9:
                    arg2 = api.io.sentry.V2$c.$allocate();
                    ((api.io.sentry.V2$c) arg2).$init(o1, o2, o0);
                    ((api.io.sentry.V2$c) arg2).c(o3);
                    ((api.io.sentry.M0) arg1).k();
                    return arg2;
            }
        }
    }
}
