package lowered.Y0;

/** PeriodicStatisticsMergeManager.kt (Y0.c) */
public final class PeriodicStatisticsMergeManager {

    /** <init>(Landroid/content/Context;Ls1/a;LY0/a;)V */
    public static void initialize(Object self, Object context, Object configurations, Object jobFactory) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(configurations, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.Intrinsics.f(jobFactory, o0);
        configurations = ((api.s1.Configurations) configurations).b();
        ((api.O2.PeriodicJobManager) self).$init(context, configurations, jobFactory);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Y0.PeriodicStatisticsMergeJobId.getEntries();
        i1 = 0;
        o1 = null;
        o1 = new api.Y0.PeriodicStatisticsMergeJobId[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o1);
        o0 = bridge.Runtime.cast(o0, api.Y0.PeriodicStatisticsMergeJobId[].class);
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.O2.JobId[].class);
        ((api.O2.PeriodicJobManager) self).b(o0);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Y0.PeriodicStatisticsMergeJobId.MergeStatistics;
        o0 = new api.Y0.PeriodicStatisticsMergeJobId[] {(api.Y0.PeriodicStatisticsMergeJobId) o0};
        o0 = bridge.Runtime.cast(o0, api.O2.JobId[].class);
        ((api.O2.PeriodicJobManager) self).g(o0);
        return;
    }
}
