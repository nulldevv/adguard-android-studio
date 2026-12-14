package V2;

/** DomainStatisticsViewModel.kt */
public final class j$f {
    public final String a;
    public final String b;
    public final com.adguard.android.storage.DatePeriod c;
    public final V2.j$d d;
    public final V2.j$e e;
    public final V2.j$b f;
    public final V2.j$c g;
    public final java.util.List h;
    public final boolean i;
    public final java.util.List j;
    public final boolean k;

    public j$f(String companyName, String domain, com.adguard.android.storage.DatePeriod datePeriod, V2.j$d bundleForRequests, V2.j$e bundleForRequestsCharts, V2.j$b bundleForDataUsage, V2.j$c bundleForDataUsageCharts, java.util.List subdomainsStatisticsData, boolean flag, java.util.List appsStatisticsData, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        kotlin.jvm.internal.p.g((Object) bundleForRequests, "bundleForRequests");
        kotlin.jvm.internal.p.g((Object) bundleForRequestsCharts, "bundleForRequestsCharts");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsage, "bundleForDataUsage");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsageCharts, "bundleForDataUsageCharts");
        kotlin.jvm.internal.p.g((Object) subdomainsStatisticsData, "subdomainsStatisticsData");
        kotlin.jvm.internal.p.g((Object) appsStatisticsData, "appsStatisticsData");
        this.a = companyName;
        this.b = domain;
        this.c = datePeriod;
        this.d = bundleForRequests;
        this.e = bundleForRequestsCharts;
        this.f = bundleForDataUsage;
        this.g = bundleForDataUsageCharts;
        this.h = subdomainsStatisticsData;
        this.i = flag;
        this.j = appsStatisticsData;
        this.k = flag2;
    }

    public final java.util.List a() {
        return this.j;
    }

    public final V2.j$b b() {
        return this.f;
    }

    public final V2.j$c c() {
        return this.g;
    }

    public final V2.j$d d() {
        return this.d;
    }

    public final V2.j$e e() {
        return this.e;
    }

    public final String f() {
        return this.a;
    }

    public final com.adguard.android.storage.DatePeriod g() {
        return this.c;
    }

    public final String h() {
        return this.b;
    }

    public final boolean i() {
        return this.k;
    }

    public final boolean j() {
        return this.i;
    }

    public final java.util.List k() {
        return this.h;
    }
}
