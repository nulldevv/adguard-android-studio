package io.sentry.rrweb;

/** RRWebInteractionEvent.java */
public final class e$b$a implements io.sentry.h0 {
    public e$b$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.rrweb.e$b item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.rrweb.e$b b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.rrweb.e$b[] array = io.sentry.rrweb.e$b.values();
        int value = item.e0();
        return array[value];
    }
}
