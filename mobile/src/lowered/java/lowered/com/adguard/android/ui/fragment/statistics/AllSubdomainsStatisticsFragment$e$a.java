package lowered.com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a) */
public final class AllSubdomainsStatisticsFragment$e$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o13 = null, o14 = null, o15 = null, o18 = null;
        int i4 = 0;
        long l9 = 0L, l11 = 0L, l13 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.AllSubdomainsStatisticsViewModel$a.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.V2.AllSubdomainsStatisticsViewModel$a) o2).b();
                    o15 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a) o0).i;
                    o13 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o13).$init(i4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.c1.DomainRequestsStatisticsData.class);
                    o14 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b.$allocate();
                    o6 = ((api.V2.AllSubdomainsStatisticsViewModel$a) o2).a();
                    o7 = ((api.V2.AllSubdomainsStatisticsViewModel$a) o2).a();
                    o8 = ((api.c1.DomainRequestsStatisticsData) o4).c();
                    l9 = ((api.c1.DomainRequestsStatisticsData) o4).a();
                    l11 = ((api.c1.DomainRequestsStatisticsData) o4).b();
                    l16 = ((api.c1.DomainRequestsStatisticsData) o4).d();
                    o4 = o14;
                    o5 = o15;
                    o18 = o2;
                    o0 = o13;
                    o2 = o14;
                    l13 = l16;
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b) o4).$init(o5, o6, o7, o8, l9, l11, l13);
                    ((api.java.util.Collection) o0).add(o2);
                    o13 = o0;
                    o2 = o18;
                    o0 = self;
                    block = 3; continue;
                case 5:
                    o0 = o13;
                    ((api.java.util.List) o1).addAll(o0);
                    return;
            }
        }
    }
}
