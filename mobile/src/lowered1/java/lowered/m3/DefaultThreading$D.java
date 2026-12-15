package lowered.m3;

/** DefaultThreading.android.kt (m3.D) */
public final class DefaultThreading$D {
    public String name;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onUncaughtError;
    /** Lt7/a; */
    public Object timer;
    /** Ljava/util/concurrent/ThreadPoolExecutor; */
    public Object pool;

    /** <init>(Ljava/lang/String;IJLkotlin/jvm/functions/Function2;Lt7/a;)V */
    public static void initialize(Object self, Object name, int threads, long keepAliveMillis, Object onUncaughtError, Object timer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = name;
                    o2 = onUncaughtError;
                    o3 = timer;
                    o4 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o4);
                    o4 = "onUncaughtError";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o4);
                    o4 = "timer";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o4);
                    ((api.java.lang.Object) self).$init();
                    ((api.m3.DefaultThreading$D) o0).name = o1;
                    ((api.m3.DefaultThreading$D) o0).onUncaughtError = o2;
                    ((api.m3.DefaultThreading$D) o0).timer = o3;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i8 = threads;
                    if (i8 != i5) { block = 2; continue; }
                case 1:
                    o5 = api.java.util.concurrent.ThreadPoolExecutor.$allocate();
                    o11 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    o12 = api.java.util.concurrent.LinkedBlockingQueue.$allocate();
                    ((api.java.util.concurrent.LinkedBlockingQueue) o12).$init();
                    o13 = api.m3.DefaultThreading$A.$allocate();
                    ((api.m3.DefaultThreading$A) o13).$init(o1, i4, i3, o2);
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    o6 = o5;
                    l9 = keepAliveMillis;
                    ((api.java.util.concurrent.ThreadPoolExecutor) o6).$init(i7, i8, l9, o11, o12, o13);
                    block = 3; continue;
                case 2:
                    o14 = api.java.util.concurrent.ThreadPoolExecutor.$allocate();
                    o11 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    o12 = api.java.util.concurrent.LinkedBlockingQueue.$allocate();
                    ((api.java.util.concurrent.LinkedBlockingQueue) o12).$init();
                    o13 = api.m3.DefaultThreading$A.$allocate();
                    ((api.m3.DefaultThreading$A) o13).$init(o1, i4, i3, o2);
                    o6 = o14;
                    i7 = threads;
                    i8 = threads;
                    l9 = keepAliveMillis;
                    ((api.java.util.concurrent.ThreadPoolExecutor) o6).$init(i7, i8, l9, o11, o12, o13);
                    ((api.java.util.concurrent.ThreadPoolExecutor) o14).allowCoreThreadTimeOut(i5);
                    o5 = o14;
                case 3:
                    ((api.m3.DefaultThreading$D) o0).pool = o5;
                    return;
            }
        }
    }

    /** e(Lm3/D;Lt7/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.m3.DefaultThreading$D.g(arg1, arg2);
        return;
    }

    /** g(Lm3/D;Lt7/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.m3.DefaultThreading$D) arg1).i(arg2);
        return;
    }

    /** a(JLt7/a;)Lm3/H; */
    public static Object a(Object self, long delayMillis, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.m3.DefaultThreading$D) self).timer;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledThreadPoolExecutor.class);
        oA1 = api.m3.DefaultThreading$q.d(o0, self, delayMillis, arg2);
        return oA1;
    }

    /** d(Lt7/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.m3.DefaultThreading$D) self).pool;
        o1 = api.m3.C.$allocate();
        ((api.m3.C) o1).$init(self, arg1);
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).execute(o1);
        return;
    }

    /** f(Ljava/lang/Runnable;)V */
    public static void f(Object self, Object task) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.Intrinsics.g(task, o0);
        o0 = ((api.m3.DefaultThreading$D) self).pool;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).execute(task);
        return;
    }

    /** h()Ljava/util/concurrent/ThreadPoolExecutor; */
    public static Object getPool(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.DefaultThreading$D) self).pool;
        return o0;
    }

    /** i(Lt7/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.m3.DefaultThreading$D) self).name;
                    o1 = ((api.m3.DefaultThreading$D) self).onUncaughtError;
                case 1:
                    try {
                        ((api.t7.Functions$a) arg1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    api.m3.DefaultThreading$n.a(arg1, o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.DefaultThreading$D) self).pool;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).shutdown();
        return;
    }
}
