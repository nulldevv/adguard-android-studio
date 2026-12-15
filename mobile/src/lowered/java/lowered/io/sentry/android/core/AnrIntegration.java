package lowered.io.sentry.android.core;

/** AnrIntegration.java (io.sentry.android.core.AnrIntegration) */
public final class AnrIntegration {
    /** Lio/sentry/android/core/c; */
    public static Object l;
    /** Ljava/lang/Object; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object e;
    public boolean i;
    /** Ljava/lang/Object; */
    public Object j;
    /** Lio/sentry/q2; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.io.sentry.android.core.AnrIntegration.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.AnrIntegration) self).i = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.AnrIntegration) self).j = o0;
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        ((api.io.sentry.android.core.AnrIntegration) self).e = arg1;
        return;
    }

    /** f(Lio/sentry/android/core/AnrIntegration;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/ApplicationNotResponding;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.android.core.AnrIntegration) arg1).D(arg2, arg3, arg4);
        return;
    }

    /** i(Lio/sentry/android/core/AnrIntegration;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.AnrIntegration) arg1).p(arg2, arg3);
        return;
    }

    /** D(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/ApplicationNotResponding;)V */
    public static void D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.AnrIntegration) self).N(arg1, arg2, arg3);
        return;
    }

    /** K(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAnrEnabled();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "AnrIntegration enabled: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAnrEnabled();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = "Anr";
                    api.io.sentry.util.IntegrationUtils.a(o0);
                case 2:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o1 = api.io.sentry.android.core.F.$allocate();
                        ((api.io.sentry.android.core.F) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "Failed to start AnrIntegration on executor thread.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 5:
                    return;
            }
        }
    }

    /** N(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/ApplicationNotResponding;)V */
    public static void N(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.SentryOptions) arg2).getLogger();
        o1 = api.io.sentry.SentryLevel.INFO;
        o2 = ((api.java.lang.Throwable) arg3).getMessage();
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
        o3 = "ANR triggered with message: %s";
        ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
        o0 = api.java.lang.Boolean.TRUE;
        o1 = api.io.sentry.android.core.AppState.a();
        o1 = ((api.io.sentry.android.core.AppState) o1).b();
        i0 = ((api.java.lang.Boolean) o0).$equals(o1);
        arg2 = ((api.io.sentry.android.core.AnrIntegration) self).n(i0, arg2, arg3);
        arg3 = api.io.sentry.SentryEvent.$allocate();
        ((api.io.sentry.SentryEvent) arg3).$init(arg2);
        arg2 = api.io.sentry.SentryLevel.ERROR;
        ((api.io.sentry.SentryEvent) arg3).B0(arg2);
        arg2 = api.io.sentry.android.core.AnrIntegration$a.$allocate();
        ((api.io.sentry.android.core.AnrIntegration$a) arg2).$init(i0);
        arg2 = api.io.sentry.util.HintUtils.e(arg2);
        ((api.io.sentry.IHub) arg1).z(arg3, arg2);
        return;
    }

    /** R(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i8 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.AnrIntegration.m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.io.sentry.android.core.AnrIntegration.l;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "ANR timeout in milliseconds: %d";
                        l4 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).getAnrTimeoutIntervalMillis();
                        o4 = api.java.lang.Long.valueOf(l4);
                        o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        o1 = api.io.sentry.android.core.ANRWatchDog.$allocate();
                        l6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).getAnrTimeoutIntervalMillis();
                        i8 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAnrReportInDebug();
                        o9 = api.io.sentry.android.core.G.$allocate();
                        ((api.io.sentry.android.core.G) o9).$init(self, arg1, arg2);
                        o10 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o11 = ((api.io.sentry.android.core.AnrIntegration) self).e;
                        o5 = o1;
                        ((api.io.sentry.android.core.ANRWatchDog) o5).$init(l6, i8, o9, o10, o11);
                        api.io.sentry.android.core.AnrIntegration.l = o1;
                        ((api.java.lang.Thread) o1).start();
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        arg2 = "AnrIntegration installed.";
                        i1 = 0;
                        o1 = null;
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg1).c(o2, arg2, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrIntegration) self).j;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.io.sentry.android.core.AnrIntegration) self).i = i1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    o1 = api.io.sentry.android.core.AnrIntegration.m;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        o0 = api.io.sentry.android.core.AnrIntegration.l;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.java.lang.Thread) o0).interrupt();
                        i0 = 0;
                        o0 = null;
                        api.io.sentry.android.core.AnrIntegration.l = o0;
                        o0 = ((api.io.sentry.android.core.AnrIntegration) self).k;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "AnrIntegration removed.";
                        i4 = 0;
                        o4 = null;
                        o4 = new api.java.lang.Object[i4];
                        ((api.io.sentry.ILogger) o0).c(o2, o3, o4);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    throw (Throwable) o0;
                case 10:
                    o1 = caughtError;
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    throw (Throwable) o1;
            }
        }
    }

    /** n(ZLio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/ApplicationNotResponding;)Ljava/lang/Throwable; */
    public static Object n(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "ANR for at least ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).getAnrTimeoutIntervalMillis();
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    arg2 = " ms.";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "Background ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA1).$toString();
                case 2:
                    oA1 = api.io.sentry.android.core.ApplicationNotResponding.$allocate();
                    arg3 = ((api.io.sentry.android.core.ApplicationNotResponding) arg3).a();
                    ((api.io.sentry.android.core.ApplicationNotResponding) oA1).$init(arg2, arg3);
                    arg2 = api.io.sentry.protocol.Mechanism.$allocate();
                    ((api.io.sentry.protocol.Mechanism) arg2).$init();
                    arg3 = "ANR";
                    ((api.io.sentry.protocol.Mechanism) arg2).j(arg3);
                    arg3 = api.io.sentry.exception.ExceptionMechanismException.$allocate();
                    o0 = ((api.io.sentry.android.core.ApplicationNotResponding) oA1).a();
                    i1 = 1;
                    ((api.io.sentry.exception.ExceptionMechanismException) arg3).$init(arg2, oA1, o0, i1);
                    return arg3;
            }
        }
    }

    /** p(Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrIntegration) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.io.sentry.android.core.AnrIntegration) self).i;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.android.core.AnrIntegration) self).R(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "SentryOptions is required";
        o0 = api.io.sentry.util.Objects.c(arg2, o0);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.android.core.AnrIntegration) self).k = o0;
        arg2 = bridge.Runtime.cast(arg2, api.io.sentry.android.core.SentryAndroidOptions.class);
        ((api.io.sentry.android.core.AnrIntegration) self).K(arg1, arg2);
        return;
    }
}
