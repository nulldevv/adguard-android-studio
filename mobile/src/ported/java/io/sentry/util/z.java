package io.sentry.util;

/** TracingUtils.java */
public final class z {
    public z() {}

    public static void a(io.sentry.q2 item, io.sentry.V item2, io.sentry.X0 item3) {
        io.sentry.util.z.d(item, item2, item3);
    }

    public static void b(io.sentry.V item, io.sentry.X0 item2) {
        io.sentry.util.z.e(item, item2);
    }

    public static void c(io.sentry.V item) {
        io.sentry.util.z.f(item);
    }

    public static void d(io.sentry.q2 item, io.sentry.V item2, io.sentry.X0 item3) {
        io.sentry.d item4 = item3.b();
        if (item4 != null) {
            boolean flag = item4.r();
            if (!flag) {
                return;
            }
            item4.F(item2, item);
            item4.a();
            return;
        }
        io.sentry.ILogger iLogger = item.getLogger();
        io.sentry.d item5 = new io.sentry.d(iLogger);
        item3.g(item5);
        boolean flag2 = item5.r();
        if (!flag2) {
            return;
        }
        item5.F(item2, item);
        item5.a();
    }

    public static void e(io.sentry.V item, io.sentry.X0 item2) {
        io.sentry.X0 item3 = new io.sentry.X0();
        item.D(item3);
    }

    public static void f(io.sentry.V item) {
        io.sentry.util.y item2 = new io.sentry.util.y(item);
        item.u((io.sentry.e1$a) item2);
    }

    public static io.sentry.X0 g(io.sentry.V item, io.sentry.q2 item2) {
        io.sentry.util.w item3 = new io.sentry.util.w(item2, item);
        return item.u((io.sentry.e1$a) item3);
    }

    public static void h(io.sentry.O item) {
        io.sentry.util.x item2 = new io.sentry.util.x();
        item.s((io.sentry.f1) item2);
    }
}
