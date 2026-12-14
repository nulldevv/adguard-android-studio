package io.sentry;

/** SentryLevel.java */
public enum h2 implements io.sentry.r0 {
    DEBUG,
    INFO,
    WARNING,
    ERROR,
    FATAL;

    public void serialize(io.sentry.N0 item, io.sentry.ILogger iLogger) {
        String text = this.name();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toLowerCase(locale);
        item.c(text2);
    }
}
