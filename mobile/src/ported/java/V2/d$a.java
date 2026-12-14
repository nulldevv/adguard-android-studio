package V2;

/** AllSubdomainsStatisticsViewModel.kt */
public final class d$a {
    public final String a;
    public final String b;
    public final com.adguard.android.storage.DatePeriod c;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy d;
    public final java.util.List e;

    public d$a(String companyName, String domain, com.adguard.android.storage.DatePeriod selectedDatePeriod, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, java.util.List domains) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) selectedDatePeriod, "selectedDatePeriod");
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) domains, "domains");
        this.a = companyName;
        this.b = domain;
        this.c = selectedDatePeriod;
        this.d = sortedBy;
        this.e = domains;
    }

    public final String a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.e;
    }

    public final com.adguard.android.storage.DatePeriod c() {
        return this.c;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy d() {
        return this.d;
    }
}
