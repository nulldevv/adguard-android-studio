package lowered.F;

/** FirewallManagerImpl.kt (F.y) */
public final class FirewallManagerImpl {
    /** LF/y$d; */
    public static Object w;
    /** LF2/n; */
    public static Object x;
    /** Lt1/v; */
    public Object storage;
    /** LI2/h; */
    public Object connectivityStateProvider;
    /** LJ2/a; */
    public Object deviceScreenManager;
    /** LB0/c; */
    public Object notificationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LK0/a; */
    public Object processManager;
    /** Lt4/n; */
    public Object iconCache;
    /** Lp2/e; */
    public Object bus;
    /** LQ1/h; */
    public Object notificationIntentFactory;
    /** Lp2/M; */
    public Object threading;
    /** Ljava/lang/Object; */
    public Object globalRuleSync;
    /** Lp2/K; */
    public Object singleThreadForAppRules;
    /** Lp2/K; */
    public Object singleThreadForNotificationRules;
    /** Ljava/util/HashMap; */
    public Object notificationParamsWithIds;
    /** Lp2/K; */
    public Object notificationsExecutor;
    /** LF/y$g; */
    public Object temporaryAllowedApps;
    /** Lm2/a; */
    public Object appRules;
    /** Lm2/a; */
    public Object notificationRules;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object networkActivityEvents;
    /** Lm2/a; */
    public Object usagePermissionCacheBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F.FirewallManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F.FirewallManagerImpl$d) o0).$init(o1);
        api.F.FirewallManagerImpl.w = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.F.FirewallManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.F.FirewallManagerImpl.x = o0;
        return;
    }

    /** <init>(Lt1/v;LI2/h;LJ2/a;LB0/c;Lh/d;LK0/a;Lt4/n;Lp2/e;LQ1/h;Lp2/M;)V */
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
        api.kotlin.jvm.internal.Intrinsics.f(storage, o11);
        o11 = "connectivityStateProvider";
        api.kotlin.jvm.internal.Intrinsics.f(connectivityStateProvider, o11);
        o11 = "deviceScreenManager";
        api.kotlin.jvm.internal.Intrinsics.f(deviceScreenManager, o11);
        o11 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o11);
        o11 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o11);
        o11 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o11);
        o11 = "iconCache";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o11);
        o11 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o11);
        o11 = "notificationIntentFactory";
        api.kotlin.jvm.internal.Intrinsics.f(o9, o11);
        o11 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(o10, o11);
        ((api.java.lang.Object) self).$init();
        ((api.F.FirewallManagerImpl) o0).storage = o1;
        ((api.F.FirewallManagerImpl) o0).connectivityStateProvider = o2;
        ((api.F.FirewallManagerImpl) o0).deviceScreenManager = o3;
        ((api.F.FirewallManagerImpl) o0).notificationManager = o4;
        ((api.F.FirewallManagerImpl) o0).appsProvider = o5;
        ((api.F.FirewallManagerImpl) o0).processManager = o6;
        ((api.F.FirewallManagerImpl) o0).iconCache = o7;
        ((api.F.FirewallManagerImpl) o0).bus = o8;
        ((api.F.FirewallManagerImpl) o0).notificationIntentFactory = o9;
        ((api.F.FirewallManagerImpl) o0).threading = o10;
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.F.FirewallManagerImpl) o0).globalRuleSync = o1;
        o1 = "firewall-manager-app-rules";
        o1 = ((api.p2.Threading) o10).b(o1);
        ((api.F.FirewallManagerImpl) o0).singleThreadForAppRules = o1;
        o2 = "firewall-manager-notification-rules";
        o2 = ((api.p2.Threading) o10).b(o2);
        ((api.F.FirewallManagerImpl) o0).singleThreadForNotificationRules = o2;
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init();
        ((api.F.FirewallManagerImpl) o0).notificationParamsWithIds = o2;
        o2 = "firewall-notifications";
        o2 = ((api.p2.Threading) o10).b(o2);
        ((api.F.FirewallManagerImpl) o0).notificationsExecutor = o2;
        o2 = api.F.FirewallManagerImpl$g.$allocate();
        ((api.F.FirewallManagerImpl$g) o2).$init(self);
        ((api.F.FirewallManagerImpl) o0).temporaryAllowedApps = o2;
        o2 = api.m2.CacheBox.$allocate();
        o3 = api.m2.CacheExpire$b.b;
        o4 = api.F.FirewallManagerImpl$i.$allocate();
        ((api.F.FirewallManagerImpl$i) o4).$init(self);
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
        ((api.m2.CacheBox) storage).$init(connectivityStateProvider, iA3, iA4, appsProvider, iA6, iconCache);
        ((api.F.FirewallManagerImpl) o0).appRules = o2;
        o2 = api.m2.CacheBox.$allocate();
        o4 = api.F.FirewallManagerImpl$n.$allocate();
        ((api.F.FirewallManagerImpl$n) o4).$init(self);
        storage = o2;
        appsProvider = o4;
        ((api.m2.CacheBox) storage).$init(connectivityStateProvider, iA3, iA4, appsProvider, iA6, iconCache);
        ((api.F.FirewallManagerImpl) o0).notificationRules = o2;
        o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
        ((api.F.FirewallManagerImpl) o0).networkActivityEvents = o2;
        o2 = api.m2.CacheBox.$allocate();
        o3 = api.m2.CacheExpire$a.$allocate();
        l4 = 5000L;
        ((api.m2.CacheExpire$a) o3).$init(l4);
        o4 = api.F.FirewallManagerImpl$u.$allocate();
        ((api.F.FirewallManagerImpl$u) o4).$init(self);
        i5 = 4;
        storage = o2;
        connectivityStateProvider = o3;
        appsProvider = o4;
        iA6 = i5;
        ((api.m2.CacheBox) storage).$init(connectivityStateProvider, iA3, iA4, appsProvider, iA6, iconCache);
        ((api.F.FirewallManagerImpl) o0).usagePermissionCacheBox = o2;
        o2 = api.F.FirewallManagerImpl$a.$allocate();
        ((api.F.FirewallManagerImpl$a) o2).$init(self);
        o3 = api.N0.StateInfo.class;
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
        ((api.p2.Bus) storage).c(connectivityStateProvider, iA3, iA4, iA5, processManager);
        o2 = api.F.FirewallManagerImpl$b.$allocate();
        ((api.F.FirewallManagerImpl$b) o2).$init(self);
        o3 = api.h.AppsProvider$e.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        connectivityStateProvider = o3;
        processManager = o2;
        ((api.p2.Bus) storage).c(connectivityStateProvider, iA3, iA4, iA5, processManager);
        o2 = api.F.FirewallManagerImpl$c.$allocate();
        ((api.F.FirewallManagerImpl$c) o2).$init(self);
        ((api.p2.WorkExecutor$O) o1).a(o2);
        o1 = api.F.FirewallManagerImpl.x;
        o2 = "Firewall manager is initialized";
        ((api.F2.Logger) o1).info(o2);
        return;
    }

    /** B2(Lh/d$e;)V */
    public static void B2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.F.FirewallManagerImpl.x;
        o0 = "\'Apps list changed\' event received";
        ((api.F2.Logger) arg1).debug(o0);
        arg1 = ((api.F.FirewallManagerImpl) self).singleThreadForAppRules;
        o0 = api.F.FirewallManagerImpl$o.$allocate();
        ((api.F.FirewallManagerImpl$o) o0).$init(self);
        ((api.p2.WorkExecutor$O) arg1).a(o0);
        return;
    }

    /** C2(LN0/i;)V */
    public static void C2(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.F.FirewallManagerImpl$p.$allocate();
        ((api.F.FirewallManagerImpl$p) o1).$init(self, stateInfo);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** O0(LF/y;)Ljava/util/Map; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).n2();
        return arg1;
    }

    /** R1(LF/y;)Ljava/util/Map; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).o2();
        return arg1;
    }

    /** S1(LF/y;)Lm2/a; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).appRules;
        return arg1;
    }

    /** T1(LF/y;)Lh/d; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** U1(LF/y;)Lp2/e; */
    public static Object U1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).bus;
        return arg1;
    }

    /** V1()LF/y$d; */
    public static Object V1() throws Throwable {
        Object o0 = null;
        o0 = api.F.FirewallManagerImpl.w;
        return o0;
    }

    /** W1(LF/y;)Ljava/util/List; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).getFirewallNotificationRules();
        return arg1;
    }

    /** X1(LF/y;)LF/B; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).getGlobalRule();
        return arg1;
    }

    /** Y1(LF/y;)Lt4/n; */
    public static Object Y1(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).iconCache;
        return arg1;
    }

    /** Z1()LF2/n; */
    public static Object Z1() throws Throwable {
        Object o0 = null;
        o0 = api.F.FirewallManagerImpl.x;
        return o0;
    }

    /** a2(LF/y;)LQ1/h; */
    public static Object a2(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).notificationIntentFactory;
        return arg1;
    }

    /** b2(LF/y;)LB0/c; */
    public static Object b2(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).notificationManager;
        return arg1;
    }

    /** c2(LF/y;)Ljava/util/HashMap; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).notificationParamsWithIds;
        return arg1;
    }

    /** d2(LF/y;)Lm2/a; */
    public static Object d2(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).notificationRules;
        return arg1;
    }

    /** e2(LF/y;)LK0/a; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).processManager;
        return arg1;
    }

    /** f2(LF/y;)Lp2/M; */
    public static Object f2(Object arg1) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).threading;
        return arg1;
    }

    /** g2(LF/y;LF/w;)Z */
    public static int g2(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.F.FirewallManagerImpl) arg1).z2(arg2);
        return iA0;
    }

    /** h2(LF/y;)V */
    public static void h2(Object arg1) throws Throwable {
        ((api.F.FirewallManagerImpl) arg1).A2();
        return;
    }

    /** i2(LF/y;Lh/d$e;)V */
    public static void i2(Object arg1, Object arg2) throws Throwable {
        ((api.F.FirewallManagerImpl) arg1).B2(arg2);
        return;
    }

    /** j2(LF/y;LN0/i;)V */
    public static void j2(Object arg1, Object arg2) throws Throwable {
        ((api.F.FirewallManagerImpl) arg1).C2(arg2);
        return;
    }

    /** k2(LF/y;Ljava/util/List;)V */
    public static void k2(Object arg1, Object arg2) throws Throwable {
        ((api.F.FirewallManagerImpl) arg1).setFirewallNotificationRules(arg2);
        return;
    }

    /** l2(LF/y;LF/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object l2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.F.FirewallManagerImpl) arg1).I2(arg2, arg3, arg4);
        return arg1;
    }

    /** z0(LF/y;IZ)V */
    public static void z0(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.F.FirewallManagerImpl) arg1).m2(arg2, arg3);
        return;
    }

    /** A2()V */
    public static void A2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o2 = ((api.F.FirewallManagerImpl) self).getCustomFirewallRules();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                    i4 = i1;
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    i6 = 1;
                    if (i5 == 0) { block = 18; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.o1.PersistentCustomFirewallRuleBundle.class);
                    o7 = api.F.FirewallManagerImpl$l.$allocate();
                    ((api.F.FirewallManagerImpl$l) o7).$init(o5);
                    o7 = api.A2.MapExtensions.a(o0, o7);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o8 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getPackageNames();
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Iterable.class);
                    o7 = api.n6.q.H0(o8, o7);
                    o7 = api.n6.q.c0(o7);
                    o8 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getPackageNames();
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
                    o8 = api.n6.q.b1(o8);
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
                    ((api.o1.PersistentCustomFirewallRuleBundle) o5).setPackageNames(o7);
                    i4 = i6;
                    block = 1; continue;
                case 18:
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    ((api.F.FirewallManagerImpl) self).setCustomFirewallRules(o2);
                case 20:
                    o2 = ((api.F.FirewallManagerImpl) self).getFirewallNotificationRules();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 38; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.o1.PersistedFirewallNotificationRule.class);
                    o5 = api.F.FirewallManagerImpl$m.$allocate();
                    ((api.F.FirewallManagerImpl$m) o5).$init(o4);
                    o5 = api.A2.MapExtensions.a(o0, o5);
                    if (o5 != null) { block = 24; continue; }
                case 23:
                    block = 21; continue;
                case 24:
                    o7 = ((api.o1.PersistedFirewallNotificationRule) o4).getPackageNames();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Iterable.class);
                    o5 = api.n6.q.H0(o7, o5);
                    o5 = api.n6.q.c0(o5);
                    o7 = ((api.o1.PersistedFirewallNotificationRule) o4).getPackageNames();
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
                    o7 = api.n6.q.b1(o7);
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
                    ((api.o1.PersistedFirewallNotificationRule) o4).setPackageNames(o5);
                    i1 = i6;
                    block = 21; continue;
                case 38:
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    ((api.F.FirewallManagerImpl) self).setFirewallNotificationRules(o2);
                case 40:
                    return;
            }
        }
    }

    /** D2(ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V */
    public static void D2(Object self, int uid, Object currentNetworkType) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F.FirewallManagerImpl$h.a;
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
                    oA1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 6:
                    currentNetworkType = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                case 7:
                    o0 = ((api.F.FirewallManagerImpl) self).networkActivityEvents;
                    o1 = api.F.NetworkActivityEvent.$allocate();
                    ((api.F.NetworkActivityEvent) o1).$init(uid, currentNetworkType);
                    lA1 = api.java.lang.System.currentTimeMillis();
                    oA1 = api.java.lang.Long.valueOf(lA1);
                    ((api.java.util.Map) o0).put(o1, oA1);
                    oA1 = ((api.F.FirewallManagerImpl) self).bus;
                    currentNetworkType = api.F.FirewallManager$c.a;
                    o0 = api.F.FirewallManager$c.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.p2.Bus) oA1).b(o0, currentNetworkType);
                    return;
            }
        }
    }

    /** E2()Ljava/util/Map; */
    public static Object E2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.FirewallManagerImpl) self).singleThreadForNotificationRules;
        o1 = api.F.FirewallManagerImpl$r.$allocate();
        ((api.F.FirewallManagerImpl$r) o1).$init(self);
        o0 = api.p2.WorkExecutor$P.a(o0, o1);
        o0 = ((api.p2.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** F2(Ljava/util/List;)V */
    public static void setCustomFirewallRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.FirewallManagerImpl) self).storage;
        ((api.t1.FirewallSettingsStorage) o0).c(arg1);
        return;
    }

    /** G2(Ljava/util/List;)V */
    public static void setFirewallNotificationRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.FirewallManagerImpl) self).storage;
        ((api.t1.FirewallSettingsStorage) o0).b(arg1);
        return;
    }

    /** H2(ILF/w;)V */
    public static void H2(Object self, int applicationUid, Object strategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.F.FirewallManagerImpl$t.$allocate();
        ((api.F.FirewallManagerImpl$t) o1).$init(self, applicationUid, strategy);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** I1(I)V */
    public static void I1(Object self, int notificationId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.F.FirewallManagerImpl$q.$allocate();
        ((api.F.FirewallManagerImpl$q) o1).$init(self, notificationId);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** I2(LF/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object I2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.j.T;
                    block = 20; continue;
                case 2:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.j.U;
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.j.W;
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = api.e.j.X;
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = api.e.j.Y;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$q ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA1 = api.e.j.Z;
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA1 = api.e.j.b0;
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$t ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = api.e.j.c0;
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA1 = api.e.j.V;
                    block = 20; continue;
                case 18:
                    iA1 = (arg1 instanceof api.F.FirewallStrategies$r ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = api.e.j.a0;
                case 20:
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    arg1 = ((api.android.content.Context) arg2).getString(iA1, arg3);
                    arg2 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
                case 21:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** J0(Ljava/lang/String;I)V */
    public static void J0(Object self, Object packageName, int uid) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
        o0 = ((api.F.FirewallManagerImpl) self).temporaryAllowedApps;
        ((api.F.FirewallManagerImpl$g) o0).b(packageName, uid);
        ((api.F.FirewallManagerImpl) self).l1(uid);
        return;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.FirewallManagerImpl) self).q2();
        return o0;
    }

    /** a1(I)LF/A; */
    public static Object a1(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).p2(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.m6.Tuples$n) o0).d();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.class);
                    ((api.F.FirewallManagerImpl) self).D2(arg1, o1);
                    o0 = ((api.m6.Tuples$n) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.F.FirewallStrategies$A.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.F.FirewallManagerImpl.x;
                    o2 = ((api.F.FirewallStrategies$A) o0).a();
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
                    ((api.F2.Logger) o1).debug(o2);
                    i1 = (o0 instanceof api.F.FirewallStrategies$w ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.F.FirewallStrategies$w.class);
                    ((api.F.FirewallManagerImpl) self).H2(arg1, o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** c1(I)Z */
    public static int c1(Object self, int uid) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.FirewallManagerImpl) self).temporaryAllowedApps;
        uid = ((api.F.FirewallManagerImpl$g) o0).d(uid);
        return uid;
    }

    /** d1(IZ)V */
    public static void d1(Object self, int uid, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.FirewallManagerImpl) self).singleThreadForNotificationRules;
        o1 = api.F.FirewallManagerImpl$s.$allocate();
        ((api.F.FirewallManagerImpl$s) o1).$init(self, uid, enabled);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** l1(I)V */
    public static void l1(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.FirewallManagerImpl) self).notificationsExecutor;
        o1 = api.F.FirewallManagerImpl$k.$allocate();
        ((api.F.FirewallManagerImpl$k) o1).$init(self, uid);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** m2(IZ)V */
    public static void m2(Object self, int arg1, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA2 = api.F.FirewallManagerImpl.x;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to find installed app for uid ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) oA2).debug(oA1);
                    return;
                case 2:
                    oA1 = api.F.FirewallManagerImpl.W1(self);
                    oA1 = api.n6.q.b1(oA1);
                    o1 = ((api.java.lang.Iterable) oA1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.PersistedFirewallNotificationRule.class);
                    o3 = ((api.o1.PersistedFirewallNotificationRule) o3).getPackageNames();
                    o3 = api.n6.q.d1(o3);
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
                    o2 = bridge.Runtime.cast(o2, api.o1.PersistedFirewallNotificationRule.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.o1.PersistedFirewallNotificationRule) o2).setNotificationEnabled(enabled);
                    block = 12; continue;
                case 11:
                    o1 = api.o1.PersistedFirewallNotificationRule.$allocate();
                    ((api.o1.PersistedFirewallNotificationRule) o1).$init(o0, enabled);
                    ((api.java.util.List) oA1).add(o1);
                case 12:
                    api.F.FirewallManagerImpl.k2(self, oA1);
                    oA1 = ((api.F.FirewallManagerImpl) self).notificationRules;
                    ((api.m2.CacheBox) oA1).g();
                    return;
            }
        }
    }

    /** n2()Ljava/util/Map; */
    public static Object n2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).getCustomFirewallRules();
                    o1 = self;
                    o2 = ((api.F.FirewallManagerImpl) o1).appsProvider;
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
                    i6 = api.n6.q.x(o5, i6);
                    ((api.java.util.ArrayList) o8).$init(i6);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o9 = api.java.lang.Integer.valueOf(i7);
                    o6 = api.m6.Tuples$t.a(o6, o9);
                    ((api.java.util.Collection) o8).add(o6);
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o3, o8);
                    block = 1; continue;
                case 6:
                    o3 = api.n6.L.s(o3);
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
                    o7 = bridge.Runtime.cast(o7, api.o1.PersistentCustomFirewallRuleBundle.class);
                    o8 = ((api.o1.PersistentCustomFirewallRuleBundle) o7).getPackageNames();
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = api.n6.q.x(o8, i6);
                    ((api.java.util.ArrayList) o9).$init(i10);
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 9:
                    i10 = ((api.java.util.Iterator) o8).hasNext();
                    if (i10 == 0) { block = 11; continue; }
                case 10:
                    o10 = ((api.java.util.Iterator) o8).next();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    o10 = api.m6.Tuples$t.a(o10, o7);
                    ((api.java.util.Collection) o9).add(o10);
                    block = 9; continue;
                case 11:
                    api.n6.q.C(o5, o9);
                    block = 7; continue;
                case 12:
                    o0 = ((api.java.lang.Iterable) o5).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.m6.Tuples$n.class);
                    o6 = ((api.m6.Tuples$n) o5).a();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o5 = ((api.m6.Tuples$n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.o1.PersistentCustomFirewallRuleBundle.class);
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
                    o5 = api.F.FirewallManagerImpl.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i10);
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o5).debug(o6);
                    block = 13; continue;
                case 18:
                    o6 = api.F.CustomFirewallRuleBundle.$allocate();
                    o12 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getInternetOnCellularIsAllowed();
                    o13 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    o14 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getInternetOnWiFiIsAllowed();
                    o15 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    o16 = ((api.o1.PersistentCustomFirewallRuleBundle) o5).getInternetRoamingState();
                    o9 = o6;
                    ((api.F.CustomFirewallRuleBundle) o9).$init(i10, o11, o12, o13, o14, o15, o16);
                    ((api.java.util.Map) o4).put(o7, o6);
                    block = 13; continue;
                case 19:
                    o5 = api.F.FirewallManagerImpl.x;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o9 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o7).append(o9);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.Logger) o5).debug(o6);
                    block = 13; continue;
                case 20:
                    return o4;
            }
        }
    }

    /** o2()Ljava/util/Map; */
    public static Object o2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).getFirewallNotificationRules();
                    o1 = ((api.F.FirewallManagerImpl) self).appsProvider;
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
                    i5 = api.n6.q.x(o4, i5);
                    ((api.java.util.ArrayList) o7).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o8 = api.java.lang.Integer.valueOf(i6);
                    o5 = api.m6.Tuples$t.a(o5, o8);
                    ((api.java.util.Collection) o7).add(o5);
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o2, o7);
                    block = 1; continue;
                case 6:
                    o2 = api.n6.L.s(o2);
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
                    o6 = bridge.Runtime.cast(o6, api.o1.PersistedFirewallNotificationRule.class);
                    o7 = ((api.o1.PersistedFirewallNotificationRule) o6).getPackageNames();
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = api.n6.q.x(o7, i5);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 9:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 11; continue; }
                case 10:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o9 = api.m6.Tuples$t.a(o9, o6);
                    ((api.java.util.Collection) o8).add(o9);
                    block = 9; continue;
                case 11:
                    api.n6.q.C(o4, o8);
                    block = 7; continue;
                case 12:
                    o0 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.m6.Tuples$n.class);
                    o5 = ((api.m6.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o4 = ((api.m6.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.o1.PersistedFirewallNotificationRule.class);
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
                    o4 = api.F.FirewallManagerImpl.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o4).debug(o5);
                    block = 13; continue;
                case 18:
                    o7 = api.F.FirewallNotificationRule.$allocate();
                    i4 = ((api.o1.PersistedFirewallNotificationRule) o4).getNotificationEnabled();
                    ((api.F.FirewallNotificationRule) o7).$init(i5, o8, i4);
                    ((api.java.util.Map) o3).put(o6, o7);
                    block = 13; continue;
                case 19:
                    o4 = api.F.FirewallManagerImpl.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o4).debug(o5);
                    block = 13; continue;
                case 20:
                    return o3;
            }
        }
    }

    /** p2(I)Lm6/n; */
    public static Object p2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.F.FirewallManagerImpl) self).getEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.F.FirewallManagerImpl) self).usagePermissionCacheBox;
                    o0 = ((api.m2.CacheBox) o0).b();
                    o2 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.F.FirewallManagerImpl) self).temporaryAllowedApps;
                    i0 = ((api.F.FirewallManagerImpl$g) o0).d(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.F.FirewallManagerImpl.x;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "App with uid ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = " is temporary allowed";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(oA1);
                    return o1;
                case 5:
                    o0 = ((api.F.FirewallManagerImpl) self).connectivityStateProvider;
                    o0 = ((api.I2.ConnectivityStateProvider) o0).a();
                    o4 = ((api.I2.ConnectivityState$f) o0).b();
                    i5 = ((api.I2.ConnectivityState$f) o0).c();
                    o0 = ((api.F.FirewallManagerImpl) self).deviceScreenManager;
                    i0 = ((api.J2.DeviceScreenStateAssistant) o0).getScreenTurnedOn();
                    i6 = i0 ^ 1;
                    o0 = ((api.F.FirewallManagerImpl) self).singleThreadForAppRules;
                    o7 = api.F.FirewallManagerImpl$j.$allocate();
                    o1 = o7;
                    o2 = self;
                    i3 = arg1;
                    ((api.F.FirewallManagerImpl$j) o1).$init(o2, i3, o4, i5, i6);
                    oA1 = api.p2.WorkExecutor$P.a(o0, o7);
                    oA1 = ((api.p2.Future) oA1).c();
                    oA1 = bridge.Runtime.cast(oA1, api.m6.Tuples$n.class);
                    return oA1;
                case 6:
                    return o1;
            }
        }
    }

    /** q2()LT/a; */
    public static Object q2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o8 = api.T.FirewallSettingsImpExData.$allocate();
        i0 = ((api.F.FirewallManagerImpl) self).getEnabled();
        o1 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.F.FirewallManagerImpl) self).getGlobalRuleEnabled();
        o2 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.F.FirewallManagerImpl) self).getCustomRulesEnabled();
        o3 = api.java.lang.Boolean.valueOf(i0);
        o0 = ((api.F.FirewallManagerImpl) self).storage;
        o4 = ((api.t1.FirewallSettingsStorage) o0).f();
        o0 = ((api.F.FirewallManagerImpl) self).storage;
        o5 = ((api.t1.FirewallSettingsStorage) o0).d();
        i0 = ((api.F.FirewallManagerImpl) self).getNotificationsEnabled();
        o6 = api.java.lang.Boolean.valueOf(i0);
        o0 = ((api.F.FirewallManagerImpl) self).storage;
        o7 = ((api.t1.FirewallSettingsStorage) o0).a();
        o0 = o8;
        ((api.T.FirewallSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** r2()Ljava/util/List; */
    public static Object getCustomFirewallRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).d();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.F.FirewallManager$b.a;
                    o0 = ((api.F.FirewallManager$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** s2()Z */
    public static int getCustomRulesEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).i();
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

    /** t2()LF/B; */
    public static Object getDefaultGlobalRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.F.FirewallManager$b.a;
        o0 = ((api.F.FirewallManager$b) o0).c();
        return o0;
    }

    /** u2()Z */
    public static int getEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).h();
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

    /** v2()Ljava/util/List; */
    public static Object getFirewallNotificationRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.F.FirewallManager$b.a;
                    o0 = ((api.F.FirewallManager$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** w2()LF/B; */
    public static Object getGlobalRule(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).f();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.F.FirewallManagerImpl) self).getDefaultGlobalRule();
                case 2:
                    return o0;
            }
        }
    }

    /** x2()Z */
    public static int getGlobalRuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).e();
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

    /** y2()Z */
    public static int getNotificationsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl) self).storage;
                    o0 = ((api.t1.FirewallSettingsStorage) o0).g();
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

    /** z2(LF/w;)Z */
    public static int z2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$r ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    i0 = (arg1 instanceof api.F.FirewallStrategies$t ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    iA1 = (arg1 instanceof api.F.FirewallStrategies$q ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = 1;
                case 20:
                    return iA1;
                case 21:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
