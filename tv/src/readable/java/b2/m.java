package b2;

import E.l;
import W0.d;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.p;
import n.a;
import p2.K;
import p2.M;

/** TvDialogClearStatisticsViewModel.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\r\u0010\u0016\u00a8\u0006\u0018"},
    d2 = {"Lb2/m;", "Landroidx/lifecycle/ViewModel;", "Ln/a;", "batteryManager", "LW0/d;", "statisticsManager", "LE/l;", "filteringLogManager", "Lp2/M;", "threading", "<init>", "(Ln/a;LW0/d;LE/l;Lp2/M;)V", "Lm6/E;", "d", "()V", "a", "Ln/a;", "b", "LW0/d;", "c", "LE/l;", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class m extends ViewModel {
    public final a a;
    public final d b;
    public final l c;
    public final K d;

    public m(a batteryManager, d statisticsManager, l filteringLogManager, M threading) {
        p.f(batteryManager, "batteryManager");
        p.f(statisticsManager, "statisticsManager");
        p.f(filteringLogManager, "filteringLogManager");
        p.f(threading, "threading");
        this.a = batteryManager;
        this.b = statisticsManager;
        this.c = filteringLogManager;
        this.d = threading.b("tv-clear-statistics-dialog-view-model");
    }

    public static final a a(m value) {
        return value.a;
    }

    public static final l b(m value) {
        return value.c;
    }

    public static final d c(m value) {
        return value.b;
    }

    public final void d() {
        this.d.a(new m$a(this));
    }
}
