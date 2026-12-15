package lowered.com.adguard.android.service;

/** WatchdogService.kt (com.adguard.android.service.WatchdogService) */
public final class WatchdogService {
    /** Lcom/adguard/android/service/WatchdogService$b; */
    public static Object o;
    /** Le7/g; */
    public Object protectionManager;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object protectionSettingsManager;
    /** Le7/g; */
    public Object androidPermissionManager;
    /** Le7/g; */
    public Object threading;
    /** Ljava/lang/Object; */
    public Object sync;
    public boolean started;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.WatchdogService$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.WatchdogService$b) o0).$init(o1);
        api.com.adguard.android.service.WatchdogService.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.android.app.Service) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.service.WatchdogService$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.WatchdogService$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).protectionManager = o0;
        o0 = api.com.adguard.android.service.WatchdogService$f.$allocate();
        ((api.com.adguard.android.service.WatchdogService$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).settingsManager = o0;
        o0 = api.com.adguard.android.service.WatchdogService$g.$allocate();
        ((api.com.adguard.android.service.WatchdogService$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).protectionSettingsManager = o0;
        o0 = api.com.adguard.android.service.WatchdogService$h.$allocate();
        ((api.com.adguard.android.service.WatchdogService$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).androidPermissionManager = o0;
        o0 = api.com.adguard.android.service.WatchdogService$i.$allocate();
        ((api.com.adguard.android.service.WatchdogService$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.WatchdogService) self).threading = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.adguard.android.service.WatchdogService) self).sync = o0;
        return;
    }

    /** a(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService) arg1).k(arg2);
        return;
    }

    /** b(Lcom/adguard/android/service/WatchdogService;)J */
    public static long b(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.android.service.WatchdogService) arg1).m();
        return l0;
    }

    /** c(Lcom/adguard/android/service/WatchdogService;)LT0/g; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).getProtectionManager();
        return arg1;
    }

    /** d(Lcom/adguard/android/service/WatchdogService;)LY0/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).getProtectionSettingsManager();
        return arg1;
    }

    /** e(Lcom/adguard/android/service/WatchdogService;)La1/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).getSettingsManager();
        return arg1;
    }

    /** f(Lcom/adguard/android/service/WatchdogService;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.WatchdogService) arg1).started;
        return iA0;
    }

    /** g(Lcom/adguard/android/service/WatchdogService;)Ljava/lang/Object; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.WatchdogService) arg1).sync;
        return arg1;
    }

    /** h(Lcom/adguard/android/service/WatchdogService;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService) arg1).t();
        return;
    }

    /** i(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;J)Z */
    public static int i(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.service.WatchdogService) arg1).u(arg2, arg3);
        return iA0;
    }

    /** j(Lcom/adguard/android/service/WatchdogService;Z)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.service.WatchdogService) arg1).started = arg2;
        return;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.service.WatchdogService.o;
                    o1 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    i2 = ((api.com.adguard.android.service.WatchdogService) self).started;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Stopping watchdog, started by this instance: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                    o1 = api.android.app.AlarmManager.class;
                    o1 = api.androidx.core.content.ContextCompat.getSystemService(context, o1);
                    o1 = bridge.Runtime.cast(o1, api.android.app.AlarmManager.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    context = ((api.com.adguard.android.service.WatchdogService) self).p(context);
                    ((api.android.app.AlarmManager) o1).cancel$2(context);
                    context = api.e7.Unit.a;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    if (context != null) { block = 5; continue; }
                case 4:
                    context = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    o0 = "Cannot get AlarmManager";
                    ((api.C3.AsyncLoggerDecorator) context).warn(o0);
                case 5:
                    iA1 = 0;
                    context = null;
                    ((api.com.adguard.android.service.WatchdogService) self).started = iA1;
                    ((api.android.app.Service) self).stopSelf();
                    return;
            }
        }
    }

    /** l()Lo/a; */
    public static Object getAndroidPermissionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).androidPermissionManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o.AndroidPermissionManager.class);
        return o0;
    }

    /** m()J */
    public static long m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).getSettingsManager();
        i0 = ((api.a1.SettingsManager) o0).getWatchdogPeriod();
        l0 = (long) i0;
        l2 = 1000L;
        l0 = l0 * l2;
        return l0;
    }

    /** n()LT0/g; */
    public static Object getProtectionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).protectionManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.T0.ProtectionManager.class);
        return o0;
    }

    /** o()LY0/c; */
    public static Object getProtectionSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).protectionSettingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y0.ProtectionSettingsManager.class);
        return o0;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object intent) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        intent = null;
        return intent;
    }

    /** onStartCommand(Landroid/content/Intent;II)I */
    public static int onStartCommand(Object self, Object intent, int flags, int startId) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (intent == null) { block = 2; continue; }
                case 1:
                    intent = ((api.android.content.Intent) intent).getAction();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    intent = null;
                case 3:
                    if (intent != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA2 = "com.adguard.android.watchdog.CHECK_ALIVE";
                    flags = api.kotlin.jvm.internal.Intrinsics.b(intent, oA2);
                    if (flags == 0) { block = 7; continue; }
                case 6:
                    intent = ((api.android.content.Context) self).getApplicationContext();
                    oA2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(intent, oA2);
                    ((api.com.adguard.android.service.WatchdogService) self).s(intent);
                    block = 12; continue;
                case 7:
                    oA2 = api.com.adguard.android.service.WatchdogService.o;
                    oA3 = api.com.adguard.android.service.WatchdogService$b.l(oA2);
                    startId = api.kotlin.jvm.internal.Intrinsics.b(intent, oA3);
                    if (startId == 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.service.WatchdogService) self).v(self);
                    block = 12; continue;
                case 9:
                    oA3 = api.com.adguard.android.service.WatchdogService$b.m(oA2);
                    startId = api.kotlin.jvm.internal.Intrinsics.b(intent, oA3);
                    if (startId == 0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.service.WatchdogService) self).w(self);
                    block = 12; continue;
                case 11:
                    oA2 = api.com.adguard.android.service.WatchdogService$b.n(oA2);
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Invalid action received: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(intent);
                    intent = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA2).warn(intent);
                    ((api.android.app.Service) self).stopSelf();
                case 12:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** p(Landroid/content/Context;)Landroid/app/PendingIntent; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.android.content.Context) arg1).getApplicationContext();
        o2 = api.com.adguard.android.service.WatchdogService.class;
        ((api.android.content.Intent) o0).$init(o1, o2);
        o1 = "com.adguard.android.watchdog.CHECK_ALIVE";
        o0 = ((api.android.content.Intent) o0).setAction(o1);
        i1 = 0;
        o1 = null;
        i2 = api.x3.PendingIntentExtensions.a(i1);
        arg1 = api.android.app.PendingIntent.getService(arg1, i1, o0, i2);
        o0 = "getService(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** q()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** r()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** s(Landroid/content/Context;)V */
    public static void s(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.service.WatchdogService$d.$allocate();
        ((api.com.adguard.android.service.WatchdogService$d) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).getProtectionManager();
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.T0.ProtectionStarter$a.a(o0, o1, i2, o1);
        o0 = api.com.adguard.android.service.WatchdogService.o;
        o0 = api.com.adguard.android.service.WatchdogService$b.n(o0);
        o1 = "ProtectionManager has processed the restoration of protection, do nothing";
        ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
        return;
    }

    /** u(Landroid/content/Context;J)Z */
    public static int u(Object self, Object context, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.WatchdogService) self).getAndroidPermissionManager();
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.com.adguard.android.service.WatchdogService.o;
                    o2 = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Settings alarm with interval ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).debug(o3);
                    o2 = api.android.app.AlarmManager.class;
                    o2 = api.androidx.core.content.ContextCompat.getSystemService(context, o2);
                    o2 = bridge.Runtime.cast(o2, api.android.app.AlarmManager.class);
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    context = api.com.adguard.android.service.WatchdogService$b.n(o0);
                    oA2 = "Cannot get AlarmManager";
                    ((api.C3.AsyncLoggerDecorator) context).warn(oA2);
                    return i1;
                case 3:
                    context = ((api.com.adguard.android.service.WatchdogService) self).p(context);
                    l3 = api.java.lang.System.currentTimeMillis();
                    l3 = l3 + arg2;
                    ((api.android.app.AlarmManager) o2).setExactAndAllowWhileIdle(i1, l3, context);
                    iA1 = 1;
                    return iA1;
                case 4:
                    context = api.com.adguard.android.service.WatchdogService.o;
                    context = api.com.adguard.android.service.WatchdogService$b.n(context);
                    oA2 = "Cannot schedule exact alarm";
                    ((api.C3.AsyncLoggerDecorator) context).debug(oA2);
                    return i1;
            }
        }
    }

    /** v(Landroid/content/Context;)V */
    public static void v(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.service.WatchdogService$j.$allocate();
        ((api.com.adguard.android.service.WatchdogService$j) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w(Landroid/content/Context;)V */
    public static void w(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.WatchdogService) self).getThreading();
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.service.WatchdogService$k.$allocate();
        ((api.com.adguard.android.service.WatchdogService$k) o1).$init(self, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
