package lowered.I2;

/** PermissionsForAutoUpdateViewModel.kt (I2.O) */
public final class PermissionsForAutoUpdateViewModel {
    /** Landroid/content/Context; */
    public Object context;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** LJ3/t; */
    public Object eventsManager;
    /** Lm3/e; */
    public Object bus;
    /** Lm3/N; */
    public Object threading;
    /** Lg5/l; */
    public Object permissionsLiveData;

    /** <init>(Landroid/content/Context;Lo/a;LJ3/t;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object androidPermissionManager, Object eventsManager, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.PermissionsForAutoUpdateViewModel) self).context = context;
        ((api.I2.PermissionsForAutoUpdateViewModel) self).androidPermissionManager = androidPermissionManager;
        ((api.I2.PermissionsForAutoUpdateViewModel) self).eventsManager = eventsManager;
        ((api.I2.PermissionsForAutoUpdateViewModel) self).bus = bus;
        ((api.I2.PermissionsForAutoUpdateViewModel) self).threading = threading;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.PermissionsForAutoUpdateViewModel) self).permissionsLiveData = context;
        return;
    }

    /** c(LI2/O;)Lm3/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.PermissionsForAutoUpdateViewModel) arg1).bus;
        return arg1;
    }

    /** d(LI2/O;)Lm3/N; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.PermissionsForAutoUpdateViewModel) arg1).threading;
        return arg1;
    }

    /** f(LI2/O;JILjava/lang/Object;)Lm3/H; */
    public static Object f(Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0L;
                case 2:
                    arg1 = ((api.I2.PermissionsForAutoUpdateViewModel) arg1).e(arg2);
                    return arg1;
            }
        }
    }

    /** e(J)Lm3/H; */
    public static Object e(Object self, long delay) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.PermissionsForAutoUpdateViewModel$c.$allocate();
        ((api.I2.PermissionsForAutoUpdateViewModel$c) o1).$init(self);
        oA1 = ((api.m3.WorkExecutor$P) o0).a(delay, o1);
        return oA1;
    }

    /** g()Lo/a; */
    public static Object getAndroidPermissionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel) self).androidPermissionManager;
        return o0;
    }

    /** h()Lg5/l; */
    public static Object getPermissionsLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel) self).permissionsLiveData;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel) self).permissionsLiveData;
        o1 = api.I2.PermissionsForAutoUpdateViewModel$b$f.a;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
