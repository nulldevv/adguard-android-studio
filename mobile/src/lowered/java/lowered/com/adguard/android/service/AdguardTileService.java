package lowered.com.adguard.android.service;

/** AdguardTileService.kt (com.adguard.android.service.AdguardTileService) */
public final class AdguardTileService {
    /** Lcom/adguard/android/service/AdguardTileService$a; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Le7/g; */
    public Object coordinator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.AdguardTileService$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.AdguardTileService$a) o0).$init(o1);
        api.com.adguard.android.service.AdguardTileService.i = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.service.AdguardTileService.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.service.AdguardTileService.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.android.service.quicksettings.TileService) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.service.AdguardTileService$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.AdguardTileService$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.service.AdguardTileService) self).coordinator = o0;
        return;
    }

    /** a(Lcom/adguard/android/service/AdguardTileService;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.android.service.AdguardTileService.c(arg1);
        return;
    }

    /** c(Lcom/adguard/android/service/AdguardTileService;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.com.adguard.android.service.AdguardTileService) arg1).getCoordinator();
        ((api.x1.AdguardTileCoordinator) arg1).n();
        return;
    }

    /** b()Lx1/b; */
    public static Object getCoordinator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).coordinator;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x1.AdguardTileCoordinator.class);
        return o0;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object intent) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        intent = ((api.android.service.quicksettings.TileService) self).$parent$onBind(intent);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    intent = null;
                case 3:
                    return intent;
            }
        }
    }

    /** onClick()V */
    public static void onClick(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.service.quicksettings.TileService) self).isLocked();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.w1.a.$allocate();
                    ((api.w1.a) o0).$init(self);
                    ((api.android.service.quicksettings.TileService) self).unlockAndRun(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
                    ((api.x1.AdguardTileCoordinator) o0).n();
                case 3:
                    return;
            }
        }
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.adguard.android.service.AdguardTileService.j;
        o1 = "Adguard tile is creating...";
        ((api.C3.Logger) o0).info(o1);
        ((api.android.app.Service) self).$parent$onCreate();
        o0 = api.W3.Respawner.a;
        o1 = ((api.android.content.Context) self).getApplicationContext();
        o2 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o1 = api.G2.ContextExtensions.a(o1);
        ((api.W3.Respawner) o0).g(o1);
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
        ((api.x1.AdguardTileCoordinator) o0).q(self);
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.service.AdguardTileService.j;
        o1 = "Adguard tile is destroying...";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
        ((api.x1.AdguardTileCoordinator) o0).r();
        ((api.android.service.quicksettings.TileService) self).$parent$onDestroy();
        return;
    }

    /** onStartListening()V */
    public static void onStartListening(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
        ((api.x1.AdguardTileCoordinator) o0).s();
        return;
    }

    /** onStopListening()V */
    public static void onStopListening(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
        ((api.x1.AdguardTileCoordinator) o0).t();
        return;
    }

    /** onTileAdded()V */
    public static void onTileAdded(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
        ((api.x1.AdguardTileCoordinator) o0).u();
        return;
    }

    /** onTileRemoved()V */
    public static void onTileRemoved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.AdguardTileService) self).getCoordinator();
        ((api.x1.AdguardTileCoordinator) o0).v();
        return;
    }
}
