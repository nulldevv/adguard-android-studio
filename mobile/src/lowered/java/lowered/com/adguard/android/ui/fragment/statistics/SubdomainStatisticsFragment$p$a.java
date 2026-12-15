package lowered.com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) */
public final class SubdomainStatisticsFragment$p$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.SubdomainStatisticsViewModel$f.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    o5 = ((api.V2.SubdomainStatisticsViewModel$f) o2).j();
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l) o3).$init(o4, o5);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    o8 = ((api.V2.SubdomainStatisticsViewModel$f) o2).g();
                    o9 = ((api.V2.SubdomainStatisticsViewModel$f) o2).f();
                    o10 = ((api.V2.SubdomainStatisticsViewModel$f) o2).h();
                    o11 = ((api.V2.SubdomainStatisticsViewModel$f) o2).j();
                    o6 = o3;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h) o6).$init(o7, o8, o9, o10, o11);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j.$allocate();
                    o13 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    o14 = ((api.V2.SubdomainStatisticsViewModel$f) o2).d();
                    o15 = ((api.V2.SubdomainStatisticsViewModel$f) o2).e();
                    o16 = ((api.V2.SubdomainStatisticsViewModel$f) o2).g();
                    o4 = api.C5.Holder.$allocate();
                    o5 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o4).$init(o5);
                    o6 = api.C5.OptionalHolder.$allocate();
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    ((api.C5.OptionalHolder) o6).$init(o7, i8, o7);
                    o12 = o3;
                    o17 = o4;
                    o18 = o6;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o12).$init(o13, o14, o15, o16, o17, o18);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    o19 = ((api.V2.SubdomainStatisticsViewModel$f) o2).b();
                    o20 = ((api.V2.SubdomainStatisticsViewModel$f) o2).c();
                    o21 = ((api.V2.SubdomainStatisticsViewModel$f) o2).g();
                    o6 = api.C5.Holder.$allocate();
                    ((api.C5.Holder) o6).$init(o5);
                    o5 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o5).$init(o7, i8, o7);
                    o17 = o3;
                    o18 = o4;
                    o22 = o6;
                    o23 = o5;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g) o17).$init(o18, o19, o20, o21, o22, o23);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$i.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    o5 = ((api.V2.SubdomainStatisticsViewModel$f) o2).h();
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$i) o3).$init(o4, o5);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$c.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$c) o3).$init(o4);
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.V2.SubdomainStatisticsViewModel$f) o2).a();
                    o3 = api.x3.CollectionExtensions.b(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 8; continue; }
                case 3:
                    o14 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    o15 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o15).$init(i4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.W2.AppStatisticsData.class);
                    o12 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$a.$allocate();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o6 = ((api.h.AppsProvider$d) o5).b();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o7 = ((api.h.AppsProvider$d) o5).a();
                    l8 = ((api.W2.AppStatisticsData) o4).a();
                    l10 = ((api.W2.AppStatisticsData) o4).d();
                    l16 = ((api.W2.AppStatisticsData) o4).c();
                    o4 = o12;
                    o5 = o14;
                    o18 = o3;
                    o3 = o12;
                    l12 = l16;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$a) o4).$init(o5, o6, o7, l8, l10, l12);
                    ((api.java.util.Collection) o15).add(o3);
                    o3 = o18;
                    block = 4; continue;
                case 6:
                    ((api.java.util.List) o1).addAll(o15);
                    i2 = ((api.V2.SubdomainStatisticsViewModel$f) o2).i();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$k) o2).$init(o14);
                    ((api.java.util.List) o1).add(o2);
                    block = 9; continue;
                case 8:
                    o2 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$b.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$b) o2).$init(o3);
                    ((api.java.util.List) o1).add(o2);
                case 9:
                    return;
            }
        }
    }
}
