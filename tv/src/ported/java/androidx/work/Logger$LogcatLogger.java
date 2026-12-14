package androidx.work;

/** Logger.java */
public class Logger$LogcatLogger extends androidx.work.Logger {
    private final int mLoggingLevel;

    public Logger$LogcatLogger(int value) {
        super(value);
        this.mLoggingLevel = value;
    }

    public void debug(String text, String text2) {
        int value = this.mLoggingLevel;
        if (value > 3) {
            return;
        }
        android.util.Log.d(text, text2);
    }

    public void debug(String text, String text2, Throwable throwable) {
        int value = this.mLoggingLevel;
        if (value > 3) {
            return;
        }
        android.util.Log.d(text, text2, throwable);
    }

    public void error(String text, String text2) {
        int value = this.mLoggingLevel;
        if (value > 6) {
            return;
        }
        io.sentry.android.core.w0.d(text, text2);
    }

    public void error(String text, String text2, Throwable throwable) {
        int value = this.mLoggingLevel;
        if (value > 6) {
            return;
        }
        io.sentry.android.core.w0.e(text, text2, throwable);
    }

    public void info(String text, String text2) {
        int value = this.mLoggingLevel;
        if (value > 4) {
            return;
        }
        android.util.Log.i(text, text2);
    }

    public void info(String text, String text2, Throwable throwable) {
        int value = this.mLoggingLevel;
        if (value > 4) {
            return;
        }
        android.util.Log.i(text, text2, throwable);
    }

    public void verbose(String text, String text2) {
        int value = this.mLoggingLevel;
        if (value > 2) {
            return;
        }
        android.util.Log.v(text, text2);
    }

    public void verbose(String text, String text2, Throwable throwable) {
        int value = this.mLoggingLevel;
        if (value > 2) {
            return;
        }
        android.util.Log.v(text, text2, throwable);
    }

    public void warning(String text, String text2) {
        int value = this.mLoggingLevel;
        if (value > 5) {
            return;
        }
        io.sentry.android.core.w0.f(text, text2);
    }

    public void warning(String text, String text2, Throwable throwable) {
        int value = this.mLoggingLevel;
        if (value > 5) {
            return;
        }
        io.sentry.android.core.w0.g(text, text2, throwable);
    }
}
