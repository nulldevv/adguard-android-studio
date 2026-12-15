package lowered.V2;

/** ApplicationStatisticsViewModel.kt (V2.e) */
public final class ApplicationStatisticsViewModel {
    /** LV2/e$g; */
    public static Object m;
    /** LC3/n; */
    public static Object n;
    /** Landroid/content/Context; */
    public Object context;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LK/a; */
    public Object iconsProvider;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** LH/x; */
    public Object firewallManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V2.ApplicationStatisticsViewModel$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V2.ApplicationStatisticsViewModel$g) o0).$init(o1);
        api.V2.ApplicationStatisticsViewModel.m = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.V2.ApplicationStatisticsViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.V2.ApplicationStatisticsViewModel.n = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lj1/c;Lc1/n;Lh/d;LK/a;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;LH/x;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object uiSettingsManager, Object statisticsManager, Object appsProvider, Object iconsProvider, Object filteringManager, Object httpsFilteringManager, Object outboundProxyManager, Object firewallManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(iconsProvider, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.ApplicationStatisticsViewModel) self).context = context;
        ((api.V2.ApplicationStatisticsViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.V2.ApplicationStatisticsViewModel) self).statisticsManager = statisticsManager;
        ((api.V2.ApplicationStatisticsViewModel) self).appsProvider = appsProvider;
        ((api.V2.ApplicationStatisticsViewModel) self).iconsProvider = iconsProvider;
        ((api.V2.ApplicationStatisticsViewModel) self).filteringManager = filteringManager;
        ((api.V2.ApplicationStatisticsViewModel) self).httpsFilteringManager = httpsFilteringManager;
        ((api.V2.ApplicationStatisticsViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.V2.ApplicationStatisticsViewModel) self).firewallManager = firewallManager;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.V2.ApplicationStatisticsViewModel) self).configurationLiveData = context;
        context = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        uiSettingsManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) context).$init(uiSettingsManager, iA3, uiSettingsManager);
        ((api.V2.ApplicationStatisticsViewModel) self).configurationHolder = context;
        context = "application-statistics";
        context = ((api.m3.Threading) threading).b(context);
        ((api.V2.ApplicationStatisticsViewModel) self).singleThread = context;
        return;
    }

    /** a(LV2/e;I)LV2/e$a; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).i(arg2);
        return arg1;
    }

    /** b(LV2/e;)Lh/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).appsProvider;
        return arg1;
    }

    /** c(LV2/e;)LC5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** d(LV2/e;)Landroid/content/Context; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).context;
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.V2.ApplicationStatisticsViewModel.n;
        return o0;
    }

    /** f(LV2/e;)Lc1/n; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).statisticsManager;
        return arg1;
    }

    /** g(LV2/e;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object g(Object arg1, Object arg2, long arg3) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).k(arg2, arg3);
        return arg1;
    }

    /** h(LV2/e;)Lj1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.V2.ApplicationStatisticsViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** i(I)LV2/e$a; */
    public static Object i(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o12 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).C1();
                    o1 = api.java.lang.Integer.valueOf(uid);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.F.FilteringPermissionsBundle.class);
                    o1 = ((api.V2.ApplicationStatisticsViewModel) self).httpsFilteringManager;
                    o1 = ((api.J.HttpsFilteringManager) o1).m4();
                    o12 = api.V2.ApplicationStatisticsViewModel$a.$allocate();
                    i2 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o0).getBlockAds();
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    block = 4; continue;
                case 3:
                    i3 = i2;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.F.FilteringPermissionsBundle) o0).j();
                    i4 = i0;
                    block = 7; continue;
                case 6:
                    i4 = i2;
                case 7:
                    i0 = 0;
                    o0 = null;
                    i5 = ((api.J.HttpsFilteringChecker) o1).c(uid, i0, i0);
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).outboundProxyManager;
                    i6 = ((api.I0.OutboundProxyManager) o0).S4(uid);
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).firewallManager;
                    i7 = ((api.H.FirewallManager) o0).J8(uid);
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).firewallManager;
                    i8 = ((api.H.FirewallManager) o0).N4(uid);
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).firewallManager;
                    i9 = ((api.H.FirewallManager) o0).gb(uid);
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).firewallManager;
                    i10 = ((api.H.FirewallManager) o0).R6(uid);
                    o0 = ((api.V2.ApplicationStatisticsViewModel) self).firewallManager;
                    i11 = ((api.H.FirewallManager) o0).Z4(uid);
                    o2 = o12;
                    ((api.V2.ApplicationStatisticsViewModel$a) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11);
                    return o12;
            }
        }
    }

    /** j()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel) self).configurationLiveData;
        return o0;
    }

    /** k(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object k(Object self, Object selectedDatePeriod, long startTimeForAllRequests) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.ApplicationStatisticsViewModel$i.a;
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

    /** l(Lc1/e;Lkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, Object companyStatistic, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "companyStatistic";
        api.kotlin.jvm.internal.Intrinsics.g(companyStatistic, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.V2.ApplicationStatisticsViewModel) self).iconsProvider;
        o1 = ((api.c1.CompanyRequestsStatisticsData) companyStatistic).c();
        o1 = ((api.t1.Company) o1).e();
        companyStatistic = ((api.c1.CompanyRequestsStatisticsData) companyStatistic).d();
        ((api.K.IconsProvider) o0).f(o1, companyStatistic, arg2);
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.V2.ApplicationStatisticsViewModel) self).singleThread;
        o1 = api.V2.ApplicationStatisticsViewModel$j.$allocate();
        ((api.V2.ApplicationStatisticsViewModel$j) o1).$init(self, packageName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V */
    public static void n(Object self, Object datePeriod, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "datePeriod";
        api.kotlin.jvm.internal.Intrinsics.g(datePeriod, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.V2.ApplicationStatisticsViewModel) self).singleThread;
        o1 = api.V2.ApplicationStatisticsViewModel$k.$allocate();
        ((api.V2.ApplicationStatisticsViewModel$k) o1).$init(self, datePeriod, packageName);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
