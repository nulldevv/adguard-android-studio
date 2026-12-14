package io.sentry;

/** SpanStatus.java */
public final class P2$a implements io.sentry.h0 {
    public P2$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.P2 item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.P2 b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.s();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toUpperCase(locale);
        return io.sentry.P2.valueOf(text2);
    }
}
