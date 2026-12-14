package io.sentry.rrweb;

/** RRWebIncrementalSnapshotEvent.java */
public final class d$a {
    public d$a() {}

    public boolean a(io.sentry.rrweb.d item, String text, io.sentry.M0 item2, io.sentry.ILogger iLogger) {
        boolean flag = text.equals((Object) "source");
        if (!flag) {
            return false;
        }
        io.sentry.rrweb.d$b$a item3 = new io.sentry.rrweb.d$b$a();
        Object object = item2.p0(iLogger, (io.sentry.h0) item3);
        io.sentry.rrweb.d$b item4 = (io.sentry.rrweb.d$b) object;
        Object object2 = io.sentry.util.p.c((Object) item4, "");
        io.sentry.rrweb.d$b item5 = (io.sentry.rrweb.d$b) object2;
        io.sentry.rrweb.d.h(item, item5);
        return true;
    }
}
