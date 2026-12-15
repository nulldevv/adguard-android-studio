package lowered.com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) */
public final class DomainStatisticsFragment$t$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.DomainStatisticsViewModel$f.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    o5 = ((api.V2.DomainStatisticsViewModel$f) o2).h();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p) o3).$init(o4, o5);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$h.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    o5 = ((api.V2.DomainStatisticsViewModel$f) o2).g();
                    o6 = ((api.V2.DomainStatisticsViewModel$f) o2).f();
                    o7 = ((api.V2.DomainStatisticsViewModel$f) o2).h();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$h) o3).$init(o4, o5, o6, o7);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$j.$allocate();
                    o9 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    o10 = ((api.V2.DomainStatisticsViewModel$f) o2).d();
                    o11 = ((api.V2.DomainStatisticsViewModel$f) o2).e();
                    o12 = ((api.V2.DomainStatisticsViewModel$f) o2).g();
                    o13 = api.C5.Holder.$allocate();
                    o4 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o13).$init(o4);
                    o14 = api.C5.OptionalHolder.$allocate();
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    ((api.C5.OptionalHolder) o14).$init(o5, i6, o5);
                    o8 = o3;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$j) o8).$init(o9, o10, o11, o12, o13, o14);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    o17 = ((api.V2.DomainStatisticsViewModel$f) o2).b();
                    o18 = ((api.V2.DomainStatisticsViewModel$f) o2).c();
                    o19 = ((api.V2.DomainStatisticsViewModel$f) o2).g();
                    o8 = api.C5.Holder.$allocate();
                    ((api.C5.Holder) o8).$init(o4);
                    o4 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o4).$init(o5, i6, o5);
                    o15 = o3;
                    o16 = o7;
                    o20 = o8;
                    o21 = o4;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g) o15).$init(o16, o17, o18, o19, o20, o21);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$i.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    o5 = ((api.V2.DomainStatisticsViewModel$f) o2).h();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$i) o3).$init(o4, o5);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$o.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$o) o3).$init(o4);
                    ((api.java.util.List) o1).add(o3);
                    o3 = ((api.V2.DomainStatisticsViewModel$f) o2).k();
                    o3 = api.x3.CollectionExtensions.b(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i4 = 10;
                    if (o3 == null) { block = 9; continue; }
                case 3:
                    o14 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o0).i;
                    o15 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o15).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.c1.DomainRequestsStatisticsData.class);
                    o12 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m.$allocate();
                    o7 = ((api.V2.DomainStatisticsViewModel$f) o2).f();
                    o8 = ((api.V2.DomainStatisticsViewModel$f) o2).h();
                    o9 = ((api.c1.DomainRequestsStatisticsData) o5).c();
                    l10 = ((api.c1.DomainRequestsStatisticsData) o5).a();
                    l16 = ((api.c1.DomainRequestsStatisticsData) o5).b();
                    l18 = ((api.c1.DomainRequestsStatisticsData) o5).d();
                    o5 = o12;
                    o6 = o14;
                    o4 = o12;
                    l12 = l16;
                    o16 = o3;
                    o3 = o14;
                    o0 = o15;
                    l14 = l18;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m) o5).$init(o6, o7, o8, o9, l10, l12, l14);
                    ((api.java.util.Collection) o0).add(o4);
                    i4 = 10;
                    o15 = o0;
                    o14 = o3;
                    o3 = o16;
                    o0 = self;
                    block = 4; continue;
                case 6:
                    o3 = o14;
                    o0 = o15;
                    ((api.java.util.List) o1).addAll(o0);
                    i0 = ((api.V2.DomainStatisticsViewModel$f) o2).j();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l.$allocate();
                    o4 = ((api.V2.DomainStatisticsViewModel$f) o2).f();
                    o5 = ((api.V2.DomainStatisticsViewModel$f) o2).h();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l) o0).$init(o3, o4, o5);
                    ((api.java.util.List) o1).add(o0);
                case 8:
                    o3 = self;
                    block = 10; continue;
                case 9:
                    o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$n.$allocate();
                    o3 = self;
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o3).i;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$n) o0).$init(o4);
                    ((api.java.util.List) o1).add(o0);
                case 10:
                    o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$c.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o3).i;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$c) o0).$init(o4);
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.V2.DomainStatisticsViewModel$f) o2).a();
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 16; continue; }
                case 11:
                    o14 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o3).i;
                    o15 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o15).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.W2.AppStatisticsData.class);
                    o12 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$a.$allocate();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o6 = ((api.h.AppsProvider$d) o5).b();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o7 = ((api.h.AppsProvider$d) o5).a();
                    l8 = ((api.W2.AppStatisticsData) o4).a();
                    l10 = ((api.W2.AppStatisticsData) o4).d();
                    l16 = ((api.W2.AppStatisticsData) o4).c();
                    o4 = o12;
                    o5 = o14;
                    o18 = o0;
                    o0 = o12;
                    l12 = l16;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$a) o4).$init(o5, o6, o7, l8, l10, l12);
                    ((api.java.util.Collection) o15).add(o0);
                    o0 = o18;
                    block = 12; continue;
                case 14:
                    ((api.java.util.List) o1).addAll(o15);
                    i0 = ((api.V2.DomainStatisticsViewModel$f) o2).i();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$k) o0).$init(o14);
                    ((api.java.util.List) o1).add(o0);
                    block = 17; continue;
                case 16:
                    o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$b.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a) o3).i;
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$b) o0).$init(o2);
                    ((api.java.util.List) o1).add(o0);
                case 17:
                    return;
            }
        }
    }
}
