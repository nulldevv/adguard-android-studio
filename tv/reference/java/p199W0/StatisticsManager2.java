package p199W0;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W0.e, reason: use source file name */
/* JADX INFO: compiled from: StatisticsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class StatisticsManager2 extends Lambda implements InterfaceC0107a<Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ StatisticsManager f6071e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f6072i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f6073j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f6074k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager2(StatisticsManager statisticsManager, long j9, long j10, long j11) {
        super(0);
        this.f6071e = statisticsManager;
        this.f6072i = j9;
        this.f6073j = j10;
        this.f6074k = j11;
    }

    @Override // p016B6.InterfaceC0107a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        StatisticsData statisticsData = (StatisticsData) this.f6071e.tempStatistics.get(Long.valueOf(this.f6072i));
        if (statisticsData == null) {
            return;
        }
        statisticsData.m7249s(statisticsData.getBytesSent() + this.f6073j);
        statisticsData.m7247q(statisticsData.getBytesReceived() + this.f6074k);
        this.f6071e.reduceAssistant.m8323g(statisticsData.m7231a(), (158 & 2) != 0 ? 0L : 0L, (158 & 4) != 0 ? 0L : 0L, (158 & 8) != 0 ? 0L : 0L, (158 & 16) != 0 ? 0L : 0L, (158 & 32) != 0 ? 0L : this.f6073j, (158 & 64) != 0 ? 0L : this.f6074k, (158 & 128) == 0 ? 0L : 0L);
        this.f6071e.m7291u();
    }
}
