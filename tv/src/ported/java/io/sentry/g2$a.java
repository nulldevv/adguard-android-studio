package io.sentry;

/** SentryItemType.java */
public final class g2$a implements io.sentry.h0 {
    public g2$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.g2 item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.g2 b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.q();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toLowerCase(locale);
        return io.sentry.g2.valueOfLabel(text2);
    }
}
