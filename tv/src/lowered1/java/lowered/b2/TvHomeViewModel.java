package lowered.b2;

/** TvHomeViewModel.kt (b2.w) */
public final class TvHomeViewModel {
    /** Lb2/w$b; */
    public static Object s;
    /** LF2/a; */
    public static Object t;
    /** LW0/d; */
    public Object statisticsManager;
    /** LE0/a; */
    public Object plusManager;
    /** LN0/g; */
    public Object protectionManager;
    /** Lp2/e; */
    public Object bus;
    /** Li0/c; */
    public Object integrationManager;
    /** Ld1/c; */
    public Object uiSettingsManager;
    /** Lc4/h; */
    public Object fullFunctionalityStrategyLiveData;
    /** Lc4/h; */
    public Object statisticsConfigurationLiveData;
    /** Lc4/h; */
    public Object stateInfoLiveData;
    /** Lc4/h; */
    public Object uiEffectLiveData;
    /** Ly4/b; */
    public Object statisticsConfigurationHolder;
    /** Ly4/b; */
    public Object fullFunctionalityStrategyHolder;
    /** Ly4/a; */
    public Object stateInfoHolder;
    /** Lp2/K; */
    public Object singleThreadForStatistics;
    /** Lp2/K; */
    public Object singleThreadForPlusState;
    /** Lp2/K; */
    public Object singleThreadForStateInfo;
    /** Lp2/K; */
    public Object singleThreadForIntegration;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.b2.TvHomeViewModel$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.TvHomeViewModel$b) o0).$init(o1);
        api.b2.TvHomeViewModel.s = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.b2.TvHomeViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.b2.TvHomeViewModel.t = o0;
        return;
    }

    /** <init>(LW0/d;LE0/a;LN0/g;Lp2/e;Li0/c;Ld1/c;Lp2/M;)V */
    public static void initialize(Object self, Object statisticsManager, Object plusManager, Object protectionManager, Object bus, Object integrationManager, Object uiSettingsManager, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.f(statisticsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.f(protectionManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.f(integrationManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(uiSettingsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvHomeViewModel) self).statisticsManager = statisticsManager;
        ((api.b2.TvHomeViewModel) self).plusManager = plusManager;
        ((api.b2.TvHomeViewModel) self).protectionManager = protectionManager;
        ((api.b2.TvHomeViewModel) self).bus = bus;
        ((api.b2.TvHomeViewModel) self).integrationManager = integrationManager;
        ((api.b2.TvHomeViewModel) self).uiSettingsManager = uiSettingsManager;
        statisticsManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) statisticsManager).$init();
        ((api.b2.TvHomeViewModel) self).fullFunctionalityStrategyLiveData = statisticsManager;
        statisticsManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) statisticsManager).$init();
        ((api.b2.TvHomeViewModel) self).statisticsConfigurationLiveData = statisticsManager;
        statisticsManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) statisticsManager).$init();
        ((api.b2.TvHomeViewModel) self).stateInfoLiveData = statisticsManager;
        statisticsManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) statisticsManager).$init();
        ((api.b2.TvHomeViewModel) self).uiEffectLiveData = statisticsManager;
        statisticsManager = api.y4.OptionalHolder.$allocate();
        iA2 = 0;
        plusManager = null;
        iA3 = 1;
        ((api.y4.OptionalHolder) statisticsManager).$init(plusManager, iA3, plusManager);
        ((api.b2.TvHomeViewModel) self).statisticsConfigurationHolder = statisticsManager;
        statisticsManager = api.y4.OptionalHolder.$allocate();
        ((api.y4.OptionalHolder) statisticsManager).$init(plusManager, iA3, plusManager);
        ((api.b2.TvHomeViewModel) self).fullFunctionalityStrategyHolder = statisticsManager;
        statisticsManager = api.y4.Holder.$allocate();
        plusManager = api.N0.StateInfo.$allocate();
        protectionManager = api.N0.StateInfo$d.Stopped;
        ((api.N0.StateInfo) plusManager).$init(protectionManager);
        ((api.y4.Holder) statisticsManager).$init(plusManager);
        ((api.b2.TvHomeViewModel) self).stateInfoHolder = statisticsManager;
        statisticsManager = "home-statistics";
        statisticsManager = ((api.p2.Threading) threading).b(statisticsManager);
        ((api.b2.TvHomeViewModel) self).singleThreadForStatistics = statisticsManager;
        statisticsManager = "home-plus-state";
        statisticsManager = ((api.p2.Threading) threading).b(statisticsManager);
        ((api.b2.TvHomeViewModel) self).singleThreadForPlusState = statisticsManager;
        statisticsManager = "home-state-info";
        statisticsManager = ((api.p2.Threading) threading).b(statisticsManager);
        ((api.b2.TvHomeViewModel) self).singleThreadForStateInfo = statisticsManager;
        statisticsManager = "home-integration";
        statisticsManager = ((api.p2.Threading) threading).b(statisticsManager);
        ((api.b2.TvHomeViewModel) self).singleThreadForIntegration = statisticsManager;
        statisticsManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) statisticsManager).$init();
        ((api.b2.TvHomeViewModel) self).subscriptions = statisticsManager;
        threading = api.b2.TvHomeViewModel$a.$allocate();
        ((api.b2.TvHomeViewModel$a) threading).$init(self);
        plusManager = api.N0.StateInfo.class;
        protectionManager = api.kotlin.jvm.internal.Reflection.b(plusManager);
        iA5 = 0;
        integrationManager = null;
        iA6 = 1;
        i0 = 1;
        plusManager = bus;
        iA4 = iA5;
        iA5 = iA6;
        iA6 = i0;
        plusManager = ((api.p2.Bus) plusManager).c(protectionManager, iA4, iA5, iA6, threading);
        ((api.java.util.ArrayList) statisticsManager).add(plusManager);
        statisticsManager = api.b2.TvHomeViewModel.t;
        plusManager = "Tv Home View Model is initialized";
        ((api.F2.AsyncLoggerDecorator) statisticsManager).info(plusManager);
        return;
    }

    /** a(Lb2/w;)Ly4/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).fullFunctionalityStrategyHolder;
        return arg1;
    }

    /** b(Lb2/w;)Li0/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).integrationManager;
        return arg1;
    }

    /** c()LF2/a; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.TvHomeViewModel.t;
        return o0;
    }

    /** d(Lb2/w;)LE0/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).plusManager;
        return arg1;
    }

    /** e(Lb2/w;)Ly4/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).stateInfoHolder;
        return arg1;
    }

    /** f(Lb2/w;)Lb2/w$c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).n();
        return arg1;
    }

    /** g(Lb2/w;)Ly4/b; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).statisticsConfigurationHolder;
        return arg1;
    }

    /** h(Lb2/w;)Ld1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvHomeViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** i(Lb2/w;LN0/i;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvHomeViewModel) arg1).q(arg2);
        return;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvHomeViewModel) self).uiSettingsManager;
                    i0 = ((api.d1.UiSettingsManager) o0).A1();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.b2.TvHomeViewModel) self).uiSettingsManager;
                    i1 = 1;
                    ((api.d1.UiSettingsManager) o0).B1(i1);
                    return i1;
            }
        }
    }

    /** k()Ly4/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvHomeViewModel) self).stateInfoHolder;
        o1 = ((api.b2.TvHomeViewModel) self).protectionManager;
        o1 = ((api.N0.ProtectionManager) o1).s0();
        ((api.y4.Holder) o0).b(o1);
        o0 = ((api.b2.TvHomeViewModel) self).stateInfoHolder;
        return o0;
    }

    /** l()Lc4/h; */
    public static Object getFullFunctionalityStrategyLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvHomeViewModel) self).fullFunctionalityStrategyLiveData;
        return o0;
    }

    /** m()Lc4/h; */
    public static Object getStateInfoLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvHomeViewModel) self).stateInfoLiveData;
        return o0;
    }

    /** n()Lb2/w$c; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o9 = null;
        int i1 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = api.b2.TvHomeViewModel$c.$allocate();
                    l5 = 0L;
                    l7 = 0L;
                    l1 = 0L;
                    l3 = 0L;
                    o0 = o9;
                    ((api.b2.TvHomeViewModel$c) o0).$init(l1, l3, l5, l7);
                    o0 = ((api.b2.TvHomeViewModel) self).statisticsManager;
                    o1 = api.com.adguard.android.storage.DatePeriod.AllTime;
                    o1 = api.g.DatePeriodExtensions.a(o1);
                    o0 = ((api.W0.d) o0).x(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.b1.SimplifiedConnectionStatistics.class);
                    l2 = ((api.b2.TvHomeViewModel$c) o9).b();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBytesSaved();
                    l2 = l2 + l4;
                    ((api.b2.TvHomeViewModel$c) o9).f(l2);
                    l2 = ((api.b2.TvHomeViewModel$c) o9).a();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedAds();
                    l2 = l2 + l4;
                    ((api.b2.TvHomeViewModel$c) o9).e(l2);
                    l2 = ((api.b2.TvHomeViewModel$c) o9).c();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getTotalRequests();
                    l2 = l2 + l4;
                    ((api.b2.TvHomeViewModel$c) o9).g(l2);
                    l2 = ((api.b2.TvHomeViewModel$c) o9).d();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedTrackers();
                    l2 = l2 + l4;
                    ((api.b2.TvHomeViewModel$c) o9).h(l2);
                    block = 1; continue;
                case 3:
                    return o9;
            }
        }
    }

    /** o()Lc4/h; */
    public static Object getStatisticsConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvHomeViewModel) self).statisticsConfigurationLiveData;
        return o0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.TvHomeViewModel) self).bus;
        o1 = ((api.b2.TvHomeViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** p()Lc4/h; */
    public static Object getUiEffectLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvHomeViewModel) self).uiEffectLiveData;
        return o0;
    }

    /** q(LN0/i;)V */
    public static void q(Object self, Object stateInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvHomeViewModel) self).singleThreadForStateInfo;
        o1 = api.b2.TvHomeViewModel$e.$allocate();
        ((api.b2.TvHomeViewModel$e) o1).$init(stateInfo, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvHomeViewModel) self).singleThreadForPlusState;
        o1 = api.b2.TvHomeViewModel$f.$allocate();
        ((api.b2.TvHomeViewModel$f) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvHomeViewModel) self).singleThreadForIntegration;
        o1 = api.b2.TvHomeViewModel$g.$allocate();
        ((api.b2.TvHomeViewModel$g) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvHomeViewModel) self).singleThreadForStateInfo;
        o1 = api.b2.TvHomeViewModel$h.$allocate();
        ((api.b2.TvHomeViewModel$h) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvHomeViewModel) self).singleThreadForStatistics;
        o1 = api.b2.TvHomeViewModel$i.$allocate();
        ((api.b2.TvHomeViewModel$i) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.b2.TvHomeViewModel) self).protectionManager;
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.N0.ProtectionStarter$a.a(o0, o1, i2, o1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvHomeViewModel) self).protectionManager;
        ((api.N0.ProtectionManager) o0).d1();
        return;
    }
}
