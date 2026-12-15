package lowered.V2;

/** StatisticsViewModel.kt (V2.m$a) */
public final class StatisticsViewModel$a {
    /** LV2/m$h; */
    public Object bundleForRequests;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsBlockedAds;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsBlockedTrackers;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsTotalRequests;
    /** LV2/m$b; */
    public Object bundleForDataUsage;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageSaved;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageSent;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageReceived;
    /** LV2/m$d; */
    public Object bundleForDnsDataUsage;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDnsDataUsageBlocked;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDnsDataUsageTotalRequests;
    /** LV2/m$f; */
    public Object bundleForDnsRequests;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDnsRequestsSaved;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDnsRequestsSent;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDnsRequestsReceived;
    /** Ljava/util/HashMap; */
    public Object bundleForAppStatisticsData;
    /** Ljava/util/HashMap; */
    public Object bundleForCompanyStatisticsData;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        ((api.java.lang.Object) self).$init();
        o7 = api.V2.StatisticsViewModel$h.$allocate();
        l3 = 0L;
        l5 = 0L;
        l1 = 0L;
        o0 = o7;
        ((api.V2.StatisticsViewModel$h) o0).$init(l1, l3, l5);
        ((api.V2.StatisticsViewModel$a) self).bundleForRequests = o7;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForRequestsBlockedAds = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForRequestsBlockedTrackers = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForRequestsTotalRequests = o0;
        o0 = api.V2.StatisticsViewModel$b.$allocate();
        l4 = 0L;
        l6 = 0L;
        l2 = 0L;
        o1 = o0;
        ((api.V2.StatisticsViewModel$b) o1).$init(l2, l4, l6);
        ((api.V2.StatisticsViewModel$a) self).bundleForDataUsage = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDataUsageSaved = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDataUsageSent = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDataUsageReceived = o0;
        o0 = api.V2.StatisticsViewModel$d.$allocate();
        l1 = 0L;
        ((api.V2.StatisticsViewModel$d) o0).$init(l1, l1);
        ((api.V2.StatisticsViewModel$a) self).bundleForDnsDataUsage = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsDataUsageBlocked = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsDataUsageTotalRequests = o0;
        o0 = api.V2.StatisticsViewModel$f.$allocate();
        l2 = 0L;
        o1 = o0;
        ((api.V2.StatisticsViewModel$f) o1).$init(l2, l4, l6);
        ((api.V2.StatisticsViewModel$a) self).bundleForDnsRequests = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsRequestsSaved = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsRequestsSent = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsRequestsReceived = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).bundleForAppStatisticsData = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.StatisticsViewModel$a) self).bundleForCompanyStatisticsData = o0;
        return;
    }

    /** a(Lcom/adguard/android/storage/DatePeriod;Lz7/k;Lz7/k;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;DLW2/c;Ljava/util/List;Ljava/util/Map;)LV2/m$j; */
    public static Object a(Object self, Object selectedDatePeriod, Object chartTimeRangeForRequests, Object chartTimeRangeForDnsRequests, Object selectedNetworkTypeForRequests, Object selectedNetworkTypeForDataUsage, Object selectedStatisticsSortedByForApplications, Object selectedStatisticsSortedByForCompanies, Object selectedNetworkTypeForDns, double batteryUsageMah, Object assistant, Object appStats, Object appCompanyStats) throws Throwable {
        long bits9 = Double.doubleToRawLongBits(batteryUsageMah);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null, o24 = null;
        int i2 = 0, i4 = 0, i5 = 0, i7 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        long l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = chartTimeRangeForRequests;
                    o2 = chartTimeRangeForDnsRequests;
                    o6 = selectedStatisticsSortedByForCompanies;
                    o3 = assistant;
                    o4 = "selectedDatePeriod";
                    o5 = selectedDatePeriod;
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o4);
                    o4 = "chartTimeRangeForRequests";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o4);
                    o4 = "chartTimeRangeForDnsRequests";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o4);
                    o4 = "selectedNetworkTypeForRequests";
                    o7 = selectedNetworkTypeForRequests;
                    api.kotlin.jvm.internal.Intrinsics.g(o7, o4);
                    o4 = "selectedNetworkTypeForDataUsage";
                    o8 = selectedNetworkTypeForDataUsage;
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o4);
                    o4 = "selectedStatisticsSortedByForApplications";
                    o9 = selectedStatisticsSortedByForApplications;
                    api.kotlin.jvm.internal.Intrinsics.g(o9, o4);
                    o4 = "selectedStatisticsSortedByForCompanies";
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o4);
                    o4 = "selectedNetworkTypeForDns";
                    o10 = selectedNetworkTypeForDns;
                    api.kotlin.jvm.internal.Intrinsics.g(o10, o4);
                    o4 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o4);
                    o4 = "appStats";
                    o15 = appStats;
                    api.kotlin.jvm.internal.Intrinsics.g(o15, o4);
                    o4 = "appCompanyStats";
                    o14 = appCompanyStats;
                    api.kotlin.jvm.internal.Intrinsics.g(o14, o4);
                    o23 = api.V2.StatisticsViewModel$j.$allocate();
                    o11 = ((api.V2.StatisticsViewModel$a) o0).bundleForRequests;
                    o12 = api.V2.StatisticsViewModel$i.$allocate();
                    o4 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForRequestsBlockedAds;
                    o4 = ((api.java.util.HashMap) o4).values();
                    o13 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o5 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForRequestsBlockedTrackers;
                    o5 = ((api.java.util.HashMap) o5).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o13);
                    o7 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForRequestsTotalRequests;
                    o7 = ((api.java.util.HashMap) o7).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o13);
                    ((api.V2.StatisticsViewModel$i) o12).$init(o4, o5, o7, o1);
                    o7 = ((api.V2.StatisticsViewModel$a) o0).bundleForDataUsage;
                    o5 = api.V2.StatisticsViewModel$c.$allocate();
                    o4 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDataUsageSaved;
                    o4 = ((api.java.util.HashMap) o4).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o16 = o7;
                    o7 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDataUsageSent;
                    o7 = ((api.java.util.HashMap) o7).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o13);
                    o8 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDataUsageReceived;
                    o8 = ((api.java.util.HashMap) o8).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o13);
                    ((api.V2.StatisticsViewModel$c) o5).$init(o4, o7, o8, o1);
                    o8 = ((api.V2.StatisticsViewModel$a) o0).bundleForDnsDataUsage;
                    o7 = api.V2.StatisticsViewModel$e.$allocate();
                    o1 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDnsDataUsageBlocked;
                    o1 = ((api.java.util.HashMap) o1).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o13);
                    o4 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDnsDataUsageTotalRequests;
                    o4 = ((api.java.util.HashMap) o4).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    ((api.V2.StatisticsViewModel$e) o7).$init(o1, o4, o2);
                    o4 = ((api.V2.StatisticsViewModel$a) o0).bundleForDnsRequests;
                    o1 = api.V2.StatisticsViewModel$g.$allocate();
                    o17 = o4;
                    o4 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDnsRequestsSaved;
                    o4 = ((api.java.util.HashMap) o4).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    o18 = o5;
                    o5 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDnsRequestsSent;
                    o5 = ((api.java.util.HashMap) o5).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o13);
                    chartTimeRangeForRequests = o7;
                    o7 = ((api.V2.StatisticsViewModel$a) o0).chartPointsForDnsRequestsReceived;
                    o7 = ((api.java.util.HashMap) o7).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o13);
                    ((api.V2.StatisticsViewModel$g) o1).$init(o4, o5, o7, o2);
                    o2 = ((api.V2.StatisticsViewModel$a) o0).bundleForAppStatisticsData;
                    i2 = ((api.java.util.HashMap) o2).size();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i7 = 3;
                    if (i2 <= i7) { block = 2; continue; }
                case 1:
                    i19 = i5;
                    block = 3; continue;
                case 2:
                    i19 = i4;
                case 3:
                    o2 = ((api.V2.StatisticsViewModel$a) o0).bundleForCompanyStatisticsData;
                    o20 = ((api.V2.StatisticsViewModel$a) o0).t(o3, o2, o6);
                    o2 = ((api.V2.StatisticsViewModel$a) o0).bundleForCompanyStatisticsData;
                    i2 = ((api.java.util.HashMap) o2).size();
                    o22 = o1;
                    if (i2 <= i7) { block = 5; continue; }
                case 4:
                    i21 = i5;
                    block = 6; continue;
                case 5:
                    i21 = i4;
                case 6:
                    o1 = o23;
                    o2 = selectedDatePeriod;
                    o3 = selectedNetworkTypeForRequests;
                    o4 = selectedNetworkTypeForDataUsage;
                    o13 = o18;
                    o5 = selectedStatisticsSortedByForApplications;
                    o6 = selectedStatisticsSortedByForCompanies;
                    o18 = chartTimeRangeForRequests;
                    o7 = selectedNetworkTypeForDns;
                    o24 = o8;
                    o8 = o11;
                    o9 = o12;
                    o10 = o16;
                    o11 = o13;
                    o12 = o24;
                    o13 = o18;
                    o14 = o17;
                    o15 = o22;
                    o16 = appStats;
                    o17 = appCompanyStats;
                    i18 = i19;
                    o19 = o20;
                    i20 = i21;
                    l21 = bits9;
                    ((api.V2.StatisticsViewModel$j) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, i18, o19, i20, Double.longBitsToDouble(l21));
                    return o23;
            }
        }
    }

    /** b(LW2/c;Ljava/util/HashMap;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object b(Object self, Object assistant, Object bundleForAppStatisticsData, Object selected) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o9 = null;
        int iA2 = 0, iA3 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(assistant, o0);
                    o0 = "bundleForAppStatisticsData";
                    api.kotlin.jvm.internal.Intrinsics.g(bundleForAppStatisticsData, o0);
                    o0 = "selected";
                    api.kotlin.jvm.internal.Intrinsics.g(selected, o0);
                    bundleForAppStatisticsData = ((api.java.util.HashMap) bundleForAppStatisticsData).values();
                    o0 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(bundleForAppStatisticsData, o0);
                    assistant = ((api.W2.AppsAndCompaniesStatisticsAssistant) assistant).i(bundleForAppStatisticsData, selected);
                    iA2 = 3;
                    assistant = api.f7.q.U0(assistant, iA2);
                    bundleForAppStatisticsData = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(assistant, iA3);
                    ((api.java.util.ArrayList) bundleForAppStatisticsData).$init(iA3);
                    assistant = ((api.java.lang.Iterable) assistant).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) assistant).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    selected = ((api.java.util.Iterator) assistant).next();
                    selected = bridge.Runtime.cast(selected, api.W2.AppStatisticsData.class);
                    o9 = api.W2.AppStatisticsToShow.$allocate();
                    o0 = ((api.W2.AppStatisticsData) selected).b();
                    o1 = ((api.h.AppsProvider$d) o0).b();
                    o0 = ((api.W2.AppStatisticsData) selected).b();
                    o2 = ((api.h.AppsProvider$d) o0).a();
                    l3 = ((api.W2.AppStatisticsData) selected).a();
                    l5 = ((api.W2.AppStatisticsData) selected).d();
                    l7 = ((api.W2.AppStatisticsData) selected).c();
                    o0 = o9;
                    ((api.W2.AppStatisticsToShow) o0).$init(o1, o2, l3, l5, l7);
                    ((api.java.util.Collection) bundleForAppStatisticsData).add(o9);
                    block = 1; continue;
                case 3:
                    return bundleForAppStatisticsData;
            }
        }
    }

    /** c()Ljava/util/HashMap; */
    public static Object getBundleForAppStatisticsData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).bundleForAppStatisticsData;
        return o0;
    }

    /** d()Ljava/util/HashMap; */
    public static Object getBundleForCompanyStatisticsData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).bundleForCompanyStatisticsData;
        return o0;
    }

    /** e()LV2/m$b; */
    public static Object getBundleForDataUsage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).bundleForDataUsage;
        return o0;
    }

    /** f()LV2/m$d; */
    public static Object getBundleForDnsDataUsage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).bundleForDnsDataUsage;
        return o0;
    }

    /** g()LV2/m$f; */
    public static Object getBundleForDnsRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).bundleForDnsRequests;
        return o0;
    }

    /** h()LV2/m$h; */
    public static Object getBundleForRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).bundleForRequests;
        return o0;
    }

    /** i()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageReceived(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDataUsageReceived;
        return o0;
    }

    /** j()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageSaved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDataUsageSaved;
        return o0;
    }

    /** k()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageSent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDataUsageSent;
        return o0;
    }

    /** l()Ljava/util/HashMap; */
    public static Object getChartPointsForDnsDataUsageBlocked(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsDataUsageBlocked;
        return o0;
    }

    /** m()Ljava/util/HashMap; */
    public static Object getChartPointsForDnsDataUsageTotalRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsDataUsageTotalRequests;
        return o0;
    }

    /** n()Ljava/util/HashMap; */
    public static Object getChartPointsForDnsRequestsReceived(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsRequestsReceived;
        return o0;
    }

    /** o()Ljava/util/HashMap; */
    public static Object getChartPointsForDnsRequestsSaved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsRequestsSaved;
        return o0;
    }

    /** p()Ljava/util/HashMap; */
    public static Object getChartPointsForDnsRequestsSent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForDnsRequestsSent;
        return o0;
    }

    /** q()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsBlockedAds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForRequestsBlockedAds;
        return o0;
    }

    /** r()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsBlockedTrackers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForRequestsBlockedTrackers;
        return o0;
    }

    /** s()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsTotalRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.StatisticsViewModel$a) self).chartPointsForRequestsTotalRequests;
        return o0;
    }

    /** t(LW2/c;Ljava/util/HashMap;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object t(Object self, Object assistant, Object bundleForCompanyStatisticsData, Object selected) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int iA2 = 0, iA3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bundleForCompanyStatisticsData = ((api.java.util.HashMap) bundleForCompanyStatisticsData).values();
                    o0 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(bundleForCompanyStatisticsData, o0);
                    assistant = ((api.W2.AppsAndCompaniesStatisticsAssistant) assistant).j(bundleForCompanyStatisticsData, selected);
                    iA2 = 3;
                    assistant = api.f7.q.U0(assistant, iA2);
                    bundleForCompanyStatisticsData = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(assistant, iA3);
                    ((api.java.util.ArrayList) bundleForCompanyStatisticsData).$init(iA3);
                    assistant = ((api.java.lang.Iterable) assistant).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) assistant).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    selected = ((api.java.util.Iterator) assistant).next();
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
                    ((api.java.util.Collection) bundleForCompanyStatisticsData).add(o10);
                    block = 1; continue;
                case 3:
                    return bundleForCompanyStatisticsData;
            }
        }
    }
}
