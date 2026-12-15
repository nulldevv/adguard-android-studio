package lowered.V2;

/** ApplicationStatisticsViewModel.kt (V2.e$b) */
public final class ApplicationStatisticsViewModel$b {
    /** LV2/e$e; */
    public Object bundleForRequests;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsBlockedAds;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsBlockedTrackers;
    /** Ljava/util/HashMap; */
    public Object chartPointsForRequestsTotalRequests;
    /** LV2/e$c; */
    public Object bundleForDataUsage;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageSaved;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageSent;
    /** Ljava/util/HashMap; */
    public Object chartPointsForDataUsageReceived;
    /** Ljava/util/HashMap; */
    public Object bundleForCompanyStatisticsData;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        ((api.java.lang.Object) self).$init();
        o7 = api.V2.ApplicationStatisticsViewModel$e.$allocate();
        l3 = 0L;
        l5 = 0L;
        l1 = 0L;
        o0 = o7;
        ((api.V2.ApplicationStatisticsViewModel$e) o0).$init(l1, l3, l5);
        ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForRequests = o7;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForRequestsBlockedAds = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForRequestsBlockedTrackers = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForRequestsTotalRequests = o0;
        o0 = api.V2.ApplicationStatisticsViewModel$c.$allocate();
        l4 = 0L;
        l6 = 0L;
        l2 = 0L;
        o1 = o0;
        ((api.V2.ApplicationStatisticsViewModel$c) o1).$init(l2, l4, l6);
        ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForDataUsage = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForDataUsageSaved = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForDataUsageSent = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForDataUsageReceived = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForCompanyStatisticsData = o0;
        return;
    }

    /** a(Landroid/content/Context;Ljava/lang/String;Lh/d$d;Lcom/adguard/android/storage/DatePeriod;Lz7/k;LV2/e$a;)LV2/e$h; */
    public static Object a(Object self, Object context, Object packageName, Object selectedApp, Object selectedDatePeriod, Object chartTimeRangeForRequests, Object appManagementSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i3 = 0, i7 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = chartTimeRangeForRequests;
                    o2 = "context";
                    o3 = context;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    o2 = "packageName";
                    o4 = packageName;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o2);
                    o2 = "selectedApp";
                    o5 = selectedApp;
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o2);
                    o2 = "selectedDatePeriod";
                    o8 = selectedDatePeriod;
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o2);
                    o2 = "chartTimeRangeForRequests";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = "appManagementSettings";
                    o15 = appManagementSettings;
                    api.kotlin.jvm.internal.Intrinsics.g(o15, o2);
                    o2 = api.V2.ApplicationStatisticsViewModel$h.$allocate();
                    o5 = ((api.h.AppsProvider$d) selectedApp).a();
                    o6 = ((api.V2.ApplicationStatisticsViewModel$b) self).l(context, packageName);
                    o9 = ((api.V2.ApplicationStatisticsViewModel$b) o0).bundleForRequests;
                    o10 = api.V2.ApplicationStatisticsViewModel$f.$allocate();
                    o3 = ((api.V2.ApplicationStatisticsViewModel$b) o0).chartPointsForRequestsBlockedAds;
                    o3 = ((api.java.util.HashMap) o3).values();
                    o7 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o7);
                    o11 = ((api.V2.ApplicationStatisticsViewModel$b) o0).chartPointsForRequestsBlockedTrackers;
                    o11 = ((api.java.util.HashMap) o11).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o7);
                    o12 = ((api.V2.ApplicationStatisticsViewModel$b) o0).chartPointsForRequestsTotalRequests;
                    o12 = ((api.java.util.HashMap) o12).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o7);
                    ((api.V2.ApplicationStatisticsViewModel$f) o10).$init(o3, o11, o12, o1);
                    o11 = ((api.V2.ApplicationStatisticsViewModel$b) o0).bundleForDataUsage;
                    o12 = api.V2.ApplicationStatisticsViewModel$d.$allocate();
                    o3 = ((api.V2.ApplicationStatisticsViewModel$b) o0).chartPointsForDataUsageSaved;
                    o3 = ((api.java.util.HashMap) o3).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o7);
                    o13 = ((api.V2.ApplicationStatisticsViewModel$b) o0).chartPointsForDataUsageSent;
                    o13 = ((api.java.util.HashMap) o13).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o7);
                    o14 = ((api.V2.ApplicationStatisticsViewModel$b) o0).chartPointsForDataUsageReceived;
                    o14 = ((api.java.util.HashMap) o14).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o7);
                    ((api.V2.ApplicationStatisticsViewModel$d) o12).$init(o3, o13, o14, o1);
                    o13 = ((api.V2.ApplicationStatisticsViewModel$b) self).k();
                    o1 = ((api.V2.ApplicationStatisticsViewModel$b) o0).bundleForCompanyStatisticsData;
                    i1 = ((api.java.util.HashMap) o1).size();
                    i3 = 3;
                    if (i1 <= i3) { block = 3; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    i14 = i1;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 2; continue;
                case 4:
                    i7 = 0;
                    o7 = null;
                    o3 = o2;
                    o4 = packageName;
                    o8 = selectedDatePeriod;
                    o15 = appManagementSettings;
                    ((api.V2.ApplicationStatisticsViewModel$h) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, i14, o15);
                    return o2;
            }
        }
    }

    /** b()Ljava/util/HashMap; */
    public static Object getBundleForCompanyStatisticsData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForCompanyStatisticsData;
        return o0;
    }

    /** c()LV2/e$c; */
    public static Object getBundleForDataUsage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForDataUsage;
        return o0;
    }

    /** d()LV2/e$e; */
    public static Object getBundleForRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForRequests;
        return o0;
    }

    /** e()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageReceived(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForDataUsageReceived;
        return o0;
    }

    /** f()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageSaved(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForDataUsageSaved;
        return o0;
    }

    /** g()Ljava/util/HashMap; */
    public static Object getChartPointsForDataUsageSent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForDataUsageSent;
        return o0;
    }

    /** h()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsBlockedAds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForRequestsBlockedAds;
        return o0;
    }

    /** i()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsBlockedTrackers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForRequestsBlockedTrackers;
        return o0;
    }

    /** j()Ljava/util/HashMap; */
    public static Object getChartPointsForRequestsTotalRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).chartPointsForRequestsTotalRequests;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.ApplicationStatisticsViewModel$b) self).bundleForCompanyStatisticsData;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.c1.CompanyRequestsStatisticsData.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.V2.Comparisons$b$a.$allocate();
                    ((api.V2.Comparisons$b$a) o0).$init();
                    o0 = api.f7.q.S0(o1, o0);
                    i1 = 3;
                    o0 = api.f7.q.U0(o0, i1);
                    return o0;
            }
        }
    }

    /** l(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object l(Object self, Object context, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.ApplicationStatisticsViewModel.e();
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        i2 = 0;
                        o2 = null;
                        context = ((api.android.content.pm.PackageManager) context).getPackageInfo(packageName, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get package info for package name: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(packageName, context);
                    context = o1;
                case 4:
                    if (context != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    context = ((api.android.content.pm.PackageInfo) context).applicationInfo;
                    if (context == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.android.content.pm.ApplicationInfo) context).uid;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                case 8:
                    return o1;
            }
        }
    }
}
