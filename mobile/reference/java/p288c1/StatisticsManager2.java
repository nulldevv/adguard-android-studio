package p288c1;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c1.o, reason: use source file name */
/* JADX INFO: compiled from: StatisticsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class StatisticsManager2 extends Lambda implements InterfaceC10177a<Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ StatisticsManager f14699e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f14700i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f14701j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f14702k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager2(StatisticsManager statisticsManager, long j10, long j11, long j12) {
        super(0);
        this.f14699e = statisticsManager;
        this.f14700i = j10;
        this.f14701j = j11;
        this.f14702k = j12;
    }

    @Override // p488t7.InterfaceC10177a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        StatisticsData statisticsData = (StatisticsData) this.f14699e.tempStatistics.get(Long.valueOf(this.f14700i));
        if (statisticsData == null) {
            return;
        }
        statisticsData.m16087s(statisticsData.getBytesSent() + this.f14701j);
        statisticsData.m16085q(statisticsData.getBytesReceived() + this.f14702k);
        this.f14699e.reduceAssistant.m27797g(statisticsData.m16069a(), (158 & 2) != 0 ? 0L : 0L, (158 & 4) != 0 ? 0L : 0L, (158 & 8) != 0 ? 0L : 0L, (158 & 16) != 0 ? 0L : 0L, (158 & 32) != 0 ? 0L : this.f14701j, (158 & 64) != 0 ? 0L : this.f14702k, (158 & 128) == 0 ? 0L : 0L);
        this.f14699e.m16123C();
    }
}
