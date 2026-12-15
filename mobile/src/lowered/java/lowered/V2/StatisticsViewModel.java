package lowered.V2;

/** StatisticsViewModel.kt (V2.m) */
public final class StatisticsViewModel {
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LK/a; */
    public Object iconsProvider;
    /** Lp/a; */
    public Object batteryManager;
    /** LG/n; */
    public Object filteringLogManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** LW2/c; */
    public Object assistant;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(Lc1/n;LD1/h;Lj1/c;Lh/d;LK/a;Lp/a;LG/n;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object statisticsManager, Object links, Object uiSettingsManager, Object appsProvider, Object iconsProvider, Object batteryManager, Object filteringLogManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(iconsProvider, o0);
        o0 = "batteryManager";
        api.kotlin.jvm.internal.Intrinsics.g(batteryManager, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringLogManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.V2.StatisticsViewModel) self).statisticsManager = statisticsManager;
        ((api.V2.StatisticsViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.V2.StatisticsViewModel) self).appsProvider = appsProvider;
        ((api.V2.StatisticsViewModel) self).iconsProvider = iconsProvider;
        ((api.V2.StatisticsViewModel) self).batteryManager = batteryManager;
        ((api.V2.StatisticsViewModel) self).filteringLogManager = filteringLogManager;
        uiSettingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) uiSettingsManager).$init();
        ((api.V2.StatisticsViewModel) self).configurationLiveData = uiSettingsManager;
        uiSettingsManager = api.C5.OptionalHolder.$allocate();
        iA4 = 0;
        appsProvider = null;
        iA5 = 1;
        ((api.C5.OptionalHolder) uiSettingsManager).$init(appsProvider, iA5, appsProvider);
        ((api.V2.StatisticsViewModel) self).configurationHolder = uiSettingsManager;
        uiSettingsManager = api.W2.AppsAndCompaniesStatisticsAssistant.$allocate();
        links = ((api.D1.Links) links).I();
        statisticsManager = ((api.c1.n) statisticsManager).getDomainsWithCompanies();
        ((api.W2.AppsAndCompaniesStatisticsAssistant) uiSettingsManager).$init(links, statisticsManager);
        ((api.V2.StatisticsViewModel) self).assistant = uiSettingsManager;
        statisticsManager = "statistics";
        statisticsManager = ((api.m3.Threading) threading).b(statisticsManager);
        ((api.V2.StatisticsViewModel) self).singleThread = statisticsManager;
        return;
    }

    /** c(LV2/m;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;D)LV2/m$j; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, double arg11) throws Throwable {
        long bits10 = Double.doubleToRawLongBits(arg11);
        arg1 = ((api.V2.StatisticsViewModel) arg1).k(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, Double.longBitsToDouble(bits10));
        return arg1;
    }

    /** d(LV2/m;)Lp/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.V2.StatisticsViewModel) arg1).batteryManager;
        return arg1;
    }

    /** e(LV2/m;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.V2.StatisticsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** f(LV2/m;)LG/n; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.V2.StatisticsViewModel) arg1).filteringLogManager;
        return arg1;
    }

    /** g(LV2/m;)Lc1/n; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.V2.StatisticsViewModel) arg1).statisticsManager;
        return arg1;
    }

    /** h(LV2/m;)Lj1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.V2.StatisticsViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** i(LV2/m;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.V2.StatisticsViewModel) arg1).o(arg2, arg3);
        return iA0;
    }

    /** m(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object m(Object self, Object selectedDatePeriod, long startTimeForAllRequests) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.StatisticsViewModel$k.a;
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

    /** A(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void A(Object self, Object statisticsSortedBy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "statisticsSortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsSortedBy, o0);
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$z.$allocate();
        ((api.V2.StatisticsViewModel$z) o1).$init(self, statisticsSortedBy);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** B(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void B(Object self, Object statisticsSortedBy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "statisticsSortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsSortedBy, o0);
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$A.$allocate();
        ((api.V2.StatisticsViewModel$A) o1).$init(self, statisticsSortedBy);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** C(Lh1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void C(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$l.$allocate();
        ((api.V2.StatisticsViewModel$l) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;D)LV2/m$j; */
    public static Object k(Object self, Object simplifiedStatistics, Object simplifiedAppStatistics, Object simplifiedCompanyStatistics, Object selectedDatePeriod, Object selectedNetworkTypeForRequests, Object selectedNetworkTypeForDataUsage, Object selectedStatisticsSortedByForApplications, Object selectedStatisticsSortedByForCompanies, Object selectedNetworkTypeForDns, double batteryUsageMah) throws Throwable {
        long bits10 = Double.doubleToRawLongBits(batteryUsageMah);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o2 = selectedDatePeriod;
                    o9 = selectedNetworkTypeForDns;
                    o1 = api.V2.StatisticsViewModel$a.$allocate();
                    ((api.V2.StatisticsViewModel$a) o1).$init();
                    o3 = ((api.V2.StatisticsViewModel) o0).appsProvider;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.h.AppsProvider) o3).a(i4);
                    o4 = api.C5.Holder.$allocate();
                    l5 = api.java.lang.System.currentTimeMillis();
                    o5 = api.java.lang.Long.valueOf(l5);
                    ((api.C5.Holder) o4).$init(o5);
                    o5 = api.C5.Holder.$allocate();
                    l6 = api.java.lang.System.currentTimeMillis();
                    o6 = api.java.lang.Long.valueOf(l6);
                    ((api.C5.Holder) o5).$init(o6);
                    o6 = ((api.java.lang.Iterable) simplifiedStatistics).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 3; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.h1.SimplifiedConnectionStatistics.class);
                    o8 = selectedNetworkTypeForRequests;
                    ((api.V2.StatisticsViewModel) o0).s(o7, o8, o1);
                    o10 = selectedNetworkTypeForDataUsage;
                    ((api.V2.StatisticsViewModel) o0).p(o7, o10, o1);
                    ((api.V2.StatisticsViewModel) o0).q(o7, o9, o1);
                    ((api.V2.StatisticsViewModel) o0).r(o7, o9, o1);
                    ((api.V2.StatisticsViewModel) o0).t(o7, o4, o5);
                    block = 1; continue;
                case 3:
                    o8 = selectedNetworkTypeForRequests;
                    o10 = selectedNetworkTypeForDataUsage;
                    o6 = ((api.java.lang.Iterable) simplifiedAppStatistics).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.AggregatedAppStatistics.class);
                    o11 = ((api.V2.StatisticsViewModel) o0).assistant;
                    o12 = ((api.V2.StatisticsViewModel$a) o1).getBundleForAppStatisticsData();
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) o11).b(o12, o7, o3);
                    block = 4; continue;
                case 6:
                    o3 = ((api.java.lang.Iterable) simplifiedCompanyStatistics).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.AggregatedCompanyStatistics.class);
                    o7 = ((api.V2.StatisticsViewModel) o0).assistant;
                    o11 = ((api.V2.StatisticsViewModel$a) o1).getBundleForCompanyStatisticsData();
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) o7).c(o11, o6);
                    block = 7; continue;
                case 9:
                    o3 = ((api.C5.Holder) o4).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    o3 = ((api.V2.StatisticsViewModel) o0).m(o2, l3);
                    o4 = ((api.C5.Holder) o5).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    l4 = ((api.java.lang.Number) o4).longValue();
                    o4 = ((api.V2.StatisticsViewModel) o0).m(o2, l4);
                    o5 = ((api.V2.StatisticsViewModel) o0).assistant;
                    o6 = ((api.V2.StatisticsViewModel$a) o1).getBundleForAppStatisticsData();
                    o7 = selectedStatisticsSortedByForApplications;
                    o13 = ((api.V2.StatisticsViewModel$a) o1).b(o5, o6, o7);
                    i5 = 10;
                    i5 = api.f7.q.x(o13, i5);
                    i5 = api.f7.L.d(i5);
                    i6 = 16;
                    i5 = api.z7.l.c(i5, i6);
                    o14 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o14).$init(i5);
                    o5 = ((api.java.lang.Iterable) o13).iterator();
                case 10:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.W2.AppStatisticsToShow.class);
                    o11 = ((api.W2.AppStatisticsToShow) o6).d();
                    o6 = ((api.W2.AppStatisticsToShow) o6).d();
                    o12 = selectedStatisticsSortedByForCompanies;
                    o6 = ((api.V2.StatisticsViewModel) o0).n(o2, o6, o12);
                    o6 = api.e7.Tuples$t.a(o11, o6);
                    o11 = ((api.e7.Tuples$n) o6).c();
                    o6 = ((api.e7.Tuples$n) o6).d();
                    ((api.java.util.Map) o14).put(o11, o6);
                    block = 10; continue;
                case 12:
                    o12 = selectedStatisticsSortedByForCompanies;
                    o15 = ((api.V2.StatisticsViewModel) o0).assistant;
                    o2 = selectedDatePeriod;
                    o5 = selectedNetworkTypeForRequests;
                    o6 = selectedNetworkTypeForDataUsage;
                    o7 = selectedStatisticsSortedByForApplications;
                    o8 = selectedStatisticsSortedByForCompanies;
                    o9 = selectedNetworkTypeForDns;
                    l10 = bits10;
                    o12 = o15;
                    o1 = ((api.V2.StatisticsViewModel$a) o1).a(o2, o3, o4, o5, o6, o7, o8, o9, Double.longBitsToDouble(l10), o12, o13, o14);
                    return o1;
            }
        }
    }

    /** l()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel) self).configurationLiveData;
        return o0;
    }

    /** n(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object n(Object self, Object selectedDatePeriod, Object packageName, Object selected) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, iA3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.StatisticsViewModel) self).statisticsManager;
                    selectedDatePeriod = api.g.DatePeriodExtensions.b(selectedDatePeriod);
                    selectedDatePeriod = ((api.c1.n) o0).E(selectedDatePeriod, packageName);
                    packageName = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) packageName).$init();
                    selectedDatePeriod = ((api.java.lang.Iterable) selectedDatePeriod).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) selectedDatePeriod).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) selectedDatePeriod).next();
                    o0 = bridge.Runtime.cast(o0, api.c1.AggregatedCompanyStatistics.class);
                    o1 = ((api.V2.StatisticsViewModel) self).assistant;
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) o1).c(packageName, o0);
                    block = 1; continue;
                case 3:
                    selectedDatePeriod = ((api.V2.StatisticsViewModel) self).assistant;
                    packageName = ((api.java.util.HashMap) packageName).values();
                    o0 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
                    selectedDatePeriod = ((api.W2.AppsAndCompaniesStatisticsAssistant) selectedDatePeriod).j(packageName, selected);
                    packageName = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(selectedDatePeriod, iA3);
                    ((api.java.util.ArrayList) packageName).$init(iA3);
                    selectedDatePeriod = ((api.java.lang.Iterable) selectedDatePeriod).iterator();
                case 4:
                    iA3 = ((api.java.util.Iterator) selectedDatePeriod).hasNext();
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    selected = ((api.java.util.Iterator) selectedDatePeriod).next();
                    selected = bridge.Runtime.cast(selected, api.W2.SimplifiedCompanyStatisticsData.class);
                    o10 = api.W2.CompanyStatisticsToShow.$allocate();
                    o1 = ((api.W2.SimplifiedCompanyStatisticsData) selected).e();
                    o2 = ((api.W2.SimplifiedCompanyStatisticsData) selected).c();
                    o3 = ((api.W2.SimplifiedCompanyStatisticsData) selected).d();
                    l4 = ((api.W2.SimplifiedCompanyStatisticsData) selected).a();
                    l6 = ((api.W2.SimplifiedCompanyStatisticsData) selected).b();
                    l8 = ((api.W2.SimplifiedCompanyStatisticsData) selected).f();
                    o0 = o10;
                    ((api.W2.CompanyStatisticsToShow) o0).$init(o1, o2, o3, l4, l6, l8);
                    ((api.java.util.Collection) packageName).add(o10);
                    block = 4; continue;
                case 6:
                    return packageName;
            }
        }
    }

    /** o(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Any;
                    if (arg1 == o0) { block = 7; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Cellular;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                    if (arg2 == o0) { block = 7; continue; }
                case 3:
                    o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.WiFi;
                    if (arg1 != o0) { block = 6; continue; }
                case 4:
                    arg1 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    return iA1;
            }
        }
    }

    /** p(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void p(Object self, Object data, Object selectedNetworkTypeForDataUsage, Object bundleForConfiguration) throws Throwable {
        Object o0 = null;
        o0 = api.V2.StatisticsViewModel$m.$allocate();
        ((api.V2.StatisticsViewModel$m) o0).$init(self, selectedNetworkTypeForDataUsage);
        selectedNetworkTypeForDataUsage = api.V2.StatisticsViewModel$n.$allocate();
        ((api.V2.StatisticsViewModel$n) selectedNetworkTypeForDataUsage).$init(bundleForConfiguration);
        ((api.V2.StatisticsViewModel) self).C(data, o0, selectedNetworkTypeForDataUsage);
        return;
    }

    /** q(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void q(Object self, Object data, Object selectedNetworkTypeForDns, Object bundleForConfiguration) throws Throwable {
        Object o0 = null;
        o0 = api.V2.StatisticsViewModel$o.$allocate();
        ((api.V2.StatisticsViewModel$o) o0).$init(self, selectedNetworkTypeForDns);
        selectedNetworkTypeForDns = api.V2.StatisticsViewModel$p.$allocate();
        ((api.V2.StatisticsViewModel$p) selectedNetworkTypeForDns).$init(bundleForConfiguration);
        ((api.V2.StatisticsViewModel) self).C(data, o0, selectedNetworkTypeForDns);
        return;
    }

    /** r(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void r(Object self, Object data, Object selectedNetworkTypeForDns, Object bundleForConfiguration) throws Throwable {
        Object o0 = null;
        o0 = api.V2.StatisticsViewModel$q.$allocate();
        ((api.V2.StatisticsViewModel$q) o0).$init(self, selectedNetworkTypeForDns);
        selectedNetworkTypeForDns = api.V2.StatisticsViewModel$r.$allocate();
        ((api.V2.StatisticsViewModel$r) selectedNetworkTypeForDns).$init(bundleForConfiguration);
        ((api.V2.StatisticsViewModel) self).C(data, o0, selectedNetworkTypeForDns);
        return;
    }

    /** s(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void s(Object self, Object data, Object selectedNetworkTypeForRequests, Object bundleForConfiguration) throws Throwable {
        Object o0 = null;
        o0 = api.V2.StatisticsViewModel$s.$allocate();
        ((api.V2.StatisticsViewModel$s) o0).$init(self, selectedNetworkTypeForRequests);
        selectedNetworkTypeForRequests = api.V2.StatisticsViewModel$t.$allocate();
        ((api.V2.StatisticsViewModel$t) selectedNetworkTypeForRequests).$init(bundleForConfiguration);
        ((api.V2.StatisticsViewModel) self).C(data, o0, selectedNetworkTypeForRequests);
        return;
    }

    /** t(Lh1/a;LC5/a;LC5/a;)V */
    public static void t(Object self, Object data, Object startTimeForRequests, Object startTimeForDnsRequests) throws Throwable {
        Object o2 = null;
        int i0 = 0, iA3 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.h1.SimplifiedConnectionStatistics) data).getDnsTotalRequests();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    l0 = ((api.h1.SimplifiedConnectionStatistics) data).getTime();
                    o2 = ((api.C5.Holder) startTimeForDnsRequests).a();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) o2).longValue();
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    lA1 = ((api.h1.SimplifiedConnectionStatistics) data).getTime();
                    data = api.java.lang.Long.valueOf(lA1);
                    ((api.C5.Holder) startTimeForDnsRequests).b(data);
                    block = 5; continue;
                case 3:
                    l0 = ((api.h1.SimplifiedConnectionStatistics) data).getTime();
                    startTimeForDnsRequests = ((api.C5.Holder) startTimeForRequests).a();
                    startTimeForDnsRequests = bridge.Runtime.cast(startTimeForDnsRequests, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) startTimeForDnsRequests).longValue();
                    iA3 = Long.compare(l0, l2);
                    if (iA3 >= 0) { block = 5; continue; }
                case 4:
                    l0 = ((api.h1.SimplifiedConnectionStatistics) data).getTime();
                    data = api.java.lang.Long.valueOf(l0);
                    ((api.C5.Holder) startTimeForRequests).b(data);
                case 5:
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$u.$allocate();
        ((api.V2.StatisticsViewModel$u) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v(LW2/e;Lkotlin/jvm/functions/Function1;)V */
    public static void v(Object self, Object companyStatistic, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "companyStatistic";
        api.kotlin.jvm.internal.Intrinsics.g(companyStatistic, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.V2.StatisticsViewModel) self).iconsProvider;
        o1 = ((api.W2.CompanyStatisticsToShow) companyStatistic).e();
        o2 = ((api.V2.StatisticsViewModel) self).assistant;
        companyStatistic = ((api.W2.CompanyStatisticsToShow) companyStatistic).d();
        companyStatistic = ((api.W2.AppsAndCompaniesStatisticsAssistant) o2).d(companyStatistic);
        ((api.K.IconsProvider) o0).f(o1, companyStatistic, arg2);
        return;
    }

    /** w(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void w(Object self, Object networkType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(networkType, o0);
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$v.$allocate();
        ((api.V2.StatisticsViewModel$v) o1).$init(self, networkType);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** x(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void x(Object self, Object networkType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(networkType, o0);
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$w.$allocate();
        ((api.V2.StatisticsViewModel$w) o1).$init(self, networkType);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void y(Object self, Object networkType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(networkType, o0);
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$x.$allocate();
        ((api.V2.StatisticsViewModel$x) o1).$init(self, networkType);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** z(Lcom/adguard/android/storage/DatePeriod;)V */
    public static void z(Object self, Object datePeriod) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "datePeriod";
        api.kotlin.jvm.internal.Intrinsics.g(datePeriod, o0);
        o0 = ((api.V2.StatisticsViewModel) self).singleThread;
        o1 = api.V2.StatisticsViewModel$y.$allocate();
        ((api.V2.StatisticsViewModel$y) o1).$init(self, datePeriod);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
