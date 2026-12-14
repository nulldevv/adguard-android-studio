package V2;

/** ApplicationStatisticsViewModel.kt */
public final class e$h {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final com.adguard.android.storage.DatePeriod e;
    public final V2.e$e f;
    public final V2.e$f g;
    public final V2.e$c h;
    public final V2.e$d i;
    public final java.util.List j;
    public final boolean k;
    public final V2.e$a l;

    public e$h(String packageName, String applicationName, Integer integer, String text, com.adguard.android.storage.DatePeriod datePeriod, V2.e$e bundleForRequests, V2.e$f bundleForRequestsCharts, V2.e$c bundleForDataUsage, V2.e$d bundleForDataUsageCharts, java.util.List companyStatisticsToShow, boolean flag, V2.e$a appManagementSettings) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) applicationName, "applicationName");
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        kotlin.jvm.internal.p.g((Object) bundleForRequests, "bundleForRequests");
        kotlin.jvm.internal.p.g((Object) bundleForRequestsCharts, "bundleForRequestsCharts");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsage, "bundleForDataUsage");
        kotlin.jvm.internal.p.g((Object) bundleForDataUsageCharts, "bundleForDataUsageCharts");
        kotlin.jvm.internal.p.g((Object) companyStatisticsToShow, "companyStatisticsToShow");
        kotlin.jvm.internal.p.g((Object) appManagementSettings, "appManagementSettings");
        this.a = packageName;
        this.b = applicationName;
        this.c = integer;
        this.d = text;
        this.e = datePeriod;
        this.f = bundleForRequests;
        this.g = bundleForRequestsCharts;
        this.h = bundleForDataUsage;
        this.i = bundleForDataUsageCharts;
        this.j = companyStatisticsToShow;
        this.k = flag;
        this.l = appManagementSettings;
    }

    public final V2.e$a a() {
        return this.l;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final V2.e$c d() {
        return this.h;
    }

    public final V2.e$d e() {
        return this.i;
    }

    public final V2.e$e f() {
        return this.f;
    }

    public final V2.e$f g() {
        return this.g;
    }

    public final java.util.List h() {
        return this.j;
    }

    public final com.adguard.android.storage.DatePeriod i() {
        return this.e;
    }

    public final String j() {
        return this.a;
    }

    public final boolean k() {
        return this.k;
    }

    public final Integer l() {
        return this.c;
    }
}
