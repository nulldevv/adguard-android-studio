package lowered.io.sentry.android.core;

/** AnrV2Integration.java (io.sentry.android.core.AnrV2Integration$a) */
public final class AnrV2Integration$a {
    /** Landroid/content/Context; */
    public Object e;
    /** Lio/sentry/O; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;
    public long k;

    /** <init>(Landroid/content/Context;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/transport/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        long lA1 = 0L, lA3 = 0L;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.AnrV2Integration$a) self).e = arg1;
        ((api.io.sentry.android.core.AnrV2Integration$a) self).i = arg2;
        ((api.io.sentry.android.core.AnrV2Integration$a) self).j = arg3;
        lA1 = ((api.io.sentry.transport.ICurrentDateProvider) arg4).a();
        lA3 = api.io.sentry.android.core.AnrV2Integration.k;
        lA1 = lA1 - lA3;
        ((api.io.sentry.android.core.AnrV2Integration$a) self).k = lA1;
        return;
    }

    /** a(Ljava/io/InputStream;)[B */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    i1 = 1024;
                case 1:
                    try {
                        o2 = new byte[i1];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i3 = 0;
                        o3 = null;
                        i4 = ((api.java.io.InputStream) arg1).read(o2, i3, i1);
                        i5 = -1;
                        if (i4 == i5) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).write(o2, i3, i4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 7:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Landroid/app/ApplicationExitInfo;Z)Lio/sentry/android/core/AnrV2Integration$c; */
    public static Object b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.io.sentry.android.core.L.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    if (arg1 != null) { block = 9; continue; }
                case 2:
                    try {
                        oA2 = api.io.sentry.android.core.AnrV2Integration$c.$allocate();
                        o0 = api.io.sentry.android.core.AnrV2Integration$c$a.NO_DUMP;
                        ((api.io.sentry.android.core.AnrV2Integration$c) oA2).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    block = 33; continue;
                case 7:
                    return oA2;
                case 8:
                    oA2 = caughtError;
                    block = 27; continue;
                case 9:
                    try {
                        o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        arg1 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = api.java.io.ByteArrayInputStream.$allocate();
                        ((api.java.io.ByteArrayInputStream) o2).$init(o0);
                        ((api.java.io.InputStreamReader) o1).$init(o2);
                        ((api.java.io.BufferedReader) arg1).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 12:
                    try {
                        o1 = api.io.sentry.android.core.internal.threaddump.Lines.c(arg1);
                        o2 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.$allocate();
                        o3 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                        ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o2).$init(o3, arg2);
                        oA2 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o2).f(o1);
                        i1 = ((api.java.util.List) oA2).isEmpty();
                        if (i1 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 13:
                    try {
                        oA2 = api.io.sentry.android.core.AnrV2Integration$c.$allocate();
                        o1 = api.io.sentry.android.core.AnrV2Integration$c$a.NO_DUMP;
                        ((api.io.sentry.android.core.AnrV2Integration$c) oA2).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        ((api.java.io.BufferedReader) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    return oA2;
                case 16:
                    arg1 = caughtError;
                    block = 26; continue;
                case 17:
                    oA2 = caughtError;
                    block = 21; continue;
                case 18:
                    try {
                        o1 = api.io.sentry.android.core.AnrV2Integration$c.$allocate();
                        o2 = api.io.sentry.android.core.AnrV2Integration$c$a.DUMP;
                        ((api.io.sentry.android.core.AnrV2Integration$c) o1).$init(o2, o0, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 19:
                    try {
                        ((api.java.io.BufferedReader) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 20:
                    return o1;
                case 21:
                    try {
                        ((api.java.io.BufferedReader) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    block = 25; continue;
                case 23:
                    arg1 = caughtError;
                case 24:
                    try {
                        ((api.java.lang.Throwable) oA2).addSuppressed(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 25:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 26:
                    oA2 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    oA2 = ((api.io.sentry.SentryOptions) oA2).getLogger();
                    o1 = api.io.sentry.SentryLevel.WARNING;
                    o2 = "Failed to parse ANR thread dump";
                    ((api.io.sentry.ILogger) oA2).b(o1, o2, arg1);
                    arg1 = api.io.sentry.android.core.AnrV2Integration$c.$allocate();
                    oA2 = api.io.sentry.android.core.AnrV2Integration$c$a.ERROR;
                    ((api.io.sentry.android.core.AnrV2Integration$c) arg1).$init(oA2, o0);
                    return arg1;
                case 27:
                    if (arg1 == null) { block = 32; continue; }
                case 28:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    block = 32; continue;
                case 30:
                    arg1 = caughtError;
                case 31:
                    try {
                        ((api.java.lang.Throwable) oA2).addSuppressed(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 32:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 33:
                    oA2 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    oA2 = ((api.io.sentry.SentryOptions) oA2).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    o1 = "Failed to read ANR thread dump";
                    ((api.io.sentry.ILogger) oA2).b(o0, o1, arg1);
                    arg1 = api.io.sentry.android.core.AnrV2Integration$c.$allocate();
                    oA2 = api.io.sentry.android.core.AnrV2Integration$c$a.NO_DUMP;
                    ((api.io.sentry.android.core.AnrV2Integration$c) arg1).$init(oA2);
                    return arg1;
            }
        }
    }

    /** c(Landroid/app/ApplicationExitInfo;Z)V */
    public static void c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null, oA2 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l4 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l8 = api.androidx.work.impl.utils.d.a(arg1);
                    i0 = api.io.sentry.android.core.J.a(arg1);
                    i1 = 100;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    i7 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o10 = ((api.io.sentry.android.core.AnrV2Integration$a) self).b(arg1, i7);
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$c) o10).a;
                    o1 = api.io.sentry.android.core.AnrV2Integration$c$a.NO_DUMP;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    oA2 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    oA2 = ((api.io.sentry.SentryOptions) oA2).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    arg1 = api.io.sentry.android.core.K.a(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Not reporting ANR event as there was no thread dump for the ANR %s";
                    ((api.io.sentry.ILogger) oA2).c(o0, o1, arg1);
                    return;
                case 6:
                    arg1 = api.io.sentry.android.core.AnrV2Integration$b.$allocate();
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    l1 = ((api.io.sentry.SentryOptions) o0).getFlushTimeoutMillis();
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o3 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o0 = arg1;
                    l4 = l8;
                    i6 = arg2;
                    ((api.io.sentry.android.core.AnrV2Integration$b) o0).$init(l1, o3, l4, i6, i7);
                    oA2 = api.io.sentry.util.HintUtils.e(arg1);
                    o0 = api.io.sentry.SentryEvent.$allocate();
                    ((api.io.sentry.SentryEvent) o0).$init();
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$c) o10).a;
                    o2 = api.io.sentry.android.core.AnrV2Integration$c$a.ERROR;
                    if (o1 != o2) { block = 8; continue; }
                case 7:
                    o1 = api.io.sentry.protocol.Message.$allocate();
                    ((api.io.sentry.protocol.Message) o1).$init();
                    o2 = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.";
                    ((api.io.sentry.protocol.Message) o1).d(o2);
                    ((api.io.sentry.SentryEvent) o0).C0(o1);
                    block = 10; continue;
                case 8:
                    o2 = api.io.sentry.android.core.AnrV2Integration$c$a.DUMP;
                    if (o1 != o2) { block = 10; continue; }
                case 9:
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$c) o10).c;
                    ((api.io.sentry.SentryEvent) o0).E0(o1);
                case 10:
                    o1 = api.io.sentry.SentryLevel.FATAL;
                    ((api.io.sentry.SentryEvent) o0).B0(o1);
                    o1 = api.io.sentry.DateUtils.d(l8);
                    ((api.io.sentry.SentryEvent) o0).F0(o1);
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    i1 = ((api.io.sentry.android.core.SentryAndroidOptions) o1).isAttachAnrThreadDump();
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$c) o10).b;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o1 = api.io.sentry.Attachment.b(o1);
                    ((api.io.sentry.Hint) oA2).n(o1);
                case 13:
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$a) self).i;
                    oA2 = ((api.io.sentry.IHub) o1).z(o0, oA2);
                    o1 = api.io.sentry.protocol.SentryId.i;
                    arg2 = ((api.io.sentry.protocol.SentryId) oA2).$equals(o1);
                    if (arg2 != 0) { block = 16; continue; }
                case 14:
                    iA1 = ((api.io.sentry.hints.BlockingFlushHint) arg1).e();
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    oA2 = api.io.sentry.SentryLevel.WARNING;
                    o0 = ((api.io.sentry.SentryBaseEvent) o0).G();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Timed out waiting to flush ANR event to disk. Event: %s";
                    ((api.io.sentry.ILogger) arg1).c(oA2, o1, o0);
                case 16:
                    return;
            }
        }
    }

    /** d(Ljava/util/List;Ljava/lang/Long;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.java.util.Collections.reverse(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = api.androidx.work.impl.utils.b.a(o0);
                    i1 = api.androidx.work.impl.utils.c.a(o0);
                    i2 = 6;
                    if (i1 != i2) { block = 1; continue; }
                case 3:
                    l1 = api.androidx.work.impl.utils.d.a(o0);
                    l3 = ((api.io.sentry.android.core.AnrV2Integration$a) self).k;
                    i1 = Long.compare(l1, l3);
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "ANR happened too long ago %s.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o0);
                    block = 1; continue;
                case 5:
                    if (arg2 == null) { block = 8; continue; }
                case 6:
                    l1 = api.androidx.work.impl.utils.d.a(o0);
                    l3 = ((api.java.lang.Long) arg2).longValue();
                    i1 = Long.compare(l1, l3);
                    if (i1 > 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "ANR has already been reported %s.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o0);
                    block = 1; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.android.core.AnrV2Integration$a) self).c(o0, i1);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).e;
                    o1 = "activity";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.app.ActivityManager.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.work.impl.utils.a.a(o0, o1, i2, i2);
                    i3 = ((api.java.util.List) o0).size();
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "No records in historical exit reasons.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return;
                case 2:
                    o3 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o3 = ((api.io.sentry.SentryOptions) o3).getEnvelopeDiskCache();
                    i4 = (o3 instanceof api.io.sentry.cache.EnvelopeCache ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    o4 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    i4 = ((api.io.sentry.SentryOptions) o4).isEnableAutoSessionTracking();
                    if (i4 == 0) { block = 6; continue; }
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.cache.EnvelopeCache.class);
                    i4 = ((api.io.sentry.cache.EnvelopeCache) o3).G();
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                    o5 = api.io.sentry.SentryLevel.WARNING;
                    o6 = "Timed out waiting to flush previous session to its own file.";
                    o7 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o4).c(o5, o6, o7);
                    ((api.io.sentry.cache.EnvelopeCache) o3).y();
                case 6:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init(o0);
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o0 = api.io.sentry.android.core.cache.AndroidEnvelopeCache.N(o0);
                    o4 = ((api.java.util.List) o3).iterator();
                case 7:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = api.androidx.work.impl.utils.b.a(o5);
                    i6 = api.androidx.work.impl.utils.c.a(o5);
                    i7 = 6;
                    if (i6 != i7) { block = 7; continue; }
                case 9:
                    ((api.java.util.List) o3).remove(o5);
                    o1 = o5;
                case 10:
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "No ANRs have been found in the historical exit reasons list.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return;
                case 12:
                    l4 = api.androidx.work.impl.utils.d.a(o1);
                    l6 = ((api.io.sentry.android.core.AnrV2Integration$a) self).k;
                    i4 = Long.compare(l4, l6);
                    if (i4 >= 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Latest ANR happened too long ago, returning early.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return;
                case 14:
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    l4 = api.androidx.work.impl.utils.d.a(o1);
                    l6 = ((api.java.lang.Long) o0).longValue();
                    i4 = Long.compare(l4, l6);
                    if (i4 > 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Latest ANR has already been reported, returning early.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    return;
                case 17:
                    o2 = ((api.io.sentry.android.core.AnrV2Integration$a) self).j;
                    i2 = ((api.io.sentry.android.core.SentryAndroidOptions) o2).isReportHistoricalAnrs();
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    ((api.io.sentry.android.core.AnrV2Integration$a) self).d(o3, o0);
                case 19:
                    i0 = 1;
                    ((api.io.sentry.android.core.AnrV2Integration$a) self).c(o1, i0);
                    return;
            }
        }
    }
}
