package lowered.androidx.work.impl.background.systemjob;

/** SystemJobScheduler.java (androidx.work.impl.background.systemjob.SystemJobScheduler) */
public final class SystemJobScheduler {
    public static String TAG;
    /** Landroidx/work/Configuration; */
    public Object mConfiguration;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/app/job/JobScheduler; */
    public Object mJobScheduler;
    /** Landroidx/work/impl/background/systemjob/SystemJobInfoConverter; */
    public Object mSystemJobInfoConverter;
    /** Landroidx/work/impl/WorkDatabase; */
    public Object mWorkDatabase;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "SystemJobScheduler";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "jobscheduler";
        o0 = ((api.android.content.Context) arg1).getSystemService(o0);
        o5 = o0;
        o5 = bridge.Runtime.cast(o5, api.android.app.job.JobScheduler.class);
        o6 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter.$allocate();
        o0 = ((api.androidx.work.Configuration) arg3).getClock();
        ((api.androidx.work.impl.background.systemjob.SystemJobInfoConverter) o6).$init(arg1, o0);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;Landroid/app/job/JobScheduler;Landroidx/work/impl/background/systemjob/SystemJobInfoConverter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mContext = arg1;
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mJobScheduler = arg4;
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mSystemJobInfoConverter = arg5;
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase = arg2;
        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mConfiguration = arg3;
        return;
    }

    /** cancelAll(Landroid/content/Context;)V */
    public static void cancelAll(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jobscheduler";
                    o0 = ((api.android.content.Context) arg1).getSystemService(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.job.JobScheduler.class);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    arg1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getPendingJobs(arg1, o0);
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    i1 = ((api.java.util.List) arg1).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.app.job.JobInfo.class);
                    i1 = ((api.android.app.job.JobInfo) o1).getId();
                    api.androidx.work.impl.background.systemjob.SystemJobScheduler.cancelJobById(o0, i1);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** cancelJobById(Landroid/app/job/JobScheduler;I)V */
    public static void cancelJobById(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.android.app.job.JobScheduler) arg1).cancel(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                    o2 = api.java.util.Locale.getDefault();
                    oA1 = api.java.lang.Integer.valueOf(arg2);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o3 = "Exception while trying to cancel job (%d)";
                    oA1 = api.java.lang.String.format(o2, o3, oA1);
                    ((api.androidx.work.Logger) o0).error(o1, oA1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** getPendingJobIds(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/List; */
    public static Object getPendingJobIds(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getPendingJobs(arg1, arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = 2;
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.app.job.JobInfo.class);
                    o1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getWorkGenerationalIdFromJobInfo(o0);
                    if (o1 == null) { block = 3; continue; }
                case 5:
                    o1 = ((api.androidx.work.impl.model.WorkGenerationalId) o1).getWorkSpecId();
                    i1 = ((api.java.lang.String) arg3).$equals(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 6:
                    i0 = ((api.android.app.job.JobInfo) o0).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg2).add(o0);
                    block = 3; continue;
                case 7:
                    return arg2;
            }
        }
    }

    /** getPendingJobs(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List; */
    public static Object getPendingJobs(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg2 = ((api.android.app.job.JobScheduler) arg2).getAllPendingJobs();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                    o3 = "getAllPendingJobs() is not reliable on this device.";
                    ((api.androidx.work.Logger) o1).error(o2, o3, arg2);
                    arg2 = o0;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg2).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = api.android.content.ComponentName.$allocate();
                    o2 = api.androidx.work.impl.background.systemjob.SystemJobService.class;
                    ((api.android.content.ComponentName) o1).$init$2(arg1, o2);
                    arg1 = ((api.java.util.List) arg2).iterator();
                case 7:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.android.app.job.JobInfo.class);
                    o2 = ((api.android.app.job.JobInfo) arg2).getService();
                    i2 = ((api.android.content.ComponentName) o1).$equals(o2);
                    if (i2 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.List) o0).add(arg2);
                    block = 7; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** getWorkGenerationalIdFromJobInfo(Landroid/app/job/JobInfo;)Landroidx/work/impl/model/WorkGenerationalId; */
    public static Object getWorkGenerationalIdFromJobInfo(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "EXTRA_WORK_SPEC_ID";
                    arg1 = ((api.android.app.job.JobInfo) arg1).getExtras();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    try {
                        i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = "EXTRA_WORK_SPEC_GENERATION";
                        i2 = 0;
                        o2 = null;
                        i1 = ((api.android.os.BaseBundle) arg1).getInt(o1, i2);
                        o2 = api.androidx.work.impl.model.WorkGenerationalId.$allocate();
                        arg1 = ((api.android.os.BaseBundle) arg1).getString(o0);
                        ((api.androidx.work.impl.model.WorkGenerationalId) o2).$init(arg1, i1);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o2;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** reconcileJobs(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;)Z */
    public static int reconcileJobs(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jobscheduler";
                    o0 = ((api.android.content.Context) arg1).getSystemService(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.job.JobScheduler.class);
                    arg1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getPendingJobs(arg1, o0);
                    o1 = ((api.androidx.work.impl.WorkDatabase) arg2).systemIdInfoDao();
                    o1 = ((api.androidx.work.impl.model.SystemIdInfoDao) o1).getWorkSpecIds();
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i3 = ((api.java.util.List) arg1).size();
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init(i3);
                    if (arg1 == null) { block = 10; continue; }
                case 4:
                    i3 = ((api.java.util.List) arg1).isEmpty();
                    if (i3 != 0) { block = 10; continue; }
                case 5:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.android.app.job.JobInfo.class);
                    o5 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getWorkGenerationalIdFromJobInfo(o3);
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o3 = ((api.androidx.work.impl.model.WorkGenerationalId) o5).getWorkSpecId();
                    ((api.java.util.Set) o4).add(o3);
                    block = 6; continue;
                case 9:
                    i3 = ((api.android.app.job.JobInfo) o3).getId();
                    api.androidx.work.impl.background.systemjob.SystemJobScheduler.cancelJobById(o0, i3);
                    block = 6; continue;
                case 10:
                    arg1 = ((api.java.util.List) o1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i0 = ((api.java.util.Set) o4).contains(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 13:
                    arg1 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                    o2 = "Reconciling jobs";
                    ((api.androidx.work.Logger) arg1).debug(o0, o2);
                    i2 = 1;
                case 14:
                    if (i2 == 0) { block = 23; continue; }
                case 15:
                    ((api.androidx.room.RoomDatabase) arg2).beginTransaction();
                case 16:
                    try {
                        arg1 = ((api.androidx.work.impl.WorkDatabase) arg2).workSpecDao();
                        o0 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        l3 = -1L;
                        ((api.androidx.work.impl.model.WorkSpecDao) arg1).markWorkSpecScheduled(o1, l3);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 20:
                    try {
                        ((api.androidx.room.RoomDatabase) arg2).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 21:
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    block = 23; continue;
                case 22:
                    ((api.androidx.room.RoomDatabase) arg2).endTransaction();
                    throw (Throwable) arg1;
                case 23:
                    return i2;
            }
        }
    }

    /** cancel(Ljava/lang/String;)V */
    public static void cancel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mContext;
                    o1 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mJobScheduler;
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getPendingJobIds(o0, o1, arg1);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o2 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mJobScheduler;
                    api.androidx.work.impl.background.systemjob.SystemJobScheduler.cancelJobById(o2, i1);
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                    o0 = ((api.androidx.work.impl.WorkDatabase) o0).systemIdInfoDao();
                    ((api.androidx.work.impl.model.SystemIdInfoDao) o0).removeSystemIdInfo(arg1);
                case 6:
                    return;
            }
        }
    }

    /** hasLimitedSchedulingSlots()Z */
    public static int hasLimitedSchedulingSlots(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** schedule([Landroidx/work/impl/model/WorkSpec;)V */
    public static void schedule(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.utils.IdGenerator.$allocate();
                    o1 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                    ((api.androidx.work.impl.utils.IdGenerator) o0).$init(o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 19; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o4).beginTransaction();
                case 3:
                    try {
                        o4 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                        o4 = ((api.androidx.work.impl.WorkDatabase) o4).workSpecDao();
                        o5 = ((api.androidx.work.impl.model.WorkSpec) o3).id;
                        o4 = ((api.androidx.work.impl.model.WorkSpecDao) o4).getWorkSpec(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    o5 = "Skipping scheduling ";
                    if (o4 != null) { block = 8; continue; }
                case 5:
                    try {
                        o4 = api.androidx.work.Logger.get();
                        o6 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o3 = ((api.androidx.work.impl.model.WorkSpec) o3).id;
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        o3 = " because it\'s no longer in the DB";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.androidx.work.Logger) o4).warning(o6, o3);
                        o3 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o3).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    o3 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o3).endTransaction();
                    block = 17; continue;
                case 7:
                    arg1 = caughtError;
                    block = 18; continue;
                case 8:
                    try {
                        o4 = ((api.androidx.work.impl.model.WorkSpec) o4).state;
                        o6 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        if (o4 == o6) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o4 = api.androidx.work.Logger.get();
                        o6 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o3 = ((api.androidx.work.impl.model.WorkSpec) o3).id;
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        o3 = " because it is no longer enqueued";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.androidx.work.Logger) o4).warning(o6, o3);
                        o3 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o3).setTransactionSuccessful();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o4 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o3);
                        o5 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                        o5 = ((api.androidx.work.impl.WorkDatabase) o5).systemIdInfoDao();
                        o5 = ((api.androidx.work.impl.model.SystemIdInfoDao) o5).getSystemIdInfo(o4);
                        if (o5 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        i6 = ((api.androidx.work.impl.model.SystemIdInfo) o5).systemId;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o6 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mConfiguration;
                        i6 = ((api.androidx.work.Configuration) o6).getMinJobSchedulerId();
                        o7 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mConfiguration;
                        i7 = ((api.androidx.work.Configuration) o7).getMaxJobSchedulerId();
                        i6 = ((api.androidx.work.impl.utils.IdGenerator) o0).nextJobSchedulerIdWithRange(i6, i7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        if (o5 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o4 = api.androidx.work.impl.model.SystemIdInfoKt.systemIdInfo(o4, i6);
                        o5 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                        o5 = ((api.androidx.work.impl.WorkDatabase) o5).systemIdInfoDao();
                        ((api.androidx.work.impl.model.SystemIdInfoDao) o5).insertSystemIdInfo(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).scheduleInternal(o3, i6);
                        o3 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                        ((api.androidx.room.RoomDatabase) o3).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    block = 6; continue;
                case 17:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 18:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                    ((api.androidx.room.RoomDatabase) o0).endTransaction();
                    throw (Throwable) arg1;
                case 19:
                    return;
            }
        }
    }

    /** scheduleInternal(Landroidx/work/impl/model/WorkSpec;I)V */
    public static void scheduleInternal(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mSystemJobInfoConverter;
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobInfoConverter) o0).convert(arg1, arg2);
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Scheduling work ID ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.androidx.work.impl.model.WorkSpec) arg1).id;
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = "Job ID ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o3 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mJobScheduler;
                        i0 = ((api.android.app.job.JobScheduler) o3).schedule(o0);
                        if (i0 != 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.work.Logger.get();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Unable to schedule work ID ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.androidx.work.impl.model.WorkSpec) arg1).id;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) o0).warning(o2, o3);
                        i0 = ((api.androidx.work.impl.model.WorkSpec) arg1).expedited;
                        if (i0 == 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.model.WorkSpec) arg1).outOfQuotaPolicy;
                        o3 = api.androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
                        if (o0 != o3) { block = 13; continue; }
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.work.impl.model.WorkSpec) arg1).expedited = i1;
                        o0 = "Scheduling a non-expedited job (work ID %s)";
                        o3 = ((api.androidx.work.impl.model.WorkSpec) arg1).id;
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        o0 = api.java.lang.String.format(o0, o3);
                        o3 = api.androidx.work.Logger.get();
                        ((api.androidx.work.Logger) o3).debug(o2, o0);
                        ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).scheduleInternal(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 13; continue;
                case 6:
                    oA2 = caughtError;
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    block = 9; continue;
                case 8:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unable to schedule ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).error(o1, arg1, oA2);
                    block = 13; continue;
                case 9:
                    oA2 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mContext;
                    o0 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mJobScheduler;
                    oA2 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.getPendingJobs(oA2, o0);
                    if (oA2 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.util.List) oA2).size();
                case 11:
                    oA2 = api.java.util.Locale.getDefault();
                    o0 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mWorkDatabase;
                    o1 = ((api.androidx.work.impl.WorkDatabase) o1).workSpecDao();
                    o1 = ((api.androidx.work.impl.model.WorkSpecDao) o1).getScheduledWork();
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mConfiguration;
                    i2 = ((api.androidx.work.Configuration) o2).getMaxSchedulerLimit();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o1 = "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.";
                    oA2 = api.java.lang.String.format(oA2, o1, o0);
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.TAG;
                    ((api.androidx.work.Logger) o0).error(o1, oA2);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(oA2, arg1);
                    arg1 = ((api.androidx.work.impl.background.systemjob.SystemJobScheduler) self).mConfiguration;
                    arg1 = ((api.androidx.work.Configuration) arg1).getSchedulingExceptionHandler();
                    if (arg1 == null) { block = 14; continue; }
                case 12:
                    ((api.androidx.core.util.Consumer) arg1).accept(o0);
                case 13:
                    return;
                case 14:
                    throw (Throwable) o0;
            }
        }
    }
}
