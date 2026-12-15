package lowered.com.adguard.mobile.multikit.common.management.periodic_job;

/** PeriodicJobWorker.kt (com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) */
public abstract class PeriodicJobWorker {
    /** Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker$a; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Ljava/lang/Thread; */
    public volatile Object e;

    /** d()LL3/b; */
    public abstract Object d();

    /** e(Ljava/util/Set;)LL3/a; */
    public abstract Object e(Object tags);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V */
    public static void initialize(Object self, Object context, Object workerParams) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "workerParams";
        api.kotlin.jvm.internal.Intrinsics.g(workerParams, o0);
        ((api.androidx.work.Worker) self).$init(context, workerParams);
        return;
    }

    /** a()Landroidx/work/ListenableWorker$Result; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).f();
                    o0 = ((api.androidx.work.ListenableWorker) self).getTags();
                    o1 = "getTags(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).e(o0);
                    o1 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).d();
                    o1 = ((api.L3.PeriodicJobFactory) o1).a(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).c(o0);
                    return o0;
                case 2:
                    i2 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).b();
                    o3 = "retry(...)";
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.work.ListenableWorker$Result.retry();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    return o0;
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o1).getCanRun();
                    o2 = ((api.t7.Functions$a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.j;
                    o0 = ((api.L3.JobId) o0).getTag();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "Periodic job can\'t schedule runner. Id: ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).info(o0);
                    o0 = api.androidx.work.ListenableWorker$Result.retry();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    return o0;
                case 6:
                    o2 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.j;
                    o3 = ((api.L3.JobId) o0).getTag();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Running periodic job with tag ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).info(o3);
                    o1 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o1).d();
                    o3 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$c.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    o4 = "Periodic job with tag ";
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.L3.JobId) o0).getTag();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " completed successfully";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o2).info(o0);
                    o0 = api.androidx.work.ListenableWorker$Result.success();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    block = 14; continue;
                case 8:
                    o3 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$a.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.L3.JobId) o0).getTag();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " failed, retrying with backoff";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o2).info(o0);
                    o0 = api.androidx.work.ListenableWorker$Result.retry();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    block = 14; continue;
                case 10:
                    o3 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$d.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.L3.JobId) o0).getTag();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " timed out, retrying with backoff";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o2).warn(o0);
                    o0 = api.androidx.work.ListenableWorker$Result.retry();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    block = 14; continue;
                case 12:
                    o3 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$b.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o0 = ((api.L3.JobId) o0).getTag();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " was interrupted, retrying with backoff";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o2).info(o0);
                    o0 = api.androidx.work.ListenableWorker$Result.retry();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 14:
                    return o0;
                case 15:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** c(LL3/a;)Landroidx/work/ListenableWorker$Result; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.j;
        o1 = ((api.androidx.work.ListenableWorker) self).getTags();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Periodic job was not found. Tags: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o1 = ", resolved id: ";
        ((api.java.lang.StringBuilder) o2).append(o1);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).warn(arg1);
        arg1 = api.androidx.work.ListenableWorker$Result.success();
        o0 = "success(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** doWork()Landroidx/work/ListenableWorker$Result; */
    public static Object doWork(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).workerThread = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).workerThread = o0;
                    return o1;
                case 3:
                    o1 = caughtError;
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).workerThread = o0;
                    throw (Throwable) o1;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        return;
    }

    /** onStopped()V */
    public static void onStopped(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.ListenableWorker) self).$parent$onStopped();
                    o0 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.j;
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    o2 = api.k3.AndroidVersion.a;
                    i2 = ((api.k3.AndroidVersion) o2).isAndroidSOrNewer();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.work.ListenableWorker) self).getStopReason();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = " Stop reason: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 3; continue;
                case 2:
                    o2 = "";
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " stopped by system.";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).warn(o1);
                case 4:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).workerThread;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.java.lang.Thread) o0).interrupt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker.j;
                    o2 = "The error occurred while interrupt workerThread";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 8:
                    return;
            }
        }
    }
}
