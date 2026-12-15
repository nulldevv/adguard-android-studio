package lowered.X1;

/** TvLicenseOrTrialExpiredViewModel.kt (X1.b) */
public final class TvLicenseOrTrialExpiredViewModel {
    /** LW0/d; */
    public Object statisticsManager;
    /** Ld1/c; */
    public Object uiSettingsManager;
    /** LN0/g; */
    public Object protectionManager;
    /** LE0/a; */
    public Object plusManager;
    /** Lp2/e; */
    public Object bus;
    /** Lc4/h; */
    public Object statisticsConfigurationLiveData;
    /** Lc4/h; */
    public Object licenseActivatedLiveData;
    /** Lp2/K; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(LW0/d;Ld1/c;LN0/g;LE0/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object statisticsManager, Object uiSettingsManager, Object protectionManager, Object plusManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.f(statisticsManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(uiSettingsManager, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.f(protectionManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).statisticsManager = statisticsManager;
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).protectionManager = protectionManager;
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).plusManager = plusManager;
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).bus = bus;
        statisticsManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) statisticsManager).$init();
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).statisticsConfigurationLiveData = statisticsManager;
        statisticsManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) statisticsManager).$init();
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).licenseActivatedLiveData = statisticsManager;
        statisticsManager = "tv-license_or_trial_expired-view-model";
        statisticsManager = ((api.p2.Threading) threading).b(statisticsManager);
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).singleThread = statisticsManager;
        statisticsManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) statisticsManager).$init();
        ((api.X1.TvLicenseOrTrialExpiredViewModel) self).subscriptions = statisticsManager;
        o5 = api.X1.TvLicenseOrTrialExpiredViewModel$a.$allocate();
        ((api.X1.TvLicenseOrTrialExpiredViewModel$a) o5).$init(self);
        uiSettingsManager = api.H0.FunctionalityAvailableStateChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(uiSettingsManager);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = bus;
        uiSettingsManager = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) statisticsManager).add(uiSettingsManager);
        return;
    }

    /** a(LX1/b;)LX1/b$b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.X1.TvLicenseOrTrialExpiredViewModel) arg1).f();
        return arg1;
    }

    /** b(LX1/b;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.X1.TvLicenseOrTrialExpiredViewModel) arg1).plusManager;
        return arg1;
    }

    /** c(LX1/b;)LN0/g; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.X1.TvLicenseOrTrialExpiredViewModel) arg1).protectionManager;
        return arg1;
    }

    /** d(LX1/b;)Ld1/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.X1.TvLicenseOrTrialExpiredViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** e(LX1/b;LH0/c;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.X1.TvLicenseOrTrialExpiredViewModel) arg1).j(arg2);
        return;
    }

    /** f()LX1/b$b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o9 = null;
        int i1 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = api.X1.TvLicenseOrTrialExpiredViewModel$b.$allocate();
                    l5 = 0L;
                    l7 = 0L;
                    l1 = 0L;
                    l3 = 0L;
                    o0 = o9;
                    ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o0).$init(l1, l3, l5, l7);
                    o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).statisticsManager;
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
                    l2 = ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).c();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBytesSaved();
                    l2 = l2 + l4;
                    ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).g(l2);
                    l2 = ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).d();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedAds();
                    l6 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedTrackers();
                    l4 = l4 + l6;
                    l6 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedThreats();
                    l4 = l4 + l6;
                    l2 = l2 + l4;
                    ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).h(l2);
                    l2 = ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).a();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedAds();
                    l2 = l2 + l4;
                    ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).e(l2);
                    l2 = ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).b();
                    l4 = ((api.b1.SimplifiedConnectionStatistics) o1).getBlockedTrackers();
                    l2 = l2 + l4;
                    ((api.X1.TvLicenseOrTrialExpiredViewModel$b) o9).f(l2);
                    block = 1; continue;
                case 3:
                    return o9;
            }
        }
    }

    /** g()Lc4/h; */
    public static Object getLicenseActivatedLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).licenseActivatedLiveData;
        return o0;
    }

    /** h()Lc4/h; */
    public static Object getStatisticsConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).statisticsConfigurationLiveData;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).singleThread;
        o1 = api.X1.TvLicenseOrTrialExpiredViewModel$c.$allocate();
        ((api.X1.TvLicenseOrTrialExpiredViewModel$c) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** j(LH0/c;)V */
    public static void j(Object self, Object event) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).licenseActivatedLiveData;
        iA1 = ((api.H0.FunctionalityAvailableStateChanged) event).a();
        event = api.java.lang.Boolean.valueOf(iA1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(event);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).singleThread;
        o1 = api.X1.TvLicenseOrTrialExpiredViewModel$d.$allocate();
        ((api.X1.TvLicenseOrTrialExpiredViewModel$d) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).bus;
        o1 = ((api.X1.TvLicenseOrTrialExpiredViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
