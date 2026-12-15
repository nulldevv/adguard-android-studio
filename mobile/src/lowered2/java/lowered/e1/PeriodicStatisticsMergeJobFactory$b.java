package lowered.e1;

/** PeriodicStatisticsMergeJobFactory.kt (e1.a$b) */
public final class PeriodicStatisticsMergeJobFactory$b {

    /** <init>(Lc1/n;)V */
    public static void initialize(Object self, Object statisticsManager) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l5 = 0L, l7 = 0L;
        o0 = statisticsManager;
        o1 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
        o3 = api.e1.PeriodicStatisticsMergeJobId.MergeStatistics;
        o9 = api.e1.PeriodicStatisticsMergeJobFactory$b$a.e;
        o12 = api.e1.PeriodicStatisticsMergeJobFactory$b$b.$allocate();
        ((api.e1.PeriodicStatisticsMergeJobFactory$b$b) o12).$init(o0);
        i15 = 864;
        i16 = 0;
        o16 = null;
        o4 = api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker.class;
        l5 = 86400000L;
        l7 = 1800000L;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o2 = self;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob) o2).$init(o3, o4, l5, l7, o9, o10, o11, o12, o13, o14, i15, o16);
        return;
    }
}
