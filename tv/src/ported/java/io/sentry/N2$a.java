package io.sentry;

/** SpanId.java */
public final class N2$a implements io.sentry.h0 {
    public N2$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.N2 item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.N2 b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.q();
        return new io.sentry.N2(text);
    }
}
