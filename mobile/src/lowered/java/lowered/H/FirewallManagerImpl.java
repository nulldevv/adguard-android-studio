package lowered.H;

/** FirewallManagerImpl.kt (H.y) */
public final class FirewallManagerImpl {
    /** LH/y$d; */
    public static Object w;
    /** LC3/n; */
    public static Object x;
    /** LE1/v; */
    public Object storage;
    /** LF3/h; */
    public Object connectivityStateProvider;
    /** LG3/a; */
    public Object deviceScreenManager;
    /** LG0/c; */
    public Object notificationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LQ0/a; */
    public Object processManager;
    /** Lx5/n; */
    public Object iconCache;
    /** Lm3/e; */
    public Object bus;
    /** Ly2/j; */
    public Object notificationIntentFactory;
    /** Lm3/N; */
    public Object threading;
    /** Ljava/lang/Object; */
    public Object globalRuleSync;
    /** Lm3/L; */
    public Object singleThreadForAppRules;
    /** Lm3/L; */
    public Object singleThreadForNotificationRules;
    /** Ljava/util/HashMap; */
    public Object notificationParamsWithIds;
    /** Lm3/L; */
    public Object notificationsExecutor;
    /** LH/y$g; */
    public Object temporaryAllowedApps;
    /** Lj3/a; */
    public Object appRules;
    /** Lj3/a; */
    public Object notificationRules;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object networkActivityEvents;
    /** Lj3/a; */
    public Object usagePermissionCacheBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H.FirewallManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H.FirewallManagerImpl$d) o0).$init(o1);
        api.H.FirewallManagerImpl.w = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.H.FirewallManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.H.FirewallManagerImpl.x = o0;
        return;
    }

    /** <init>(LE1/v;LF3/h;LG3/a;LG0/c;Lh/d;LQ0/a;Lx5/n;Lm3/e;Ly2/j;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object connectivityStateProvider, Object deviceScreenManager, Object notificationManager, Object appsProvider, Object processManager, Object iconCache, Object bus, Object notificationIntentFactory, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        long l4 = 0L;
        o0 = self;
        o1 = storage;
        o2 = connectivityStateProvider;
        o3 = deviceScreenManager;
        o4 = notificationManager;
        o5 = appsProvider;
        o6 = processManager;
        o7 = iconCache;
        o8 = bus;
        o9 = notificationIntentFactory;
        o10 = threading;
        o11 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o11);
        o11 = "connectivityStateProvider";
        api.kotlin.jvm.internal.Intrinsics.g(connectivityStateProvider, o11);
        o11 = "deviceScreenManager";
        api.kotlin.jvm.internal.Intrinsics.g(deviceScreenManager, o11);
        o11 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o11);
        o11 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o11);
        o11 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o11);
        o11 = "iconCache";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o11);
        o11 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o11);
        o11 = "notificationIntentFactory";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o11);
        o11 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o11);
        ((api.java.lang.Object) self).$init();
        ((api.H.FirewallManagerImpl) o0).storage = o1;
        ((api.H.FirewallManagerImpl) o0).connectivityStateProvider = o2;
        ((api.H.FirewallManagerImpl) o0).deviceScreenManager = o3;
        ((api.H.FirewallManagerImpl) o0).notificationManager = o4;
        ((api.H.FirewallManagerImpl) o0).appsProvider = o5;
        ((api.H.FirewallManagerImpl) o0).processManager = o6;
        ((api.H.FirewallManagerImpl) o0).iconCache = o7;
        ((api.H.FirewallManagerImpl) o0).bus = o8;
        ((api.H.FirewallManagerImpl) o0).notificationIntentFactory = o9;
        ((api.H.FirewallManagerImpl) o0).threading = o10;
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.H.FirewallManagerImpl) o0).globalRuleSync = o1;
        o1 = "firewall-manager-app-rules";
        o1 = ((api.m3.Threading) o10).b(o1);
        ((api.H.FirewallManagerImpl) o0).singleThreadForAppRules = o1;
        o2 = "firewall-manager-notification-rules";
        o2 = ((api.m3.Threading) o10).b(o2);
        ((api.H.FirewallManagerImpl) o0).singleThreadForNotificationRules = o2;
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init();
        ((api.H.FirewallManagerImpl) o0).notificationParamsWithIds = o2;
        o2 = "firewall-notifications";
        o2 = ((api.m3.Threading) o10).b(o2);
        ((api.H.FirewallManagerImpl) o0).notificationsExecutor = o2;
        o2 = api.H.FirewallManagerImpl$g.$allocate();
        ((api.H.FirewallManagerImpl$g) o2).$init(self);
        ((api.H.FirewallManagerImpl) o0).temporaryAllowedApps = o2;
        o2 = api.j3.CacheBox.$allocate();
        o3 = api.j3.CacheExpire$b.b;
        o4 = api.H.FirewallManagerImpl$j.$allocate();
        ((api.H.FirewallManagerImpl$j) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i9 = 0;
        o9 = null;
        storage = o2;
        connectivityStateProvider = o3;
        iA3 = i7;
        iA4 = i9;
        appsProvider = o4;
        iA6 = i5;
        iconCache = o6;
        ((api.j3.CacheBox) storage).$init(connectivityStateProvider, iA3, iA4, appsProvider, iA6, iconCache);
        ((api.H.FirewallManagerImpl) o0).appRules = o2;
        o2 = api.j3.CacheBox.$allocate();
        o4 = api.H.FirewallManagerImpl$w.$allocate();
        ((api.H.FirewallManagerImpl$w) o4).$init(self);
        storage = o2;
        appsProvider = o4;
        ((api.j3.CacheBox) storage).$init(connectivityStateProvider, iA3, iA4, appsProvider, iA6, iconCache);
        ((api.H.FirewallManagerImpl) o0).notificationRules = o2;
        o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
        ((api.H.FirewallManagerImpl) o0).networkActivityEvents = o2;
        o2 = api.j3.CacheBox.$allocate();
        o3 = api.j3.CacheExpire$a.$allocate();
        l4 = 5000L;
        ((api.j3.CacheExpire$a) o3).$init(l4);
        o4 = api.H.FirewallManagerImpl$N.$allocate();
        ((api.H.FirewallManagerImpl$N) o4).$init(self);
        i5 = 4;
        storage = o2;
        connectivityStateProvider = o3;
        appsProvider = o4;
        iA6 = i5;
        ((api.j3.CacheBox) storage).$init(connectivityStateProvider, iA3, iA4, appsProvider, iA6, iconCache);
        ((api.H.FirewallManagerImpl) o0).usagePermissionCacheBox = o2;
        o2 = api.H.FirewallManagerImpl$a.$allocate();
        ((api.H.FirewallManagerImpl$a) o2).$init(self);
        o3 = api.T0.StateInfo.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 1;
        storage = bus;
        connectivityStateProvider = o3;
        iA3 = i4;
        iA4 = i5;
        iA5 = i6;
        processManager = o2;
        ((api.m3.Bus$e) storage).b(connectivityStateProvider, iA3, iA4, iA5, processManager);
        o2 = api.H.FirewallManagerImpl$b.$allocate();
        ((api.H.FirewallManagerImpl$b) o2).$init(self);
        o3 = api.h.AppsProvider$e.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        connectivityStateProvider = o3;
        processManager = o2;
        ((api.m3.Bus$e) storage).b(connectivityStateProvider, iA3, iA4, iA5, processManager);
        o2 = api.H.FirewallManagerImpl$c.$allocate();
        ((api.H.FirewallManagerImpl$c) o2).$init(self);
        ((api.m3.WorkExecutor$P) o1).d(o2);
        o1 = api.H.FirewallManagerImpl.x;
        o2 = "Firewall manager is initialized";
        ((api.C3.Logger) o1).info(o2);
        return;
    }

    /** A5(LH/y;)Ljava/util/List; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).getFirewallNotificationRules();
        return arg1;
    }

    /** Ab(LH/y;LH/w;)Z */
    public static int Ab(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.H.FirewallManagerImpl) arg1).Ub(arg2);
        return iA0;
    }

    /** Bb(LH/y;)V */
    public static void Bb(Object arg1) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).Vb();
        return;
    }

    /** C7(LH/y;)Ly2/j; */
    public static Object C7(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).notificationIntentFactory;
        return arg1;
    }

    /** Cb(LH/y;Lh/d$e;)V */
    public static void Cb(Object arg1, Object arg2) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).Wb(arg2);
        return;
    }

    /** D(LH/y;IZ)V */
    public static void D(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).Kb(arg2, arg3);
        return;
    }

    /** Db(LH/y;LT0/i;)V */
    public static void Db(Object arg1, Object arg2) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).Xb(arg2);
        return;
    }

    /** Eb(LH/y;Ljava/util/List;)V */
    public static void Eb(Object arg1, Object arg2) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).setCustomFirewallRules(arg2);
        return;
    }

    /** Fb(LH/y;Ljava/util/List;)V */
    public static void Fb(Object arg1, Object arg2) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).setFirewallNotificationRules(arg2);
        return;
    }

    /** Gb(LH/y;LH/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object Gb(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).fc(arg2, arg3, arg4);
        return arg1;
    }

    /** K1(LH/y;)Lj3/a; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).appRules;
        return arg1;
    }

    /** N6(LH/y;)Lx5/n; */
    public static Object N6(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).iconCache;
        return arg1;
    }

    /** O2()LH/y$d; */
    public static Object O2() throws Throwable {
        Object o0 = null;
        o0 = api.H.FirewallManagerImpl.w;
        return o0;
    }

    /** R0(LH/y;)Ljava/util/Map; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).Lb();
        return arg1;
    }

    /** S2(LH/y;)Ljava/util/List; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).getCustomFirewallRules();
        return arg1;
    }

    /** T9(LH/y;)LG0/c; */
    public static Object T9(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** U0(LH/y;)Ljava/util/Map; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).Mb();
        return arg1;
    }

    /** Wb(Lh/d$e;)V */
    public static void Wb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.H.FirewallManagerImpl.x;
        o0 = "\'Apps list changed\' event received";
        ((api.C3.Logger) arg1).debug(o0);
        arg1 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o0 = api.H.FirewallManagerImpl$x.$allocate();
        ((api.H.FirewallManagerImpl$x) o0).$init(self);
        ((api.m3.WorkExecutor$P) arg1).d(o0);
        return;
    }

    /** Xb(LT0/i;)V */
    public static void Xb(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.H.FirewallManagerImpl$y.$allocate();
        ((api.H.FirewallManagerImpl$y) o1).$init(self, stateInfo);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** c2(LH/y;)Lh/d; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** e2(LH/y;)Lm3/e; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).bus;
        return arg1;
    }

    /** fa(LH/y;)Ljava/util/HashMap; */
    public static Object fa(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).notificationParamsWithIds;
        return arg1;
    }

    /** o7()LC3/n; */
    public static Object o7() throws Throwable {
        Object o0 = null;
        o0 = api.H.FirewallManagerImpl.x;
        return o0;
    }

    /** s6(LH/y;)LH/B; */
    public static Object s6(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).getGlobalRule();
        return arg1;
    }

    /** wb(LH/y;)Lj3/a; */
    public static Object wb(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).notificationRules;
        return arg1;
    }

    /** xb(LH/y;)LQ0/a; */
    public static Object xb(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).processManager;
        return arg1;
    }

    /** yb(LH/y;)LE1/v; */
    public static Object yb(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).storage;
        return arg1;
    }

    /** z(LH/y;ILH/u;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.H.FirewallManagerImpl) arg1).Hb(arg2, arg3);
        return;
    }

    /** zb(LH/y;)Lm3/N; */
    public static Object zb(Object arg1) throws Throwable {
        arg1 = ((api.H.FirewallManagerImpl) arg1).threading;
        return arg1;
    }

    /** D2()Z */
    public static int getNotificationsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).D2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** D5(Ljava/lang/String;I)V */
    public static void D5(Object self, Object packageName, int uid) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.H.FirewallManagerImpl) self).temporaryAllowedApps;
        ((api.H.FirewallManagerImpl$g) o0).b(packageName, uid);
        ((api.H.FirewallManagerImpl) self).P7(uid);
        return;
    }

    /** D9()Z */
    public static int getCellularInternetAccessAllowedWhenDeviceScreenTurnedOff(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).storage;
                        o1 = ((api.E1.FirewallSettingsStorage) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.GlobalFirewallRule) o1).b();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getDefaultGlobalRule();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** F8()Ljava/util/Map; */
    public static Object F8(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).networkActivityEvents;
        o0 = api.f7.L.u(o0);
        return o0;
    }

    /** G2()Z */
    public static int getEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).G2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** H6()Ljava/util/Map; */
    public static Object H6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForNotificationRules;
        o1 = api.H.FirewallManagerImpl$B.$allocate();
        ((api.H.FirewallManagerImpl$B) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** Hb(ILH/u;)V */
    public static void Hb(Object self, int arg1, Object firewallRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl.S2(self);
                    o0 = api.f7.q.b1(o0);
                    o1 = ((api.H.FirewallManagerImpl) self).appsProvider;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.AppsProvider) o1).w(i2);
                    o2 = api.java.lang.Integer.valueOf(arg1);
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    firewallRule = api.H.FirewallManagerImpl.x;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", cannot update custom firewall rules list";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) firewallRule).debug(oA1);
                    return;
                case 2:
                    oA1 = api.z1.PersistentCustomFirewallRuleBundle.$allocate();
                    o4 = ((api.z1.PersistentCustomFirewallRuleBundle) firewallRule).getInternetOnCellularIsAllowed();
                    o5 = ((api.z1.PersistentCustomFirewallRuleBundle) firewallRule).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    o6 = ((api.z1.PersistentCustomFirewallRuleBundle) firewallRule).getInternetOnWiFiIsAllowed();
                    o7 = ((api.z1.PersistentCustomFirewallRuleBundle) firewallRule).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    o8 = ((api.z1.PersistentCustomFirewallRuleBundle) firewallRule).getInternetRoamingState();
                    o2 = oA1;
                    ((api.z1.PersistentCustomFirewallRuleBundle) o2).$init(o3, o4, o5, o6, o7, o8);
                    ((api.java.util.List) o0).add(oA1);
                    api.H.FirewallManagerImpl.Eb(self, o0);
                    return;
            }
        }
    }

    /** Ib(ILH/u;)V */
    public static void Ib(Object self, int uid, Object firewallRule) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "firewallRule";
        api.kotlin.jvm.internal.Intrinsics.g(firewallRule, o0);
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$i.$allocate();
        ((api.H.FirewallManagerImpl$i) o1).$init(self, uid, firewallRule);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) oA1).c();
        return;
    }

    /** J8(I)Z */
    public static int J8(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl$s.e;
                    oA1 = ((api.H.FirewallManagerImpl) self).Pb(uid, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                    uid = ((api.H.GlobalFirewallRule) oA1).c();
                case 3:
                    return uid;
            }
        }
    }

    /** Jb(LX/a;)V */
    public static void Jb(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.X.FirewallSettingsImpExData) params).getEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.FirewallManagerImpl) self).getEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.H.FirewallManagerImpl) self).setEnabled(i0);
                case 3:
                    o0 = ((api.X.FirewallSettingsImpExData) params).getGlobalRuleEnabled();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.FirewallManagerImpl) self).getGlobalRuleEnabled();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.H.FirewallManagerImpl) self).setGlobalRuleEnabled(i0);
                case 6:
                    o0 = ((api.X.FirewallSettingsImpExData) params).getCustomRulesEnabled();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.FirewallManagerImpl) self).getCustomRulesEnabled();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.H.FirewallManagerImpl) self).setCustomRulesEnabled(i0);
                case 9:
                    o0 = ((api.X.FirewallSettingsImpExData) params).getNotificationsEnabled();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.FirewallManagerImpl) self).getNotificationsEnabled();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.H.FirewallManagerImpl) self).setNotificationsEnabled(i0);
                case 12:
                    o0 = ((api.X.FirewallSettingsImpExData) params).getGlobalRule();
                    if (o0 == null) { block = 17; continue; }
                case 13:
                    o1 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o1);
                case 14:
                    try {
                        o2 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                        i3 = ((api.H.GlobalFirewallRule) o0).a();
                        ((api.H.GlobalFirewallRule) o2).f(i3);
                        i3 = ((api.H.GlobalFirewallRule) o0).b();
                        ((api.H.GlobalFirewallRule) o2).g(i3);
                        i3 = ((api.H.GlobalFirewallRule) o0).c();
                        ((api.H.GlobalFirewallRule) o2).h(i3);
                        i3 = ((api.H.GlobalFirewallRule) o0).d();
                        ((api.H.GlobalFirewallRule) o2).i(i3);
                        i0 = ((api.H.GlobalFirewallRule) o0).e();
                        ((api.H.GlobalFirewallRule) o2).j(i0);
                        ((api.H.FirewallManagerImpl) self).setGlobalRule(o2);
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    bridge.Runtime.unlock(o1);
                    block = 17; continue;
                case 16:
                    params = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) params;
                case 17:
                    o0 = ((api.X.FirewallSettingsImpExData) params).getCustomRules();
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o1 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
                    o2 = api.H.FirewallManagerImpl$k.$allocate();
                    ((api.H.FirewallManagerImpl$k) o2).$init(self, o0);
                    o0 = api.m3.WorkExecutor$Q.a(o1, o2);
                    ((api.m3.Future) o0).c();
                case 19:
                    params = ((api.X.FirewallSettingsImpExData) params).getFirewallNotificationRules();
                    if (params == null) { block = 21; continue; }
                case 20:
                    o0 = ((api.H.FirewallManagerImpl) self).singleThreadForNotificationRules;
                    o1 = api.H.FirewallManagerImpl$l.$allocate();
                    ((api.H.FirewallManagerImpl$l) o1).$init(self, params);
                    params = api.m3.WorkExecutor$Q.a(o0, o1);
                    ((api.m3.Future) params).c();
                case 21:
                    return;
            }
        }
    }

    /** Kb(IZ)V */
    public static void Kb(Object self, int arg1, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA2 = api.H.FirewallManagerImpl.x;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to find installed app for uid ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) oA2).debug(oA1);
                    return;
                case 2:
                    oA1 = api.H.FirewallManagerImpl.A5(self);
                    oA1 = api.f7.q.b1(oA1);
                    o1 = ((api.java.lang.Iterable) oA1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z1.PersistedFirewallNotificationRule.class);
                    o3 = ((api.z1.PersistedFirewallNotificationRule) o3).getPackageNames();
                    o3 = api.f7.q.d1(o3);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o4).next();
                    i5 = ((api.java.util.Set) o3).contains(o5);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.z1.PersistedFirewallNotificationRule.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.z1.PersistedFirewallNotificationRule) o2).setNotificationEnabled(enabled);
                    block = 12; continue;
                case 11:
                    o1 = api.z1.PersistedFirewallNotificationRule.$allocate();
                    ((api.z1.PersistedFirewallNotificationRule) o1).$init(o0, enabled);
                    ((api.java.util.List) oA1).add(o1);
                case 12:
                    api.H.FirewallManagerImpl.Fb(self, oA1);
                    oA1 = ((api.H.FirewallManagerImpl) self).notificationRules;
                    ((api.j3.CacheBox) oA1).g();
                    return;
            }
        }
    }

    /** L5()V */
    public static void L5(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).networkActivityEvents;
        ((api.java.util.concurrent.ConcurrentHashMap) o0).clear();
        return;
    }

    /** Lb()Ljava/util/Map; */
    public static Object Lb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).getCustomFirewallRules();
                    o1 = self;
                    o2 = ((api.H.FirewallManagerImpl) o1).appsProvider;
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.AppsProvider) o2).w(i3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.java.util.Map) o2).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i6 = 10;
                    if (i5 == 0) { block = 6; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o5).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    o8 = api.java.util.ArrayList.$allocate();
                    i6 = api.f7.q.x(o5, i6);
                    ((api.java.util.ArrayList) o8).$init(i6);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o9 = api.java.lang.Integer.valueOf(i7);
                    o6 = api.e7.Tuples$t.a(o6, o9);
                    ((api.java.util.Collection) o8).add(o6);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o3, o8);
                    block = 1; continue;
                case 6:
                    o3 = api.f7.L.s(o3);
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o0).hasNext();
                    if (i7 == 0) { block = 12; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o0).next();
                    o7 = bridge.Runtime.cast(o7, api.z1.PersistentCustomFirewallRuleBundle.class);
                    o8 = ((api.z1.PersistentCustomFirewallRuleBundle) o7).getPackageNames();
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = api.f7.q.x(o8, i6);
                    ((api.java.util.ArrayList) o9).$init(i10);
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 9:
                    i10 = ((api.java.util.Iterator) o8).hasNext();
                    if (i10 == 0) { block = 11; continue; }
                case 10:
                    o10 = ((api.java.util.Iterator) o8).next();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    o10 = api.e7.Tuples$t.a(o10, o7);
                    ((api.java.util.Collection) o9).add(o10);
                    block = 9; continue;
                case 11:
                    api.f7.q.C(o5, o9);
                    block = 7; continue;
                case 12:
                    o0 = ((api.java.lang.Iterable) o5).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.e7.Tuples$n.class);
                    o6 = ((api.e7.Tuples$n) o5).a();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o5 = ((api.e7.Tuples$n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentCustomFirewallRuleBundle.class);
                    o7 = ((api.java.util.Map) o3).get(o6);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    o8 = ", cannot assemble custom firewall rule bundle";
                    if (o7 == null) { block = 19; continue; }
                case 15:
                    i10 = ((api.java.lang.Integer) o7).intValue();
                    o6 = ((api.java.util.HashMap) o4).get(o7);
                    if (o6 != null) { block = 13; continue; }
                case 16:
                    o6 = ((api.java.util.Map) o2).get(o7);
                    o11 = o6;
                    o11 = bridge.Runtime.cast(o11, api.java.util.List.class);
                    if (o11 != null) { block = 18; continue; }
                case 17:
                    o5 = api.H.FirewallManagerImpl.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i10);
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o5).debug(o6);
                    block = 13; continue;
                case 18:
                    o6 = api.H.CustomFirewallRuleBundle.$allocate();
                    o12 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getInternetOnCellularIsAllowed();
                    o13 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    o14 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getInternetOnWiFiIsAllowed();
                    o15 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    o16 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getInternetRoamingState();
                    o9 = o6;
                    ((api.H.CustomFirewallRuleBundle) o9).$init(i10, o11, o12, o13, o14, o15, o16);
                    ((api.java.util.Map) o4).put(o7, o6);
                    block = 13; continue;
                case 19:
                    o5 = api.H.FirewallManagerImpl.x;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o9 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o7).append(o9);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o5).debug(o6);
                    block = 13; continue;
                case 20:
                    return o4;
            }
        }
    }

    /** M6(IZ)Lm3/s; */
    public static Object M6(Object self, int uid, int enabled) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForNotificationRules;
        o1 = api.H.FirewallManagerImpl$H.$allocate();
        ((api.H.FirewallManagerImpl$H) o1).$init(self, uid, enabled);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** Mb()Ljava/util/Map; */
    public static Object Mb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).getFirewallNotificationRules();
                    o1 = ((api.H.FirewallManagerImpl) self).appsProvider;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.AppsProvider) o1).w(i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.util.Map) o1).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 10;
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o4).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o7 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o7).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o8 = api.java.lang.Integer.valueOf(i6);
                    o5 = api.e7.Tuples$t.a(o5, o8);
                    ((api.java.util.Collection) o7).add(o5);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o2, o7);
                    block = 1; continue;
                case 6:
                    o2 = api.f7.L.s(o2);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.z1.PersistedFirewallNotificationRule.class);
                    o7 = ((api.z1.PersistedFirewallNotificationRule) o6).getPackageNames();
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = api.f7.q.x(o7, i5);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 9:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 11; continue; }
                case 10:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o9 = api.e7.Tuples$t.a(o9, o6);
                    ((api.java.util.Collection) o8).add(o9);
                    block = 9; continue;
                case 11:
                    api.f7.q.C(o4, o8);
                    block = 7; continue;
                case 12:
                    o0 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o4 = ((api.e7.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.z1.PersistedFirewallNotificationRule.class);
                    o6 = ((api.java.util.Map) o2).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    o7 = ", cannot assemble firewall notification rules";
                    if (o6 == null) { block = 19; continue; }
                case 15:
                    i5 = ((api.java.lang.Integer) o6).intValue();
                    o8 = ((api.java.util.HashMap) o3).get(o6);
                    if (o8 != null) { block = 13; continue; }
                case 16:
                    o8 = ((api.java.util.Map) o1).get(o6);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    if (o8 != null) { block = 18; continue; }
                case 17:
                    o4 = api.H.FirewallManagerImpl.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o4).debug(o5);
                    block = 13; continue;
                case 18:
                    o7 = api.H.FirewallNotificationRule.$allocate();
                    i4 = ((api.z1.PersistedFirewallNotificationRule) o4).getNotificationEnabled();
                    ((api.H.FirewallNotificationRule) o7).$init(i5, o8, i4);
                    ((api.java.util.Map) o3).put(o6, o7);
                    block = 13; continue;
                case 19:
                    o4 = api.H.FirewallManagerImpl.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o4).debug(o5);
                    block = 13; continue;
                case 20:
                    return o3;
            }
        }
    }

    /** N4(I)Z */
    public static int N4(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl$o.e;
                    oA1 = ((api.H.FirewallManagerImpl) self).Pb(uid, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                    uid = ((api.H.GlobalFirewallRule) oA1).a();
                case 3:
                    return uid;
            }
        }
    }

    /** N5(Z)V */
    public static void setRoamingInternetState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                        ((api.H.GlobalFirewallRule) o1).j(arg1);
                        ((api.H.FirewallManagerImpl) self).setGlobalRule(o1);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Nb(I)Le7/n; */
    public static Object Nb(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H.FirewallManagerImpl) self).getEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.H.FirewallManagerImpl) self).usagePermissionCacheBox;
                    o0 = ((api.j3.CacheBox) o0).b();
                    o2 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.H.FirewallManagerImpl) self).temporaryAllowedApps;
                    i0 = ((api.H.FirewallManagerImpl$g) o0).d(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.H.FirewallManagerImpl.x;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "App with uid ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = " is temporary allowed";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(oA1);
                    return o1;
                case 5:
                    o0 = ((api.H.FirewallManagerImpl) self).connectivityStateProvider;
                    o0 = ((api.F3.ConnectivityStateProvider) o0).a();
                    o4 = ((api.F3.ConnectivityState$f) o0).b();
                    i5 = ((api.F3.ConnectivityState$f) o0).c();
                    o0 = ((api.H.FirewallManagerImpl) self).deviceScreenManager;
                    i0 = ((api.G3.DeviceScreenStateAssistant) o0).getScreenTurnedOn();
                    i6 = i0 ^ 1;
                    o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
                    o7 = api.H.FirewallManagerImpl$m.$allocate();
                    o1 = o7;
                    o2 = self;
                    i3 = arg1;
                    ((api.H.FirewallManagerImpl$m) o1).$init(o2, i3, o4, i5, i6);
                    oA1 = api.m3.WorkExecutor$Q.a(o0, o7);
                    oA1 = ((api.m3.Future) oA1).c();
                    oA1 = bridge.Runtime.cast(oA1, api.e7.Tuples$n.class);
                    return oA1;
                case 6:
                    return o1;
            }
        }
    }

    /** O1()Z */
    public static int getGlobalRuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).O1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** Ob()LX/a; */
    public static Object Ob(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o8 = api.X.FirewallSettingsImpExData.$allocate();
        i0 = ((api.H.FirewallManagerImpl) self).getEnabled();
        o1 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.H.FirewallManagerImpl) self).getGlobalRuleEnabled();
        o2 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.H.FirewallManagerImpl) self).getCustomRulesEnabled();
        o3 = api.java.lang.Boolean.valueOf(i0);
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        o4 = ((api.E1.FirewallSettingsStorage) o0).g3();
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        o5 = ((api.E1.FirewallSettingsStorage) o0).d3();
        i0 = ((api.H.FirewallManagerImpl) self).getNotificationsEnabled();
        o6 = api.java.lang.Boolean.valueOf(i0);
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        o7 = ((api.E1.FirewallSettingsStorage) o0).a3();
        o0 = o8;
        ((api.X.FirewallSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** P7(I)V */
    public static void P7(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.H.FirewallManagerImpl$n.$allocate();
        ((api.H.FirewallManagerImpl$n) o1).$init(self, uid);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Pb(ILkotlin/jvm/functions/Function1;)Ljava/lang/Boolean; */
    public static Object Pb(Object self, int uid, Object getter) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$q.$allocate();
        ((api.H.FirewallManagerImpl$q) o1).$init(self, uid, getter);
        oA1 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        oA1 = bridge.Runtime.cast(oA1, api.C5.OptionalHolder.class);
        oA1 = ((api.C5.OptionalHolder) oA1).a();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        return oA1;
    }

    /** Qb()Ljava/util/List; */
    public static Object getCustomFirewallRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).d3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H.FirewallManager$b.a;
                    o0 = ((api.H.FirewallManager$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** R5()Z */
    public static int getWifiInternetAccessAllowed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).storage;
                        o1 = ((api.E1.FirewallSettingsStorage) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.GlobalFirewallRule) o1).c();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getDefaultGlobalRule();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** R6(I)Z */
    public static int R6(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl$p.e;
                    oA1 = ((api.H.FirewallManagerImpl) self).Pb(uid, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                    uid = ((api.H.GlobalFirewallRule) oA1).b();
                case 3:
                    return uid;
            }
        }
    }

    /** Rb()LH/B; */
    public static Object getDefaultGlobalRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.H.FirewallManager$b.a;
        o0 = ((api.H.FirewallManager$b) o0).c();
        return o0;
    }

    /** Sb()Ljava/util/List; */
    public static Object getFirewallNotificationRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).a3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H.FirewallManager$b.a;
                    o0 = ((api.H.FirewallManager$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** T7(ILjava/lang/Boolean;)Lm3/s; */
    public static Object T7(Object self, int uid, Object allowed) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$L.$allocate();
        ((api.H.FirewallManagerImpl$L) o1).$init(self, uid, allowed);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** Ta(I)V */
    public static void Ta(Object self, int notificationId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.H.FirewallManagerImpl$z.$allocate();
        ((api.H.FirewallManagerImpl$z) o1).$init(self, notificationId);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Tb()LH/B; */
    public static Object getGlobalRule(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).g3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.FirewallManagerImpl) self).getDefaultGlobalRule();
                case 2:
                    return o0;
            }
        }
    }

    /** U3(Z)V */
    public static void setWifiInternetAccessAllowedWhenDeviceScreenTurnedOff(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                        ((api.H.GlobalFirewallRule) o1).i(arg1);
                        ((api.H.FirewallManagerImpl) self).setGlobalRule(o1);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U5(Z)V */
    public static void setCellularInternetAccessAllowedWhenDeviceScreenTurnedOff(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                        ((api.H.GlobalFirewallRule) o1).g(arg1);
                        ((api.H.FirewallManagerImpl) self).setGlobalRule(o1);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U6(ILjava/lang/Boolean;)Lm3/s; */
    public static Object U6(Object self, int uid, Object allowed) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$K.$allocate();
        ((api.H.FirewallManagerImpl$K) o1).$init(self, uid, allowed);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** Ub(LH/w;)Z */
    public static int Ub(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    iA1 = (arg1 instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = 1;
                case 20:
                    return iA1;
                case 21:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V9()Ljava/lang/Object; */
    public static Object V9(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.FirewallManagerImpl) self).Zb();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** Vb()V */
    public static void Vb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o2 = ((api.H.FirewallManagerImpl) self).getCustomFirewallRules();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                    i4 = i1;
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    i6 = 1;
                    if (i5 == 0) { block = 18; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentCustomFirewallRuleBundle.class);
                    o7 = api.H.FirewallManagerImpl$u.$allocate();
                    ((api.H.FirewallManagerImpl$u) o7).$init(o5);
                    o7 = api.x3.MapExtensions.a(o0, o7);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o8 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getPackageNames();
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Iterable.class);
                    o7 = api.f7.q.H0(o8, o7);
                    o7 = api.f7.q.c0(o7);
                    o8 = ((api.z1.PersistentCustomFirewallRuleBundle) o5).getPackageNames();
                    if (o8 != null) { block = 7; continue; }
                case 5:
                    if (o7 != null) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    if (o8 == null) { block = 17; continue; }
                case 8:
                    if (o7 != null) { block = 10; continue; }
                case 9:
                    block = 17; continue;
                case 10:
                    i9 = ((api.java.util.Collection) o8).size();
                    i10 = ((api.java.util.Collection) o7).size();
                    if (i9 == i10) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    o8 = api.f7.q.b1(o8);
                    o9 = ((api.java.util.Collection) o7).iterator();
                case 13:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 1; continue; }
                case 14:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i11 = ((api.java.util.List) o8).contains(o10);
                    if (i11 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.java.util.List) o8).remove(o10);
                    block = 13; continue;
                case 17:
                    ((api.z1.PersistentCustomFirewallRuleBundle) o5).setPackageNames(o7);
                    i4 = i6;
                    block = 1; continue;
                case 18:
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    ((api.H.FirewallManagerImpl) self).setCustomFirewallRules(o2);
                case 20:
                    o2 = ((api.H.FirewallManagerImpl) self).getFirewallNotificationRules();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 38; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.z1.PersistedFirewallNotificationRule.class);
                    o5 = api.H.FirewallManagerImpl$v.$allocate();
                    ((api.H.FirewallManagerImpl$v) o5).$init(o4);
                    o5 = api.x3.MapExtensions.a(o0, o5);
                    if (o5 != null) { block = 24; continue; }
                case 23:
                    block = 21; continue;
                case 24:
                    o7 = ((api.z1.PersistedFirewallNotificationRule) o4).getPackageNames();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Iterable.class);
                    o5 = api.f7.q.H0(o7, o5);
                    o5 = api.f7.q.c0(o5);
                    o7 = ((api.z1.PersistedFirewallNotificationRule) o4).getPackageNames();
                    if (o7 != null) { block = 27; continue; }
                case 25:
                    if (o5 != null) { block = 27; continue; }
                case 26:
                    block = 21; continue;
                case 27:
                    if (o7 == null) { block = 37; continue; }
                case 28:
                    if (o5 != null) { block = 30; continue; }
                case 29:
                    block = 37; continue;
                case 30:
                    i8 = ((api.java.util.Collection) o7).size();
                    i9 = ((api.java.util.Collection) o5).size();
                    if (i8 == i9) { block = 32; continue; }
                case 31:
                    block = 37; continue;
                case 32:
                    o7 = api.f7.q.b1(o7);
                    o8 = ((api.java.util.Collection) o5).iterator();
                case 33:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 21; continue; }
                case 34:
                    o9 = ((api.java.util.Iterator) o8).next();
                    i10 = ((api.java.util.List) o7).contains(o9);
                    if (i10 != 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    ((api.java.util.List) o7).remove(o9);
                    block = 33; continue;
                case 37:
                    ((api.z1.PersistedFirewallNotificationRule) o4).setPackageNames(o5);
                    i1 = i6;
                    block = 21; continue;
                case 38:
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    ((api.H.FirewallManagerImpl) self).setFirewallNotificationRules(o2);
                case 40:
                    return;
            }
        }
    }

    /** W8(Z)V */
    public static void setWifiInternetAccessAllowed(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                        ((api.H.GlobalFirewallRule) o1).h(arg1);
                        ((api.H.FirewallManagerImpl) self).setGlobalRule(o1);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Y2()Z */
    public static int getCustomRulesEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    o0 = ((api.E1.FirewallSettingsStorage) o0).Y2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** Yb(ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V */
    public static void Yb(Object self, int uid, Object currentNetworkType) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl$h.a;
                    i1 = ((api.java.lang.Enum) currentNetworkType).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    iA2 = 3;
                    if (i0 == iA2) { block = 6; continue; }
                case 3:
                    uid = 4;
                    if (i0 != uid) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 6:
                    currentNetworkType = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                case 7:
                    o0 = ((api.H.FirewallManagerImpl) self).networkActivityEvents;
                    o1 = api.H.NetworkActivityEvent.$allocate();
                    ((api.H.NetworkActivityEvent) o1).$init(uid, currentNetworkType);
                    lA1 = api.java.lang.System.currentTimeMillis();
                    oA1 = api.java.lang.Long.valueOf(lA1);
                    ((api.java.util.Map) o0).put(o1, oA1);
                    oA1 = ((api.H.FirewallManagerImpl) self).bus;
                    currentNetworkType = api.H.FirewallManager$c.a;
                    o0 = api.H.FirewallManager$c.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) oA1).a(o0, currentNetworkType);
                    return;
            }
        }
    }

    /** Z4(I)Z */
    public static int Z4(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl$r.e;
                    oA1 = ((api.H.FirewallManagerImpl) self).Pb(uid, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                    uid = ((api.H.GlobalFirewallRule) oA1).e();
                case 3:
                    return uid;
            }
        }
    }

    /** Z5(ILjava/lang/Boolean;)Lm3/s; */
    public static Object Z5(Object self, int uid, Object state) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$J.$allocate();
        ((api.H.FirewallManagerImpl$J) o1).$init(self, uid, state);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** Z6(I)LH/A; */
    public static Object Z6(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).Nb(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.e7.Tuples$n) o0).d();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.class);
                    ((api.H.FirewallManagerImpl) self).Yb(arg1, o1);
                    o0 = ((api.e7.Tuples$n) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.H.FirewallStrategies$A.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.H.FirewallManagerImpl.x;
                    o2 = ((api.H.FirewallStrategies$A) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Chosen firewall strategy for uid ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    o4 = ": \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).debug(o2);
                    i1 = (o0 instanceof api.H.FirewallStrategies$w ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.H.FirewallStrategies$w.class);
                    ((api.H.FirewallManagerImpl) self).ec(arg1, o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** Zb()V */
    public static void Zb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$D.$allocate();
        ((api.H.FirewallManagerImpl$D) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** a5()V */
    public static void a5(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    i1 = 0;
                    o1 = null;
                    ((api.E1.FirewallSettingsStorage) o0).i3(o1);
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    ((api.E1.FirewallSettingsStorage) o0).h3(o1);
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    ((api.E1.FirewallSettingsStorage) o0).f3(o1);
                    o0 = ((api.H.FirewallManagerImpl) self).storage;
                    ((api.E1.FirewallSettingsStorage) o0).e3(o1);
                    ((api.H.FirewallManagerImpl) self).Zb();
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = ((api.H.FirewallManagerImpl) self).storage;
                        ((api.E1.FirewallSettingsStorage) o2).Z2(o1);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    ((api.H.FirewallManagerImpl) self).ac();
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** ac()V */
    public static void ac(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForNotificationRules;
        o1 = api.H.FirewallManagerImpl$E.$allocate();
        ((api.H.FirewallManagerImpl$E) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** bc(Ljava/util/List;)V */
    public static void setCustomFirewallRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        ((api.E1.FirewallSettingsStorage) o0).c3(arg1);
        return;
    }

    /** cc(Ljava/util/List;)V */
    public static void setFirewallNotificationRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        ((api.E1.FirewallSettingsStorage) o0).b3(arg1);
        return;
    }

    /** da(Z)V */
    public static void setCellularInternetAccessAllowed(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                        ((api.H.GlobalFirewallRule) o1).f(arg1);
                        ((api.H.FirewallManagerImpl) self).setGlobalRule(o1);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** dc(LH/B;)V */
    public static void setGlobalRule(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        ((api.E1.FirewallSettingsStorage) o0).Z2(arg1);
        return;
    }

    /** e5(ILjava/lang/Boolean;)Lm3/s; */
    public static Object e5(Object self, int uid, Object allowed) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$F.$allocate();
        ((api.H.FirewallManagerImpl$F) o1).$init(self, uid, allowed);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** e8(Z)V */
    public static void setGlobalRuleEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FirewallSettingsStorage) o0).h3(oA1);
        return;
    }

    /** ec(ILH/w;)V */
    public static void ec(Object self, int applicationUid, Object strategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.H.FirewallManagerImpl$M.$allocate();
        ((api.H.FirewallManagerImpl$M) o1).$init(self, applicationUid, strategy);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** fc(LH/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object fc(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.aa;
                    block = 20; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.ba;
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.l.da;
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = api.e.l.ea;
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = api.e.l.fa;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA1 = api.e.l.ga;
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA1 = api.e.l.ia;
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = api.e.l.ja;
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA1 = api.e.l.ca;
                    block = 20; continue;
                case 18:
                    iA1 = (arg1 instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = api.e.l.ha;
                case 20:
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    arg1 = ((api.android.content.Context) arg2).getString(iA1, arg3);
                    arg2 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
                case 21:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** gb(I)Z */
    public static int gb(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.FirewallManagerImpl$t.e;
                    oA1 = ((api.H.FirewallManagerImpl) self).Pb(uid, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.FirewallManagerImpl) self).getGlobalRule();
                    uid = ((api.H.GlobalFirewallRule) oA1).d();
                case 3:
                    return uid;
            }
        }
    }

    /** k7(ILjava/lang/Boolean;)Lm3/s; */
    public static Object k7(Object self, int uid, Object allowed) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$G.$allocate();
        ((api.H.FirewallManagerImpl$G) o1).$init(self, uid, allowed);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** l5(I)LH/u; */
    public static Object l5(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$C.$allocate();
        ((api.H.FirewallManagerImpl$C) o1).$init(self, uid);
        oA1 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        oA1 = bridge.Runtime.cast(oA1, api.C5.OptionalHolder.class);
        oA1 = ((api.C5.OptionalHolder) oA1).a();
        oA1 = bridge.Runtime.cast(oA1, api.H.CustomFirewallRuleBundle.class);
        return oA1;
    }

    /** lb()Z */
    public static int getCellularInternetAccessAllowed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).storage;
                        o1 = ((api.E1.FirewallSettingsStorage) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.GlobalFirewallRule) o1).a();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getDefaultGlobalRule();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** m7(I)Z */
    public static int m7(Object self, int uid) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).temporaryAllowedApps;
        uid = ((api.H.FirewallManagerImpl$g) o0).d(uid);
        return uid;
    }

    /** n7(IZ)V */
    public static void n7(Object self, int uid, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForNotificationRules;
        o1 = api.H.FirewallManagerImpl$I.$allocate();
        ((api.H.FirewallManagerImpl$I) o1).$init(self, uid, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X.FirewallSettingsImpExData.class);
        ((api.H.FirewallManagerImpl) self).Jb(arg1);
        return;
    }

    /** pa(Z)V */
    public static void setNotificationsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FirewallSettingsStorage) o0).e3(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).Ob();
        return o0;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FirewallSettingsStorage) o0).i3(oA1);
        return;
    }

    /** u5()Z */
    public static int getRoamingInternetState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).storage;
                        o1 = ((api.E1.FirewallSettingsStorage) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.GlobalFirewallRule) o1).e();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getDefaultGlobalRule();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** ua(Z)V */
    public static void setCustomRulesEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FirewallSettingsStorage) o0).f3(oA1);
        return;
    }

    /** y6(ILH/u;)Ljava/lang/Object; */
    public static Object y6(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.H.FirewallManagerImpl) self).Ib(arg1, arg2);
        oA1 = api.e7.Unit.a;
        return oA1;
    }

    /** y8(I)Z */
    public static int y8(Object self, int uid) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl) self).temporaryAllowedApps;
        uid = ((api.H.FirewallManagerImpl$g) o0).e(uid);
        return uid;
    }

    /** z4()Z */
    public static int getWifiInternetAccessAllowedWhenDeviceScreenTurnedOff(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl) self).globalRuleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).storage;
                        o1 = ((api.E1.FirewallSettingsStorage) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.GlobalFirewallRule) o1).d();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.FirewallManagerImpl) self).getDefaultGlobalRule();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** z8()Ljava/util/Map; */
    public static Object z8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.FirewallManagerImpl) self).singleThreadForAppRules;
        o1 = api.H.FirewallManagerImpl$A.$allocate();
        ((api.H.FirewallManagerImpl$A) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }
}
