package V2;

/** AllDomainsStatisticsViewModel.kt */
public final class c$a {
    public final String a;
    public final com.adguard.android.storage.DatePeriod b;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy c;
    public final java.util.List d;

    public c$a(String companyName, com.adguard.android.storage.DatePeriod selectedDatePeriod, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, java.util.List domains) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) selectedDatePeriod, "selectedDatePeriod");
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) domains, "domains");
        this.a = companyName;
        this.b = selectedDatePeriod;
        this.c = sortedBy;
        this.d = domains;
    }

    public final String a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.d;
    }

    public final com.adguard.android.storage.DatePeriod c() {
        return this.b;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy d() {
        return this.c;
    }
}
