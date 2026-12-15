package lowered.androidx.work;

/** CoroutineWorker.kt (androidx.work.CoroutineWorker$startWork$1) */
public final class CoroutineWorker$startWork$1 {
    public int label;
    /** Landroidx/work/CoroutineWorker; */
    public Object this$0;

    /** <init>(Landroidx/work/CoroutineWorker;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.work.CoroutineWorker$startWork$1) self).this$0 = arg1;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.work.CoroutineWorker$startWork$1.$allocate();
        o0 = ((api.androidx.work.CoroutineWorker$startWork$1) self).this$0;
        ((api.androidx.work.CoroutineWorker$startWork$1) arg1).$init(o0, arg2);
        return arg1;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.work.CoroutineWorker$startWork$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.CoroutineWorker$startWork$1.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.work.CoroutineWorker$startWork$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.work.CoroutineWorker$startWork$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.work.CoroutineWorker$startWork$1) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    if (i1 != i2) { block = 5; continue; }
                case 2:
                    try {
                        api.e7.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 9; continue;
                case 4:
                    arg1 = caughtError;
                    block = 11; continue;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    api.e7.Result$p.b(arg1);
                case 7:
                    try {
                        arg1 = ((api.androidx.work.CoroutineWorker$startWork$1) self).this$0;
                        ((api.androidx.work.CoroutineWorker$startWork$1) self).label = i2;
                        arg1 = ((api.androidx.work.CoroutineWorker) arg1).doWork(self);
                        if (arg1 != o0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.ListenableWorker$Result.class);
                        o0 = ((api.androidx.work.CoroutineWorker$startWork$1) self).this$0;
                        o0 = ((api.androidx.work.CoroutineWorker) o0).getFuture();
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o0).set(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.work.CoroutineWorker$startWork$1) self).this$0;
                    o0 = ((api.androidx.work.CoroutineWorker) o0).getFuture();
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o0).setException(arg1);
                case 12:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }
}
