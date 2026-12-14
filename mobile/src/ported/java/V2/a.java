package V2;
import m3.P;
import m3.N;
import m3.L;
import h.d;
import g5.l;
import c1.n;
import W2.c;
import V2.a$e;
import V2.a$d;
import V2.a$c;
import D1.h;
import C5.b;

/** AllApplicationsStatisticsViewModel.kt */
public final class a extends androidx.lifecycle.ViewModel {
    public final j1.c a;
    public final n b;
    public final d c;
    public final l d;
    public final b e;
    public final L f;
    public final c g;

    public a(h links, j1.c uiSettingsManager, n statisticsManager, d appsProvider, N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) uiSettingsManager, "uiSettingsManager");
        kotlin.jvm.internal.p.g((Object) statisticsManager, "statisticsManager");
        kotlin.jvm.internal.p.g((Object) appsProvider, "appsProvider");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = uiSettingsManager;
        this.b = statisticsManager;
        this.c = appsProvider;
        l item = new l();
        this.d = item;
        b item2 = new b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
        L item3 = threading.b("all-applications-statistics");
        this.f = item3;
        String text = links.I();
        java.util.Map map = statisticsManager.G();
        c item4 = new c(text, map);
        this.g = item4;
    }

    public static final d a(V2.a item) {
        return item.c;
    }

    public static final c b(V2.a item) {
        return item.g;
    }

    public static final b c(V2.a item) {
        return item.e;
    }

    public static final n d(V2.a item) {
        return item.b;
    }

    public static final j1.c e(V2.a item) {
        return item.a;
    }

    public final l f() {
        return this.d;
    }

    public final void g() {
        L item = this.f;
        a$c item2 = new a$c(this);
        ((P) item).d((t7.a) item2);
    }

    public final void h(com.adguard.android.storage.DatePeriod datePeriod) {
        kotlin.jvm.internal.p.g((Object) datePeriod, "datePeriod");
        L item = this.f;
        a$d item2 = new a$d(this, datePeriod);
        ((P) item).d((t7.a) item2);
    }

    public final void i(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        L item = this.f;
        a$e item2 = new a$e(this, sortedBy);
        ((P) item).d((t7.a) item2);
    }
}
