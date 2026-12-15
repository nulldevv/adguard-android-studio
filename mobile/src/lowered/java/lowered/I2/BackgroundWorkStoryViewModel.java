package lowered.I2;

/** BackgroundWorkStoryViewModel.kt (I2.n) */
public final class BackgroundWorkStoryViewModel {
    /** Lo/a; */
    public Object androidPermissionManager;
    /** Lm3/N; */
    public Object threading;
    /** Lg5/l; */
    public Object closeRequest;

    /** <init>(Lo/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object androidPermissionManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.BackgroundWorkStoryViewModel) self).androidPermissionManager = androidPermissionManager;
        ((api.I2.BackgroundWorkStoryViewModel) self).threading = threading;
        androidPermissionManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) androidPermissionManager).$init();
        ((api.I2.BackgroundWorkStoryViewModel) self).closeRequest = androidPermissionManager;
        return;
    }

    /** c(LI2/n;)Lo/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.BackgroundWorkStoryViewModel) arg1).androidPermissionManager;
        return arg1;
    }

    /** d(Z)Lm3/H; */
    public static Object d(Object self, int reportOutcome) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l2 = 0L;
        o0 = ((api.I2.BackgroundWorkStoryViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.BackgroundWorkStoryViewModel$a.$allocate();
        ((api.I2.BackgroundWorkStoryViewModel$a) o1).$init(self, reportOutcome);
        l2 = 0L;
        oA1 = ((api.m3.WorkExecutor$P) o0).a(l2, o1);
        return oA1;
    }

    /** e()Lg5/l; */
    public static Object getCloseRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.BackgroundWorkStoryViewModel) self).closeRequest;
        return o0;
    }

    /** f()Lm3/H; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.I2.BackgroundWorkStoryViewModel) self).d(i0);
        return o0;
    }

    /** g()Lm3/H; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.I2.BackgroundWorkStoryViewModel) self).d(i0);
        return o0;
    }
}
