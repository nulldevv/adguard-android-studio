package lowered.androidx.work.impl.utils;

/** ForceStopRunnable.java (androidx.work.impl.utils.ForceStopRunnable) */
public final class ForceStopRunnable {
    public static final String ACTION_FORCE_STOP_RESCHEDULE = "ACTION_FORCE_STOP_RESCHEDULE";
    public static final int ALARM_ID = -1;
    public static final long BACKOFF_DURATION_MS = 300L;
    public static final int MAX_ATTEMPTS = 3;
    public static String TAG;
    public static long TEN_YEARS;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/work/impl/utils/PreferenceUtils; */
    public Object mPreferenceUtils;
    public int mRetryCount;
    /** Landroidx/work/impl/WorkManagerImpl; */
    public Object mWorkManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L;
        o0 = "ForceStopRunnable";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.utils.ForceStopRunnable.TAG = o0;
        o0 = api.java.util.concurrent.TimeUnit.DAYS;
        l1 = 3650L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.androidx.work.impl.utils.ForceStopRunnable.TEN_YEARS = l0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/WorkManagerImpl;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext = arg1;
        ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager = arg2;
        arg1 = ((api.androidx.work.impl.WorkManagerImpl) arg2).getPreferenceUtils();
        ((api.androidx.work.impl.utils.ForceStopRunnable) self).mPreferenceUtils = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.work.impl.utils.ForceStopRunnable) self).mRetryCount = iA1;
        return;
    }

    /** getIntent(Landroid/content/Context;)Landroid/content/Intent; */
    public static Object getIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.android.content.Intent.$allocate();
        ((api.android.content.Intent) o0).$init();
        o1 = api.android.content.ComponentName.$allocate();
        o2 = api.androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver.class;
        ((api.android.content.ComponentName) o1).$init$2(arg1, o2);
        ((api.android.content.Intent) o0).setComponent(o1);
        arg1 = "ACTION_FORCE_STOP_RESCHEDULE";
        ((api.android.content.Intent) o0).setAction(arg1);
        return o0;
    }

    /** getPendingIntent(Landroid/content/Context;I)Landroid/app/PendingIntent; */
    public static Object getPendingIntent(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.work.impl.utils.ForceStopRunnable.getIntent(arg1);
        i1 = -1;
        arg1 = api.android.app.PendingIntent.getBroadcast(arg1, i1, o0, arg2);
        return arg1;
    }

    /** setAlarm(Landroid/content/Context;)V */
    public static void setAlarm(Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "alarm";
                    o0 = ((api.android.content.Context) arg1).getSystemService(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.AlarmManager.class);
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 31;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    i1 = 0xa000000;
                    block = 3; continue;
                case 2:
                    i1 = 0x8000000;
                case 3:
                    arg1 = api.androidx.work.impl.utils.ForceStopRunnable.getPendingIntent(arg1, i1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    l3 = api.androidx.work.impl.utils.ForceStopRunnable.TEN_YEARS;
                    l1 = l1 + l3;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i3 = 0;
                    o3 = null;
                    ((api.android.app.AlarmManager) o0).setExact(i3, l1, arg1);
                case 5:
                    return;
            }
        }
    }

    /** cleanUp()Z */
    public static int cleanUp(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        long l9 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                    o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkDatabase();
                    i0 = api.androidx.work.impl.background.systemjob.SystemJobScheduler.reconcileJobs(o0, o1);
                    o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkDatabase();
                    o2 = ((api.androidx.work.impl.WorkDatabase) o1).workSpecDao();
                    o3 = ((api.androidx.work.impl.WorkDatabase) o1).workProgressDao();
                    ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                case 1:
                    try {
                        o4 = ((api.androidx.work.impl.model.WorkSpecDao) o2).getRunningWork();
                        i5 = 0;
                        o5 = null;
                        i6 = 1;
                        if (o4 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i7 = ((api.java.util.List) o4).isEmpty();
                        if (i7 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i7 = i6;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i7 = i5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        if (i7 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.List) o4).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i8 = ((api.java.util.Iterator) o4).hasNext();
                        if (i8 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o8 = ((api.java.util.Iterator) o4).next();
                        o8 = bridge.Runtime.cast(o8, api.androidx.work.impl.model.WorkSpec.class);
                        o9 = api.androidx.work.WorkInfo$State.ENQUEUED;
                        o10 = ((api.androidx.work.impl.model.WorkSpec) o8).id;
                        ((api.androidx.work.impl.model.WorkSpecDao) o2).setState(o9, o10);
                        o9 = ((api.androidx.work.impl.model.WorkSpec) o8).id;
                        i10 = -512;
                        ((api.androidx.work.impl.model.WorkSpecDao) o2).setStopReason(o9, i10);
                        o8 = ((api.androidx.work.impl.model.WorkSpec) o8).id;
                        l9 = -1L;
                        ((api.androidx.work.impl.model.WorkSpecDao) o2).markWorkSpecScheduled(o8, l9);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        ((api.androidx.work.impl.model.WorkProgressDao) o3).deleteAll();
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    if (i7 != 0) { block = 13; continue; }
                case 12:
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i5 = i6;
                case 14:
                    return i5;
                case 15:
                    ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    throw (Throwable) o0;
            }
        }
    }

    /** forceStopRunnable()V */
    public static void forceStopRunnable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).cleanUp();
                    i1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).shouldRescheduleWorkers();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                    o2 = "Rescheduling Workers.";
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    ((api.androidx.work.impl.WorkManagerImpl) o0).rescheduleEligibleWork();
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getPreferenceUtils();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.work.impl.utils.PreferenceUtils) o0).setNeedsReschedule(i1);
                    block = 6; continue;
                case 2:
                    i1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).isForceStopped();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                    o2 = "Application was force-stopped, rescheduling.";
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    ((api.androidx.work.impl.WorkManagerImpl) o0).rescheduleEligibleWork();
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mPreferenceUtils;
                    o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getConfiguration();
                    o1 = ((api.androidx.work.Configuration) o1).getClock();
                    l1 = ((api.androidx.work.Clock) o1).currentTimeMillis();
                    ((api.androidx.work.impl.utils.PreferenceUtils) o0).setLastForceStopEventMillis(l1);
                    block = 6; continue;
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                    o2 = "Found unfinished work, scheduling it.";
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getConfiguration();
                    o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o1 = ((api.androidx.work.impl.WorkManagerImpl) o1).getWorkDatabase();
                    o2 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o2 = ((api.androidx.work.impl.WorkManagerImpl) o2).getSchedulers();
                    api.androidx.work.impl.Schedulers.schedule(o0, o1, o2);
                case 6:
                    return;
            }
        }
    }

    /** isForceStopped()Z */
    public static int isForceStopped(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    try {
                        i1 = api.android.os.Build$VERSION.SDK_INT;
                        i2 = 31;
                        if (i1 < i2) { block = 3; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i2 = 0x22000000;
                        block = 4; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = 0x20000000;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                        o2 = api.androidx.work.impl.utils.ForceStopRunnable.getPendingIntent(o3, i2);
                        i3 = 30;
                        i4 = 0;
                        o4 = null;
                        if (i1 < i3) { block = 17; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        if (o2 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.android.app.PendingIntent) o2).cancel();
                        block = 9; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o1 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                        o2 = "activity";
                        o1 = ((api.android.content.Context) o1).getSystemService(o2);
                        o1 = bridge.Runtime.cast(o1, api.android.app.ActivityManager.class);
                        i2 = 0;
                        o2 = null;
                        o1 = api.androidx.work.impl.utils.a.a(o1, o2, i4, i4);
                        if (o1 == null) { block = 20; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i2 = ((api.java.util.List) o1).isEmpty();
                        if (i2 != 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mPreferenceUtils;
                        l2 = ((api.androidx.work.impl.utils.PreferenceUtils) o2).getLastForceStopEventMillis();
                        i5 = i4;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        i6 = ((api.java.util.List) o1).size();
                        if (i5 >= i6) { block = 20; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        o6 = ((api.java.util.List) o1).get(i5);
                        o6 = api.androidx.work.impl.utils.b.a(o6);
                        i7 = api.androidx.work.impl.utils.c.a(o6);
                        i8 = 10;
                        if (i7 != i8) { block = 16; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        l6 = api.androidx.work.impl.utils.d.a(o6);
                        i6 = Long.compare(l6, l2);
                        if (i6 < 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        return i0;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i5 = i5 + 1;
                        block = 12; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        if (o2 != null) { block = 20; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                        api.androidx.work.impl.utils.ForceStopRunnable.setAlarm(o1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    return i0;
                case 20:
                    return i4;
                case 21:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                    o4 = "Ignoring exception";
                    ((api.androidx.work.Logger) o2).warning(o3, o4, o1);
                    return i0;
            }
        }
    }

    /** multiProcessChecks()Z */
    public static int multiProcessChecks(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getConfiguration();
                    o1 = ((api.androidx.work.Configuration) o0).getDefaultProcessName();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                    o2 = "The default process name was not specified.";
                    ((api.androidx.work.Logger) o0).debug(o1, o2);
                    i0 = 1;
                    return i0;
                case 2:
                    o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                    i0 = api.androidx.work.impl.utils.ProcessUtils.isDefaultProcess(o1, o0);
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Is default app process = ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$3(i0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                    return i0;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).multiProcessChecks();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    ((api.androidx.work.impl.WorkManagerImpl) o0).onForceStopRunnableCompleted();
                    return;
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                        api.androidx.work.impl.WorkDatabasePathHelper.migrateDatabase(o0);
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.Logger.get();
                        o1 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                        o2 = "Performing cleanup operations.";
                        ((api.androidx.work.Logger) o0).debug(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.work.impl.utils.ForceStopRunnable) self).forceStopRunnable();
                    } catch (caught.api.android.database.sqlite.SQLiteCantOpenDatabaseException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteDiskIOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteDatabaseCorruptException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteDatabaseLockedException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteTableLockedException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.android.database.sqlite.SQLiteAccessPermException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 25; continue;
                case 7:
                    o0 = caughtError;
                    block = 27; continue;
                case 8:
                    o0 = caughtError;
                    block = 15; continue;
                case 9:
                    o0 = caughtError;
                    block = 15; continue;
                case 10:
                    o0 = caughtError;
                    block = 15; continue;
                case 11:
                    o0 = caughtError;
                    block = 15; continue;
                case 12:
                    o0 = caughtError;
                    block = 15; continue;
                case 13:
                    o0 = caughtError;
                    block = 15; continue;
                case 14:
                    o0 = caughtError;
                case 15:
                    try {
                        i1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mRetryCount;
                        i1 = i1 + 1;
                        ((api.androidx.work.impl.utils.ForceStopRunnable) self).mRetryCount = i1;
                        i2 = 3;
                        if (i1 < i2) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mContext;
                        i1 = api.androidx.core.os.UserManagerCompat.isUserUnlocked(o1);
                        if (i1 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        o1 = "The file system on the device is in a bad state. WorkManager cannot access the app\'s internal data store.";
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        o1 = "WorkManager can\'t be accessed from direct boot, because credential encrypted storage isn\'t accessible.\nDon\'t access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        o2 = api.androidx.work.Logger.get();
                        o3 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                        ((api.androidx.work.Logger) o2).error(o3, o1, o0);
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o2).$init(o1, o0);
                        o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getConfiguration();
                        o0 = ((api.androidx.work.Configuration) o0).getInitializationExceptionHandler();
                        if (o0 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        o1 = api.androidx.work.Logger.get();
                        o4 = "Routing exception to the specified exception handler";
                        ((api.androidx.work.Logger) o1).debug(o3, o4, o2);
                        ((api.androidx.core.util.Consumer) o0).accept(o2);
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        l1 = (long) i1;
                        l3 = 300L;
                        l1 = l1 * l3;
                        o5 = api.androidx.work.Logger.get();
                        o6 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Retrying after ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(l1);
                        o1 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.androidx.work.Logger) o5).debug(o6, o1, o0);
                        i0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mRetryCount;
                        l0 = (long) i0;
                        l0 = l0 * l3;
                        ((api.androidx.work.impl.utils.ForceStopRunnable) self).sleep(l0);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 23:
                    try {
                        o0 = caughtError;
                        o1 = "Unexpected SQLite exception during migrations";
                        o2 = api.androidx.work.Logger.get();
                        o3 = api.androidx.work.impl.utils.ForceStopRunnable.TAG;
                        ((api.androidx.work.Logger) o2).error(o3, o1);
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o2).$init(o1, o0);
                        o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getConfiguration();
                        o0 = ((api.androidx.work.Configuration) o0).getInitializationExceptionHandler();
                        if (o0 == null) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 24:
                    try {
                        ((api.androidx.core.util.Consumer) o0).accept(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 25:
                    o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    ((api.androidx.work.impl.WorkManagerImpl) o0).onForceStopRunnableCompleted();
                    return;
                case 26:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 27:
                    o1 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
                    ((api.androidx.work.impl.WorkManagerImpl) o1).onForceStopRunnableCompleted();
                    throw (Throwable) o0;
            }
        }
    }

    /** shouldRescheduleWorkers()Z */
    public static int shouldRescheduleWorkers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.work.impl.utils.ForceStopRunnable) self).mWorkManager;
        o0 = ((api.androidx.work.impl.WorkManagerImpl) o0).getPreferenceUtils();
        i0 = ((api.androidx.work.impl.utils.PreferenceUtils) o0).getNeedsReschedule();
        return i0;
    }

    /** sleep(J)V */
    public static void sleep(Object self, long arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        api.java.lang.Thread.sleep(arg1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }
}
