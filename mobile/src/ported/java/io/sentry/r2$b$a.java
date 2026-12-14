package io.sentry;

/** SentryReplayEvent.java */
public final class r2$b$a implements io.sentry.h0 {
    public r2$b$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.r2$b item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.r2$b b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.s();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toUpperCase(locale);
        return io.sentry.r2$b.valueOf(text2);
    }
}
