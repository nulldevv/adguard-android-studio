package lowered.io.sentry.rrweb;

/** RRWebMetaEvent.java (io.sentry.rrweb.g$a) */
public final class RRWebMetaEvent$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.RRWebMetaEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/rrweb/g; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebMetaEvent.$allocate();
                    ((api.io.sentry.rrweb.RRWebMetaEvent) o0).$init();
                    o1 = api.io.sentry.rrweb.RRWebEvent$a.$allocate();
                    ((api.io.sentry.rrweb.RRWebEvent$a) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o3 != o4) { block = 8; continue; }
                case 2:
                    o3 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    o4 = "data";
                    i4 = ((api.java.lang.String) o3).$equals(o4);
                    if (i4 != 0) { block = 7; continue; }
                case 3:
                    i4 = ((api.io.sentry.rrweb.RRWebEvent$a) o1).a(o0, o3, arg1, arg2);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                case 6:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 7:
                    ((api.io.sentry.rrweb.RRWebMetaEvent$a) self).c(o0, arg1, arg2);
                    block = 1; continue;
                case 8:
                    ((api.io.sentry.rrweb.RRWebMetaEvent) o0).m(o2);
                    ((api.io.sentry.ObjectReader) arg1).k();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/rrweb/g;Lio/sentry/M0;Lio/sentry/ILogger;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg2).m();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.io.sentry.ObjectReader) arg2).peek();
                    o2 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o1 != o2) { block = 28; continue; }
                case 2:
                    o1 = ((api.io.sentry.ObjectReader) arg2).a0();
                    ((api.java.lang.String) o1).$hashCode();
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    switch (i2) {
                        case -1221029593: block = 10; continue;
                        case 3211051: block = 7; continue;
                        case 113126854: block = 4; continue;
                    }
                case 3:
                    block = 13; continue;
                case 4:
                    o2 = "width";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i4 = 2;
                    block = 13; continue;
                case 7:
                    o2 = "href";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i4 = 1;
                    block = 13; continue;
                case 10:
                    o2 = "height";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i4 = i3;
                case 13:
                    switch (i4) {
                        case 0: block = 24; continue;
                        case 1: block = 21; continue;
                        case 2: block = 17; continue;
                    }
                case 14:
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 16:
                    ((api.io.sentry.ObjectReader) arg2).T(arg3, o0, o1);
                    block = 1; continue;
                case 17:
                    o1 = ((api.io.sentry.ObjectReader) arg2).z();
                    if (o1 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 20:
                    api.io.sentry.rrweb.RRWebMetaEvent.i(arg1, i3);
                    block = 1; continue;
                case 21:
                    o1 = ((api.io.sentry.ObjectReader) arg2).P();
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    o1 = "";
                case 23:
                    api.io.sentry.rrweb.RRWebMetaEvent.g(arg1, o1);
                    block = 1; continue;
                case 24:
                    o1 = ((api.io.sentry.ObjectReader) arg2).z();
                    if (o1 != null) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                case 27:
                    api.io.sentry.rrweb.RRWebMetaEvent.h(arg1, i3);
                    block = 1; continue;
                case 28:
                    ((api.io.sentry.rrweb.RRWebMetaEvent) arg1).k(o0);
                    ((api.io.sentry.ObjectReader) arg2).k();
                    return;
            }
        }
    }
}
