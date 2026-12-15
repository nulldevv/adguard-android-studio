package lowered.e1;

/** PeriodicStatisticsMergeManager.kt (e1.c) */
public final class PeriodicStatisticsMergeManager {

    /** <init>(Landroid/content/Context;LD1/a;Le1/a;)V */
    public static void initialize(Object self, Object context, Object configurations, Object jobFactory) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.Intrinsics.g(jobFactory, o0);
        configurations = ((api.D1.Configurations) configurations).b();
        ((api.L3.PeriodicJobManager) self).$init(context, configurations, jobFactory);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e1.PeriodicStatisticsMergeJobId.getEntries();
        i1 = 0;
        o1 = null;
        o1 = new api.e1.PeriodicStatisticsMergeJobId[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o1);
        o0 = bridge.Runtime.cast(o0, api.e1.PeriodicStatisticsMergeJobId[].class);
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.L3.JobId[].class);
        ((api.L3.PeriodicJobManager) self).b(o0);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.e1.PeriodicStatisticsMergeJobId.MergeStatistics;
        o0 = new api.e1.PeriodicStatisticsMergeJobId[] {(api.e1.PeriodicStatisticsMergeJobId) o0};
        o0 = bridge.Runtime.cast(o0, api.L3.JobId[].class);
        ((api.L3.PeriodicJobManager) self).g(o0);
        return;
    }
}
