package lowered.com.adguard.android.management.statistics.periodic_merge;

/** PeriodicStatisticsMergeWorker.kt (com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) */
public final class PeriodicStatisticsMergeWorker {
    /** Lm6/g; */
    public Object factory;

    /** <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V */
    public static void initialize(Object self, Object context, Object workerParams) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "workerParams";
        api.kotlin.jvm.internal.Intrinsics.f(workerParams, o0);
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).$init(context, workerParams);
        context = api.y2.d.a;
        context = api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker$a.$allocate();
        iA2 = 0;
        workerParams = null;
        ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker$a) context).$init(workerParams);
        context = api.m6.h.a(context);
        ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).factory = context;
        return;
    }

    /** d()LO2/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).getFactory();
        return o0;
    }

    /** e(Ljava/util/Set;)LO2/a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).h(arg1);
        return arg1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.Z2.Respawner.a;
        o1 = ((api.androidx.work.ListenableWorker) self).getApplicationContext();
        o2 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = api.V1.ContextExtensions.a(o1);
        ((api.Z2.Respawner) o0).g(o1);
        return;
    }

    /** g()LY0/a; */
    public static Object getFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).factory;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Y0.PeriodicStatisticsMergeJobFactory.class);
        return o0;
    }

    /** h(Ljava/util/Set;)LY0/b; */
    public static Object h(Object self, Object tags) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tags";
                    api.kotlin.jvm.internal.Intrinsics.f(tags, o0);
                    o0 = api.Y0.PeriodicStatisticsMergeJobId.getEntries();
                    i1 = 10;
                    i1 = api.n6.q.x(o0, i1);
                    i1 = api.n6.L.d(i1);
                    i2 = 16;
                    i1 = api.H6.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.Y0.PeriodicStatisticsMergeJobId.class);
                    o3 = ((api.Y0.PeriodicStatisticsMergeJobId) o3).getTag();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    i0 = ((api.java.util.Collection) tags).isEmpty();
                    i0 = i0 ^ 1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    tags = o1;
                case 6:
                    if (tags == null) { block = 13; continue; }
                case 7:
                    tags = ((api.java.lang.Iterable) tags).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) tags).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) tags).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = ((api.java.util.Map) o2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.Y0.PeriodicStatisticsMergeJobId.class);
                    if (o0 == null) { block = 8; continue; }
                case 10:
                    o1 = o0;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = api.Y0.PeriodicStatisticsMergeJobId.Unknown;
                case 14:
                    return o1;
            }
        }
    }
}
