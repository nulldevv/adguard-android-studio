package lowered.androidx.work.impl.background.systemalarm;

/** androidx.work.impl.background.systemalarm.SystemAlarmScheduler */
public final class SystemAlarmScheduler {
    public static String TAG;
    /** Landroid/content/Context; */
    public Object mContext;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "SystemAlarmScheduler";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler.TAG = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler) self).mContext = arg1;
        return;
    }

    /** scheduleWorkSpec(Landroidx/work/impl/model/WorkSpec;)V */
    public static void scheduleWorkSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler.TAG;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Scheduling work with workSpecId ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        o3 = ((api.androidx.work.impl.model.WorkSpec) arg1).id;
        ((api.java.lang.StringBuilder) o2).append(o3);
        o2 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.androidx.work.Logger) o0).debug(o1, o2);
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler) self).mContext;
        arg1 = api.androidx.work.impl.model.WorkSpecKt.generationalId(arg1);
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createScheduleWorkIntent(o0, arg1);
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler) self).mContext;
        ((api.android.content.Context) o0).startService(arg1);
        return;
    }

    /** cancel(Ljava/lang/String;)V */
    public static void cancel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler) self).mContext;
        arg1 = api.androidx.work.impl.background.systemalarm.CommandHandler.createStopWorkIntent$2(o0, arg1);
        o0 = ((api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler) self).mContext;
        ((api.android.content.Context) o0).startService(arg1);
        return;
    }

    /** hasLimitedSchedulingSlots()Z */
    public static int hasLimitedSchedulingSlots(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** schedule([Landroidx/work/impl/model/WorkSpec;)V */
    public static void schedule(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.androidx.work.impl.background.systemalarm.SystemAlarmScheduler) self).scheduleWorkSpec(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
