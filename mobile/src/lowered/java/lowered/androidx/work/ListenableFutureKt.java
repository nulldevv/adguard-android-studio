package lowered.androidx.work;

/** ListenableFuture.kt (androidx.work.ListenableFutureKt) */
public final class ListenableFutureKt {

    /** await(La6/a;Lj7/d;)Ljava/lang/Object; */
    public static Object await(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.Future) arg1).isDone();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    try {
                        arg1 = ((api.java.util.concurrent.Future) arg1).get();
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = arg2;
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.P8.CancellableContinuationImpl$m.$allocate();
                    o1 = api.k7.b.c(arg2);
                    i2 = 1;
                    ((api.P8.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.P8.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.work.ListenableFutureKt$await$2$1.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$1) o1).$init(o0, arg1);
                    o2 = api.androidx.work.DirectExecutor.INSTANCE;
                    ((api.a6.ListenableFuture) arg1).addListener(o1, o2);
                    o1 = api.androidx.work.ListenableFutureKt$await$2$2.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$2) o1).$init(arg1);
                    ((api.P8.CancellableContinuation$l) o0).d(o1);
                    arg1 = ((api.P8.CancellableContinuationImpl$m) o0).w();
                    o0 = api.k7.b.d();
                    if (arg1 != o0) { block = 9; continue; }
                case 8:
                    api.l7.DebugProbes.c(arg2);
                case 9:
                    return arg1;
            }
        }
    }

    /** await$$forInline(La6/a;Lj7/d;)Ljava/lang/Object; */
    public static Object await$$forInline(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.Future) arg1).isDone();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    try {
                        arg1 = ((api.java.util.concurrent.Future) arg1).get();
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg1 = arg2;
                case 5:
                    throw (Throwable) arg1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    api.kotlin.jvm.internal.o.c(i0);
                    o0 = api.P8.CancellableContinuationImpl$m.$allocate();
                    o1 = api.k7.b.c(arg2);
                    i2 = 1;
                    ((api.P8.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.P8.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.work.ListenableFutureKt$await$2$1.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$1) o1).$init(o0, arg1);
                    o3 = api.androidx.work.DirectExecutor.INSTANCE;
                    ((api.a6.ListenableFuture) arg1).addListener(o1, o3);
                    o1 = api.androidx.work.ListenableFutureKt$await$2$2.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$2) o1).$init(arg1);
                    ((api.P8.CancellableContinuation$l) o0).d(o1);
                    arg1 = api.e7.Unit.a;
                    arg1 = ((api.P8.CancellableContinuationImpl$m) o0).w();
                    o0 = api.k7.b.d();
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    api.l7.DebugProbes.c(arg2);
                case 8:
                    api.kotlin.jvm.internal.o.c(i2);
                    return arg1;
            }
        }
    }
}
