package lowered.io.sentry.transport;

/** io.sentry.transport.A$a */
public final class A$a {

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).$init();
        ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).setState(arg1);
        return;
    }

    /** a(Lio/sentry/transport/A$a;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.transport.A$a) arg1).e();
        return iA0;
    }

    /** b(Lio/sentry/transport/A$a;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.io.sentry.transport.A$a) arg1).d();
        return;
    }

    /** c(Lio/sentry/transport/A$a;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.io.sentry.transport.A$a) arg1).f();
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).releaseShared(i0);
        return;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).getState();
        return i0;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).getState();
                    i1 = i0 + 1;
                    i0 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).compareAndSetState(i0, i1);
                    if (i0 == 0) { block = 0; continue; }
                case 1:
                    return;
            }
        }
    }

    /** tryAcquireShared(I)I */
    public static int tryAcquireShared(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).getState();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = -1;
                case 3:
                    return arg1;
            }
        }
    }

    /** tryReleaseShared(I)Z */
    public static int tryReleaseShared(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).getState();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = arg1 + -1;
                    arg1 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) self).compareAndSetState(arg1, i1);
                    if (arg1 == 0) { block = 0; continue; }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
