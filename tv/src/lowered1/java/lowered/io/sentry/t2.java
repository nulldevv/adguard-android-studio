package lowered.io.sentry;

/** io.sentry.t2 */
public final class t2 {
    public String e;
    public String i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "java.version";
        o0 = api.java.lang.System.getProperty(o0);
        o1 = "java.vendor";
        o1 = api.java.lang.System.getProperty(o1);
        ((api.io.sentry.t2) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.t2) self).e = arg1;
        ((api.io.sentry.t2) self).i = arg2;
        return;
    }

    /** a(Lio/sentry/u1;)Lio/sentry/u1; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.u1) arg1).C();
                    o0 = ((api.io.sentry.protocol.c) o0).d();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.u1) arg1).C();
                    o1 = api.io.sentry.protocol.t.$allocate();
                    ((api.io.sentry.protocol.t) o1).$init();
                    ((api.io.sentry.protocol.c) o0).l(o1);
                case 2:
                    o0 = ((api.io.sentry.u1) arg1).C();
                    o0 = ((api.io.sentry.protocol.c) o0).d();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.io.sentry.protocol.t) o0).d();
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    o1 = ((api.io.sentry.protocol.t) o0).e();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.io.sentry.t2) self).i;
                    ((api.io.sentry.protocol.t) o0).f(o1);
                    o1 = ((api.io.sentry.t2) self).e;
                    ((api.io.sentry.protocol.t) o0).h(o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.t2) self).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.a2.class);
        return arg1;
    }

    /** m(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.t2) self).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.y.class);
        return arg1;
    }
}
