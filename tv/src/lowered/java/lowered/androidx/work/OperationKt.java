package lowered.androidx.work;

/** Operation.kt (androidx.work.OperationKt) */
public final class OperationKt {

    /** await(Landroidx/work/Operation;Lr6/d;)Ljava/lang/Object; */
    public static Object await(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.androidx.work.OperationKt$await$1 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.OperationKt$await$1.class);
                    i1 = ((api.androidx.work.OperationKt$await$1) o0).label;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.androidx.work.OperationKt$await$1) o0).label = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.work.OperationKt$await$1.$allocate();
                    ((api.androidx.work.OperationKt$await$1) o0).$init(arg2);
                case 4:
                    arg2 = ((api.androidx.work.OperationKt$await$1) o0).result;
                    o1 = api.s6.b.d();
                    i2 = ((api.androidx.work.OperationKt$await$1) o0).label;
                    i3 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.work.OperationKt$await$1) o0).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.W4.ListenableFuture.class);
                    api.m6.Result$p.b(arg2);
                    block = 19; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    api.m6.Result$p.b(arg2);
                    arg1 = ((api.androidx.work.Operation) arg1).getResult();
                    arg2 = "result";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    iA1 = ((api.java.util.concurrent.Future) arg1).isDone();
                    if (iA1 == 0) { block = 15; continue; }
                case 9:
                    try {
                        arg1 = ((api.java.util.concurrent.Future) arg1).get();
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 20; continue;
                case 11:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg1 = arg2;
                case 14:
                    throw (Throwable) arg1;
                case 15:
                    ((api.androidx.work.OperationKt$await$1) o0).L$0 = arg1;
                    ((api.androidx.work.OperationKt$await$1) o0).label = i3;
                    arg2 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o2 = api.s6.b.c(o0);
                    ((api.X7.CancellableContinuationImpl$m) arg2).$init(o2, i3);
                    ((api.X7.CancellableContinuationImpl$m) arg2).z();
                    o2 = api.androidx.work.ListenableFutureKt$await$2$1.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$1) o2).$init(arg2, arg1);
                    o3 = api.androidx.work.DirectExecutor.INSTANCE;
                    ((api.W4.ListenableFuture) arg1).addListener(o2, o3);
                    o2 = api.androidx.work.ListenableFutureKt$await$2$2.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$2) o2).$init(arg1);
                    ((api.X7.CancellableContinuation$l) arg2).b(o2);
                    arg2 = ((api.X7.CancellableContinuationImpl$m) arg2).w();
                    arg1 = api.s6.b.d();
                    if (arg2 != arg1) { block = 17; continue; }
                case 16:
                    api.t6.DebugProbes.c(o0);
                case 17:
                    if (arg2 != o1) { block = 19; continue; }
                case 18:
                    return o1;
                case 19:
                    arg1 = arg2;
                case 20:
                    arg2 = "result.await()";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** await$$forInline(Landroidx/work/Operation;Lr6/d;)Ljava/lang/Object; */
    public static Object await$$forInline(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.work.Operation) arg1).getResult();
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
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
                    block = 9; continue;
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
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg2);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.work.ListenableFutureKt$await$2$1.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$1) o1).$init(o0, arg1);
                    o3 = api.androidx.work.DirectExecutor.INSTANCE;
                    ((api.W4.ListenableFuture) arg1).addListener(o1, o3);
                    o1 = api.androidx.work.ListenableFutureKt$await$2$2.$allocate();
                    ((api.androidx.work.ListenableFutureKt$await$2$2) o1).$init(arg1);
                    ((api.X7.CancellableContinuation$l) o0).b(o1);
                    arg1 = api.m6.Unit.a;
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    api.t6.DebugProbes.c(arg2);
                case 8:
                    api.kotlin.jvm.internal.o.c(i2);
                case 9:
                    arg2 = "result.await()";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
            }
        }
    }
}
