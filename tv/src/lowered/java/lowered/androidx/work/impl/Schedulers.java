package lowered.androidx.work.impl;

/** Schedulers.java (androidx.work.impl.Schedulers) */
public final class Schedulers {
    public static final String GCM_SCHEDULER = "androidx.work.impl.background.gcm.GcmScheduler";
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "Schedulers";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.Schedulers.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/concurrent/Executor;Ljava/util/List;Landroidx/work/Configuration;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        api.androidx.work.impl.Schedulers.lambda$registerRescheduling$1(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** b(Ljava/util/List;Landroidx/work/impl/model/WorkGenerationalId;Landroidx/work/Configuration;Landroidx/work/impl/WorkDatabase;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.androidx.work.impl.Schedulers.lambda$registerRescheduling$0(arg1, arg2, arg3, arg4);
        return;
    }

    /** createBestAvailableBackgroundScheduler(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;)Landroidx/work/impl/Scheduler; */
    public static Object createBestAvailableBackgroundScheduler(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.$allocate();
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) o0).$init(arg1, arg2, arg3);
        arg2 = api.androidx.work.impl.background.systemjob.SystemJobService.class;
        iA2 = 1;
        api.androidx.work.impl.utils.PackageManagerHelper.setComponentEnabled(arg1, arg2, iA2);
        arg1 = api.androidx.work.Logger.get();
        arg2 = api.androidx.work.impl.Schedulers.TAG;
        arg3 = "Created SystemJobScheduler and enabled SystemJobService";
        ((api.androidx.work.Logger) arg1).debug(arg2, arg3);
        return o0;
    }

    /** lambda$registerRescheduling$0(Ljava/util/List;Landroidx/work/impl/model/WorkGenerationalId;Landroidx/work/Configuration;Landroidx/work/impl/WorkDatabase;)V */
    public static void lambda$registerRescheduling$0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.Scheduler.class);
                    o2 = ((api.androidx.work.impl.model.WorkGenerationalId) arg2).getWorkSpecId();
                    ((api.androidx.work.impl.Scheduler) o1).cancel(o2);
                    block = 1; continue;
                case 3:
                    api.androidx.work.impl.Schedulers.schedule(arg3, arg4, arg1);
                    return;
            }
        }
    }

    /** lambda$registerRescheduling$1(Ljava/util/concurrent/Executor;Ljava/util/List;Landroidx/work/Configuration;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/model/WorkGenerationalId;Z)V */
    public static void lambda$registerRescheduling$1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object oA5 = null;
        oA5 = api.androidx.work.impl.e.$allocate();
        ((api.androidx.work.impl.e) oA5).$init(arg2, arg5, arg3, arg4);
        ((api.java.util.concurrent.Executor) arg1).execute(oA5);
        return;
    }

    /** markScheduled(Landroidx/work/impl/model/WorkSpecDao;Landroidx/work/Clock;Ljava/util/List;)V */
    public static void markScheduled(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg3).size();
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    l0 = ((api.androidx.work.Clock) arg2).currentTimeMillis();
                    arg2 = ((api.java.util.List) arg3).iterator();
                case 2:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.work.impl.model.WorkSpec.class);
                    arg3 = ((api.androidx.work.impl.model.WorkSpec) arg3).id;
                    ((api.androidx.work.impl.model.WorkSpecDao) arg1).markWorkSpecScheduled(arg3, l0);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** registerRescheduling(Ljava/util/List;Landroidx/work/impl/Processor;Ljava/util/concurrent/Executor;Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;)V */
    public static void registerRescheduling(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.d.$allocate();
        ((api.androidx.work.impl.d) o0).$init(arg3, arg1, arg5, arg4);
        ((api.androidx.work.impl.Processor) arg2).addExecutionListener(o0);
        return;
    }

    /** schedule(Landroidx/work/Configuration;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V */
    public static void schedule(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 20; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg3).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o0 = ((api.androidx.work.impl.WorkDatabase) arg2).workSpecDao();
                    ((api.androidx.room.RoomDatabase) arg2).beginTransaction();
                case 4:
                    try {
                        o1 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getEligibleWorkForSchedulingWithContentUris();
                        o2 = ((api.androidx.work.Configuration) arg1).getClock();
                        api.androidx.work.impl.Schedulers.markScheduled(o0, o2, o1);
                        i2 = ((api.androidx.work.Configuration) arg1).getMaxSchedulerLimit();
                        o2 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getEligibleWorkForScheduling(i2);
                        arg1 = ((api.androidx.work.Configuration) arg1).getClock();
                        api.androidx.work.impl.Schedulers.markScheduled(o0, arg1, o2);
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.List) o2).addAll(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        iA0 = 200;
                        arg1 = ((api.androidx.work.impl.model.WorkSpecDao) o0).getAllEligibleWorkSpecsForScheduling(iA0);
                        ((api.androidx.room.RoomDatabase) arg2).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    iA1 = ((api.java.util.List) o2).size();
                    if (iA1 <= 0) { block = 13; continue; }
                case 9:
                    iA1 = ((api.java.util.List) o2).size();
                    arg2 = new api.androidx.work.impl.model.WorkSpec[iA1];
                    arg2 = ((api.java.util.List) o2).toArray(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.model.WorkSpec[].class);
                    o0 = ((api.java.util.List) arg3).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.Scheduler.class);
                    i2 = ((api.androidx.work.impl.Scheduler) o1).hasLimitedSchedulingSlots();
                    if (i2 == 0) { block = 10; continue; }
                case 12:
                    ((api.androidx.work.impl.Scheduler) o1).schedule(arg2);
                    block = 10; continue;
                case 13:
                    iA1 = ((api.java.util.List) arg1).size();
                    if (iA1 <= 0) { block = 18; continue; }
                case 14:
                    iA1 = ((api.java.util.List) arg1).size();
                    arg2 = new api.androidx.work.impl.model.WorkSpec[iA1];
                    arg1 = ((api.java.util.List) arg1).toArray(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.work.impl.model.WorkSpec[].class);
                    arg2 = ((api.java.util.List) arg3).iterator();
                case 15:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 18; continue; }
                case 16:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.work.impl.Scheduler.class);
                    i0 = ((api.androidx.work.impl.Scheduler) arg3).hasLimitedSchedulingSlots();
                    if (i0 != 0) { block = 15; continue; }
                case 17:
                    ((api.androidx.work.impl.Scheduler) arg3).schedule(arg1);
                    block = 15; continue;
                case 18:
                    return;
                case 19:
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    throw (Throwable) arg1;
                case 20:
                    return;
            }
        }
    }

    /** tryCreateGcmBasedScheduler(Landroid/content/Context;Landroidx/work/Clock;)Landroidx/work/impl/Scheduler; */
    public static Object tryCreateGcmBasedScheduler(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "androidx.work.impl.background.gcm.GcmScheduler";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = api.android.content.Context.class;
                        o2 = api.androidx.work.Clock.class;
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getConstructor(o1);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.work.impl.Scheduler.class);
                        arg2 = api.androidx.work.Logger.get();
                        o0 = api.androidx.work.impl.Schedulers.TAG;
                        o1 = "Created androidx.work.impl.background.gcm.GcmScheduler";
                        ((api.androidx.work.Logger) arg2).debug(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg2 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.Schedulers.TAG;
                    o1 = "Unable to create GCM Scheduler";
                    ((api.androidx.work.Logger) arg2).debug(o0, o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
