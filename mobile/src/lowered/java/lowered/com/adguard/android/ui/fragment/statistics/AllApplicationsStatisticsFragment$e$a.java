package lowered.com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a) */
public final class AllApplicationsStatisticsFragment$e$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0;
        long l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.V2.AllApplicationsStatisticsViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.V2.AllApplicationsStatisticsViewModel$b) o0).c();
                    o11 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a) self).i;
                    o12 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o12).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.V2.AllApplicationsStatisticsViewModel$a.class);
                    o13 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a.$allocate();
                    o3 = ((api.V2.AllApplicationsStatisticsViewModel$a) o1).c();
                    o4 = ((api.V2.AllApplicationsStatisticsViewModel$a) o1).d();
                    l5 = ((api.V2.AllApplicationsStatisticsViewModel$a) o1).a();
                    l7 = ((api.V2.AllApplicationsStatisticsViewModel$a) o1).b();
                    l9 = ((api.V2.AllApplicationsStatisticsViewModel$a) o1).e();
                    o1 = o13;
                    o2 = o11;
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a) o1).$init(o2, o3, o4, l5, l7, l9);
                    ((api.java.util.Collection) o12).add(o13);
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) arg1).addAll(o12);
                    return;
            }
        }
    }
}
