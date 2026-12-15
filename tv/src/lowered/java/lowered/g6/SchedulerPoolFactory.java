package lowered.g6;

/** SchedulerPoolFactory.java (g6.k) */
public final class SchedulerPoolFactory {
    public static boolean a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.g6.SchedulerPoolFactory$a.$allocate();
        ((api.g6.SchedulerPoolFactory$a) o0).$init();
        i1 = 1;
        o2 = "rx3.purge-enabled";
        i0 = api.g6.SchedulerPoolFactory.b(i1, o2, i1, i1, o0);
        api.g6.SchedulerPoolFactory.a = i0;
        return;
    }

    /** a(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.java.util.concurrent.ScheduledThreadPoolExecutor.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.ScheduledThreadPoolExecutor) o0).$init(i1, arg1);
        iA0 = api.g6.SchedulerPoolFactory.a;
        ((api.java.util.concurrent.ScheduledThreadPoolExecutor) o0).setRemoveOnCancelPolicy(iA0);
        return o0;
    }

    /** b(ZLjava/lang/String;ZZLa6/d;)Z */
    public static int b(int arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    try {
                        oA0 = ((api.a6.Function) arg5).apply(arg2);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.String.class);
                        if (oA0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        return arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg2 = "true";
                        arg1 = ((api.java.lang.String) arg2).$equals(oA0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    oA0 = caughtError;
                    api.Z5.Exceptions.b(oA0);
                    return arg3;
                case 6:
                    return arg4;
            }
        }
    }
}
