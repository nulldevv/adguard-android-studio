package lowered.androidx.work;

/** ListenableFuture.kt (androidx.work.JobListenableFuture) */
public final class JobListenableFuture {
    /** LP8/n0; */
    public Object job;
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object underlying;

    /** <init>(LP8/n0;Landroidx/work/impl/utils/futures/SettableFuture;)V */
    public static void initialize(Object self, Object job, Object underlying) throws Throwable {
        Object o0 = null;
        o0 = "job";
        api.kotlin.jvm.internal.Intrinsics.g(job, o0);
        o0 = "underlying";
        api.kotlin.jvm.internal.Intrinsics.g(underlying, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.JobListenableFuture) self).job = job;
        ((api.androidx.work.JobListenableFuture) self).underlying = underlying;
        underlying = api.androidx.work.JobListenableFuture$1.$allocate();
        ((api.androidx.work.JobListenableFuture$1) underlying).$init(self);
        ((api.P8.Job$n0) job).X(underlying);
        return;
    }

    /** <init>(LP8/n0;Landroidx/work/impl/utils/futures/SettableFuture;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.work.impl.utils.futures.SettableFuture.create();
                    oA3 = "create()";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, oA3);
                case 2:
                    ((api.androidx.work.JobListenableFuture) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** access$getUnderlying$p(Landroidx/work/JobListenableFuture;)Landroidx/work/impl/utils/futures/SettableFuture; */
    public static Object access$getUnderlying$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.work.JobListenableFuture) arg1).underlying;
        return arg1;
    }

    /** addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V */
    public static void addListener(Object self, Object p0, Object p1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).addListener(p0, p1);
        return;
    }

    /** cancel(Z)Z */
    public static int cancel(Object self, int p0) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        p0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).cancel(p0);
        return p0;
    }

    /** complete(Ljava/lang/Object;)V */
    public static void complete(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        ((api.androidx.work.impl.utils.futures.SettableFuture) o0).set(arg1);
        return;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        o0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).get();
        return o0;
    }

    /** get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; */
    public static Object get2(Object self, long p0, Object p1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        oA1 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).get(p0, p1);
        return oA1;
    }

    /** isCancelled()Z */
    public static int isCancelled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isCancelled();
        return i0;
    }

    /** isDone()Z */
    public static int isDone(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.JobListenableFuture) self).underlying;
        i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) o0).isDone();
        return i0;
    }
}
