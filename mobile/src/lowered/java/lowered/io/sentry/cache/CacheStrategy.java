package lowered.io.sentry.cache;

/** CacheStrategy.java (io.sentry.cache.c) */
public final class CacheStrategy {
    /** Ljava/nio/charset/Charset; */
    public static Object l;
    /** Lio/sentry/q2; */
    public Object e;
    /** Lio/sentry/util/m; */
    public Object i;
    /** Ljava/io/File; */
    public Object j;
    public int k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.cache.CacheStrategy.l = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.util.LazyEvaluator.$allocate();
        o1 = api.io.sentry.cache.a.$allocate();
        ((api.io.sentry.cache.a) o1).$init(self);
        ((api.io.sentry.util.LazyEvaluator) o0).$init(o1);
        ((api.io.sentry.cache.CacheStrategy) self).i = o0;
        o0 = "Directory is required.";
        api.io.sentry.util.Objects.c(arg2, o0);
        o0 = "SentryOptions is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.cache.CacheStrategy) self).e = arg1;
        arg1 = api.java.io.File.$allocate();
        ((api.java.io.File) arg1).$init(arg2);
        ((api.io.sentry.cache.CacheStrategy) self).j = arg1;
        ((api.io.sentry.cache.CacheStrategy) self).k = arg3;
        return;
    }

    /** a(Lio/sentry/cache/c;)Lio/sentry/Z; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.cache.CacheStrategy) arg1).k();
        return arg1;
    }

    /** b(Ljava/io/File;Ljava/io/File;)I */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.cache.CacheStrategy.l(arg1, arg2);
        return iA0;
    }

    /** l(Ljava/io/File;Ljava/io/File;)I */
    public static int l(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        l0 = ((api.java.io.File) arg1).lastModified();
        lA0 = ((api.java.io.File) arg2).lastModified();
        iA0 = api.java.lang.Long.compare(l0, lA0);
        return iA0;
    }

    /** c(Lio/sentry/B1;Lio/sentry/Y1;)Lio/sentry/B1; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.io.sentry.SentryEnvelope) arg1).c();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.SentryEnvelopeItem.class);
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) o0).add(arg2);
                    arg2 = api.io.sentry.SentryEnvelope.$allocate();
                    arg1 = ((api.io.sentry.SentryEnvelope) arg1).b();
                    ((api.io.sentry.SentryEnvelope) arg2).$init(arg1, o0);
                    return arg2;
            }
        }
    }

    /** d(Lio/sentry/B1;)Lio/sentry/F2; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.SentryEnvelope) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryEnvelopeItem.class);
                    i1 = ((api.io.sentry.cache.CacheStrategy) self).g(o0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).q(o0);
                    return arg1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    i0 = ((api.java.io.File) o0).isDirectory();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    i0 = ((api.java.io.File) o0).canWrite();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    i0 = ((api.java.io.File) o0).canRead();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = ((api.io.sentry.cache.CacheStrategy) self).j;
                    o2 = ((api.java.io.File) o2).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "The directory for caching files is inaccessible.: %s";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** g(Lio/sentry/Y1;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.io.sentry.SentryEnvelopeItem) arg1).F();
                    arg1 = ((api.io.sentry.SentryEnvelopeItemHeader) arg1).b();
                    o0 = api.io.sentry.SentryItemType.Session;
                    iA1 = ((api.java.lang.Object) arg1).$equals(o0);
                    return iA1;
            }
        }
    }

    /** h(Lio/sentry/B1;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.SentryEnvelope) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** j(Lio/sentry/F2;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Session) arg1).l();
                    o1 = api.io.sentry.Session$b.Ok;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.io.sentry.Session) arg1).j();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** k()Lio/sentry/Z; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
        o0 = ((api.io.sentry.SentryOptions) o0).getSerializer();
        return o0;
    }

    /** m(Ljava/io/File;[Ljava/io/File;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).o(arg1);
                    if (arg1 == null) { block = 35; continue; }
                case 1:
                    i0 = ((api.io.sentry.cache.CacheStrategy) self).h(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 35; continue;
                case 3:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getClientReportRecorder();
                    o1 = api.io.sentry.clientreport.DiscardReason.CACHE_OVERFLOW;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o0).b(o1, arg1);
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).d(arg1);
                    if (arg1 == null) { block = 35; continue; }
                case 4:
                    i0 = ((api.io.sentry.cache.CacheStrategy) self).j(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 35; continue;
                case 6:
                    o0 = ((api.io.sentry.Session) arg1).g();
                    if (o0 == null) { block = 35; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 35; continue;
                case 9:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 10:
                    if (i1 >= i0) { block = 35; continue; }
                case 11:
                    o2 = ((Object[]) arg2)[i1];
                    o3 = ((api.io.sentry.cache.CacheStrategy) self).o(o2);
                    if (o3 == null) { block = 34; continue; }
                case 12:
                    i4 = ((api.io.sentry.cache.CacheStrategy) self).h(o3);
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    block = 34; continue;
                case 14:
                    o4 = ((api.io.sentry.SentryEnvelope) o3).c();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 15:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 30; continue; }
                case 16:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.io.sentry.SentryEnvelopeItem.class);
                    i7 = ((api.io.sentry.cache.CacheStrategy) self).g(o5);
                    if (i7 != 0) { block = 18; continue; }
                case 17:
                    block = 15; continue;
                case 18:
                    o5 = ((api.io.sentry.cache.CacheStrategy) self).q(o5);
                    if (o5 == null) { block = 15; continue; }
                case 19:
                    i7 = ((api.io.sentry.cache.CacheStrategy) self).j(o5);
                    if (i7 != 0) { block = 21; continue; }
                case 20:
                    block = 15; continue;
                case 21:
                    o7 = ((api.io.sentry.Session) o5).g();
                    if (o7 == null) { block = 24; continue; }
                case 22:
                    i7 = ((api.java.lang.Boolean) o7).booleanValue();
                    if (i7 == 0) { block = 24; continue; }
                case 23:
                    arg2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    arg1 = ((api.io.sentry.Session) arg1).j();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Session %s has 2 times the init flag.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 24:
                    o7 = ((api.io.sentry.Session) arg1).j();
                    if (o7 == null) { block = 15; continue; }
                case 25:
                    o7 = ((api.io.sentry.Session) arg1).j();
                    o8 = ((api.io.sentry.Session) o5).j();
                    i7 = ((api.java.util.UUID) o7).$equals(o8);
                    if (i7 == 0) { block = 15; continue; }
                case 26:
                    ((api.io.sentry.Session) o5).n();
                case 27:
                    try {
                        o7 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o7 = ((api.io.sentry.util.LazyEvaluator) o7).a();
                        o7 = bridge.Runtime.cast(o7, api.io.sentry.ISerializer.class);
                        o6 = api.io.sentry.SentryEnvelopeItem.C(o7, o5);
                        ((api.java.util.Iterator) o4).remove();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    block = 30; continue;
                case 29:
                    o4 = caughtError;
                    o5 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o5 = ((api.io.sentry.SentryOptions) o5).getLogger();
                    o7 = api.io.sentry.SentryLevel.ERROR;
                    o8 = ((api.io.sentry.Session) arg1).j();
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    o9 = "Failed to create new envelope item for the session %s";
                    ((api.io.sentry.ILogger) o5).a(o7, o4, o9, o8);
                case 30:
                    if (o6 == null) { block = 34; continue; }
                case 31:
                    arg1 = ((api.io.sentry.cache.CacheStrategy) self).c(o3, o6);
                    l0 = ((api.java.io.File) o2).lastModified();
                    iA2 = ((api.java.io.File) o2).delete();
                    if (iA2 != 0) { block = 33; continue; }
                case 32:
                    arg2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o3 = api.io.sentry.SentryLevel.WARNING;
                    o4 = ((api.java.io.File) o2).getAbsolutePath();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "File can\'t be deleted: %s";
                    ((api.io.sentry.ILogger) arg2).c(o3, o5, o4);
                case 33:
                    ((api.io.sentry.cache.CacheStrategy) self).s(arg1, o2, l0);
                    block = 35; continue;
                case 34:
                    i1 = i1 + 1;
                    block = 10; continue;
                case 35:
                    return;
            }
        }
    }

    /** o(Ljava/io/File;)Lio/sentry/B1; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.BufferedInputStream.$allocate();
                        o1 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o1).$init(arg1);
                        ((api.java.io.BufferedInputStream) o0).$init(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        arg1 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        arg1 = ((api.io.sentry.util.LazyEvaluator) arg1).a();
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ISerializer.class);
                        arg1 = ((api.io.sentry.ISerializer) arg1).d(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 11; continue;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    o0 = caughtError;
                case 9:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Failed to deserialize the envelope.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** q(Lio/sentry/Y1;)Lio/sentry/F2; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = api.java.io.ByteArrayInputStream.$allocate();
                        arg1 = ((api.io.sentry.SentryEnvelopeItem) arg1).E();
                        ((api.java.io.ByteArrayInputStream) o2).$init(arg1);
                        arg1 = api.io.sentry.cache.CacheStrategy.l;
                        ((api.java.io.InputStreamReader) o1).$init(o2, arg1);
                        ((api.java.io.BufferedReader) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        arg1 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        arg1 = ((api.io.sentry.util.LazyEvaluator) arg1).a();
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ISerializer.class);
                        o1 = api.io.sentry.Session.class;
                        arg1 = ((api.io.sentry.ISerializer) arg1).c(o0, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.Session.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 11; continue;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    o0 = caughtError;
                case 9:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    o0 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Failed to deserialize the session.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** r([Ljava/io/File;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.io.sentry.cache.CacheStrategy) self).k;
                    if (i0 < i1) { block = 6; continue; }
                case 1:
                    o1 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Cache folder if full (respecting maxSize). Rotating files";
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o5);
                    i1 = ((api.io.sentry.cache.CacheStrategy) self).k;
                    i1 = i0 - i1;
                    i1 = i1 + 1;
                    ((api.io.sentry.cache.CacheStrategy) self).t(arg1);
                    o0 = api.java.util.Arrays.copyOfRange$4(arg1, i1, i0);
                    o0 = bridge.Runtime.cast(o0, api.java.io.File[].class);
                case 2:
                    if (i4 >= i1) { block = 6; continue; }
                case 3:
                    o2 = ((Object[]) arg1)[i4];
                    ((api.io.sentry.cache.CacheStrategy) self).m(o2, o0);
                    i3 = ((api.java.io.File) o2).delete();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    o5 = api.io.sentry.SentryLevel.WARNING;
                    o2 = ((api.java.io.File) o2).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o6 = "File can\'t be deleted: %s";
                    ((api.io.sentry.ILogger) o3).c(o5, o6, o2);
                case 5:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** s(Lio/sentry/B1;Ljava/io/File;J)V */
    public static void s(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o0).$init(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.io.sentry.cache.CacheStrategy) self).i;
                        o1 = ((api.io.sentry.util.LazyEvaluator) o1).a();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISerializer.class);
                        ((api.io.sentry.ISerializer) o1).b(arg1, o0);
                        ((api.java.io.File) arg2).setLastModified(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 12; continue;
                case 4:
                    arg1 = caughtError;
                    block = 11; continue;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    arg2 = caughtError;
                case 9:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    arg2 = ((api.io.sentry.cache.CacheStrategy) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    oA3 = api.io.sentry.SentryLevel.ERROR;
                    oA4 = "Failed to serialize the new envelope to the disk.";
                    ((api.io.sentry.ILogger) arg2).b(oA3, oA4, arg1);
                case 12:
                    return;
            }
        }
    }

    /** t([Ljava/io/File;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.cache.b.$allocate();
                    ((api.io.sentry.cache.b) o0).$init();
                    api.java.util.Arrays.sort(arg1, o0);
                case 2:
                    return;
            }
        }
    }
}
