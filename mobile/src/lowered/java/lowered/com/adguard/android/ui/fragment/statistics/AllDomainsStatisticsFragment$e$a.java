package lowered.com.adguard.android.ui.fragment.statistics;

/** AllDomainsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a) */
public final class AllDomainsStatisticsFragment$e$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o12 = null, o14 = null, o15 = null;
        int i4 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.AllDomainsStatisticsViewModel$a.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.V2.AllDomainsStatisticsViewModel$a) o2).b();
                    o14 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a) o0).i;
                    o15 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o15).$init(i4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.c1.DomainRequestsStatisticsData.class);
                    o12 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b.$allocate();
                    o6 = ((api.V2.AllDomainsStatisticsViewModel$a) o2).a();
                    o7 = ((api.c1.DomainRequestsStatisticsData) o4).c();
                    l8 = ((api.c1.DomainRequestsStatisticsData) o4).a();
                    l10 = ((api.c1.DomainRequestsStatisticsData) o4).b();
                    l16 = ((api.c1.DomainRequestsStatisticsData) o4).d();
                    o4 = o12;
                    o5 = o14;
                    o0 = o12;
                    l12 = l16;
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b) o4).$init(o5, o6, o7, l8, l10, l12);
                    ((api.java.util.Collection) o15).add(o0);
                    o0 = self;
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) o1).addAll(o15);
                    return;
            }
        }
    }
}
