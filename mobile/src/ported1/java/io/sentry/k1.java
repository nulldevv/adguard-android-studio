package io.sentry;

/** SendCachedEnvelopeFireAndForgetIntegration.java */
public interface k1 {
    static void b(io.sentry.ILogger iLogger, String text, io.sentry.p item, java.io.File file) {
        io.sentry.k1.c(iLogger, text, item, file);
    }

    static void c(io.sentry.ILogger iLogger, String text, io.sentry.p item, java.io.File file) {
        io.sentry.h2 item2 = io.sentry.h2.DEBUG;
        Object[] array = new Object[] {text};
        iLogger.c(item2, "Started processing cached files from %s", array);
        item.e(file);
        Object[] array2 = new Object[] {text};
        iLogger.c(item2, "Finished processing cached files from %s", array2);
    }

    default io.sentry.h1 a(io.sentry.p item, String text, io.sentry.ILogger iLogger) {
        java.io.File file = new java.io.File(text);
        io.sentry.j1 item2 = new io.sentry.j1(iLogger, text, item, file);
        return item2;
    }

    io.sentry.h1 d(io.sentry.O item, io.sentry.q2 item2);

    default boolean e(String text, io.sentry.ILogger iLogger) {
        if (text == null) {
            io.sentry.h2 item = io.sentry.h2.INFO;
            Object[] array = new Object[0];
            iLogger.c(item, "No cached dir path is defined in options.", array);
            return false;
        }
        boolean flag = text.isEmpty();
        if (!flag) {
            return true;
        }
        io.sentry.h2 item2 = io.sentry.h2.INFO;
        Object[] array2 = new Object[0];
        iLogger.c(item2, "No cached dir path is defined in options.", array2);
        return false;
    }
}
