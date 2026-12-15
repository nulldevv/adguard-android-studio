package lowered.io.sentry.android.core.internal.util;

/** RootChecker.java (io.sentry.android.core.internal.util.m) */
public final class RootChecker {
    /** Ljava/nio/charset/Charset; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object a;
    /** Lio/sentry/android/core/T; */
    public Object b;
    /** Lio/sentry/ILogger; */
    public Object c;
    /** [Ljava/lang/String; */
    public String[] d;
    /** [Ljava/lang/String; */
    public String[] e;
    /** Ljava/lang/Runtime; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.android.core.internal.util.RootChecker.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        o10 = "/su/bin";
        o11 = "/system/xbin/daemonsu";
        o0 = "/system/app/Superuser.apk";
        o1 = "/sbin/su";
        o2 = "/system/bin/su";
        o3 = "/system/xbin/su";
        o4 = "/data/local/xbin/su";
        o5 = "/data/local/bin/su";
        o6 = "/system/sd/xbin/su";
        o7 = "/system/bin/failsafe/su";
        o8 = "/data/local/su";
        o9 = "/su/bin/su";
        o16 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11};
        o4 = "eu.chainfire.supersu";
        o5 = "com.noshufou.android.su";
        o0 = "com.devadvance.rootcloak";
        o1 = "com.devadvance.rootcloakplus";
        o2 = "com.koushikdutta.superuser";
        o3 = "com.thirdparty.superuser";
        o17 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        o18 = api.java.lang.Runtime.getRuntime();
        o12 = self;
        o13 = arg1;
        o14 = arg2;
        o15 = arg3;
        ((api.io.sentry.android.core.internal.util.RootChecker) o12).$init(o13, o14, o15, o16, o17, o18);
        return;
    }

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/ILogger;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Runtime;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "The application context is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.internal.util.RootChecker) self).a = arg1;
        arg1 = "The BuildInfoProvider is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
        ((api.io.sentry.android.core.internal.util.RootChecker) self).b = arg1;
        arg1 = "The Logger is required.";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.internal.util.RootChecker) self).c = arg1;
        arg1 = "The root Files are required.";
        arg1 = api.io.sentry.util.Objects.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        ((api.io.sentry.android.core.internal.util.RootChecker) self).d = arg1;
        arg1 = "The root packages are required.";
        arg1 = api.io.sentry.util.Objects.c(arg5, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        ((api.io.sentry.android.core.internal.util.RootChecker) self).e = arg1;
        arg1 = "The Runtime is required.";
        arg1 = api.io.sentry.util.Objects.c(arg6, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Runtime.class);
        ((api.io.sentry.android.core.internal.util.RootChecker) self).f = arg1;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).d;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 8; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                case 3:
                    try {
                        o5 = api.java.io.File.$allocate();
                        ((api.java.io.File) o5).$init(o4);
                        i4 = ((api.java.io.File) o5).exists();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    o5 = caughtError;
                    o6 = ((api.io.sentry.android.core.internal.util.RootChecker) self).c;
                    o7 = api.io.sentry.SentryLevel.ERROR;
                    o8 = "Error when trying to check if root file %s exists.";
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    ((api.io.sentry.ILogger) o6).a(o7, o5, o8, o4);
                case 7:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 8:
                    return i2;
            }
        }
    }

    /** b(Lio/sentry/ILogger;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.BuildInfoProvider.$allocate();
                    ((api.io.sentry.android.core.BuildInfoProvider) o0).$init(arg1);
                    arg1 = ((api.io.sentry.android.core.internal.util.RootChecker) self).a;
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o2 = ((api.io.sentry.android.core.internal.util.RootChecker) self).e;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = i1;
                case 2:
                    if (i4 >= i3) { block = 9; continue; }
                case 3:
                    o5 = ((Object[]) o2)[i4];
                case 4:
                    try {
                        i6 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                        i7 = 33;
                        if (i6 < i7) { block = 6; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        l6 = 0L;
                        o6 = api.f3.a.a(l6);
                        api.f3.b.a(arg1, o5, o6);
                        block = 7; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.android.content.pm.PackageManager) arg1).getPackageInfo(o5, i1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    iA1 = 1;
                    return iA1;
                case 8:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 9:
                    return i1;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "/system/xbin/which";
                    o1 = "su";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = ((api.io.sentry.android.core.internal.util.RootChecker) self).f;
                        o2 = ((api.java.lang.Runtime) o3).exec$2(o0);
                        o0 = api.java.io.BufferedReader.$allocate();
                        o3 = api.java.io.InputStreamReader.$allocate();
                        o4 = ((api.java.lang.Process) o2).getInputStream();
                        o5 = api.io.sentry.android.core.internal.util.RootChecker.g;
                        ((api.java.io.InputStreamReader) o3).$init(o4, o5);
                        ((api.java.io.BufferedReader) o0).$init(o3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.java.io.BufferedReader) o0).readLine();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i3 = 1;
                    block = 6; continue;
                case 5:
                    i3 = i1;
                case 6:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    ((api.java.lang.Process) o2).destroy();
                    return i3;
                case 8:
                    o0 = caughtError;
                    block = 15; continue;
                case 9:
                    o3 = caughtError;
                case 10:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    o0 = caughtError;
                case 13:
                    try {
                        ((api.java.lang.Throwable) o3).addSuppressed(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) o3;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.io.sentry.android.core.internal.util.RootChecker) self).c;
                        o4 = api.io.sentry.SentryLevel.DEBUG;
                        o5 = "Error when trying to check if SU exists.";
                        ((api.io.sentry.ILogger) o3).b(o4, o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 16:
                    if (o2 == null) { block = 22; continue; }
                case 17:
                    ((api.java.lang.Process) o2).destroy();
                    block = 22; continue;
                case 18:
                    o0 = caughtError;
                    block = 23; continue;
                case 19:
                    try {
                        o0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).c;
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = "SU isn\'t found on this Device.";
                        o5 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) o0).c(o3, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 20:
                    if (o2 == null) { block = 22; continue; }
                case 21:
                    block = 17; continue;
                case 22:
                    return i1;
                case 23:
                    if (o2 == null) { block = 25; continue; }
                case 24:
                    ((api.java.lang.Process) o2).destroy();
                case 25:
                    throw (Throwable) o0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).b;
                    o0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).a();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = "test-keys";
                    i0 = ((api.java.lang.String) o0).contains(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).d();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).a();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).c();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).c;
                    i0 = ((api.io.sentry.android.core.internal.util.RootChecker) self).b(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }
}
