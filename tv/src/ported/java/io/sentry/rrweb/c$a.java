package io.sentry.rrweb;

/** RRWebEventType.java */
public final class c$a implements io.sentry.h0 {
    public c$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.rrweb.c item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.rrweb.c b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.rrweb.c[] array = io.sentry.rrweb.c.values();
        int value = item.e0();
        return array[value];
    }
}
