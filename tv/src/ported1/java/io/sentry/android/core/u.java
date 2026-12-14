package io.sentry.android.core;

/** AndroidLogger.java */
public final class u implements io.sentry.ILogger {
    public final String a;

    public u() {
        this("Sentry");
    }

    public u(String text) {
        this.a = text;
    }

    public void a(io.sentry.h2 item, Throwable throwable, String text, Object[] array) {
        if (array == null) {
            this.b(item, text, throwable);
            return;
        }
        int length = array.length;
        if (length != 0) {
            String text2 = String.format(text, array);
            this.b(item, text2, throwable);
            return;
        }
        this.b(item, text, throwable);
    }

    public void b(io.sentry.h2 item, String text, Throwable throwable) {
        int[] array = io.sentry.android.core.u$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            String text2 = this.a;
            android.util.Log.i(text2, text, throwable);
            return;
        }
        if (value2 == 2) {
            String text3 = this.a;
            android.util.Log.w(text3, text, throwable);
            return;
        }
        if (value2 == 3) {
            String text4 = this.a;
            android.util.Log.e(text4, text, throwable);
            return;
        }
        if (value2 == 4) {
            String text5 = this.a;
            android.util.Log.wtf(text5, text, throwable);
            return;
        }
        String text6 = this.a;
        android.util.Log.d(text6, text, throwable);
    }

    public void c(io.sentry.h2 item, String text, Object[] array) {
        if (array == null) {
            int value = this.e(item);
            String text2 = this.a;
            android.util.Log.println(value, text2, text);
            return;
        }
        int length = array.length;
        if (length != 0) {
            int value2 = this.e(item);
            String text3 = this.a;
            String text4 = String.format(text, array);
            android.util.Log.println(value2, text3, text4);
            return;
        }
        int value3 = this.e(item);
        String text5 = this.a;
        android.util.Log.println(value3, text5, text);
    }

    public boolean d(io.sentry.h2 item) {
        return true;
    }

    public final int e(io.sentry.h2 item) {
        int[] array = io.sentry.android.core.u$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return 4;
        }
        if (value2 == 2) {
            return 5;
        }
        if (value2 == 4) {
            return 7;
        }
        return 3;
    }
}
