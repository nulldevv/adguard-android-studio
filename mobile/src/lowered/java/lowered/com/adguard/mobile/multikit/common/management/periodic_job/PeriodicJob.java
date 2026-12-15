package lowered.com.adguard.mobile.multikit.common.management.periodic_job;

/** PeriodicJob.kt (com.adguard.mobile.multikit.common.management.periodic_job.b) */
public final class PeriodicJob {
    /** Lcom/adguard/mobile/multikit/common/management/periodic_job/b$e; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** LL3/a; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object configureBuilder;
    /** Lt7/a; */
    public Object runBeforeJobRunner;
    /** Lkotlin/jvm/functions/Function1; */
    public Object jobRunner;
    /** Lt7/a; */
    public Object canScheduleRunner;
    /** Lt7/a; */
    public Object canRun;
    /** Landroidx/work/Constraints; */
    public Object actualConstraints;
    /** Lt7/a; */
    public Object createBuilder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$e) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob.j = o0;
        return;
    }

    /** <init>(LL3/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object id, Object workerClass, long periodicInterval, long flexInterval, Object constraints, Object configureBuilder, Object runBeforeJobRunner, Object jobRunner, Object canScheduleRunner, Object canRun) throws Throwable {
        Object o0 = null;
        long lA9 = 0L, lA11 = 0L;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o0);
        o0 = "workerClass";
        api.kotlin.jvm.internal.Intrinsics.g(workerClass, o0);
        o0 = "constraints";
        api.kotlin.jvm.internal.Intrinsics.g(constraints, o0);
        o0 = "configureBuilder";
        api.kotlin.jvm.internal.Intrinsics.g(configureBuilder, o0);
        o0 = "jobRunner";
        api.kotlin.jvm.internal.Intrinsics.g(jobRunner, o0);
        o0 = "canScheduleRunner";
        api.kotlin.jvm.internal.Intrinsics.g(canScheduleRunner, o0);
        o0 = "canRun";
        api.kotlin.jvm.internal.Intrinsics.g(canRun, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).a = id;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).configureBuilder = configureBuilder;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).runBeforeJobRunner = runBeforeJobRunner;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).jobRunner = jobRunner;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).canScheduleRunner = canScheduleRunner;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).canRun = canRun;
        id = api.androidx.work.Constraints$Builder.$allocate();
        ((api.androidx.work.Constraints$Builder) id).$init();
        id = ((api.kotlin.jvm.functions.Function1) constraints).invoke(id);
        id = bridge.Runtime.cast(id, api.androidx.work.Constraints$Builder.class);
        id = ((api.androidx.work.Constraints$Builder) id).build();
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).actualConstraints = id;
        id = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$f.$allocate();
        constraints = id;
        configureBuilder = workerClass;
        lA9 = periodicInterval;
        lA11 = flexInterval;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$f) constraints).$init(configureBuilder, lA9, lA11);
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).createBuilder = id;
        return;
    }

    /** <init>(LL3/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, long arg3, long arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, int arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$a.e;
                    o9 = o1;
                    block = 3; continue;
                case 2:
                    o9 = arg5;
                case 3:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$b.e;
                    o10 = o1;
                    block = 6; continue;
                case 5:
                    o10 = arg6;
                case 6:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = 0;
                    o1 = null;
                    o11 = o1;
                    block = 9; continue;
                case 8:
                    o11 = arg7;
                case 9:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$c.e;
                    o13 = o1;
                    block = 12; continue;
                case 11:
                    o13 = arg9;
                case 12:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$d.e;
                    o14 = o0;
                    block = 15; continue;
                case 14:
                    o14 = arg10;
                case 15:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    l5 = arg3;
                    l7 = arg4;
                    o12 = arg8;
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o2).$init(o3, o4, l5, l7, o9, o10, o11, o12, o13, o14);
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).canScheduleRunner;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** b()Landroidx/work/PeriodicWorkRequest$Builder; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        long l2 = 0L;
        o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).createBuilder;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.androidx.work.PeriodicWorkRequest$Builder.class);
        o1 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).a;
        o1 = ((api.L3.JobId) o1).getTag();
        ((api.androidx.work.WorkRequest$Builder) o0).addTag(o1);
        o1 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).actualConstraints;
        ((api.androidx.work.WorkRequest$Builder) o0).setConstraints(o1);
        o1 = api.androidx.work.BackoffPolicy.LINEAR;
        l2 = 600L;
        o4 = api.java.util.concurrent.TimeUnit.SECONDS;
        ((api.androidx.work.WorkRequest$Builder) o0).setBackoffCriteria(o1, l2, o4);
        o1 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).configureBuilder;
        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
        return o0;
    }

    /** c()Lt7/a; */
    public static Object getCanRun(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).canRun;
        return o0;
    }

    /** d()Lcom/adguard/mobile/multikit/common/management/periodic_job/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "The \'";
                    o1 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$a.a;
                    o2 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob.j;
                case 1:
                    try {
                        o3 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).a;
                        o3 = ((api.L3.JobId) o3).getTag();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = "\' job has been started";
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o2).debug(o3);
                        o3 = api.java.util.concurrent.CountDownLatch.$allocate();
                        i4 = 1;
                        ((api.java.util.concurrent.CountDownLatch) o3).$init(i4);
                        o4 = api.kotlin.jvm.internal.Ref$G.$allocate();
                        ((api.kotlin.jvm.internal.Ref$G) o4).$init();
                        ((api.kotlin.jvm.internal.Ref$G) o4).e = o1;
                        o5 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).jobRunner;
                        o6 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$g.$allocate();
                        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob$g) o6).$init(o4, o3);
                        ((api.kotlin.jvm.functions.Function1) o5).invoke(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o5 = api.java.util.concurrent.TimeUnit.MINUTES;
                        l6 = 9L;
                        i3 = ((api.java.util.concurrent.CountDownLatch) o3).await(l6, o5);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    try {
                        o3 = ((api.kotlin.jvm.internal.Ref$G) o4).e;
                        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult.class);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$d.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).a;
                        o4 = ((api.L3.JobId) o4).getTag();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        o0 = "\' job has been finished with result: ";
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append$2(o3);
                        o0 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.Logger) o2).debug(o0);
                        o1 = o3;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o3 = api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob.j;
                        o4 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).a;
                        o4 = ((api.L3.JobId) o4).getTag();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        o0 = "\' job has been interrupted";
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.Logger) o3).info(o0);
                        o0 = api.com.adguard.mobile.multikit.common.management.periodic_job.JobRunResult$b.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    o1 = o0;
                    block = 11; continue;
                case 10:
                    o3 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).a;
                    o3 = ((api.L3.JobId) o3).getTag();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "The error occurred while running a job with ID \'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = "\'";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).error(o3, o0);
                case 11:
                    return o1;
            }
        }
    }

    /** e()Le7/E; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) self).runBeforeJobRunner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) o0).invoke();
                    o0 = api.e7.Unit.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}
