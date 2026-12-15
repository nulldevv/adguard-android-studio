package lowered.io.sentry.android.core;

/** AnrV2EventProcessor.java (io.sentry.android.core.I) */
public final class AnrV2EventProcessor {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object i;
    /** Lio/sentry/android/core/T; */
    public Object j;
    /** Lio/sentry/b2; */
    public Object k;

    /** <init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = api.io.sentry.android.core.ContextUtils.a(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).e = arg1;
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).i = arg2;
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).j = arg3;
        arg1 = api.io.sentry.SentryStackTraceFactory.$allocate();
        ((api.io.sentry.SentryStackTraceFactory) arg1).$init(arg2);
        arg2 = api.io.sentry.SentryExceptionFactory.$allocate();
        ((api.io.sentry.SentryExceptionFactory) arg2).$init(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).k = arg2;
        return;
    }

    /** A(Lio/sentry/u1;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).I();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "java";
                    ((api.io.sentry.SentryBaseEvent) arg1).Y(o0);
                case 2:
                    return;
            }
        }
    }

    /** B(Lio/sentry/u1;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "release.json";
                    o2 = api.java.lang.String.class;
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).Z(o0);
                case 2:
                    return;
            }
        }
    }

    /** C(Lio/sentry/a2;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0;
        long l6 = 0L, l9 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = api.java.lang.String.class;
                    o2 = "replay.json";
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o2, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.java.io.File.$allocate();
                    o3 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o3 = ((api.io.sentry.SentryOptions) o3).getCacheDirPath();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "replay_";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.File) o1).$init$2(o3, o4);
                    i1 = ((api.java.io.File) o1).exists();
                    if (i1 != 0) { block = 13; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).m(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = ((api.io.sentry.SentryOptions) o1).getCacheDirPath();
                    ((api.java.io.File) o0).$init(o1);
                    o0 = ((api.java.io.File) o0).listFiles();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 4:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    l6 = -9223372036854775808L;
                    i4 = 0;
                    o4 = null;
                case 5:
                    if (i4 >= i3) { block = 12; continue; }
                case 6:
                    o8 = ((Object[]) o0)[i4];
                    i9 = ((api.java.io.File) o8).isDirectory();
                    if (i9 == 0) { block = 11; continue; }
                case 7:
                    o9 = ((api.java.io.File) o8).getName();
                    i9 = ((api.java.lang.String) o9).startsWith(o5);
                    if (i9 == 0) { block = 11; continue; }
                case 8:
                    l9 = ((api.java.io.File) o8).lastModified();
                    i9 = Long.compare(l9, l6);
                    if (i9 <= 0) { block = 11; continue; }
                case 9:
                    l9 = ((api.java.io.File) o8).lastModified();
                    o11 = ((api.io.sentry.SentryEvent) arg1).u0();
                    l11 = ((api.java.util.Date) o11).getTime();
                    i9 = Long.compare(l9, l11);
                    if (i9 > 0) { block = 11; continue; }
                case 10:
                    l6 = ((api.java.io.File) o8).lastModified();
                    o1 = ((api.java.io.File) o8).getName();
                    i8 = 7;
                    o1 = ((api.java.lang.String) o1).substring(i8);
                case 11:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 12:
                    o0 = o1;
                case 13:
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    api.io.sentry.cache.PersistingScopeObserver.E(o1, o0, o2);
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = "replay_id";
                    ((api.java.util.AbstractMap) arg1).put(o1, o0);
                    return;
            }
        }
    }

    /** D(Lio/sentry/u1;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).K();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "request.json";
                    o2 = api.io.sentry.protocol.Request.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.Request.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).a0(o0);
                case 2:
                    return;
            }
        }
    }

    /** E(Lio/sentry/u1;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "tags.json";
                    o2 = api.java.util.Map.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(o0);
                    ((api.io.sentry.SentryBaseEvent) arg1).e0(o1);
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 5; continue; }
                case 7:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).d0(o2, o1);
                    block = 5; continue;
                case 8:
                    return;
            }
        }
    }

    /** F(Lio/sentry/u1;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).L();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "sdk-version.json";
                    o2 = api.io.sentry.protocol.SdkVersion.class;
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SdkVersion.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).b0(o0);
                case 2:
                    return;
            }
        }
    }

    /** G(Lio/sentry/u1;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                        o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j;
                        o0 = api.io.sentry.android.core.ContextUtils.q(o0, o1, o2);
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
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error getting side loaded info.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 6:
                    return;
            }
        }
    }

    /** H(Lio/sentry/a2;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).l(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).G(arg1);
        return;
    }

    /** I(Lio/sentry/a2;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "trace.json";
                    o2 = api.io.sentry.SpanContext.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.SpanContext.class);
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = ((api.io.sentry.protocol.Contexts) o1).e();
                    if (o1 != null) { block = 5; continue; }
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.io.sentry.SpanContext) o0).h();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.io.sentry.SpanContext) o0).k();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.io.sentry.protocol.Contexts) arg1).m(o0);
                case 5:
                    return;
            }
        }
    }

    /** J(Lio/sentry/a2;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "transaction.json";
                    o2 = api.java.lang.String.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.io.sentry.SentryEvent) arg1).v0();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryEvent) arg1).G0(o0);
                case 2:
                    return;
            }
        }
    }

    /** K(Lio/sentry/u1;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).Q();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "user.json";
                    o2 = api.io.sentry.protocol.User.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.User.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).f0(o0);
                case 2:
                    return;
            }
        }
    }

    /** a(Lio/sentry/a2;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).B(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).u(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).t(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).r(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).F(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).o(arg1, arg2);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).z(arg1);
        return;
    }

    /** b(Lio/sentry/a2;Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).D(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).K(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).E(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).p(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).w(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).q(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).J(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).x(arg1, arg2);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).y(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).I(arg1);
        ((api.io.sentry.android.core.AnrV2EventProcessor) self).C(arg1);
        return;
    }

    /** c(Ljava/util/List;)Lio/sentry/protocol/x; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryThread.class);
                    o1 = ((api.io.sentry.protocol.SentryThread) o0).m();
                    if (o1 == null) { block = 2; continue; }
                case 4:
                    o2 = "main";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 == 0) { block = 2; continue; }
                case 5:
                    return o0;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d()Lio/sentry/protocol/e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.Device.$allocate();
                    ((api.io.sentry.protocol.Device) o0).$init();
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    i1 = ((api.io.sentry.SentryOptions) o1).isSendDefaultPii();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                    o1 = api.io.sentry.android.core.ContextUtils.e(o1);
                    ((api.io.sentry.protocol.Device) o0).g0(o1);
                case 2:
                    o1 = api.android.os.Build.MANUFACTURER;
                    ((api.io.sentry.protocol.Device) o0).c0(o1);
                    o1 = api.android.os.Build.BRAND;
                    ((api.io.sentry.protocol.Device) o0).Q(o1);
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.g(o1);
                    ((api.io.sentry.protocol.Device) o0).V(o1);
                    o1 = api.android.os.Build.MODEL;
                    ((api.io.sentry.protocol.Device) o0).e0(o1);
                    o1 = api.android.os.Build.ID;
                    ((api.io.sentry.protocol.Device) o0).f0(o1);
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j;
                    o1 = api.io.sentry.android.core.ContextUtils.d(o1);
                    ((api.io.sentry.protocol.Device) o0).M(o1);
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.i(o1, o2);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).g(o1);
                    ((api.io.sentry.protocol.Device) o0).d0(o1);
                case 4:
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j;
                    o1 = ((api.io.sentry.android.core.BuildInfoProvider) o1).f();
                    ((api.io.sentry.protocol.Device) o0).p0(o1);
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.f(o1, o2);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i2 = ((api.android.util.DisplayMetrics) o1).widthPixels;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.io.sentry.protocol.Device) o0).o0(o2);
                    i2 = ((api.android.util.DisplayMetrics) o1).heightPixels;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.io.sentry.protocol.Device) o0).n0(o2);
                    i2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o1).density);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((api.io.sentry.protocol.Device) o0).l0(o2);
                    i1 = ((api.android.util.DisplayMetrics) o1).densityDpi;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.protocol.Device) o0).m0(o1);
                case 6:
                    o1 = ((api.io.sentry.protocol.Device) o0).J();
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e();
                    ((api.io.sentry.protocol.Device) o0).Y(o1);
                case 8:
                    o1 = api.io.sentry.android.core.internal.util.CpuInfoUtils.a();
                    o1 = ((api.io.sentry.android.core.internal.util.CpuInfoUtils) o1).c();
                    i2 = ((api.java.util.List) o1).isEmpty();
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = api.java.util.Collections.max(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Integer) o2).doubleValue());
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((api.io.sentry.protocol.Device) o0).k0(o2);
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.protocol.Device) o0).j0(o1);
                case 10:
                    return o0;
            }
        }
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                        o0 = api.io.sentry.android.core.Installation.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error getting installationId.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** g(Landroid/app/ActivityManager$MemoryInfo;)Ljava/lang/Long; */
    public static Object g(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.android.app.ActivityManager$MemoryInfo) arg1).totalMem;
        arg1 = api.java.lang.Long.valueOf(l0);
        return arg1;
    }

    /** h()Lio/sentry/protocol/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.OperatingSystem.$allocate();
                    ((api.io.sentry.protocol.OperatingSystem) o0).$init();
                    o1 = "Android";
                    ((api.io.sentry.protocol.OperatingSystem) o0).j(o1);
                    o1 = api.android.os.Build$VERSION.RELEASE;
                    ((api.io.sentry.protocol.OperatingSystem) o0).m(o1);
                    o1 = api.android.os.Build.DISPLAY;
                    ((api.io.sentry.protocol.OperatingSystem) o0).h(o1);
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o1 = api.io.sentry.android.core.ContextUtils.h(o1);
                        ((api.io.sentry.protocol.OperatingSystem) o0).i(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Error getting OperatingSystem.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                case 4:
                    return o0;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.io.sentry.util.HintUtils.g(arg2);
                    i0 = (arg2 instanceof api.io.sentry.hints.Backfillable ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    o2 = "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                    return arg1;
                case 2:
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).v(arg1, arg2);
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).A(arg1);
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).k(arg1);
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).s(arg1);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.hints.Backfillable.class);
                    i0 = ((api.io.sentry.hints.Backfillable) o0).a();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "The event is Backfillable, but should not be enriched, skipping.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                    return arg1;
                case 4:
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).b(arg1, arg2);
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).a(arg1, arg2);
                    ((api.io.sentry.android.core.AnrV2EventProcessor) self).H(arg1);
                    return arg1;
            }
        }
    }

    /** j(Ljava/lang/Object;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.io.sentry.hints.AbnormalExit ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.hints.AbnormalExit.class);
                    arg1 = ((api.io.sentry.hints.AbnormalExit) arg1).g();
                    o0 = "anr_background";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** k(Lio/sentry/u1;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).c();
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).h();
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.io.sentry.protocol.Contexts) o2).j(o1);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.io.sentry.protocol.OperatingSystem) o0).g();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.lang.String) o1).isEmpty();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "os_";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.java.lang.String) o1).trim();
                    o3 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 5; continue;
                case 4:
                    o1 = "os_1";
                case 5:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.java.util.AbstractMap) arg1).put(o1, o0);
                case 6:
                    return;
            }
        }
    }

    /** l(Lio/sentry/u1;)V */
    public static void l(Object self, Object arg1) throws Throwable {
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
                    arg1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e();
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

    /** m(Lio/sentry/a2;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "replay-error-sample-rate.json";
                    o2 = api.java.lang.String.class;
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    try {
                        l2 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                        o0 = api.io.sentry.util.SentryRandom.a();
                        l4 = Double.doubleToRawLongBits(((api.io.sentry.util.Random) o0).c());
                        i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                        if (i0 >= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "Not capturing replay for ANR %s due to not being sampled.";
                        arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.io.sentry.ILogger) o0).c(o2, o3, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return i1;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error parsing replay sample rate.";
                    ((api.io.sentry.ILogger) o0).b(o2, o3, arg1);
                    return i1;
            }
        }
    }

    /** n(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        return arg1;
    }

    /** o(Lio/sentry/u1;Ljava/lang/Object;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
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
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o1 = api.io.sentry.android.core.ContextUtils.c(o1, o2);
                    ((api.io.sentry.protocol.App) o0).n(o1);
                    iA2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j(arg2);
                    iA2 = iA2 ^ 1;
                    arg2 = api.java.lang.Boolean.valueOf(iA2);
                    ((api.io.sentry.protocol.App) o0).q(arg2);
                    arg2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).e;
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j;
                    arg2 = api.io.sentry.android.core.ContextUtils.k(arg2, o1, o2);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = ((api.android.content.pm.PackageInfo) arg2).packageName;
                    ((api.io.sentry.protocol.App) o0).m(arg2);
                case 4:
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).J();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).J();
                    block = 7; continue;
                case 6:
                    arg2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "release.json";
                    o2 = api.java.lang.String.class;
                    arg2 = api.io.sentry.cache.PersistingOptionsObserver.b(arg2, o1, o2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                case 7:
                    if (arg2 == null) { block = 12; continue; }
                case 8:
                    i1 = 64;
                case 9:
                    try {
                        i1 = ((api.java.lang.String) arg2).indexOf(i1);
                        i1 = i1 + 1;
                        i2 = 43;
                        i3 = ((api.java.lang.String) arg2).indexOf(i2);
                        o1 = ((api.java.lang.String) arg2).substring(i1, i3);
                        i2 = ((api.java.lang.String) arg2).indexOf(i2);
                        i2 = i2 + 1;
                        o2 = ((api.java.lang.String) arg2).substring(i2);
                        ((api.io.sentry.protocol.App) o0).p(o1);
                        ((api.io.sentry.protocol.App) o0).l(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Failed to parse release from scope cache: %s";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    ((api.io.sentry.ILogger) o1).c(o2, o3, arg2);
                case 12:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    ((api.io.sentry.protocol.Contexts) arg1).f(o0);
                    return;
            }
        }
    }

    /** p(Lio/sentry/u1;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = api.io.sentry.Breadcrumb$a.$allocate();
                    ((api.io.sentry.Breadcrumb$a) o1).$init();
                    o2 = "breadcrumbs.json";
                    o3 = api.java.util.List.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.C(o0, o2, o3, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).B();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(o0);
                    ((api.io.sentry.SentryBaseEvent) arg1).R(o1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).B();
                    ((api.java.util.List) arg1).addAll(o0);
                case 5:
                    return;
            }
        }
    }

    /** q(Lio/sentry/u1;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "contexts.json";
                    o2 = api.io.sentry.protocol.Contexts.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.Contexts.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o1 = api.io.sentry.protocol.Contexts.$allocate();
                    ((api.io.sentry.protocol.Contexts) o1).$init(o0);
                    o0 = ((api.java.util.AbstractMap) o1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o3 = "trace";
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    i3 = ((api.java.lang.String) o3).$equals(o4);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    i3 = (o2 instanceof api.io.sentry.SpanContext ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i3 = ((api.java.util.AbstractMap) arg1).containsKey(o3);
                    if (i3 != 0) { block = 3; continue; }
                case 8:
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.java.util.AbstractMap) arg1).put(o1, o2);
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** r(Lio/sentry/u1;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).D();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.protocol.DebugMeta.$allocate();
                    ((api.io.sentry.protocol.DebugMeta) o0).$init();
                case 2:
                    o1 = ((api.io.sentry.protocol.DebugMeta) o0).c();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.io.sentry.protocol.DebugMeta) o0).d(o1);
                case 4:
                    o1 = ((api.io.sentry.protocol.DebugMeta) o0).c();
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o3 = "proguard-uuid.json";
                    o4 = api.java.lang.String.class;
                    o2 = api.io.sentry.cache.PersistingOptionsObserver.b(o2, o3, o4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o3 = api.io.sentry.protocol.DebugImage.$allocate();
                    ((api.io.sentry.protocol.DebugImage) o3).$init();
                    o4 = "proguard";
                    ((api.io.sentry.protocol.DebugImage) o3).setType(o4);
                    ((api.io.sentry.protocol.DebugImage) o3).setUuid(o2);
                    ((api.java.util.List) o1).add(o3);
                case 7:
                    ((api.io.sentry.SentryBaseEvent) arg1).S(o0);
                case 8:
                    return;
            }
        }
    }

    /** s(Lio/sentry/u1;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).d();
                    ((api.io.sentry.protocol.Contexts) arg1).h(o0);
                case 2:
                    return;
            }
        }
    }

    /** t(Lio/sentry/u1;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).E();
                    o1 = api.java.lang.String.class;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o2 = "dist.json";
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o2, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).T(o0);
                case 2:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).E();
                    if (o0 != null) { block = 8; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o2 = "release.json";
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o2, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    i1 = 43;
                case 5:
                    try {
                        i1 = ((api.java.lang.String) o0).indexOf(i1);
                        i1 = i1 + 1;
                        o1 = ((api.java.lang.String) o0).substring(i1);
                        ((api.io.sentry.SentryBaseEvent) arg1).T(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.WARNING;
                    o2 = "Failed to parse release from scope cache: %s";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) arg1).c(o1, o2, o0);
                case 8:
                    return;
            }
        }
    }

    /** u(Lio/sentry/u1;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).F();
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "environment.json";
                    o2 = api.java.lang.String.class;
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o0 = ((api.io.sentry.SentryOptions) o0).getEnvironment();
                case 4:
                    ((api.io.sentry.SentryBaseEvent) arg1).U(o0);
                case 5:
                    return;
            }
        }
    }

    /** v(Lio/sentry/a2;Ljava/lang/Object;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.Mechanism.$allocate();
                    ((api.io.sentry.protocol.Mechanism) o0).$init();
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.hints.Backfillable.class);
                    i1 = ((api.io.sentry.hints.Backfillable) o1).a();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "HistoricalAppExitInfo";
                    ((api.io.sentry.protocol.Mechanism) o0).j(o1);
                    block = 3; continue;
                case 2:
                    o1 = "AppExitInfo";
                    ((api.io.sentry.protocol.Mechanism) o0).j(o1);
                case 3:
                    iA2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j(arg2);
                    o1 = "ANR";
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = "Background ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) arg2).$toString();
                case 5:
                    arg2 = api.io.sentry.android.core.ApplicationNotResponding.$allocate();
                    o2 = api.java.lang.Thread.currentThread();
                    ((api.io.sentry.android.core.ApplicationNotResponding) arg2).$init(o1, o2);
                    o1 = ((api.io.sentry.SentryEvent) arg1).t0();
                    o1 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).c(o1);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.io.sentry.protocol.SentryThread.$allocate();
                    ((api.io.sentry.protocol.SentryThread) o1).$init();
                    o2 = api.io.sentry.protocol.SentryStackTrace.$allocate();
                    ((api.io.sentry.protocol.SentryStackTrace) o2).$init();
                    ((api.io.sentry.protocol.SentryThread) o1).y(o2);
                case 7:
                    o2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).k;
                    arg2 = ((api.io.sentry.SentryExceptionFactory) o2).e(o1, o0, arg2);
                    ((api.io.sentry.SentryEvent) arg1).z0(arg2);
                    return;
            }
        }
    }

    /** w(Lio/sentry/u1;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "extras.json";
                    o2 = api.java.util.Map.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).H();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(o0);
                    ((api.io.sentry.SentryBaseEvent) arg1).X(o1);
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).H();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 5; continue; }
                case 7:
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).H();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 5; continue;
                case 8:
                    return;
            }
        }
    }

    /** x(Lio/sentry/a2;Ljava/lang/Object;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "fingerprint.json";
                    o2 = api.java.util.List.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o1 = ((api.io.sentry.SentryEvent) arg1).q0();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryEvent) arg1).A0(o0);
                case 2:
                    iA2 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).j(arg2);
                    o0 = ((api.io.sentry.SentryEvent) arg1).q0();
                    if (o0 != null) { block = 7; continue; }
                case 3:
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = "background-anr";
                    block = 6; continue;
                case 5:
                    arg2 = "foreground-anr";
                case 6:
                    o0 = "{{ default }}";
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) arg2};
                    arg2 = api.java.util.Arrays.asList(arg2);
                    ((api.io.sentry.SentryEvent) arg1).A0(arg2);
                case 7:
                    return;
            }
        }
    }

    /** y(Lio/sentry/a2;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "level.json";
                    o2 = api.io.sentry.SentryLevel.class;
                    o0 = api.io.sentry.cache.PersistingScopeObserver.B(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryLevel.class);
                    o1 = ((api.io.sentry.SentryEvent) arg1).r0();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryEvent) arg1).B0(o0);
                case 2:
                    return;
            }
        }
    }

    /** z(Lio/sentry/u1;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2EventProcessor) self).i;
                    o1 = "tags.json";
                    o2 = api.java.util.Map.class;
                    o0 = api.io.sentry.cache.PersistingOptionsObserver.b(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(o0);
                    ((api.io.sentry.SentryBaseEvent) arg1).e0(o1);
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 5; continue; }
                case 7:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).d0(o2, o1);
                    block = 5; continue;
                case 8:
                    return;
            }
        }
    }
}
