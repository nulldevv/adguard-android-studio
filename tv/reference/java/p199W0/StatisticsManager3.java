package p199W0;

import p016B6.InterfaceC0107a;
import p376m6.Tuples2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W0.f, reason: use source file name */
/* JADX INFO: compiled from: StatisticsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class StatisticsManager3 extends Lambda implements InterfaceC0107a<Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ StatisticsManager f6075e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f6076i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f6077j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f6078k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f6079l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f6080m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f6081n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f6082o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager3(StatisticsManager statisticsManager, long j9, String str, long j10, long j11, long j12, long j13, long j14) {
        super(0);
        this.f6075e = statisticsManager;
        this.f6076i = j9;
        this.f6077j = str;
        this.f6078k = j10;
        this.f6079l = j11;
        this.f6080m = j12;
        this.f6081n = j13;
        this.f6082o = j14;
    }

    @Override // p016B6.InterfaceC0107a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        StatisticsData statisticsData = (StatisticsData) this.f6075e.tempStatistics.get(Long.valueOf(this.f6076i));
        if (statisticsData == null) {
            return;
        }
        Tuples2 tuples2M7285M = this.f6075e.m7285M(statisticsData, this.f6077j, this.f6078k, this.f6079l, this.f6080m, this.f6081n, this.f6082o);
        long jLongValue = ((Number) tuples2M7285M.m21618a()).longValue();
        this.f6075e.reduceAssistant.m8323g(statisticsData.m7231a(), ((Number) tuples2M7285M.m21619b()).longValue(), jLongValue, this.f6079l, this.f6080m, this.f6081n, this.f6082o, ((Number) tuples2M7285M.m21620c()).longValue());
        this.f6075e.m7291u();
    }
}
