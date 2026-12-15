package lowered.io.sentry.android.core.internal.util;

/** AndroidConnectionStatusProvider.java (io.sentry.android.core.internal.util.a) */
public final class AndroidConnectionStatusProvider {
    /** Landroid/content/Context; */
    public Object a;
    /** Lio/sentry/ILogger; */
    public Object b;
    /** Lio/sentry/android/core/T; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;

    /** <init>(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).a = arg1;
        ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b = arg2;
        ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).c = arg3;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).d = arg1;
        return;
    }

    /** e(Landroid/content/Context;Landroid/net/ConnectivityManager;Lio/sentry/ILogger;)Lio/sentry/L$a; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.permission.ACCESS_NETWORK_STATE";
                    iA0 = api.io.sentry.android.core.internal.util.Permissions.a(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    arg2 = "No permission (ACCESS_NETWORK_STATE) to check network status.";
                    o0 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg3).c(arg1, arg2, o0);
                    arg1 = api.io.sentry.IConnectionStatusProvider$a.NO_PERMISSION;
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.android.net.ConnectivityManager) arg2).getActiveNetworkInfo();
                        if (arg1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.io.sentry.SentryLevel.INFO;
                        arg2 = "NetworkInfo is null, there\'s no active network.";
                        o0 = new api.java.lang.Object[i0];
                        ((api.io.sentry.ILogger) arg3).c(arg1, arg2, o0);
                        arg1 = api.io.sentry.IConnectionStatusProvider$a.DISCONNECTED;
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        iA0 = ((api.android.net.NetworkInfo) arg1).isConnected();
                        if (iA0 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg1 = api.io.sentry.IConnectionStatusProvider$a.CONNECTED;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = api.io.sentry.IConnectionStatusProvider$a.DISCONNECTED;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg2 = api.io.sentry.SentryLevel.WARNING;
                    o0 = "Could not retrieve Connection Status";
                    ((api.io.sentry.ILogger) arg3).b(arg2, o0, arg1);
                    arg1 = api.io.sentry.IConnectionStatusProvider$a.UNKNOWN;
                    return arg1;
            }
        }
    }

    /** f(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.h(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = "android.permission.ACCESS_NETWORK_STATE";
                    iA0 = api.io.sentry.android.core.internal.util.Permissions.a(arg1, o2);
                    i2 = 0;
                    o2 = null;
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    arg3 = "No permission (ACCESS_NETWORK_STATE) to check network status.";
                    o0 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg2).c(arg1, arg3, o0);
                    return o1;
                case 4:
                    try {
                        iA0 = ((api.io.sentry.android.core.BuildInfoProvider) arg3).d();
                        iA2 = 23;
                        i3 = 1;
                        if (iA0 < iA2) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.android.net.ConnectivityManager) o0).getActiveNetwork();
                        if (arg1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg1 = api.io.sentry.SentryLevel.INFO;
                        arg3 = "Network is null and cannot check network status";
                        o0 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg2).c(arg1, arg3, o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.android.net.ConnectivityManager) o0).getNetworkCapabilities(arg1);
                        if (arg1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = api.io.sentry.SentryLevel.INFO;
                        arg3 = "NetworkCapabilities is null and cannot check network type";
                        o0 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg2).c(arg1, arg3, o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        iA2 = 3;
                        iA2 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(iA2);
                        i0 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(i3);
                        i2 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(i2);
                        i3 = i2;
                        i2 = iA2;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.android.net.ConnectivityManager) o0).getActiveNetworkInfo();
                        if (arg1 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        arg1 = api.io.sentry.SentryLevel.INFO;
                        arg3 = "NetworkInfo is null, there\'s no active network.";
                        o0 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg2).c(arg1, arg3, o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        iA0 = ((api.android.net.NetworkInfo) arg1).getType();
                        if (iA0 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        if (iA0 == i3) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        iA2 = 9;
                        if (iA0 == iA2) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i0 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        i3 = i0;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        i0 = i2;
                        i2 = i3;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        i0 = i3;
                        i3 = i2;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        i0 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        if (i2 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        arg1 = "ethernet";
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 23:
                    try {
                        if (i0 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 24:
                    try {
                        arg1 = "wifi";
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 25:
                    try {
                        if (i3 == 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 26:
                    try {
                        arg1 = "cellular";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 27:
                    return arg1;
                case 28:
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Failed to retrieve network info";
                    ((api.io.sentry.ILogger) arg2).b(arg3, o0, arg1);
                case 29:
                    return o1;
            }
        }
    }

    /** g(Landroid/net/NetworkCapabilities;Lio/sentry/android/core/T;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.android.core.BuildInfoProvider) arg2).d();
                    i0 = 21;
                    i1 = 0;
                    o1 = null;
                    if (iA1 >= i0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    iA1 = 3;
                    iA1 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(iA1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "ethernet";
                    return arg1;
                case 4:
                    iA1 = 1;
                    iA1 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(iA1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "wifi";
                    return arg1;
                case 6:
                    iA1 = 0;
                    arg2 = null;
                    iA0 = ((api.android.net.NetworkCapabilities) arg1).hasTransport(iA1);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = "cellular";
                    return arg1;
                case 8:
                    return o1;
            }
        }
    }

    /** h(Landroid/content/Context;Lio/sentry/ILogger;)Landroid/net/ConnectivityManager; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "connectivity";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.net.ConnectivityManager.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.SentryLevel.INFO;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "ConnectivityManager is null and cannot check network status";
                    ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                case 2:
                    return arg1;
            }
        }
    }

    /** i(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;Landroid/net/ConnectivityManager$NetworkCallback;)Z */
    public static int i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.io.sentry.android.core.BuildInfoProvider) arg3).d();
                    i0 = 24;
                    i1 = 0;
                    o1 = null;
                    if (iA2 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    arg3 = "NetworkCallbacks need Android N+.";
                    arg4 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(arg1, arg3, arg4);
                    return i1;
                case 2:
                    arg3 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.h(arg1, arg2);
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = "android.permission.ACCESS_NETWORK_STATE";
                    iA0 = api.io.sentry.android.core.internal.util.Permissions.a(arg1, o0);
                    if (iA0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    arg3 = "No permission (ACCESS_NETWORK_STATE) to check network status.";
                    arg4 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(arg1, arg3, arg4);
                    return i1;
                case 6:
                    try {
                        ((api.android.net.ConnectivityManager) arg3).registerDefaultNetworkCallback(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    iA0 = 1;
                    return iA0;
                case 8:
                    arg1 = caughtError;
                    arg3 = api.io.sentry.SentryLevel.WARNING;
                    arg4 = "registerDefaultNetworkCallback failed";
                    ((api.io.sentry.ILogger) arg2).b(arg3, arg4, arg1);
                    return i1;
            }
        }
    }

    /** j(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;Landroid/net/ConnectivityManager$NetworkCallback;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.io.sentry.android.core.BuildInfoProvider) arg3).d();
                    i0 = 21;
                    if (iA2 >= i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.h(arg1, arg2);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    try {
                        ((api.android.net.ConnectivityManager) arg1).unregisterNetworkCallback(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    arg3 = api.io.sentry.SentryLevel.WARNING;
                    arg4 = "unregisterNetworkCallback failed";
                    ((api.io.sentry.ILogger) arg2).b(arg3, arg4, arg1);
                case 7:
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).a;
        o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b;
        o2 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).c;
        o0 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.f(o0, o1, o2);
        return o0;
    }

    /** b()Lio/sentry/L$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).a;
                    o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b;
                    o0 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.h(o0, o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.IConnectionStatusProvider$a.UNKNOWN;
                    return o0;
                case 2:
                    o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).a;
                    o2 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b;
                    o0 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.e(o1, o0, o2);
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/L$b;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).c;
                    i0 = ((api.io.sentry.android.core.BuildInfoProvider) o0).d();
                    i1 = 21;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b;
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "addConnectionStatusObserver requires Android 5+.";
                    i2 = 0;
                    o2 = null;
                    o3 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, o3);
                    return i2;
                case 2:
                    o0 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a.$allocate();
                    ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) o0).$init(self, arg1);
                    o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).d;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    arg1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).a;
                    o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b;
                    o2 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).c;
                    iA1 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.i(arg1, o1, o2, o0);
                    return iA1;
            }
        }
    }

    /** d(Lio/sentry/L$b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).d;
                    arg1 = ((api.java.util.Map) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.net.ConnectivityManager$NetworkCallback.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).a;
                    o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).b;
                    o2 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) self).c;
                    api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.j(o0, o1, o2, arg1);
                case 2:
                    return;
            }
        }
    }
}
