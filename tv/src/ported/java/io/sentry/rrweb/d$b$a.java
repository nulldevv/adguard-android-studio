package io.sentry.rrweb;

/** RRWebIncrementalSnapshotEvent.java */
public final class d$b$a implements io.sentry.h0 {
    public d$b$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.rrweb.d$b item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.rrweb.d$b b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.rrweb.d$b[] array = io.sentry.rrweb.d$b.values();
        int value = item.e0();
        return array[value];
    }
}
