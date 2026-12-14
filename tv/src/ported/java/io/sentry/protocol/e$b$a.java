package io.sentry.protocol;

/** Device.java */
public final class e$b$a implements io.sentry.h0 {
    public e$b$a() {}

    public Object a(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        io.sentry.protocol.e$b item2 = this.b(item, iLogger);
        return item2;
    }

    public io.sentry.protocol.e$b b(io.sentry.M0 item, io.sentry.ILogger iLogger) {
        String text = item.q();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toUpperCase(locale);
        return io.sentry.protocol.e$b.valueOf(text2);
    }
}
