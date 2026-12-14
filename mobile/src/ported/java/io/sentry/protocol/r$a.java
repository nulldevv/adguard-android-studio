package io.sentry.protocol;

/** SentryId.java */
public final class r$a implements io.sentry.h0 {
    public r$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.protocol.r item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.protocol.r b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.s();
        return new io.sentry.protocol.r(text);
    }
}
