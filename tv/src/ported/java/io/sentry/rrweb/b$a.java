package io.sentry.rrweb;

/** RRWebEvent.java */
public final class b$a {
    public b$a() {}

    public boolean a(io.sentry.rrweb.b item, String text, io.sentry.M0 item2, io.sentry.ILogger iLogger) {
        text.hashCode();
        boolean flag = text.equals((Object) "type");
        if (flag) {
            io.sentry.rrweb.c$a item3 = new io.sentry.rrweb.c$a();
            Object object = item2.p0(iLogger, (io.sentry.h0) item3);
            io.sentry.rrweb.c item4 = (io.sentry.rrweb.c) object;
            Object object2 = io.sentry.util.p.c((Object) item4, "");
            io.sentry.rrweb.c item5 = (io.sentry.rrweb.c) object2;
            io.sentry.rrweb.b.b(item, item5);
            return true;
        }
        boolean flag2 = text.equals((Object) "timestamp");
        if (flag2) {
            long value = item2.x0();
            io.sentry.rrweb.b.d(item, value);
            return true;
        }
        return false;
    }
}
