package lowered.androidx.work.impl;

/** WorkManagerImplExt.kt (androidx.work.impl.WorkManagerImplExtKt) */
public final class WorkManagerImplExtKt {

    /** access$createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List; */
    public static Object access$createSchedulers(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.createSchedulers(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List; */
    public static Object createSchedulers(Object context, Object arg2, Object workTaskExecutor, Object workDatabase, Object trackers, Object processor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA0 = 0, iA1 = 0;
        workDatabase = api.androidx.work.impl.Schedulers.createBestAvailableBackgroundScheduler(context, workDatabase, arg2);
        o0 = "createBestAvailableBackg\u2026kDatabase, configuration)";
        api.kotlin.jvm.internal.Intrinsics.e(workDatabase, o0);
        o0 = api.androidx.work.impl.background.greedy.GreedyScheduler.$allocate();
        o6 = api.androidx.work.impl.WorkLauncherImpl.$allocate();
        ((api.androidx.work.impl.WorkLauncherImpl) o6).$init(processor, workTaskExecutor);
        o1 = o0;
        o2 = context;
        o3 = arg2;
        o4 = trackers;
        o5 = processor;
        o7 = workTaskExecutor;
        ((api.androidx.work.impl.background.greedy.GreedyScheduler) o1).$init(o2, o3, o4, o5, o6, o7);
        iA0 = 2;
        context = new api.androidx.work.impl.Scheduler[iA0];
        iA1 = 0;
        arg2 = null;
        ((Object[]) context)[iA1] = workDatabase;
        iA1 = 1;
        ((Object[]) context)[iA1] = o0;
        context = api.n6.q.p(context);
        return context;
    }

    /** createTestWorkManager(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object TestWorkManagerImpl(Object context, Object configuration, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i3 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        o0 = "workTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.androidx.work.impl.WorkDatabase.Companion;
        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) arg3).getSerialTaskExecutor();
        o2 = "workTaskExecutor.serialTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = ((api.androidx.work.Configuration) configuration).getClock();
        i3 = 1;
        o7 = ((api.androidx.work.impl.WorkDatabase$Companion) o0).create(context, o1, o2, i3);
        i11 = 112;
        i12 = 0;
        o12 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o4 = context;
        o5 = configuration;
        o6 = arg3;
        context = api.androidx.work.impl.WorkManagerImplExtKt.createWorkManager$default(o4, o5, o6, o7, o8, o9, o10, i11, o12);
        return context;
    }

    /** createWorkManager(Landroid/content/Context;Landroidx/work/Configuration;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object createWorkManager(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i8 = 124;
        i9 = 0;
        o9 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = arg1;
        o2 = arg2;
        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.createWorkManager$default(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return arg1;
    }

    /** createWorkManager(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object createWorkManager$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "workTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i8 = 120;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.createWorkManager$default(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return arg1;
    }

    /** createWorkManager(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object createWorkManager$3(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "workTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "workDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        i8 = 112;
        i9 = 0;
        o9 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.createWorkManager$default(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return arg1;
    }

    /** createWorkManager(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object createWorkManager$4(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "workTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "workDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "trackers";
        api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
        i8 = 96;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.createWorkManager$default(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return arg1;
    }

    /** createWorkManager(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object createWorkManager$5(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "workTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "workDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "trackers";
        api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
        o0 = "processor";
        api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
        i8 = 64;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        arg1 = api.androidx.work.impl.WorkManagerImplExtKt.createWorkManager$default(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return arg1;
    }

    /** createWorkManager(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;LB6/r;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object WorkManagerImpl(Object context, Object configuration, Object workTaskExecutor, Object workDatabase, Object trackers, Object processor, Object schedulersCreator) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        o0 = "workTaskExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(workTaskExecutor, o0);
        o0 = "workDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(workDatabase, o0);
        o0 = "trackers";
        api.kotlin.jvm.internal.Intrinsics.f(trackers, o0);
        o0 = "processor";
        api.kotlin.jvm.internal.Intrinsics.f(processor, o0);
        o0 = "schedulersCreator";
        api.kotlin.jvm.internal.Intrinsics.f(schedulersCreator, o0);
        o0 = schedulersCreator;
        o1 = context;
        o2 = configuration;
        o3 = workTaskExecutor;
        o4 = workDatabase;
        o5 = trackers;
        o6 = processor;
        schedulersCreator = ((api.B6.Functions$r) o0).invoke(o1, o2, o3, o4, o5, o6);
        o5 = schedulersCreator;
        o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
        schedulersCreator = api.androidx.work.impl.WorkManagerImpl.$allocate();
        o1 = ((api.android.content.Context) context).getApplicationContext();
        o0 = schedulersCreator;
        o7 = trackers;
        ((api.androidx.work.impl.WorkManagerImpl) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return schedulersCreator;
    }

    /** createWorkManager$default(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;LB6/r;ILjava/lang/Object;)Landroidx/work/impl/WorkManagerImpl; */
    public static Object createWorkManager$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, oA7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor.$allocate();
                    o1 = ((api.androidx.work.Configuration) arg2).getTaskExecutor();
                    ((api.androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor) o0).$init(o1);
                    block = 3; continue;
                case 2:
                    o0 = arg3;
                case 3:
                    i1 = arg8 & 8;
                    o2 = "context.applicationContext";
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.work.impl.WorkDatabase.Companion;
                    o3 = ((api.android.content.Context) arg1).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    o4 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o0).getSerialTaskExecutor();
                    o5 = "workTaskExecutor.serialTaskExecutor";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o5 = ((api.androidx.work.Configuration) arg2).getClock();
                    o6 = ((api.android.content.Context) arg1).getResources();
                    i7 = api.androidx.work.R$bool.workmanager_test_configuration;
                    i6 = ((api.android.content.res.Resources) o6).getBoolean(i7);
                    o1 = ((api.androidx.work.impl.WorkDatabase$Companion) o1).create(o3, o4, o5, i6);
                    block = 6; continue;
                case 5:
                    o1 = arg4;
                case 6:
                    i3 = arg8 & 16;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o11 = api.androidx.work.impl.constraints.trackers.Trackers.$allocate();
                    o3 = ((api.android.content.Context) arg1).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    i9 = 60;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = o11;
                    o4 = o0;
                    ((api.androidx.work.impl.constraints.trackers.Trackers) o2).$init(o3, o4, o5, o6, o7, o8, i9, o10);
                    block = 9; continue;
                case 8:
                    o11 = arg5;
                case 9:
                    i2 = arg8 & 32;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = api.androidx.work.impl.Processor.$allocate();
                    o3 = ((api.android.content.Context) arg1).getApplicationContext();
                    o4 = arg2;
                    ((api.androidx.work.impl.Processor) o2).$init(o3, arg2, o0, o1);
                    block = 12; continue;
                case 11:
                    o4 = arg2;
                    o2 = arg6;
                case 12:
                    i3 = arg8 & 64;
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = api.androidx.work.impl.WorkManagerImplExtKt$WorkManagerImpl$1.INSTANCE;
                    block = 15; continue;
                case 14:
                    o3 = arg7;
                case 15:
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = o0;
                    arg6 = o1;
                    arg7 = o11;
                    oA7 = o2;
                    arg9 = o3;
                    o0 = api.androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl(arg3, arg4, arg5, arg6, arg7, oA7, arg9);
                    return o0;
            }
        }
    }

    /** schedulers([Landroidx/work/impl/Scheduler;)LB6/r; */
    public static Object schedulers(Object schedulers) throws Throwable {
        Object o0 = null;
        o0 = "schedulers";
        api.kotlin.jvm.internal.Intrinsics.f(schedulers, o0);
        o0 = api.androidx.work.impl.WorkManagerImplExtKt$schedulers$1.$allocate();
        ((api.androidx.work.impl.WorkManagerImplExtKt$schedulers$1) o0).$init(schedulers);
        return o0;
    }
}
