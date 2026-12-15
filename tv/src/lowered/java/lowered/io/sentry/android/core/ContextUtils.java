package lowered.io.sentry.android.core;

/** ContextUtils.java (io.sentry.android.core.W) */
public final class ContextUtils {

    /** a(Landroid/content/Context;)Landroid/content/Context; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;JLio/sentry/android/core/T;)Landroid/content/pm/ApplicationInfo; */
    public static Object b(Object arg1, long arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.io.sentry.android.core.BuildInfoProvider) arg3).d();
                    i0 = 33;
                    if (iA3 < i0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.android.content.Context) arg1).getPackageManager();
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    oA1 = api.io.sentry.android.core.U.a(arg2);
                    arg1 = api.io.sentry.android.core.V.a(arg3, arg1, oA1);
                    return arg1;
                case 2:
                    oA1 = ((api.android.content.Context) arg1).getPackageManager();
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    iA2 = 128;
                    arg1 = ((api.android.content.pm.PackageManager) oA1).getApplicationInfo(arg1, iA2);
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;Lio/sentry/ILogger;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.content.Context) arg1).getApplicationInfo();
                        i1 = ((api.android.content.pm.ApplicationInfo) o0).labelRes;
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.android.content.pm.ApplicationInfo) o0).nonLocalizedLabel;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.java.lang.CharSequence) o1).$toString();
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getApplicationLabel(o0);
                        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getString(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error getting application name.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d(Lio/sentry/android/core/T;)[Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.io.sentry.android.core.BuildInfoProvider) arg1).d();
                    i0 = 21;
                    if (iA0 < i0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.os.Build.SUPPORTED_ABIS;
                    block = 3; continue;
                case 2:
                    iA0 = 2;
                    arg1 = new api.java.lang.String[iA0];
                    i0 = 0;
                    o0 = null;
                    o1 = api.android.os.Build.CPU_ABI;
                    ((Object[]) arg1)[i0] = o1;
                    i0 = 1;
                    o1 = api.android.os.Build.CPU_ABI2;
                    ((Object[]) arg1)[i0] = o1;
                case 3:
                    return arg1;
            }
        }
    }

    /** e(Landroid/content/Context;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.content.Context) arg1).getContentResolver();
        o0 = "device_name";
        arg1 = api.android.provider.Settings$Global.getString(arg1, o0);
        return arg1;
    }

    /** f(Landroid/content/Context;Lio/sentry/ILogger;)Landroid/util/DisplayMetrics; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error getting DisplayMetrics.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** g(Lio/sentry/ILogger;)Ljava/lang/String; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.os.Build.MODEL;
                        o1 = " ";
                        i2 = -1;
                        o0 = ((api.java.lang.String) o0).split(o1, i2);
                        i1 = 0;
                        o1 = null;
                        arg1 = ((Object[]) o0)[i1];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting device family.";
                    ((api.io.sentry.ILogger) arg1).b(o1, o2, o0);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** h(Lio/sentry/ILogger;)Ljava/lang/String; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "os.version";
                    o0 = api.java.lang.System.getProperty(o0);
                    o1 = api.java.io.File.$allocate();
                    o2 = "/proc/version";
                    ((api.java.io.File) o1).$init(o2);
                    i2 = ((api.java.io.File) o1).canRead();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        o2 = api.java.io.BufferedReader.$allocate();
                        o3 = api.java.io.FileReader.$allocate();
                        ((api.java.io.FileReader) o3).$init(o1);
                        ((api.java.io.BufferedReader) o2).$init(o3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.io.BufferedReader) o2).readLine();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.java.io.BufferedReader) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return o1;
                case 6:
                    o1 = caughtError;
                    block = 13; continue;
                case 7:
                    o1 = caughtError;
                case 8:
                    try {
                        ((api.java.io.BufferedReader) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    o2 = caughtError;
                case 11:
                    try {
                        ((api.java.lang.Throwable) o1).addSuppressed(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        throw (Throwable) o1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Exception while attempting to read kernel information";
                    ((api.io.sentry.ILogger) arg1).b(o2, o3, o1);
                    return o0;
            }
        }
    }

    /** i(Landroid/content/Context;Lio/sentry/ILogger;)Landroid/app/ActivityManager$MemoryInfo; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Error getting MemoryInfo.";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = "activity";
                        arg1 = ((api.android.content.Context) arg1).getSystemService(o2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.app.ActivityManager.class);
                        o2 = api.android.app.ActivityManager$MemoryInfo.$allocate();
                        ((api.android.app.ActivityManager$MemoryInfo) o2).$init();
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.app.ActivityManager) arg1).getMemoryInfo(o2);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.io.sentry.SentryLevel.INFO;
                        i2 = 0;
                        o2 = null;
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg2).c(arg1, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return o1;
                case 6:
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o2, o0, arg1);
                    return o1;
            }
        }
    }

    /** j(Landroid/content/Context;ILio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo; */
    public static Object j(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA0 = 0, iA3 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA3 = ((api.io.sentry.android.core.BuildInfoProvider) arg4).d();
                        i0 = 33;
                        if (iA3 < i0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        arg4 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.Context) arg1).getPackageName();
                        l0 = (long) arg2;
                        oA1 = api.k2.a.a(l0);
                        arg1 = api.k2.b.a(arg4, arg1, oA1);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg4 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.Context) arg1).getPackageName();
                        arg1 = ((api.android.content.pm.PackageManager) arg4).getPackageInfo(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    oA1 = api.io.sentry.SentryLevel.ERROR;
                    arg4 = "Error getting package info.";
                    ((api.io.sentry.ILogger) arg3).b(oA1, arg4, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** k(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo; */
    public static Object k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.io.sentry.android.core.ContextUtils.j(arg1, i0, arg2, arg3);
        return arg1;
    }

    /** l(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;)Ljava/lang/String; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.android.core.BuildInfoProvider) arg2).d();
                    i0 = 28;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    lA0 = ((api.android.content.pm.PackageInfo) arg1).getLongVersionCode();
                    arg1 = api.java.lang.Long.$toString(lA0);
                    return arg1;
                case 2:
                    arg1 = api.io.sentry.android.core.ContextUtils.m(arg1);
                    return arg1;
            }
        }
    }

    /** m(Landroid/content/pm/PackageInfo;)Ljava/lang/String; */
    public static Object m(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.content.pm.PackageInfo) arg1).versionCode;
        arg1 = api.java.lang.Integer.$toString(iA0);
        return arg1;
    }

    /** n()Z */
    public static int n() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.android.app.ActivityManager$RunningAppProcessInfo.$allocate();
                        ((api.android.app.ActivityManager$RunningAppProcessInfo) o1).$init();
                        api.android.app.ActivityManager.getMyMemoryState(o1);
                        i1 = ((api.android.app.ActivityManager$RunningAppProcessInfo) o1).importance;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    i2 = 100;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }

    /** o(Landroid/content/Context;Lio/sentry/q2;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent; */
    public static Object o(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.BuildInfoProvider.$allocate();
        arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
        ((api.io.sentry.android.core.BuildInfoProvider) o0).$init(arg2);
        arg1 = api.io.sentry.android.core.ContextUtils.p(arg1, o0, arg3, arg4);
        return arg1;
    }

    /** p(Landroid/content/Context;Lio/sentry/android/core/T;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent; */
    public static Object p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.android.core.BuildInfoProvider) arg2).d();
                    i0 = 33;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    iA1 = 2;
                    arg1 = ((api.android.content.Context) arg1).registerReceiver(arg3, arg4, iA1);
                    return arg1;
                case 2:
                    arg1 = ((api.android.content.Context) arg1).registerReceiver(arg3, arg4);
                    return arg1;
            }
        }
    }

    /** q(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Lio/sentry/android/core/W$a; */
    public static Object q(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg3 = api.io.sentry.android.core.ContextUtils.k(arg1, arg2, arg3);
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        if (arg3 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        if (arg1 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        arg3 = ((api.android.content.pm.PackageInfo) arg3).packageName;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getInstallerPackageName(arg3);
                        o1 = api.io.sentry.android.core.ContextUtils$a.$allocate();
                        if (arg1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        i2 = 1;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        ((api.io.sentry.android.core.ContextUtils$a) o1).$init(i2, arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    return o1;
                case 9:
                    arg3 = o0;
                case 10:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "%s package isn\'t installed.";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg2).c(arg1, o1, arg3);
                case 11:
                    return o0;
            }
        }
    }

    /** r(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;Lio/sentry/protocol/a;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.pm.PackageInfo) arg1).packageName;
                    ((api.io.sentry.protocol.App) arg3).m(o0);
                    o0 = ((api.android.content.pm.PackageInfo) arg1).versionName;
                    ((api.io.sentry.protocol.App) arg3).p(o0);
                    arg2 = api.io.sentry.android.core.ContextUtils.l(arg1, arg2);
                    ((api.io.sentry.protocol.App) arg3).l(arg2);
                    arg2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg2).$init();
                    o0 = ((api.android.content.pm.PackageInfo) arg1).requestedPermissions;
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).requestedPermissionsFlags;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= 0) { block = 10; continue; }
                case 2:
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 <= 0) { block = 10; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 10; continue; }
                case 6:
                    o2 = ((Object[]) o0)[i1];
                    i3 = 46;
                    i3 = ((api.java.lang.String) o2).lastIndexOf(i3);
                    i3 = i3 + 1;
                    o2 = ((api.java.lang.String) o2).substring(i3);
                    i3 = ((int[]) arg1)[i1];
                    i4 = 2;
                    i3 = i3 & i4;
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    o3 = "granted";
                    block = 9; continue;
                case 8:
                    o3 = "not_granted";
                case 9:
                    ((api.java.util.Map) arg2).put(o2, o3);
                    i1 = i1 + 1;
                    block = 5; continue;
                case 10:
                    ((api.io.sentry.protocol.App) arg3).r(arg2);
                    return;
            }
        }
    }
}
