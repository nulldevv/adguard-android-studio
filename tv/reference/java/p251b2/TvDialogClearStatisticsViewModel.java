package p251b2;

import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p036E.FilteringLogManager;
import p199W0.StatisticsManager;
import p376m6.Unit;
import p379n.BatteryManager;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.m, reason: use source file name */
/* JADX INFO: compiled from: TvDialogClearStatisticsViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"Lb2/m;", "Landroidx/lifecycle/ViewModel;", "Ln/a;", "batteryManager", "LW0/d;", "statisticsManager", "LE/l;", "filteringLogManager", "Lp2/M;", "threading", "<init>", "(Ln/a;LW0/d;LE/l;Lp2/M;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "a", "Ln/a;", "b", "LW0/d;", "c", "LE/l;", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogClearStatisticsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BatteryManager batteryManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.m$a */
    /* JADX INFO: compiled from: TvDialogClearStatisticsViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogClearStatisticsViewModel.this.batteryManager.m21736h();
            TvDialogClearStatisticsViewModel.this.statisticsManager.m7290t();
            TvDialogClearStatisticsViewModel.this.filteringLogManager.m1049d2();
        }
    }

    public TvDialogClearStatisticsViewModel(BatteryManager batteryManager, StatisticsManager statisticsManager, FilteringLogManager filteringLogManager, Threading threading) {
        Intrinsics.m19859f(batteryManager, "batteryManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(threading, "threading");
        this.batteryManager = batteryManager;
        this.statisticsManager = statisticsManager;
        this.filteringLogManager = filteringLogManager;
        this.singleThread = threading.mo22973b("tv-clear-statistics-dialog-view-model");
    }

    /* JADX INFO: renamed from: d */
    public final void m9833d() {
        this.singleThread.mo22949a(new a());
    }
}
