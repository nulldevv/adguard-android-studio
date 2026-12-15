package lowered.io.sentry.android.core;

/** PerformanceAndroidEventProcessor.java (io.sentry.android.core.n0) */
public final class PerformanceAndroidEventProcessor {
    public boolean e;
    /** Lio/sentry/android/core/h; */
    public Object i;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object j;

    /** <init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).e = i0;
        o0 = "SentryAndroidOptions is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.SentryAndroidOptions.class);
        ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).j = arg1;
        arg1 = "ActivityFramesTracker is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.ActivityFramesTracker.class);
        ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).i = arg1;
        return;
    }

    /** c(DLio/sentry/protocol/u;)Z */
    public static int c(double arg1, Object arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, oA0 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentrySpan) arg2).f();
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.io.sentry.protocol.SentrySpan) arg2).g();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.io.sentry.protocol.SentrySpan) arg2).g();
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (iA0 > 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    oA0 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** e(Lio/sentry/android/core/performance/f;Lio/sentry/N2;Lio/sentry/protocol/r;Ljava/lang/String;)Lio/sentry/protocol/u; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i12 = 0;
        long l0 = 0L, l2 = 0L;
        o13 = api.java.util.HashMap.$allocate();
        i0 = 2;
        ((api.java.util.HashMap) o13).$init(i0);
        o0 = api.android.os.Looper.getMainLooper();
        o0 = ((api.android.os.Looper) o0).getThread();
        l0 = ((api.java.lang.Thread) o0).getId();
        o0 = api.java.lang.Long.valueOf(l0);
        o1 = "thread.id";
        ((api.java.util.Map) o13).put(o1, o0);
        o0 = "thread.name";
        o1 = "main";
        ((api.java.util.Map) o13).put(o0, o1);
        o0 = api.java.lang.Boolean.TRUE;
        o1 = "ui.contributes_to_ttid";
        ((api.java.util.Map) o13).put(o1, o0);
        o1 = "ui.contributes_to_ttfd";
        ((api.java.util.Map) o13).put(o1, o0);
        o14 = api.io.sentry.protocol.SentrySpan.$allocate();
        l0 = Double.doubleToRawLongBits(((api.io.sentry.android.core.performance.TimeSpan) arg1).m());
        o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
        l2 = Double.doubleToRawLongBits(((api.io.sentry.android.core.performance.TimeSpan) arg1).j());
        o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
        o4 = api.io.sentry.SpanId.$allocate();
        ((api.io.sentry.SpanId) o4).$init();
        o7 = ((api.io.sentry.android.core.performance.TimeSpan) arg1).e();
        o8 = api.io.sentry.SpanStatus.OK;
        o10 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o10).$init();
        o11 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o11).$init();
        i12 = 0;
        o12 = null;
        o9 = "auto.ui";
        o0 = o14;
        o3 = arg3;
        o5 = arg2;
        o6 = arg4;
        ((api.io.sentry.protocol.SentrySpan) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13);
        return o14;
    }

    /** a(Lio/sentry/android/core/performance/e;Lio/sentry/protocol/y;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l2 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).j();
                    o1 = api.io.sentry.android.core.performance.AppStartMetrics$a.COLD;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg2).C();
                    o0 = ((api.io.sentry.protocol.Contexts) o0).e();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.io.sentry.SpanContext) o0).k();
                    o1 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                    o1 = ((api.java.util.List) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.protocol.SentrySpan.class);
                    o3 = ((api.io.sentry.protocol.SentrySpan) o2).d();
                    o4 = "app.start.cold";
                    i3 = ((api.java.lang.String) o3).contentEquals(o4);
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    o1 = ((api.io.sentry.protocol.SentrySpan) o2).e();
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    l2 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).l();
                    o4 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).h();
                    i5 = ((api.io.sentry.android.core.performance.TimeSpan) o4).q();
                    if (i5 == 0) { block = 12; continue; }
                case 10:
                    l5 = ((api.io.sentry.android.core.performance.TimeSpan) o4).n();
                    l5 = l2 - l5;
                    l5 = api.java.lang.Math.abs(l5);
                    l7 = 10000L;
                    i5 = Long.compare(l5, l7);
                    if (i5 > 0) { block = 12; continue; }
                case 11:
                    o5 = api.io.sentry.android.core.performance.TimeSpan.$allocate();
                    ((api.io.sentry.android.core.performance.TimeSpan) o5).$init();
                    l6 = ((api.io.sentry.android.core.performance.TimeSpan) o4).n();
                    ((api.io.sentry.android.core.performance.TimeSpan) o5).u(l6);
                    l6 = ((api.io.sentry.android.core.performance.TimeSpan) o4).l();
                    ((api.io.sentry.android.core.performance.TimeSpan) o5).t(l6);
                    ((api.io.sentry.android.core.performance.TimeSpan) o5).v(l2);
                    o2 = "Process Initialization";
                    ((api.io.sentry.android.core.performance.TimeSpan) o5).s(o2);
                    o2 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                    o3 = "process.load";
                    o3 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.e(o5, o1, o0, o3);
                    ((api.java.util.List) o2).add(o3);
                case 12:
                    o2 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).m();
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 != 0) { block = 16; continue; }
                case 13:
                    o2 = ((api.java.util.List) o2).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.android.core.performance.TimeSpan.class);
                    o4 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                    o5 = "contentprovider.load";
                    o3 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.e(o3, o1, o0, o5);
                    ((api.java.util.List) o4).add(o3);
                    block = 14; continue;
                case 16:
                    o2 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).k();
                    i3 = ((api.io.sentry.android.core.performance.TimeSpan) o2).r();
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    o3 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                    o4 = "application.load";
                    o2 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.e(o2, o1, o0, o4);
                    ((api.java.util.List) o3).add(o2);
                case 18:
                    arg1 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg1).e();
                    i2 = ((api.java.util.List) arg1).isEmpty();
                    if (i2 != 0) { block = 27; continue; }
                case 19:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 20:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 27; continue; }
                case 21:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan.class);
                    o3 = ((api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan) o2).e();
                    i3 = ((api.io.sentry.android.core.performance.TimeSpan) o3).q();
                    o4 = "activity.load";
                    if (i3 == 0) { block = 24; continue; }
                case 22:
                    o3 = ((api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan) o2).e();
                    i3 = ((api.io.sentry.android.core.performance.TimeSpan) o3).r();
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    o3 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                    o5 = ((api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan) o2).e();
                    o5 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.e(o5, o1, o0, o4);
                    ((api.java.util.List) o3).add(o5);
                case 24:
                    o3 = ((api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan) o2).f();
                    i3 = ((api.io.sentry.android.core.performance.TimeSpan) o3).q();
                    if (i3 == 0) { block = 20; continue; }
                case 25:
                    o3 = ((api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan) o2).f();
                    i3 = ((api.io.sentry.android.core.performance.TimeSpan) o3).r();
                    if (i3 == 0) { block = 20; continue; }
                case 26:
                    o3 = ((api.io.sentry.protocol.SentryTransaction) arg2).q0();
                    o2 = ((api.io.sentry.android.core.performance.ActivityLifecycleTimeSpan) o2).f();
                    o2 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.e(o2, o1, o0, o4);
                    ((api.java.util.List) o3).add(o2);
                    block = 20; continue;
                case 27:
                    return;
            }
        }
    }

    /** b(Lio/sentry/protocol/y;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentryTransaction) arg1).q0();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    o3 = "app.start.warm";
                    o4 = "app.start.cold";
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.SentrySpan.class);
                    o5 = ((api.io.sentry.protocol.SentrySpan) o1).d();
                    i4 = ((api.java.lang.String) o5).contentEquals(o4);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.io.sentry.protocol.SentrySpan) o1).d();
                    i1 = ((api.java.lang.String) o1).contentEquals(o3);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return i2;
                case 5:
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                    arg1 = ((api.io.sentry.protocol.Contexts) arg1).e();
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    o0 = ((api.io.sentry.SpanContext) arg1).b();
                    i0 = ((api.java.lang.String) o0).$equals(o4);
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    arg1 = ((api.io.sentry.SpanContext) arg1).b();
                    iA1 = ((api.java.lang.String) arg1).$equals(o3);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                case 10:
                    return i2;
            }
        }
    }

    /** d(Lio/sentry/protocol/y;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentryTransaction) arg1).q0();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.protocol.SentrySpan.class);
                    o4 = ((api.io.sentry.protocol.SentrySpan) o3).d();
                    o5 = "ui.load.initial_display";
                    i4 = ((api.java.lang.String) o5).$equals(o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o1 = o3;
                    block = 6; continue;
                case 4:
                    o4 = "ui.load.full_display";
                    o5 = ((api.io.sentry.protocol.SentrySpan) o3).d();
                    i4 = ((api.java.lang.String) o4).$equals(o5);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o2 = o3;
                case 6:
                    if (o1 == null) { block = 1; continue; }
                case 7:
                    if (o2 == null) { block = 1; continue; }
                case 8:
                    if (o1 != null) { block = 11; continue; }
                case 9:
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    arg1 = ((api.io.sentry.protocol.SentryTransaction) arg1).q0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 12:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 38; continue; }
                case 13:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentrySpan.class);
                    if (o0 == o1) { block = 12; continue; }
                case 14:
                    if (o0 != o2) { block = 16; continue; }
                case 15:
                    block = 12; continue;
                case 16:
                    o3 = ((api.io.sentry.protocol.SentrySpan) o0).b();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (o3 == null) { block = 21; continue; }
                case 17:
                    o6 = "thread.name";
                    o3 = ((api.java.util.Map) o3).get(o6);
                    if (o3 == null) { block = 21; continue; }
                case 18:
                    o6 = "main";
                    i3 = ((api.java.lang.String) o6).$equals(o3);
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i3 = i4;
                    block = 22; continue;
                case 21:
                    i3 = i5;
                case 22:
                    if (o1 == null) { block = 26; continue; }
                case 23:
                    o6 = ((api.io.sentry.protocol.SentrySpan) o0).f();
                    l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o6).doubleValue());
                    i6 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.c(Double.longBitsToDouble(l6), o1);
                    if (i6 == 0) { block = 26; continue; }
                case 24:
                    if (i3 == 0) { block = 26; continue; }
                case 25:
                    i3 = i5;
                    block = 27; continue;
                case 26:
                    i3 = i4;
                case 27:
                    if (o2 == null) { block = 30; continue; }
                case 28:
                    o6 = ((api.io.sentry.protocol.SentrySpan) o0).f();
                    l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o6).doubleValue());
                    i6 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.c(Double.longBitsToDouble(l6), o2);
                    if (i6 == 0) { block = 30; continue; }
                case 29:
                    i4 = i5;
                case 30:
                    if (i3 != 0) { block = 32; continue; }
                case 31:
                    if (i4 == 0) { block = 12; continue; }
                case 32:
                    o5 = ((api.io.sentry.protocol.SentrySpan) o0).b();
                    if (o5 != null) { block = 34; continue; }
                case 33:
                    o5 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o5).$init();
                    ((api.io.sentry.protocol.SentrySpan) o0).h(o5);
                case 34:
                    if (i3 == 0) { block = 36; continue; }
                case 35:
                    o0 = api.java.lang.Boolean.TRUE;
                    o3 = "ui.contributes_to_ttid";
                    ((api.java.util.Map) o5).put(o3, o0);
                case 36:
                    if (i4 == 0) { block = 12; continue; }
                case 37:
                    o0 = api.java.lang.Boolean.TRUE;
                    o3 = "ui.contributes_to_ttfd";
                    ((api.java.util.Map) o5).put(o3, o0);
                    block = 12; continue;
                case 38:
                    return;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        return arg1;
    }

    /** m(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg2 = ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).j;
                        iA2 = ((api.io.sentry.SentryOptions) arg2).isTracingEnabled();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    try {
                        iA2 = ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).b(arg1);
                        if (iA2 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        iA2 = ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).e;
                        if (iA2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        arg2 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        o0 = ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).j;
                        arg2 = ((api.io.sentry.android.core.performance.AppStartMetrics) arg2).i(o0);
                        l0 = ((api.io.sentry.android.core.performance.TimeSpan) arg2).f();
                        l2 = 0L;
                        iA2 = Long.compare(l0, l2);
                        if (iA2 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        arg2 = api.io.sentry.protocol.MeasurementValue.$allocate();
                        i0 = Float.floatToRawIntBits((float) l0);
                        o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                        o1 = api.io.sentry.MeasurementUnit$a.MILLISECOND;
                        o1 = ((api.io.sentry.MeasurementUnit$a) o1).apiName();
                        ((api.io.sentry.protocol.MeasurementValue) arg2).$init(o0, o1);
                        o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).j();
                        o1 = api.io.sentry.android.core.performance.AppStartMetrics$a.COLD;
                        if (o0 != o1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o0 = "app_start_cold";
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o0 = "app_start_warm";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.io.sentry.protocol.SentryTransaction) arg1).o0();
                        ((api.java.util.Map) o1).put(o0, arg2);
                        arg2 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).a(arg2, arg1);
                        iA2 = 1;
                        ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).e = iA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        arg2 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                        arg2 = ((api.io.sentry.protocol.Contexts) arg2).a();
                        if (arg2 != null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        arg2 = api.io.sentry.protocol.App.$allocate();
                        ((api.io.sentry.protocol.App) arg2).$init();
                        o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                        ((api.io.sentry.protocol.Contexts) o0).f(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).j();
                        o1 = api.io.sentry.android.core.performance.AppStartMetrics$a.COLD;
                        if (o0 != o1) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o0 = "cold";
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o0 = "warm";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        ((api.io.sentry.protocol.App) arg2).s(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).d(arg1);
                        arg2 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                        o0 = ((api.io.sentry.SentryBaseEvent) arg1).C();
                        o0 = ((api.io.sentry.protocol.Contexts) o0).e();
                        if (arg2 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        if (o0 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    try {
                        o0 = ((api.io.sentry.SpanContext) o0).b();
                        o1 = "ui.load";
                        i0 = ((api.java.lang.String) o0).contentEquals(o1);
                        if (i0 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        o0 = ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) self).i;
                        arg2 = ((api.io.sentry.android.core.ActivityFramesTracker) o0).q(arg2);
                        if (arg2 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        o0 = ((api.io.sentry.protocol.SentryTransaction) arg1).o0();
                        ((api.java.util.Map) o0).putAll(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 24:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
