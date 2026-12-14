package lowered.io.sentry;

/** io.sentry.u1$b */
public final class u1$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/u1;Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.u1.a(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "event_id";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.a(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 2:
                    o0 = "contexts";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.c(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                    o0 = api.io.sentry.u1.l(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "sdk";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.l(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 4:
                    o0 = api.io.sentry.u1.n(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "request";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.n(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 6:
                    o0 = api.io.sentry.u1.p(arg1);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = api.io.sentry.u1.p(arg1);
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = "tags";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.p(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 9:
                    o0 = api.io.sentry.u1.r(arg1);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = "release";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.r(arg1);
                    ((api.io.sentry.N0) o0).c(o1);
                case 11:
                    o0 = api.io.sentry.u1.t(arg1);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = "environment";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.t(arg1);
                    ((api.io.sentry.N0) o0).c(o1);
                case 13:
                    o0 = api.io.sentry.u1.v(arg1);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o0 = "platform";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.v(arg1);
                    ((api.io.sentry.N0) o0).c(o1);
                case 15:
                    o0 = api.io.sentry.u1.x(arg1);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o0 = "user";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.x(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 17:
                    o0 = api.io.sentry.u1.z(arg1);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o0 = "server_name";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.z(arg1);
                    ((api.io.sentry.N0) o0).c(o1);
                case 19:
                    o0 = api.io.sentry.u1.d(arg1);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o0 = "dist";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.d(arg1);
                    ((api.io.sentry.N0) o0).c(o1);
                case 21:
                    o0 = api.io.sentry.u1.f(arg1);
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o0 = api.io.sentry.u1.f(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    o0 = "breadcrumbs";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.f(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 24:
                    o0 = api.io.sentry.u1.h(arg1);
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o0 = "debug_meta";
                    o0 = ((api.io.sentry.N0) arg2).n(o0);
                    o1 = api.io.sentry.u1.h(arg1);
                    ((api.io.sentry.N0) o0).g(arg3, o1);
                case 26:
                    o0 = api.io.sentry.u1.j(arg1);
                    if (o0 == null) { block = 29; continue; }
                case 27:
                    o0 = api.io.sentry.u1.j(arg1);
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    o0 = "extra";
                    arg2 = ((api.io.sentry.N0) arg2).n(o0);
                    arg1 = api.io.sentry.u1.j(arg1);
                    ((api.io.sentry.N0) arg2).g(arg3, arg1);
                case 29:
                    return;
            }
        }
    }
}
