package lowered.androidx.work.impl;

/** WorkContinuationImpl.java (androidx.work.impl.WorkContinuationImpl) */
public final class WorkContinuationImpl {
    public static String TAG;
    /** Ljava/util/List; */
    public Object mAllIds;
    public boolean mEnqueued;
    /** Landroidx/work/ExistingWorkPolicy; */
    public Object mExistingWorkPolicy;
    /** Ljava/util/List; */
    public Object mIds;
    public String mName;
    /** Landroidx/work/Operation; */
    public Object mOperation;
    /** Ljava/util/List; */
    public Object mParents;
    /** Ljava/util/List; */
    public Object mWork;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object mWorkManagerImpl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "WorkContinuationImpl";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.WorkContinuationImpl.TAG = o0;
        return;
    }

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.work.WorkContinuation) self).$init();
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl = arg1;
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mName = arg2;
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mExistingWorkPolicy = arg3;
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mWork = arg4;
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mParents = arg5;
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = ((api.java.util.List) arg4).size();
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mIds = arg1;
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mAllIds = arg1;
                    if (arg5 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.util.List) arg5).iterator();
                case 2:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.WorkContinuationImpl.class);
                    arg5 = ((api.androidx.work.impl.WorkContinuationImpl) self).mAllIds;
                    arg2 = ((api.androidx.work.impl.WorkContinuationImpl) arg2).mAllIds;
                    ((api.java.util.List) arg5).addAll(arg2);
                    block = 2; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    iA2 = ((api.java.util.List) arg4).size();
                    if (iA1 >= iA2) { block = 11; continue; }
                case 6:
                    arg2 = api.androidx.work.ExistingWorkPolicy.REPLACE;
                    if (arg3 != arg2) { block = 10; continue; }
                case 7:
                    arg2 = ((api.java.util.List) arg4).get(iA1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.work.WorkRequest.class);
                    arg2 = ((api.androidx.work.WorkRequest) arg2).getWorkSpec();
                    l0 = ((api.androidx.work.impl.model.WorkSpec) arg2).getNextScheduleTimeOverride();
                    l2 = 9223372036854775807L;
                    iA2 = Long.compare(l0, l2);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg2 = ((api.java.util.List) arg4).get(iA1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.work.WorkRequest.class);
                    arg2 = ((api.androidx.work.WorkRequest) arg2).getStringId();
                    arg5 = ((api.androidx.work.impl.WorkContinuationImpl) self).mIds;
                    ((api.java.util.List) arg5).add(arg2);
                    arg5 = ((api.androidx.work.impl.WorkContinuationImpl) self).mAllIds;
                    ((api.java.util.List) arg5).add(arg2);
                    iA1 = iA1 + 1;
                    block = 5; continue;
                case 11:
                    return;
            }
        }
    }

    /** <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/util/List;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i5 = 0;
        o3 = api.androidx.work.ExistingWorkPolicy.KEEP;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o1 = arg1;
        o4 = arg2;
        ((api.androidx.work.impl.WorkContinuationImpl) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** hasCycles(Landroidx/work/impl/WorkContinuationImpl;Ljava/util/Set;)Z */
    public static int hasCycles(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getIds();
                    ((api.java.util.Set) arg2).addAll(o0);
                    o0 = api.androidx.work.impl.WorkContinuationImpl.prerequisitesFor(arg1);
                    o1 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.java.util.Set) o0).contains(o2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    return i3;
                case 4:
                    o0 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getParents();
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 10; continue; }
                case 6:
                    o0 = ((api.java.util.List) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.WorkContinuationImpl.class);
                    i1 = api.androidx.work.impl.WorkContinuationImpl.hasCycles(o1, arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    return i3;
                case 10:
                    arg1 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getIds();
                    ((api.java.util.Set) arg2).removeAll(arg1);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** prerequisitesFor(Landroidx/work/impl/WorkContinuationImpl;)Ljava/util/Set; */
    public static Object prerequisitesFor(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    arg1 = ((api.androidx.work.impl.WorkContinuationImpl) arg1).getParents();
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.util.List) arg1).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.WorkContinuationImpl.class);
                    o1 = ((api.androidx.work.impl.WorkContinuationImpl) o1).getIds();
                    ((api.java.util.Set) o0).addAll(o1);
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** combineInternal(Ljava/util/List;)Landroidx/work/WorkContinuation; */
    public static Object combineInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.OneTimeWorkRequest$Builder.$allocate();
                    o1 = api.androidx.work.impl.workers.CombineContinuationsWorker.class;
                    ((api.androidx.work.OneTimeWorkRequest$Builder) o0).$init(o1);
                    o1 = api.androidx.work.ArrayCreatingInputMerger.class;
                    o0 = ((api.androidx.work.OneTimeWorkRequest$Builder) o0).setInputMerger(o1);
                    o0 = ((api.androidx.work.WorkRequest$Builder) o0).build();
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.OneTimeWorkRequest.class);
                    o6 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o6).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.WorkContinuation.class);
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.WorkContinuationImpl.class);
                    ((api.java.util.List) o6).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
                    o2 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
                    o4 = api.androidx.work.ExistingWorkPolicy.KEEP;
                    o5 = api.java.util.Collections.singletonList(o0);
                    i3 = 0;
                    o3 = null;
                    o1 = arg1;
                    ((api.androidx.work.impl.WorkContinuationImpl) o1).$init(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** enqueue()Landroidx/work/Operation; */
    public static Object enqueue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mEnqueued;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.impl.utils.EnqueueRunnable.$allocate();
                    ((api.androidx.work.impl.utils.EnqueueRunnable) o0).$init(self);
                    o1 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkTaskExecutor();
                    ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).executeOnTaskThread(o0);
                    o0 = ((api.androidx.work.impl.utils.EnqueueRunnable) o0).getOperation();
                    ((api.androidx.work.impl.WorkContinuationImpl) self).mOperation = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.WorkContinuationImpl.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Already enqueued work ids (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ", ";
                    o4 = ((api.androidx.work.impl.WorkContinuationImpl) self).mIds;
                    o3 = api.android.text.TextUtils.join(o3, o4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).warning(o1, o2);
                case 3:
                    o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mOperation;
                    return o0;
            }
        }
    }

    /** getAllIds()Ljava/util/List; */
    public static Object getAllIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mAllIds;
        return o0;
    }

    /** getExistingWorkPolicy()Landroidx/work/ExistingWorkPolicy; */
    public static Object getExistingWorkPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mExistingWorkPolicy;
        return o0;
    }

    /** getIds()Ljava/util/List; */
    public static Object getIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mIds;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mName;
        return o0;
    }

    /** getParents()Ljava/util/List; */
    public static Object getParents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mParents;
        return o0;
    }

    /** getWork()Ljava/util/List; */
    public static Object getWork(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWork;
        return o0;
    }

    /** getWorkInfos()La6/a; */
    public static Object getWorkInfos(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
        o1 = ((api.androidx.work.impl.WorkContinuationImpl) self).mAllIds;
        o0 = api.androidx.work.impl.utils.StatusRunnable.forStringIds(o0, o1);
        o1 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
        o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkTaskExecutor();
        ((api.androidx.work.impl.utils.taskexecutor.TaskExecutor) o1).executeOnTaskThread(o0);
        o0 = ((api.androidx.work.impl.utils.StatusRunnable) o0).getFuture();
        return o0;
    }

    /** getWorkInfosLiveData()Landroidx/lifecycle/LiveData; */
    public static Object getWorkInfosLiveData(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
        o1 = ((api.androidx.work.impl.WorkContinuationImpl) self).mAllIds;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getWorkInfosById(o1);
        return o0;
    }

    /** getWorkManagerImpl()Landroidx/work/impl/WorkManagerImpl; */
    public static Object getWorkManagerImpl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
        return o0;
    }

    /** hasCycles()Z */
    public static int hasCycles$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        i0 = api.androidx.work.impl.WorkContinuationImpl.hasCycles(self, o0);
        return i0;
    }

    /** isEnqueued()Z */
    public static int isEnqueued(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.WorkContinuationImpl) self).mEnqueued;
        return i0;
    }

    /** markEnqueued()V */
    public static void markEnqueued(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.work.impl.WorkContinuationImpl) self).mEnqueued = i0;
        return;
    }

    /** then(Ljava/util/List;)Landroidx/work/WorkContinuation; */
    public static Object then(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.androidx.work.impl.WorkContinuationImpl.$allocate();
                    o2 = ((api.androidx.work.impl.WorkContinuationImpl) self).mWorkManagerImpl;
                    o3 = ((api.androidx.work.impl.WorkContinuationImpl) self).mName;
                    o4 = api.androidx.work.ExistingWorkPolicy.KEEP;
                    o6 = api.java.util.Collections.singletonList(self);
                    o1 = o0;
                    o5 = arg1;
                    ((api.androidx.work.impl.WorkContinuationImpl) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
