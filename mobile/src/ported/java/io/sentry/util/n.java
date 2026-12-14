package io.sentry.util;

/** LogUtils.java */
public final class n {
    public n() {}

    public static void a(Class type, Object object, io.sentry.ILogger iLogger) {
        io.sentry.h2 item = io.sentry.h2.DEBUG;
        if (object == null) {
            String text = type.getCanonicalName();
            Object[] array = new Object[] {"Hint", text};
            iLogger.c(item, "%s is not %s", array);
            return;
        }
        Class type2 = object.getClass();
        String text2 = type2.getCanonicalName();
        String text3 = type.getCanonicalName();
        Object[] array2 = new Object[] {text2, text3};
        iLogger.c(item, "%s is not %s", array2);
    }
}
