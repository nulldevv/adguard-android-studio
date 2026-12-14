package V2;

/** AllCompaniesStatisticsViewModel.kt */
public final class b extends androidx.lifecycle.ViewModel {
    public final j1.c a;
    public final c1.n b;
    public final K.a c;
    public final g5.l d;
    public final C5.b e;
    public final m3.L f;
    public final W2.c g;

    public b(D1.h links, j1.c uiSettingsManager, c1.n statisticsManager, K.a iconsProvider, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) links, "links");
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
        m3.L item3 = threading.b("all-companies-statistics");
        this.f = item3;
        String text = links.I();
        java.util.Map map = statisticsManager.G();
        W2.c item4 = new W2.c(text, map);
        this.g = item4;
    }

    public static final W2.c a(V2.b item) {
        return item.g;
    }

    public static final C5.b b(V2.b item) {
        return item.e;
    }

    public static final c1.n c(V2.b item) {
        return item.b;
    }

    public static final j1.c d(V2.b item) {
        return item.a;
    }

    public final g5.l e() {
        return this.d;
    }

    public final void f(V2.b$a companyStatistic, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) companyStatistic, "companyStatistic");
        kotlin.jvm.internal.p.g((Object) block, "block");
        K.a item = this.c;
        String text = companyStatistic.e();
        W2.c item2 = this.g;
        String text2 = companyStatistic.d();
        String text3 = item2.d(text2);
        item.f(text, text3, block);
    }

    public final void g(String text) {
        m3.L item = this.f;
        V2.b$c item2 = new V2.b$c(this, text);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void h(com.adguard.android.storage.DatePeriod datePeriod, String text) {
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        m3.L item = this.f;
        V2.b$d item2 = new V2.b$d(this, datePeriod, text);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void i(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, String text) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        m3.L item = this.f;
        V2.b$e item2 = new V2.b$e(this, sortedBy, text);
        ((m3.P) item).d((t7.a) item2);
    }
}
