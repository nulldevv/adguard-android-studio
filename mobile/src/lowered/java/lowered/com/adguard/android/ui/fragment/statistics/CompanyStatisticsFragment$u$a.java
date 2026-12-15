package lowered.com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) */
public final class CompanyStatisticsFragment$u$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment; */
    public Object i;
    public String j;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i13 = 0, i14 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.CompanyStatisticsViewModel$f.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.V2.CompanyStatisticsViewModel$f) o2).g();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = ((api.V2.CompanyStatisticsViewModel$f) o2).h();
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o5 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$h) o5).$init(o4);
                    ((api.java.util.List) o1).add(o5);
                case 6:
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$m.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$m) o4).$init(o5);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$l.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    o8 = ((api.V2.CompanyStatisticsViewModel$f) o2).e();
                    o9 = ((api.V2.CompanyStatisticsViewModel$f) o2).f();
                    o10 = ((api.V2.CompanyStatisticsViewModel$f) o2).i();
                    o11 = api.C5.Holder.$allocate();
                    o5 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o11).$init(o5);
                    o12 = api.C5.OptionalHolder.$allocate();
                    i13 = 0;
                    o13 = null;
                    i14 = 1;
                    ((api.C5.OptionalHolder) o12).$init(o13, i14, o13);
                    o6 = o4;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$l) o6).$init(o7, o8, o9, o10, o11, o12);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$k.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    o7 = ((api.t1.Company) o3).e();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$k) o4).$init(o6, o7);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    o7 = ((api.V2.CompanyStatisticsViewModel$f) o2).l();
                    o8 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).j;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) o4).$init(o6, o7, o8);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$f.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    o17 = ((api.V2.CompanyStatisticsViewModel$f) o2).c();
                    o18 = ((api.V2.CompanyStatisticsViewModel$f) o2).d();
                    o19 = ((api.V2.CompanyStatisticsViewModel$f) o2).i();
                    o7 = api.C5.Holder.$allocate();
                    ((api.C5.Holder) o7).$init(o5);
                    o5 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o5).$init(o13, i14, o13);
                    o15 = o4;
                    o16 = o6;
                    o20 = o7;
                    o21 = o5;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$f) o15).$init(o16, o17, o18, o19, o20, o21);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    o6 = ((api.V2.CompanyStatisticsViewModel$f) o2).j();
                    o7 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).j;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q) o4).$init(o5, o6, o7);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.V2.CompanyStatisticsViewModel$f) o2).k();
                    o4 = api.x3.CollectionExtensions.b(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    i5 = 10;
                    if (o4 == null) { block = 13; continue; }
                case 7:
                    o14 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).i;
                    o15 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o0).j;
                    o12 = api.java.util.ArrayList.$allocate();
                    i6 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o12).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 8:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.DomainRequestsStatisticsData.class);
                    o13 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i.$allocate();
                    o8 = ((api.t1.Company) o3).e();
                    o9 = ((api.c1.DomainRequestsStatisticsData) o6).c();
                    l10 = ((api.c1.DomainRequestsStatisticsData) o6).a();
                    l16 = ((api.c1.DomainRequestsStatisticsData) o6).b();
                    l18 = ((api.c1.DomainRequestsStatisticsData) o6).d();
                    o6 = o13;
                    o7 = o14;
                    o21 = o3;
                    o5 = o12;
                    o3 = o13;
                    l12 = l16;
                    o16 = o4;
                    o4 = o14;
                    o0 = o15;
                    l14 = l18;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i) o6).$init(o7, o8, o9, l10, l12, l14);
                    ((api.java.util.Collection) o5).add(o3);
                    o15 = o0;
                    o14 = o4;
                    o12 = o5;
                    o4 = o16;
                    o3 = o21;
                    i5 = 10;
                    o0 = self;
                    block = 8; continue;
                case 10:
                    o5 = o12;
                    o4 = o14;
                    o0 = o15;
                    ((api.java.util.List) o1).addAll(o5);
                    i3 = ((api.V2.CompanyStatisticsViewModel$f) o2).n();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$o) o3).$init(o4, o0);
                    ((api.java.util.List) o1).add(o3);
                case 12:
                    o3 = self;
                    block = 14; continue;
                case 13:
                    o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$j.$allocate();
                    o3 = self;
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o3).i;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$j) o0).$init(o4);
                    ((api.java.util.List) o1).add(o0);
                case 14:
                    o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o3).i;
                    o5 = ((api.V2.CompanyStatisticsViewModel$f) o2).b();
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o3).j;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p) o0).$init(o4, o5, o6);
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.V2.CompanyStatisticsViewModel$f) o2).a();
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 21; continue; }
                case 15:
                    o14 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o3).i;
                    o15 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o3).j;
                    o12 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o12).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.W2.AppStatisticsData.class);
                    o13 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$a.$allocate();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o6 = ((api.h.AppsProvider$d) o5).b();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o7 = ((api.h.AppsProvider$d) o5).a();
                    l8 = ((api.W2.AppStatisticsData) o4).a();
                    l10 = ((api.W2.AppStatisticsData) o4).d();
                    l16 = ((api.W2.AppStatisticsData) o4).c();
                    o4 = o13;
                    o5 = o14;
                    o18 = o0;
                    o0 = o12;
                    o3 = o13;
                    l12 = l16;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$a) o4).$init(o5, o6, o7, l8, l10, l12);
                    ((api.java.util.Collection) o0).add(o3);
                    o3 = self;
                    o12 = o0;
                    o0 = o18;
                    block = 16; continue;
                case 18:
                    o0 = o12;
                    ((api.java.util.List) o1).addAll(o0);
                    i0 = ((api.V2.CompanyStatisticsViewModel$f) o2).m();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$n) o0).$init(o14, o15);
                    ((api.java.util.List) o1).add(o0);
                case 20:
                    o2 = self;
                    block = 22; continue;
                case 21:
                    o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$b.$allocate();
                    o2 = self;
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a) o2).i;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$b) o0).$init(o3);
                    ((api.java.util.List) o1).add(o0);
                case 22:
                    return;
            }
        }
    }
}
