package io.sentry.android.core.internal.util;

/** Permissions.java */
public final class l {
    private l() {}

    public static boolean a(android.content.Context context, String text) {
        io.sentry.util.p.c((Object) context, "The application context is required.");
        int value = android.os.Process.myPid();
        int value2 = android.os.Process.myUid();
        int value3 = context.checkPermission(text, value, value2);
        if (value3 != 0) {
            return false;
        }
        return true;
    }
}
