package lowered.io.sentry.android.core;

/** SpanFrameMetricsCollector.java (io.sentry.android.core.z0) */
public final class SpanFrameMetricsCollector {
    public static long h;
    /** Lio/sentry/k2; */
    public static Object i;
    public boolean a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Lio/sentry/android/core/internal/util/t; */
    public Object c;
    public volatile String d;
    /** Ljava/util/SortedSet; */
    public Object e;
    /** Ljava/util/concurrent/ConcurrentSkipListSet; */
    public Object f;
    public long g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.SECONDS;
        l1 = 1L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toNanos(l1);
        api.io.sentry.android.core.SpanFrameMetricsCollector.h = l0;
        o0 = api.io.sentry.SentryNanotimeDate.$allocate();
        o1 = api.java.util.Date.$allocate();
        l2 = 0L;
        ((api.java.util.Date) o1).$init(l2);
        ((api.io.sentry.SentryNanotimeDate) o0).$init(o1, l2);
        api.io.sentry.android.core.SpanFrameMetricsCollector.i = o0;
        return;
    }

    /** <init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/internal/util/t;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).b = o0;
                    o0 = api.java.util.TreeSet.$allocate();
                    o1 = api.io.sentry.android.core.y0.$allocate();
                    ((api.io.sentry.android.core.y0) o1).$init();
                    ((api.java.util.TreeSet) o0).$init(o1);
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).e = o0;
                    o0 = api.java.util.concurrent.ConcurrentSkipListSet.$allocate();
                    ((api.java.util.concurrent.ConcurrentSkipListSet) o0).$init();
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).f = o0;
                    l0 = 16666666L;
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).g = l0;
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).c = arg2;
                    iA2 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnablePerformanceV2();
                    if (iA2 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnableFramesTracking();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).a = iA1;
                    return;
            }
        }
    }

    /** f(Lio/sentry/a0;Lio/sentry/a0;)I */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.android.core.SpanFrameMetricsCollector.j(arg1, arg2);
        return iA0;
    }

    /** g(Lio/sentry/android/core/v0;JJJ)I */
    public static int g(Object arg1, long arg2, long arg3, long arg4) throws Throwable {
        Object o0 = null;
        int i5 = 0, i6 = 0, iA0 = 0, iA3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 - arg4;
                    arg4 = 0L;
                    l1 = api.java.lang.Math.max(arg4, arg3);
                    iA3 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.h(l1, arg2);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    i6 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.g(l1);
                    arg2 = l1 - arg2;
                    l3 = api.java.lang.Math.max(arg4, arg2);
                    i5 = 1;
                    o0 = arg1;
                    ((api.io.sentry.android.core.SentryFrameMetrics) o0).a(l1, l3, i5, i6);
                    iA0 = 1;
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** i(Lio/sentry/android/core/v0;JJ)I */
    public static int i(Object arg1, long arg2, long arg3) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.io.sentry.android.core.SentryFrameMetrics) arg1).g();
                    arg3 = arg3 - l0;
                    l0 = 0L;
                    iA0 = Long.compare(arg3, l0);
                    if (iA0 <= 0) { block = 2; continue; }
                case 1:
                    arg3 = Double.doubleToRawLongBits((double) arg3);
                    lA0 = Double.doubleToRawLongBits((double) arg2);
                    arg3 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg3) / Double.longBitsToDouble(lA0));
                    lA0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(arg3)));
                    iA0 = (int) Double.longBitsToDouble(lA0);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** j(Lio/sentry/a0;Lio/sentry/a0;)I */
    public static int j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ISpan) arg1).x();
                    o1 = ((api.io.sentry.ISpan) arg2).x();
                    i0 = ((api.io.sentry.SentryDate) o0).c(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.io.sentry.ISpan) arg1).q();
                    arg1 = ((api.io.sentry.SpanContext) arg1).h();
                    arg1 = ((api.io.sentry.SpanId) arg1).$toString();
                    arg2 = ((api.io.sentry.ISpan) arg2).q();
                    arg2 = ((api.io.sentry.SpanContext) arg2).h();
                    arg2 = ((api.io.sentry.SpanId) arg2).$toString();
                    iA0 = ((api.java.lang.String) arg1).compareTo(arg2);
                    return iA0;
            }
        }
    }

    /** k(Lio/sentry/z1;)J */
    public static long k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.io.sentry.SentryNanotimeDate ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.android.core.SpanFrameMetricsCollector.i;
                    l0 = ((api.io.sentry.SentryDate) arg1).d(o0);
                    return l0;
                case 2:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l0 = api.io.sentry.DateUtils.h(l0);
                    l2 = ((api.io.sentry.SentryDate) arg1).j();
                    l0 = l0 - l2;
                    l2 = api.java.lang.System.nanoTime();
                    l2 = l2 - l0;
                    return l2;
            }
        }
    }

    /** a(Lio/sentry/a0;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).a;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.NoOpSpan ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = (arg1 instanceof api.io.sentry.NoOpTransaction ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).b;
                    bridge.Runtime.lock(o0);
                case 7:
                    try {
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).e;
                        i1 = ((api.java.util.Set) o1).contains(arg1);
                        if (i1 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).h(arg1);
                    arg1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).b;
                    bridge.Runtime.lock(arg1);
                case 12:
                    try {
                        o0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).e;
                        i0 = ((api.java.util.Set) o0).isEmpty();
                        if (i0 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).clear();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).e;
                        o0 = ((api.java.util.SortedSet) o0).first();
                        o0 = bridge.Runtime.cast(o0, api.io.sentry.ISpan.class);
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).f;
                        o2 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.$allocate();
                        o0 = ((api.io.sentry.ISpan) o0).x();
                        l3 = api.io.sentry.android.core.SpanFrameMetricsCollector.k(o0);
                        ((api.io.sentry.android.core.SpanFrameMetricsCollector$a) o2).$init(l3);
                        o0 = ((api.java.util.concurrent.ConcurrentSkipListSet) o1).headSet(o2);
                        ((api.java.util.Set) o0).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(arg1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    throw (Throwable) o0;
                case 19:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lio/sentry/a0;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).a;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.NoOpSpan ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = (arg1 instanceof api.io.sentry.NoOpTransaction ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).b;
                    bridge.Runtime.lock(o0);
                case 7:
                    try {
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).e;
                        ((api.java.util.Set) o1).add(arg1);
                        arg1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).d;
                        if (arg1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).c;
                        arg1 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) arg1).m(self);
                        ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).d = arg1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).d;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).c;
                        o2 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).d;
                        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o1).n(o2);
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).d = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).f;
                        ((api.java.util.concurrent.ConcurrentSkipListSet) o1).clear();
                        o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) self).e;
                        ((api.java.util.Set) o1).clear();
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
                    throw (Throwable) o1;
            }
        }
    }

    /** d(JJJJZZF)V */
    public static void d(Object self, long arg1, long arg2, long arg3, long arg4, int arg5, int arg6, float arg7) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i12 = 0, i13 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o0).f;
                    i1 = ((api.java.util.concurrent.ConcurrentSkipListSet) o1).size();
                    i2 = 3600;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l1 = api.io.sentry.android.core.SpanFrameMetricsCollector.h;
                    l1 = Double.doubleToRawLongBits((double) l1);
                    i3 = bits7;
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                    l14 = (long) Double.longBitsToDouble(l1);
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) o0).g = l14;
                    if (arg5 != 0) { block = 4; continue; }
                case 3:
                    if (arg6 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o0).f;
                    o2 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.$allocate();
                    o3 = o2;
                    l4 = arg1;
                    l6 = arg2;
                    l8 = arg3;
                    l10 = arg4;
                    i12 = arg5;
                    i13 = arg6;
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector$a) o3).$init(l4, l6, l8, l10, i12, i13, l14);
                    ((api.java.util.concurrent.ConcurrentSkipListSet) o1).add(o2);
                case 5:
                    return;
            }
        }
    }

    /** h(Lio/sentry/a0;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o15 = null, o22 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i15 = 0, i20 = 0, i21 = 0;
        long l4 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l16 = 0L, l18 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o1).b;
                    bridge.Runtime.lock(o2);
                case 1:
                    try {
                        o3 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o1).e;
                        i3 = ((api.java.util.Set) o3).remove(o0);
                        if (i3 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.io.sentry.ISpan) arg1).s();
                        if (o3 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.io.sentry.ISpan) arg1).x();
                        l4 = api.io.sentry.android.core.SpanFrameMetricsCollector.k(o4);
                        l9 = api.io.sentry.android.core.SpanFrameMetricsCollector.k(o3);
                        l13 = l9 - l4;
                        l6 = 0L;
                        i3 = Long.compare(l13, l6);
                        if (i3 > 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o3 = api.io.sentry.android.core.SentryFrameMetrics.$allocate();
                        ((api.io.sentry.android.core.SentryFrameMetrics) o3).$init();
                        l11 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o1).g;
                        o8 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o1).f;
                        i8 = ((api.java.util.concurrent.ConcurrentSkipListSet) o8).isEmpty();
                        if (i8 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o8 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o1).f;
                        o15 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.$allocate();
                        ((api.io.sentry.android.core.SpanFrameMetricsCollector$a) o15).$init(l4);
                        o8 = ((api.java.util.concurrent.ConcurrentSkipListSet) o8).tailSet(o15);
                        o8 = ((api.java.util.NavigableSet) o8).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        i15 = ((api.java.util.Iterator) o8).hasNext();
                        if (i15 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o15 = ((api.java.util.Iterator) o8).next();
                        o22 = o15;
                        o22 = bridge.Runtime.cast(o22, api.io.sentry.android.core.SpanFrameMetricsCollector$a.class);
                        l15 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.c(o22);
                        i15 = Long.compare(l15, l9);
                        if (i15 <= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.c(o22);
                        i11 = Long.compare(l11, l4);
                        if (i11 < 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.d(o22);
                        i11 = Long.compare(l11, l9);
                        if (i11 > 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        l16 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.e(o22);
                        l18 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.f(o22);
                        i20 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.i(o22);
                        i21 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.j(o22);
                        o15 = o3;
                        ((api.io.sentry.android.core.SentryFrameMetrics) o15).a(l16, l18, i20, i21);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.c(o22);
                        i11 = Long.compare(l4, l11);
                        if (i11 <= 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.d(o22);
                        i11 = Long.compare(l4, l11);
                        if (i11 < 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.c(o22);
                        i11 = Long.compare(l9, l11);
                        if (i11 <= 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.d(o22);
                        i11 = Long.compare(l9, l11);
                        if (i11 >= 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.c(o22);
                        l11 = l4 - l11;
                        l11 = api.java.lang.Math.max(l6, l11);
                        l15 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.k(o22);
                        l11 = l11 - l15;
                        l11 = api.java.lang.Math.max(l6, l11);
                        l15 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.f(o22);
                        l11 = l15 - l11;
                        l18 = api.java.lang.Math.min(l11, l13);
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.c(o22);
                        l11 = api.java.lang.Math.max(l4, l11);
                        l6 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.d(o22);
                        l6 = api.java.lang.Math.min(l9, l6);
                        l6 = l6 - l11;
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.k(o22);
                        i20 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.h(l6, l11);
                        i21 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.g(l6);
                        o15 = o3;
                        l16 = l6;
                        ((api.io.sentry.android.core.SentryFrameMetrics) o15).a(l16, l18, i20, i21);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        l11 = api.io.sentry.android.core.SpanFrameMetricsCollector$a.k(o22);
                        l6 = 0L;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    try {
                        l4 = l11;
                        i15 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).f();
                        o6 = ((api.io.sentry.android.core.SpanFrameMetricsCollector) o1).c;
                        l11 = ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o6).f();
                        l6 = -1L;
                        i6 = Long.compare(l11, l6);
                        if (i6 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 23:
                    try {
                        o6 = o3;
                        l7 = l4;
                        i6 = api.io.sentry.android.core.SpanFrameMetricsCollector.g(o6, l7, l9, l11);
                        i15 = i15 + i6;
                        i4 = api.io.sentry.android.core.SpanFrameMetricsCollector.i(o3, l4, l13);
                        i15 = i15 + i4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 24:
                    try {
                        l4 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).e();
                        l6 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).c();
                        l4 = l4 + l6;
                        l4 = Double.doubleToRawLongBits((double) l4);
                        l6 = 4741671816366391296L;
                        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
                        o6 = "frames.total";
                        o7 = api.java.lang.Integer.valueOf(i15);
                        ((api.io.sentry.ISpan) o0).c(o6, o7);
                        o6 = "frames.slow";
                        i7 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).d();
                        o7 = api.java.lang.Integer.valueOf(i7);
                        ((api.io.sentry.ISpan) o0).c(o6, o7);
                        o6 = "frames.frozen";
                        i7 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).b();
                        o7 = api.java.lang.Integer.valueOf(i7);
                        ((api.io.sentry.ISpan) o0).c(o6, o7);
                        o6 = "frames.delay";
                        o7 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l4));
                        ((api.io.sentry.ISpan) o0).c(o6, o7);
                        i6 = (o0 instanceof api.io.sentry.ITransaction ? 1 : 0);
                        if (i6 == 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 25:
                    try {
                        o6 = "frames_total";
                        o7 = api.java.lang.Integer.valueOf(i15);
                        ((api.io.sentry.ISpan) o0).t(o6, o7);
                        o6 = "frames_slow";
                        i7 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).d();
                        o7 = api.java.lang.Integer.valueOf(i7);
                        ((api.io.sentry.ISpan) o0).t(o6, o7);
                        o6 = "frames_frozen";
                        i3 = ((api.io.sentry.android.core.SentryFrameMetrics) o3).b();
                        o3 = api.java.lang.Integer.valueOf(i3);
                        ((api.io.sentry.ISpan) o0).t(o6, o3);
                        o3 = "frames_delay";
                        o4 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l4));
                        ((api.io.sentry.ISpan) o0).t(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 26:
                    try {
                        bridge.Runtime.unlock(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 27:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 28:
                    throw (Throwable) o0;
            }
        }
    }
}
