package lowered.io.sentry.android.core;

/** DefaultAndroidEventProcessor.java (io.sentry.android.core.Z) */
public final class DefaultAndroidEventProcessor {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/android/core/T; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;
    /** Ljava/util/concurrent/Future; */
    public Object k;

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        o0 = "The application context is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).e = arg1;
        arg1 = "The BuildInfoProvider is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.BuildInfoProvider.class);
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).i = arg1;
        arg1 = "The options object is required.";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j = arg1;
        arg1 = api.java.util.concurrent.Executors.newSingleThreadExecutor();
        arg2 = api.io.sentry.android.core.Y.$allocate();
        ((api.io.sentry.android.core.Y) arg2).$init(self, arg3);
        arg2 = ((api.java.util.concurrent.ExecutorService) arg1).submit(arg2);
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).k = arg2;
        ((api.java.util.concurrent.ExecutorService) arg1).shutdown();
        return;
    }

    /** a(Lio/sentry/android/core/Z;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/a0; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) arg1).c(arg2);
        return arg1;
    }

    /** b(Lio/sentry/a2;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.SentryEvent) arg1).p0();
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 9; continue; }
                case 2:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 - i1;
                    o0 = ((api.java.util.List) arg1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryException.class);
                    o1 = ((api.io.sentry.protocol.SentryException) o0).h();
                    o2 = "java.lang";
                    i1 = ((api.java.lang.String) o2).$equals(o1);
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.io.sentry.protocol.SentryException) o0).i();
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    o0 = ((api.io.sentry.protocol.SentryStackTrace) o0).d();
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.util.List) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.SentryStackFrame.class);
                    o2 = "com.android.internal.os.RuntimeInit$MethodAndArgsCaller";
                    o1 = ((api.io.sentry.protocol.SentryStackFrame) o1).r();
                    i1 = ((api.java.lang.String) o2).$equals(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 8:
                    api.java.util.Collections.reverse(arg1);
                case 9:
                    return;
            }
        }
    }

    /** d(Lio/sentry/u1;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).c();
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).k;
                        o1 = ((api.java.util.concurrent.Future) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.android.core.DeviceInfoUtil.class);
                        o1 = ((api.io.sentry.android.core.DeviceInfoUtil) o1).j();
                        o2 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                        ((api.io.sentry.protocol.Contexts) o2).j(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Failed to retrieve os system";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                case 4:
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    o1 = ((api.io.sentry.protocol.OperatingSystem) o0).g();
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.lang.String) o1).isEmpty();
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "os_";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.java.lang.String) o1).trim();
                    o3 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 9; continue;
                case 8:
                    o1 = "os_1";
                case 9:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.java.util.AbstractMap) arg1).put(o1, o0);
                case 10:
                    return;
            }
        }
    }

    /** e(Lio/sentry/u1;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).Q();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.protocol.User.$allocate();
                    ((api.io.sentry.protocol.User) o0).$init();
                    ((api.io.sentry.SentryBaseEvent) arg1).f0(o0);
                case 2:
                    arg1 = ((api.io.sentry.protocol.User) o0).k();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).e;
                    arg1 = api.io.sentry.android.core.Installation.a(arg1);
                    ((api.io.sentry.protocol.User) o0).n(arg1);
                case 4:
                    arg1 = ((api.io.sentry.protocol.User) o0).l();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = "{{auto}}";
                    ((api.io.sentry.protocol.User) o0).o(arg1);
                case 6:
                    return;
            }
        }
    }

    /** o(Lio/sentry/u1;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).k;
                        o0 = ((api.java.util.concurrent.Future) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.DeviceInfoUtil.class);
                        o0 = ((api.io.sentry.android.core.DeviceInfoUtil) o0).l();
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.io.sentry.android.core.ContextUtils$a) o0).a();
                        o0 = ((api.java.util.Map) o0).entrySet();
                        o0 = ((api.java.util.Set) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        ((api.io.sentry.SentryBaseEvent) arg1).d0(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting side loaded info.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 6:
                    return;
            }
        }
    }

    /** p(Lio/sentry/a2;Lio/sentry/C;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEvent) arg1).t0();
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    iA2 = api.io.sentry.util.HintUtils.i(arg2);
                    arg1 = ((api.io.sentry.SentryEvent) arg1).t0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryThread.class);
                    o1 = api.io.sentry.android.core.internal.util.AndroidMainThreadChecker.b();
                    i1 = ((api.io.sentry.android.core.internal.util.AndroidMainThreadChecker) o1).d(o0);
                    o2 = ((api.io.sentry.protocol.SentryThread) o0).o();
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.protocol.SentryThread) o0).r(o2);
                case 5:
                    if (iA2 != 0) { block = 2; continue; }
                case 6:
                    o2 = ((api.io.sentry.protocol.SentryThread) o0).p();
                    if (o2 != null) { block = 2; continue; }
                case 7:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.protocol.SentryThread) o0).v(o1);
                    block = 2; continue;
                case 8:
                    return;
            }
        }
    }

    /** q(Lio/sentry/u1;Lio/sentry/C;)Z */
    public static int q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = api.io.sentry.util.HintUtils.u(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg2 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Event was cached so not applying data relevant to the current app execution/version: %s";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** c(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/a0; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).e;
        arg1 = api.io.sentry.android.core.DeviceInfoUtil.i(o0, arg1);
        return arg1;
    }

    /** f(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/r2; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).q(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).g(arg1, arg2);
                case 2:
                    iA2 = 0;
                    arg2 = null;
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j(arg1, iA2, i0);
                    return arg1;
            }
        }
    }

    /** g(Lio/sentry/u1;Lio/sentry/C;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.protocol.App.$allocate();
                    ((api.io.sentry.protocol.App) o0).$init();
                case 2:
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).h(o0, arg2);
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).m(arg1, o0);
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.io.sentry.protocol.Contexts) arg1).f(o0);
                    return;
            }
        }
    }

    /** h(Lio/sentry/protocol/a;Lio/sentry/C;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).e;
                    o1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o0 = api.io.sentry.android.core.ContextUtils.c(o0, o1);
                    ((api.io.sentry.protocol.App) arg1).n(o0);
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).i(o1);
                    i1 = ((api.io.sentry.android.core.performance.TimeSpan) o0).q();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.performance.TimeSpan) o0).k();
                    o0 = api.io.sentry.DateUtils.n(o0);
                    ((api.io.sentry.protocol.App) arg1).o(o0);
                case 2:
                    iA2 = api.io.sentry.util.HintUtils.i(arg2);
                    if (iA2 != 0) { block = 6; continue; }
                case 3:
                    arg2 = ((api.io.sentry.protocol.App) arg1).k();
                    if (arg2 != null) { block = 6; continue; }
                case 4:
                    arg2 = api.io.sentry.android.core.AppState.a();
                    arg2 = ((api.io.sentry.android.core.AppState) arg2).b();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    iA2 = iA2 ^ 1;
                    arg2 = api.java.lang.Boolean.valueOf(iA2);
                    ((api.io.sentry.protocol.App) arg1).q(arg2);
                case 6:
                    return;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).q(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).g(arg1, arg2);
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).p(arg1, arg2);
                case 2:
                    iA2 = 1;
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j(arg1, iA2, i0);
                    api.io.sentry.android.core.DefaultAndroidEventProcessor.b(arg1);
                    return arg1;
            }
        }
    }

    /** j(Lio/sentry/u1;ZZ)V */
    public static void j(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).e(arg1);
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).k(arg1, arg2, arg3);
        ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).o(arg1);
        return;
    }

    /** k(Lio/sentry/u1;ZZ)V */
    public static void k(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).b();
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                        o1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).k;
                        o1 = ((api.java.util.concurrent.Future) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.android.core.DeviceInfoUtil.class);
                        oA2 = ((api.io.sentry.android.core.DeviceInfoUtil) o1).a(arg2, arg3);
                        ((api.io.sentry.protocol.Contexts) o0).h(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA2 = caughtError;
                    oA3 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    oA3 = ((api.io.sentry.SentryOptions) oA3).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to retrieve device info";
                    ((api.io.sentry.ILogger) oA3).b(o0, o1, oA2);
                case 4:
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).d(arg1);
                case 5:
                    return;
            }
        }
    }

    /** l(Lio/sentry/u1;Ljava/lang/String;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).E();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryBaseEvent) arg1).T(arg2);
                case 2:
                    return;
            }
        }
    }

    /** m(Lio/sentry/u1;Lio/sentry/protocol/a;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).e;
                    o1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).i;
                    i3 = 4096;
                    o0 = api.io.sentry.android.core.ContextUtils.j(o0, i3, o1, o2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).i;
                    o1 = api.io.sentry.android.core.ContextUtils.l(o0, o1);
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).l(arg1, o1);
                    arg1 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).i;
                    api.io.sentry.android.core.ContextUtils.r(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** n(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).q(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).g(arg1, arg2);
                case 2:
                    iA2 = 0;
                    arg2 = null;
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) self).j(arg1, iA2, i0);
                    return arg1;
            }
        }
    }
}
