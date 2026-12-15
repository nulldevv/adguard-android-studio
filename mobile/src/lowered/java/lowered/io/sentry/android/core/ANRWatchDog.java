package lowered.io.sentry.android.core;

/** ANRWatchDog.java (io.sentry.android.core.c) */
public final class ANRWatchDog {
    public boolean e;
    /** Lio/sentry/android/core/c$a; */
    public Object i;
    /** Lio/sentry/android/core/i0; */
    public Object j;
    /** Lio/sentry/transport/p; */
    public Object k;
    public long l;
    public long m;
    /** Lio/sentry/ILogger; */
    public Object n;
    public volatile long o;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object p;
    /** Landroid/content/Context; */
    public Object q;
    /** Ljava/lang/Runnable; */
    public Object r;

    /** <init>(JZLio/sentry/android/core/c$a;Lio/sentry/ILogger;Landroid/content/Context;)V */
    public static void initialize(Object self, long arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i6 = 0;
        long l2 = 0L, l4 = 0L;
        o1 = api.io.sentry.android.core.a.$allocate();
        ((api.io.sentry.android.core.a) o1).$init();
        o9 = api.io.sentry.android.core.MainLooperHandler.$allocate();
        ((api.io.sentry.android.core.MainLooperHandler) o9).$init();
        l4 = 500L;
        o0 = self;
        l2 = arg1;
        i6 = arg2;
        o7 = arg3;
        o8 = arg4;
        o10 = arg5;
        ((api.io.sentry.android.core.ANRWatchDog) o0).$init(o1, l2, l4, i6, o7, o8, o9, o10);
        return;
    }

    /** <init>(Lio/sentry/transport/p;JJZLio/sentry/android/core/c$a;Lio/sentry/ILogger;Lio/sentry/android/core/i0;Landroid/content/Context;)V */
    public static void initialize$2(Object self, Object arg1, long arg2, long arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null, oA4 = null;
        int i1 = 0, iA1 = 0;
        long l0 = 0L, lA6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "|ANR-WatchDog|";
                    ((api.java.lang.Thread) self).$init(o0);
                    l0 = 0L;
                    ((api.io.sentry.android.core.ANRWatchDog) self).o = l0;
                    o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
                    ((api.io.sentry.android.core.ANRWatchDog) self).p = o0;
                    ((api.io.sentry.android.core.ANRWatchDog) self).k = arg1;
                    ((api.io.sentry.android.core.ANRWatchDog) self).m = arg2;
                    ((api.io.sentry.android.core.ANRWatchDog) self).l = arg3;
                    ((api.io.sentry.android.core.ANRWatchDog) self).e = arg4;
                    ((api.io.sentry.android.core.ANRWatchDog) self).i = arg5;
                    ((api.io.sentry.android.core.ANRWatchDog) self).n = arg6;
                    ((api.io.sentry.android.core.ANRWatchDog) self).j = arg7;
                    ((api.io.sentry.android.core.ANRWatchDog) self).q = arg8;
                    oA4 = api.io.sentry.android.core.b.$allocate();
                    ((api.io.sentry.android.core.b) oA4).$init(self, arg1);
                    ((api.io.sentry.android.core.ANRWatchDog) self).r = oA4;
                    arg3 = ((api.io.sentry.android.core.ANRWatchDog) self).l;
                    lA6 = 2L;
                    arg3 = arg3 * lA6;
                    iA1 = Long.compare(arg2, arg3);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.io.sentry.android.core.ANRWatchDog) self).l;
                    arg2 = arg2 * lA6;
                    oA2 = api.java.lang.Long.valueOf(arg2);
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                    oA3 = "ANRWatchDog: timeoutIntervalMillis has to be at least %d ms";
                    oA2 = api.java.lang.String.format(oA3, oA2);
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Lio/sentry/android/core/c;Lio/sentry/transport/p;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.ANRWatchDog) arg1).e(arg2);
        return;
    }

    /** b()J */
    public static long b() throws Throwable {
        long l0 = 0L;
        l0 = api.io.sentry.android.core.ANRWatchDog.d();
        return l0;
    }

    /** d()J */
    public static long d() throws Throwable {
        long l0 = 0L;
        l0 = api.android.os.SystemClock.uptimeMillis();
        return l0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).q;
                    o1 = "activity";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.app.ActivityManager.class);
                    i1 = 1;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    try {
                        o0 = ((api.android.app.ActivityManager) o0).getProcessesInErrorState();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o2 = ((api.io.sentry.android.core.ANRWatchDog) self).n;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Error getting ActivityManager#getProcessesInErrorState.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o0);
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.util.List) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.app.ActivityManager$ProcessErrorStateInfo.class);
                    i2 = ((api.android.app.ActivityManager$ProcessErrorStateInfo) o2).condition;
                    i3 = 2;
                    if (i2 != i3) { block = 6; continue; }
                case 8:
                    return i1;
                case 9:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 10:
                    return i1;
            }
        }
    }

    /** e(Lio/sentry/transport/p;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        l0 = ((api.io.sentry.transport.ICurrentDateProvider) arg1).a();
        ((api.io.sentry.android.core.ANRWatchDog) self).o = l0;
        arg1 = ((api.io.sentry.android.core.ANRWatchDog) self).p;
        i0 = 0;
        o0 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).set(i0);
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).r;
                    ((api.java.lang.Runnable) o0).run();
                case 1:
                    i0 = ((api.java.lang.Thread) self).isInterrupted();
                    if (i0 != 0) { block = 16; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).j;
                    o1 = ((api.io.sentry.android.core.ANRWatchDog) self).r;
                    ((api.io.sentry.android.core.MainLooperHandler) o0).b(o1);
                case 3:
                    try {
                        l0 = ((api.io.sentry.android.core.ANRWatchDog) self).l;
                        api.java.lang.Thread.sleep(l0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).k;
                    l0 = ((api.io.sentry.transport.ICurrentDateProvider) o0).a();
                    l2 = ((api.io.sentry.android.core.ANRWatchDog) self).o;
                    l0 = l0 - l2;
                    l2 = ((api.io.sentry.android.core.ANRWatchDog) self).m;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 1; continue; }
                case 5:
                    i0 = ((api.io.sentry.android.core.ANRWatchDog) self).e;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    i0 = api.android.os.Debug.isDebuggerConnected();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = api.android.os.Debug.waitingForDebugger();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).n;
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = "An ANR was detected but ignored because the debugger is connected.";
                    o2 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) o0).c(o3, o4, o2);
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).p;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    block = 1; continue;
                case 9:
                    i0 = ((api.io.sentry.android.core.ANRWatchDog) self).c();
                    if (i0 == 0) { block = 1; continue; }
                case 10:
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).p;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i2, i1);
                    if (i0 == 0) { block = 1; continue; }
                case 11:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Application Not Responding for at least ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.io.sentry.android.core.ANRWatchDog) self).m;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = " ms.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.io.sentry.android.core.ApplicationNotResponding.$allocate();
                    o2 = ((api.io.sentry.android.core.ANRWatchDog) self).j;
                    o2 = ((api.io.sentry.android.core.MainLooperHandler) o2).a();
                    ((api.io.sentry.android.core.ApplicationNotResponding) o1).$init(o0, o2);
                    o0 = ((api.io.sentry.android.core.ANRWatchDog) self).i;
                    ((api.io.sentry.android.core.ANRWatchDog$a) o0).a(o1);
                    block = 1; continue;
                case 12:
                    o0 = caughtError;
                case 13:
                    try {
                        o1 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) o1).interrupt();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    o1 = ((api.io.sentry.android.core.ANRWatchDog) self).n;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o3 = "Interrupted: %s";
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o0);
                    return;
                case 15:
                    o1 = ((api.io.sentry.android.core.ANRWatchDog) self).n;
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o3 = "Failed to interrupt due to SecurityException: %s";
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o0);
                case 16:
                    return;
            }
        }
    }
}
