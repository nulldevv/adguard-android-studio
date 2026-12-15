package lowered.androidx.work.impl.utils;

/** EnqueueUtils.kt (androidx.work.impl.utils.EnqueueUtilsKt) */
public final class EnqueueUtilsKt {

    /** checkContentUriTriggerWorkerLimits(Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;Landroidx/work/impl/WorkContinuationImpl;)V */
    public static void checkContentUriTriggerWorkerLimits(Object workDatabase, Object configuration, Object continuation) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "workDatabase";
                    api.kotlin.jvm.internal.Intrinsics.f(workDatabase, o0);
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
                    o0 = "continuation";
                    api.kotlin.jvm.internal.Intrinsics.f(continuation, o0);
                    continuation = new api.androidx.work.impl.WorkContinuationImpl[] {(api.androidx.work.impl.WorkContinuationImpl) continuation};
                    continuation = api.n6.q.s(continuation);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.Collection) continuation).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = api.n6.q.L(continuation);
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.WorkContinuationImpl.class);
                    o3 = ((api.androidx.work.impl.WorkContinuationImpl) o2).getWork();
                    o4 = "current.work";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    i4 = (o3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i4 = i0;
                    block = 10; continue;
                case 5:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                    i4 = i0;
                case 6:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.work.WorkRequest.class);
                    o5 = ((api.androidx.work.WorkRequest) o5).getWorkSpec();
                    o5 = ((api.androidx.work.impl.model.WorkSpec) o5).constraints;
                    i5 = ((api.androidx.work.Constraints) o5).hasContentUriTriggers();
                    if (i5 == 0) { block = 6; continue; }
                case 8:
                    i4 = i4 + 1;
                    if (i4 >= 0) { block = 6; continue; }
                case 9:
                    api.n6.q.v();
                    block = 6; continue;
                case 10:
                    i1 = i1 + i4;
                    o2 = ((api.androidx.work.impl.WorkContinuationImpl) o2).getParents();
                    if (o2 == null) { block = 1; continue; }
                case 11:
                    ((api.java.util.List) continuation).addAll(o2);
                    block = 1; continue;
                case 12:
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    workDatabase = ((api.androidx.work.impl.WorkDatabase) workDatabase).workSpecDao();
                    iA0 = ((api.androidx.work.impl.model.WorkSpecDao) workDatabase).countNonFinishedContentUriTriggerWorkers();
                    iA1 = ((api.androidx.work.Configuration) configuration).getContentUriTriggerWorkersLimit();
                    iA2 = iA0 + i1;
                    if (iA2 > iA1) { block = 16; continue; }
                case 15:
                    return;
                case 16:
                    continuation = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    configuration = ";\nalready enqueued count: ";
                    ((api.java.lang.StringBuilder) o0).append(configuration);
                    ((api.java.lang.StringBuilder) o0).append(iA0);
                    workDatabase = ";\ncurrent enqueue operation count: ";
                    ((api.java.lang.StringBuilder) o0).append(workDatabase);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    workDatabase = ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.";
                    ((api.java.lang.StringBuilder) o0).append(workDatabase);
                    workDatabase = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) continuation).$init(workDatabase);
                    throw (Throwable) continuation;
            }
        }
    }

    /** tryDelegateConstrainedWorkSpec(Landroidx/work/impl/model/WorkSpec;)Landroidx/work/impl/model/WorkSpec; */
    public static Object tryDelegateConstrainedWorkSpec(Object workSpec) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o13 = null, o14 = null, o15 = null, o24 = null, o25 = null, o26 = null, o27 = null, o30 = null, o31 = null, o33 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i13 = 0, i14 = 0, i15 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0;
        long l7 = 0L, l9 = 0L, l11 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l28 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = workSpec;
                    o1 = "workSpec";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.androidx.work.impl.model.WorkSpec) o0).constraints;
                    o2 = ((api.androidx.work.impl.model.WorkSpec) o0).workerClassName;
                    o3 = api.androidx.work.impl.workers.ConstraintTrackingWorker.class;
                    o4 = ((api.java.lang.Class) o3).getName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i4 != 0) { block = 4; continue; }
                case 1:
                    i4 = ((api.androidx.work.Constraints) o1).requiresBatteryNotLow();
                    if (i4 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.work.Constraints) o1).requiresStorageNotLow();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.androidx.work.Data$Builder.$allocate();
                    ((api.androidx.work.Data$Builder) o1).$init();
                    o4 = ((api.androidx.work.impl.model.WorkSpec) o0).input;
                    o1 = ((api.androidx.work.Data$Builder) o1).putAll$2(o4);
                    o4 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";
                    o1 = ((api.androidx.work.Data$Builder) o1).putString(o4, o2);
                    o1 = ((api.androidx.work.Data$Builder) o1).build();
                    o5 = o1;
                    o2 = "Builder().putAll(workSpe\u2026ame)\n            .build()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = ((api.java.lang.Class) o3).getName();
                    o3 = o1;
                    o2 = "name";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i32 = 0x7fffeb;
                    i33 = 0;
                    o33 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    l7 = 0L;
                    l9 = 0L;
                    l11 = 0L;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    l16 = 0L;
                    l18 = 0L;
                    l20 = 0L;
                    l22 = 0L;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    l28 = 0L;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    o0 = workSpec;
                    o0 = api.androidx.work.impl.model.WorkSpec.copy$default(o0, o1, o2, o3, o4, o5, o6, l7, l9, l11, o13, i14, o15, l16, l18, l20, l22, i24, o25, i26, i27, l28, i30, i31, i32, o33);
                case 4:
                    return o0;
            }
        }
    }

    /** usesScheduler(Ljava/util/List;Ljava/lang/String;)Z */
    public static int usesScheduler(Object schedulers, Object className) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        className = api.java.lang.Class.forName(className);
                        i1 = (schedulers instanceof api.java.util.Collection ? 1 : 0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Collection) schedulers).isEmpty();
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        block = 9; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        schedulers = ((api.java.lang.Iterable) schedulers).iterator();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.java.util.Iterator) schedulers).hasNext();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.util.Iterator) schedulers).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.Scheduler.class);
                        o1 = ((api.java.lang.Object) o1).$getClass();
                        i1 = ((api.java.lang.Class) className).isAssignableFrom(o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    if (i1 == 0) { block = 5; continue; }
                case 8:
                    i0 = 1;
                case 9:
                    return i0;
            }
        }
    }

    /** wrapInConstraintTrackingWorkerIfNeeded(Ljava/util/List;Landroidx/work/impl/model/WorkSpec;)Landroidx/work/impl/model/WorkSpec; */
    public static Object wrapInConstraintTrackingWorkerIfNeeded(Object schedulers, Object workSpec) throws Throwable {
        Object o0 = null;
        o0 = "schedulers";
        api.kotlin.jvm.internal.Intrinsics.f(schedulers, o0);
        schedulers = "workSpec";
        api.kotlin.jvm.internal.Intrinsics.f(workSpec, schedulers);
        return workSpec;
    }
}
