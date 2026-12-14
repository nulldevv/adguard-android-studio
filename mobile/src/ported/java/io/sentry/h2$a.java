package io.sentry;

/** SentryLevel.java */
public final class h2$a implements io.sentry.h0 {
    public h2$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.h2 item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.h2 b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.s();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toUpperCase(locale);
        return io.sentry.h2.valueOf(text2);
    }
}
