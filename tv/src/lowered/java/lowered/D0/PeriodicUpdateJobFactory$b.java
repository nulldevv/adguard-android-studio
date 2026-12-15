package lowered.D0;

/** PeriodicUpdateJobFactory.kt (D0.a$b) */
public final class PeriodicUpdateJobFactory$b {

    /** <init>(Le1/d;LD0/a$a;J)V */
    public static void initialize(Object self, Object updateManager, Object appUpdateAssistant, long periodicInterval) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i10 = 0, i11 = 0, i12 = 0, i14 = 0, i16 = 0, i17 = 0;
        long l6 = 0L, l8 = 0L;
        o0 = updateManager;
        o1 = appUpdateAssistant;
        o2 = "updateManager";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
        o2 = "appUpdateAssistant";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o4 = api.D0.PeriodicUpdateJobId.ApplicationUpdate;
        o13 = api.D0.PeriodicUpdateJobFactory$b$a.$allocate();
        ((api.D0.PeriodicUpdateJobFactory$b$a) o13).$init(o0, o1);
        o15 = api.D0.PeriodicUpdateJobFactory$b$b.$allocate();
        ((api.D0.PeriodicUpdateJobFactory$b$b) o15).$init(o0);
        i16 = 368;
        i17 = 0;
        o17 = null;
        o5 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.class;
        l8 = 1800000L;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i14 = 0;
        o14 = null;
        o3 = self;
        l6 = periodicInterval;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o3).$init(o4, o5, l6, l8, o10, o11, o12, o13, o14, o15, i16, o17);
        return;
    }
}
