package lowered.androidx.work.impl.background.greedy;

/** TimeLimiter.kt (androidx.work.impl.background.greedy.TimeLimiter) */
public final class TimeLimiter {
    /** Landroidx/work/impl/WorkLauncher; */
    public Object launcher;
    /** Ljava/lang/Object; */
    public Object lock;
    /** Landroidx/work/RunnableScheduler; */
    public Object runnableScheduler;
    public long timeoutMs;
    /** Ljava/util/Map; */
    public Object tracked;

    /** <init>(Landroidx/work/RunnableScheduler;Landroidx/work/impl/WorkLauncher;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i6 = 0, i7 = 0;
        long l4 = 0L;
        o0 = "runnableScheduler";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "launcher";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i6 = 4;
        i7 = 0;
        o7 = null;
        l4 = 0L;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.androidx.work.impl.background.greedy.TimeLimiter) o1).$init(o2, o3, l4, i6, o7);
        return;
    }

    /** <init>(Landroidx/work/RunnableScheduler;Landroidx/work/impl/WorkLauncher;J)V */
    public static void initialize$2(Object self, Object runnableScheduler, Object launcher, long timeoutMs) throws Throwable {
        Object o0 = null;
        o0 = "runnableScheduler";
        api.kotlin.jvm.internal.Intrinsics.g(runnableScheduler, o0);
        o0 = "launcher";
        api.kotlin.jvm.internal.Intrinsics.g(launcher, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.background.greedy.TimeLimiter) self).runnableScheduler = runnableScheduler;
        ((api.androidx.work.impl.background.greedy.TimeLimiter) self).launcher = launcher;
        ((api.androidx.work.impl.background.greedy.TimeLimiter) self).timeoutMs = timeoutMs;
        runnableScheduler = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) runnableScheduler).$init();
        ((api.androidx.work.impl.background.greedy.TimeLimiter) self).lock = runnableScheduler;
        runnableScheduler = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) runnableScheduler).$init();
        ((api.androidx.work.impl.background.greedy.TimeLimiter) self).tracked = runnableScheduler;
        return;
    }

    /** <init>(Landroidx/work/RunnableScheduler;Landroidx/work/impl/WorkLauncher;JILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, long arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        long lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    oA3 = api.java.util.concurrent.TimeUnit.MINUTES;
                    lA4 = 90L;
                    arg3 = ((api.java.util.concurrent.TimeUnit) oA3).toMillis(lA4);
                case 2:
                    ((api.androidx.work.impl.background.greedy.TimeLimiter) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Landroidx/work/impl/background/greedy/TimeLimiter;Landroidx/work/impl/StartStopToken;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.work.impl.background.greedy.TimeLimiter.track$lambda$0(arg1, arg2);
        return;
    }

    /** track$lambda$0(Landroidx/work/impl/background/greedy/TimeLimiter;Landroidx/work/impl/StartStopToken;)V */
    public static void track$lambda$0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$token";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.androidx.work.impl.background.greedy.TimeLimiter) arg1).launcher;
        i0 = 3;
        ((api.androidx.work.impl.WorkLauncher) arg1).stopWork(arg2, i0);
        return;
    }

    /** cancel(Landroidx/work/impl/StartStopToken;)V */
    public static void cancel(Object self, Object token) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "token";
                    api.kotlin.jvm.internal.Intrinsics.g(token, o0);
                    o0 = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).tracked;
                        token = ((api.java.util.Map) o1).remove(token);
                        token = bridge.Runtime.cast(token, api.java.lang.Runnable.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    if (token == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).runnableScheduler;
                    ((api.androidx.work.RunnableScheduler) o0).cancel(token);
                case 4:
                    return;
                case 5:
                    token = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) token;
            }
        }
    }

    /** track(Landroidx/work/impl/StartStopToken;)V */
    public static void track(Object self, Object token) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "token";
                    api.kotlin.jvm.internal.Intrinsics.g(token, o0);
                    o0 = api.androidx.work.impl.background.greedy.a.$allocate();
                    ((api.androidx.work.impl.background.greedy.a) o0).$init(self, token);
                    o1 = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).lock;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        o2 = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).tracked;
                        token = ((api.java.util.Map) o2).put(token, o0);
                        token = bridge.Runtime.cast(token, api.java.lang.Runnable.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o1);
                    token = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).runnableScheduler;
                    l1 = ((api.androidx.work.impl.background.greedy.TimeLimiter) self).timeoutMs;
                    ((api.androidx.work.RunnableScheduler) token).scheduleWithDelay(l1, o0);
                    return;
                case 3:
                    token = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) token;
            }
        }
    }
}
