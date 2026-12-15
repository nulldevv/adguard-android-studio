package lowered.androidx.work.impl.background.systemjob;

/** SystemJobInfoConverter.java (androidx.work.impl.background.systemjob.SystemJobInfoConverter) */
public final class SystemJobInfoConverter {
    public static final String EXTRA_IS_PERIODIC = "EXTRA_IS_PERIODIC";
    public static final String EXTRA_WORK_SPEC_GENERATION = "EXTRA_WORK_SPEC_GENERATION";
    public static final String EXTRA_WORK_SPEC_ID = "EXTRA_WORK_SPEC_ID";
    public static String TAG;
    /** Landroidx/work/Clock; */
    public Object mClock;
    /** Landroid/content/ComponentName; */
    public Object mWorkServiceComponent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "SystemJobInfoConverter";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemjob.SystemJobInfoConverter.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/Clock;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.background.systemjob.SystemJobInfoConverter) self).mClock = arg2;
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        arg2 = api.android.content.ComponentName.$allocate();
        o0 = api.androidx.work.impl.background.systemjob.SystemJobService.class;
        ((api.android.content.ComponentName) arg2).$init$2(arg1, o0);
        ((api.androidx.work.impl.background.systemjob.SystemJobInfoConverter) self).mWorkServiceComponent = arg2;
        return;
    }

    /** convertContentUriTrigger(Landroidx/work/Constraints$ContentUriTrigger;)Landroid/app/job/JobInfo$TriggerContentUri; */
    public static Object convertContentUriTrigger(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        i0 = ((api.androidx.work.Constraints$ContentUriTrigger) arg1).isTriggeredForDescendants();
        o1 = api.android.app.job.JobInfo$TriggerContentUri.$allocate();
        arg1 = ((api.androidx.work.Constraints$ContentUriTrigger) arg1).getUri();
        ((api.android.app.job.JobInfo$TriggerContentUri) o1).$init(arg1, i0);
        return o1;
    }

    /** convertNetworkType(Landroidx/work/NetworkType;)I */
    public static int convertNetworkType(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter$1.$SwitchMap$androidx$work$NetworkType;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 9; continue; }
                case 2:
                    i3 = 3;
                    if (i0 == i3) { block = 8; continue; }
                case 3:
                    i2 = 4;
                    if (i0 == i2) { block = 7; continue; }
                case 4:
                    i3 = 5;
                    if (i0 == i3) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter.TAG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "API version too low. Cannot convert network type value ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.work.Logger) o0).debug(o2, arg1);
                    return i1;
                case 6:
                    return i2;
                case 7:
                    return i3;
                case 8:
                    return i2;
                case 9:
                    return i1;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** setRequiredNetwork(Landroid/app/job/JobInfo$Builder;Landroidx/work/NetworkType;)V */
    public static void setRequiredNetwork(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.work.NetworkType.TEMPORARILY_UNMETERED;
                    if (arg2 != o0) { block = 3; continue; }
                case 2:
                    arg2 = api.android.net.NetworkRequest$Builder.$allocate();
                    ((api.android.net.NetworkRequest$Builder) arg2).$init();
                    i0 = 25;
                    arg2 = ((api.android.net.NetworkRequest$Builder) arg2).addCapability(i0);
                    arg2 = ((api.android.net.NetworkRequest$Builder) arg2).build();
                    ((api.android.app.job.JobInfo$Builder) arg1).setRequiredNetwork(arg2);
                    block = 4; continue;
                case 3:
                    iA1 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter.convertNetworkType(arg2);
                    ((api.android.app.job.JobInfo$Builder) arg1).setRequiredNetworkType(iA1);
                case 4:
                    return;
            }
        }
    }

    /** convert(Landroidx/work/impl/model/WorkSpec;I)Landroid/app/job/JobInfo; */
    public static Object convert(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, iA1 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg1).constraints;
                    o1 = api.android.os.PersistableBundle.$allocate();
                    ((api.android.os.PersistableBundle) o1).$init();
                    o2 = "EXTRA_WORK_SPEC_ID";
                    o3 = ((api.androidx.work.impl.model.WorkSpec) arg1).id;
                    ((api.android.os.BaseBundle) o1).putString(o2, o3);
                    o2 = "EXTRA_WORK_SPEC_GENERATION";
                    i3 = ((api.androidx.work.impl.model.WorkSpec) arg1).getGeneration();
                    ((api.android.os.BaseBundle) o1).putInt(o2, i3);
                    o2 = "EXTRA_IS_PERIODIC";
                    i3 = ((api.androidx.work.impl.model.WorkSpec) arg1).isPeriodic();
                    ((api.android.os.BaseBundle) o1).putBoolean(o2, i3);
                    o2 = api.android.app.job.JobInfo$Builder.$allocate();
                    o3 = ((api.androidx.work.impl.background.systemjob.SystemJobInfoConverter) self).mWorkServiceComponent;
                    ((api.android.app.job.JobInfo$Builder) o2).$init(arg2, o3);
                    arg2 = ((api.androidx.work.Constraints) o0).requiresCharging();
                    oA2 = ((api.android.app.job.JobInfo$Builder) o2).setRequiresCharging(arg2);
                    i2 = ((api.androidx.work.Constraints) o0).requiresDeviceIdle();
                    oA2 = ((api.android.app.job.JobInfo$Builder) oA2).setRequiresDeviceIdle(i2);
                    oA2 = ((api.android.app.job.JobInfo$Builder) oA2).setExtras(o1);
                    o1 = ((api.androidx.work.Constraints) o0).getRequiredNetworkType();
                    api.androidx.work.impl.background.systemjob.SystemJobInfoConverter.setRequiredNetwork(oA2, o1);
                    i1 = ((api.androidx.work.Constraints) o0).requiresDeviceIdle();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) arg1).backoffPolicy;
                    o4 = api.androidx.work.BackoffPolicy.LINEAR;
                    if (o1 != o4) { block = 3; continue; }
                case 2:
                    i1 = i2;
                    block = 4; continue;
                case 3:
                    i1 = i3;
                case 4:
                    l4 = ((api.androidx.work.impl.model.WorkSpec) arg1).backoffDelayDuration;
                    ((api.android.app.job.JobInfo$Builder) oA2).setBackoffCriteria(l4, i1);
                case 5:
                    l4 = ((api.androidx.work.impl.model.WorkSpec) arg1).calculateNextRunTime();
                    o1 = ((api.androidx.work.impl.background.systemjob.SystemJobInfoConverter) self).mClock;
                    l6 = ((api.androidx.work.Clock) o1).currentTimeMillis();
                    l4 = l4 - l6;
                    l6 = 0L;
                    l4 = api.java.lang.Math.max(l4, l6);
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i8 = 28;
                    if (i1 > i8) { block = 7; continue; }
                case 6:
                    ((api.android.app.job.JobInfo$Builder) oA2).setMinimumLatency(l4);
                    block = 11; continue;
                case 7:
                    i1 = Long.compare(l4, l6);
                    if (i1 <= 0) { block = 9; continue; }
                case 8:
                    ((api.android.app.job.JobInfo$Builder) oA2).setMinimumLatency(l4);
                    block = 11; continue;
                case 9:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) arg1).expedited;
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    ((api.android.app.job.JobInfo$Builder) oA2).setImportantWhileForeground(i3);
                case 11:
                    i1 = ((api.androidx.work.Constraints) o0).hasContentUriTriggers();
                    if (i1 == 0) { block = 16; continue; }
                case 12:
                    o1 = ((api.androidx.work.Constraints) o0).getContentUriTriggers();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 13:
                    i8 = ((api.java.util.Iterator) o1).hasNext();
                    if (i8 == 0) { block = 15; continue; }
                case 14:
                    o8 = ((api.java.util.Iterator) o1).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.work.Constraints$ContentUriTrigger.class);
                    o8 = api.androidx.work.impl.background.systemjob.SystemJobInfoConverter.convertContentUriTrigger(o8);
                    ((api.android.app.job.JobInfo$Builder) oA2).addTriggerContentUri(o8);
                    block = 13; continue;
                case 15:
                    l8 = ((api.androidx.work.Constraints) o0).getContentTriggerUpdateDelayMillis();
                    ((api.android.app.job.JobInfo$Builder) oA2).setTriggerContentUpdateDelay(l8);
                    l8 = ((api.androidx.work.Constraints) o0).getContentTriggerMaxDelayMillis();
                    ((api.android.app.job.JobInfo$Builder) oA2).setTriggerContentMaxDelay(l8);
                case 16:
                    ((api.android.app.job.JobInfo$Builder) oA2).setPersisted(i2);
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i8 = ((api.androidx.work.Constraints) o0).requiresBatteryNotLow();
                    ((api.android.app.job.JobInfo$Builder) oA2).setRequiresBatteryNotLow(i8);
                    i0 = ((api.androidx.work.Constraints) o0).requiresStorageNotLow();
                    ((api.android.app.job.JobInfo$Builder) oA2).setRequiresStorageNotLow(i0);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg1).runAttemptCount;
                    if (i0 <= 0) { block = 18; continue; }
                case 17:
                    i0 = i3;
                    block = 19; continue;
                case 18:
                    i0 = i2;
                case 19:
                    i4 = Long.compare(l4, l6);
                    if (i4 <= 0) { block = 21; continue; }
                case 20:
                    i2 = i3;
                case 21:
                    i4 = 31;
                    if (i1 < i4) { block = 26; continue; }
                case 22:
                    iA1 = ((api.androidx.work.impl.model.WorkSpec) arg1).expedited;
                    if (iA1 == 0) { block = 26; continue; }
                case 23:
                    if (i0 != 0) { block = 26; continue; }
                case 24:
                    if (i2 != 0) { block = 26; continue; }
                case 25:
                    api.androidx.work.impl.background.systemjob.a.a(oA2, i3);
                case 26:
                    arg1 = ((api.android.app.job.JobInfo$Builder) oA2).build();
                    return arg1;
            }
        }
    }
}
