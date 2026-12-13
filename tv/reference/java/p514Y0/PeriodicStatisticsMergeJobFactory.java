package p514Y0;

import androidx.work.Constraints;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ComponentTracker;
import com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import p129O2.PeriodicJobFactory;
import p199W0.StatisticsManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Y0.a, reason: use source file name */
/* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000b\tB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LY0/a;", "LO2/b;", "LY0/b;", "LW0/d;", "statisticsManager", "<init>", "(LW0/d;)V", "id", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "b", "(LY0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "a", "LW0/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PeriodicStatisticsMergeJobFactory implements PeriodicJobFactory<PeriodicStatisticsMergeJobId> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: Y0.a$b */
    /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LY0/a$b;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "LW0/d;", "statisticsManager", "<init>", "(LW0/d;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends PeriodicJob {

        /* JADX INFO: renamed from: Y0.a$b$a */
        /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroidx/work/Constraints$Builder;", "a", "(Landroidx/work/Constraints$Builder;)Landroidx/work/Constraints$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<Constraints.Builder, Constraints.Builder> {

            /* JADX INFO: renamed from: e */
            public static final a f6511e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Constraints.Builder invoke(Constraints.Builder builder) {
                Intrinsics.m19859f(builder, "$this$null");
                return builder.setRequiresBatteryNotLow(true);
            }
        }

        /* JADX INFO: renamed from: Y0.a$b$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsManager f6512e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(StatisticsManager statisticsManager) {
                super(1);
                this.f6512e = statisticsManager;
            }

            /* JADX INFO: renamed from: a */
            public final void m8100a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f6512e.m7277D();
                onComplete.invoke(Boolean.TRUE);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m8100a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StatisticsManager statisticsManager) {
            super(PeriodicStatisticsMergeJobId.MergeStatistics, PeriodicStatisticsMergeWorker.class, CoreConstants.MILLIS_IN_ONE_DAY, ComponentTracker.DEFAULT_TIMEOUT, a.f6511e, null, null, new Function1(statisticsManager), null, null, 864, null);
            Intrinsics.m19859f(statisticsManager, "statisticsManager");
        }
    }

    /* JADX INFO: renamed from: Y0.a$c */
    /* JADX INFO: compiled from: PeriodicStatisticsMergeJobFactory.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6513a;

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
            f6513a = iArr;
        }
    }

    public PeriodicStatisticsMergeJobFactory(StatisticsManager statisticsManager) {
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        this.statisticsManager = statisticsManager;
    }

    @Override // p129O2.PeriodicJobFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PeriodicJob mo715a(PeriodicStatisticsMergeJobId id) {
        Intrinsics.m19859f(id, "id");
        int i9 = c.f6513a[id.ordinal()];
        if (i9 == 1) {
            return new b(this.statisticsManager);
        }
        if (i9 == 2) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
