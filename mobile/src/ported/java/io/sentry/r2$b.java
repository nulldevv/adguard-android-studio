package io.sentry;

/** SentryReplayEvent.java */
public enum r2$b implements io.sentry.r0 {
    SESSION,
    BUFFER;

    public void serialize(io.sentry.N0 item, io.sentry.ILogger iLogger) {
        String text = this.name();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toLowerCase(locale);
        item.c(text2);
    }
}
