package lowered.io.sentry.protocol;

/** io.sentry.protocol.d$a */
public final class d$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.d$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/d; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.d.$allocate();
                    ((api.io.sentry.protocol.d) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 9; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    o3 = "images";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 8; continue; }
                case 3:
                    o3 = "sdk_info";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 7; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 6:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 7:
                    o2 = api.io.sentry.protocol.o$a.$allocate();
                    ((api.io.sentry.protocol.o$a) o2).$init();
                    o2 = ((api.io.sentry.M0) arg1).q0(arg2, o2);
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.protocol.o.class);
                    api.io.sentry.protocol.d.a(o0, o2);
                    block = 1; continue;
                case 8:
                    o2 = api.io.sentry.protocol.DebugImage$a.$allocate();
                    ((api.io.sentry.protocol.DebugImage$a) o2).$init();
                    o2 = ((api.io.sentry.M0) arg1).H0(arg2, o2);
                    api.io.sentry.protocol.d.b(o0, o2);
                    block = 1; continue;
                case 9:
                    ((api.io.sentry.M0) arg1).k();
                    ((api.io.sentry.protocol.d) o0).e(o1);
                    return o0;
            }
        }
    }
}
