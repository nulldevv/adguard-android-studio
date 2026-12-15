package lowered.x1;

/** AdguardTileCoordinator.kt (x1.b) */
public final class AdguardTileCoordinator {
    /** Lx1/b$b; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object context;
    /** LT0/g; */
    public Object protectionManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** La1/a; */
    public Object settingsManager;
    /** Lm3/L; */
    public Object singleThread;
    /** Lcom/adguard/android/service/AdguardTileService; */
    public Object tileService;
    public boolean listening;
    /** LT0/i$d; */
    public Object lastState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.x1.AdguardTileCoordinator$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x1.AdguardTileCoordinator$b) o0).$init(o1);
        api.x1.AdguardTileCoordinator.i = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.x1.AdguardTileCoordinator.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.x1.AdguardTileCoordinator.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;LT0/g;LY0/c;La1/a;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object bus, Object protectionManager, Object protectionSettingsManager, Object settingsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.x1.AdguardTileCoordinator) self).context = context;
        ((api.x1.AdguardTileCoordinator) self).protectionManager = protectionManager;
        ((api.x1.AdguardTileCoordinator) self).protectionSettingsManager = protectionSettingsManager;
        ((api.x1.AdguardTileCoordinator) self).settingsManager = settingsManager;
        context = "adguard-tile";
        context = ((api.m3.Threading) threading).b(context);
        ((api.x1.AdguardTileCoordinator) self).singleThread = context;
        o5 = api.x1.AdguardTileCoordinator$a.$allocate();
        ((api.x1.AdguardTileCoordinator$a) o5).$init(self);
        context = api.T0.StateInfo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        context = api.x1.AdguardTileCoordinator.j;
        bus = "AdguardTileCoordinator initialized";
        ((api.C3.Logger) context).info(bus);
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.x1.AdguardTileCoordinator.j;
        return o0;
    }

    /** b(Lx1/b;)LT0/i$d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.x1.AdguardTileCoordinator) arg1).lastState;
        return arg1;
    }

    /** c(Lx1/b;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.x1.AdguardTileCoordinator) arg1).listening;
        return iA0;
    }

    /** d(Lx1/b;)LT0/g; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.x1.AdguardTileCoordinator) arg1).protectionManager;
        return arg1;
    }

    /** e(Lx1/b;)La1/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.x1.AdguardTileCoordinator) arg1).settingsManager;
        return arg1;
    }

    /** f(Lx1/b;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).o();
        return;
    }

    /** g(Lx1/b;LT0/i;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).p(arg2);
        return;
    }

    /** h(Lx1/b;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).w();
        return;
    }

    /** i(Lx1/b;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).x();
        return;
    }

    /** j(Lx1/b;LT0/i$d;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).lastState = arg2;
        return;
    }

    /** k(Lx1/b;Z)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).listening = arg2;
        return;
    }

    /** l(Lx1/b;Lcom/adguard/android/service/AdguardTileService;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).tileService = arg2;
        return;
    }

    /** m(Lx1/b;)V */
    public static void m(Object arg1) throws Throwable {
        ((api.x1.AdguardTileCoordinator) arg1).z();
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x1.AdguardTileCoordinator.j;
                    o1 = "VPN profile not prepared, starting via activity";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.x1.AdguardTileCoordinator) self).tileService;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.android.content.Intent.$allocate();
                    o2 = ((api.x1.AdguardTileCoordinator) self).context;
                    o3 = api.com.adguard.android.ui.activity.BackgroundLauncherActivity.class;
                    ((api.android.content.Intent) o1).$init(o2, o3);
                    o2 = "START_PROTECTION_FROM_TILE";
                    i3 = 1;
                    ((api.android.content.Intent) o1).putExtra$2(o2, i3);
                    i2 = 0x10800000;
                    ((api.android.content.Intent) o1).addFlags(i2);
                    o2 = api.k3.AndroidVersion.a;
                    i2 = ((api.k3.AndroidVersion) o2).isAndroidUOrNewer();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.x1.AdguardTileCoordinator) self).context;
                    i3 = 0;
                    o3 = null;
                    i4 = 0xc000000;
                    o1 = api.android.app.PendingIntent.getActivity(o2, i3, o1, i4);
                    api.x1.a.a(o0, o1);
                    block = 5; continue;
                case 4:
                    ((api.android.service.quicksettings.TileService) o0).startActivityAndCollapse(o1);
                case 5:
                    return;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$d.$allocate();
        ((api.x1.AdguardTileCoordinator$d) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = api.x1.AdguardTileCoordinator.j;
        o1 = "Application is not configured, navigating to splash activity";
        ((api.C3.Logger) o0).info(o1);
        o2 = api.g5.Navigation.a;
        o3 = ((api.x1.AdguardTileCoordinator) self).context;
        i9 = 60;
        i10 = 0;
        o10 = null;
        o4 = api.com.adguard.android.ui.activity.SplashActivity.class;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        api.g5.Navigation.x(o2, o3, o4, o5, o6, o7, i8, i9, o10);
        return;
    }

    /** p(LT0/i;)V */
    public static void p(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$e.$allocate();
        ((api.x1.AdguardTileCoordinator$e) o1).$init(stateInfo, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Lcom/adguard/android/service/AdguardTileService;)V */
    public static void q(Object self, Object service) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "service";
        api.kotlin.jvm.internal.Intrinsics.g(service, o0);
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$f.$allocate();
        ((api.x1.AdguardTileCoordinator$f) o1).$init(self, service);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$g.$allocate();
        ((api.x1.AdguardTileCoordinator$g) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$h.$allocate();
        ((api.x1.AdguardTileCoordinator$h) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$i.$allocate();
        ((api.x1.AdguardTileCoordinator$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$j.$allocate();
        ((api.x1.AdguardTileCoordinator$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.x1.AdguardTileCoordinator) self).singleThread;
        o1 = api.x1.AdguardTileCoordinator$k.e;
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x1.AdguardTileCoordinator) self).tileService;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.service.quicksettings.TileService) o0).getQsTile();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = ((api.android.service.quicksettings.Tile) o0).getState();
                    o2 = ((api.x1.AdguardTileCoordinator) self).protectionManager;
                    o2 = ((api.T0.ProtectionManager) o2).s0();
                    o2 = ((api.T0.StateInfo) o2).f();
                    i2 = ((api.x1.AdguardTileCoordinator) self).y(o2);
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    ((api.android.service.quicksettings.Tile) o0).setState(i2);
                    o3 = api.x1.AdguardTileCoordinator.j;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Tile state: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = " -> ";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o3).info(o1);
                    o1 = ((api.x1.AdguardTileCoordinator) self).context;
                    i2 = api.e.e.J;
                    o1 = api.android.graphics.drawable.Icon.createWithResource$2(o1, i2);
                    ((api.android.service.quicksettings.Tile) o0).setIcon(o1);
                    ((api.android.service.quicksettings.Tile) o0).updateTile();
                case 7:
                    return;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.content.ComponentName.$allocate();
                        o1 = ((api.x1.AdguardTileCoordinator) self).context;
                        o2 = api.com.adguard.android.service.AdguardTileService.class;
                        ((api.android.content.ComponentName) o0).$init(o1, o2);
                        o1 = ((api.x1.AdguardTileCoordinator) self).context;
                        api.android.service.quicksettings.TileService.requestListeningState(o1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.x1.AdguardTileCoordinator.j;
                    o2 = "Failed to request tile listening state";
                    ((api.C3.Logger) o1).warn(o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** y(LT0/i$d;)I */
    public static int y(Object self, Object protectionState) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x1.AdguardTileCoordinator$c.a;
                    iA1 = ((api.java.lang.Enum) protectionState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 2;
                    i1 = 1;
                    if (iA1 == i1) { block = 9; continue; }
                case 1:
                    if (iA1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    protectionState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) protectionState).$init();
                    throw (Throwable) protectionState;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x1.AdguardTileCoordinator.j;
                    o1 = "User starting protection via tile";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = ((api.x1.AdguardTileCoordinator) self).protectionSettingsManager;
                    o1 = ((api.Y0.ProtectionSettingsManager) o1).w3();
                    o2 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (o1 != o2) { block = 3; continue; }
                case 1:
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o2 = ((api.x1.AdguardTileCoordinator) self).context;
                    i1 = ((api.com.adguard.android.service.vpn.LocalVpnService$a) o1).o(o2);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.x1.AdguardTileCoordinator) self).A();
                    block = 4; continue;
                case 3:
                    o1 = "Starting protection directly";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.x1.AdguardTileCoordinator) self).protectionManager;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    api.T0.ProtectionStarter$a.a(o0, o2, i1, o2);
                case 4:
                    return;
            }
        }
    }
}
