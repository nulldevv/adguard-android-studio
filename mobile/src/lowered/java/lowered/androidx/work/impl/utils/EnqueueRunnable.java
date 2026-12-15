package lowered.androidx.work.impl.utils;

/** EnqueueRunnable.java (androidx.work.impl.utils.EnqueueRunnable) */
public final class EnqueueRunnable {
    public static String TAG;
    /** Landroidx/work/impl/OperationImpl; */
    public Object mOperation;
    /** Landroidx/work/impl/WorkContinuationImpl; */
    public Object mWorkContinuation;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "EnqueueRunnable";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.utils.EnqueueRunnable.TAG = o0;
        return;
    }

    /** <init>(Landroidx/work/impl/WorkContinuationImpl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.OperationImpl.$allocate();
        ((api.androidx.work.impl.OperationImpl) o0).$init();
        ((api.androidx.work.impl.utils.EnqueueRunnable) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroidx/work/impl/WorkContinuationImpl;Landroidx/work/impl/OperationImpl;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation = arg1;
        ((api.androidx.work.impl.utils.EnqueueRunnable) self).mOperation = arg2;
        return;
    }

    /** enqueueContinuation(Landroidx/work/impl/WorkContinuationImpl;)Z */
    public static int enqueueContinuation(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        o0 = api.androidx.work.impl.WorkContinuationImpl.prerequisitesFor(arg1);
        o1 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getWorkManagerImpl();
        o2 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getWork();
        i3 = 0;
        o3 = null;
        o3 = new api.java.lang.String[i3];
        o0 = ((api.java.util.Set) o0).toArray(o3);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
        o3 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getName();
        o4 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getExistingWorkPolicy();
        i0 = api.androidx.work.impl.utils.EnqueueRunnable.enqueueWorkWithPrerequisites(o1, o2, o0, o3, o4);
        ((api.androidx.work.impl.WorkContinuationImpl) arg1).markEnqueued();
        return i0;
    }

    /** enqueueWorkWithPrerequisites(Landroidx/work/impl/WorkManagerImpl;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;)Z */
    public static int enqueueWorkWithPrerequisites(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = arg4;
                    o2 = arg5;
                    o3 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getConfiguration();
                    o3 = ((api.androidx.work.Configuration) o3).getClock();
                    l3 = ((api.androidx.work.Clock) o3).currentTimeMillis();
                    o5 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getWorkDatabase();
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i8 = java.lang.reflect.Array.getLength(o0);
                    if (i8 <= 0) { block = 3; continue; }
                case 2:
                    i8 = i6;
                    block = 4; continue;
                case 3:
                    i8 = i7;
                case 4:
                    if (i8 == 0) { block = 17; continue; }
                case 5:
                    i9 = java.lang.reflect.Array.getLength(o0);
                    i11 = i6;
                    i10 = i7;
                    i12 = i10;
                    i13 = i12;
                case 6:
                    if (i10 >= i9) { block = 18; continue; }
                case 7:
                    o14 = ((Object[]) o0)[i10];
                    o15 = ((api.androidx.work.impl.WorkDatabase) o5).workSpecDao();
                    o15 = ((api.androidx.work.impl.model.WorkSpecDao) o15).getWorkSpec(o14);
                    if (o15 != null) { block = 9; continue; }
                case 8:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.utils.EnqueueRunnable.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Prerequisite ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o14);
                    o3 = " doesn\'t exist; not enqueuing";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).error(o1, o2);
                    return i7;
                case 9:
                    o14 = ((api.androidx.work.impl.model.WorkSpec) o15).state;
                    o15 = api.androidx.work.WorkInfo$State.SUCCEEDED;
                    if (o14 != o15) { block = 11; continue; }
                case 10:
                    i15 = i6;
                    block = 12; continue;
                case 11:
                    i15 = i7;
                case 12:
                    i11 = i11 & i15;
                    o15 = api.androidx.work.WorkInfo$State.FAILED;
                    if (o14 != o15) { block = 14; continue; }
                case 13:
                    i13 = i6;
                    block = 16; continue;
                case 14:
                    o15 = api.androidx.work.WorkInfo$State.CANCELLED;
                    if (o14 != o15) { block = 16; continue; }
                case 15:
                    i12 = i6;
                case 16:
                    i10 = i10 + 1;
                    block = 6; continue;
                case 17:
                    i11 = i6;
                    i12 = i7;
                    i13 = i12;
                case 18:
                    i9 = api.android.text.TextUtils.isEmpty(arg4);
                    i9 = i9 ^ i6;
                    if (i9 == 0) { block = 57; continue; }
                case 19:
                    if (i8 != 0) { block = 57; continue; }
                case 20:
                    o10 = ((api.androidx.work.impl.WorkDatabase) o5).workSpecDao();
                    o10 = ((api.androidx.work.impl.model.WorkSpecDao) o10).getWorkSpecIdAndStatesForName(o1);
                    i14 = ((api.java.util.List) o10).isEmpty();
                    if (i14 != 0) { block = 57; continue; }
                case 21:
                    o14 = api.androidx.work.ExistingWorkPolicy.APPEND;
                    if (o2 == o14) { block = 23; continue; }
                case 22:
                    o14 = api.androidx.work.ExistingWorkPolicy.APPEND_OR_REPLACE;
                    if (o2 != o14) { block = 24; continue; }
                case 23:
                    o14 = arg1;
                    block = 33; continue;
                case 24:
                    o14 = api.androidx.work.ExistingWorkPolicy.KEEP;
                    if (o2 != o14) { block = 30; continue; }
                case 25:
                    o2 = ((api.java.util.List) o10).iterator();
                case 26:
                    i14 = ((api.java.util.Iterator) o2).hasNext();
                    if (i14 == 0) { block = 30; continue; }
                case 27:
                    o14 = ((api.java.util.Iterator) o2).next();
                    o14 = bridge.Runtime.cast(o14, api.androidx.work.impl.model.WorkSpec$IdAndState.class);
                    o14 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o14).state;
                    o15 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    if (o14 == o15) { block = 29; continue; }
                case 28:
                    o15 = api.androidx.work.WorkInfo$State.RUNNING;
                    if (o14 != o15) { block = 26; continue; }
                case 29:
                    return i7;
                case 30:
                    o14 = arg1;
                    o2 = api.androidx.work.impl.utils.CancelWorkRunnable.forName(o1, o14, i7);
                    ((api.androidx.work.impl.utils.CancelWorkRunnable) o2).run();
                    o2 = ((api.androidx.work.impl.WorkDatabase) o5).workSpecDao();
                    o10 = ((api.java.util.List) o10).iterator();
                case 31:
                    i15 = ((api.java.util.Iterator) o10).hasNext();
                    if (i15 == 0) { block = 58; continue; }
                case 32:
                    o15 = ((api.java.util.Iterator) o10).next();
                    o15 = bridge.Runtime.cast(o15, api.androidx.work.impl.model.WorkSpec$IdAndState.class);
                    o15 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o15).id;
                    ((api.androidx.work.impl.model.WorkSpecDao) o2).delete(o15);
                    block = 31; continue;
                case 33:
                    o8 = ((api.androidx.work.impl.WorkDatabase) o5).dependencyDao();
                    o15 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o15).$init();
                    o10 = ((api.java.util.List) o10).iterator();
                case 34:
                    i16 = ((api.java.util.Iterator) o10).hasNext();
                    if (i16 == 0) { block = 46; continue; }
                case 35:
                    o16 = ((api.java.util.Iterator) o10).next();
                    o6 = o16;
                    o6 = bridge.Runtime.cast(o6, api.androidx.work.impl.model.WorkSpec$IdAndState.class);
                    o7 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).id;
                    i7 = ((api.androidx.work.impl.model.DependencyDao) o8).hasDependents(o7);
                    if (i7 != 0) { block = 44; continue; }
                case 36:
                    o7 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).state;
                    o17 = o8;
                    o8 = api.androidx.work.WorkInfo$State.SUCCEEDED;
                    if (o7 != o8) { block = 38; continue; }
                case 37:
                    i8 = 1;
                    block = 39; continue;
                case 38:
                    i8 = 0;
                    o8 = null;
                case 39:
                    i8 = i8 & i11;
                    o11 = api.androidx.work.WorkInfo$State.FAILED;
                    if (o7 != o11) { block = 41; continue; }
                case 40:
                    i13 = 1;
                    block = 43; continue;
                case 41:
                    o11 = api.androidx.work.WorkInfo$State.CANCELLED;
                    if (o7 != o11) { block = 43; continue; }
                case 42:
                    i12 = 1;
                case 43:
                    o6 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o6).id;
                    ((api.java.util.List) o15).add(o6);
                    i11 = i8;
                    block = 45; continue;
                case 44:
                    o17 = o8;
                case 45:
                    o8 = o17;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    block = 34; continue;
                case 46:
                    o6 = api.androidx.work.ExistingWorkPolicy.APPEND_OR_REPLACE;
                    if (o2 != o6) { block = 53; continue; }
                case 47:
                    if (i12 != 0) { block = 49; continue; }
                case 48:
                    if (i13 == 0) { block = 53; continue; }
                case 49:
                    o2 = ((api.androidx.work.impl.WorkDatabase) o5).workSpecDao();
                    o6 = ((api.androidx.work.impl.model.WorkSpecDao) o2).getWorkSpecIdAndStatesForName(o1);
                    o6 = ((api.java.util.List) o6).iterator();
                case 50:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 52; continue; }
                case 51:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.work.impl.model.WorkSpec$IdAndState.class);
                    o7 = ((api.androidx.work.impl.model.WorkSpec$IdAndState) o7).id;
                    ((api.androidx.work.impl.model.WorkSpecDao) o2).delete(o7);
                    block = 50; continue;
                case 52:
                    o15 = api.java.util.Collections.emptyList();
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                case 53:
                    o0 = ((api.java.util.List) o15).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 <= 0) { block = 55; continue; }
                case 54:
                    i8 = 1;
                    block = 56; continue;
                case 55:
                    i8 = 0;
                    o8 = null;
                case 56:
                    i6 = 0;
                    o6 = null;
                    block = 58; continue;
                case 57:
                    o14 = arg1;
                    block = 56; continue;
                case 58:
                    o2 = ((api.java.util.List) arg2).iterator();
                case 59:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 77; continue; }
                case 60:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.work.WorkRequest.class);
                    o10 = ((api.androidx.work.WorkRequest) o7).getWorkSpec();
                    if (i8 == 0) { block = 67; continue; }
                case 61:
                    if (i11 != 0) { block = 67; continue; }
                case 62:
                    if (i13 == 0) { block = 64; continue; }
                case 63:
                    o15 = api.androidx.work.WorkInfo$State.FAILED;
                    ((api.androidx.work.impl.model.WorkSpec) o10).state = o15;
                    block = 68; continue;
                case 64:
                    if (i12 == 0) { block = 66; continue; }
                case 65:
                    o15 = api.androidx.work.WorkInfo$State.CANCELLED;
                    ((api.androidx.work.impl.model.WorkSpec) o10).state = o15;
                    block = 68; continue;
                case 66:
                    o15 = api.androidx.work.WorkInfo$State.BLOCKED;
                    ((api.androidx.work.impl.model.WorkSpec) o10).state = o15;
                    block = 68; continue;
                case 67:
                    ((api.androidx.work.impl.model.WorkSpec) o10).lastEnqueueTime = l3;
                case 68:
                    o15 = ((api.androidx.work.impl.model.WorkSpec) o10).state;
                    arg2 = o2;
                    o2 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    if (o15 != o2) { block = 70; continue; }
                case 69:
                    i6 = 1;
                case 70:
                    o2 = ((api.androidx.work.impl.WorkDatabase) o5).workSpecDao();
                    o15 = ((api.androidx.work.impl.WorkManagerImpl) arg1).getSchedulers();
                    o10 = api.androidx.work.impl.utils.EnqueueUtilsKt.wrapInConstraintTrackingWorkerIfNeeded(o15, o10);
                    ((api.androidx.work.impl.model.WorkSpecDao) o2).insertWorkSpec(o10);
                    if (i8 == 0) { block = 74; continue; }
                case 71:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i10 = 0;
                    o10 = null;
                case 72:
                    if (i10 >= i2) { block = 74; continue; }
                case 73:
                    o15 = ((Object[]) o0)[i10];
                    o17 = o0;
                    o0 = api.androidx.work.impl.model.Dependency.$allocate();
                    iA2 = i2;
                    o2 = ((api.androidx.work.WorkRequest) o7).getStringId();
                    ((api.androidx.work.impl.model.Dependency) o0).$init(o2, o15);
                    o2 = ((api.androidx.work.impl.WorkDatabase) o5).dependencyDao();
                    ((api.androidx.work.impl.model.DependencyDao) o2).insertDependency(o0);
                    i10 = i10 + 1;
                    i2 = iA2;
                    o0 = o17;
                    block = 72; continue;
                case 74:
                    o17 = o0;
                    o0 = ((api.androidx.work.impl.WorkDatabase) o5).workTagDao();
                    o2 = ((api.androidx.work.WorkRequest) o7).getStringId();
                    o10 = ((api.androidx.work.WorkRequest) o7).getTags();
                    ((api.androidx.work.impl.model.WorkTagDao) o0).insertTags(o2, o10);
                    if (i9 == 0) { block = 76; continue; }
                case 75:
                    o0 = ((api.androidx.work.impl.WorkDatabase) o5).workNameDao();
                    o2 = api.androidx.work.impl.model.WorkName.$allocate();
                    o7 = ((api.androidx.work.WorkRequest) o7).getStringId();
                    ((api.androidx.work.impl.model.WorkName) o2).$init(o1, o7);
                    ((api.androidx.work.impl.model.WorkNameDao) o0).insert(o2);
                case 76:
                    o2 = arg2;
                    o0 = o17;
                    block = 59; continue;
                case 77:
                    return i6;
            }
        }
    }

    /** processContinuation(Landroidx/work/impl/WorkContinuationImpl;)Z */
    public static int processContinuation(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getParents();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.WorkContinuationImpl.class);
                    i3 = ((api.androidx.work.impl.WorkContinuationImpl) o2).isEnqueued();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    i2 = api.androidx.work.impl.utils.EnqueueRunnable.processContinuation(o2);
                    i1 = i1 | i2;
                    block = 2; continue;
                case 5:
                    o3 = api.androidx.work.Logger.get();
                    o4 = api.androidx.work.impl.utils.EnqueueRunnable.TAG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Already enqueued work ids (";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ", ";
                    o2 = ((api.androidx.work.impl.WorkContinuationImpl) o2).getIds();
                    o2 = api.android.text.TextUtils.join(o6, o2);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.androidx.work.Logger) o3).warning(o4, o2);
                    block = 2; continue;
                case 6:
                    iA0 = api.androidx.work.impl.utils.EnqueueRunnable.enqueueContinuation(arg1);
                    iA0 = iA0 | i1;
                    return iA0;
            }
        }
    }

    /** addToDatabase()Z */
    public static int addToDatabase(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
                    o0 = ((api.androidx.work.impl.WorkContinuationImpl) o0).getWorkManagerImpl();
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 1:
                    try {
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getConfiguration();
                        o2 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
                        api.androidx.work.impl.utils.EnqueueUtilsKt.checkContentUriTriggerWorkerLimits(o1, o0, o2);
                        o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
                        i0 = api.androidx.work.impl.utils.EnqueueRunnable.processContinuation(o0);
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    return i0;
                case 3:
                    o0 = caughtError;
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    throw (Throwable) o0;
            }
        }
    }

    /** getOperation()Landroidx/work/Operation; */
    public static Object getOperation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mOperation;
        return o0;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
                        i0 = ((api.androidx.work.impl.WorkContinuationImpl) o0).hasCycles();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        i0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).addToDatabase();
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
                        o0 = ((api.androidx.work.impl.WorkContinuationImpl) o0).getWorkManagerImpl();
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getApplicationContext();
                        o1 = api.androidx.work.impl.background.systemalarm.RescheduleReceiver.class;
                        i2 = 1;
                        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(o0, o1, i2);
                        ((api.androidx.work.impl.utils.EnqueueRunnable) self).scheduleWorkInBackground();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mOperation;
                        o1 = api.androidx.work.Operation.SUCCESS;
                        ((api.androidx.work.impl.OperationImpl) o0).markState(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "WorkContinuation has cycles (";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
                        ((api.java.lang.StringBuilder) o1).append$2(o2);
                        o2 = ")";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.lang.IllegalStateException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o1 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mOperation;
                    o2 = api.androidx.work.Operation$State$FAILURE.$allocate();
                    ((api.androidx.work.Operation$State$FAILURE) o2).$init(o0);
                    ((api.androidx.work.impl.OperationImpl) o1).markState(o2);
                case 7:
                    return;
            }
        }
    }

    /** scheduleWorkInBackground()V */
    public static void scheduleWorkInBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) self).mWorkContinuation;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) o0).getWorkManagerImpl();
        o1 = ((api.androidx.work.impl.WorkManagerImpl) o0).getConfiguration();
        o2 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkDatabase();
        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getSchedulers();
        api.androidx.work.impl.Schedulers.schedule(o1, o2, o0);
        return;
    }
}
