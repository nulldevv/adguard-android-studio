package V2;

/** StatisticsViewModel.kt */
public class m$j {
    public final com.adguard.android.storage.DatePeriod a;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI b;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI c;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy d;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;
    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI f;
    public final V2.m$h g;
    public final V2.m$i h;
    public final V2.m$b i;
    public final V2.m$c j;
    public final V2.m$d k;
    public final V2.m$e l;
    public final V2.m$f m;
    public final V2.m$g n;
    public final java.util.List o;
    public final java.util.Map p;
    public final boolean q;
    public final java.util.List r;
    public final boolean s;
    public final double t;

    public m$j(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI2, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI3, V2.m$h item, V2.m$i item2, V2.m$b item3, V2.m$c item4, V2.m$d item5, V2.m$e item6, V2.m$f item7, V2.m$g item8, java.util.List list, java.util.Map map, boolean flag, java.util.List list2, boolean flag2, double value) {
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        kotlin.jvm.internal.p.g((Object) networkTypeForUI, "networkTypeForRequests");
        kotlin.jvm.internal.p.g((Object) networkTypeForUI2, "networkTypeForDataUsage");
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy, "statisticsSortedByForApplications");
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy2, "statisticsSortedByForCompanies");
        kotlin.jvm.internal.p.g((Object) networkTypeForUI3, "networkTypeForDns");
        kotlin.jvm.internal.p.g((Object) item, "bundleForRequests");
        kotlin.jvm.internal.p.g((Object) item2, "bundleForRequestsCharts");
        kotlin.jvm.internal.p.g((Object) item3, "bundleForDataUsage");
        kotlin.jvm.internal.p.g((Object) item4, "bundleForDataUsageCharts");
        kotlin.jvm.internal.p.g((Object) item5, "bundleForDnsDataUsage");
        kotlin.jvm.internal.p.g((Object) item6, "bundleForDnsDataUsageCharts");
        kotlin.jvm.internal.p.g((Object) item7, "bundleForDnsRequests");
        kotlin.jvm.internal.p.g((Object) item8, "bundleForDnsRequestsCharts");
        kotlin.jvm.internal.p.g((Object) map, "appCompanyStatistics");
        this.a = datePeriod;
        this.b = networkTypeForUI;
        this.c = networkTypeForUI2;
        this.d = groupedStatisticsSortedBy;
        this.e = groupedStatisticsSortedBy2;
        this.f = networkTypeForUI3;
        this.g = item;
        this.h = item2;
        this.i = item3;
        this.j = item4;
        this.k = item5;
        this.l = item6;
        this.m = item7;
        this.n = item8;
        this.o = list;
        this.p = map;
        this.q = flag;
        this.r = list2;
        this.s = flag2;
        this.t = value;
    }

    public final java.util.Map a() {
        return this.p;
    }

    public final java.util.List b() {
        return this.o;
    }

    public final double c() {
        return this.t;
    }

    public final V2.m$b d() {
        return this.i;
    }

    public final V2.m$c e() {
        return this.j;
    }

    public final V2.m$d f() {
        return this.k;
    }

    public final V2.m$e g() {
        return this.l;
    }

    public final V2.m$f h() {
        return this.m;
    }

    public final V2.m$g i() {
        return this.n;
    }

    public final V2.m$h j() {
        return this.g;
    }

    public final V2.m$i k() {
        return this.h;
    }

    public final java.util.List l() {
        return this.r;
    }

    public final com.adguard.android.storage.DatePeriod m() {
        return this.a;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI n() {
        return this.c;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI o() {
        return this.f;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI p() {
        return this.b;
    }

    public final boolean q() {
        return this.q;
    }

    public final boolean r() {
        return this.s;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy s() {
        return this.d;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy t() {
        return this.e;
    }
}
