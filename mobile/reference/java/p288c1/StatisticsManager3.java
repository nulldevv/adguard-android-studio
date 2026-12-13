package p288c1;

import p323e7.Tuples2;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c1.p, reason: use source file name */
/* JADX INFO: compiled from: StatisticsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class StatisticsManager3 extends Lambda implements InterfaceC10177a<Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ StatisticsManager f14703e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f14704i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f14705j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f14706k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f14707l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f14708m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f14709n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f14710o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager3(StatisticsManager statisticsManager, long j10, String str, long j11, long j12, long j13, long j14, long j15) {
        super(0);
        this.f14703e = statisticsManager;
        this.f14704i = j10;
        this.f14705j = str;
        this.f14706k = j11;
        this.f14707l = j12;
        this.f14708m = j13;
        this.f14709n = j14;
        this.f14710o = j15;
    }

    @Override // p488t7.InterfaceC10177a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        StatisticsData statisticsData = (StatisticsData) this.f14703e.tempStatistics.get(Long.valueOf(this.f14704i));
        if (statisticsData == null) {
            return;
        }
        Tuples2 tuples2M16148d0 = this.f14703e.m16148d0(statisticsData, this.f14705j, this.f14706k, this.f14707l, this.f14708m, this.f14709n, this.f14710o);
        long jLongValue = ((Number) tuples2M16148d0.m27674a()).longValue();
        this.f14703e.reduceAssistant.m27797g(statisticsData.m16069a(), ((Number) tuples2M16148d0.m27675b()).longValue(), jLongValue, this.f14707l, this.f14708m, this.f14709n, this.f14710o, ((Number) tuples2M16148d0.m27676c()).longValue());
        this.f14703e.m16123C();
    }
}
