package p566e1;

import androidx.work.Constraints;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ComponentTracker;
import com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import p114L3.PeriodicJobFactory;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e1.a, reason: use source file name */
/* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000b\tB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Le1/a;", "LL3/b;", "Le1/b;", "Lc1/n;", "statisticsManager", "<init>", "(Lc1/n;)V", "id", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "b", "(Le1/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "a", "Lc1/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeriodicStatisticsMergeJobFactory implements PeriodicJobFactory<PeriodicStatisticsMergeJobId> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: e1.a$b */
    /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Le1/a$b;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lc1/n;", "statisticsManager", "<init>", "(Lc1/n;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends PeriodicJob {

        /* JADX INFO: renamed from: e1.a$b$a */
        /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroidx/work/Constraints$Builder;", "a", "(Landroidx/work/Constraints$Builder;)Landroidx/work/Constraints$Builder;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<Constraints.Builder, Constraints.Builder> {

            /* JADX INFO: renamed from: e */
            public static final a f31120e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Constraints.Builder invoke(Constraints.Builder builder) {
                Intrinsics3.m34267g(builder, "$this$null");
                return builder.setRequiresBatteryNotLow(true);
            }
        }

        /* JADX INFO: renamed from: e1.a$b$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsManager f31121e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(StatisticsManager statisticsManager) {
                super(1);
                this.f31121e = statisticsManager;
            }

            /* JADX INFO: renamed from: a */
            public final void m27574a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f31121e.m16134O();
                onComplete.invoke(Boolean.TRUE);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m27574a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StatisticsManager statisticsManager) {
            super(PeriodicStatisticsMergeJobId.MergeStatistics, PeriodicStatisticsMergeWorker.class, CoreConstants.MILLIS_IN_ONE_DAY, ComponentTracker.DEFAULT_TIMEOUT, a.f31120e, null, null, new Function1(statisticsManager), null, null, 864, null);
            Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        }
    }

    /* JADX INFO: renamed from: e1.a$c */
    /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31122a;

        static {
            int[] iArr = new int[PeriodicStatisticsMergeJobId.values().length];
            try {
                iArr[PeriodicStatisticsMergeJobId.MergeStatistics.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PeriodicStatisticsMergeJobId.Unknown.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31122a = iArr;
        }
    }

    public PeriodicStatisticsMergeJobFactory(StatisticsManager statisticsManager) {
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        this.statisticsManager = statisticsManager;
    }

    @Override // p114L3.PeriodicJobFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PeriodicJob mo6691a(PeriodicStatisticsMergeJobId id) {
        Intrinsics3.m34267g(id, "id");
        int i10 = c.f31122a[id.ordinal()];
        if (i10 == 1) {
            return new b(this.statisticsManager);
        }
        if (i10 == 2) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
