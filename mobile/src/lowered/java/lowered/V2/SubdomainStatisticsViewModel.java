package lowered.V2;

/** SubdomainStatisticsViewModel.kt (V2.n) */
public final class SubdomainStatisticsViewModel {
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LK/a; */
    public Object iconsProvider;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(Lj1/c;Lc1/n;Lh/d;LK/a;Lm3/N;)V */
    public static void initialize(Object self, Object uiSettingsManager, Object statisticsManager, Object appsProvider, Object iconsProvider, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(iconsProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.SubdomainStatisticsViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.V2.SubdomainStatisticsViewModel) self).statisticsManager = statisticsManager;
        ((api.V2.SubdomainStatisticsViewModel) self).appsProvider = appsProvider;
        ((api.V2.SubdomainStatisticsViewModel) self).iconsProvider = iconsProvider;
        uiSettingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) uiSettingsManager).$init();
        ((api.V2.SubdomainStatisticsViewModel) self).configurationLiveData = uiSettingsManager;
        uiSettingsManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        statisticsManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) uiSettingsManager).$init(statisticsManager, iA3, statisticsManager);
        ((api.V2.SubdomainStatisticsViewModel) self).configurationHolder = uiSettingsManager;
        uiSettingsManager = "subdomain-statistics";
        uiSettingsManager = ((api.m3.Threading) threading).b(uiSettingsManager);
        ((api.V2.SubdomainStatisticsViewModel) self).singleThread = uiSettingsManager;
        return;
    }

    /** a(LV2/n;)Lh/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.V2.SubdomainStatisticsViewModel) arg1).appsProvider;
        return arg1;
    }

    /** b(LV2/n;)LC5/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.V2.SubdomainStatisticsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** c(LV2/n;)Lc1/n; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.V2.SubdomainStatisticsViewModel) arg1).statisticsManager;
        return arg1;
    }

    /** d(LV2/n;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object d(Object arg1, Object arg2, long arg3) throws Throwable {
        arg1 = ((api.V2.SubdomainStatisticsViewModel) arg1).g(arg2, arg3);
        return arg1;
    }

    /** e(LV2/n;)Lj1/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.V2.SubdomainStatisticsViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** g(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object g(Object self, Object selectedDatePeriod, long startTimeForAllRequests) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.SubdomainStatisticsViewModel$g.a;
                    i1 = ((api.java.lang.Enum) selectedDatePeriod).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    iA1 = 4;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    selectedDatePeriod = api.z7.PrimitiveRanges$k.$allocate();
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.z7.PrimitiveRanges$k) selectedDatePeriod).$init(startTimeForAllRequests, l0);
                    block = 7; continue;
                case 5:
                    selectedDatePeriod = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) selectedDatePeriod).$init();
                    throw (Throwable) selectedDatePeriod;
                case 6:
                    selectedDatePeriod = api.g.DatePeriodExtensions.b(selectedDatePeriod);
                    selectedDatePeriod = ((api.L5.TimeRangeUnit$l) selectedDatePeriod).d();
                case 7:
                    return selectedDatePeriod;
            }
        }
    }

    /** f()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel) self).configurationLiveData;
        return o0;
    }

    /** h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void h(Object self, Object companyName, Object domain, Object subdomain) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = "subdomain";
        api.kotlin.jvm.internal.Intrinsics.g(subdomain, o0);
        o0 = ((api.V2.SubdomainStatisticsViewModel) self).singleThread;
        o1 = api.V2.SubdomainStatisticsViewModel$h.$allocate();
        ((api.V2.SubdomainStatisticsViewModel$h) o1).$init(self, subdomain, companyName, domain);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object companyName, Object domain, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.V2.SubdomainStatisticsViewModel) self).iconsProvider;
        ((api.K.IconsProvider) o0).f(companyName, domain, arg3);
        return;
    }

    /** j(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void j(Object self, Object period, Object companyName, Object domain, Object subdomain) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = "subdomain";
        api.kotlin.jvm.internal.Intrinsics.g(subdomain, o0);
        o0 = ((api.V2.SubdomainStatisticsViewModel) self).singleThread;
        o7 = api.V2.SubdomainStatisticsViewModel$i.$allocate();
        o1 = o7;
        o2 = self;
        o3 = period;
        o4 = companyName;
        o5 = domain;
        o6 = subdomain;
        ((api.V2.SubdomainStatisticsViewModel$i) o1).$init(o2, o3, o4, o5, o6);
        ((api.m3.WorkExecutor$P) o0).d(o7);
        return;
    }
}
