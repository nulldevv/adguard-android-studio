package V2;

/** AllDomainsStatisticsViewModel.kt */
public final class c extends androidx.lifecycle.ViewModel {
    public final j1.c a;
    public final c1.n b;
    public final K.a c;
    public final g5.l d;
    public final C5.b e;
    public final m3.L f;

    public c(j1.c uiSettingsManager, c1.n statisticsManager, K.a iconsProvider, m3.N threading) {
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
        m3.L item3 = threading.b("all-domains-statistics");
        this.f = item3;
    }

    public static final C5.b a(V2.c item) {
        return item.e;
    }

    public static final c1.n b(V2.c item) {
        return item.b;
    }

    public static final j1.c c(V2.c item) {
        return item.a;
    }

    public final g5.l d() {
        return this.d;
    }

    public final void e(String companyName) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        m3.L item = this.f;
        V2.c$b item2 = new V2.c$b(this, companyName);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void f(String companyName, String domain, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) block, "block");
        K.a item = this.c;
        item.f(companyName, domain, block);
    }

    public final void g(com.adguard.android.storage.DatePeriod period, String companyName) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        m3.L item = this.f;
        V2.c$c item2 = new V2.c$c(this, period, companyName);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void h(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, String companyName) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) companyName, "companyName");
        m3.L item = this.f;
        V2.c$d item2 = new V2.c$d(this, sortedBy, companyName);
        ((m3.P) item).d((t7.a) item2);
    }
}
