package lowered.V2;

/** SubdomainStatisticsViewModel.kt (V2.n$a) */
public final class SubdomainStatisticsViewModel$a {
    /** LV2/n$d; */
    public Object bundleForRequests;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsBlockedAds;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsBlockedTrackers;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsTotalRequests;
    /** LV2/n$b; */
    public Object bundleForDataUsage;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageSaved;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageSent;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageReceived;
    /** Ljava/util/HashMap; */
    public Object bundleForAppStatisticsData;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        ((api.java.lang.Object) self).$init();
        o7 = api.V2.SubdomainStatisticsViewModel$d.$allocate();
        l3 = 0L;
        l5 = 0L;
        l1 = 0L;
        o0 = o7;
        ((api.V2.SubdomainStatisticsViewModel$d) o0).$init(l1, l3, l5);
        ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForRequests = o7;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForRequestsBlockedAds = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForRequestsBlockedTrackers = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForRequestsTotalRequests = o0;
        o0 = api.V2.SubdomainStatisticsViewModel$b.$allocate();
        l4 = 0L;
        l6 = 0L;
        l2 = 0L;
        o1 = o0;
        ((api.V2.SubdomainStatisticsViewModel$b) o1).$init(l2, l4, l6);
        ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForDataUsage = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForDataUsageSaved = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForDataUsageSent = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForDataUsageReceived = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForAppStatisticsData = o0;
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lz7/k;)LV2/n$f; */
    public static Object a(Object self, Object companyName, Object domain, Object subdomain, Object selectedDatePeriod, Object chartTimeRangeForRequests) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i3 = 0, i10 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = chartTimeRangeForRequests;
                    o2 = "companyName";
                    o4 = companyName;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o2);
                    o2 = "domain";
                    o5 = domain;
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o2);
                    o2 = "subdomain";
                    o6 = subdomain;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o2);
                    o2 = "selectedDatePeriod";
                    o7 = selectedDatePeriod;
                    api.kotlin.jvm.internal.Intrinsics.g(o7, o2);
                    o2 = "chartTimeRangeForRequests";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = api.V2.SubdomainStatisticsViewModel$f.$allocate();
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o0).bundleForRequests;
                    o9 = api.V2.SubdomainStatisticsViewModel$e.$allocate();
                    o3 = ((api.V2.SubdomainStatisticsViewModel$a) o0).chartPointsForRequestsBlockedAds;
                    o3 = ((api.java.util.HashMap) o3).values();
                    o10 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o10);
                    o11 = ((api.V2.SubdomainStatisticsViewModel$a) o0).chartPointsForRequestsBlockedTrackers;
                    o11 = ((api.java.util.HashMap) o11).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o10);
                    o12 = ((api.V2.SubdomainStatisticsViewModel$a) o0).chartPointsForRequestsTotalRequests;
                    o12 = ((api.java.util.HashMap) o12).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o10);
                    ((api.V2.SubdomainStatisticsViewModel$e) o9).$init(o3, o11, o12, o1);
                    o11 = ((api.V2.SubdomainStatisticsViewModel$a) o0).bundleForDataUsage;
                    o12 = api.V2.SubdomainStatisticsViewModel$c.$allocate();
                    o3 = ((api.V2.SubdomainStatisticsViewModel$a) o0).chartPointsForDataUsageSaved;
                    o3 = ((api.java.util.HashMap) o3).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o10);
                    o13 = ((api.V2.SubdomainStatisticsViewModel$a) o0).chartPointsForDataUsageSent;
                    o13 = ((api.java.util.HashMap) o13).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o10);
                    o14 = ((api.V2.SubdomainStatisticsViewModel$a) o0).chartPointsForDataUsageReceived;
                    o14 = ((api.java.util.HashMap) o14).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o10);
                    ((api.V2.SubdomainStatisticsViewModel$c) o12).$init(o3, o13, o14, o1);
                    o1 = ((api.V2.SubdomainStatisticsViewModel$a) self).b();
                    o3 = ((api.V2.SubdomainStatisticsViewModel$a) o0).bundleForAppStatisticsData;
                    i3 = ((api.java.util.HashMap) o3).size();
                    i10 = 3;
                    if (i3 <= i10) { block = 3; continue; }
                case 1:
                    i3 = 1;
                case 2:
                    i13 = i3;
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                    block = 2; continue;
                case 4:
                    o3 = o2;
                    o4 = companyName;
                    o5 = domain;
                    o6 = subdomain;
                    o7 = selectedDatePeriod;
                    o10 = o11;
                    o11 = o12;
                    o12 = o1;
                    ((api.V2.SubdomainStatisticsViewModel$f) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, i13);
                    return o2;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForAppStatisticsData;
        o0 = ((api.java.util.HashMap) o0).values();
        o1 = "<get-values>(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.V2.Comparisons$a$a$n$a$a.$allocate();
        ((api.V2.Comparisons$a$a$n$a$a) o1).$init();
        o0 = api.f7.q.S0(o0, o1);
        i1 = 3;
        o0 = api.f7.q.U0(o0, i1);
        return o0;
    }

    /** c()Ljava/util/HashMap; */
    public static Object getBundleForAppStatisticsData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForAppStatisticsData;
        return o0;
    }

    /** d()LV2/n$b; */
    public static Object getBundleForDataUsage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForDataUsage;
        return o0;
    }

    /** e()LV2/n$d; */
    public static Object getBundleForRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).bundleForRequests;
        return o0;
    }

    /** f()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageReceived(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForDataUsageReceived;
        return o0;
    }

    /** g()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageSaved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForDataUsageSaved;
        return o0;
    }

    /** h()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageSent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForDataUsageSent;
        return o0;
    }

    /** i()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsBlockedAds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForRequestsBlockedAds;
        return o0;
    }

    /** j()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsBlockedTrackers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForRequestsBlockedTrackers;
        return o0;
    }

    /** k()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsTotalRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.SubdomainStatisticsViewModel$a) self).chartPointsForRequestsTotalRequests;
        return o0;
    }
}
