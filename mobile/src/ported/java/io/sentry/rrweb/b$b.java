package io.sentry.rrweb;

/** RRWebEvent.java */
public final class b$b {
    public b$b() {}

    public void a(io.sentry.rrweb.b item, io.sentry.N0 item2, io.sentry.ILogger iLogger) {
        io.sentry.N0 item3 = item2.n("type");
        io.sentry.rrweb.c item4 = io.sentry.rrweb.b.a(item);
        item3.g(iLogger, (Object) item4);
        io.sentry.N0 item5 = item2.n("timestamp");
        long value = io.sentry.rrweb.b.c(item);
        item5.a(value);
    }
}
