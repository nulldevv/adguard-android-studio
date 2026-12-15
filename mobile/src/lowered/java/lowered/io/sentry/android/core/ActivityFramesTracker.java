package lowered.io.sentry.android.core;

/** ActivityFramesTracker.java (io.sentry.android.core.h) */
public final class ActivityFramesTracker {
    /** Landroidx/core/app/FrameMetricsAggregator; */
    public Object a;
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;
    /** Lio/sentry/android/core/i0; */
    public Object e;

    /** <init>(Lio/sentry/android/core/h0;Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.core.MainLooperHandler.$allocate();
        ((api.io.sentry.android.core.MainLooperHandler) o0).$init();
        ((api.io.sentry.android.core.ActivityFramesTracker) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lio/sentry/android/core/h0;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/i0;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.android.core.ActivityFramesTracker) self).a = o0;
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.android.core.ActivityFramesTracker) self).c = o0;
                    o0 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o0).$init();
                    ((api.io.sentry.android.core.ActivityFramesTracker) self).d = o0;
                    o0 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = "androidx.core.app.FrameMetricsAggregator";
                    iA1 = ((api.io.sentry.android.core.LoadClass) arg1).a(o1, o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.app.FrameMetricsAggregator.$allocate();
                    ((api.androidx.core.app.FrameMetricsAggregator) arg1).$init();
                    ((api.io.sentry.android.core.ActivityFramesTracker) self).a = arg1;
                case 2:
                    ((api.io.sentry.android.core.ActivityFramesTracker) self).b = arg2;
                    ((api.io.sentry.android.core.ActivityFramesTracker) self).e = arg3;
                    return;
            }
        }
    }

    /** a(Lio/sentry/android/core/h;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.io.sentry.android.core.ActivityFramesTracker) arg1).l();
        return;
    }

    /** b(Lio/sentry/android/core/h;Landroid/app/Activity;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityFramesTracker) arg1).i(arg2);
        return;
    }

    /** c(Lio/sentry/android/core/h;Ljava/lang/Runnable;Ljava/lang/String;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.android.core.ActivityFramesTracker) arg1).j(arg2, arg3);
        return;
    }

    /** d(Lio/sentry/android/core/h;Landroid/app/Activity;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ActivityFramesTracker) arg1).k(arg2);
        return;
    }

    /** e(Landroid/app/Activity;)V */
    public static void e(Object self, Object arg1) throws Throwable {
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
                        i0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = api.io.sentry.android.core.d.$allocate();
                        ((api.io.sentry.android.core.d) o0).$init(self, arg1);
                        o1 = "FrameMetricsAggregator.add";
                        ((api.io.sentry.android.core.ActivityFramesTracker) self).m(o0, o1);
                        ((api.io.sentry.android.core.ActivityFramesTracker) self).o(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f()Lio/sentry/android/core/h$b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).h();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).a;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator) o0).getMetrics();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 15; continue; }
                case 5:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i3 <= 0) { block = 15; continue; }
                case 6:
                    o0 = ((Object[]) o0)[i2];
                    if (o0 == null) { block = 15; continue; }
                case 7:
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 8:
                    i6 = ((api.android.util.SparseIntArray) o0).size();
                    if (i2 >= i6) { block = 14; continue; }
                case 9:
                    i6 = ((api.android.util.SparseIntArray) o0).keyAt(i2);
                    i7 = ((api.android.util.SparseIntArray) o0).valueAt(i2);
                    i3 = i3 + i7;
                    i8 = 700;
                    if (i6 <= i8) { block = 11; continue; }
                case 10:
                    i5 = i5 + i7;
                    block = 13; continue;
                case 11:
                    i8 = 16;
                    if (i6 <= i8) { block = 13; continue; }
                case 12:
                    i4 = i4 + i7;
                case 13:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 14:
                    i2 = i3;
                    block = 16; continue;
                case 15:
                    i4 = i2;
                    i5 = i4;
                case 16:
                    o0 = api.io.sentry.android.core.ActivityFramesTracker$b.$allocate();
                    ((api.io.sentry.android.core.ActivityFramesTracker$b) o0).$init(i2, i4, i5, o1);
                    return o0;
            }
        }
    }

    /** g(Landroid/app/Activity;)Lio/sentry/android/core/h$b; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).d;
                    arg1 = ((api.java.util.Map) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.core.ActivityFramesTracker$b.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.io.sentry.android.core.ActivityFramesTracker) self).f();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    i2 = api.io.sentry.android.core.ActivityFramesTracker$b.a(o1);
                    i3 = api.io.sentry.android.core.ActivityFramesTracker$b.a(arg1);
                    i2 = i2 - i3;
                    i3 = api.io.sentry.android.core.ActivityFramesTracker$b.b(o1);
                    i4 = api.io.sentry.android.core.ActivityFramesTracker$b.b(arg1);
                    i3 = i3 - i4;
                    i1 = api.io.sentry.android.core.ActivityFramesTracker$b.c(o1);
                    iA1 = api.io.sentry.android.core.ActivityFramesTracker$b.c(arg1);
                    i1 = i1 - iA1;
                    arg1 = api.io.sentry.android.core.ActivityFramesTracker$b.$allocate();
                    ((api.io.sentry.android.core.ActivityFramesTracker$b) arg1).$init(i2, i3, i1, o0);
                    return arg1;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).a;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).b;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnableFramesTracking();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).b;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isEnablePerformanceV2();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** i(Landroid/app/Activity;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).a;
        ((api.androidx.core.app.FrameMetricsAggregator) o0).add(arg1);
        return;
    }

    /** j(Ljava/lang/Runnable;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 4; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.core.ActivityFramesTracker) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, arg2, o1);
                case 4:
                    return;
            }
        }
    }

    /** k(Landroid/app/Activity;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).a;
        ((api.androidx.core.app.FrameMetricsAggregator) o0).remove(arg1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).a;
        ((api.androidx.core.app.FrameMetricsAggregator) o0).stop();
        return;
    }

    /** m(Ljava/lang/Runnable;Ljava/lang/String;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.io.sentry.android.core.internal.util.AndroidMainThreadChecker.b();
                        i0 = ((api.io.sentry.android.core.internal.util.AndroidMainThreadChecker) o0).a();
                        if (i0 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).e;
                        o1 = api.io.sentry.android.core.f.$allocate();
                        ((api.io.sentry.android.core.f) o1).$init(self, arg1, arg2);
                        ((api.io.sentry.android.core.MainLooperHandler) o0).b(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.io.sentry.android.core.ActivityFramesTracker) self).b;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(o0, arg2, o1);
                case 6:
                    return;
            }
        }
    }

    /** n(Landroid/app/Activity;Lio/sentry/protocol/r;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = api.io.sentry.android.core.g.$allocate();
                        ((api.io.sentry.android.core.g) o0).$init(self, arg1);
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.android.core.ActivityFramesTracker) self).m(o0, o1);
                        arg1 = ((api.io.sentry.android.core.ActivityFramesTracker) self).g(arg1);
                        if (arg1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i0 = api.io.sentry.android.core.ActivityFramesTracker$b.a(arg1);
                        if (i0 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i0 = api.io.sentry.android.core.ActivityFramesTracker$b.b(arg1);
                        if (i0 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i0 = api.io.sentry.android.core.ActivityFramesTracker$b.c(arg1);
                        if (i0 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o0 = api.io.sentry.protocol.MeasurementValue.$allocate();
                        i1 = api.io.sentry.android.core.ActivityFramesTracker$b.a(arg1);
                        o1 = api.java.lang.Integer.valueOf(i1);
                        o2 = "none";
                        ((api.io.sentry.protocol.MeasurementValue) o0).$init(o1, o2);
                        o1 = api.io.sentry.protocol.MeasurementValue.$allocate();
                        i2 = api.io.sentry.android.core.ActivityFramesTracker$b.b(arg1);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o3 = "none";
                        ((api.io.sentry.protocol.MeasurementValue) o1).$init(o2, o3);
                        o2 = api.io.sentry.protocol.MeasurementValue.$allocate();
                        iA1 = api.io.sentry.android.core.ActivityFramesTracker$b.c(arg1);
                        arg1 = api.java.lang.Integer.valueOf(iA1);
                        o3 = "none";
                        ((api.io.sentry.protocol.MeasurementValue) o2).$init(arg1, o3);
                        arg1 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) arg1).$init();
                        o3 = "frames_total";
                        ((api.java.util.Map) arg1).put(o3, o0);
                        o0 = "frames_slow";
                        ((api.java.util.Map) arg1).put(o0, o1);
                        o0 = "frames_frozen";
                        ((api.java.util.Map) arg1).put(o0, o2);
                        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).c;
                        ((api.java.util.Map) o0).put(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                    return;
                case 12:
                    bridge.Runtime.unlock(self);
                    return;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Landroid/app/Activity;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).f();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.android.core.ActivityFramesTracker) self).d;
                    ((api.java.util.Map) o1).put(arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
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
                        i0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).h();
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.io.sentry.android.core.e.$allocate();
                        ((api.io.sentry.android.core.e) o0).$init(self);
                        o1 = "FrameMetricsAggregator.stop";
                        ((api.io.sentry.android.core.ActivityFramesTracker) self).m(o0, o1);
                        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).a;
                        ((api.androidx.core.app.FrameMetricsAggregator) o0).reset();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).c;
                        ((api.java.util.Map) o0).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** q(Lio/sentry/protocol/r;)Ljava/util/Map; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    try {
                        o0 = ((api.io.sentry.android.core.ActivityFramesTracker) self).c;
                        o0 = ((api.java.util.Map) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                        o1 = ((api.io.sentry.android.core.ActivityFramesTracker) self).c;
                        ((api.java.util.Map) o1).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
