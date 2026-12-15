package lowered.T0;

/** ProtectionManager.kt (T0.g) */
public final class ProtectionManager {
    /** LT0/g$e; */
    public static Object Q;
    /** LC3/a; */
    public static Object R;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/N; */
    public Object threading;
    /** Ly1/c; */
    public Object connectionIdFinderHolder;
    /** LW0/c; */
    public Object proxyServerWrapper;
    /** LV0/d; */
    public Object dnsProxyWrapper;
    /** Lcom/adguard/corelibs/network/FakeDns; */
    public Object fakeDns;
    /** Lo3/f; */
    public Object flowKeeper;
    /** LT0/g$f; */
    public Object protectionAutomatableModuleAssistant;
    /** LU0/a; */
    public Object filteringConfigProvider;
    /** LU0/b; */
    public Object outboundProxyConfigProvider;
    /** Ljava/lang/Object; */
    public Object stateInfoSync;
    /** LT0/i; */
    public Object stateInfo;
    /** LT0/a; */
    public Object configuration;
    /** Lm3/H; */
    public Object checkVpnStateTaskId;
    /** Lm3/H; */
    public Object checkToRestartTaskId;
    public long checkToRestartDelay;
    /** Landroid/content/Context; */
    public Object context;
    /** LD1/a; */
    public Object configurations;
    /** Lo0/a; */
    public Object processInfoProvider;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lv/a; */
    public Object devSettingsManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LG0/c; */
    public Object notificationManager;
    /** LG/n; */
    public Object filteringLogManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** LH/x; */
    public Object firewallManager;
    /** LC/d; */
    public Object extensionsManager;
    /** La1/a; */
    public Object settingsManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Ll1/a; */
    public Object vpnSettingsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lm/b; */
    public Object automationManager;
    /** Ln0/b; */
    public Object integrationManager;
    /** Li1/h; */
    public Object routingManager;
    /** Lp/a; */
    public Object batteryManager;
    /** Lr/a; */
    public Object browsersManager;
    /** Lm3/e; */
    public Object bus;
    /** LT0/c; */
    public Object pauseAutoResumeTrigger;
    /** Ly1/l; */
    public Object vpnSocketProtectorHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.T0.ProtectionManager$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T0.ProtectionManager$e) o0).$init(o1);
        api.T0.ProtectionManager.Q = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.T0.ProtectionManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.T0.ProtectionManager.R = o0;
        return;
    }

    /** <init>(LF5/f;Landroid/content/Context;LD1/a;Lo0/a;Lcom/adguard/android/management/filtering/a;LJ/i;Ly/c;Lv/a;LI0/d;Lh/d;LG0/c;LG/n;Lc1/n;LH/x;LC/d;La1/a;LY0/c;Ll1/a;LK0/a;Lm/b;Ln0/b;Li1/h;Lp/a;Lr/a;Lm3/e;LT0/c;Ly1/l;Lq4/a;LX3/c;Lm3/N;Ly1/c;)V */
    public static void initialize(Object self, Object localization, Object context, Object configurations, Object processInfoProvider, Object filteringManager, Object httpsFilteringManager, Object dnsFilteringManager, Object devSettingsManager, Object outboundProxyManager, Object appsProvider, Object notificationManager, Object filteringLogManager, Object statisticsManager, Object firewallManager, Object extensionsManager, Object settingsManager, Object protectionSettingsManager, Object vpnSettingsManager, Object plusManager, Object automationManager, Object integrationManager, Object routingManager, Object batteryManager, Object browsersManager, Object bus, Object pauseAutoResumeTrigger, Object vpnSocketProtectorHolder, Object fsAdapter, Object jsonSerializer, Object threading, Object connectionIdFinderHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i6 = 0, i7 = 0, i8 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        long l1 = 0L;
        o0 = self;
        o1 = localization;
        o2 = context;
        o3 = configurations;
        o4 = processInfoProvider;
        o5 = filteringManager;
        o6 = httpsFilteringManager;
        o7 = dnsFilteringManager;
        o8 = devSettingsManager;
        o9 = outboundProxyManager;
        o10 = appsProvider;
        o11 = notificationManager;
        o12 = filteringLogManager;
        o13 = statisticsManager;
        o14 = firewallManager;
        o15 = extensionsManager;
        o0 = settingsManager;
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "devSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "settingsManager";
        o1 = settingsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "protectionSettingsManager";
        o1 = protectionSettingsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "vpnSettingsManager";
        o1 = vpnSettingsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "plusManager";
        o1 = plusManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "automationManager";
        o1 = automationManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "integrationManager";
        o1 = integrationManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "routingManager";
        o1 = routingManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "batteryManager";
        o1 = batteryManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "browsersManager";
        o1 = browsersManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "bus";
        o1 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "pauseAutoResumeTrigger";
        o1 = pauseAutoResumeTrigger;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "vpnSocketProtectorHolder";
        o1 = vpnSocketProtectorHolder;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "fsAdapter";
        o1 = fsAdapter;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "jsonSerializer";
        o1 = jsonSerializer;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "threading";
        o1 = threading;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "connectionIdFinderHolder";
        o1 = connectionIdFinderHolder;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        ((api.java.lang.Object) self).$init();
        o0 = self;
        o1 = settingsManager;
        ((api.T0.ProtectionManager) o0).context = o2;
        ((api.T0.ProtectionManager) o0).configurations = o3;
        ((api.T0.ProtectionManager) o0).processInfoProvider = o4;
        ((api.T0.ProtectionManager) o0).filteringManager = o5;
        ((api.T0.ProtectionManager) o0).httpsFilteringManager = o6;
        ((api.T0.ProtectionManager) o0).dnsFilteringManager = o7;
        ((api.T0.ProtectionManager) o0).devSettingsManager = o8;
        ((api.T0.ProtectionManager) o0).outboundProxyManager = o9;
        ((api.T0.ProtectionManager) o0).appsProvider = o10;
        ((api.T0.ProtectionManager) o0).notificationManager = o11;
        ((api.T0.ProtectionManager) o0).filteringLogManager = o12;
        ((api.T0.ProtectionManager) o0).statisticsManager = o13;
        ((api.T0.ProtectionManager) o0).firewallManager = o14;
        ((api.T0.ProtectionManager) o0).extensionsManager = o15;
        ((api.T0.ProtectionManager) o0).settingsManager = o1;
        o1 = protectionSettingsManager;
        o2 = vpnSettingsManager;
        ((api.T0.ProtectionManager) o0).protectionSettingsManager = o1;
        ((api.T0.ProtectionManager) o0).vpnSettingsManager = o2;
        o1 = plusManager;
        o2 = automationManager;
        ((api.T0.ProtectionManager) o0).plusManager = o1;
        ((api.T0.ProtectionManager) o0).automationManager = o2;
        o1 = integrationManager;
        o2 = routingManager;
        ((api.T0.ProtectionManager) o0).integrationManager = o1;
        ((api.T0.ProtectionManager) o0).routingManager = o2;
        o1 = batteryManager;
        o2 = browsersManager;
        ((api.T0.ProtectionManager) o0).batteryManager = o1;
        ((api.T0.ProtectionManager) o0).browsersManager = o2;
        o1 = bus;
        o2 = pauseAutoResumeTrigger;
        ((api.T0.ProtectionManager) o0).bus = o1;
        ((api.T0.ProtectionManager) o0).pauseAutoResumeTrigger = o2;
        o2 = vpnSocketProtectorHolder;
        o3 = fsAdapter;
        ((api.T0.ProtectionManager) o0).vpnSocketProtectorHolder = o2;
        o2 = jsonSerializer;
        o4 = threading;
        ((api.T0.ProtectionManager) o0).jsonSerializer = o2;
        ((api.T0.ProtectionManager) o0).threading = o4;
        o5 = connectionIdFinderHolder;
        ((api.T0.ProtectionManager) o0).connectionIdFinderHolder = o5;
        o5 = api.o3.FlowKeeper.$allocate();
        ((api.o3.FlowKeeper) o5).$init(o4);
        ((api.T0.ProtectionManager) o0).flowKeeper = o5;
        o4 = api.T0.ProtectionManager$f.$allocate();
        ((api.T0.ProtectionManager$f) o4).$init(o0);
        ((api.T0.ProtectionManager) o0).protectionAutomatableModuleAssistant = o4;
        o5 = api.U0.FilteringConfigProvider.$allocate();
        o6 = localization;
        ((api.U0.FilteringConfigProvider) o5).$init(o6, o3);
        ((api.T0.ProtectionManager) o0).filteringConfigProvider = o5;
        o3 = api.U0.OutboundProxyConfigProvider.$allocate();
        ((api.U0.OutboundProxyConfigProvider) o3).$init(o2);
        ((api.T0.ProtectionManager) o0).outboundProxyConfigProvider = o3;
        o2 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o2).$init();
        ((api.T0.ProtectionManager) o0).stateInfoSync = o2;
        o2 = api.T0.StateInfo.$allocate();
        o3 = api.T0.StateInfo$d.Stopped;
        ((api.T0.StateInfo) o2).$init(o3);
        ((api.T0.ProtectionManager) o0).stateInfo = o2;
        o2 = api.T0.ProtectionManager.R;
        o3 = "Protection manager is initializing";
        ((api.C3.AsyncLoggerDecorator) o2).info(o3);
        o3 = api.T0.ProtectionManager$a.$allocate();
        ((api.T0.ProtectionManager$a) o3).$init(o0);
        o5 = api.com.adguard.android.service.vpn.SupportClasses.class;
        o5 = api.kotlin.jvm.internal.Reflection.b(o5);
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 1;
        localization = bus;
        context = o5;
        iA3 = i6;
        iA4 = i7;
        iA5 = i8;
        httpsFilteringManager = o3;
        ((api.m3.Bus$e) localization).b(context, iA3, iA4, iA5, httpsFilteringManager);
        o3 = api.T0.ProtectionManager$b.$allocate();
        ((api.T0.ProtectionManager$b) o3).$init(o0);
        o5 = api.J.HttpsFilteringStateChangedEvent.class;
        o5 = api.kotlin.jvm.internal.Reflection.b(o5);
        context = o5;
        httpsFilteringManager = o3;
        ((api.m3.Bus$e) localization).b(context, iA3, iA4, iA5, httpsFilteringManager);
        o3 = api.T0.ProtectionManager$c.$allocate();
        ((api.T0.ProtectionManager$c) o3).$init(o0);
        o5 = api.e4.StorageChanged.class;
        o5 = api.kotlin.jvm.internal.Reflection.b(o5);
        context = o5;
        httpsFilteringManager = o3;
        ((api.m3.Bus$e) localization).b(context, iA3, iA4, iA5, httpsFilteringManager);
        o3 = api.T0.ProtectionManager$d.$allocate();
        ((api.T0.ProtectionManager$d) o3).$init(o0);
        o5 = api.F3.ConnectivityStateChanged.class;
        o5 = api.kotlin.jvm.internal.Reflection.b(o5);
        context = o5;
        httpsFilteringManager = o3;
        ((api.m3.Bus$e) localization).b(context, iA3, iA4, iA5, httpsFilteringManager);
        ((api.T0.ProtectionManager$f) o4).a();
        o1 = "Protection manager is initialized";
        ((api.C3.AsyncLoggerDecorator) o2).info(o1);
        l1 = 2000L;
        ((api.T0.ProtectionManager) o0).checkToRestartDelay = l1;
        return;
    }

    /** A(LT0/g;)Li1/h; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).routingManager;
        return arg1;
    }

    /** B(LT0/g;)Z */
    public static int B(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).getShowToastAfterProtectionRestart();
        return iA0;
    }

    /** C(LT0/g;)LT0/i; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).getStateInfo();
        return arg1;
    }

    /** D(LT0/g;)Lc1/n; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).statisticsManager;
        return arg1;
    }

    /** E(LT0/g;)Z */
    public static int E(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).w0();
        return iA0;
    }

    /** F(LT0/g;LU3/e;LJ/i$e;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.T0.ProtectionManager) arg1).A0(arg2, arg3);
        return;
    }

    /** G(LT0/g;LU3/e;Ll1/a$a;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.T0.ProtectionManager) arg1).B0(arg2, arg3);
        return;
    }

    /** H(LT0/g;LU3/e;Ly/c$e;)V */
    public static void H(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.T0.ProtectionManager) arg1).C0(arg2, arg3);
        return;
    }

    /** I(LT0/g;)V */
    public static void I(Object arg1) throws Throwable {
        ((api.T0.ProtectionManager) arg1).D0();
        return;
    }

    /** J(LT0/g;LJ/m;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).E0(arg2);
        return;
    }

    /** K(LT0/g;LF3/g;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).F0(arg2);
        return;
    }

    /** L(LT0/g;Le4/b;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).G0(arg2);
        return;
    }

    /** M(LT0/g;Lcom/adguard/android/service/vpn/b;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).H0(arg2);
        return;
    }

    /** M0(LT0/g;LT0/a;LC5/c;ILjava/lang/Object;)LT0/i$b; */
    public static Object M0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.T0.ProtectionManager) arg1).L0(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** N(LT0/g;LT0/i$b;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).J0(arg2);
        return;
    }

    /** O(LT0/g;LT0/a;LC5/c;)LT0/i$b; */
    public static Object O(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).L0(arg2, arg3);
        return arg1;
    }

    /** P(LT0/g;LT0/a;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).O0(arg2);
        return;
    }

    /** Q(LT0/g;)V */
    public static void Q(Object arg1) throws Throwable {
        ((api.T0.ProtectionManager) arg1).Q0();
        return;
    }

    /** R(LT0/g;LT0/a;)LT0/i$b; */
    public static Object R(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).R0(arg2);
        return arg1;
    }

    /** S(LT0/g;)V */
    public static void S(Object arg1) throws Throwable {
        ((api.T0.ProtectionManager) arg1).U0();
        return;
    }

    /** T(LT0/g;J)V */
    public static void T(Object arg1, long arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).W0(arg2);
        return;
    }

    /** T0(LT0/g;ZILjava/lang/Object;)V */
    public static void T0(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    ((api.T0.ProtectionManager) arg1).S0(arg2);
                    return;
            }
        }
    }

    /** U(LT0/g;Lm3/H;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).checkVpnStateTaskId = arg2;
        return;
    }

    /** V(LT0/g;LT0/a;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).configuration = arg2;
        return;
    }

    /** W(LT0/g;Lcom/adguard/corelibs/network/FakeDns;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).fakeDns = arg2;
        return;
    }

    /** X(LT0/g;LT0/i;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).setStateInfo(arg2);
        return;
    }

    /** Y(LT0/g;LT0/a;Ly/c$e;)Z */
    public static int Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).a1(arg2, arg3);
        return iA0;
    }

    /** Z(LT0/g;LT0/a;)Z */
    public static int Z(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).c1(arg2);
        return iA0;
    }

    /** a0(LT0/g;)V */
    public static void a0(Object arg1) throws Throwable {
        ((api.T0.ProtectionManager) arg1).e1();
        return;
    }

    /** b0(LT0/g;LT3/a;)Ljava/util/List; */
    public static Object b0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).j1(arg2);
        return arg1;
    }

    /** c0(LT0/g;LJ/l;)Ljava/lang/String; */
    public static Object c0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).k1(arg2);
        return arg1;
    }

    /** e(LT0/g;LT0/i$b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).c(arg2);
        return;
    }

    /** f(LT0/g;LT0/i$b;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).d(arg2);
        return iA0;
    }

    /** g(LT0/g;)V */
    public static void g(Object arg1) throws Throwable {
        ((api.T0.ProtectionManager) arg1).e0();
        return;
    }

    /** h(LT0/g;)Z */
    public static int h(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).f0();
        return iA0;
    }

    /** i(LT0/g;[LT0/i$d;)Z */
    public static int i(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).g0(arg2);
        return iA0;
    }

    /** j(LT0/g;[LT0/i$d;)Z */
    public static int j(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.T0.ProtectionManager) arg1).h0(arg2);
        return iA0;
    }

    /** k(LT0/g;Ln0/d;Z)LT0/a; */
    public static Object k(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).l0(arg2, arg3);
        return arg1;
    }

    /** l(LT0/g;LT0/a;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.T0.ProtectionManager) arg1).p0(arg2);
        return;
    }

    /** m(LT0/g;)Lm/b; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).automationManager;
        return arg1;
    }

    /** m0(LT0/g;Ln0/d;ZILjava/lang/Object;)LT0/a; */
    public static Object m0(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = ((api.T0.ProtectionManager) arg1).l0(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** n(LT0/g;)Lm3/e; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).bus;
        return arg1;
    }

    /** o(LT0/g;)LT0/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).configuration;
        return arg1;
    }

    /** p(LT0/g;)Landroid/content/Context; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).context;
        return arg1;
    }

    /** q(LT0/g;)Ly/c; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).dnsFilteringManager;
        return arg1;
    }

    /** r(LT0/g;)LV0/d; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).dnsProxyWrapper;
        return arg1;
    }

    /** s(LT0/g;)Lcom/adguard/corelibs/network/FakeDns; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).fakeDns;
        return arg1;
    }

    /** t(LT0/g;)LU0/a; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).filteringConfigProvider;
        return arg1;
    }

    /** u(LT0/g;)Ln0/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).integrationManager;
        return arg1;
    }

    /** v()LC3/a; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.T0.ProtectionManager.R;
        return o0;
    }

    /** w(LT0/g;)LU0/b; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).outboundProxyConfigProvider;
        return arg1;
    }

    /** x(LT0/g;)LT0/c; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).pauseAutoResumeTrigger;
        return arg1;
    }

    /** y(LT0/g;)LY0/c; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).protectionSettingsManager;
        return arg1;
    }

    /** z(LT0/g;)LW0/c; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.T0.ProtectionManager) arg1).proxyServerWrapper;
        return arg1;
    }

    /** A0(LU3/e;LJ/i$e;)V */
    public static void A0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager$u.e;
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$E.$allocate();
                    ((api.T0.ProtectionManager$E) o0).$init(self, arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.T0.ProtectionManager$N.$allocate();
                    ((api.T0.ProtectionManager$N) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$O.$allocate();
                    ((api.T0.ProtectionManager$O) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$P.$allocate();
                    ((api.T0.ProtectionManager$P) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$Q.$allocate();
                    ((api.T0.ProtectionManager$Q) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$R.$allocate();
                    ((api.T0.ProtectionManager$R) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$S.$allocate();
                    ((api.T0.ProtectionManager$S) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$T.$allocate();
                    ((api.T0.ProtectionManager$T) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$m.$allocate();
                    ((api.T0.ProtectionManager$m) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    return;
            }
        }
    }

    /** B0(LU3/e;Ll1/a$a;)V */
    public static void B0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.T0.ProtectionManager$n.e;
                    ((api.U3.TablePrinterPackager$e) arg1).i(arg2);
                    return;
                case 2:
                    o0 = api.T0.ProtectionManager$o.e;
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$p.$allocate();
                    ((api.T0.ProtectionManager$p) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$q.$allocate();
                    ((api.T0.ProtectionManager$q) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$r.$allocate();
                    ((api.T0.ProtectionManager$r) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$s.$allocate();
                    ((api.T0.ProtectionManager$s) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$t.$allocate();
                    ((api.T0.ProtectionManager$t) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$v.$allocate();
                    ((api.T0.ProtectionManager$v) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    return;
            }
        }
    }

    /** C0(LU3/e;Ly/c$e;)V */
    public static void C0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager$w.e;
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$x.$allocate();
                    ((api.T0.ProtectionManager$x) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.T0.ProtectionManager$y.$allocate();
                    ((api.T0.ProtectionManager$y) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = "Upstreams";
                    o1 = ((api.y.DnsFilteringManager$e) arg2).getUpstreams();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = "Bootstrap upstreams";
                    o1 = ((api.y.DnsFilteringManager$e) arg2).getBootstrapUpstreams();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = api.T0.ProtectionManager$z.$allocate();
                    ((api.T0.ProtectionManager$z) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = "Fallback upstreams";
                    o1 = ((api.y.DnsFilteringManager$e) arg2).getFallbackUpstreams();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = "Fallback domains";
                    o1 = ((api.y.DnsFilteringManager$e) arg2).getFallbackDomains();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = "System upstreams with vpn interface";
                    o1 = ((api.y.DnsFilteringManager$e) arg2).getSystemUpstreamsWithVpnInterfaces();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = "System upstreams without vpn interface";
                    o1 = ((api.y.DnsFilteringManager$e) arg2).getSystemUpstreamsWithoutVpnInterfaces();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = api.T0.ProtectionManager$A.$allocate();
                    ((api.T0.ProtectionManager$A) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$B.$allocate();
                    ((api.T0.ProtectionManager$B) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = ((api.y.DnsFilteringManager$e) arg2).getFilterParams();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.dnslibs.proxy.FilterParams.class);
                    o2 = ((api.T0.ProtectionManager) self).l1(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    o0 = "Filter parameters";
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, o1);
                    o0 = api.T0.ProtectionManager$C.$allocate();
                    ((api.T0.ProtectionManager$C) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$D.$allocate();
                    ((api.T0.ProtectionManager$D) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$F.$allocate();
                    ((api.T0.ProtectionManager$F) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$G.$allocate();
                    ((api.T0.ProtectionManager$G) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$H.$allocate();
                    ((api.T0.ProtectionManager$H) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$I.$allocate();
                    ((api.T0.ProtectionManager$I) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$J.$allocate();
                    ((api.T0.ProtectionManager$J) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$K.$allocate();
                    ((api.T0.ProtectionManager$K) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$L.$allocate();
                    ((api.T0.ProtectionManager$L) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.T0.ProtectionManager$M.$allocate();
                    ((api.T0.ProtectionManager$M) o0).$init(arg2);
                    ((api.U3.TablePrinterPackager$e) arg1).i(o0);
                    o0 = "Outbound proxy upstreams";
                    arg2 = ((api.y.DnsFilteringManager$e) arg2).getOutboundProxyUpstreams();
                    api.g.TablePrinterPackagerExtensions.a(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** D0()V */
    public static void D0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).getStateInfo();
                    o0 = ((api.T0.StateInfo) o0).b();
                    o1 = api.T0.StateInfo$a.NotifyAboutAppliedSettings;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.T0.ProtectionManager) self).notificationManager;
                    i1 = api.e.l.Nf;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.G0.NotificationManager.P(o0, i1, i4, i2, o3);
                case 2:
                    return;
            }
        }
    }

    /** E0(LJ/m;)V */
    public static void E0(Object self, Object event) throws Throwable {
        ((api.T0.ProtectionManager) self).V0();
        return;
    }

    /** F0(LF3/g;)V */
    public static void F0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'check settings after the connectivity changed\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$U.$allocate();
        ((api.T0.ProtectionManager$U) o1).$init(self);
        o1 = api.o3.FlowOperations$j.a(o1);
        o2 = api.T0.ProtectionManager$V.$allocate();
        ((api.T0.ProtectionManager$V) o2).$init(self, event);
        event = api.o3.FlowOperations$j.b(o2);
        i2 = 2;
        o2 = new api.o3.FlowOperations$h[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o1;
        i1 = 1;
        ((Object[]) o2)[i1] = event;
        event = "Check settings after the connectivity changed";
        ((api.o3.FlowKeeper) o0).f(event, o2);
        return;
    }

    /** G0(Le4/b;)V */
    public static void G0(Object self, Object event) throws Throwable {
        ((api.T0.ProtectionManager) self).P0(event);
        return;
    }

    /** H0(Lcom/adguard/android/service/vpn/b;)V */
    public static void H0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Event \'VPN service status changed\' received: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(event);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o0 = ((api.com.adguard.android.service.vpn.SupportClasses) event).getState();
                    o1 = api.T0.ProtectionManager$g.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.T0.ProtectionManager) self).flowKeeper;
                    o2 = api.T0.ProtectionManager$W.$allocate();
                    ((api.T0.ProtectionManager$W) o2).$init(self);
                    o2 = api.o3.FlowOperations$j.a(o2);
                    o3 = api.T0.ProtectionManager$X.$allocate();
                    ((api.T0.ProtectionManager$X) o3).$init(event, self);
                    event = api.o3.FlowOperations$j.b(o3);
                    i3 = 2;
                    o3 = new api.o3.FlowOperations$h[i3];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i4] = o2;
                    ((Object[]) o3)[i1] = event;
                    event = "React to \'VPN service stopped\' action";
                    ((api.o3.FlowKeeper) o0).f(event, o3);
                case 2:
                    return;
            }
        }
    }

    /** I0(LT0/i$c;)V */
    public static void I0(Object self, Object reason) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        o0 = "reason";
        api.kotlin.jvm.internal.Intrinsics.g(reason, o0);
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'pause\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$Y.$allocate();
        ((api.T0.ProtectionManager$Y) o1).$init(self);
        o1 = api.o3.FlowOperations$j.a(o1);
        o2 = api.T0.ProtectionManager$Z.$allocate();
        ((api.T0.ProtectionManager$Z) o2).$init(self);
        o2 = api.o3.FlowOperations$j.b(o2);
        o3 = api.T0.ProtectionManager$a0.$allocate();
        ((api.T0.ProtectionManager$a0) o3).$init(self, reason);
        reason = api.o3.FlowOperations$j.b(o3);
        i3 = 3;
        o3 = new api.o3.FlowOperations$h[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o1;
        i1 = 1;
        ((Object[]) o3)[i1] = o2;
        i1 = 2;
        ((Object[]) o3)[i1] = reason;
        reason = "pause";
        ((api.o3.FlowKeeper) o0).d(reason, o3);
        return;
    }

    /** J0(LT0/i$b;)V */
    public static void J0(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'pause with auto recovering or stop\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$b0.$allocate();
        ((api.T0.ProtectionManager$b0) o1).$init(self, cause);
        o1 = api.o3.FlowOperations$j.a(o1);
        o2 = api.T0.ProtectionManager$c0.$allocate();
        ((api.T0.ProtectionManager$c0) o2).$init(self);
        o2 = api.o3.FlowOperations$j.a(o2);
        o3 = api.T0.ProtectionManager$d0.$allocate();
        ((api.T0.ProtectionManager$d0) o3).$init(self);
        o3 = api.o3.FlowOperations$j.b(o3);
        o4 = api.T0.ProtectionManager$e0.$allocate();
        ((api.T0.ProtectionManager$e0) o4).$init(self, cause);
        cause = api.o3.FlowOperations$j.b(o4);
        i4 = 4;
        o4 = new api.o3.FlowOperations$h[i4];
        i5 = 0;
        o5 = null;
        ((Object[]) o4)[i5] = o1;
        i1 = 1;
        ((Object[]) o4)[i1] = o2;
        i1 = 2;
        ((Object[]) o4)[i1] = o3;
        i1 = 3;
        ((Object[]) o4)[i1] = cause;
        cause = "Pause with auto recovering or stop";
        ((api.o3.FlowKeeper) o0).f(cause, o4);
        return;
    }

    /** K0()V */
    public static void K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        o0 = ((api.T0.ProtectionManager) self).settingsManager;
        o0 = ((api.a1.SettingsManager) o0).getPauseProtectionDuration();
        o1 = api.T0.ProtectionManager.R;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'pause for duration\' received, duration: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o2 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
        o1 = ((api.T0.ProtectionManager) self).flowKeeper;
        o2 = api.T0.ProtectionManager$f0.$allocate();
        ((api.T0.ProtectionManager$f0) o2).$init(self);
        o2 = api.o3.FlowOperations$j.a(o2);
        o3 = api.T0.ProtectionManager$g0.$allocate();
        ((api.T0.ProtectionManager$g0) o3).$init(self);
        o3 = api.o3.FlowOperations$j.b(o3);
        o4 = api.T0.ProtectionManager$h0.$allocate();
        ((api.T0.ProtectionManager$h0) o4).$init(self, o0);
        o0 = api.o3.FlowOperations$j.b(o4);
        i4 = 3;
        o4 = new api.o3.FlowOperations$h[i4];
        i5 = 0;
        o5 = null;
        ((Object[]) o4)[i5] = o2;
        i2 = 1;
        ((Object[]) o4)[i2] = o3;
        i2 = 2;
        ((Object[]) o4)[i2] = o0;
        o0 = "pause for duration";
        ((api.o3.FlowKeeper) o1).d(o0, o4);
        return;
    }

    /** L0(LT0/a;LC5/c;)LT0/i$b; */
    public static Object L0(Object self, Object configuration, Object startContextHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Request \'prepare and start the VPN service\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o1 = ((api.T0.Configuration) configuration).getParamsFromVpnSettings();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    configuration = api.T0.StateInfo$b.VpnConfigurationIsNull;
                    return configuration;
                case 2:
                    startContextHolder = ((api.T0.ProtectionManager) self).N0(startContextHolder);
                    o2 = ((api.T0.ProtectionManager) self).bus;
                    o3 = api.T0.VpnPrepareState.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.m3.Bus$e) o2).a(o3, startContextHolder);
                    o2 = api.T0.VpnPrepareState.Success;
                    if (startContextHolder == o2) { block = 4; continue; }
                case 3:
                    configuration = api.T0.StateInfo$b.Companion;
                    configuration = ((api.T0.StateInfo$b$a) configuration).a(startContextHolder);
                    return configuration;
                case 4:
                    startContextHolder = ((api.T0.ProtectionManager) self).d0();
                    o2 = api.com.adguard.android.service.vpn.SupportClasses$b.Started;
                    if (startContextHolder != o2) { block = 7; continue; }
                case 5:
                    iA2 = ((api.T0.ProtectionManager) self).f1();
                    if (iA2 != 0) { block = 7; continue; }
                case 6:
                    configuration = api.T0.StateInfo$b.VpnServiceNotStopped;
                    return configuration;
                case 7:
                    startContextHolder = ((api.T0.ProtectionManager) self).b1();
                    if (startContextHolder != null) { block = 9; continue; }
                case 8:
                    configuration = api.T0.StateInfo$b.VpnServiceNotCreated;
                    return configuration;
                case 9:
                    i2 = (startContextHolder instanceof api.com.adguard.android.service.vpn.SupportClasses ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 10:
                    startContextHolder = bridge.Runtime.cast(startContextHolder, api.com.adguard.android.service.vpn.SupportClasses.class);
                    configuration = ((api.com.adguard.android.service.vpn.SupportClasses) startContextHolder).getState();
                    startContextHolder = api.T0.ProtectionManager$g.a;
                    iA1 = ((api.java.lang.Enum) configuration).ordinal();
                    iA1 = ((int[]) startContextHolder)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 14; continue; }
                case 11:
                    iA2 = 2;
                    if (iA1 != iA2) { block = 13; continue; }
                case 12:
                    configuration = api.T0.StateInfo$b.VpnServiceNotStopped;
                    startContextHolder = "The VPN service should have stopped on the previous step";
                    ((api.C3.AsyncLoggerDecorator) o0).error(startContextHolder);
                    block = 15; continue;
                case 13:
                    configuration = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) configuration).$init();
                    throw (Throwable) configuration;
                case 14:
                    configuration = api.T0.StateInfo$b.VpnServiceStoppedDuringStart;
                case 15:
                    return configuration;
                case 16:
                    iA2 = (startContextHolder instanceof api.y1.SupportClasses$j ? 1 : 0);
                    if (iA2 == 0) { block = 19; continue; }
                case 17:
                    iA1 = ((api.T0.ProtectionManager) self).X0(configuration, o1);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    configuration = "Configuration sent to the VPN service but it hasn\'t been started";
                    ((api.C3.AsyncLoggerDecorator) o0).error(configuration);
                    configuration = api.T0.StateInfo$b.VpnServiceNotStarted;
                    return configuration;
                case 19:
                    configuration = api.T0.StateInfo$b.NoCause;
                    return configuration;
            }
        }
    }

    /** N0(LC5/c;)LT0/j; */
    public static Object N0(Object self, Object startContextHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Request \'prepare VPN\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o1 = api.com.adguard.android.service.vpn.LocalVpnService.G;
                    o2 = ((api.T0.ProtectionManager) self).context;
                    i1 = ((api.com.adguard.android.service.vpn.LocalVpnService$a) o1).o(o2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    startContextHolder = api.T0.VpnPrepareState.Success;
                    o1 = "Local VPN is already prepared";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    return startContextHolder;
                case 2:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.k;
                        if (startContextHolder == null) { block = 7; continue; }
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        startContextHolder = ((api.C5.WeakHolder) startContextHolder).a();
                        startContextHolder = bridge.Runtime.cast(startContextHolder, api.android.content.Context.class);
                        if (startContextHolder != null) { block = 8; continue; }
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        startContextHolder = caughtError;
                        block = 10; continue;
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        startContextHolder = caughtError;
                        block = 11; continue;
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        startContextHolder = ((api.T0.ProtectionManager) self).context;
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.T0.ProtectionManager) self).bus;
                        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a) o0).a(startContextHolder, o1);
                        startContextHolder = api.T0.VpnPrepareState.Success;
                    } catch (caught.V4.VpnNotPreparedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Error occurred while VPN preparing";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, startContextHolder);
                    startContextHolder = api.T0.VpnPrepareState.Fail;
                    block = 12; continue;
                case 11:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "VPN is not prepared";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1, startContextHolder);
                    o0 = api.T0.VpnPrepareState.Companion;
                    startContextHolder = ((api.V4.VpnNotPreparedException) startContextHolder).a();
                    startContextHolder = ((api.T0.VpnPrepareState$a) o0).a(startContextHolder);
                case 12:
                    return startContextHolder;
            }
        }
    }

    /** O0(LT0/a;)V */
    public static void O0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "Name";
        o1 = "Value";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.q.p(o0);
        o1 = api.T0.ProtectionManager$i0.$allocate();
        o2 = api.T0.ProtectionManager.R;
        ((api.T0.ProtectionManager$i0) o1).$init(o2);
        o2 = api.T0.ProtectionManager$j0.$allocate();
        ((api.T0.ProtectionManager$j0) o2).$init(self, arg1);
        api.U3.TablePrinterPackager$f.a(o0, o1, o2);
        return;
    }

    /** P0(Le4/b;)V */
    public static void P0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = ((api.e4.StorageChanged) arg1).a();
                    o1 = ((api.e4.StorageKey) o1).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Event \'storage state changed\' received, key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o1 = ((api.e4.StorageChanged) arg1).a();
                    i2 = (o1 instanceof api.z1.StorageKey ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.z1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.e4.StorageChanged) arg1).a();
                    arg1 = ((api.e4.StorageKey) arg1).getValue();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown storage key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(arg1);
                    return;
                case 5:
                    arg1 = api.T0.StateInfo$d.Stopped;
                    o2 = api.T0.StateInfo$d.Paused;
                    arg1 = new api.T0.StateInfo$d[] {(api.T0.StateInfo$d) arg1, (api.T0.StateInfo$d) o2};
                    iA1 = ((api.T0.ProtectionManager) self).g0(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = "Don\'t need to process the \'storage state changed\' event, the Protection manager state is \'Stopped\', restart is not needed";
                    ((api.C3.AsyncLoggerDecorator) o0).info(arg1);
                    return;
                case 7:
                    arg1 = api.T0.ProtectionManager$g.d;
                    i2 = ((api.java.lang.Enum) o1).ordinal();
                    iA1 = ((int[]) arg1)[i2];
                    o2 = "\' key doesn\'t influence the Protection manager";
                    o3 = "Do nothing, the \'";
                    switch (iA1) {
                        case 1: block = 13; continue;
                        case 2: block = 13; continue;
                        case 3: block = 13; continue;
                        case 4: block = 13; continue;
                        case 5: block = 13; continue;
                        case 6: block = 13; continue;
                        case 7: block = 13; continue;
                        case 8: block = 13; continue;
                        case 9: block = 13; continue;
                        case 10: block = 13; continue;
                        case 11: block = 13; continue;
                        case 12: block = 13; continue;
                        case 13: block = 13; continue;
                        case 14: block = 13; continue;
                        case 15: block = 13; continue;
                        case 16: block = 13; continue;
                        case 17: block = 13; continue;
                        case 18: block = 13; continue;
                        case 19: block = 13; continue;
                        case 20: block = 13; continue;
                        case 21: block = 13; continue;
                        case 22: block = 13; continue;
                        case 23: block = 13; continue;
                        case 24: block = 13; continue;
                        case 25: block = 13; continue;
                        case 26: block = 13; continue;
                        case 27: block = 13; continue;
                        case 28: block = 13; continue;
                        case 29: block = 13; continue;
                        case 30: block = 13; continue;
                        case 31: block = 13; continue;
                        case 32: block = 13; continue;
                        case 33: block = 13; continue;
                        case 34: block = 13; continue;
                        case 35: block = 13; continue;
                        case 36: block = 13; continue;
                        case 37: block = 13; continue;
                        case 38: block = 13; continue;
                        case 39: block = 13; continue;
                        case 40: block = 13; continue;
                        case 41: block = 13; continue;
                        case 42: block = 13; continue;
                        case 43: block = 13; continue;
                        case 44: block = 13; continue;
                        case 45: block = 13; continue;
                        case 46: block = 13; continue;
                        case 47: block = 13; continue;
                        case 48: block = 13; continue;
                        case 49: block = 13; continue;
                        case 50: block = 13; continue;
                        case 51: block = 13; continue;
                        case 52: block = 13; continue;
                        case 53: block = 13; continue;
                        case 54: block = 13; continue;
                        case 55: block = 13; continue;
                        case 56: block = 13; continue;
                        case 57: block = 13; continue;
                        case 58: block = 13; continue;
                        case 59: block = 13; continue;
                        case 60: block = 13; continue;
                        case 61: block = 13; continue;
                        case 62: block = 13; continue;
                        case 63: block = 13; continue;
                        case 64: block = 13; continue;
                        case 65: block = 11; continue;
                        case 66: block = 11; continue;
                        case 67: block = 11; continue;
                        case 68: block = 11; continue;
                        case 69: block = 11; continue;
                        case 70: block = 11; continue;
                        case 71: block = 11; continue;
                        case 72: block = 11; continue;
                        case 73: block = 11; continue;
                        case 74: block = 11; continue;
                        case 75: block = 11; continue;
                        case 76: block = 11; continue;
                        case 77: block = 11; continue;
                        case 78: block = 11; continue;
                        case 79: block = 11; continue;
                        case 80: block = 11; continue;
                        case 81: block = 11; continue;
                        case 82: block = 11; continue;
                        case 83: block = 11; continue;
                        case 84: block = 11; continue;
                        case 85: block = 11; continue;
                        case 86: block = 11; continue;
                        case 87: block = 11; continue;
                        case 88: block = 11; continue;
                        case 89: block = 11; continue;
                        case 90: block = 11; continue;
                        case 91: block = 11; continue;
                        case 92: block = 11; continue;
                        case 93: block = 11; continue;
                        case 94: block = 11; continue;
                        case 95: block = 11; continue;
                        case 96: block = 11; continue;
                        case 97: block = 10; continue;
                        case 98: block = 10; continue;
                        case 99: block = 10; continue;
                        case 100: block = 10; continue;
                        case 101: block = 10; continue;
                        case 102: block = 10; continue;
                        case 103: block = 10; continue;
                        case 104: block = 10; continue;
                        case 105: block = 10; continue;
                        case 106: block = 10; continue;
                        case 107: block = 10; continue;
                        case 108: block = 10; continue;
                        case 109: block = 9; continue;
                        case 110: block = 9; continue;
                        case 111: block = 9; continue;
                        case 112: block = 9; continue;
                        case 113: block = 9; continue;
                        case 114: block = 9; continue;
                        case 115: block = 9; continue;
                        case 116: block = 9; continue;
                        case 117: block = 9; continue;
                        case 118: block = 9; continue;
                        case 119: block = 9; continue;
                        case 120: block = 9; continue;
                        case 121: block = 9; continue;
                        case 122: block = 9; continue;
                        case 123: block = 9; continue;
                        case 124: block = 9; continue;
                        case 125: block = 9; continue;
                        case 126: block = 9; continue;
                        case 127: block = 9; continue;
                        case 128: block = 9; continue;
                        case 129: block = 9; continue;
                        case 130: block = 9; continue;
                        case 131: block = 9; continue;
                        case 132: block = 9; continue;
                        case 133: block = 9; continue;
                        case 134: block = 9; continue;
                        case 135: block = 9; continue;
                        case 136: block = 9; continue;
                        case 137: block = 9; continue;
                        case 138: block = 9; continue;
                        case 139: block = 9; continue;
                        case 140: block = 9; continue;
                        case 141: block = 9; continue;
                        case 142: block = 9; continue;
                        case 143: block = 9; continue;
                        case 144: block = 9; continue;
                        case 145: block = 9; continue;
                        case 146: block = 9; continue;
                        case 147: block = 9; continue;
                        case 148: block = 9; continue;
                        case 149: block = 9; continue;
                        case 150: block = 9; continue;
                        case 151: block = 9; continue;
                        case 152: block = 9; continue;
                        case 153: block = 9; continue;
                        case 154: block = 9; continue;
                        case 155: block = 9; continue;
                        case 156: block = 9; continue;
                        case 157: block = 9; continue;
                        case 158: block = 9; continue;
                        case 159: block = 9; continue;
                        case 160: block = 9; continue;
                        case 161: block = 9; continue;
                        case 162: block = 9; continue;
                        case 163: block = 9; continue;
                        case 164: block = 9; continue;
                        case 165: block = 9; continue;
                        case 166: block = 9; continue;
                        case 167: block = 9; continue;
                        case 168: block = 9; continue;
                        case 169: block = 9; continue;
                        case 170: block = 9; continue;
                        case 171: block = 9; continue;
                        case 172: block = 9; continue;
                        case 173: block = 9; continue;
                        case 174: block = 9; continue;
                        case 175: block = 9; continue;
                        case 176: block = 9; continue;
                        case 177: block = 9; continue;
                        case 178: block = 9; continue;
                        case 179: block = 9; continue;
                        case 180: block = 9; continue;
                        case 181: block = 9; continue;
                        case 182: block = 9; continue;
                        case 183: block = 9; continue;
                        case 184: block = 9; continue;
                        case 185: block = 9; continue;
                        case 186: block = 9; continue;
                        case 187: block = 9; continue;
                        case 188: block = 9; continue;
                        case 189: block = 9; continue;
                        case 190: block = 9; continue;
                        case 191: block = 9; continue;
                        case 192: block = 9; continue;
                        case 193: block = 9; continue;
                        case 194: block = 9; continue;
                        case 195: block = 9; continue;
                        case 196: block = 9; continue;
                        case 197: block = 9; continue;
                        case 198: block = 9; continue;
                        case 199: block = 9; continue;
                        case 200: block = 9; continue;
                        case 201: block = 9; continue;
                        case 202: block = 9; continue;
                        case 203: block = 9; continue;
                        case 204: block = 9; continue;
                        case 205: block = 9; continue;
                        case 206: block = 9; continue;
                        case 207: block = 9; continue;
                        case 208: block = 9; continue;
                        case 209: block = 9; continue;
                        case 210: block = 9; continue;
                        case 211: block = 9; continue;
                        case 212: block = 9; continue;
                        case 213: block = 9; continue;
                        case 214: block = 9; continue;
                        case 215: block = 9; continue;
                        case 216: block = 9; continue;
                        case 217: block = 9; continue;
                        case 218: block = 9; continue;
                        case 219: block = 9; continue;
                        case 220: block = 9; continue;
                        case 221: block = 9; continue;
                        case 222: block = 9; continue;
                        case 223: block = 9; continue;
                        case 224: block = 9; continue;
                        case 225: block = 9; continue;
                        case 226: block = 9; continue;
                    }
                case 8:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    ((api.T0.ProtectionManager) self).V0();
                    block = 14; continue;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    o1 = "\' key influences the Protection manager instantly, without the restart";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(arg1);
                    block = 14; continue;
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                case 12:
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(arg1);
                    block = 14; continue;
                case 13:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    block = 12; continue;
                case 14:
                    return;
            }
        }
    }

    /** Q0()V */
    public static void Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i5 = 0, i6 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'recovery VPN after revocation or reschedule recovery\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$k0.$allocate();
        ((api.T0.ProtectionManager$k0) o1).$init(self);
        o1 = api.o3.FlowOperations$j.b(o1);
        o2 = api.T0.ProtectionManager$l0.$allocate();
        ((api.T0.ProtectionManager$l0) o2).$init(self);
        o2 = api.o3.FlowOperations$j.a(o2);
        o3 = api.T0.ProtectionManager$m0.$allocate();
        ((api.T0.ProtectionManager$m0) o3).$init(self);
        o3 = api.o3.FlowOperations$j.a(o3);
        o4 = api.T0.ProtectionManager$n0.$allocate();
        ((api.T0.ProtectionManager$n0) o4).$init(self);
        o4 = api.o3.FlowOperations$j.b(o4);
        i5 = 4;
        o5 = new api.o3.FlowOperations$h[i5];
        i6 = 0;
        o6 = null;
        ((Object[]) o5)[i6] = o1;
        i1 = 1;
        ((Object[]) o5)[i1] = o2;
        i1 = 2;
        ((Object[]) o5)[i1] = o3;
        i1 = 3;
        ((Object[]) o5)[i1] = o4;
        o1 = "Recovery VPN after revocation or reschedule recovery";
        ((api.o3.FlowKeeper) o0).f(o1, o5);
        return;
    }

    /** R0(LT0/a;)LT0/i$b; */
    public static Object R0(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Request \'reset and configure system routes\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o2 = ((api.T0.ProtectionManager) self).routingManager;
                    o0 = ((api.T0.Configuration) configuration).getParamsFromRouting();
                    o3 = ((api.i1.RoutingManager$b) o0).a();
                    o4 = ((api.T0.Configuration) configuration).getExcludedApps();
                    o5 = ((api.T0.Configuration) configuration).getNetworkRules();
                    o0 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    o6 = ((api.Y0.ProtectionSettingsManager$b) o0).a();
                    o0 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    o7 = ((api.Y0.ProtectionSettingsManager$b) o0).b();
                    o8 = ((api.T0.Configuration) configuration).getBypassQuicPackageExclusions();
                    iA1 = ((api.i1.RoutingManager) o2).p(o3, o4, o5, o6, o7, o8);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    configuration = api.T0.StateInfo$b.NoCause;
                    block = 3; continue;
                case 2:
                    configuration = api.T0.StateInfo$b.SystemRoutesNotConfigured;
                case 3:
                    return configuration;
            }
        }
    }

    /** S0(Z)V */
    public static void S0(Object self, int notifySettingsApplied) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i2 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Request \'restart\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    if (notifySettingsApplied == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.T0.StateInfo$a.NotifyAboutAppliedSettings;
                    block = 3; continue;
                case 2:
                    oA1 = api.T0.StateInfo$a.None;
                case 3:
                    o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o0).$init();
                    o1 = ((api.T0.ProtectionManager) self).flowKeeper;
                    o2 = api.T0.ProtectionManager$o0.$allocate();
                    ((api.T0.ProtectionManager$o0) o2).$init(self);
                    o2 = api.o3.FlowOperations$j.a(o2);
                    o3 = api.T0.ProtectionManager$p0.$allocate();
                    ((api.T0.ProtectionManager$p0) o3).$init(self);
                    o3 = api.o3.FlowOperations$j.b(o3);
                    o4 = api.T0.ProtectionManager$q0.$allocate();
                    ((api.T0.ProtectionManager$q0) o4).$init(self, oA1, o0);
                    oA1 = api.o3.FlowOperations$j.b(o4);
                    o4 = api.T0.ProtectionManager$r0.$allocate();
                    ((api.T0.ProtectionManager$r0) o4).$init(self, o0);
                    o0 = api.o3.FlowOperations$j.b(o4);
                    o4 = api.T0.ProtectionManager$s0.$allocate();
                    ((api.T0.ProtectionManager$s0) o4).$init(self);
                    o4 = api.o3.FlowOperations$j.a(o4);
                    o5 = api.T0.ProtectionManager$t0.$allocate();
                    ((api.T0.ProtectionManager$t0) o5).$init(self);
                    o5 = api.o3.FlowOperations$j.a(o5);
                    o6 = api.T0.ProtectionManager$u0.$allocate();
                    ((api.T0.ProtectionManager$u0) o6).$init(self);
                    o6 = api.o3.FlowOperations$j.b(o6);
                    o7 = api.T0.ProtectionManager$v0.$allocate();
                    ((api.T0.ProtectionManager$v0) o7).$init(self);
                    o7 = api.o3.FlowOperations$j.a(o7);
                    o8 = api.T0.ProtectionManager$w0.$allocate();
                    ((api.T0.ProtectionManager$w0) o8).$init(self);
                    o8 = api.o3.FlowOperations$j.b(o8);
                    i9 = 9;
                    o9 = new api.o3.FlowOperations$h[i9];
                    i10 = 0;
                    o10 = null;
                    ((Object[]) o9)[i10] = o2;
                    i2 = 1;
                    ((Object[]) o9)[i2] = o3;
                    i2 = 2;
                    ((Object[]) o9)[i2] = oA1;
                    notifySettingsApplied = 3;
                    ((Object[]) o9)[notifySettingsApplied] = o0;
                    notifySettingsApplied = 4;
                    ((Object[]) o9)[notifySettingsApplied] = o4;
                    notifySettingsApplied = 5;
                    ((Object[]) o9)[notifySettingsApplied] = o5;
                    notifySettingsApplied = 6;
                    ((Object[]) o9)[notifySettingsApplied] = o6;
                    notifySettingsApplied = 7;
                    ((Object[]) o9)[notifySettingsApplied] = o7;
                    notifySettingsApplied = 8;
                    ((Object[]) o9)[notifySettingsApplied] = o8;
                    oA1 = "restart";
                    ((api.o3.FlowKeeper) o1).d(oA1, o9);
                    return;
            }
        }
    }

    /** U0()V */
    public static void U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'resume from timed pause if actual\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$x0.$allocate();
        ((api.T0.ProtectionManager$x0) o1).$init(self);
        o1 = api.o3.FlowOperations$j.a(o1);
        o2 = api.T0.ProtectionManager$y0.$allocate();
        ((api.T0.ProtectionManager$y0) o2).$init(self);
        o2 = api.o3.FlowOperations$j.b(o2);
        i3 = 2;
        o3 = new api.o3.FlowOperations$h[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o1;
        i1 = 1;
        ((Object[]) o3)[i1] = o2;
        o1 = "pause auto-resume";
        ((api.o3.FlowKeeper) o0).f(o1, o3);
        return;
    }

    /** V0()V */
    public static void V0(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).checkToRestartTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.T0.ProtectionManager) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    l1 = ((api.T0.ProtectionManager) self).checkToRestartDelay;
                    o3 = api.T0.ProtectionManager$z0.$allocate();
                    ((api.T0.ProtectionManager$z0) o3).$init(self);
                    o0 = ((api.m3.WorkExecutor$P) o0).a(l1, o3);
                    ((api.T0.ProtectionManager) self).checkToRestartTaskId = o0;
                    return;
            }
        }
    }

    /** W0(J)V */
    public static void W0(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).checkVpnStateTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.T0.ProtectionManager.R;
                    oA2 = "Task to check VPN and start has been scheduled previously, let\'s do nothing";
                    ((api.C3.AsyncLoggerDecorator) oA1).debug(oA2);
                    return;
                case 2:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Scheduling VPN recovery from revocation with delay ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o0 = ((api.T0.ProtectionManager) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.T0.ProtectionManager$A0.$allocate();
                    ((api.T0.ProtectionManager$A0) o1).$init(self);
                    oA1 = ((api.m3.WorkExecutor$P) o0).a(arg1, o1);
                    ((api.T0.ProtectionManager) self).checkVpnStateTaskId = oA1;
                    return;
            }
        }
    }

    /** X0(LT0/a;Ll1/a$a;)Z */
    public static int X0(Object self, Object arg1, Object vpnServiceSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 1;
                    o2 = ((api.T0.ProtectionManager) o0).proxyServerWrapper;
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o1 = api.T0.ProtectionManager.R;
                    o2 = "Current proxy server is unavailable";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2);
                    return i3;
                case 2:
                    o4 = ((api.T0.ProtectionManager) o0).bus;
                    o5 = ((api.T0.ProtectionManager) o0).threading;
                    o5 = ((api.m3.Threading) o5).getBackground();
                    o6 = api.com.adguard.android.service.vpn.SupportClasses.class;
                    o6 = api.kotlin.jvm.internal.Reflection.b(o6);
                    o8 = new api.kotlin.reflect.KClass[i1];
                    ((Object[]) o8)[i3] = o6;
                    o13 = api.T0.ProtectionManager$B0.$allocate();
                    o6 = arg1;
                    o7 = vpnServiceSettings;
                    ((api.T0.ProtectionManager$B0) o13).$init(o0, o6, o2, o7);
                    i14 = 224;
                    i15 = 0;
                    o15 = null;
                    l6 = 60000L;
                    o9 = "Start sending the local VPN service configuration";
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o2 = api.m3.ChannelExtensions.b(o4, o5, l6, o8, o9, i10, i11, o12, o13, i14, o15);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.service.vpn.SupportClasses.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.android.service.vpn.SupportClasses) o2).getState();
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o4 = api.com.adguard.android.service.vpn.SupportClasses$b.Started;
                    if (o2 != o4) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = i3;
                case 8:
                    return i1;
            }
        }
    }

    /** Y0(LT0/i;)V */
    public static void Y0(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.StateInfo) stateInfo).f();
                    o1 = api.T0.ProtectionManager$g.e;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = ((api.T0.ProtectionManager) self).protectionSettingsManager;
                    stateInfo = ((api.T0.StateInfo) stateInfo).f();
                    o2 = api.T0.StateInfo$d.Started;
                    if (stateInfo == o2) { block = 8; continue; }
                case 5:
                    iA1 = ((api.T0.ProtectionManager) self).w0();
                    o2 = api.T0.ProtectionManager.R;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Saved the \'last time protection enabled\' state: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(iA1);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    ((api.Y0.ProtectionSettingsManager) o0).I6(i1);
                case 9:
                    return;
            }
        }
    }

    /** Z0(LT0/i;)V */
    public static void setStateInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).stateInfoSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.T0.ProtectionManager.R;
                        o2 = ((api.T0.ProtectionManager) self).stateInfo;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "State changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        ((api.T0.ProtectionManager) self).stateInfo = arg1;
                        ((api.T0.ProtectionManager) self).Y0(arg1);
                        o1 = ((api.T0.ProtectionManager) self).bus;
                        o2 = api.T0.StateInfo.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.m3.Bus$e) o1).a(o2, arg1);
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(LC5/c;)V */
    public static void a(Object self, Object startContextHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i2 = 0, i9 = 0, i10 = 0, iA1 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'start\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        o1 = ((api.T0.ProtectionManager) self).flowKeeper;
        o2 = api.T0.ProtectionManager$C0.$allocate();
        ((api.T0.ProtectionManager$C0) o2).$init(self);
        o2 = api.o3.FlowOperations$j.a(o2);
        o3 = api.T0.ProtectionManager$D0.$allocate();
        ((api.T0.ProtectionManager$D0) o3).$init(self);
        o3 = api.o3.FlowOperations$j.b(o3);
        o4 = api.T0.ProtectionManager$E0.$allocate();
        ((api.T0.ProtectionManager$E0) o4).$init(self, o0);
        o4 = api.o3.FlowOperations$j.b(o4);
        o5 = api.T0.ProtectionManager$F0.$allocate();
        ((api.T0.ProtectionManager$F0) o5).$init(self, o0);
        o0 = api.o3.FlowOperations$j.b(o5);
        o5 = api.T0.ProtectionManager$G0.$allocate();
        ((api.T0.ProtectionManager$G0) o5).$init(self);
        o5 = api.o3.FlowOperations$j.a(o5);
        o6 = api.T0.ProtectionManager$H0.$allocate();
        ((api.T0.ProtectionManager$H0) o6).$init(self);
        o6 = api.o3.FlowOperations$j.a(o6);
        o7 = api.T0.ProtectionManager$I0.$allocate();
        ((api.T0.ProtectionManager$I0) o7).$init(self);
        o7 = api.o3.FlowOperations$j.b(o7);
        o8 = api.T0.ProtectionManager$J0.$allocate();
        ((api.T0.ProtectionManager$J0) o8).$init(self, startContextHolder);
        startContextHolder = api.o3.FlowOperations$j.a(o8);
        o8 = api.T0.ProtectionManager$K0.$allocate();
        ((api.T0.ProtectionManager$K0) o8).$init(self);
        o8 = api.o3.FlowOperations$j.b(o8);
        i9 = 9;
        o9 = new api.o3.FlowOperations$h[i9];
        i10 = 0;
        o10 = null;
        ((Object[]) o9)[i10] = o2;
        i2 = 1;
        ((Object[]) o9)[i2] = o3;
        i2 = 2;
        ((Object[]) o9)[i2] = o4;
        i2 = 3;
        ((Object[]) o9)[i2] = o0;
        i0 = 4;
        ((Object[]) o9)[i0] = o5;
        i0 = 5;
        ((Object[]) o9)[i0] = o6;
        i0 = 6;
        ((Object[]) o9)[i0] = o7;
        i0 = 7;
        ((Object[]) o9)[i0] = startContextHolder;
        iA1 = 8;
        ((Object[]) o9)[iA1] = o8;
        startContextHolder = "start";
        ((api.o3.FlowKeeper) o1).f(startContextHolder, o9);
        return;
    }

    /** a1(LT0/a;Ly/c$e;)Z */
    public static int a1(Object self, Object configuration, Object paramsFromDnsFiltering) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i6 = 0, iA1 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'start DNS proxy\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = api.V0.DnsProxyWrapper.$allocate();
        o3 = ((api.T0.ProtectionManager) self).context;
        o5 = ((api.T0.Configuration) configuration).getOutboundProxyConfiguration();
        i6 = ((api.T0.Configuration) configuration).getActiveIPv6InterfaceExists();
        o7 = ((api.T0.ProtectionManager) self).filteringLogManager;
        o8 = ((api.T0.ProtectionManager) self).statisticsManager;
        configuration = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
        o9 = ((api.Y0.ProtectionSettingsManager$b) configuration).e();
        o2 = o0;
        o4 = paramsFromDnsFiltering;
        ((api.V0.DnsProxyWrapper) o2).$init(o3, o4, o5, i6, o7, o8, o9);
        ((api.T0.ProtectionManager) self).dnsProxyWrapper = o0;
        iA1 = ((api.V0.DnsProxyWrapper) o0).N();
        return iA1;
    }

    /** b()Z */
    public static int getDnsProtectionRunning(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).dnsProxyWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** b1()Ljava/lang/Object; */
    public static Object b1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l2 = 0L;
        o0 = ((api.T0.ProtectionManager) self).bus;
        o1 = ((api.T0.ProtectionManager) self).threading;
        o1 = ((api.m3.Threading) o1).getBackground();
        o2 = api.com.adguard.android.service.vpn.SupportClasses.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.y1.SupportClasses$j.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        i4 = 2;
        o4 = new api.kotlin.reflect.KClass[i4];
        i5 = 0;
        o5 = null;
        ((Object[]) o4)[i5] = o2;
        i2 = 1;
        ((Object[]) o4)[i2] = o3;
        o9 = api.T0.ProtectionManager$L0.$allocate();
        ((api.T0.ProtectionManager$L0) o9).$init(self);
        i10 = 224;
        i11 = 0;
        o11 = null;
        l2 = 60000L;
        o5 = "Start launching the local VPN service";
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o0 = api.m3.ChannelExtensions.b(o0, o1, l2, o4, o5, i6, i7, o8, o9, i10, o11);
        return o0;
    }

    /** c(LT0/i$b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.T0.ProtectionManager.R;
        o1 = ((api.T0.ProtectionManager) self).getStateInfo();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'abort\' received, the cause: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg1);
        o3 = ", current state info: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        ((api.T0.ProtectionManager) self).e1();
        o0 = ((api.T0.ProtectionManager) self).statisticsManager;
        ((api.c1.n) o0).S();
        o0 = api.T0.StateInfo.$allocate();
        o1 = api.T0.StateInfo$d.Stopped;
        ((api.T0.StateInfo) o0).$init(o1);
        arg1 = ((api.T0.StateInfo) o0).h(arg1);
        ((api.T0.ProtectionManager) self).setStateInfo(arg1);
        arg1 = ((api.T0.ProtectionManager) self).integrationManager;
        ((api.n0.IntegrationManager) arg1).u8();
        return;
    }

    /** c1(LT0/a;)Z */
    public static int c1(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o15 = self;
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Request \'start a proxy server\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o8 = api.W0.ProxyServerWrapper.$allocate();
                    o1 = ((api.T0.ProtectionManager) o15).context;
                    o0 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    o2 = ((api.Y0.ProtectionSettingsManager$b) o0).e();
                    o0 = ((api.T0.Configuration) configuration).getParamsFromRouting();
                    o3 = ((api.i1.RoutingManager$b) o0).a();
                    o4 = ((api.T0.Configuration) configuration).getConnectionsManager();
                    o5 = ((api.T0.ProtectionManager) o15).processInfoProvider;
                    o6 = ((api.T0.ProtectionManager) o15).browsersManager;
                    o7 = ((api.T0.ProtectionManager) self).o0(configuration);
                    o0 = ((api.T0.Configuration) configuration).getParamsFromHttpsFiltering();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManager$e) o0).h();
                case 2:
                    o19 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o9 = ((api.T0.Configuration) configuration).getPermissionsChecker();
                    o10 = ((api.T0.ProtectionManager) o15).filteringLogManager;
                    o11 = ((api.T0.ProtectionManager) o15).statisticsManager;
                    o12 = ((api.T0.ProtectionManager) o15).firewallManager;
                    o13 = ((api.T0.ProtectionManager) o15).routingManager;
                    o14 = ((api.T0.ProtectionManager) o15).batteryManager;
                    o0 = ((api.T0.ProtectionManager) o15).vpnSocketProtectorHolder;
                    o16 = o0;
                    o0 = ((api.T0.ProtectionManager) o15).connectionIdFinderHolder;
                    o17 = o0;
                    o0 = ((api.T0.ProtectionManager) o15).threading;
                    o18 = o0;
                    o0 = o8;
                    o20 = o8;
                    o8 = o19;
                    o15 = self;
                    ((api.W0.ProxyServerWrapper) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
                    o0 = self;
                    o1 = o20;
                    ((api.T0.ProtectionManager) o0).proxyServerWrapper = o1;
                    o2 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    o2 = ((api.Y0.ProtectionSettingsManager$b) o2).e();
                    o3 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    i3 = ((api.Y0.ProtectionSettingsManager$b) o3).d();
                    o2 = ((api.T0.ProtectionManager) o0).q0(o2, i3);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    return i1;
                case 6:
                    i1 = ((api.W0.ProxyServerWrapper) o1).N(o2);
                    return i1;
            }
        }
    }

    /** d(LT0/i$b;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.StateInfo$b.NoCause;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    ((api.T0.ProtectionManager) self).c(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** d0()Lcom/adguard/android/service/vpn/b$b; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).bus;
                    o1 = ((api.T0.ProtectionManager) self).threading;
                    o1 = ((api.m3.Threading) o1).getBackground();
                    o2 = api.com.adguard.android.service.vpn.SupportClasses.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = 1;
                    o4 = new api.kotlin.reflect.KClass[i3];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o4)[i3] = o2;
                    o9 = api.T0.ProtectionManager$h.$allocate();
                    ((api.T0.ProtectionManager$h) o9).$init(self);
                    i10 = 224;
                    i11 = 0;
                    o11 = null;
                    l2 = 50L;
                    o5 = "Start asking the local VPN service is working or not";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = api.m3.ChannelExtensions.b(o0, o1, l2, o4, o5, i6, i7, o8, o9, i10, o11);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.service.vpn.SupportClasses.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.service.vpn.SupportClasses) o0).getState();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** d1()V */
    public static void d1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'stop\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$M0.$allocate();
        ((api.T0.ProtectionManager$M0) o1).$init(self);
        o1 = api.o3.FlowOperations$j.a(o1);
        o2 = api.T0.ProtectionManager$N0.$allocate();
        ((api.T0.ProtectionManager$N0) o2).$init(self);
        o2 = api.o3.FlowOperations$j.b(o2);
        o3 = api.T0.ProtectionManager$O0.$allocate();
        ((api.T0.ProtectionManager$O0) o3).$init(self);
        o3 = api.o3.FlowOperations$j.b(o3);
        i4 = 3;
        o4 = new api.o3.FlowOperations$h[i4];
        i5 = 0;
        o5 = null;
        ((Object[]) o4)[i5] = o1;
        i1 = 1;
        ((Object[]) o4)[i1] = o2;
        i1 = 2;
        ((Object[]) o4)[i1] = o3;
        o1 = "stop";
        ((api.o3.FlowKeeper) o0).d(o1, o4);
        return;
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'check the current configuration to restart\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.ProtectionManager) self).flowKeeper;
        o1 = api.T0.ProtectionManager$i.$allocate();
        ((api.T0.ProtectionManager$i) o1).$init(self);
        o1 = api.o3.FlowOperations$j.a(o1);
        o2 = api.T0.ProtectionManager$j.$allocate();
        ((api.T0.ProtectionManager$j) o2).$init(self);
        o2 = api.o3.FlowOperations$j.a(o2);
        o3 = api.T0.ProtectionManager$k.$allocate();
        ((api.T0.ProtectionManager$k) o3).$init(self);
        o3 = api.o3.FlowOperations$j.b(o3);
        i4 = 3;
        o4 = new api.o3.FlowOperations$h[i4];
        i5 = 0;
        o5 = null;
        ((Object[]) o4)[i5] = o1;
        i1 = 1;
        ((Object[]) o4)[i1] = o2;
        i1 = 2;
        ((Object[]) o4)[i1] = o3;
        o1 = "Check the current configuration to restart";
        ((api.o3.FlowKeeper) o0).f(o1, o4);
        return;
    }

    /** e1()V */
    public static void e1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).dnsProxyWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.x3.CloseableExtensions.a(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.T0.ProtectionManager) self).dnsProxyWrapper = o0;
                    o1 = ((api.T0.ProtectionManager) self).proxyServerWrapper;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    api.x3.CloseableExtensions.a(o1);
                case 4:
                    ((api.T0.ProtectionManager) self).proxyServerWrapper = o0;
                    api.com.adguard.corelibs.proxy.ProxyUtils.setFakeDnsForOutboundProxy(o0);
                    o1 = ((api.T0.ProtectionManager) self).fakeDns;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    api.x3.CloseableExtensions.a(o1);
                case 6:
                    ((api.T0.ProtectionManager) self).fakeDns = o0;
                    o1 = ((api.T0.ProtectionManager) self).configuration;
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.T0.Configuration) o1).getParamsFromProtectionSettings();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.Y0.ProtectionSettingsManager$b) o1).e();
                    block = 10; continue;
                case 9:
                    o1 = o0;
                case 10:
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    i1 = -1;
                    block = 13; continue;
                case 12:
                    o2 = api.T0.ProtectionManager$g.b;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 13:
                    i2 = 1;
                    if (i1 == i2) { block = 17; continue; }
                case 14:
                    i2 = 2;
                    if (i1 == i2) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    o1 = ((api.T0.ProtectionManager) self).routingManager;
                    ((api.i1.RoutingManager) o1).q();
                    block = 18; continue;
                case 17:
                    ((api.T0.ProtectionManager) self).f1();
                case 18:
                    ((api.T0.ProtectionManager) self).configuration = o0;
                    return;
            }
        }
    }

    /** f0()Z */
    public static int f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = "Request \'check the restart is needed\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o1 = ((api.T0.ProtectionManager) self).configuration;
                    i2 = 1;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "The current configuration is null, let\'s restart the protection";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    return i2;
                case 2:
                    o3 = "Let\'s create a new configuration to compare with the existing one";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o3);
                    o3 = ((api.T0.Configuration) o1).getFunctionalityState();
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = api.T0.ProtectionManager.m0(self, o3, i6, i4, o5);
                    ((api.T0.ProtectionManager) self).p0(o3);
                    o4 = "The new configuration is created, let\'s compare with the existing one";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    i2 = i2 ^ i4;
                    if (i2 == 0) { block = 34; continue; }
                case 3:
                    o4 = api.f7.q.c();
                    i5 = ((api.T0.Configuration) o1).getActiveIPv6InterfaceExists();
                    i6 = ((api.T0.Configuration) o3).getActiveIPv6InterfaceExists();
                    if (i5 == i6) { block = 5; continue; }
                case 4:
                    o5 = "activeIPv6InterfaceExists";
                    ((api.java.util.List) o4).add(o5);
                case 5:
                    o5 = ((api.T0.Configuration) o1).getParamsFromDnsFiltering();
                    o6 = ((api.T0.Configuration) o3).getParamsFromDnsFiltering();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o5 = "paramsFromDnsFiltering";
                    ((api.java.util.List) o4).add(o5);
                case 7:
                    o5 = ((api.T0.Configuration) o1).getParamsFromFiltering();
                    o6 = ((api.T0.Configuration) o3).getParamsFromFiltering();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    o5 = "paramsFromFiltering";
                    ((api.java.util.List) o4).add(o5);
                case 9:
                    o5 = ((api.T0.Configuration) o1).getParamsFromProtectionSettings();
                    o6 = ((api.T0.Configuration) o3).getParamsFromProtectionSettings();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 11; continue; }
                case 10:
                    o5 = "paramsFromProtectionSettings";
                    ((api.java.util.List) o4).add(o5);
                case 11:
                    o5 = ((api.T0.Configuration) o1).getParamsFromVpnSettings();
                    o6 = ((api.T0.Configuration) o3).getParamsFromVpnSettings();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 13; continue; }
                case 12:
                    o5 = "paramsFromVpnSettings";
                    ((api.java.util.List) o4).add(o5);
                case 13:
                    o5 = ((api.T0.Configuration) o1).getParamsFromExtensions();
                    o6 = ((api.T0.Configuration) o3).getParamsFromExtensions();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    o5 = "paramsFromExtensions";
                    ((api.java.util.List) o4).add(o5);
                case 15:
                    o5 = ((api.T0.Configuration) o1).getParamsFromOutboundProxy();
                    o6 = ((api.T0.Configuration) o3).getParamsFromOutboundProxy();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    o5 = "paramsFromOutboundProxy";
                    ((api.java.util.List) o4).add(o5);
                case 17:
                    o5 = ((api.T0.Configuration) o1).getParamsFromHttpsFiltering();
                    o6 = ((api.T0.Configuration) o3).getParamsFromHttpsFiltering();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 19; continue; }
                case 18:
                    o5 = "paramsFromHttpsFiltering";
                    ((api.java.util.List) o4).add(o5);
                case 19:
                    o5 = ((api.T0.Configuration) o1).getParamsFromRouting();
                    o6 = ((api.T0.Configuration) o3).getParamsFromRouting();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 21; continue; }
                case 20:
                    o5 = "paramsFromRouting";
                    ((api.java.util.List) o4).add(o5);
                case 21:
                    o5 = ((api.T0.Configuration) o1).getFunctionalityState();
                    o6 = ((api.T0.Configuration) o3).getFunctionalityState();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 23; continue; }
                case 22:
                    o5 = "functionalityState";
                    ((api.java.util.List) o4).add(o5);
                case 23:
                    i5 = ((api.T0.Configuration) o1).getFullFunctionalityAvailable();
                    i6 = ((api.T0.Configuration) o3).getFullFunctionalityAvailable();
                    if (i5 == i6) { block = 25; continue; }
                case 24:
                    o5 = "fullFunctionalityAvailable";
                    ((api.java.util.List) o4).add(o5);
                case 25:
                    o5 = ((api.T0.Configuration) o1).getPermissionsChecker();
                    o6 = ((api.T0.Configuration) o3).getPermissionsChecker();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 27; continue; }
                case 26:
                    o5 = "permissionsChecker";
                    ((api.java.util.List) o4).add(o5);
                case 27:
                    o5 = ((api.T0.Configuration) o1).getExcludedApps();
                    o6 = ((api.T0.Configuration) o3).getExcludedApps();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 29; continue; }
                case 28:
                    o5 = "excludedApps";
                    ((api.java.util.List) o4).add(o5);
                case 29:
                    o5 = ((api.T0.Configuration) o1).getBypassQuicPackageExclusions();
                    o6 = ((api.T0.Configuration) o3).getBypassQuicPackageExclusions();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 31; continue; }
                case 30:
                    o5 = "bypassQuicPackageExclusions";
                    ((api.java.util.List) o4).add(o5);
                case 31:
                    o1 = ((api.T0.Configuration) o1).getNetworkRules();
                    o3 = ((api.T0.Configuration) o3).getNetworkRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    o1 = "networkRules";
                    ((api.java.util.List) o4).add(o1);
                case 33:
                    o5 = api.f7.q.a(o4);
                    i12 = 62;
                    i13 = 0;
                    o13 = null;
                    o6 = ", ";
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = api.f7.q.u0(o5, o6, o7, o8, i9, o10, o11, i12, o13);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The fields differ in the configurations: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                case 34:
                    return i2;
            }
        }
    }

    /** f1()Z */
    public static int f1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o16 = null;
        int i1 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l1 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = ((api.T0.ProtectionManager) o0).bus;
                    o4 = ((api.T0.ProtectionManager) o0).threading;
                    o4 = ((api.m3.Threading) o4).getBackground();
                    o5 = api.com.adguard.android.service.vpn.SupportClasses.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    i15 = 1;
                    o7 = new api.kotlin.reflect.KClass[i15];
                    i16 = 0;
                    o16 = null;
                    ((Object[]) o7)[i16] = o5;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Start terminating the local VPN service ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(l1);
                    o8 = ((api.java.lang.StringBuilder) o5).$toString();
                    o12 = api.T0.ProtectionManager$P0.$allocate();
                    ((api.T0.ProtectionManager$P0) o12).$init(o0);
                    i13 = 224;
                    i14 = 0;
                    o14 = null;
                    l5 = 60000L;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = api.m3.ChannelExtensions.b(o3, o4, l5, o7, o8, i9, i10, o11, o12, i13, o14);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.service.vpn.SupportClasses.class);
                    o2 = api.T0.ProtectionManager.R;
                    o3 = "stopLocalVpnServiceSync koko 12";
                    ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.service.vpn.SupportClasses) o1).getState();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = api.com.adguard.android.service.vpn.SupportClasses$b.Stopped;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i15 = i16;
                case 6:
                    return i15;
            }
        }
    }

    /** g0([LT0/i$d;)Z */
    public static int g0(Object self, Object states) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.T0.ProtectionManager) self).getStateInfo();
        o0 = ((api.T0.StateInfo) o0).f();
        iA1 = api.f7.i.D(states, o0);
        return iA1;
    }

    /** g1()V */
    public static void g1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager.R;
                    o1 = ((api.T0.ProtectionManager) self).getStateInfo();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'stop synchronously\' received, current state info: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    o1 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i2 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o1).$init(i2);
                    o3 = ((api.T0.ProtectionManager) self).flowKeeper;
                    o4 = api.T0.ProtectionManager$Q0.$allocate();
                    ((api.T0.ProtectionManager$Q0) o4).$init(self, o1);
                    o4 = api.o3.FlowOperations$j.a(o4);
                    o5 = api.T0.ProtectionManager$R0.$allocate();
                    ((api.T0.ProtectionManager$R0) o5).$init(self);
                    o5 = api.o3.FlowOperations$j.b(o5);
                    o6 = api.T0.ProtectionManager$S0.$allocate();
                    ((api.T0.ProtectionManager$S0) o6).$init(self, o1);
                    o6 = api.o3.FlowOperations$j.b(o6);
                    i7 = 3;
                    o7 = new api.o3.FlowOperations$h[i7];
                    i8 = 0;
                    o8 = null;
                    ((Object[]) o7)[i8] = o4;
                    ((Object[]) o7)[i2] = o5;
                    i4 = 2;
                    ((Object[]) o7)[i4] = o6;
                    o4 = "stop";
                    ((api.o3.FlowKeeper) o3).d(o4, o7);
                    l3 = 30000L;
                    o5 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    ((api.java.util.concurrent.CountDownLatch) o1).await(l3, o5);
                    l3 = ((api.java.util.concurrent.CountDownLatch) o1).getCount();
                    l5 = 0L;
                    i1 = Long.compare(l3, l5);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = i8;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Request \'stop synchronously\' is finished to process, the protection has been stopped: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    return;
            }
        }
    }

    /** h0([LT0/i$d;)Z */
    public static int h0(Object self, Object states) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.T0.ProtectionManager) self).getStateInfo();
        o0 = ((api.T0.StateInfo) o0).f();
        iA1 = api.f7.i.D(states, o0);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** h1(Ljava/util/List;)Ljava/lang/String; */
    public static Object h1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.x3.StringListExtensions.b(arg1);
        i7 = 62;
        i8 = 0;
        o8 = null;
        o1 = "\n";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
        return arg1;
    }

    /** i0(Ljava/util/List;)LT3/a; */
    public static Object i0(Object self, Object installedPackageNames) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).protectionSettingsManager;
                    o0 = ((api.Y0.ProtectionSettingsManager) o0).X();
                    o0 = api.x3.CharSequenceExtensions.c(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.java.util.List) installedPackageNames).contains(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    installedPackageNames = api.T3.ExcludedApps.$allocate();
                    o0 = ((api.T0.ProtectionManager) self).context;
                    ((api.T3.ExcludedApps) installedPackageNames).$init(o1, o0);
                    return installedPackageNames;
            }
        }
    }

    /** i1(Lcom/adguard/android/management/https/HttpsFilteringMode;)Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode; */
    public static Object i1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T0.ProtectionManager$g.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$Mode.BLACKLIST;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$Mode.WHITELIST;
                case 5:
                    return arg1;
            }
        }
    }

    /** j0(Ljava/util/Map;Z)LT3/a; */
    public static Object j0(Object self, Object filteringPermissions, int collectiveWorkInIntegration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).protectionSettingsManager;
                    o0 = ((api.Y0.ProtectionSettingsManager) o0).L1();
                    o0 = api.x3.CharSequenceExtensions.c(o0);
                    o1 = ((api.T0.ProtectionManager) self).configurations;
                    o1 = ((api.D1.Configurations) o1).r();
                    ((api.java.util.List) o0).add(o1);
                    if (collectiveWorkInIntegration == 0) { block = 2; continue; }
                case 1:
                    oA2 = "com.adguard.vpn";
                    ((api.java.util.List) o0).add(oA2);
                case 2:
                    filteringPermissions = ((api.java.util.Map) filteringPermissions).values();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    filteringPermissions = ((api.java.lang.Iterable) filteringPermissions).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) filteringPermissions).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) filteringPermissions).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.F.FilteringPermissionsBundle.class);
                    o2 = ((api.z1.PersistentFilteringPermissionsBundle) o2).getFilterTraffic();
                    o3 = api.java.lang.Boolean.FALSE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) oA2).add(o1);
                    block = 3; continue;
                case 6:
                    filteringPermissions = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) filteringPermissions).$init();
                    oA2 = ((api.java.lang.Iterable) oA2).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) oA2).next();
                    o1 = bridge.Runtime.cast(o1, api.F.FilteringPermissionsBundle.class);
                    o1 = ((api.z1.PersistentFilteringPermissionsBundle) o1).getPackageNames();
                    api.f7.q.C(filteringPermissions, o1);
                    block = 7; continue;
                case 9:
                    ((api.java.util.List) o0).addAll(filteringPermissions);
                    filteringPermissions = api.k3.AndroidVersion.a;
                    iA1 = ((api.k3.AndroidVersion) filteringPermissions).isAndroidR();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    filteringPermissions = "com.android.providers.downloads";
                    ((api.java.util.List) o0).remove(filteringPermissions);
                    filteringPermissions = "com.android.providers.downloads.ui";
                    ((api.java.util.List) o0).remove(filteringPermissions);
                    filteringPermissions = "com.coloros.providers.downloads.ui";
                    ((api.java.util.List) o0).remove(filteringPermissions);
                case 11:
                    filteringPermissions = api.T3.ExcludedApps.$allocate();
                    oA2 = ((api.T0.ProtectionManager) self).context;
                    ((api.T3.ExcludedApps) filteringPermissions).$init(o0, oA2);
                    return filteringPermissions;
            }
        }
    }

    /** j1(LT3/a;)Ljava/util/List; */
    public static Object j1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.T3.ExcludedApps) arg1).getAppsMap();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Map) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "name=[";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o2 = "], uid=[";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** k0(Lcom/adguard/android/storage/RoutingMode;)Ljava/util/List; */
    public static Object k0(Object self, Object routingMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i7 = 0, i10 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.T0.ProtectionManager) o0).fakeDns;
                    i3 = 53;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.corelibs.network.FakeDns) o2).getListenPort();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o11 = api.z1.PortRange.$allocate();
                    ((api.z1.PortRange) o11).$init(i3, i3);
                    o12 = api.T0.NetworkRule.$allocate();
                    o13 = api.T0.NetworkRule$a.Redirect;
                    o6 = api.com.adguard.corelibs.network.Protocol.TCP;
                    i7 = 0;
                    o7 = null;
                    o9 = "127.0.0.1";
                    o4 = o12;
                    o5 = o13;
                    o8 = o11;
                    i10 = i2;
                    ((api.T0.NetworkRule) o4).$init(o5, o6, o7, o8, o9, i10);
                    ((api.java.util.ArrayList) o1).add(o12);
                    o12 = api.T0.NetworkRule.$allocate();
                    o6 = api.com.adguard.corelibs.network.Protocol.UDP;
                    o9 = "127.0.0.1";
                    o4 = o12;
                    ((api.T0.NetworkRule) o4).$init(o5, o6, o7, o8, o9, i10);
                    ((api.java.util.ArrayList) o1).add(o12);
                case 2:
                    o2 = ((api.T0.ProtectionManager) o0).proxyServerWrapper;
                    if (o2 == null) { block = 10; continue; }
                case 3:
                    o2 = ((api.W0.ProxyServerWrapper) o2).getListenPort();
                    if (o2 == null) { block = 10; continue; }
                case 4:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o4 = ((api.T0.ProtectionManager) o0).protectionSettingsManager;
                    o4 = ((api.Y0.ProtectionSettingsManager) o4).x();
                    o11 = ((api.java.lang.Iterable) o4).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o11).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o11).next();
                    o12 = o4;
                    o12 = bridge.Runtime.cast(o12, api.z1.PortRange.class);
                    o13 = api.T0.NetworkRule.$allocate();
                    o14 = api.T0.NetworkRule$a.Redirect;
                    o6 = api.com.adguard.corelibs.network.Protocol.TCP;
                    i7 = 0;
                    o7 = null;
                    o9 = "127.0.0.1";
                    o4 = o13;
                    o5 = o14;
                    o8 = o12;
                    i10 = i2;
                    ((api.T0.NetworkRule) o4).$init(o5, o6, o7, o8, o9, i10);
                    o4 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    o15 = routingMode;
                    if (o15 != o4) { block = 8; continue; }
                case 7:
                    o16 = api.T0.NetworkRule.$allocate();
                    o6 = api.com.adguard.corelibs.network.Protocol.IQUIC;
                    i7 = 0;
                    o7 = null;
                    o9 = "127.0.0.1";
                    o4 = o16;
                    o5 = o14;
                    o8 = o12;
                    i10 = i2;
                    ((api.T0.NetworkRule) o4).$init(o5, o6, o7, o8, o9, i10);
                    block = 9; continue;
                case 8:
                    i16 = 0;
                    o16 = null;
                    o4 = o16;
                case 9:
                    o4 = new api.T0.NetworkRule[] {(api.T0.NetworkRule) o13, (api.T0.NetworkRule) o4};
                    o4 = api.f7.q.r(o4);
                    api.f7.q.C(o1, o4);
                    block = 5; continue;
                case 10:
                    o2 = ((api.T0.ProtectionManager) o0).dnsProxyWrapper;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    i2 = ((api.V0.DnsProxyWrapper) o2).getListenPort();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o11 = api.z1.PortRange.$allocate();
                    ((api.z1.PortRange) o11).$init(i3, i3);
                    o3 = api.T0.NetworkRule.$allocate();
                    o12 = api.T0.NetworkRule$a.Redirect;
                    o6 = api.com.adguard.corelibs.network.Protocol.TCP;
                    i7 = 0;
                    o7 = null;
                    o9 = "127.0.0.1";
                    o4 = o3;
                    o5 = o12;
                    o8 = o11;
                    i10 = i2;
                    ((api.T0.NetworkRule) o4).$init(o5, o6, o7, o8, o9, i10);
                    ((api.java.util.ArrayList) o1).add(o3);
                    o3 = api.T0.NetworkRule.$allocate();
                    o6 = api.com.adguard.corelibs.network.Protocol.UDP;
                    o9 = "127.0.0.1";
                    o4 = o3;
                    ((api.T0.NetworkRule) o4).$init(o5, o6, o7, o8, o9, i10);
                    ((api.java.util.ArrayList) o1).add(o3);
                case 12:
                    o1 = api.f7.q.c0(o1);
                    return o1;
            }
        }
    }

    /** k1(LJ/l;)Ljava/lang/String; */
    public static Object k1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "null";
                    return arg1;
                case 2:
                    i0 = ((api.J.HttpsFilteringState) arg1).getHttpsFilteringEnabled();
                    o1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.J.CertificateInfo) o1).g();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o3 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.J.CertificateInfo) o3).e();
                    block = 8; continue;
                case 7:
                    o3 = o2;
                case 8:
                    o4 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o4 == null) { block = 11; continue; }
                case 9:
                    o4 = ((api.J.CertificateInfo) o4).f();
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    l4 = ((api.java.util.Date) o4).getTime();
                    o4 = api.java.lang.Long.valueOf(l4);
                    block = 12; continue;
                case 11:
                    o4 = o2;
                case 12:
                    o5 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    o5 = ((api.J.CertificateInfo) o5).c();
                    block = 15; continue;
                case 14:
                    o5 = o2;
                case 15:
                    arg1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (arg1 == null) { block = 18; continue; }
                case 16:
                    arg1 = ((api.J.CertificateInfo) arg1).d();
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    l6 = ((api.java.util.Date) arg1).getTime();
                    o2 = api.java.lang.Long.valueOf(l6);
                case 18:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o6 = "enabled=[";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    o0 = "], state=[";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    o0 = "], personal name=[";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o0 = "], personal validation date=[";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o4);
                    o0 = "], intermediate name =[";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    o0 = "], intermediate validation date=[";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o2);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** l0(Ln0/d;Z)LT0/a; */
    public static Object l0(Object self, Object functionalityState, int populateRules) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.T0.ProtectionManager.R;
                    o2 = "Request \'create a configuration partially\' received";
                    ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                    o1 = api.G5.Networker.n;
                    o2 = ((api.T0.ProtectionManager) o0).context;
                    i2 = ((api.G5.Networker) o1).C(o2);
                    o1 = ((api.T0.ProtectionManager) o0).appsProvider;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    o1 = api.h.ManagedAppsProvider$a.a(o1, i3, i4, o5);
                    o6 = ((api.T0.ProtectionManager) o0).filteringManager;
                    o13 = ((api.com.adguard.android.management.filtering.FilteringManager) o6).C1();
                    o6 = ((api.T0.ProtectionManager) o0).plusManager;
                    i7 = 3;
                    o6 = api.K0.PlusManager$b.a(o6, o5, o5, i7, o5);
                    i14 = api.M0.PlusStateExtensions.a(o6);
                    o6 = ((api.T0.ProtectionManager) o0).outboundProxyManager;
                    if (functionalityState == null) { block = 3; continue; }
                case 1:
                    i8 = ((api.n0.ProtectionFunctionalityState) functionalityState).a();
                    if (i8 != i4) { block = 3; continue; }
                case 2:
                    i8 = i4;
                    block = 4; continue;
                case 3:
                    i8 = i3;
                case 4:
                    o17 = ((api.I0.OutboundProxyManager) o6).b(i8);
                    if (functionalityState == null) { block = 9; continue; }
                case 5:
                    i6 = ((api.n0.ProtectionFunctionalityState) functionalityState).a();
                    if (i6 != i4) { block = 9; continue; }
                case 6:
                    o6 = ((api.n0.ProtectionFunctionalityState) functionalityState).e();
                    o8 = api.com.adguard.kit.integration.WorkState.CollectiveWork;
                    if (o6 != o8) { block = 9; continue; }
                case 7:
                    o6 = ((api.T0.ProtectionManager) o0).outboundProxyConfigProvider;
                    i8 = ((api.n0.ProtectionFunctionalityState) functionalityState).c();
                    o9 = ((api.n0.ProtectionFunctionalityState) functionalityState).d();
                    o10 = ((api.n0.ProtectionFunctionalityState) functionalityState).b();
                    o6 = ((api.U0.OutboundProxyConfigProvider) o6).c(i8, o9, o10);
                case 8:
                    o18 = o6;
                    block = 10; continue;
                case 9:
                    o6 = ((api.I0.OutboundProxyManager$b) o17).a();
                    o6 = ((api.T0.ProtectionManager) o0).m1(o6);
                    block = 8; continue;
                case 10:
                    o6 = ((api.T0.ProtectionManager) o0).protectionSettingsManager;
                    o19 = ((api.Y0.ProtectionSettingsManager) o6).R2();
                    o6 = ((api.T0.ProtectionManager) o0).httpsFilteringManager;
                    o20 = ((api.J.HttpsFilteringManager) o6).R2();
                    if (o20 == null) { block = 13; continue; }
                case 11:
                    o6 = ((api.J.HttpsFilteringManager$e) o20).h();
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    i6 = ((api.J.HttpsFilteringState) o6).getHttpsFilteringEnabled();
                    block = 14; continue;
                case 13:
                    i6 = i3;
                case 14:
                    if (o20 == null) { block = 16; continue; }
                case 15:
                    i8 = ((api.J.HttpsFilteringManager$e) o20).e();
                    block = 17; continue;
                case 16:
                    i8 = i3;
                case 17:
                    o9 = ((api.Y0.ProtectionSettingsManager$b) o19).e();
                    o10 = api.T0.ProtectionManager$g.b;
                    i9 = ((api.java.lang.Enum) o9).ordinal();
                    i9 = ((int[]) o10)[i9];
                    if (i9 == i4) { block = 32; continue; }
                case 18:
                    i10 = 2;
                    if (i9 == i10) { block = 27; continue; }
                case 19:
                    if (i9 != i7) { block = 26; continue; }
                case 20:
                    o7 = api.k3.AndroidVersion.a;
                    i7 = ((api.k3.AndroidVersion) o7).isAndroidQOrNewer();
                    if (i7 == 0) { block = 32; continue; }
                case 21:
                    o5 = api.I5.Scp343.a;
                    o7 = ((api.I5.Scp343) o5).f();
                    o9 = api.I5.RootState$a.a;
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o9);
                    if (i7 != 0) { block = 24; continue; }
                case 22:
                    i5 = ((api.I5.Scp343) o5).g();
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    i5 = i4;
                    block = 25; continue;
                case 24:
                    i5 = i3;
                case 25:
                    o5 = api.java.lang.Boolean.valueOf(i5);
                    block = 32; continue;
                case 26:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
                case 27:
                    o5 = api.I5.Scp343.a;
                    o7 = ((api.I5.Scp343) o5).f();
                    o9 = api.I5.RootState$a.a;
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o9);
                    if (i7 != 0) { block = 30; continue; }
                case 28:
                    i5 = ((api.I5.Scp343) o5).g();
                    if (i5 == 0) { block = 30; continue; }
                case 29:
                    i5 = i4;
                    block = 31; continue;
                case 30:
                    i5 = i3;
                case 31:
                    o5 = api.java.lang.Boolean.valueOf(i5);
                case 32:
                    if (populateRules == 0) { block = 35; continue; }
                case 33:
                    o7 = ((api.T0.ProtectionManager) o0).filteringManager;
                    o7 = ((api.com.adguard.android.management.filtering.FilteringManager) o7).a9(i14);
                case 34:
                    o21 = o7;
                    block = 36; continue;
                case 35:
                    o7 = ((api.T0.ProtectionManager) o0).filteringManager;
                    o7 = ((api.com.adguard.android.management.filtering.FilteringManager) o7).b(i14);
                    block = 34; continue;
                case 36:
                    o7 = ((api.T0.ProtectionManager) o0).dnsFilteringManager;
                    i9 = ((api.Y0.ProtectionSettingsManager$b) o19).c();
                    o22 = ((api.y.DnsFilteringManager) o7).mb(i9, i6, i8);
                    o6 = ((api.T0.ProtectionManager) o0).vpnSettingsManager;
                    o7 = ((api.Y0.ProtectionSettingsManager$b) o19).e();
                    o23 = ((api.l1.VpnSettingsManager) o6).d9(o7);
                    o6 = ((api.T0.ProtectionManager) o0).extensionsManager;
                    o24 = ((api.C.d) o6).b(i14);
                    o6 = ((api.T0.ProtectionManager) o0).routingManager;
                    i7 = ((api.Y0.ProtectionSettingsManager$b) o19).c();
                    o8 = ((api.Y0.ProtectionSettingsManager$b) o19).e();
                    o25 = ((api.i1.RoutingManager) o6).g(i2, i7, o8);
                    o26 = api.T0.PermissionsChecker.$allocate();
                    o9 = ((api.I0.OutboundProxyManager$b) o17).b();
                    o10 = ((api.T0.ProtectionManager) o0).browsersManager;
                    o6 = ((api.T0.ProtectionManager) o0).httpsFilteringManager;
                    o12 = ((api.J.HttpsFilteringManager) o6).m4();
                    o6 = o26;
                    o7 = o1;
                    o8 = o13;
                    i11 = i14;
                    ((api.T0.PermissionsChecker) o6).$init(o7, o8, o9, o10, i11, o12);
                    if (functionalityState == null) { block = 39; continue; }
                case 37:
                    i6 = ((api.n0.ProtectionFunctionalityState) functionalityState).a();
                    if (i6 != i4) { block = 39; continue; }
                case 38:
                    i3 = i4;
                case 39:
                    o27 = ((api.T0.ProtectionManager) o0).j0(o13, i3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 40:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 42; continue; }
                case 41:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = ((api.h.AppsProvider$d) o4).b();
                    ((api.java.util.Collection) o3).add(o4);
                    block = 40; continue;
                case 42:
                    o15 = ((api.T0.ProtectionManager) o0).i0(o3);
                    o1 = api.t.ConnectionsManager.$allocate();
                    o16 = o1;
                    o3 = ((api.T0.ProtectionManager) o0).context;
                    ((api.t.ConnectionsManager) o1).$init(o3, o5);
                    o28 = api.T0.Configuration.$allocate();
                    o1 = o28;
                    o3 = o22;
                    o4 = o21;
                    o5 = o19;
                    o6 = o23;
                    o7 = o24;
                    o8 = o17;
                    o9 = o20;
                    o10 = o25;
                    o11 = functionalityState;
                    i12 = i14;
                    o13 = o26;
                    o14 = o27;
                    o17 = o18;
                    ((api.T0.Configuration) o1).$init(i2, o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, o13, o14, o15, o16, o17);
                    return o28;
            }
        }
    }

    /** l1(Lcom/adguard/dnslibs/proxy/FilterParams;)Ljava/lang/String; */
    public static Object l1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.dnslibs.proxy.FilterParams) arg1).isInMemory();
                    o1 = "]";
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.dnslibs.proxy.FilterParams) arg1).getData();
                    i0 = ((api.java.lang.String) o0).length();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "length=[";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                case 2:
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.adguard.dnslibs.proxy.FilterParams) arg1).getData();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "path=[";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    block = 2; continue;
                case 4:
                    i2 = ((api.com.adguard.dnslibs.proxy.FilterParams) arg1).getId();
                    i3 = ((api.com.adguard.dnslibs.proxy.FilterParams) arg1).isInMemory();
                    iA1 = ((api.com.adguard.dnslibs.proxy.FilterParams) arg1).$hashCode();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "id=[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = "], ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ", isInMemory=[";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append$2(i3);
                    o0 = "], hash=[";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(iA1);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    return arg1;
            }
        }
    }

    /** m1(LI0/d$b$a;)LI0/c; */
    public static Object m1(Object self, Object outboundProxyParams) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (outboundProxyParams == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I0.OutboundProxyManager$b$a) outboundProxyParams).a();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = ((api.I0.OutboundProxyManager$b$a) outboundProxyParams).a();
                    i0 = ((api.I0.OutboundProxy) o0).getOrbotIntegration();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.T0.ProtectionManager) self).outboundProxyManager;
                    ((api.I0.OutboundProxyManager) o0).Va();
                case 7:
                    outboundProxyParams = ((api.I0.OutboundProxyManager$b$a) outboundProxyParams).a();
                    return outboundProxyParams;
            }
        }
    }

    /** n0(LT0/a;)Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering; */
    public static Object n0(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.Configuration) configuration).getParamsFromHttpsFiltering();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.J.HttpsFilteringManager$e) o0).h();
                    i2 = ((api.J.HttpsFilteringState) o2).getHttpsFilteringAvailable();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o2 = api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering.$allocate();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).$init();
                    o3 = ((api.J.HttpsFilteringManager$e) o0).h();
                    o3 = ((api.J.HttpsFilteringState) o3).getCertificateInfo();
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    o3 = ((api.J.CertificateInfo) o3).a();
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = ((api.J.CertKeyPair) o3).a();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setRootCertificate(o4);
                    o3 = ((api.J.CertKeyPair) o3).c();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setRootCertificateKey(o3);
                case 7:
                    o3 = ((api.J.HttpsFilteringManager$e) o0).h();
                    o3 = ((api.J.HttpsFilteringState) o3).getCertificateInfo();
                    if (o3 == null) { block = 13; continue; }
                case 8:
                    o3 = ((api.J.CertificateInfo) o3).b();
                    if (o3 == null) { block = 13; continue; }
                case 9:
                    o4 = ((api.J.HttpsFilteringManager$e) o0).h();
                    i4 = ((api.J.HttpsFilteringState) o4).getIntermediateCertificateIsInstalledInUserStore();
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o1 = o3;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o3 = ((api.J.CertKeyPair) o1).a();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setSecondaryCertificate(o3);
                    o1 = ((api.J.CertKeyPair) o1).c();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setSecondaryCertificateKey(o1);
                case 13:
                    o1 = ((api.J.HttpsFilteringManager$e) o0).g();
                    o1 = ((api.T0.ProtectionManager) self).i1(o1);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setMode(o1);
                    o1 = ((api.J.HttpsFilteringManager$e) o0).g();
                    o3 = api.T0.ProtectionManager$g.c;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                    i3 = 1;
                    if (i1 == i3) { block = 17; continue; }
                case 14:
                    i3 = 2;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    o1 = ((api.J.HttpsFilteringManager$e) o0).f();
                    o1 = ((api.T0.ProtectionManager) self).h1(o1);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setBlacklist(o1);
                    block = 18; continue;
                case 17:
                    o1 = ((api.J.HttpsFilteringManager$e) o0).f();
                    o1 = ((api.T0.ProtectionManager) self).h1(o1);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setWhitelist(o1);
                case 18:
                    i1 = ((api.J.HttpsFilteringManager$e) o0).d();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setFilterEvCertificates(i1);
                    i1 = ((api.J.HttpsFilteringManager$e) o0).b();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setEnableTLS13(i1);
                    o1 = "";
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setAlwaysFilterEvDomainList(o1);
                    o1 = ((api.T0.ProtectionManager) self).protectionSettingsManager;
                    o1 = ((api.Y0.ProtectionSettingsManager) o1).f2();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setCertificatesCache(o1);
                    i1 = ((api.J.HttpsFilteringManager$e) o0).e();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setHttp3FilteringEnabled(i1);
                    i1 = ((api.J.HttpsFilteringManager$e) o0).i();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setOcspCheckEnable(i1);
                    i0 = ((api.J.HttpsFilteringManager$e) o0).c();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setEnforceCertificateTransparency(i0);
                    o0 = ((api.T0.Configuration) configuration).getLocalDnsProxyTcpPortForFilterSecureDns();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$FilterSecureDns.$allocate();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$FilterSecureDns) o1).$init();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$FilterSecureDns) o1).setLocalDnsProxyTcpPort(i0);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setFilterSecureDns(o1);
                case 20:
                    configuration = ((api.T0.Configuration) configuration).getLocalDnsProxyTcpPortForEchClient();
                    if (configuration == null) { block = 22; continue; }
                case 21:
                    iA1 = ((api.java.lang.Number) configuration).intValue();
                    o0 = api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$EchClient.$allocate();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$EchClient) o0).$init();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering$EchClient) o0).setLocalDnsProxyTcpPort(iA1);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setEchClient(o0);
                case 22:
                    configuration = api.com.adguard.corelibs.proxy.ProxyServerConfig$PerAppTrustConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$PerAppTrustConfig) configuration).$init();
                    o0 = "com.yandex.browser";
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$PerAppTrustConfig) configuration).setAppName(o0);
                    o0 = api.com.adguard.corelibs.proxy.ProxyServerConfig$HardcodedRootCert.RU;
                    o0 = ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HardcodedRootCert) o0).getAlias();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$PerAppTrustConfig) configuration).setAddTrusted(o0);
                    configuration = api.f7.q.e(configuration);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$HttpsFiltering) o2).setPerAppTrustConfigs(configuration);
                    return o2;
            }
        }
    }

    /** o0(LT0/a;)Lcom/adguard/corelibs/proxy/ProxyServerConfig; */
    public static Object o0(Object self, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.ProxyServerConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).$init();
                    o1 = ((api.T0.ProtectionManager) self).settingsManager;
                    o1 = ((api.a1.SettingsManager) o1).getApplicationId();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setApplicationId(o1);
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setLocalApiServerPort(i1);
                    o1 = ((api.T0.Configuration) configuration).getOutboundProxyConfiguration();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.I0.Extensions.a(o1);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setOutboundProxyConfig(o1);
                    o1 = ((api.T0.ProtectionManager) self).filteringConfigProvider;
                    o3 = ((api.T0.ProtectionManager) self).context;
                    o4 = ((api.T0.Configuration) configuration).getParamsFromFiltering();
                    o5 = ((api.T0.Configuration) configuration).getParamsFromExtensions();
                    o1 = ((api.U0.FilteringConfigProvider) o1).h(o3, o4, o5);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setFilteringConfig(o1);
                    o1 = ((api.T0.ProtectionManager) self).n0(configuration);
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setHttpsFilteringConfig(o1);
                    o1 = api.com.adguard.corelibs.proxy.ProxyServerConfig$Keepalive.$allocate();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$Keepalive) o1).$init();
                    o3 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    i3 = ((api.Y0.ProtectionSettingsManager$b) o3).h();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$Keepalive) o1).setTimeoutSeconds(i3);
                    o3 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    i3 = ((api.Y0.ProtectionSettingsManager$b) o3).f();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig$Keepalive) o1).setIdleTimeSeconds(i3);
                    o3 = ((api.T0.Configuration) configuration).getParamsFromProtectionSettings();
                    i3 = ((api.Y0.ProtectionSettingsManager$b) o3).g();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o2 = o1;
                case 5:
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setKeepalive(o2);
                    configuration = ((api.T0.Configuration) configuration).getLocalDnsProxyTcpPort();
                    if (configuration == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.Number) configuration).intValue();
                    ((api.com.adguard.corelibs.proxy.ProxyServerConfig) o0).setLocalDnsProxyTcpPort(iA1);
                case 7:
                    return o0;
            }
        }
    }

    /** p0(LT0/a;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.T0.ProtectionManager.R;
        o1 = "Request \'finish the configuration inflating\' received";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o0 = ((api.T0.Configuration) arg1).getParamsFromProtectionSettings();
        o0 = ((api.Y0.ProtectionSettingsManager$b) o0).e();
        o0 = ((api.T0.ProtectionManager) self).k0(o0);
        ((api.T0.Configuration) arg1).setNetworkRules(o0);
        return;
    }

    /** q0(Lcom/adguard/android/storage/RoutingMode;I)Ljava/net/InetSocketAddress; */
    public static Object q0(Object self, Object routingMode, int proxyPort) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.T0.ProtectionManager$g.b;
                        iA1 = ((api.java.lang.Enum) routingMode).ordinal();
                        iA1 = ((int[]) o0)[iA1];
                        i0 = 1;
                        i1 = 0;
                        o1 = null;
                        if (iA1 == i0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        i0 = 2;
                        if (iA1 == i0) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = 3;
                        if (iA1 != i0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        routingMode = api.java.net.InetSocketAddress.$allocate();
                        ((api.java.net.InetSocketAddress) routingMode).$init(proxyPort);
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        routingMode = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        routingMode = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) routingMode).$init();
                        throw (Throwable) routingMode;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        routingMode = api.java.net.InetSocketAddress.$allocate();
                        ((api.java.net.InetSocketAddress) routingMode).$init(i1);
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        routingMode = api.java.net.InetSocketAddress.$allocate();
                        oA2 = "127.0.0.1";
                        ((api.java.net.InetSocketAddress) routingMode).$init(oA2, i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    oA2 = api.T0.ProtectionManager.R;
                    o0 = "The error occurred while getting an address to start a proxy server";
                    ((api.C3.AsyncLoggerDecorator) oA2).error(o0, routingMode);
                    iA1 = 0;
                    routingMode = null;
                case 10:
                    return routingMode;
            }
        }
    }

    /** r0()Ln0/d; */
    public static Object r0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T0.ProtectionManager) self).getStateInfo();
        o0 = ((api.T0.StateInfo) o0).d();
        return o0;
    }

    /** s0()LT0/i; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T0.ProtectionManager) self).getStateInfo();
        return o0;
    }

    /** t0()Z */
    public static int getShowToastAfterProtectionRestart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.T0.ProtectionManager) self).devSettingsManager;
        i0 = ((api.v.DevSettingsManager) o0).c();
        return i0;
    }

    /** u0()LT0/i; */
    public static Object getStateInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).stateInfoSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.T0.ProtectionManager) self).stateInfo;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** v0(JS[B)V */
    public static void v0(Object self, long sessionId, int requestId, Object message) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.g(message, o0);
                    o0 = ((api.T0.ProtectionManager) self).dnsProxyWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.T0.ProtectionManager$l.$allocate();
                    ((api.T0.ProtectionManager$l) o1).$init(self, sessionId, requestId);
                    o0 = ((api.V0.DnsProxyWrapper) o0).v(message, o1);
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.T0.ProtectionManager) self).proxyServerWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.W0.ProxyServerWrapper) o0).K(sessionId, requestId, message);
                    oA1 = api.e7.Unit.a;
                case 4:
                    return;
            }
        }
    }

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.ProtectionManager) self).getStateInfo();
                    o0 = ((api.T0.StateInfo) o0).f();
                    o1 = api.T0.StateInfo$d.Paused;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.T0.ProtectionManager) self).getStateInfo();
                    o0 = ((api.T0.StateInfo) o0).e();
                    i0 = (o0 instanceof api.T0.StateInfo$c$e ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** x0()Z */
    public static int x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.T0.StateInfo$d.Started;
        o0 = new api.T0.StateInfo$d[] {(api.T0.StateInfo$d) o0};
        i0 = ((api.T0.ProtectionManager) self).g0(o0);
        return i0;
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.T0.StateInfo$d.Stopped;
        o0 = new api.T0.StateInfo$d[] {(api.T0.StateInfo$d) o0};
        i0 = ((api.T0.ProtectionManager) self).g0(o0);
        return i0;
    }

    /** z0()Z */
    public static int z0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.T0.StateInfo$d.Stopped;
        o1 = api.T0.StateInfo$d.Paused;
        o0 = new api.T0.StateInfo$d[] {(api.T0.StateInfo$d) o0, (api.T0.StateInfo$d) o1};
        i0 = ((api.T0.ProtectionManager) self).g0(o0);
        return i0;
    }
}
