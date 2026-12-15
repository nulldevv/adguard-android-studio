package lowered.io.sentry.android.core.cache;

/** AndroidEnvelopeCache.java (io.sentry.android.core.cache.b) */
public final class AndroidEnvelopeCache {
    /** Lio/sentry/transport/p; */
    public Object o;

    /** <init>(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.internal.util.AndroidCurrentDateProvider.b();
        ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/transport/p;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
        o1 = "cacheDirPath must not be null";
        o0 = api.io.sentry.util.Objects.c(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        i1 = ((api.io.sentry.SentryOptions) arg1).getMaxCacheItems();
        ((api.io.sentry.cache.EnvelopeCache) self).$init(arg1, o0, i1);
        ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) self).o = arg2;
        return;
    }

    /** K(Lio/sentry/android/core/cache/b;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/AnrV2Integration$b;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) arg1).M(arg2, arg3);
        return;
    }

    /** L(Lio/sentry/q2;)Z */
    public static int L(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getOutboxPath();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Outbox path is null, the startup crash marker file does not exist";
                    o3 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o3);
                    return i1;
                case 2:
                    o2 = api.java.io.File.$allocate();
                    o3 = "startup_crash";
                    ((api.java.io.File) o2).$init$2(o0, o3);
                case 3:
                    try {
                        i0 = ((api.java.io.File) o2).exists();
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.io.File) o2).delete();
                        if (i3 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o4 = api.io.sentry.SentryLevel.ERROR;
                        o5 = "Failed to delete the startup crash marker file. %s.";
                        o2 = ((api.java.io.File) o2).getAbsolutePath();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) o3).c(o4, o5, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    block = 9; continue;
                case 8:
                    return i0;
                case 9:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error reading/deleting the startup crash marker file on the disk";
                    ((api.io.sentry.ILogger) arg1).b(o2, o3, o0);
                    return i1;
            }
        }
    }

    /** N(Lio/sentry/q2;)Ljava/lang/Long; */
    public static Object N(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    o1 = "Cache dir path should be set for getting ANRs reported";
                    o0 = api.io.sentry.util.Objects.c(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.java.io.File.$allocate();
                    o2 = "last_anr_report";
                    ((api.java.io.File) o1).$init$2(o0, o2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i2 = ((api.java.io.File) o1).exists();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.io.File) o1).canRead();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = api.io.sentry.util.FileUtils.c(o1);
                        o2 = "null";
                        i2 = ((api.java.lang.String) o1).$equals(o2);
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.java.lang.String) o1).trim();
                        l1 = api.java.lang.Long.parseLong(o1);
                        o0 = api.java.lang.Long.valueOf(l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = "Last ANR marker does not exist. %s.";
                        o1 = ((api.java.io.File) o1).getAbsolutePath();
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error reading last ANR marker";
                    ((api.io.sentry.ILogger) arg1).b(o2, o3, o1);
                case 11:
                    return o0;
            }
        }
    }

    /** M(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/AnrV2Integration$b;)V */
    public static void M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        arg2 = ((api.io.sentry.android.core.AnrV2Integration$b) arg2).c();
        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
        o0 = api.io.sentry.SentryLevel.DEBUG;
        o1 = "Writing last reported ANR marker with timestamp %d";
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
        ((api.io.sentry.ILogger) arg1).c(o0, o1, o2);
        ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) self).O(arg2);
        return;
    }

    /** O(Ljava/lang/Long;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getCacheDirPath();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Cache dir path is null, the ANR marker will not be written";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    return;
                case 2:
                    o1 = api.java.io.File.$allocate();
                    o2 = "last_anr_report";
                    ((api.java.io.File) o1).$init$2(o0, o2);
                case 3:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.String.valueOf(arg1);
                        o1 = api.io.sentry.cache.CacheStrategy.l;
                        arg1 = ((api.java.lang.String) arg1).getBytes(o1);
                        ((api.java.io.OutputStream) o0).write(arg1);
                        ((api.java.io.OutputStream) o0).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 15; continue;
                case 7:
                    arg1 = caughtError;
                    block = 14; continue;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    o0 = caughtError;
                case 12:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error writing the ANR marker to the disk";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 15:
                    return;
            }
        }
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getOutboxPath();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Outbox path is null, the startup crash marker file will not be written";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return;
                case 2:
                    o1 = api.java.io.File.$allocate();
                    o2 = "startup_crash";
                    ((api.java.io.File) o1).$init$2(o0, o2);
                case 3:
                    try {
                        ((api.java.io.File) o1).createNewFile();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error writing the startup crash marker file to the disk";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 6:
                    return;
            }
        }
    }

    /** R(Lio/sentry/B1;Lio/sentry/C;)V */
    public static void R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.cache.EnvelopeCache) self).$parent$R(arg1, arg2);
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
                    o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).o();
                    o1 = api.io.sentry.UncaughtExceptionHandlerIntegration$a.class;
                    i1 = api.io.sentry.util.HintUtils.h(arg2, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.io.sentry.android.core.performance.TimeSpan) o0).q();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) self).o;
                    l1 = ((api.io.sentry.transport.ICurrentDateProvider) o1).a();
                    l3 = ((api.io.sentry.android.core.performance.TimeSpan) o0).n();
                    l1 = l1 - l3;
                    l3 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).getStartupCrashDurationThresholdMillis();
                    i0 = Long.compare(l1, l3);
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = api.java.lang.Long.valueOf(l1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.";
                    ((api.io.sentry.ILogger) o0).c(o3, o2, o1);
                    ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) self).P();
                case 4:
                    o0 = api.io.sentry.android.core.cache.a.$allocate();
                    ((api.io.sentry.android.core.cache.a) o0).$init(self, arg1);
                    arg1 = api.io.sentry.android.core.AnrV2Integration$b.class;
                    api.io.sentry.util.HintUtils.o(arg2, arg1, o0);
                    return;
            }
        }
    }
}
