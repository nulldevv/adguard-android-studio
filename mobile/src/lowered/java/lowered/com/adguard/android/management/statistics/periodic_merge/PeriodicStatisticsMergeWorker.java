package lowered.com.adguard.android.management.statistics.periodic_merge;

/** com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker */
public final class PeriodicStatisticsMergeWorker {
    /** Le7/g; */
    public Object k;

    /** <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "workerParams";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker) self).$init(arg1, arg2);
        arg1 = api.v3.d.a;
        arg1 = api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker$a.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker$a) arg1).$init(arg2);
        arg1 = api.e7.h.b(arg1);
        ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).k = arg1;
        return;
    }

    /** d()LL3/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).g();
        return o0;
    }

    /** e(Ljava/util/Set;)LL3/a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).h(arg1);
        return arg1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.W3.f.a;
        o1 = ((api.androidx.work.ListenableWorker) self).getApplicationContext();
        o2 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o1 = api.G2.c.a(o1);
        ((api.W3.f) o0).g(o1);
        return;
    }

    /** g()Le1/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.e1.a.class);
        return o0;
    }

    /** h(Ljava/util/Set;)Le1/b; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tags";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.e1.b.getEntries();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.e1.b.class);
                    o3 = ((api.e1.b) o3).getTag();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i0 = i0 ^ 1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = o1;
                case 6:
                    if (arg1 == null) { block = 13; continue; }
                case 7:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = ((api.java.util.Map) o2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.e1.b.class);
                    if (o0 == null) { block = 8; continue; }
                case 10:
                    o1 = o0;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = api.e1.b.Unknown;
                case 14:
                    return o1;
            }
        }
    }
}
