package lowered.p2;

/** DefaultThreading.android.kt (p2.C) */
public final class DefaultThreading$C {
    public String name;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onUncaughtError;
    /** LB6/a; */
    public Object timer;
    /** Ljava/util/concurrent/ThreadPoolExecutor; */
    public Object pool;

    /** <init>(Ljava/lang/String;IJLkotlin/jvm/functions/Function2;LB6/a;)V */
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
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    o4 = "onUncaughtError";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o4 = "timer";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.java.lang.Object) self).$init();
                    ((api.p2.DefaultThreading$C) o0).name = o1;
                    ((api.p2.DefaultThreading$C) o0).onUncaughtError = o2;
                    ((api.p2.DefaultThreading$C) o0).timer = o3;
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
                    o13 = api.p2.DefaultThreading$z.$allocate();
                    ((api.p2.DefaultThreading$z) o13).$init(o1, i4, i3, o2);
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
                    o13 = api.p2.DefaultThreading$z.$allocate();
                    ((api.p2.DefaultThreading$z) o13).$init(o1, i4, i3, o2);
                    o6 = o14;
                    i7 = threads;
                    i8 = threads;
                    l9 = keepAliveMillis;
                    ((api.java.util.concurrent.ThreadPoolExecutor) o6).$init(i7, i8, l9, o11, o12, o13);
                    ((api.java.util.concurrent.ThreadPoolExecutor) o14).allowCoreThreadTimeOut(i5);
                    o5 = o14;
                case 3:
                    ((api.p2.DefaultThreading$C) o0).pool = o5;
                    return;
            }
        }
    }

    /** e(Lp2/C;LB6/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.p2.DefaultThreading$C.g(arg1, arg2);
        return;
    }

    /** g(Lp2/C;LB6/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$block";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.p2.DefaultThreading$C) arg1).i(arg2);
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.p2.DefaultThreading$C) self).pool;
        o1 = api.p2.B.$allocate();
        ((api.p2.B) o1).$init(self, arg1);
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).execute(o1);
        return;
    }

    /** d(JLB6/a;)Lp2/G; */
    public static Object d(Object self, long delayMillis, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.p2.DefaultThreading$C) self).timer;
        o0 = ((api.B6.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledThreadPoolExecutor.class);
        oA1 = api.p2.DefaultThreading$p.d(o0, self, delayMillis, arg2);
        return oA1;
    }

    /** f(Ljava/lang/Runnable;)V */
    public static void f(Object self, Object task) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.Intrinsics.f(task, o0);
        o0 = ((api.p2.DefaultThreading$C) self).pool;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).execute(task);
        return;
    }

    /** h()Ljava/util/concurrent/ThreadPoolExecutor; */
    public static Object getPool(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.DefaultThreading$C) self).pool;
        return o0;
    }

    /** i(LB6/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.p2.DefaultThreading$C) self).name;
                    o1 = ((api.p2.DefaultThreading$C) self).onUncaughtError;
                case 1:
                    try {
                        ((api.B6.Functions$a) arg1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    api.p2.DefaultThreading$m.a(arg1, o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.DefaultThreading$C) self).pool;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).shutdown();
        return;
    }
}
