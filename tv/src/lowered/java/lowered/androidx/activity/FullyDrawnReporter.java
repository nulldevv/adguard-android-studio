package lowered.androidx.activity;

/** FullyDrawnReporter.kt (androidx.activity.FullyDrawnReporter) */
public final class FullyDrawnReporter {
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Ljava/lang/Object; */
    public Object lock;
    /** Ljava/util/List; */
    public Object onReportCallbacks;
    /** LB6/a; */
    public Object reportFullyDrawn;
    public boolean reportPosted;
    /** Ljava/lang/Runnable; */
    public Object reportRunnable;
    public boolean reportedFullyDrawn;
    public int reporterCount;

    /** <init>(Ljava/util/concurrent/Executor;LB6/a;)V */
    public static void initialize(Object self, Object executor, Object reportFullyDrawn) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        o0 = "reportFullyDrawn";
        api.kotlin.jvm.internal.Intrinsics.f(reportFullyDrawn, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.FullyDrawnReporter) self).executor = executor;
        ((api.androidx.activity.FullyDrawnReporter) self).reportFullyDrawn = reportFullyDrawn;
        executor = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) executor).$init();
        ((api.androidx.activity.FullyDrawnReporter) self).lock = executor;
        executor = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) executor).$init();
        ((api.androidx.activity.FullyDrawnReporter) self).onReportCallbacks = executor;
        executor = api.androidx.activity.j.$allocate();
        ((api.androidx.activity.j) executor).$init(self);
        ((api.androidx.activity.FullyDrawnReporter) self).reportRunnable = executor;
        return;
    }

    /** a(Landroidx/activity/FullyDrawnReporter;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.activity.FullyDrawnReporter.reportRunnable$lambda$2(arg1);
        return;
    }

    /** postWhenReportersAreDone()V */
    public static void postWhenReportersAreDone(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.activity.FullyDrawnReporter) self).reportPosted;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.activity.FullyDrawnReporter) self).reporterCount;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.activity.FullyDrawnReporter) self).reportPosted = i0;
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).executor;
                    o1 = ((api.androidx.activity.FullyDrawnReporter) self).reportRunnable;
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                case 3:
                    return;
            }
        }
    }

    /** reportRunnable$lambda$2(Landroidx/activity/FullyDrawnReporter;)V */
    public static void reportRunnable$lambda$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.activity.FullyDrawnReporter) arg1).lock;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.activity.FullyDrawnReporter) arg1).reportPosted = i1;
                        i1 = ((api.androidx.activity.FullyDrawnReporter) arg1).reporterCount;
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) arg1).reportedFullyDrawn;
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.activity.FullyDrawnReporter) arg1).reportFullyDrawn;
                        ((api.B6.Functions$a) o1).invoke();
                        ((api.androidx.activity.FullyDrawnReporter) arg1).fullyDrawnReported();
                        block = 5; continue;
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
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addOnReportDrawnListener(LB6/a;)V */
    public static void addOnReportDrawnListener(Object self, Object callback) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) self).reportedFullyDrawn;
                        if (i1 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.activity.FullyDrawnReporter) self).onReportCallbacks;
                        ((api.java.util.Collection) o1).add(callback);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    bridge.Runtime.unlock(o0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.B6.Functions$a) callback).invoke();
                case 7:
                    return;
                case 8:
                    callback = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) callback;
            }
        }
    }

    /** addReporter()V */
    public static void addReporter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) self).reportedFullyDrawn;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) self).reporterCount;
                        i1 = i1 + 1;
                        ((api.androidx.activity.FullyDrawnReporter) self).reporterCount = i1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** fullyDrawnReported()V */
    public static void fullyDrawnReported(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).lock;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.androidx.activity.FullyDrawnReporter) self).reportedFullyDrawn = i1;
                        o1 = ((api.androidx.activity.FullyDrawnReporter) self).onReportCallbacks;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.B6.Functions$a.class);
                        ((api.B6.Functions$a) o2).invoke();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.androidx.activity.FullyDrawnReporter) self).onReportCallbacks;
                        ((api.java.util.List) o1).clear();
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** isFullyDrawnReported()Z */
    public static int isFullyDrawnReported(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) self).reportedFullyDrawn;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** removeOnReportDrawnListener(LB6/a;)V */
    public static void removeOnReportDrawnListener(Object self, Object callback) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.activity.FullyDrawnReporter) self).onReportCallbacks;
                        ((api.java.util.Collection) o1).remove(callback);
                        callback = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    callback = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) callback;
            }
        }
    }

    /** removeReporter()V */
    public static void removeReporter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.FullyDrawnReporter) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) self).reportedFullyDrawn;
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.androidx.activity.FullyDrawnReporter) self).reporterCount;
                        if (i1 <= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i1 = i1 + -1;
                        ((api.androidx.activity.FullyDrawnReporter) self).reporterCount = i1;
                        ((api.androidx.activity.FullyDrawnReporter) self).postWhenReportersAreDone();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
