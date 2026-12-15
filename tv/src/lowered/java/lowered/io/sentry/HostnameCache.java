package lowered.io.sentry;

/** HostnameCache.java (io.sentry.F) */
public final class HostnameCache {
    public static long g;
    public static long h;
    /** Lio/sentry/F; */
    public static Object i;
    public long a;
    public volatile String b;
    public volatile long c;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object d;
    /** Ljava/util/concurrent/Callable; */
    public Object e;
    /** Ljava/util/concurrent/ExecutorService; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.HOURS;
        l1 = 5L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.io.sentry.HostnameCache.g = l0;
        o0 = api.java.util.concurrent.TimeUnit.SECONDS;
        l1 = 1L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.io.sentry.HostnameCache.h = l0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L;
        l0 = api.io.sentry.HostnameCache.g;
        ((api.io.sentry.HostnameCache) self).$init(l0);
        return;
    }

    /** <init>(J)V */
    public static void initialize$2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.D.$allocate();
        ((api.io.sentry.D) o0).$init();
        ((api.io.sentry.HostnameCache) self).$init(arg1, o0);
        return;
    }

    /** <init>(JLjava/util/concurrent/Callable;)V */
    public static void initialize$3(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
        ((api.io.sentry.HostnameCache) self).d = o0;
        o0 = api.io.sentry.HostnameCache$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.HostnameCache$b) o0).$init(o1);
        o0 = api.java.util.concurrent.Executors.newSingleThreadExecutor(o0);
        ((api.io.sentry.HostnameCache) self).f = o0;
        ((api.io.sentry.HostnameCache) self).a = arg1;
        oA1 = "getLocalhost is required";
        oA1 = api.io.sentry.util.Objects.c(arg2, oA1);
        oA1 = bridge.Runtime.cast(oA1, api.java.util.concurrent.Callable.class);
        ((api.io.sentry.HostnameCache) self).e = oA1;
        ((api.io.sentry.HostnameCache) self).i();
        return;
    }

    /** a()Ljava/net/InetAddress; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.HostnameCache.g();
        return o0;
    }

    /** b(Lio/sentry/F;)Ljava/lang/Void; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.HostnameCache) arg1).h();
        return arg1;
    }

    /** e()Lio/sentry/F; */
    public static Object e() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.HostnameCache.i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.HostnameCache.$allocate();
                    ((api.io.sentry.HostnameCache) o0).$init();
                    api.io.sentry.HostnameCache.i = o0;
                case 2:
                    o0 = api.io.sentry.HostnameCache.i;
                    return o0;
            }
        }
    }

    /** g()Ljava/net/InetAddress; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.java.net.InetAddress.getLocalHost();
        return o0;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.HostnameCache) self).f;
        ((api.java.util.concurrent.ExecutorService) o0).shutdown();
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.io.sentry.HostnameCache) self).c;
                    l2 = api.java.lang.System.currentTimeMillis();
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.HostnameCache) self).d;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.HostnameCache) self).i();
                case 3:
                    o0 = ((api.io.sentry.HostnameCache) self).b;
                    return o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o2 = null;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        o2 = api.java.util.concurrent.TimeUnit.SECONDS;
        l3 = 1L;
        l2 = ((api.java.util.concurrent.TimeUnit) o2).toMillis(l3);
        l0 = l0 + l2;
        ((api.io.sentry.HostnameCache) self).c = l0;
        return;
    }

    /** h()Ljava/lang/Void; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.io.sentry.HostnameCache) self).e;
                        o1 = ((api.java.util.concurrent.Callable) o1).call();
                        o1 = bridge.Runtime.cast(o1, api.java.net.InetAddress.class);
                        o1 = ((api.java.net.InetAddress) o1).getCanonicalHostName();
                        ((api.io.sentry.HostnameCache) self).b = o1;
                        l1 = api.java.lang.System.currentTimeMillis();
                        l3 = ((api.io.sentry.HostnameCache) self).a;
                        l1 = l1 + l3;
                        ((api.io.sentry.HostnameCache) self).c = l1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.io.sentry.HostnameCache) self).d;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o1).set(i0);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.HostnameCache) self).d;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o2).set(i0);
                    throw (Throwable) o1;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.E.$allocate();
                    ((api.io.sentry.E) o0).$init(self);
                case 1:
                    try {
                        o1 = ((api.io.sentry.HostnameCache) self).f;
                        o0 = ((api.java.util.concurrent.ExecutorService) o1).submit(o0);
                        l1 = api.io.sentry.HostnameCache.h;
                        o3 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        ((api.java.util.concurrent.Future) o0).get(l1, o3);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.util.concurrent.TimeoutException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.io.sentry.HostnameCache) self).f();
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                    ((api.io.sentry.HostnameCache) self).f();
                case 5:
                    return;
            }
        }
    }
}
