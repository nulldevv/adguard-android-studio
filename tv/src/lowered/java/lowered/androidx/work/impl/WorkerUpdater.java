package lowered.androidx.work.impl;

/** WorkerUpdater.kt (androidx.work.impl.WorkerUpdater) */
public final class WorkerUpdater {

    /** a(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/impl/OperationImpl;LB6/a;Landroidx/work/WorkRequest;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.androidx.work.impl.WorkerUpdater.enqueueUniquelyNamedPeriodic$lambda$4(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Landroidx/work/impl/utils/futures/SettableFuture;Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkRequest;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$3(arg1, arg2, arg3);
        return;
    }

    /** c(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/model/WorkSpec;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        api.androidx.work.impl.WorkerUpdater.updateWorkImpl$lambda$2(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** enqueueUniquelyNamedPeriodic(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/WorkRequest;)Landroidx/work/Operation; */
    public static Object enqueueUniquelyNamedPeriodic(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "workRequest";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.androidx.work.impl.OperationImpl.$allocate();
        ((api.androidx.work.impl.OperationImpl) o0).$init();
        o5 = api.androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1.$allocate();
        ((api.androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1) o5).$init(arg3, arg1, arg2, o0);
        o1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkTaskExecutor();
        o7 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getSerialTaskExecutor();
        o8 = api.androidx.work.impl.i.$allocate();
        o1 = o8;
        o2 = arg1;
        o3 = arg2;
        o4 = o0;
        o6 = arg3;
        ((api.androidx.work.impl.i) o1).$init(o2, o3, o4, o5, o6);
        ((api.java.util.concurrent.Executor) o7).execute(o8);
        return o0;
    }

    /** enqueueUniquelyNamedPeriodic$lambda$4(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/impl/OperationImpl;LB6/a;Landroidx/work/WorkRequest;)V */
    public static void enqueueUniquelyNamedPeriodic$lambda$4(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o20 = null, o21 = null, o22 = null, o31 = null, o32 = null, o33 = null, o34 = null, o37 = null, o38 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null;
        int i0 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i20 = 0, i21 = 0, i22 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0;
        long l14 = 0L, l16 = 0L, l18 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l35 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg3;
                    o2 = "$this_enqueueUniquelyNamedPeriodic";
                    o3 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o2 = "$name";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o2 = "$operation";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = "$enqueueNew";
                    o4 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o2);
                    o2 = "$workRequest";
                    o5 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o2);
                    o2 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkDatabase();
                    o2 = ((api.androidx.work.impl.WorkDatabase) o2).workSpecDao();
                    o6 = ((api.androidx.work.impl.model.WorkSpecDao) o2).getWorkSpecIdAndStatesForName(o0);
                    i7 = ((api.java.util.List) o6).size();
                    i8 = 1;
                    if (i7 <= i8) { block = 2; continue; }
                case 1:
                    o0 = "Can\'t apply UPDATE policy to the chains of work.";
                    api.androidx.work.impl.WorkerUpdater.failWorkTypeChanged(o1, o0);
                    return;
                case 2:
                    o6 = api.n6.q.o0(o6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.work.impl.model.WorkSpec$IdAndState.class);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    ((api.B6.Functions$a) arg4).invoke();
                    return;
                case 4:
                    o7 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).id;
                    o7 = ((api.androidx.work.impl.model.WorkSpecDao) o2).getWorkSpec(o7);
                    if (o7 != null) { block = 6; continue; }
                case 5:
                    o2 = api.androidx.work.Operation$State$FAILURE.$allocate();
                    o3 = api.java.lang.IllegalStateException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "WorkSpec with ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).id;
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ", that matches a name \"";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "\", wasn\'t found";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.IllegalStateException) o3).$init(o0);
                    ((api.androidx.work.Operation$State$FAILURE) o2).$init(o3);
                    ((api.androidx.work.impl.OperationImpl) o1).markState(o2);
                    return;
                case 6:
                    i0 = ((api.androidx.work.impl.model.WorkSpec) o7).isPeriodic();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "Can\'t update OneTimeWorker to Periodic Worker. Update operation must preserve worker\'s type.";
                    api.androidx.work.impl.WorkerUpdater.failWorkTypeChanged(o1, o0);
                    return;
                case 8:
                    o0 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).state;
                    o7 = api.androidx.work.WorkInfo$State.CANCELLED;
                    if (o0 != o7) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).id;
                    ((api.androidx.work.impl.model.WorkSpecDao) o2).delete(o0);
                    ((api.B6.Functions$a) arg4).invoke();
                    return;
                case 10:
                    o7 = ((api.androidx.work.WorkRequest) arg5).getWorkSpec();
                    o8 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).id;
                    i39 = 0x7ffffe;
                    i40 = 0;
                    o40 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    l14 = 0L;
                    l16 = 0L;
                    l18 = 0L;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    l23 = 0L;
                    l25 = 0L;
                    l27 = 0L;
                    l29 = 0L;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    i34 = 0;
                    o34 = null;
                    l35 = 0L;
                    i37 = 0;
                    o37 = null;
                    i38 = 0;
                    o38 = null;
                    o45 = api.androidx.work.impl.model.WorkSpec.copy$default(o7, o8, o9, o10, o11, o12, o13, l14, l16, l18, o20, i21, o22, l23, l25, l27, l29, i31, o32, i33, i34, l35, i37, i38, i39, o40);
                case 11:
                    try {
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getProcessor();
                        o2 = "processor";
                        api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                        o2 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkDatabase();
                        o4 = "workDatabase";
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                        o4 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getConfiguration();
                        o6 = "configuration";
                        api.kotlin.jvm.internal.Intrinsics.e(o4, o6);
                        o3 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getSchedulers();
                        o6 = "schedulers";
                        api.kotlin.jvm.internal.Intrinsics.e(o3, o6);
                        o46 = ((api.androidx.work.WorkRequest) arg5).getTags();
                        o41 = o0;
                        o42 = o2;
                        o43 = o4;
                        o44 = o3;
                        api.androidx.work.impl.WorkerUpdater.updateWorkImpl(o41, o42, o43, o44, o45, o46);
                        o0 = api.androidx.work.Operation.SUCCESS;
                        ((api.androidx.work.impl.OperationImpl) o1).markState(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = caughtError;
                    o2 = api.androidx.work.Operation$State$FAILURE.$allocate();
                    ((api.androidx.work.Operation$State$FAILURE) o2).$init(o0);
                    ((api.androidx.work.impl.OperationImpl) o1).markState(o2);
                case 14:
                    return;
            }
        }
    }

    /** failWorkTypeChanged(Landroidx/work/impl/OperationImpl;Ljava/lang/String;)V */
    public static void failWorkTypeChanged(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.work.Operation$State$FAILURE.$allocate();
        o1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o1).$init(arg2);
        ((api.androidx.work.Operation$State$FAILURE) o0).$init(o1);
        ((api.androidx.work.impl.OperationImpl) arg1).markState(o0);
        return;
    }

    /** updateWorkImpl(Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkRequest;)LW4/a; */
    public static Object updateWorkImpl(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "workRequest";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.androidx.work.impl.utils.futures.SettableFuture.create();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkTaskExecutor();
        o1 = ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).getSerialTaskExecutor();
        o2 = api.androidx.work.impl.h.$allocate();
        ((api.androidx.work.impl.h) o2).$init(o0, arg1, arg2);
        ((api.java.util.concurrent.Executor) o1).execute(o2);
        arg1 = "future";
        api.kotlin.jvm.internal.Intrinsics.e(o0, arg1);
        return o0;
    }

    /** updateWorkImpl(Landroidx/work/impl/Processor;Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;Ljava/util/List;Landroidx/work/impl/model/WorkSpec;Ljava/util/Set;)Landroidx/work/WorkManager$UpdateResult; */
    public static Object updateWorkImpl2(Object processor, Object workDatabase, Object configuration, Object schedulers, Object newWorkSpec, Object tags) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o5 = ((api.androidx.work.impl.model.WorkSpec) newWorkSpec).id;
                    o0 = ((api.androidx.work.impl.WorkDatabase) workDatabase).workSpecDao();
                    o2 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getWorkSpec(o5);
                    if (o2 == null) { block = 15; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) o2).state;
                    i0 = ((api.androidx.work.WorkInfo$State) o0).isFinished();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    processor = api.androidx.work.WorkManager$UpdateResult.NOT_APPLIED;
                    return processor;
                case 3:
                    i0 = ((api.androidx.work.impl.model.WorkSpec) o2).isPeriodic();
                    i1 = ((api.androidx.work.impl.model.WorkSpec) newWorkSpec).isPeriodic();
                    i0 = i0 ^ i1;
                    if (i0 != 0) { block = 14; continue; }
                case 4:
                    iA0 = ((api.androidx.work.impl.Processor) processor).isEnqueued(o5);
                    if (iA0 != 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.java.lang.Iterable) schedulers).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.Scheduler.class);
                    ((api.androidx.work.impl.Scheduler) o1).cancel(o5);
                    block = 6; continue;
                case 8:
                    o8 = api.androidx.work.impl.g.$allocate();
                    o0 = o8;
                    o1 = workDatabase;
                    o3 = newWorkSpec;
                    o4 = schedulers;
                    o6 = tags;
                    i7 = iA0;
                    ((api.androidx.work.impl.g) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    ((api.androidx.room.RoomDatabase) workDatabase).runInTransaction2(o8);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    api.androidx.work.impl.Schedulers.schedule(configuration, workDatabase, schedulers);
                case 10:
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    processor = api.androidx.work.WorkManager$UpdateResult.APPLIED_FOR_NEXT_RUN;
                    block = 13; continue;
                case 12:
                    processor = api.androidx.work.WorkManager$UpdateResult.APPLIED_IMMEDIATELY;
                case 13:
                    return processor;
                case 14:
                    processor = api.androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1.INSTANCE;
                    workDatabase = api.java.lang.UnsupportedOperationException.$allocate();
                    configuration = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) configuration).$init();
                    schedulers = "Can\'t update ";
                    ((api.java.lang.StringBuilder) configuration).append(schedulers);
                    schedulers = ((api.kotlin.jvm.functions.Function1) processor).invoke(o2);
                    schedulers = bridge.Runtime.cast(schedulers, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) configuration).append(schedulers);
                    schedulers = " Worker to ";
                    ((api.java.lang.StringBuilder) configuration).append(schedulers);
                    processor = ((api.kotlin.jvm.functions.Function1) processor).invoke(newWorkSpec);
                    processor = bridge.Runtime.cast(processor, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) configuration).append(processor);
                    processor = " Worker. Update operation must preserve worker\'s type.";
                    ((api.java.lang.StringBuilder) configuration).append(processor);
                    processor = ((api.java.lang.StringBuilder) configuration).$toString();
                    ((api.java.lang.UnsupportedOperationException) workDatabase).$init(processor);
                    throw (Throwable) workDatabase;
                case 15:
                    processor = api.java.lang.IllegalArgumentException.$allocate();
                    workDatabase = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) workDatabase).$init();
                    configuration = "Worker with ";
                    ((api.java.lang.StringBuilder) workDatabase).append(configuration);
                    ((api.java.lang.StringBuilder) workDatabase).append(o5);
                    configuration = " doesn\'t exist";
                    ((api.java.lang.StringBuilder) workDatabase).append(configuration);
                    workDatabase = ((api.java.lang.StringBuilder) workDatabase).$toString();
                    ((api.java.lang.IllegalArgumentException) processor).$init(workDatabase);
                    throw (Throwable) processor;
            }
        }
    }

    /** updateWorkImpl$lambda$2(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/model/WorkSpec;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V */
    public static void updateWorkImpl$lambda$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o17 = null, o19 = null, o28 = null, o29 = null, o35 = null, o37 = null, o38 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i17 = 0, i18 = 0, i19 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0;
        long l0 = 0L, l7 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l16 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l32 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg4;
                    o2 = arg5;
                    o3 = arg6;
                    o4 = arg3;
                    o5 = "$workDatabase";
                    o15 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o5);
                    o5 = "$oldWorkSpec";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o5 = "$newWorkSpec";
                    o13 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o5);
                    o5 = "$schedulers";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o5 = "$workSpecId";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o5);
                    o5 = "$tags";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o5);
                    o14 = ((api.androidx.work.impl.WorkDatabase) arg1).workSpecDao();
                    o11 = ((api.androidx.work.impl.WorkDatabase) arg1).workTagDao();
                    o6 = ((api.androidx.work.impl.model.WorkSpec) o0).state;
                    i5 = ((api.androidx.work.impl.model.WorkSpec) o0).runAttemptCount;
                    i18 = i5;
                    l7 = ((api.androidx.work.impl.model.WorkSpec) o0).lastEnqueueTime;
                    l22 = l7;
                    i5 = ((api.androidx.work.impl.model.WorkSpec) arg2).getGeneration();
                    i12 = 1;
                    i31 = i5 + 1;
                    i30 = ((api.androidx.work.impl.model.WorkSpec) arg2).getPeriodCount();
                    l32 = ((api.androidx.work.impl.model.WorkSpec) arg2).getNextScheduleTimeOverride();
                    i34 = ((api.androidx.work.impl.model.WorkSpec) arg2).getNextScheduleTimeOverrideGeneration();
                    i36 = 0x43dbfd;
                    i37 = 0;
                    o37 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    l16 = 0L;
                    o0 = o11;
                    l11 = l16;
                    o38 = o14;
                    l13 = l16;
                    l15 = l16;
                    i17 = 0;
                    o17 = null;
                    i19 = 0;
                    o19 = null;
                    l20 = 0L;
                    l24 = 0L;
                    l26 = 0L;
                    i28 = 0;
                    o28 = null;
                    i29 = 0;
                    o29 = null;
                    i35 = 0;
                    o35 = null;
                    o4 = api.androidx.work.impl.model.WorkSpec.copy$default(o4, o5, o6, o7, o8, o9, o10, l11, l13, l15, o17, i18, o19, l20, l22, l24, l26, i28, o29, i30, i31, l32, i34, i35, i36, o37);
                    i5 = ((api.androidx.work.impl.model.WorkSpec) arg3).getNextScheduleTimeOverrideGeneration();
                    i6 = 1;
                    if (i5 != i6) { block = 2; continue; }
                case 1:
                    l7 = ((api.androidx.work.impl.model.WorkSpec) arg3).getNextScheduleTimeOverride();
                    ((api.androidx.work.impl.model.WorkSpec) o4).setNextScheduleTimeOverride(l7);
                    i5 = ((api.androidx.work.impl.model.WorkSpec) o4).getNextScheduleTimeOverrideGeneration();
                    i5 = i5 + i6;
                    ((api.androidx.work.impl.model.WorkSpec) o4).setNextScheduleTimeOverrideGeneration(i5);
                case 2:
                    o1 = api.androidx.work.impl.utils.EnqueueUtilsKt.wrapInConstraintTrackingWorkerIfNeeded(o1, o4);
                    o4 = o38;
                    ((api.androidx.work.impl.model.WorkSpecDao) o4).updateWorkSpec(o1);
                    ((api.androidx.work.impl.model.WorkTagDao) o0).deleteByWorkSpecId(o2);
                    ((api.androidx.work.impl.model.WorkTagDao) o0).insertTags(o2, o3);
                    if (arg7 != 0) { block = 4; continue; }
                case 3:
                    l0 = -1L;
                    ((api.androidx.work.impl.model.WorkSpecDao) o4).markWorkSpecScheduled(o2, l0);
                    o0 = ((api.androidx.work.impl.WorkDatabase) arg1).workProgressDao();
                    ((api.androidx.work.impl.model.WorkProgressDao) o0).delete(o2);
                case 4:
                    return;
            }
        }
    }

    /** updateWorkImpl$lambda$3(Landroidx/work/impl/utils/futures/SettableFuture;Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkRequest;)V */
    public static void updateWorkImpl$lambda$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this_updateWorkImpl";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "$workRequest";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = ((api.androidx.work.impl.utils.futures.AbstractFuture) arg1).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o1 = ((api.androidx.work.impl.WorkManagerImpl) arg2).getProcessor();
                        o0 = "processor";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                        o2 = ((api.androidx.work.impl.WorkManagerImpl) arg2).getWorkDatabase();
                        o0 = "workDatabase";
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                        o3 = ((api.androidx.work.impl.WorkManagerImpl) arg2).getConfiguration();
                        o0 = "configuration";
                        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
                        o4 = ((api.androidx.work.impl.WorkManagerImpl) arg2).getSchedulers();
                        arg2 = "schedulers";
                        api.kotlin.jvm.internal.Intrinsics.e(o4, arg2);
                        o5 = ((api.androidx.work.WorkRequest) arg3).getWorkSpec();
                        o6 = ((api.androidx.work.WorkRequest) arg3).getTags();
                        arg2 = api.androidx.work.impl.WorkerUpdater.updateWorkImpl(o1, o2, o3, o4, o5, o6);
                        ((api.androidx.work.impl.utils.futures.SettableFuture) arg1).set(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = caughtError;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) arg1).setException(arg2);
                case 5:
                    return;
            }
        }
    }
}
