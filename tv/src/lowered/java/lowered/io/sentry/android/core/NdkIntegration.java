package lowered.io.sentry.android.core;

/** NdkIntegration.java (io.sentry.android.core.NdkIntegration) */
public final class NdkIntegration {
    /** Ljava/lang/Class; */
    public Object e;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object i;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.NdkIntegration) self).e = arg1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableNdk();
                    if (i0 == 0) { block = 12; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.core.NdkIntegration) self).e;
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    try {
                        o1 = "close";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o2);
                        o0 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                        o1 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "NdkIntegration removed.";
                        i3 = 0;
                        o3 = null;
                        o3 = new api.java.lang.Object[i3];
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    ((api.io.sentry.android.core.NdkIntegration) self).f(o0);
                    block = 12; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    block = 9; continue;
                case 7:
                    try {
                        o1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = api.io.sentry.SentryLevel.ERROR;
                        o3 = "Failed to close SentryNdk.";
                        ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = api.io.sentry.SentryLevel.ERROR;
                        o3 = "Failed to invoke the SentryNdk.close method.";
                        ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    block = 4; continue;
                case 11:
                    o1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    ((api.io.sentry.android.core.NdkIntegration) self).f(o1);
                    throw (Throwable) o0;
                case 12:
                    return;
            }
        }
    }

    /** f(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.SentryAndroidOptions) arg1).setEnableNdk(i0);
        ((api.io.sentry.android.core.SentryAndroidOptions) arg1).setEnableScopeSync(i0);
        return;
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    iA1 = (arg2 instanceof api.io.sentry.android.core.SentryAndroidOptions ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.android.core.SentryAndroidOptions.class);
                    block = 3; continue;
                case 2:
                    arg2 = o0;
                case 3:
                    arg1 = "SentryAndroidOptions is required";
                    arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.NdkIntegration) self).i = arg1;
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnableNdk();
                    arg2 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = api.java.lang.Boolean.valueOf(iA1);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "NdkIntegration enabled: %s";
                    ((api.io.sentry.ILogger) arg2).c(o1, o3, o2);
                    if (iA1 == 0) { block = 13; continue; }
                case 4:
                    arg1 = ((api.io.sentry.android.core.NdkIntegration) self).e;
                    if (arg1 == null) { block = 13; continue; }
                case 5:
                    arg1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "No cache dir path is defined in options.";
                    arg2 = new api.java.lang.Object[iA2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, arg2);
                    arg1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    ((api.io.sentry.android.core.NdkIntegration) self).f(arg1);
                    return;
                case 7:
                    try {
                        arg1 = ((api.io.sentry.android.core.NdkIntegration) self).e;
                        o2 = "init";
                        o3 = api.io.sentry.android.core.SentryAndroidOptions.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        arg1 = ((api.java.lang.Class) arg1).getMethod(o2, o3);
                        o2 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.java.lang.reflect.Method) arg1).invoke(o0, o2);
                        arg1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = "NdkIntegration installed.";
                        arg2 = new api.java.lang.Object[iA2];
                        ((api.io.sentry.ILogger) arg1).c(o1, o0, arg2);
                        arg1 = "Ndk";
                        api.io.sentry.util.IntegrationUtils.a(arg1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 14; continue;
                case 9:
                    arg1 = caughtError;
                    block = 11; continue;
                case 10:
                    arg1 = caughtError;
                    block = 12; continue;
                case 11:
                    arg2 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    ((api.io.sentry.android.core.NdkIntegration) self).f(arg2);
                    arg2 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to initialize SentryNdk.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    block = 14; continue;
                case 12:
                    arg2 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    ((api.io.sentry.android.core.NdkIntegration) self).f(arg2);
                    arg2 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to invoke the SentryNdk.init method.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    block = 14; continue;
                case 13:
                    arg1 = ((api.io.sentry.android.core.NdkIntegration) self).i;
                    ((api.io.sentry.android.core.NdkIntegration) self).f(arg1);
                case 14:
                    return;
            }
        }
    }
}
