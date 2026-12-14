package V2;

/** AllSubdomainsStatisticsViewModel.kt */
public final class d extends androidx.lifecycle.ViewModel {
    public final j1.c a;
    public final c1.n b;
    public final K.a c;
    public final g5.l d;
    public final C5.b e;
    public final m3.L f;

    public d(j1.c uiSettingsManager, c1.n statisticsManager, K.a iconsProvider, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) uiSettingsManager, "uiSettingsManager");
        kotlin.jvm.internal.p.g((Object) statisticsManager, "statisticsManager");
        kotlin.jvm.internal.p.g((Object) iconsProvider, "iconsProvider");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = uiSettingsManager;
        this.b = statisticsManager;
        this.c = iconsProvider;
        g5.l item = new g5.l();
        this.d = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
        m3.L item3 = threading.b("all-subdomains-statistics");
        this.f = item3;
    }

    public static final C5.b a(V2.d item) {
        return item.e;
    }

    public static final c1.n b(V2.d item) {
        return item.b;
    }

    public static final j1.c c(V2.d item) {
        return item.a;
    }

    public final g5.l d() {
        return this.d;
    }

    public final void e(String companyName, String domain) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        m3.L item = this.f;
        V2.d$b item2 = new V2.d$b(this, domain, companyName);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void f(String companyName, String domain, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) block, "block");
        K.a item = this.c;
        item.f(companyName, domain, block);
    }

    public final void g(com.adguard.android.storage.DatePeriod period, String companyName, String domain) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        m3.L item = this.f;
        V2.d$c item2 = new V2.d$c(this, period, companyName, domain);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void h(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, String companyName, String domain) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        m3.L item = this.f;
        V2.d$d item2 = new V2.d$d(this, sortedBy, companyName, domain);
        ((m3.P) item).d((t7.a) item2);
    }
}
