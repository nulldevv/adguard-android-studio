package lowered.io.sentry.cache;

/** EnvelopeCache.java (io.sentry.cache.f) */
public final class EnvelopeCache {
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;

    /** <init>(Lio/sentry/q2;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA2 = 0;
        ((api.io.sentry.cache.CacheStrategy) self).$init(arg1, arg2, arg3);
        arg1 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) arg1).$init();
        ((api.io.sentry.cache.EnvelopeCache) self).n = arg1;
        arg1 = api.java.util.concurrent.CountDownLatch.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.CountDownLatch) arg1).$init(iA2);
        ((api.io.sentry.cache.EnvelopeCache) self).m = arg1;
        return;
    }

    /** B(Ljava/lang/String;)Ljava/io/File; */
    public static Object B(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.io.File.$allocate();
        o1 = "previous_session.json";
        ((api.java.io.File) o0).$init$2(arg1, o1);
        return o0;
    }

    /** C(Ljava/io/File;Ljava/lang/String;)Z */
    public static int C(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg1 = ".envelope";
        iA0 = ((api.java.lang.String) arg2).endsWith(arg1);
        return iA0;
    }

    /** u(Ljava/io/File;Ljava/lang/String;)Z */
    public static int u(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.cache.EnvelopeCache.C(arg1, arg2);
        return iA0;
    }

    /** x(Lio/sentry/q2;)Lio/sentry/cache/g; */
    public static Object x(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    i1 = ((api.io.sentry.SentryOptions) arg1).getMaxCacheItems();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "cacheDirPath is null, returning NoOpEnvelopeCache";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    arg1 = api.io.sentry.transport.NoOpEnvelopeCache.a();
                    return arg1;
                case 2:
                    o2 = api.io.sentry.cache.EnvelopeCache.$allocate();
                    ((api.io.sentry.cache.EnvelopeCache) o2).$init(arg1, o0, i1);
                    return o2;
            }
        }
    }

    /** z(Ljava/lang/String;)Ljava/io/File; */
    public static Object z(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.io.File.$allocate();
        o1 = "session.json";
        ((api.java.io.File) o0).$init$2(arg1, o1);
        return o0;
    }

    /** A(Lio/sentry/B1;)Ljava/io/File; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.io.sentry.cache.EnvelopeCache) self).n;
                        i0 = ((api.java.util.Map) o0).containsKey(arg1);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.cache.EnvelopeCache) self).n;
                        arg1 = ((api.java.util.Map) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                        block = 5; continue;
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
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = api.java.util.UUID.randomUUID();
                        ((api.java.lang.StringBuilder) o0).append$2(o1);
                        o1 = ".envelope";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        o1 = ((api.io.sentry.cache.EnvelopeCache) self).n;
                        ((api.java.util.Map) o1).put(arg1, o0);
                        arg1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.io.File.$allocate();
                        o1 = ((api.io.sentry.cache.CacheStrategy) self).j;
                        o1 = ((api.java.io.File) o1).getAbsolutePath();
                        ((api.java.io.File) o0).$init$2(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E(Lio/sentry/C;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0;
        long l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.io.sentry.util.HintUtils.g(arg1);
                    i0 = (arg1 instanceof api.io.sentry.hints.AbnormalExit ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    o0 = api.io.sentry.cache.EnvelopeCache.B(o0);
                    i1 = ((api.java.io.File) o0).exists();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 24; continue; }
                case 2:
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o3 = api.io.sentry.SentryLevel.WARNING;
                    o4 = "Previous session is not ended, we\'d need to end it.";
                    o5 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o1).c(o3, o4, o5);
                case 3:
                    try {
                        o1 = api.java.io.BufferedReader.$allocate();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        o5 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o5).$init(o0);
                        o6 = api.io.sentry.cache.CacheStrategy.l;
                        ((api.java.io.InputStreamReader) o4).$init(o5, o6);
                        ((api.java.io.BufferedReader) o1).$init(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o4 = ((api.io.sentry.util.LazyEvaluator) o4).a();
                        o4 = bridge.Runtime.cast(o4, api.io.sentry.ISerializer.class);
                        o5 = api.io.sentry.Session.class;
                        o4 = ((api.io.sentry.ISerializer) o4).c(o1, o5);
                        o4 = bridge.Runtime.cast(o4, api.io.sentry.Session.class);
                        if (o4 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.hints.AbnormalExit.class);
                        o5 = ((api.io.sentry.hints.AbnormalExit) arg1).c();
                        i6 = 0;
                        o6 = null;
                        if (o5 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        l7 = ((api.java.lang.Long) o5).longValue();
                        o5 = api.io.sentry.DateUtils.d(l7);
                        o7 = ((api.io.sentry.Session) o4).k();
                        if (o7 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i7 = ((api.java.util.Date) o5).before(o7);
                        if (i7 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o0 = "Abnormal exit happened before previous session start, not ending the session.";
                        o2 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg1).c(o3, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        ((api.java.io.Reader) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return;
                case 13:
                    arg1 = caughtError;
                    block = 23; continue;
                case 14:
                    o5 = o6;
                case 15:
                    try {
                        arg1 = ((api.io.sentry.hints.AbnormalExit) arg1).g();
                        o2 = api.io.sentry.Session$b.Abnormal;
                        i3 = 1;
                        ((api.io.sentry.Session) o4).q(o2, o6, i3, arg1);
                        ((api.io.sentry.Session) o4).d(o5);
                        ((api.io.sentry.cache.EnvelopeCache) self).J(o0, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        ((api.java.io.Reader) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    block = 25; continue;
                case 18:
                    try {
                        ((api.java.io.Reader) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 22; continue;
                case 20:
                    o0 = caughtError;
                case 21:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 22:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 23:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error processing previous session.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    block = 25; continue;
                case 24:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "No previous session file to end.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, o2);
                case 25:
                    return;
            }
        }
    }

    /** F(Ljava/io/File;Lio/sentry/B1;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.io.sentry.SentryEnvelope) arg2).c();
                    o0 = ((api.java.lang.Iterable) arg2).iterator();
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 1:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    arg2 = ((api.java.util.Iterator) arg2).next();
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.SentryEnvelopeItem.class);
                    o0 = api.io.sentry.SentryItemType.Session;
                    o1 = ((api.io.sentry.SentryEnvelopeItem) arg2).F();
                    o1 = ((api.io.sentry.SentryEnvelopeItemHeader) o1).b();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 16; continue; }
                case 2:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = api.java.io.ByteArrayInputStream.$allocate();
                        o3 = ((api.io.sentry.SentryEnvelopeItem) arg2).E();
                        ((api.java.io.ByteArrayInputStream) o2).$init(o3);
                        o3 = api.io.sentry.cache.CacheStrategy.l;
                        ((api.java.io.InputStreamReader) o1).$init(o2, o3);
                        ((api.java.io.BufferedReader) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o1 = ((api.io.sentry.util.LazyEvaluator) o1).a();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISerializer.class);
                        o2 = api.io.sentry.Session.class;
                        o1 = ((api.io.sentry.ISerializer) o1).c(o0, o2);
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.Session.class);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o1 = api.io.sentry.SentryLevel.ERROR;
                        o2 = "Item of type %s returned null by the parser.";
                        arg2 = ((api.io.sentry.SentryEnvelopeItem) arg2).F();
                        arg2 = ((api.io.sentry.SentryEnvelopeItemHeader) arg2).b();
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        ((api.io.sentry.ILogger) arg1).c(o1, o2, arg2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.io.sentry.cache.EnvelopeCache) self).J(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 18; continue;
                case 9:
                    arg1 = caughtError;
                    block = 15; continue;
                case 10:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    arg2 = caughtError;
                case 13:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    arg2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Item failed to process.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                    block = 18; continue;
                case 16:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    arg2 = ((api.io.sentry.SentryEnvelopeItem) arg2).F();
                    arg2 = ((api.io.sentry.SentryEnvelopeItemHeader) arg2).b();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    o1 = "Current envelope has a different envelope type %s";
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, arg2);
                    block = 18; continue;
                case 17:
                    arg2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Current envelope %s is empty";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                case 18:
                    return;
            }
        }
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.cache.EnvelopeCache) self).m;
                        o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                        l1 = ((api.io.sentry.SentryOptions) o1).getSessionFlushTimeoutMillis();
                        o3 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        i0 = ((api.java.util.concurrent.CountDownLatch) o0).await(l1, o3);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Timed out waiting for previous session to flush.";
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o4);
                    return i3;
            }
        }
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getCacheDirPath();
                    o2 = "last_crash";
                    ((api.java.io.File) o0).$init$2(o1, o2);
                case 1:
                    try {
                        o1 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = api.io.sentry.DateUtils.c();
                        o0 = api.io.sentry.DateUtils.g(o0);
                        o2 = api.io.sentry.cache.CacheStrategy.l;
                        o0 = ((api.java.lang.String) o0).getBytes(o2);
                        ((api.java.io.OutputStream) o1).write(o0);
                        ((api.java.io.OutputStream) o1).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.OutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 13; continue;
                case 5:
                    o0 = caughtError;
                    block = 12; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    try {
                        ((api.java.io.OutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    o1 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error writing the crash marker file to the disk";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 13:
                    return;
            }
        }
    }

    /** I(Ljava/io/File;Lio/sentry/B1;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.File) arg1).exists();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.java.io.File) arg1).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Overwriting envelope to offline storage: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = ((api.java.io.File) arg1).delete();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = ((api.java.io.File) arg1).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Failed to delete: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 3:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o0).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o1 = ((api.io.sentry.util.LazyEvaluator) o1).a();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISerializer.class);
                        ((api.io.sentry.ISerializer) o1).b(arg2, o0);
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
                    arg2 = caughtError;
                    block = 14; continue;
                case 8:
                    arg2 = caughtError;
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
                        ((api.java.lang.Throwable) arg2).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o2 = "Error writing Envelope %s to offline storage";
                    ((api.io.sentry.ILogger) o0).a(o1, arg2, o2, arg1);
                case 15:
                    return;
            }
        }
    }

    /** J(Ljava/io/File;Lio/sentry/F2;)V */
    public static void J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.File) arg1).exists();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.io.sentry.Session) arg2).j();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Overwriting session to offline storage: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = ((api.java.io.File) arg1).delete();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = ((api.java.io.File) arg1).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Failed to delete: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 3:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o0).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.io.BufferedWriter.$allocate();
                        o1 = api.java.io.OutputStreamWriter.$allocate();
                        o2 = api.io.sentry.cache.CacheStrategy.l;
                        ((api.java.io.OutputStreamWriter) o1).$init$2(o0, o2);
                        ((api.java.io.BufferedWriter) arg1).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o1 = ((api.io.sentry.util.LazyEvaluator) o1).a();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISerializer.class);
                        ((api.io.sentry.ISerializer) o1).a(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.Writer) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 23; continue;
                case 9:
                    arg1 = caughtError;
                    block = 22; continue;
                case 10:
                    arg1 = caughtError;
                    block = 17; continue;
                case 11:
                    o1 = caughtError;
                case 12:
                    try {
                        ((api.java.io.Writer) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    arg1 = caughtError;
                case 15:
                    try {
                        ((api.java.lang.Throwable) o1).addSuppressed(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    o0 = caughtError;
                case 20:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    arg2 = ((api.io.sentry.Session) arg2).j();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    o2 = "Error writing Session to offline storage: %s";
                    ((api.io.sentry.ILogger) o0).a(o1, arg1, o2, arg2);
                case 23:
                    return;
            }
        }
    }

    /** R(Lio/sentry/B1;Lio/sentry/C;)V */
    public static void R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Envelope is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = ((api.io.sentry.cache.EnvelopeCache) self).w();
                    ((api.io.sentry.cache.CacheStrategy) self).r(o0);
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    o0 = api.io.sentry.cache.EnvelopeCache.z(o0);
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    o1 = api.io.sentry.cache.EnvelopeCache.B(o1);
                    o2 = api.io.sentry.hints.SessionEnd.class;
                    i2 = api.io.sentry.util.HintUtils.h(arg2, o2);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.io.File) o0).delete();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.WARNING;
                    o5 = "Current envelope doesn\'t exist.";
                    o6 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o2).c(o4, o5, o6);
                case 3:
                    o2 = api.io.sentry.hints.AbnormalExit.class;
                    i2 = api.io.sentry.util.HintUtils.h(arg2, o2);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    ((api.io.sentry.cache.EnvelopeCache) self).E(arg2);
                case 5:
                    o2 = api.io.sentry.hints.SessionStart.class;
                    i2 = api.io.sentry.util.HintUtils.h(arg2, o2);
                    if (i2 == 0) { block = 28; continue; }
                case 6:
                    i2 = ((api.java.io.File) o0).exists();
                    if (i2 == 0) { block = 22; continue; }
                case 7:
                    o2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.WARNING;
                    o5 = "Current session is not ended, we\'d need to end it.";
                    o6 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o2).c(o4, o5, o6);
                case 8:
                    try {
                        o2 = api.java.io.BufferedReader.$allocate();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        o5 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o5).$init(o0);
                        o6 = api.io.sentry.cache.CacheStrategy.l;
                        ((api.java.io.InputStreamReader) o4).$init(o5, o6);
                        ((api.java.io.BufferedReader) o2).$init(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 9:
                    try {
                        o4 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o4 = ((api.io.sentry.util.LazyEvaluator) o4).a();
                        o4 = bridge.Runtime.cast(o4, api.io.sentry.ISerializer.class);
                        o5 = api.io.sentry.Session.class;
                        o4 = ((api.io.sentry.ISerializer) o4).c(o2, o5);
                        o4 = bridge.Runtime.cast(o4, api.io.sentry.Session.class);
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        ((api.io.sentry.cache.EnvelopeCache) self).J(o1, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = caughtError;
                    block = 16; continue;
                case 13:
                    try {
                        ((api.java.io.Reader) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 22; continue;
                case 15:
                    o1 = caughtError;
                    block = 21; continue;
                case 16:
                    try {
                        ((api.java.io.Reader) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 20; continue;
                case 18:
                    o2 = caughtError;
                case 19:
                    try {
                        ((api.java.lang.Throwable) o1).addSuppressed(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 20:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 21:
                    o2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    o5 = "Error processing session.";
                    ((api.io.sentry.ILogger) o2).b(o4, o5, o1);
                case 22:
                    ((api.io.sentry.cache.EnvelopeCache) self).F(o0, arg1);
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getCacheDirPath();
                    o2 = ".sentry-native/last_crash";
                    ((api.java.io.File) o0).$init$2(o1, o2);
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 != 0) { block = 27; continue; }
                case 23:
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getCacheDirPath();
                    o4 = "last_crash";
                    ((api.java.io.File) o1).$init$2(o2, o4);
                    i2 = ((api.java.io.File) o1).exists();
                    if (i2 == 0) { block = 27; continue; }
                case 24:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.INFO;
                    o4 = "Crash marker file exists, crashedLastRun will return true.";
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o2, o4, o3);
                    i0 = ((api.java.io.File) o1).delete();
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o3 = "Failed to delete the crash marker file. %s.";
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                case 26:
                    i0 = 1;
                case 27:
                    o1 = api.io.sentry.SentryCrashLastRunState.a();
                    ((api.io.sentry.SentryCrashLastRunState) o1).b(i0);
                    ((api.io.sentry.cache.EnvelopeCache) self).y();
                case 28:
                    o0 = ((api.io.sentry.cache.EnvelopeCache) self).A(arg1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.WARNING;
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Not adding Envelope to offline storage because it already exists: %s";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    return;
                case 30:
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = ((api.java.io.File) o0).getAbsolutePath();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "Adding Envelope to offline storage: %s";
                    ((api.io.sentry.ILogger) o1).c(o2, o4, o3);
                    ((api.io.sentry.cache.EnvelopeCache) self).I(o0, arg1);
                    arg1 = api.io.sentry.UncaughtExceptionHandlerIntegration$a.class;
                    iA1 = api.io.sentry.util.HintUtils.h(arg2, arg1);
                    if (iA1 == 0) { block = 32; continue; }
                case 31:
                    ((api.io.sentry.cache.EnvelopeCache) self).H();
                case 32:
                    return;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.cache.EnvelopeCache) self).w();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 17; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                case 3:
                    try {
                        o5 = api.java.io.BufferedInputStream.$allocate();
                        o6 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o6).$init(o4);
                        ((api.java.io.BufferedInputStream) o5).$init(o6);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o6 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o6 = ((api.io.sentry.util.LazyEvaluator) o6).a();
                        o6 = bridge.Runtime.cast(o6, api.io.sentry.ISerializer.class);
                        o6 = ((api.io.sentry.ISerializer) o6).d(o5);
                        ((api.java.util.List) o1).add(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        ((api.java.io.InputStream) o5).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 16; continue;
                case 7:
                    o5 = caughtError;
                    block = 14; continue;
                case 8:
                    o6 = caughtError;
                case 9:
                    try {
                        ((api.java.io.InputStream) o5).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    o5 = caughtError;
                case 12:
                    try {
                        ((api.java.lang.Throwable) o6).addSuppressed(o5);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) o6;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    o6 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o6 = ((api.io.sentry.SentryOptions) o6).getLogger();
                    o7 = api.io.sentry.SentryLevel.ERROR;
                    o4 = ((api.java.io.File) o4).getAbsolutePath();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o8 = "Error while reading cached envelope from file %s";
                    o4 = api.java.lang.String.format(o8, o4);
                    ((api.io.sentry.ILogger) o6).b(o7, o4, o5);
                    block = 16; continue;
                case 15:
                    o5 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o5 = ((api.io.sentry.SentryOptions) o5).getLogger();
                    o6 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = ((api.java.io.File) o4).getAbsolutePath();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o7 = "Envelope file \'%s\' disappeared while converting all cached files to envelopes.";
                    ((api.io.sentry.ILogger) o5).c(o6, o7, o4);
                case 16:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 17:
                    o0 = ((api.java.util.List) o1).iterator();
                    return o0;
            }
        }
    }

    /** p(Lio/sentry/B1;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Envelope is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = ((api.io.sentry.cache.EnvelopeCache) self).A(arg1);
                    i0 = ((api.java.io.File) arg1).exists();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = ((api.java.io.File) arg1).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Discarding envelope from cache: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = ((api.java.io.File) arg1).delete();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o2 = "Failed to delete envelope: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o2 = "Envelope was not cached: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
                case 4:
                    return;
            }
        }
    }

    /** w()[Ljava/io/File; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.cache.CacheStrategy) self).e();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    o1 = api.io.sentry.cache.e.$allocate();
                    ((api.io.sentry.cache.e) o1).$init();
                    o0 = ((api.java.io.File) o0).listFiles(o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.io.File[i0];
                    return o0;
            }
        }
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.cache.EnvelopeCache) self).m;
        ((api.java.util.concurrent.CountDownLatch) o0).countDown();
        return;
    }
}
