package V2;

/** SubdomainStatisticsViewModel.kt */
public final class n$f {
    public final String a;
    public final String b;
    public final String c;
    public final com.adguard.android.storage.DatePeriod d;
    public final V2.n$d e;
    public final V2.n$e f;
    public final V2.n$b g;
    public final V2.n$c h;
    public final java.util.List i;
    public final boolean j;

    public n$f(String companyName, String domain, String subdomain, com.adguard.android.storage.DatePeriod datePeriod, V2.n$d bundleForRequests, V2.n$e bundleForRequestsCharts, V2.n$b bundleForDataUsage, V2.n$c bundleForDataUsageCharts, java.util.List appsStatisticsData, boolean flag) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) subdomain, "subdomain");
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        kotlin.jvm.internal.p.g((Object) bundleForRequests, "bundleForRequests");
        kotlin.jvm.internal.p.g((Object) bundleForRequestsCharts, "bundleForRequestsCharts");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsage, "bundleForDataUsage");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsageCharts, "bundleForDataUsageCharts");
        kotlin.jvm.internal.p.g((Object) appsStatisticsData, "appsStatisticsData");
        this.a = companyName;
        this.b = domain;
        this.c = subdomain;
        this.d = datePeriod;
        this.e = bundleForRequests;
        this.f = bundleForRequestsCharts;
        this.g = bundleForDataUsage;
        this.h = bundleForDataUsageCharts;
        this.i = appsStatisticsData;
        this.j = flag;
    }

    public final java.util.List a() {
        return this.i;
    }

    public final V2.n$b b() {
        return this.g;
    }

    public final V2.n$c c() {
        return this.h;
    }

    public final V2.n$d d() {
        return this.e;
    }

    public final V2.n$e e() {
        return this.f;
    }

    public final String f() {
        return this.a;
    }

    public final com.adguard.android.storage.DatePeriod g() {
        return this.d;
    }

    public final String h() {
        return this.b;
    }

    public final boolean i() {
        return this.j;
    }

    public final String j() {
        return this.c;
    }
}
