package lowered.io.sentry.protocol;

/** io.sentry.protocol.o$a */
public final class o$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.o$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/o; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.o.$allocate();
                    ((api.io.sentry.protocol.o) o0).$init();
                    ((api.io.sentry.M0) arg1).m();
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
                        case 270207856: block = 13; continue;
                        case 696101379: block = 10; continue;
                        case 1111241618: block = 7; continue;
                        case 1111483790: block = 4; continue;
                    }
                case 3:
                    block = 16; continue;
                case 4:
                    o3 = "version_minor";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    i4 = 3;
                    block = 16; continue;
                case 7:
                    o3 = "version_major";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    i4 = 2;
                    block = 16; continue;
                case 10:
                    o3 = "version_patchlevel";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    i4 = 1;
                    block = 16; continue;
                case 13:
                    o3 = "sdk_name";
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
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.o.c(o0, o2);
                    block = 1; continue;
                case 21:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.o.b(o0, o2);
                    block = 1; continue;
                case 22:
                    o2 = ((api.io.sentry.M0) arg1).z();
                    api.io.sentry.protocol.o.d(o0, o2);
                    block = 1; continue;
                case 23:
                    o2 = ((api.io.sentry.M0) arg1).P();
                    api.io.sentry.protocol.o.a(o0, o2);
                    block = 1; continue;
                case 24:
                    ((api.io.sentry.M0) arg1).k();
                    ((api.io.sentry.protocol.o) o0).e(o1);
                    return o0;
            }
        }
    }
}
