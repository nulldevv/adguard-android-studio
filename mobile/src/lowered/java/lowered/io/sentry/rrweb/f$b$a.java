package lowered.io.sentry.rrweb;

/** io.sentry.rrweb.f$b$a */
public final class f$b$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.f$b$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/f$b; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.rrweb.f$b.$allocate();
                    ((api.io.sentry.rrweb.f$b) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.io.sentry.M0) arg1).peek();
                    o3 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o2 != o3) { block = 24; continue; }
                case 2:
                    o2 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o2).$hashCode();
                    i3 = ((api.java.lang.String) o2).$hashCode();
                    i4 = -1;
                    switch (i3) {
                        case 120: block = 13; continue;
                        case 121: block = 10; continue;
                        case 3355: block = 7; continue;
                        case 665490880: block = 4; continue;
                    }
                case 3:
                    block = 16; continue;
                case 4:
                    o3 = "timeOffset";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    i4 = 3;
                    block = 16; continue;
                case 7:
                    o3 = "id";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    i4 = 2;
                    block = 16; continue;
                case 10:
                    o3 = "y";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    i4 = 1;
                    block = 16; continue;
                case 13:
                    o3 = "x";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i4 = 0;
                    o4 = null;
                case 16:
                    switch (i4) {
                        case 0: block = 23; continue;
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 20; continue;
                    }
                case 17:
                    if (o1 != null) { block = 19; continue; }
                case 18:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 19:
                    ((api.io.sentry.M0) arg1).T(arg2, o1, o2);
                    block = 1; continue;
                case 20:
                    l2 = ((api.io.sentry.M0) arg1).B0();
                    api.io.sentry.rrweb.f$b.d(o0, l2);
                    block = 1; continue;
                case 21:
                    i2 = ((api.io.sentry.M0) arg1).e0();
                    api.io.sentry.rrweb.f$b.a(o0, i2);
                    block = 1; continue;
                case 22:
                    i2 = Float.floatToRawIntBits(((api.io.sentry.M0) arg1).M());
                    api.io.sentry.rrweb.f$b.c(o0, Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 23:
                    i2 = Float.floatToRawIntBits(((api.io.sentry.M0) arg1).M());
                    api.io.sentry.rrweb.f$b.b(o0, Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 24:
                    ((api.io.sentry.rrweb.f$b) o0).h(o1);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }
}
