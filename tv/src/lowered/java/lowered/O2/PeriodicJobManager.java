package lowered.O2;

/** PeriodicJobManager.kt (O2.c) */
public final class PeriodicJobManager {
    /** LO2/c$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    public String versionTag;
    /** LO2/b; */
    public Object jobFactory;
    /** Landroidx/work/WorkManager; */
    public Object workManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.O2.PeriodicJobManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O2.PeriodicJobManager$a) o0).$init(o1);
        api.O2.PeriodicJobManager.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.O2.PeriodicJobManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.O2.PeriodicJobManager.e = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;LO2/b;)V */
    public static void initialize(Object self, Object context, Object versionTag, Object jobFactory) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "versionTag";
        api.kotlin.jvm.internal.Intrinsics.f(versionTag, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.Intrinsics.f(jobFactory, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O2.PeriodicJobManager) self).versionTag = versionTag;
        ((api.O2.PeriodicJobManager) self).jobFactory = jobFactory;
        context = api.androidx.work.WorkManager.getInstance(context);
        versionTag = "getInstance(...)";
        api.kotlin.jvm.internal.Intrinsics.e(context, versionTag);
        ((api.O2.PeriodicJobManager) self).workManager = context;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.O2.PeriodicJobManager.e;
        return o0;
    }

    /** b([LO2/a;)V */
    public static void b(Object self, Object ids) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.Intrinsics.f(ids, o0);
                    i0 = java.lang.reflect.Array.getLength(ids);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) ids)[i1];
                    o3 = ((api.O2.PeriodicJobManager) self).versionTag;
                    o4 = ((api.O2.PeriodicJobManager) self).workManager;
                    o2 = ((api.O2.JobId) o2).getTag();
                    o2 = ((api.androidx.work.WorkManager) o4).getWorkInfosByTag(o2);
                    o4 = "getWorkInfosByTag(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                    ((api.O2.PeriodicJobManager) self).e(o3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c([LO2/a;)V */
    public static void c(Object self, Object ids) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.Intrinsics.f(ids, o0);
                    i0 = java.lang.reflect.Array.getLength(ids);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((Object[]) ids)[i1];
                    o3 = ((api.O2.JobId) o2).getTag();
                    o4 = api.O2.PeriodicJobManager.e;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Cancelling job by tag \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o6 = "\'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o4).info(o5);
                case 3:
                    try {
                        o5 = ((api.O2.PeriodicJobManager) self).workManager;
                        o3 = ((api.androidx.work.WorkManager) o5).cancelAllWorkByTag(o3);
                        o3 = ((api.androidx.work.Operation) o3).getResult();
                        ((api.java.util.concurrent.Future) o3).get();
                        o3 = ((api.O2.PeriodicJobManager) self).workManager;
                        o3 = ((api.androidx.work.WorkManager) o3).pruneWork();
                        o3 = ((api.androidx.work.Operation) o3).getResult();
                        ((api.java.util.concurrent.Future) o3).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o3 = caughtError;
                    o2 = ((api.O2.JobId) o2).getTag();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Error while cancelling job by tag ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o4).error(o2, o3);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** d(Ljava/util/UUID;)V */
    public static void d(Object self, Object uuid) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (uuid != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.O2.PeriodicJobManager.e;
                case 3:
                    try {
                        o1 = ((api.O2.PeriodicJobManager) self).workManager;
                        o1 = ((api.androidx.work.WorkManager) o1).cancelWorkById(uuid);
                        o1 = ((api.androidx.work.Operation) o1).getResult();
                        ((api.java.util.concurrent.Future) o1).get();
                        o1 = ((api.O2.PeriodicJobManager) self).workManager;
                        o1 = ((api.androidx.work.WorkManager) o1).pruneWork();
                        o1 = ((api.androidx.work.Operation) o1).getResult();
                        ((api.java.util.concurrent.Future) o1).get();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error while cancelling job by UUID ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(uuid);
                    uuid = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).error(uuid, o1);
                case 6:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;LW4/a;)V */
    public static void e(Object self, Object arg1, Object future) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tag";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "future";
                    api.kotlin.jvm.internal.Intrinsics.f(future, o0);
                    future = ((api.java.util.concurrent.Future) future).get();
                    o0 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(future, o0);
                    future = bridge.Runtime.cast(future, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    future = ((api.java.lang.Iterable) future).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) future).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) future).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.WorkInfo.class);
                    o2 = ((api.androidx.work.WorkInfo) o1).getTags();
                    i2 = ((api.java.util.Set) o2).contains(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.work.WorkInfo) o1).getId();
                case 5:
                    if (o1 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 7:
                    future = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) future).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) future).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.UUID.class);
                    o1 = api.O2.PeriodicJobManager.e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleting old job ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o3 = " since it does not have tag ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).info(o2);
                case 10:
                    try {
                        o2 = ((api.O2.PeriodicJobManager) self).workManager;
                        ((api.androidx.work.WorkManager) o2).cancelWorkById(o0);
                        o0 = ((api.O2.PeriodicJobManager) self).workManager;
                        ((api.androidx.work.WorkManager) o0).pruneWork();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 8; continue;
                case 12:
                    o0 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error while deleting jobs without tag ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).error(o2, o0);
                    block = 8; continue;
                case 13:
                    return;
            }
        }
    }

    /** f(LO2/a;)Z */
    public static int f(Object self, Object id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(id, o0);
                    o0 = api.O2.PeriodicJobManager.e;
                case 1:
                    try {
                        o1 = ((api.O2.PeriodicJobManager) self).workManager;
                        id = ((api.O2.JobId) id).getTag();
                        id = ((api.androidx.work.WorkManager) o1).getWorkInfosByTag(id);
                        id = ((api.java.util.concurrent.Future) id).get();
                        o1 = "get(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(id, o1);
                        id = bridge.Runtime.cast(id, api.java.lang.Iterable.class);
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        id = ((api.java.lang.Iterable) id).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) id).hasNext();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) id).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.WorkInfo.class);
                        o3 = ((api.androidx.work.WorkInfo) o2).getState();
                        o4 = api.O2.PeriodicJobManager$b.a;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        i3 = ((int[]) o4)[i3];
                        switch (i3) {
                            case 1: block = 7; continue;
                            case 2: block = 7; continue;
                            case 3: block = 7; continue;
                            case 4: block = 7; continue;
                            case 5: block = 6; continue;
                            case 6: block = 6; continue;
                        }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        id = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) id).$init();
                        throw (Throwable) id;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        id = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.Collection) o1).add(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        iA1 = ((api.java.util.Collection) o1).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    iA1 = iA1 ^ 1;
                    block = 12; continue;
                case 11:
                    o1 = "Error while checking if job is pending";
                    ((api.F2.Logger) o0).error(o1, id);
                    iA1 = 0;
                    id = null;
                case 12:
                    return iA1;
            }
        }
    }

    /** g([LO2/a;)V */
    public static void g(Object self, Object ids) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.Intrinsics.f(ids, o0);
                    i0 = java.lang.reflect.Array.getLength(ids);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 11; continue; }
                case 2:
                    o2 = ((Object[]) ids)[i1];
                    o3 = ((api.O2.PeriodicJobManager) self).jobFactory;
                    o3 = ((api.O2.PeriodicJobFactory) o3).a(o2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.O2.PeriodicJobManager.e;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Job with id ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " does not exist";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.Logger) o3).error(o2);
                    block = 10; continue;
                case 4:
                    i4 = ((api.O2.PeriodicJobManager) self).f(o2);
                    if (i4 != 0) { block = 10; continue; }
                case 5:
                    i4 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o3).a();
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o3).e();
                    o4 = api.O2.PeriodicJobManager.e;
                    o5 = ((api.O2.JobId) o2).getTag();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Scheduling job for id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o4).info(o5);
                case 7:
                    try {
                        o5 = ((api.O2.PeriodicJobManager) self).workManager;
                        o3 = ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o3).b();
                        o6 = ((api.O2.PeriodicJobManager) self).versionTag;
                        o3 = ((api.androidx.work.WorkRequest$Builder) o3).addTag(o6);
                        o3 = bridge.Runtime.cast(o3, api.androidx.work.PeriodicWorkRequest$Builder.class);
                        o3 = ((api.androidx.work.WorkRequest$Builder) o3).build();
                        ((api.androidx.work.WorkManager) o5).enqueue(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o3 = caughtError;
                    o2 = ((api.O2.JobId) o2).getTag();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Error while enqueuing job for id ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o4).error(o2, o3);
                case 10:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }
}
