package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) */
public final class ApplicationStatisticsFragment$s$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).e;
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.V2.ApplicationStatisticsViewModel$h.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.V2.ApplicationStatisticsViewModel$h) o2).j();
                    o4 = ((api.V2.ApplicationStatisticsViewModel$h) o2).l();
                    if (o4 == null) { block = 13; continue; }
                case 3:
                    i9 = ((api.java.lang.Integer) o4).intValue();
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o6 = ((api.V2.ApplicationStatisticsViewModel$h) o2).c();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o) o4).$init(o5, o3, o6, i9);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o6 = ((api.V2.ApplicationStatisticsViewModel$h) o2).i();
                    o7 = ((api.V2.ApplicationStatisticsViewModel$h) o2).j();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k) o4).$init(o5, o6, o7);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.V2.ApplicationStatisticsViewModel$h) o2).b();
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    o5 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$c) o5).$init(o4);
                    ((api.java.util.List) o1).add(o5);
                case 5:
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m.$allocate();
                    o11 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o12 = ((api.V2.ApplicationStatisticsViewModel$h) o2).f();
                    o13 = ((api.V2.ApplicationStatisticsViewModel$h) o2).g();
                    o14 = ((api.V2.ApplicationStatisticsViewModel$h) o2).i();
                    o15 = api.C5.Holder.$allocate();
                    o5 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o15).$init(o5);
                    o6 = api.C5.OptionalHolder.$allocate();
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    ((api.C5.OptionalHolder) o6).$init(o7, i8, o7);
                    o10 = o4;
                    o16 = o6;
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m) o10).$init(o11, o12, o13, o14, o15, o16);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o18 = ((api.V2.ApplicationStatisticsViewModel$h) o2).d();
                    o19 = ((api.V2.ApplicationStatisticsViewModel$h) o2).e();
                    o20 = ((api.V2.ApplicationStatisticsViewModel$h) o2).i();
                    o10 = api.C5.Holder.$allocate();
                    ((api.C5.Holder) o10).$init(o5);
                    o5 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o5).$init(o7, i8, o7);
                    o16 = o4;
                    o17 = o6;
                    o21 = o10;
                    o22 = o5;
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j) o16).$init(o17, o18, o19, o20, o21, o22);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o6 = ((api.V2.ApplicationStatisticsViewModel$h) o2).j();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l) o4).$init(o5, o6);
                    ((api.java.util.List) o1).add(o4);
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$f.$allocate();
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$f) o4).$init(o5);
                    ((api.java.util.List) o1).add(o4);
                    o4 = ((api.V2.ApplicationStatisticsViewModel$h) o2).h();
                    o4 = api.x3.CollectionExtensions.b(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (o4 == null) { block = 11; continue; }
                case 6:
                    o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.f7.q.x(o4, i7);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.CompanyRequestsStatisticsData.class);
                    o8 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h) o8).$init(o5, o7);
                    ((api.java.util.Collection) o6).add(o8);
                    block = 7; continue;
                case 9:
                    ((api.java.util.List) o1).addAll(o6);
                    i4 = ((api.V2.ApplicationStatisticsViewModel$h) o2).k();
                    if (i4 == 0) { block = 12; continue; }
                case 10:
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$n) o4).$init(o5, o3);
                    ((api.java.util.List) o1).add(o4);
                    block = 12; continue;
                case 11:
                    o3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$i.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$i) o3).$init(o4);
                    ((api.java.util.List) o1).add(o3);
                case 12:
                    o10 = ((api.V2.ApplicationStatisticsViewModel$h) o2).a();
                    o6 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a) o0).i;
                    o3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$b) o3).$init(o6);
                    ((api.java.util.List) o1).add(o3);
                    o3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a.$allocate();
                    o7 = ((api.V2.ApplicationStatisticsViewModel$h) o2).j();
                    o8 = ((api.V2.ApplicationStatisticsViewModel$h) o2).c();
                    o5 = o3;
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a) o5).$init(o6, o7, o8, i9, o10);
                    ((api.java.util.List) o1).add(o3);
                case 13:
                    return;
            }
        }
    }
}
