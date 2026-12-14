package lowered.io.sentry.rrweb;

/** io.sentry.rrweb.a$a */
public final class a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.a$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/a; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg1).m();
                    o0 = api.io.sentry.rrweb.a.$allocate();
                    ((api.io.sentry.rrweb.a) o0).$init();
                    o1 = api.io.sentry.rrweb.b$a.$allocate();
                    ((api.io.sentry.rrweb.b$a) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.io.sentry.M0) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o3 != o4) { block = 8; continue; }
                case 2:
                    o3 = ((api.io.sentry.M0) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    o4 = "data";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 7; continue; }
                case 3:
                    i4 = ((api.io.sentry.rrweb.b$a) o1).a(o0, o3, arg1, arg2);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                case 6:
                    ((api.io.sentry.M0) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 7:
                    ((api.io.sentry.rrweb.a$a) self).c(o0, arg1, arg2);
                    block = 1; continue;
                case 8:
                    ((api.io.sentry.rrweb.a) o0).z(o2);
                    ((api.io.sentry.M0) arg1).k();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/rrweb/a;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.M0) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o1 != o2) { block = 11; continue; }
                case 2:
                    o1 = ((api.io.sentry.M0) arg2).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    o2 = "payload";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 10; continue; }
                case 3:
                    o2 = "tag";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 6:
                    ((api.io.sentry.M0) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 7:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = "";
                case 9:
                    api.io.sentry.rrweb.a.g(arg1, o1);
                    block = 1; continue;
                case 10:
                    ((api.io.sentry.rrweb.a$a) self).d(arg1, arg2, arg3);
                    block = 1; continue;
                case 11:
                    ((api.io.sentry.rrweb.a) arg1).v(o0);
                    ((api.io.sentry.M0) arg2).k();
                    return;
            }
        }
    }

    /** d(Lio/sentry/rrweb/a;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.M0) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.M0) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.b.NAME;
                    if (o1 != o2) { block = 35; continue; }
                case 2:
                    o1 = ((api.io.sentry.M0) arg2).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    switch (i2) {
                        case 3076010: block = 19; continue;
                        case 3575610: block = 16; continue;
                        case 50511102: block = 13; continue;
                        case 55126294: block = 10; continue;
                        case 102865796: block = 7; continue;
                        case 954925063: block = 4; continue;
                    }
                case 3:
                    block = 22; continue;
                case 4:
                    o2 = "message";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 22; continue;
                case 6:
                    i4 = 5;
                    block = 22; continue;
                case 7:
                    o2 = "level";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 22; continue;
                case 9:
                    i4 = 4;
                    block = 22; continue;
                case 10:
                    o2 = "timestamp";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    i4 = 3;
                    block = 22; continue;
                case 13:
                    o2 = "category";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    i4 = 2;
                    block = 22; continue;
                case 16:
                    o2 = "type";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 22; continue;
                case 18:
                    i4 = 1;
                    block = 22; continue;
                case 19:
                    o2 = "data";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i4 = i3;
                case 22:
                    switch (i4) {
                        case 0: block = 33; continue;
                        case 1: block = 32; continue;
                        case 2: block = 31; continue;
                        case 3: block = 30; continue;
                        case 4: block = 27; continue;
                        case 5: block = 26; continue;
                    }
                case 23:
                    if (o0 != null) { block = 25; continue; }
                case 24:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 25:
                    ((api.io.sentry.M0) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 26:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    api.io.sentry.rrweb.a.k(arg1, o1);
                    block = 1; continue;
                case 27:
                    try {
                        o1 = api.io.sentry.h2$a.$allocate();
                        ((api.io.sentry.h2$a) o1).$init();
                        o1 = ((api.io.sentry.h2$a) o1).b(arg2, arg3);
                        api.io.sentry.rrweb.a.l(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    block = 1; continue;
                case 29:
                    o1 = caughtError;
                    o2 = api.io.sentry.h2.DEBUG;
                    o4 = "Error when deserializing SentryLevel";
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) arg3).a(o2, o1, o4, o3);
                    block = 1; continue;
                case 30:
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.M0) arg2).O());
                    api.io.sentry.rrweb.a.i(arg1, Double.longBitsToDouble(l1));
                    block = 1; continue;
                case 31:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    api.io.sentry.rrweb.a.j(arg1, o1);
                    block = 1; continue;
                case 32:
                    o1 = ((api.io.sentry.M0) arg2).P();
                    api.io.sentry.rrweb.a.h(arg1, o1);
                    block = 1; continue;
                case 33:
                    o1 = ((api.io.sentry.M0) arg2).y0();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o1 = api.io.sentry.util.b.d(o1);
                    if (o1 == null) { block = 1; continue; }
                case 34:
                    api.io.sentry.rrweb.a.m(arg1, o1);
                    block = 1; continue;
                case 35:
                    ((api.io.sentry.rrweb.a) arg1).y(o0);
                    ((api.io.sentry.M0) arg2).k();
                    return;
            }
        }
    }
}
