package io.sentry;

/** DiagnosticLogger.java */
public final class n implements io.sentry.ILogger {
    public final io.sentry.q2 a;
    public final io.sentry.ILogger b;

    public n(io.sentry.q2 item, io.sentry.ILogger iLogger) {
        Object object = io.sentry.util.p.c((Object) item, "SentryOptions is required.");
        io.sentry.q2 item2 = (io.sentry.q2) object;
        this.a = item2;
        this.b = iLogger;
    }

    public void a(io.sentry.h2 item, Throwable throwable, String text, Object[] array) {
        io.sentry.ILogger iLogger = this.b;
        if (iLogger == null) {
            return;
        }
        boolean flag = this.d(item);
        if (!flag) {
            return;
        }
        io.sentry.ILogger iLogger2 = this.b;
        iLogger2.a(item, throwable, text, array);
    }

    public void b(io.sentry.h2 item, String text, Throwable throwable) {
        io.sentry.ILogger iLogger = this.b;
        if (iLogger == null) {
            return;
        }
        boolean flag = this.d(item);
        if (!flag) {
            return;
        }
        io.sentry.ILogger iLogger2 = this.b;
        iLogger2.b(item, text, throwable);
    }

    public void c(io.sentry.h2 item, String text, Object[] array) {
        io.sentry.ILogger iLogger = this.b;
        if (iLogger == null) {
            return;
        }
        boolean flag = this.d(item);
        if (!flag) {
            return;
        }
        io.sentry.ILogger iLogger2 = this.b;
        iLogger2.c(item, text, array);
    }

    public boolean d(io.sentry.h2 item) {
        io.sentry.q2 item2 = this.a;
        io.sentry.h2 item3 = item2.getDiagnosticLevel();
        if (item != null) {
            io.sentry.q2 item4 = this.a;
            boolean flag = item4.isDebug();
            if (!flag) {
                return false;
            }
            int value = ((Enum) item).ordinal();
            int value2 = ((Enum) item3).ordinal();
            if (value < value2) {
                return false;
            }
            return true;
        }
        return false;
    }
}
