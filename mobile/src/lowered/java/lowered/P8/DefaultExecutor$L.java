package lowered.P8;

/** DefaultExecutor.kt (P8.L) */
public final class DefaultExecutor$L {
    /** Ljava/lang/Thread; */
    public static volatile Object _thread;
    public static volatile int debugStatus;
    /** LP8/L; */
    public static Object n;
    public static long KEEP_ALIVE_NANOS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.DefaultExecutor$L.$allocate();
                    ((api.P8.DefaultExecutor$L) o0).$init();
                    api.P8.DefaultExecutor$L.n = o0;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.P8.EventLoop$X.S0(o0, i3, i1, o2);
                    o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l1 = 1000L;
                case 1:
                    try {
                        o3 = "kotlinx.coroutines.DefaultExecutor.keepAlive";
                        o1 = api.java.lang.Long.getLong(o3, l1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.Long.valueOf(l1);
                case 4:
                    l1 = ((api.java.lang.Long) o1).longValue();
                    l0 = ((api.java.util.concurrent.TimeUnit) o0).toNanos(l1);
                    api.P8.DefaultExecutor$L.KEEP_ALIVE_NANOS = l0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.P8.EventLoop$Y) self).$init();
        return;
    }

    /** Y0()Ljava/lang/Thread; */
    public static Object getThread(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.DefaultExecutor$L._thread;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P8.DefaultExecutor$L) self).p1();
                case 2:
                    return o0;
            }
        }
    }

    /** Z0(JLP8/Y$a;)V */
    public static void Z0(Object self, long now, Object delayedTask) throws Throwable {
        ((api.P8.DefaultExecutor$L) self).t1();
        return;
    }

    /** e1(Ljava/lang/Runnable;)V */
    public static void e1(Object self, Object task) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.DefaultExecutor$L) self).isShutDown();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.P8.DefaultExecutor$L) self).t1();
                case 2:
                    ((api.P8.EventLoop$Y) self).$parent$e1(task);
                    return;
            }
        }
    }

    /** o1()V */
    public static void o1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.P8.DefaultExecutor$L) self).isShutdownRequested();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    i0 = 3;
                case 5:
                    try {
                        api.P8.DefaultExecutor$L.debugStatus = i0;
                        ((api.P8.EventLoop$Y) self).j1();
                        o0 = "null cannot be cast to non-null type java.lang.Object";
                        api.kotlin.jvm.internal.Intrinsics.e(self, o0);
                        ((api.java.lang.Object) self).$notifyAll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** p1()Ljava/lang/Thread; */
    public static Object p1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.P8.DefaultExecutor$L._thread;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.Thread.$allocate();
                        o1 = "kotlinx.coroutines.DefaultExecutor";
                        ((api.java.lang.Thread) o0).$init$2(self, o1);
                        api.P8.DefaultExecutor$L._thread = o0;
                        i1 = 1;
                        ((api.java.lang.Thread) o0).setDaemon(i1);
                        ((api.java.lang.Thread) o0).start();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** q1()Z */
    public static int isShutDown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.P8.DefaultExecutor$L.debugStatus;
                    i1 = 4;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** r1()Z */
    public static int isShutdownRequested(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.P8.DefaultExecutor$L.debugStatus;
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 3;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.EventLoop$I0.a;
                    ((api.P8.EventLoop$I0) o0).d(self);
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P8.AbstractTimeSource$b) o0).c();
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        i1 = ((api.P8.DefaultExecutor$L) self).s1();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 4:
                    if (i1 != 0) { block = 10; continue; }
                case 5:
                    api.P8.DefaultExecutor$L._thread = o0;
                    ((api.P8.DefaultExecutor$L) self).o1();
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.P8.AbstractTimeSource$b) o0).g();
                case 7:
                    i0 = ((api.P8.EventLoop$Y) self).isEmpty();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.P8.DefaultExecutor$L) self).getThread();
                case 9:
                    return;
                case 10:
                    l1 = 9223372036854775807L;
                    l3 = l1;
                case 11:
                    try {
                        api.java.lang.Thread.interrupted();
                        l5 = ((api.P8.EventLoop$Y) self).V0();
                        i7 = Long.compare(l5, l1);
                        l8 = 0L;
                        if (i7 != 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o7 = api.P8.AbstractTimeSource$c.a();
                        if (o7 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        l10 = ((api.P8.AbstractTimeSource$b) o7).a();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = caughtError;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        l10 = api.java.lang.System.nanoTime();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        i7 = Long.compare(l3, l1);
                        if (i7 != 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        l3 = api.P8.DefaultExecutor$L.KEEP_ALIVE_NANOS;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    l3 = l3 + l10;
                case 19:
                    l10 = l3 - l10;
                    i7 = Long.compare(l10, l8);
                    if (i7 > 0) { block = 25; continue; }
                case 20:
                    api.P8.DefaultExecutor$L._thread = o0;
                    ((api.P8.DefaultExecutor$L) self).o1();
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    ((api.P8.AbstractTimeSource$b) o0).g();
                case 22:
                    i0 = ((api.P8.EventLoop$Y) self).isEmpty();
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    ((api.P8.DefaultExecutor$L) self).getThread();
                case 24:
                    return;
                case 25:
                    try {
                        l5 = api.z7.l.g(l5, l10);
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 26:
                    try {
                        l3 = l1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 27:
                    try {
                        i7 = Long.compare(l5, l8);
                        if (i7 <= 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 28:
                    try {
                        i7 = ((api.P8.DefaultExecutor$L) self).isShutdownRequested();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 29:
                    if (i7 == 0) { block = 35; continue; }
                case 30:
                    api.P8.DefaultExecutor$L._thread = o0;
                    ((api.P8.DefaultExecutor$L) self).o1();
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    ((api.P8.AbstractTimeSource$b) o0).g();
                case 32:
                    i0 = ((api.P8.EventLoop$Y) self).isEmpty();
                    if (i0 != 0) { block = 34; continue; }
                case 33:
                    ((api.P8.DefaultExecutor$L) self).getThread();
                case 34:
                    return;
                case 35:
                    try {
                        o7 = api.P8.AbstractTimeSource$c.a();
                        if (o7 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 36:
                    try {
                        ((api.P8.AbstractTimeSource$b) o7).b(self, l5);
                        o7 = api.e7.Unit.a;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 37:
                    try {
                        o7 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 38:
                    try {
                        if (o7 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 39:
                    try {
                        api.java.util.concurrent.locks.LockSupport.parkNanos(self, l5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 40:
                    block = 11; continue;
                case 41:
                    api.P8.DefaultExecutor$L._thread = o0;
                    ((api.P8.DefaultExecutor$L) self).o1();
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 43; continue; }
                case 42:
                    ((api.P8.AbstractTimeSource$b) o0).g();
                case 43:
                    i0 = ((api.P8.EventLoop$Y) self).isEmpty();
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    ((api.P8.DefaultExecutor$L) self).getThread();
                case 45:
                    throw (Throwable) o1;
            }
        }
    }

    /** s1()Z */
    public static int s1(Object self) throws Throwable {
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
                        i0 = ((api.P8.DefaultExecutor$L) self).isShutdownRequested();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    i0 = 1;
                case 5:
                    try {
                        api.P8.DefaultExecutor$L.debugStatus = i0;
                        o1 = "null cannot be cast to non-null type java.lang.Object";
                        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
                        ((api.java.lang.Object) self).$notifyAll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 7:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** shutdown()V */
    public static void shutdown(Object self) throws Throwable {
        int i0 = 0;
        i0 = 4;
        api.P8.DefaultExecutor$L.debugStatus = i0;
        ((api.P8.EventLoop$Y) self).shutdown();
        return;
    }

    /** t1()V */
    public static void t1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.concurrent.RejectedExecutionException.$allocate();
        o1 = "DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details";
        ((api.java.util.concurrent.RejectedExecutionException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
