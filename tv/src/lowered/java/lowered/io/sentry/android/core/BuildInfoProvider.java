package lowered.io.sentry.android.core;

/** BuildInfoProvider.java (io.sentry.android.core.T) */
public final class BuildInfoProvider {
    /** Lio/sentry/ILogger; */
    public Object a;

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "The ILogger object is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.BuildInfoProvider) self).a = arg1;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Build.TAGS;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Build.MANUFACTURER;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Build.MODEL;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.android.os.Build$VERSION.SDK_INT;
        return i0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Build$VERSION.RELEASE;
        return o0;
    }

    /** f()Ljava/lang/Boolean; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "google_sdk";
                    o1 = "generic";
                case 1:
                    try {
                        o2 = api.android.os.Build.BRAND;
                        i2 = ((api.java.lang.String) o2).startsWith(o1);
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.os.Build.DEVICE;
                        i2 = ((api.java.lang.String) o2).startsWith(o1);
                        if (i2 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o2 = api.android.os.Build.FINGERPRINT;
                        i1 = ((api.java.lang.String) o2).startsWith(o1);
                        if (i1 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = "unknown";
                        i1 = ((api.java.lang.String) o2).startsWith(o1);
                        if (i1 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = api.android.os.Build.HARDWARE;
                        o2 = "goldfish";
                        i2 = ((api.java.lang.String) o1).contains(o2);
                        if (i2 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = "ranchu";
                        i1 = ((api.java.lang.String) o1).contains(o2);
                        if (i1 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o1 = api.android.os.Build.MODEL;
                        i2 = ((api.java.lang.String) o1).contains(o0);
                        if (i2 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o2 = "Emulator";
                        i2 = ((api.java.lang.String) o1).contains(o2);
                        if (i2 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o2 = "Android SDK built for x86";
                        i1 = ((api.java.lang.String) o1).contains(o2);
                        if (i1 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o1 = api.android.os.Build.MANUFACTURER;
                        o2 = "Genymotion";
                        i1 = ((api.java.lang.String) o1).contains(o2);
                        if (i1 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        o1 = api.android.os.Build.PRODUCT;
                        o2 = "sdk_google";
                        i2 = ((api.java.lang.String) o1).contains(o2);
                        if (i2 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        i0 = ((api.java.lang.String) o1).contains(o0);
                        if (i0 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        o0 = "sdk";
                        i0 = ((api.java.lang.String) o1).contains(o0);
                        if (i0 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        o0 = "sdk_x86";
                        i0 = ((api.java.lang.String) o1).contains(o0);
                        if (i0 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        o0 = "vbox86p";
                        i0 = ((api.java.lang.String) o1).contains(o0);
                        if (i0 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        o0 = "emulator";
                        i0 = ((api.java.lang.String) o1).contains(o0);
                        if (i0 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        o0 = "simulator";
                        i0 = ((api.java.lang.String) o1).contains(o0);
                        if (i0 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 22:
                    try {
                        i0 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 23:
                    try {
                        o0 = api.java.lang.Boolean.valueOf(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 24:
                    return o0;
                case 25:
                    o1 = ((api.io.sentry.android.core.BuildInfoProvider) self).a;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error checking whether application is running in an emulator.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
