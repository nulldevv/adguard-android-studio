package lowered.io.sentry.protocol;

/** io.sentry.protocol.s$a */
public final class s$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.s$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/s; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                case 1:
                    o3 = ((api.io.sentry.M0) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o3 != o4) { block = 9; continue; }
                case 2:
                    o3 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    o4 = "name";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 8; continue; }
                case 3:
                    o4 = "version";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 7; continue; }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                case 6:
                    ((api.io.sentry.M0) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 7:
                    o1 = ((api.io.sentry.M0) arg1).s();
                    block = 1; continue;
                case 8:
                    o0 = ((api.io.sentry.M0) arg1).s();
                    block = 1; continue;
                case 9:
                    ((api.io.sentry.M0) arg1).k();
                    if (o0 == null) { block = 13; continue; }
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    arg1 = api.io.sentry.protocol.s.$allocate();
                    ((api.io.sentry.protocol.s) arg1).$init(o0, o1);
                    ((api.io.sentry.protocol.s) arg1).a(o2);
                    return arg1;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Missing required field \"version\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o1 = api.io.sentry.h2.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o1, o0, arg1);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Missing required field \"name\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o1 = api.io.sentry.h2.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o1, o0, arg1);
                    throw (Throwable) arg1;
            }
        }
    }
}
