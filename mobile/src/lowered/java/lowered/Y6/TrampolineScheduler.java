package lowered.Y6;

/** TrampolineScheduler.java (Y6.m) */
public final class TrampolineScheduler {
    /** LY6/m; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.Y6.TrampolineScheduler.$allocate();
        ((api.Y6.TrampolineScheduler) o0).$init();
        api.Y6.TrampolineScheduler.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.P6.Scheduler) self).$init();
        return;
    }

    /** e()LY6/m; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.Y6.TrampolineScheduler.c;
        return o0;
    }

    /** c()LP6/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Y6.TrampolineScheduler$c.$allocate();
        ((api.Y6.TrampolineScheduler$c) o0).$init();
        return o0;
    }

    /** d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b; */
    public static Object d(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.util.concurrent.TimeUnit) arg3).sleep(arg2);
                        arg1 = api.b7.RxJavaPlugins.l(arg1);
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    oA2 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) oA2).interrupt();
                    api.b7.RxJavaPlugins.k(arg1);
                case 3:
                    arg1 = api.T6.EmptyDisposable.INSTANCE;
                    return arg1;
            }
        }
    }
}
