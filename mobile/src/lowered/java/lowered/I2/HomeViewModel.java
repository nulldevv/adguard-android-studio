package lowered.I2;

/** HomeViewModel.kt (I2.G) */
public final class HomeViewModel {
    /** LI2/G$h; */
    public static Object Q;
    /** LC3/a; */
    public static Object R;
    /** Lg5/l; */
    public Object httpsFilteringStateLiveData;
    /** Lg5/l; */
    public Object applicationUpdateLiveData;
    /** Lm3/L; */
    public Object singleThreadForDialog;
    /** LI2/G$j; */
    public Object queueDialogsHandler;
    /** LC5/b; */
    public Object integrationStateHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** LC5/a; */
    public Object cardConfigurationHolder;
    /** LM2/a; */
    public Object homeCardsComposer;
    /** LC5/a; */
    public Object protectionConfigurationHolder;
    /** Lm3/H; */
    public Object pretendToApplyingChangesTaskId;
    /** Lm3/L; */
    public Object singleThreadForStatistics;
    /** Lm3/L; */
    public Object singleThreadForProtectionIcons;
    /** Lm3/L; */
    public Object singleThreadForProtectionConfiguration;
    /** Lm3/L; */
    public Object singleThreadForHttpsFilteringState;
    /** Lm3/L; */
    public Object singleThreadForApplicationUpdate;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** LI/a; */
    public Object homeStoryCardsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Ln0/b; */
    public Object integrationManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LT0/g; */
    public Object protectionManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** La1/a; */
    public Object settingsManager;
    /** LH/x; */
    public Object firewallManager;
    /** LQ0/a; */
    public Object processManager;
    /** LG0/c; */
    public Object notificationManager;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** Lx/a; */
    public Object distributionManager;
    /** Lm3/e; */
    public Object bus;
    /** LD1/h; */
    public Object links;
    /** Lk1/d; */
    public Object updateManager;
    /** LK3/b; */
    public Object experimentManager;
    /** LB/a; */
    public Object homeBasicLevelExperiment;
    /** Lm3/N; */
    public Object threading;
    /** Lg5/l; */
    public Object protectionIconsConfigurationLiveData;
    /** Lg5/l; */
    public Object integrationStateLiveData;
    /** Lg5/l; */
    public Object cardViewConfigurationLiveData;
    /** Lg5/l; */
    public Object protectionConfigurationLiveData;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.I2.HomeViewModel$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.HomeViewModel$h) o0).$init(o1);
        api.I2.HomeViewModel.Q = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.I2.HomeViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.I2.HomeViewModel.R = o0;
        return;
    }

    /** <init>(Lc1/n;Lj1/c;LI/a;LK0/a;Ln0/b;LJ/i;LT0/g;Ly/c;Lcom/adguard/android/management/filtering/a;La1/a;LH/x;LQ0/a;LG0/c;Lo/a;Lx/a;Lm3/e;LD1/h;Lk1/d;LK3/b;LB/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object statisticsManager, Object uiSettingsManager, Object homeStoryCardsManager, Object plusManager, Object integrationManager, Object httpsFilteringManager, Object protectionManager, Object dnsFilteringManager, Object filteringManager, Object settingsManager, Object firewallManager, Object processManager, Object notificationManager, Object androidPermissionManager, Object distributionManager, Object bus, Object links, Object updateManager, Object experimentManager, Object homeBasicLevelExperiment, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = self;
        o1 = statisticsManager;
        o2 = uiSettingsManager;
        o3 = homeStoryCardsManager;
        o4 = plusManager;
        o5 = integrationManager;
        o6 = httpsFilteringManager;
        o7 = protectionManager;
        o8 = dnsFilteringManager;
        o9 = filteringManager;
        o10 = settingsManager;
        o11 = firewallManager;
        o12 = processManager;
        o13 = notificationManager;
        o14 = androidPermissionManager;
        o15 = distributionManager;
        o0 = bus;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "homeStoryCardsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "bus";
        o15 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "links";
        o15 = links;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "updateManager";
        o15 = updateManager;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "experimentManager";
        o15 = experimentManager;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "homeBasicLevelExperiment";
        o15 = homeBasicLevelExperiment;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "eventsManager";
        o15 = eventsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "threading";
        o14 = threading;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = self;
        o14 = bus;
        ((api.M5.TelemetryViewModel) o0).$init(o15);
        ((api.I2.HomeViewModel) o0).statisticsManager = o1;
        ((api.I2.HomeViewModel) o0).uiSettingsManager = o2;
        ((api.I2.HomeViewModel) o0).homeStoryCardsManager = o3;
        ((api.I2.HomeViewModel) o0).plusManager = o4;
        ((api.I2.HomeViewModel) o0).integrationManager = o5;
        ((api.I2.HomeViewModel) o0).httpsFilteringManager = o6;
        ((api.I2.HomeViewModel) o0).protectionManager = o7;
        ((api.I2.HomeViewModel) o0).dnsFilteringManager = o8;
        ((api.I2.HomeViewModel) o0).filteringManager = o9;
        ((api.I2.HomeViewModel) o0).settingsManager = o10;
        ((api.I2.HomeViewModel) o0).firewallManager = o11;
        ((api.I2.HomeViewModel) o0).processManager = o12;
        ((api.I2.HomeViewModel) o0).notificationManager = o13;
        o1 = androidPermissionManager;
        o2 = threading;
        ((api.I2.HomeViewModel) o0).androidPermissionManager = o1;
        o1 = distributionManager;
        ((api.I2.HomeViewModel) o0).distributionManager = o1;
        ((api.I2.HomeViewModel) o0).bus = o14;
        o1 = links;
        o3 = updateManager;
        ((api.I2.HomeViewModel) o0).links = o1;
        ((api.I2.HomeViewModel) o0).updateManager = o3;
        o1 = experimentManager;
        o3 = homeBasicLevelExperiment;
        ((api.I2.HomeViewModel) o0).experimentManager = o1;
        ((api.I2.HomeViewModel) o0).homeBasicLevelExperiment = o3;
        ((api.I2.HomeViewModel) o0).threading = o2;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.HomeViewModel) o0).protectionIconsConfigurationLiveData = o1;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.HomeViewModel) o0).integrationStateLiveData = o1;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.HomeViewModel) o0).cardViewConfigurationLiveData = o1;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.HomeViewModel) o0).protectionConfigurationLiveData = o1;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.HomeViewModel) o0).httpsFilteringStateLiveData = o1;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.HomeViewModel) o0).applicationUpdateLiveData = o1;
        o1 = "home-dialog";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThreadForDialog = o1;
        o1 = api.I2.HomeViewModel$j.$allocate();
        o3 = api.I2.HomeViewModel$I.$allocate();
        ((api.I2.HomeViewModel$I) o3).$init(o0);
        o5 = api.I2.HomeViewModel$J.$allocate();
        ((api.I2.HomeViewModel$J) o5).$init(o0);
        ((api.I2.HomeViewModel$j) o1).$init(o3, o5);
        ((api.I2.HomeViewModel) o0).queueDialogsHandler = o1;
        o1 = api.C5.OptionalHolder.$allocate();
        i3 = 0;
        o3 = null;
        i5 = 1;
        ((api.C5.OptionalHolder) o1).$init(o3, i5, o3);
        ((api.I2.HomeViewModel) o0).integrationStateHolder = o1;
        o1 = "home_view_model";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThread = o1;
        o1 = api.C5.Holder.$allocate();
        o3 = api.f7.q.m();
        ((api.C5.Holder) o1).$init(o3);
        ((api.I2.HomeViewModel) o0).cardConfigurationHolder = o1;
        o1 = api.M2.HomeCardsComposer.$allocate();
        ((api.M2.HomeCardsComposer) o1).$init();
        ((api.I2.HomeViewModel) o0).homeCardsComposer = o1;
        o1 = api.C5.Holder.$allocate();
        o3 = api.I2.HomeViewModel$m.$allocate();
        o5 = api.T0.StateInfo.$allocate();
        o6 = api.T0.StateInfo$d.Stopped;
        ((api.T0.StateInfo) o5).$init(o6);
        o6 = api.I2.HomeViewModel$f$a.a;
        o4 = ((api.K0.PlusManager) plusManager).cb();
        o4 = ((api.I2.HomeViewModel) o0).b0(o4);
        i7 = 8;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        statisticsManager = o3;
        uiSettingsManager = o5;
        homeStoryCardsManager = o6;
        plusManager = o4;
        iA5 = i9;
        iA6 = i7;
        protectionManager = o8;
        ((api.I2.HomeViewModel$m) statisticsManager).$init(uiSettingsManager, homeStoryCardsManager, plusManager, iA5, iA6, protectionManager);
        ((api.C5.Holder) o1).$init(o3);
        ((api.I2.HomeViewModel) o0).protectionConfigurationHolder = o1;
        o1 = "home-statistics";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThreadForStatistics = o1;
        o1 = "home-protection-icon";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThreadForProtectionIcons = o1;
        o1 = "home-protection-state";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThreadForProtectionConfiguration = o1;
        o1 = "home-https-filtering";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThreadForHttpsFilteringState = o1;
        o1 = "home-app-update";
        o1 = ((api.m3.Threading) o2).b(o1);
        ((api.I2.HomeViewModel) o0).singleThreadForApplicationUpdate = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.I2.HomeViewModel) o0).subscriptions = o1;
        o2 = api.I2.HomeViewModel$a.$allocate();
        ((api.I2.HomeViewModel$a) o2).$init(o0);
        o3 = api.N0.PlusStateChanged.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 1;
        statisticsManager = bus;
        uiSettingsManager = o3;
        iA3 = i4;
        iA4 = i5;
        iA5 = i6;
        httpsFilteringManager = o2;
        o2 = ((api.m3.Bus$e) statisticsManager).b(uiSettingsManager, iA3, iA4, iA5, httpsFilteringManager);
        ((api.java.util.ArrayList) o1).add(o2);
        o2 = api.I2.HomeViewModel$b.$allocate();
        ((api.I2.HomeViewModel$b) o2).$init(o0);
        o3 = api.T0.StateInfo.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        i5 = 1;
        uiSettingsManager = o3;
        iA4 = i5;
        httpsFilteringManager = o2;
        o2 = ((api.m3.Bus$e) statisticsManager).b(uiSettingsManager, iA3, iA4, iA5, httpsFilteringManager);
        ((api.java.util.ArrayList) o1).add(o2);
        o2 = api.I2.HomeViewModel$c.$allocate();
        ((api.I2.HomeViewModel$c) o2).$init(o0);
        o3 = api.n0.IntegrationManager$c.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        uiSettingsManager = o3;
        httpsFilteringManager = o2;
        o2 = ((api.m3.Bus$e) statisticsManager).b(uiSettingsManager, iA3, iA4, iA5, httpsFilteringManager);
        ((api.java.util.ArrayList) o1).add(o2);
        o2 = api.I2.HomeViewModel$d.$allocate();
        ((api.I2.HomeViewModel$d) o2).$init(o0);
        o3 = api.e4.StorageChanged.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        i5 = 0;
        o5 = null;
        uiSettingsManager = o3;
        iA4 = i5;
        httpsFilteringManager = o2;
        o2 = ((api.m3.Bus$e) statisticsManager).b(uiSettingsManager, iA3, iA4, iA5, httpsFilteringManager);
        ((api.java.util.ArrayList) o1).add(o2);
        o1 = api.I2.HomeViewModel.R;
        o2 = "Home View Model is initialized";
        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
        return;
    }

    /** A(LI2/G;LN0/l;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).h0(arg2);
        return;
    }

    /** B(LI2/G;LT0/i;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).i0(arg2);
        return;
    }

    /** C(LI2/G;Le4/b;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).j0(arg2);
        return;
    }

    /** D(LI2/G;LI2/G$f$b$a;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).l0(arg2);
        return;
    }

    /** E(LI2/G;)V */
    public static void E(Object arg1) throws Throwable {
        ((api.I2.HomeViewModel) arg1).n0();
        return;
    }

    /** F(LI2/G;)Z */
    public static int F(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.HomeViewModel) arg1).w0();
        return iA0;
    }

    /** G(LI2/G;Lm3/H;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).pretendToApplyingChangesTaskId = arg2;
        return;
    }

    /** c(LI2/G;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.HomeViewModel) arg1).J();
        return iA0;
    }

    /** d(LI2/G;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.HomeViewModel) arg1).K();
        return;
    }

    /** e(LI2/G;)Lx/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).distributionManager;
        return arg1;
    }

    /** f(LI2/G;)Ly/c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** g(LI2/G;)Lcom/adguard/android/management/filtering/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).filteringManager;
        return arg1;
    }

    /** g0(Ln0/b$c;)V */
    public static void g0(Object self, Object event) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel) self).r0();
        o0 = ((api.I2.HomeViewModel) self).bus;
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.m3.Bus$e) o0).d(event);
        return;
    }

    /** h(LI2/G;)LH/x; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).firewallManager;
        return arg1;
    }

    /** h0(LN0/l;)V */
    public static void h0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionConfiguration;
        o1 = api.I2.HomeViewModel$w.$allocate();
        ((api.I2.HomeViewModel$w) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(LI2/G;)LI/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).homeStoryCardsManager;
        return arg1;
    }

    /** i0(LT0/i;)V */
    public static void i0(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$x.$allocate();
        ((api.I2.HomeViewModel$x) o1).$init(stateInfo, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(LI2/G;)LJ/i; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).httpsFilteringManager;
        return arg1;
    }

    /** k(LI2/G;)LI2/G$l; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).S();
        return arg1;
    }

    /** l(LI2/G;)LC5/b; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).integrationStateHolder;
        return arg1;
    }

    /** m()LC3/a; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.I2.HomeViewModel.R;
        return o0;
    }

    /** n(LI2/G;)LD1/h; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).links;
        return arg1;
    }

    /** o(LI2/G;)LN0/k; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).U();
        return arg1;
    }

    /** p(LI2/G;)LG0/c; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).notificationManager;
        return arg1;
    }

    /** p0(LI2/G;JILjava/lang/Object;)V */
    public static void p0(Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0L;
                case 2:
                    ((api.I2.HomeViewModel) arg1).o0(arg2);
                    return;
            }
        }
    }

    /** q(LI2/G;)LK0/a; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).plusManager;
        return arg1;
    }

    /** r(LI2/G;)LQ0/a; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).processManager;
        return arg1;
    }

    /** s(LI2/G;)LC5/a; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).protectionConfigurationHolder;
        return arg1;
    }

    /** t(LI2/G;)Lm3/L; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).singleThread;
        return arg1;
    }

    /** u(LI2/G;)Lm3/L; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).singleThreadForDialog;
        return arg1;
    }

    /** v(LI2/G;LN0/k;)LI2/G$o; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).b0(arg2);
        return arg1;
    }

    /** w(LI2/G;)Lj1/c; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** x(LI2/G;)Lk1/d; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel) arg1).updateManager;
        return arg1;
    }

    /** y(LI2/G;LI2/G$i;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).f0(arg2);
        return;
    }

    /** z(LI2/G;Ln0/b$c;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel) arg1).g0(arg2);
        return;
    }

    /** A0(Z)V */
    public static void A0(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$N.$allocate();
        ((api.I2.HomeViewModel$N) o1).$init(self, value);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** B0(Z)V */
    public static void B0(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$O.$allocate();
        ((api.I2.HomeViewModel$O) o1).$init(self, value);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** C0(Z)V */
    public static void C0(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForHttpsFilteringState;
        o1 = api.I2.HomeViewModel$P.$allocate();
        ((api.I2.HomeViewModel$P) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** D0(Z)V */
    public static void D0(Object self, int value) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        ((api.j1.UiSettingsManager) o0).X6(value);
        return;
    }

    /** E0(Z)V */
    public static void E0(Object self, int value) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        ((api.j1.UiSettingsManager) o0).ha(value);
        return;
    }

    /** F0(Z)V */
    public static void F0(Object self, int value) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        ((api.j1.UiSettingsManager) o0).t5(value);
        return;
    }

    /** G0(Lcom/adguard/android/management/protection/PauseDuration;)V */
    public static void G0(Object self, Object duration) throws Throwable {
        Object o0 = null;
        o0 = "duration";
        api.kotlin.jvm.internal.Intrinsics.g(duration, o0);
        o0 = ((api.I2.HomeViewModel) self).settingsManager;
        ((api.a1.SettingsManager) o0).setPauseProtectionDuration(duration);
        return;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        i1 = 1;
        ((api.j1.UiSettingsManager) o0).db(i1);
        return;
    }

    /** H0(Z)V */
    public static void setProtectionHasBeenStartedOnce(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).settingsManager;
        ((api.a1.SettingsManager) o0).setProtectionHasBeenStartedOnce(arg1);
        return;
    }

    /** I()LC5/a; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel) self).plusManager;
                    o0 = ((api.K0.PlusManager) o0).cb();
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    o1 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    o2 = api.I2.HomeViewModel$m.$allocate();
                    o3 = ((api.I2.HomeViewModel) self).protectionManager;
                    o3 = ((api.T0.ProtectionManager) o3).s0();
                    o4 = api.I2.HomeViewModel$f$a.a;
                    o5 = ((api.I2.HomeViewModel) self).plusManager;
                    o5 = ((api.K0.PlusManager) o5).cb();
                    o5 = ((api.I2.HomeViewModel) self).b0(o5);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.I2.HomeViewModel) self).w0();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.I2.HomeViewModel$m) o2).$init(o3, o4, o5, i0);
                    ((api.C5.Holder) o1).b(o2);
                    o0 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    return o0;
            }
        }
    }

    /** I0(Z)V */
    public static void I0(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$Q.$allocate();
        ((api.I2.HomeViewModel$Q) o1).$init(self, value);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel) self).U();
                    i1 = (o0 instanceof api.N0.PlusState$i ? 1 : 0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = (o0 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.I2.HomeViewModel) self).uiSettingsManager;
                    i1 = ((api.j1.UiSettingsManager) o1).Y();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = i2;
                    block = 5; continue;
                case 4:
                    i1 = i3;
                case 5:
                    o4 = ((api.I2.HomeViewModel) self).uiSettingsManager;
                    i4 = ((api.j1.UiSettingsManager) o4).Y0();
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = i3;
                case 10:
                    return i2;
            }
        }
    }

    /** J0(Lcom/adguard/android/model/Card;)V */
    public static void J0(Object self, Object card) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "card";
        api.kotlin.jvm.internal.Intrinsics.g(card, o0);
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$R.$allocate();
        ((api.I2.HomeViewModel$R) o1).$init(self, card);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$q.$allocate();
        ((api.I2.HomeViewModel$q) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** K0()V */
    public static void K0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$S.$allocate();
        ((api.I2.HomeViewModel$S) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** L()Lg5/l; */
    public static Object getApplicationUpdateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).applicationUpdateLiveData;
        return o0;
    }

    /** L0()V */
    public static void L0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.HomeViewModel) self).protectionManager;
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.T0.ProtectionStarter$a.a(o0, o1, i2, o1);
        return;
    }

    /** M()Lg5/l; */
    public static Object getCardViewConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).cardViewConfigurationLiveData;
        return o0;
    }

    /** M0()V */
    public static void M0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).protectionManager;
        ((api.T0.ProtectionManager) o0).d1();
        return;
    }

    /** N(LI2/G$f$b$a;)J */
    public static long getDelay(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$f$b$a$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$f$b$a$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$f$b$a$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = (arg1 instanceof api.I2.HomeViewModel$f$b$a$e ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    l0 = 10000L;
                    block = 10; continue;
                case 8:
                    iA1 = (arg1 instanceof api.I2.HomeViewModel$f$b$a$d ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    l0 = 1000L;
                case 10:
                    return l0;
                case 11:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** N0(LN0/k;)Ls2/x; */
    public static Object N0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$k.class);
                    arg1 = ((api.N0.PlusState$k) arg1).a();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.L0.ExtTrialInfo) arg1).a();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.s2.UnlockButtonVariant.Trial;
                    block = 5; continue;
                case 4:
                    arg1 = api.s2.UnlockButtonVariant.Buy;
                case 5:
                    return arg1;
            }
        }
    }

    /** O()Z */
    public static int getDeveloperToolsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        i0 = ((api.j1.UiSettingsManager) o0).E0();
        return i0;
    }

    /** P()Z */
    public static int getExpiredLicenseOrTrialScreenShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        i0 = ((api.j1.UiSettingsManager) o0).Y();
        return i0;
    }

    /** Q()Z */
    public static int getForeverDismissedHttpsFilteringCard(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        i0 = ((api.j1.UiSettingsManager) o0).e0();
        return i0;
    }

    /** R()Lg5/l; */
    public static Object getHttpsFilteringStateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).httpsFilteringStateLiveData;
        return o0;
    }

    /** S()LI2/G$l; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel) self).integrationManager;
                    o0 = ((api.n0.IntegrationManager) o0).d5();
                    i1 = (o0 instanceof api.e3.IntegrationInfo$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 11; continue;
                case 2:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$c ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$f ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$g ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.I2.HomeViewModel$l$a.a;
                    block = 36; continue;
                case 12:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$h ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
                    i0 = ((api.j1.UiSettingsManager) o0).B3();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.I2.HomeViewModel$l$a.a;
                    block = 36; continue;
                case 15:
                    o0 = ((api.I2.HomeViewModel) self).queueDialogsHandler;
                    o1 = api.I2.HomeViewModel$i$a$b.$allocate();
                    o2 = api.I2.HomeViewModel$r.$allocate();
                    ((api.I2.HomeViewModel$r) o2).$init(self);
                    ((api.I2.HomeViewModel$i$a$b) o1).$init(o2);
                    ((api.I2.HomeViewModel$j) o0).k(o1);
                    o0 = api.I2.HomeViewModel$l$c.a;
                    block = 36; continue;
                case 16:
                    i1 = (o0 instanceof api.e3.IntegrationInfo$i ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
                    i0 = ((api.j1.UiSettingsManager) o0).B3();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.I2.HomeViewModel$l$a.a;
                    block = 36; continue;
                case 19:
                    o0 = ((api.I2.HomeViewModel) self).queueDialogsHandler;
                    o1 = api.I2.HomeViewModel$i$a$a.$allocate();
                    o2 = api.I2.HomeViewModel$s.$allocate();
                    ((api.I2.HomeViewModel$s) o2).$init(self);
                    ((api.I2.HomeViewModel$i$a$a) o1).$init(o2);
                    ((api.I2.HomeViewModel$j) o0).k(o1);
                    o0 = api.I2.HomeViewModel$l$b.a;
                    block = 36; continue;
                case 20:
                    i0 = (o0 instanceof api.e3.IntegrationInfo$d ? 1 : 0);
                    if (i0 == 0) { block = 41; continue; }
                case 21:
                    o0 = ((api.I2.HomeViewModel) self).integrationManager;
                    o0 = ((api.n0.IntegrationManager) o0).u8();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o0 = ((api.n0.ProtectionFunctionalityState) o0).e();
                    block = 24; continue;
                case 23:
                    i0 = 0;
                    o0 = null;
                case 24:
                    if (o0 != null) { block = 26; continue; }
                case 25:
                    i0 = -1;
                    block = 27; continue;
                case 26:
                    o1 = api.I2.HomeViewModel$p.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                case 27:
                    i1 = 1;
                    if (i0 == i1) { block = 33; continue; }
                case 28:
                    i1 = 2;
                    if (i0 == i1) { block = 32; continue; }
                case 29:
                    o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
                    i0 = ((api.j1.UiSettingsManager) o0).l0();
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    o0 = api.I2.HomeViewModel$l$h.a;
                    block = 36; continue;
                case 31:
                    o0 = ((api.I2.HomeViewModel) self).queueDialogsHandler;
                    o1 = api.I2.HomeViewModel$i$a$c.$allocate();
                    o2 = api.I2.HomeViewModel$u.$allocate();
                    ((api.I2.HomeViewModel$u) o2).$init(self);
                    ((api.I2.HomeViewModel$i$a$c) o1).$init(o2);
                    ((api.I2.HomeViewModel$j) o0).k(o1);
                    o0 = api.I2.HomeViewModel$l$e.a;
                    block = 36; continue;
                case 32:
                    o0 = api.I2.HomeViewModel$l$f.a;
                    block = 36; continue;
                case 33:
                    o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
                    i0 = ((api.j1.UiSettingsManager) o0).l0();
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = api.I2.HomeViewModel$l$g.a;
                    block = 36; continue;
                case 35:
                    o0 = ((api.I2.HomeViewModel) self).queueDialogsHandler;
                    o1 = api.I2.HomeViewModel$i$a$c.$allocate();
                    o2 = api.I2.HomeViewModel$t.$allocate();
                    ((api.I2.HomeViewModel$t) o2).$init(self);
                    ((api.I2.HomeViewModel$i$a$c) o1).$init(o2);
                    ((api.I2.HomeViewModel$j) o0).k(o1);
                    o0 = api.I2.HomeViewModel$l$d.a;
                case 36:
                    o1 = ((api.I2.HomeViewModel) self).settingsManager;
                    i1 = ((api.a1.SettingsManager) o1).kb();
                    if (i1 == 0) { block = 39; continue; }
                case 37:
                    o1 = ((api.I2.HomeViewModel) self).distributionManager;
                    i1 = ((api.x.DistributionManager) o1).b();
                    if (i1 != 0) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    o0 = api.I2.HomeViewModel$l$i.a;
                case 40:
                    return o0;
                case 41:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** T()Lg5/l; */
    public static Object getIntegrationStateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).integrationStateLiveData;
        return o0;
    }

    /** U()LN0/k; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel) self).plusManager;
                    o0 = ((api.K0.PlusManager) o0).cb();
                    o1 = api.N0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i1 = i1 ^ 1;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.I2.HomeViewModel) self).plusManager;
                    i1 = 3;
                    o0 = api.K0.PlusManager$b.a(o0, o2, o2, i1, o2);
                case 5:
                    return o0;
            }
        }
    }

    /** V()Z */
    public static int getPauseProtectionAvailable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.HomeViewModel) self).distributionManager;
        i0 = ((api.x.DistributionManager) o0).d();
        i0 = i0 ^ 1;
        return i0;
    }

    /** W()Z */
    public static int getPromoScreenShown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        i0 = ((api.j1.UiSettingsManager) o0).Y0();
        return i0;
    }

    /** X()Lg5/l; */
    public static Object getProtectionConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).protectionConfigurationLiveData;
        return o0;
    }

    /** Y()Z */
    public static int getProtectionHasBeenStartedOnce(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.HomeViewModel) self).settingsManager;
        i0 = ((api.a1.SettingsManager) o0).getProtectionHasBeenStartedOnce();
        return i0;
    }

    /** Z()Lg5/l; */
    public static Object getProtectionIconsConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).protectionIconsConfigurationLiveData;
        return o0;
    }

    /** a0()LI2/G$j; */
    public static Object getQueueDialogsHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).queueDialogsHandler;
        return o0;
    }

    /** b0(LN0/k;)LI2/G$o; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.I2.HomeViewModel$o$b.$allocate();
                    o1 = api.L5.TimeCalculator.a;
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$s.class);
                    arg1 = ((api.N0.PlusState$s) arg1).getExpirationDate();
                    arg1 = ((api.L5.TimeCalculator) o1).b(arg1);
                    ((api.I2.HomeViewModel$o$b) o0).$init(arg1);
                    block = 28; continue;
                case 2:
                    i0 = (arg1 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.I2.HomeViewModel$o$b.$allocate();
                    o1 = api.L5.TimeCalculator.a;
                    arg1 = bridge.Runtime.cast(arg1, api.N0.PlusState$f.class);
                    arg1 = ((api.N0.PlusState$f) arg1).a();
                    arg1 = ((api.L5.TimeCalculator) o1).b(arg1);
                    ((api.I2.HomeViewModel$o$b) o0).$init(arg1);
                    block = 28; continue;
                case 4:
                    i0 = (arg1 instanceof api.N0.PlusState$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 27; continue;
                case 6:
                    i0 = (arg1 instanceof api.N0.PlusState$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 27; continue;
                case 8:
                    i0 = (arg1 instanceof api.N0.PlusState$c ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 27; continue;
                case 10:
                    i0 = (arg1 instanceof api.N0.PlusState$d ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    i0 = (arg1 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 27; continue;
                case 14:
                    i0 = (arg1 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    i0 = (arg1 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i0 = (arg1 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i0 = (arg1 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i0 = (arg1 instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i0 = (arg1 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    iA1 = (arg1 instanceof api.N0.PlusState$t ? 1 : 0);
                    if (iA1 == 0) { block = 29; continue; }
                case 27:
                    o0 = api.I2.HomeViewModel$o$a.a;
                case 28:
                    return o0;
                case 29:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c0(Lcom/adguard/android/model/Card;)V */
    public static void c0(Object self, Object card) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "card";
        api.kotlin.jvm.internal.Intrinsics.g(card, o0);
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$v.$allocate();
        ((api.I2.HomeViewModel$v) o1).$init(self, card);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** d0()V */
    public static void d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        ((api.j1.UiSettingsManager) o0).W9();
        return;
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I2.HomeViewModel) self).uiSettingsManager;
        i1 = 0;
        o1 = null;
        ((api.j1.UiSettingsManager) o0).h9(i1);
        return;
    }

    /** f0(LI2/G$i;)V */
    public static void f0(Object self, Object config) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (config instanceof api.I2.HomeViewModel$i$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.I2.HomeViewModel) self).d0();
                    block = 12; continue;
                case 2:
                    i0 = (config instanceof api.I2.HomeViewModel$i$c ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.I2.HomeViewModel) self).setProtectionHasBeenStartedOnce(i1);
                    block = 12; continue;
                case 4:
                    i0 = (config instanceof api.I2.HomeViewModel$i$a$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.I2.HomeViewModel) self).E0(i1);
                    block = 12; continue;
                case 6:
                    i0 = (config instanceof api.I2.HomeViewModel$i$a$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.I2.HomeViewModel) self).D0(i1);
                    block = 12; continue;
                case 8:
                    i0 = (config instanceof api.I2.HomeViewModel$i$a$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.I2.HomeViewModel) self).D0(i1);
                    block = 12; continue;
                case 10:
                    iA1 = (config instanceof api.I2.HomeViewModel$i$b ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    ((api.I2.HomeViewModel) self).F0(i1);
                case 12:
                    return;
            }
        }
    }

    /** j0(Le4/b;)V */
    public static void j0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$y.$allocate();
        ((api.I2.HomeViewModel$y) o1).$init(event, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k0()V */
    public static void k0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.HomeViewModel) self).getPauseProtectionAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.I2.HomeViewModel.R;
                    o1 = "The protection pause is disabled by distribution settings, ignoring the request";
                    ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    return;
                case 2:
                    o0 = ((api.I2.HomeViewModel) self).protectionManager;
                    ((api.T0.ProtectionManager) o0).K0();
                    return;
            }
        }
    }

    /** l0(LI2/G$f$b$a;)V */
    public static void l0(Object self, Object reason) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.HomeViewModel$m.class);
                    o0 = ((api.I2.HomeViewModel$m) o0).c();
                    o1 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.HomeViewModel$m.class);
                    o1 = ((api.I2.HomeViewModel$m) o1).d();
                    o2 = ((api.T0.StateInfo) o0).f();
                    o3 = api.T0.StateInfo$d.Started;
                    if (o2 == o3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    o3 = api.I2.HomeViewModel$m.$allocate();
                    o4 = api.I2.HomeViewModel$f$b.$allocate();
                    ((api.I2.HomeViewModel$f$b) o4).$init(reason);
                    o5 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    o5 = ((api.C5.Holder) o5).a();
                    o5 = bridge.Runtime.cast(o5, api.I2.HomeViewModel$m.class);
                    i5 = ((api.I2.HomeViewModel$m) o5).b();
                    ((api.I2.HomeViewModel$m) o3).$init(o0, o4, o1, i5);
                    ((api.C5.Holder) o2).b(o3);
                    o0 = ((api.I2.HomeViewModel) self).protectionConfigurationLiveData;
                    o1 = ((api.I2.HomeViewModel) self).protectionConfigurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.I2.HomeViewModel) self).pretendToApplyingChangesTaskId;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 4:
                    o0 = ((api.I2.HomeViewModel) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    l1 = ((api.I2.HomeViewModel) self).getDelay(reason);
                    reason = api.I2.HomeViewModel$z.$allocate();
                    ((api.I2.HomeViewModel$z) reason).$init(self);
                    reason = ((api.m3.WorkExecutor$P) o0).a(l1, reason);
                    ((api.I2.HomeViewModel) self).pretendToApplyingChangesTaskId = reason;
                    return;
            }
        }
    }

    /** m0()V */
    public static void m0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForApplicationUpdate;
        o1 = api.I2.HomeViewModel$A.$allocate();
        ((api.I2.HomeViewModel$A) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n0()V */
    public static void n0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o10 = null, o12 = null, o13 = null, o14 = null, o17 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i10 = 0, i12 = 0, i15 = 0, i16 = 0, i18 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    o3 = ((api.j1.UiSettingsManager) o1).F2();
                    o1 = ((api.I2.HomeViewModel) o0).statisticsManager;
                    o2 = api.g.DatePeriodExtensions.b(o3);
                    o1 = ((api.c1.n) o1).I(o2);
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                    l4 = 0L;
                    l6 = l4;
                case 1:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 3; continue; }
                case 2:
                    o8 = ((api.java.util.Iterator) o2).next();
                    o8 = bridge.Runtime.cast(o8, api.h1.SimplifiedConnectionStatistics.class);
                    l8 = ((api.h1.SimplifiedConnectionStatistics) o8).getBlockedAds();
                    l6 = l6 + l8;
                    block = 1; continue;
                case 3:
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                    l8 = l4;
                case 4:
                    i10 = ((api.java.util.Iterator) o2).hasNext();
                    if (i10 == 0) { block = 6; continue; }
                case 5:
                    o10 = ((api.java.util.Iterator) o2).next();
                    o10 = bridge.Runtime.cast(o10, api.h1.SimplifiedConnectionStatistics.class);
                    l10 = ((api.h1.SimplifiedConnectionStatistics) o10).getBlockedTrackers();
                    l8 = l8 + l10;
                    block = 4; continue;
                case 6:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                    l10 = l4;
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h1.SimplifiedConnectionStatistics.class);
                    l4 = ((api.h1.SimplifiedConnectionStatistics) o2).getBytesSaved();
                    l10 = l10 + l4;
                    block = 7; continue;
                case 9:
                    o1 = ((api.I2.HomeViewModel) o0).plusManager;
                    o1 = ((api.K0.PlusManager) o1).cb();
                    o2 = ((api.I2.HomeViewModel) o0).httpsFilteringManager;
                    o2 = ((api.J.HttpsFilteringManager) o2).B4();
                    i4 = ((api.I2.HomeViewModel) self).getForeverDismissedHttpsFilteringCard();
                    i5 = 1;
                    i4 = i4 ^ i5;
                    i12 = 0;
                    o12 = null;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o14 = o2;
                    block = 12; continue;
                case 11:
                    o14 = o12;
                case 12:
                    o2 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    i2 = ((api.j1.UiSettingsManager) o2).r3();
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.I2.HomeViewModel) o0).androidPermissionManager;
                    i2 = ((api.o.AndroidPermissionManager) o2).b();
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    i15 = i5;
                    block = 16; continue;
                case 15:
                    i5 = 0;
                    o5 = null;
                    block = 14; continue;
                case 16:
                    o2 = api.M0.PlusStateExtensions.b(o1);
                    o4 = api.L0.FullFunctionalityStrategy$a.b;
                    i16 = api.kotlin.jvm.internal.Intrinsics.b(o2, o4);
                    o17 = ((api.I2.HomeViewModel) o0).N0(o1);
                    o1 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    i18 = ((api.j1.UiSettingsManager) o1).Q2();
                    o19 = api.M2.HomeCardsComposer$d.$allocate();
                    o2 = o19;
                    l4 = l6;
                    l6 = l8;
                    l8 = l10;
                    ((api.M2.HomeCardsComposer$d) o2).$init(o3, l4, l6, l8);
                    o1 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    o20 = ((api.j1.UiSettingsManager) o1).z1();
                    o1 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    o1 = ((api.j1.UiSettingsManager) o1).K();
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    o12 = api.f7.q.d1(o1);
                case 18:
                    o21 = o12;
                    o1 = ((api.I2.HomeViewModel) o0).homeStoryCardsManager;
                    o1 = ((api.I.HomeStoryCardsManager) o1).b();
                    o22 = api.f7.q.d1(o1);
                    o1 = api.M2.HomeCardsComposer$b.$allocate();
                    o13 = o1;
                    ((api.M2.HomeCardsComposer$b) o13).$init(o14, i15, i16, o17, i18, o19, o20, o21, o22);
                    o2 = ((api.I2.HomeViewModel) o0).homeCardsComposer;
                    o1 = ((api.M2.HomeCardsComposer) o2).c(o1);
                    o2 = ((api.M2.HomeCardsComposer$c) o1).c();
                    o3 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    o3 = ((api.j1.UiSettingsManager) o3).z1();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    o2 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    o3 = ((api.M2.HomeCardsComposer$c) o1).c();
                    ((api.j1.UiSettingsManager) o2).H0(o3);
                case 20:
                    o2 = ((api.M2.HomeCardsComposer$c) o1).a();
                    o2 = api.f7.q.Z0(o2);
                    o3 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    o3 = ((api.j1.UiSettingsManager) o3).K();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o2);
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    o3 = ((api.I2.HomeViewModel) o0).uiSettingsManager;
                    ((api.j1.UiSettingsManager) o3).s2(o2);
                case 22:
                    o2 = ((api.I2.HomeViewModel) o0).cardConfigurationHolder;
                    o1 = ((api.M2.HomeCardsComposer$c) o1).b();
                    ((api.C5.Holder) o2).b(o1);
                    o1 = ((api.I2.HomeViewModel) o0).cardViewConfigurationLiveData;
                    o2 = ((api.I2.HomeViewModel) o0).cardConfigurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** o0(J)V */
    public static void o0(Object self, long delay) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThread;
        o1 = api.I2.HomeViewModel$B.$allocate();
        ((api.I2.HomeViewModel$B) o1).$init(self, delay);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.M5.ViewModel) self).onCleared();
                    o0 = ((api.I2.HomeViewModel) self).pretendToApplyingChangesTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.I2.HomeViewModel) self).bus;
                    o1 = ((api.I2.HomeViewModel) self).subscriptions;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.m3.Bus$a.c(o0, o1, i4, i2, o3);
                    return;
            }
        }
    }

    /** q0(Z)V */
    public static void q0(Object self, int showDialogOnSuccess) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForHttpsFilteringState;
        o1 = api.I2.HomeViewModel$C.$allocate();
        ((api.I2.HomeViewModel$C) o1).$init(self, showDialogOnSuccess);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r0()V */
    public static void r0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForStatistics;
        o1 = api.I2.HomeViewModel$D.$allocate();
        ((api.I2.HomeViewModel$D) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForDialog;
        o1 = api.I2.HomeViewModel$E.$allocate();
        ((api.I2.HomeViewModel$E) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t0()V */
    public static void t0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionConfiguration;
        o1 = api.I2.HomeViewModel$F.$allocate();
        ((api.I2.HomeViewModel$F) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u0(Lz/e;)V */
    public static void u0(Object self, Object currentPage) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "currentPage";
        api.kotlin.jvm.internal.Intrinsics.g(currentPage, o0);
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$G.$allocate();
        ((api.I2.HomeViewModel$G) o1).$init(self, currentPage);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v0()V */
    public static void v0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForDialog;
        o1 = api.I2.HomeViewModel$H.$allocate();
        ((api.I2.HomeViewModel$H) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel) self).experimentManager;
                    o1 = ((api.I2.HomeViewModel) self).homeBasicLevelExperiment;
                    o1 = ((api.B.HomeBasicLevelExperiment) o1).d();
                    o0 = ((api.K3.ExperimentManager) o0).e(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.HomeViewModel) self).homeBasicLevelExperiment;
                    o0 = ((api.B.HomeBasicLevelExperiment) o0).a();
                case 2:
                    o1 = api.B.HomeBasicLevelExperiment.d;
                    o1 = ((api.B.HomeBasicLevelExperiment$a) o1).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    return i0;
            }
        }
    }

    /** x0(Z)V */
    public static void x0(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$K.$allocate();
        ((api.I2.HomeViewModel$K) o1).$init(self, value);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y0(Ljava/util/List;)V */
    public static void y0(Object self, Object filterIds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$L.$allocate();
        ((api.I2.HomeViewModel$L) o1).$init(self, filterIds);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** z0(Z)V */
    public static void z0(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel) self).singleThreadForProtectionIcons;
        o1 = api.I2.HomeViewModel$M.$allocate();
        ((api.I2.HomeViewModel$M) o1).$init(self, value);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
