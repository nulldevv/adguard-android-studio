package lowered.androidx.core.provider;

/** androidx.core.provider.RequestExecutor */
public final class RequestExecutor {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createDefaultExecutor(Ljava/lang/String;II)Ljava/util/concurrent/ThreadPoolExecutor; */
    public static Object createDefaultExecutor(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        o7 = api.androidx.core.provider.RequestExecutor$DefaultThreadFactory.$allocate();
        ((api.androidx.core.provider.RequestExecutor$DefaultThreadFactory) o7).$init(arg1, arg2);
        arg1 = api.java.util.concurrent.ThreadPoolExecutor.$allocate();
        l3 = (long) arg3;
        o5 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        o6 = api.java.util.concurrent.LinkedBlockingDeque.$allocate();
        ((api.java.util.concurrent.LinkedBlockingDeque) o6).$init();
        i1 = 0;
        o1 = null;
        i2 = 1;
        o0 = arg1;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).$init(i1, i2, l3, o5, o6, o7);
        arg2 = 1;
        ((api.java.util.concurrent.ThreadPoolExecutor) arg1).allowCoreThreadTimeOut(arg2);
        return arg1;
    }

    /** createHandlerExecutor(Landroid/os/Handler;)Ljava/util/concurrent/Executor; */
    public static Object createHandlerExecutor(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.provider.RequestExecutor$HandlerExecutor.$allocate();
        ((api.androidx.core.provider.RequestExecutor$HandlerExecutor) o0).$init(arg1);
        return o0;
    }

    /** execute(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;Landroidx/core/util/Consumer;)V */
    public static void execute(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.provider.CalleeHandler.create();
        o1 = api.androidx.core.provider.RequestExecutor$ReplyRunnable.$allocate();
        ((api.androidx.core.provider.RequestExecutor$ReplyRunnable) o1).$init(o0, arg2, arg3);
        ((api.java.util.concurrent.Executor) arg1).execute(o1);
        return;
    }

    /** submit(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;I)Ljava/lang/Object; */
    public static Object submit(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit(arg2);
                    lA1 = (long) arg3;
                case 1:
                    try {
                        o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        arg1 = ((api.java.util.concurrent.Future) arg1).get(lA1, o0);
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.util.concurrent.TimeoutException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    arg1 = api.java.lang.InterruptedException.$allocate();
                    arg2 = "timeout";
                    ((api.java.lang.InterruptedException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
