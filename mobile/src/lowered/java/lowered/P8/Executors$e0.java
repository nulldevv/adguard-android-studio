package lowered.P8;

/** Executors.kt (P8.e0) */
public final class Executors$e0 {
    /** Ljava/util/concurrent/Executor; */
    public Object executor;

    /** <init>(Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object executor) throws Throwable {
        ((api.P8.Executors$d0) self).$init();
        ((api.P8.Executors$e0) self).executor = executor;
        executor = ((api.P8.Executors$e0) self).getExecutor();
        api.U8.Concurrent.a(executor);
        return;
    }

    /** E0()Ljava/util/concurrent/Executor; */
    public static Object getExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P8.Executors$e0) self).executor;
        return o0;
    }

    /** N(Lj7/g;Ljava/util/concurrent/RejectedExecutionException;)V */
    public static void N(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "The task was rejected";
        arg2 = api.P8.Exceptions$c0.a(o0, arg2);
        api.P8.r0.c(context, arg2);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.Executors$e0) self).getExecutor();
                    i1 = (o0 instanceof api.java.util.concurrent.ExecutorService ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ExecutorService.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.concurrent.ExecutorService) o0).shutdown();
                case 5:
                    return;
            }
        }
    }

    /** dispatch(Lj7/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.P8.Executors$e0) self).getExecutor();
                        o1 = api.P8.AbstractTimeSource$c.a();
                        if (o1 == null) { block = 4; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.P8.AbstractTimeSource$b) o1).h(arg2);
                        if (o1 != null) { block = 5; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = arg2;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.concurrent.Executor) o0).execute(o1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 10; continue;
                case 7:
                    o1 = api.P8.AbstractTimeSource$c.a();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.P8.AbstractTimeSource$b) o1).e();
                case 9:
                    ((api.P8.Executors$e0) self).N(context, o0);
                    o0 = api.P8.Dispatchers.b();
                    ((api.P8.CoroutineDispatcher) o0).dispatch(context, arg2);
                case 10:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.P8.Executors$e0 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    other = bridge.Runtime.cast(other, api.P8.Executors$e0.class);
                    other = ((api.P8.Executors$e0) other).getExecutor();
                    o0 = ((api.P8.Executors$e0) self).getExecutor();
                    if (other != o0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P8.Executors$e0) self).getExecutor();
        i0 = api.java.lang.System.identityHashCode(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P8.Executors$e0) self).getExecutor();
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
