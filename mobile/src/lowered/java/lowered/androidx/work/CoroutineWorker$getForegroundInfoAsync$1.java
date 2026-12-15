package lowered.androidx.work;

/** CoroutineWorker.kt (androidx.work.CoroutineWorker$getForegroundInfoAsync$1) */
public final class CoroutineWorker$getForegroundInfoAsync$1 {
    /** Landroidx/work/JobListenableFuture; */
    public Object $jobFuture;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;
    /** Landroidx/work/CoroutineWorker; */
    public Object this$0;

    /** <init>(Landroidx/work/JobListenableFuture;Landroidx/work/CoroutineWorker;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).$jobFuture = arg1;
        ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).this$0 = arg2;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg3);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1.$allocate();
        o0 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).$jobFuture;
        o1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).this$0;
        ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) arg1).$init(o0, o1, arg2);
        return arg1;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).L$0;
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.JobListenableFuture.class);
                    api.e7.Result$p.b(arg1);
                    block = 7; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).$jobFuture;
                    o1 = ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).this$0;
                    ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).L$0 = arg1;
                    ((api.androidx.work.CoroutineWorker$getForegroundInfoAsync$1) self).label = i2;
                    o1 = ((api.androidx.work.CoroutineWorker) o1).getForegroundInfo(self);
                    if (o1 != o0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = arg1;
                    arg1 = o1;
                case 7:
                    ((api.androidx.work.JobListenableFuture) o0).complete(arg1);
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }
}
