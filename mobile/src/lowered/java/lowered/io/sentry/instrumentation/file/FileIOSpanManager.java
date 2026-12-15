package lowered.io.sentry.instrumentation.file;

/** FileIOSpanManager.java (io.sentry.instrumentation.file.a) */
public final class FileIOSpanManager {
    /** Lio/sentry/a0; */
    public Object a;
    /** Ljava/io/File; */
    public Object b;
    /** Lio/sentry/q2; */
    public Object c;
    /** Lio/sentry/P2; */
    public Object d;
    public long e;
    /** Lio/sentry/w2; */
    public Object f;

    /** <init>(Lio/sentry/a0;Ljava/io/File;Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.SpanStatus.OK;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).d = o0;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a = arg1;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).b = arg2;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).c = arg3;
        arg1 = api.io.sentry.SentryStackTraceFactory.$allocate();
        ((api.io.sentry.SentryStackTraceFactory) arg1).$init(arg3);
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).f = arg1;
        arg1 = api.io.sentry.SentryIntegrationPackageStorage.c();
        arg2 = "FileIO";
        ((api.io.sentry.SentryIntegrationPackageStorage) arg1).a(arg2);
        return;
    }

    /** d(Lio/sentry/O;Ljava/lang/String;)Lio/sentry/a0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.util.Platform.a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.IHub) arg1).k();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.IHub) arg1).i();
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.ISpan) arg1).o(arg2);
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return arg1;
            }
        }
    }

    /** a(Ljava/io/Closeable;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).b();
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 7; continue;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        o0 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).d = o0;
                        o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                        ((api.io.sentry.ISpan) o0).g(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).b();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    l0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).e;
                    o0 = api.io.sentry.util.StringUtils.a(l0);
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).b;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).b;
                    o2 = ((api.java.io.File) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    ((api.io.sentry.ISpan) o1).m(o0);
                    i0 = api.io.sentry.util.Platform.a();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).c;
                    i0 = ((api.io.sentry.SentryOptions) o0).isSendDefaultPii();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).b;
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    o2 = "file.path";
                    ((api.io.sentry.ISpan) o0).c(o2, o1);
                    block = 6; continue;
                case 5:
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    ((api.io.sentry.ISpan) o1).m(o0);
                case 6:
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    l1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).e;
                    o1 = api.java.lang.Long.valueOf(l1);
                    o2 = "file.size";
                    ((api.io.sentry.ISpan) o0).c(o2, o1);
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).c;
                    o0 = ((api.io.sentry.SentryOptions) o0).getMainThreadChecker();
                    i0 = ((api.io.sentry.util.thread.IMainThreadChecker) o0).a();
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    o2 = api.java.lang.Boolean.valueOf(i0);
                    o3 = "blocked_main_thread";
                    ((api.io.sentry.ISpan) o1).c(o3, o2);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).f;
                    o1 = ((api.io.sentry.SentryStackTraceFactory) o1).c();
                    o2 = "call_stack";
                    ((api.io.sentry.ISpan) o0).c(o2, o1);
                case 8:
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    o1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).d;
                    ((api.io.sentry.ISpan) o0).h(o1);
                case 9:
                    return;
            }
        }
    }

    /** c(Lio/sentry/instrumentation/file/a$a;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager$a) arg1).call();
                        i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = arg1;
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                        i0 = ((api.java.lang.Integer) o0).intValue();
                        i1 = -1;
                        if (i0 == i1) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).e;
                        l3 = (long) i0;
                        l1 = l1 + l3;
                        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).e = l1;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                        if (i0 == 0) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = arg1;
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                        l0 = ((api.java.lang.Long) o0).longValue();
                        l2 = -1L;
                        i2 = Long.compare(l0, l2);
                        if (i2 == 0) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        l2 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).e;
                        l2 = l2 + l0;
                        ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).e = l2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    o0 = api.io.sentry.SpanStatus.INTERNAL_ERROR;
                    ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).d = o0;
                    o0 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) self).a;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.ISpan) o0).g(arg1);
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }
}
