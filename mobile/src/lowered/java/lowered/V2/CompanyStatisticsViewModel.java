package lowered.V2;

/** CompanyStatisticsViewModel.kt (V2.f) */
public final class CompanyStatisticsViewModel {
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LK/a; */
    public Object iconsProvider;
    /** Lz1/d; */
    public Object companiesDataProvider;
    /** LF5/f; */
    public Object localization;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** LW2/c; */
    public Object assistant;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(LD1/h;Lj1/c;Lc1/n;Lh/d;LK/a;Lz1/d;LF5/f;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object uiSettingsManager, Object statisticsManager, Object appsProvider, Object iconsProvider, Object companiesDataProvider, Object localization, Object threading) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(iconsProvider, o0);
        o0 = "companiesDataProvider";
        api.kotlin.jvm.internal.Intrinsics.g(companiesDataProvider, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.CompanyStatisticsViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.V2.CompanyStatisticsViewModel) self).statisticsManager = statisticsManager;
        ((api.V2.CompanyStatisticsViewModel) self).appsProvider = appsProvider;
        ((api.V2.CompanyStatisticsViewModel) self).iconsProvider = iconsProvider;
        ((api.V2.CompanyStatisticsViewModel) self).companiesDataProvider = companiesDataProvider;
        ((api.V2.CompanyStatisticsViewModel) self).localization = localization;
        uiSettingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) uiSettingsManager).$init();
        ((api.V2.CompanyStatisticsViewModel) self).configurationLiveData = uiSettingsManager;
        uiSettingsManager = api.C5.OptionalHolder.$allocate();
        iA4 = 0;
        appsProvider = null;
        iA5 = 1;
        ((api.C5.OptionalHolder) uiSettingsManager).$init(appsProvider, iA5, appsProvider);
        ((api.V2.CompanyStatisticsViewModel) self).configurationHolder = uiSettingsManager;
        uiSettingsManager = api.W2.AppsAndCompaniesStatisticsAssistant.$allocate();
        links = ((api.D1.Links) links).I();
        statisticsManager = ((api.c1.n) statisticsManager).getDomainsWithCompanies();
        ((api.W2.AppsAndCompaniesStatisticsAssistant) uiSettingsManager).$init(links, statisticsManager);
        ((api.V2.CompanyStatisticsViewModel) self).assistant = uiSettingsManager;
        links = "company-statistics";
        links = ((api.m3.Threading) threading).b(links);
        ((api.V2.CompanyStatisticsViewModel) self).singleThread = links;
        return;
    }

    /** a(LV2/f;)Lh/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).appsProvider;
        return arg1;
    }

    /** b(LV2/f;)LW2/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).assistant;
        return arg1;
    }

    /** c(LV2/f;)Lz1/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).companiesDataProvider;
        return arg1;
    }

    /** d(LV2/f;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object d(Object arg1, Object arg2, long arg3) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).i(arg2, arg3);
        return arg1;
    }

    /** e(LV2/f;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** f(LV2/f;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).localization;
        return arg1;
    }

    /** g(LV2/f;)Lc1/n; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).statisticsManager;
        return arg1;
    }

    /** h(LV2/f;)Lj1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.V2.CompanyStatisticsViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** i(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object i(Object self, Object selectedDatePeriod, long startTimeForAllRequests) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.CompanyStatisticsViewModel$g.a;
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

    /** j()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.CompanyStatisticsViewModel) self).configurationLiveData;
        return o0;
    }

    /** k(Lt1/c;Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object company, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "company";
        api.kotlin.jvm.internal.Intrinsics.g(company, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).iconsProvider;
        o1 = ((api.t1.Company) company).e();
        o2 = ((api.V2.CompanyStatisticsViewModel) self).assistant;
        company = ((api.t1.Company) company).f();
        company = ((api.W2.AppsAndCompaniesStatisticsAssistant) o2).g(company);
        ((api.K.IconsProvider) o0).f(o1, company, arg2);
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object companyName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).singleThread;
        o1 = api.V2.CompanyStatisticsViewModel$h.$allocate();
        ((api.V2.CompanyStatisticsViewModel$h) o1).$init(self, companyName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void m(Object self, Object companyName, Object domain, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).iconsProvider;
        ((api.K.IconsProvider) o0).f(companyName, domain, arg3);
        return;
    }

    /** n(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V */
    public static void n(Object self, Object period, Object companyName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).singleThread;
        o1 = api.V2.CompanyStatisticsViewModel$i.$allocate();
        ((api.V2.CompanyStatisticsViewModel$i) o1).$init(self, period, companyName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V */
    public static void o(Object self, Object networkType, Object companyName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(networkType, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).singleThread;
        o1 = api.V2.CompanyStatisticsViewModel$j.$allocate();
        ((api.V2.CompanyStatisticsViewModel$j) o1).$init(self, networkType, companyName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void p(Object self, Object sortedBy, Object companyName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(sortedBy, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).singleThread;
        o1 = api.V2.CompanyStatisticsViewModel$k.$allocate();
        ((api.V2.CompanyStatisticsViewModel$k) o1).$init(self, sortedBy, companyName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void q(Object self, Object sortedBy, Object companyName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(sortedBy, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(companyName, o0);
        o0 = ((api.V2.CompanyStatisticsViewModel) self).singleThread;
        o1 = api.V2.CompanyStatisticsViewModel$l.$allocate();
        ((api.V2.CompanyStatisticsViewModel$l) o1).$init(self, sortedBy, companyName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
