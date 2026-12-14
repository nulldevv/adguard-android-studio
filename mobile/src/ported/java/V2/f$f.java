package V2;

/** CompanyStatisticsViewModel.kt */
public final class f$f {
    public final t1.c a;
    public final String b;
    public final com.adguard.android.storage.DatePeriod c;
    public final V2.f$d d;
    public final V2.f$e e;
    public final V2.f$b f;
    public final V2.f$c g;
    public final java.util.List h;
    public final boolean i;
    public final java.util.List j;
    public final boolean k;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI l;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy m;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy n;

    public f$f(t1.c item, String text, com.adguard.android.storage.DatePeriod datePeriod, V2.f$d bundleForRequests, V2.f$e bundleForRequestsCharts, V2.f$b bundleForDataUsage, V2.f$c bundleForDataUsageCharts, java.util.List appStatisticsDataList, boolean flag, java.util.List domainsWithStatisticsData, boolean flag2, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForDataUsage, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy domainsSortedBy, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy applicationsSortedBy) {
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        kotlin.jvm.internal.p.g((Object) bundleForRequests, "bundleForRequests");
        kotlin.jvm.internal.p.g((Object) bundleForRequestsCharts, "bundleForRequestsCharts");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsage, "bundleForDataUsage");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsageCharts, "bundleForDataUsageCharts");
        kotlin.jvm.internal.p.g((Object) appStatisticsDataList, "appStatisticsDataList");
        kotlin.jvm.internal.p.g((Object) domainsWithStatisticsData, "domainsWithStatisticsData");
        kotlin.jvm.internal.p.g((Object) networkTypeForDataUsage, "networkTypeForDataUsage");
        kotlin.jvm.internal.p.g((Object) domainsSortedBy, "domainsSortedBy");
        kotlin.jvm.internal.p.g((Object) applicationsSortedBy, "applicationsSortedBy");
        this.a = item;
        this.b = text;
        this.c = datePeriod;
        this.d = bundleForRequests;
        this.e = bundleForRequestsCharts;
        this.f = bundleForDataUsage;
        this.g = bundleForDataUsageCharts;
        this.h = appStatisticsDataList;
        this.i = flag;
        this.j = domainsWithStatisticsData;
        this.k = flag2;
        this.l = networkTypeForDataUsage;
        this.m = domainsSortedBy;
        this.n = applicationsSortedBy;
    }

    public final java.util.List a() {
        return this.h;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy b() {
        return this.n;
    }

    public final V2.f$b c() {
        return this.f;
    }

    public final V2.f$c d() {
        return this.g;
    }

    public final V2.f$d e() {
        return this.d;
    }

    public final V2.f$e f() {
        return this.e;
    }

    public final t1.c g() {
        return this.a;
    }

    public final String h() {
        return this.b;
    }

    public final com.adguard.android.storage.DatePeriod i() {
        return this.c;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy j() {
        return this.m;
    }

    public final java.util.List k() {
        return this.j;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI l() {
        return this.l;
    }

    public final boolean m() {
        return this.i;
    }

    public final boolean n() {
        return this.k;
    }
}
