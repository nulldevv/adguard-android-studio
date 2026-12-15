package io.sentry.util;

/** ExceptionUtils.java */
public final class d {
    public static Throwable a(Throwable cause) {
        p.c(cause, "throwable cannot be null");

        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }

        return cause;
    }
}
