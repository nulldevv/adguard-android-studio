package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) */
public final class ApplicationStatisticsFragment$j$a {
    /** LV2/e$d; */
    public Object e;
    /** Lcom/adguard/android/storage/DatePeriod; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object j;
    /** LV2/e$c; */
    public Object k;
    /** LC5/a; */
    public Object l;
    /** LC5/b; */
    public Object m;

    /** <init>(LV2/e$d;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$c;LC5/a;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).e;
        o0 = ((api.V2.ApplicationStatisticsViewModel$d) o0).b();
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).i;
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).j;
        o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.D(o2);
        o0 = api.m2.LongRangeExtensions.b(o0, o1, o2);
        o1 = api.F2.SelectedItem3.Start;
        o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).j;
        i4 = api.e.b.A;
        o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).e;
        o5 = ((api.V2.ApplicationStatisticsViewModel$d) o5).c();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d) o2).$init(o3, i4, o5, o0);
        o1 = api.e7.Tuples$t.a(o1, o2);
        o2 = api.F2.SelectedItem3.Middle;
        o3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).j;
        i5 = api.e.b.D;
        o6 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).e;
        o6 = ((api.V2.ApplicationStatisticsViewModel$d) o6).d();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d) o3).$init(o4, i5, o6, o0);
        o2 = api.e7.Tuples$t.a(o2, o3);
        o3 = api.F2.SelectedItem3.End;
        o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d.$allocate();
        o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).j;
        i6 = api.e.b.z;
        o7 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).e;
        o7 = ((api.V2.ApplicationStatisticsViewModel$d) o7).a();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d) o4).$init(o5, i6, o7, o0);
        o0 = api.e7.Tuples$t.a(o3, o4);
        o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1, (api.e7.Tuples$n) o2, (api.e7.Tuples$n) o0};
        o3 = api.f7.L.k(o0);
        o4 = api.z5.InformationQuantityConverter.$allocate();
        ((api.z5.InformationQuantityConverter) o4).$init();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k;
        l5 = ((api.V2.ApplicationStatisticsViewModel$c) o0).b();
        i8 = 2;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o0 = api.y5.DataConverter.b(o4, l5, i7, i8, o9);
        o1 = ((api.android.view.View) arg2).getContext();
        o2 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o0 = api.g.TupleDoubleDataUnitExtensions.a(o0, o1);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg2).setStartTitle(o0);
        o0 = ((api.android.view.View) arg2).getContext();
        i1 = api.e.l.zA;
        o0 = ((api.android.content.Context) o0).getString(i1);
        o1 = "getString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg2).setStartSummary(o0);
        o4 = api.z5.InformationQuantityConverter.$allocate();
        ((api.z5.InformationQuantityConverter) o4).$init();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k;
        l5 = ((api.V2.ApplicationStatisticsViewModel$c) o0).c();
        o0 = api.y5.DataConverter.b(o4, l5, i7, i8, o9);
        o4 = ((api.android.view.View) arg2).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o4, o2);
        o0 = api.g.TupleDoubleDataUnitExtensions.a(o0, o4);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg2).setMiddleTitle(o0);
        o0 = ((api.android.view.View) arg2).getContext();
        i4 = api.e.l.AA;
        o0 = ((api.android.content.Context) o0).getString(i4);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg2).setMiddleSummary(o0);
        o4 = api.z5.InformationQuantityConverter.$allocate();
        ((api.z5.InformationQuantityConverter) o4).$init();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k;
        l5 = ((api.V2.ApplicationStatisticsViewModel$c) o0).a();
        o0 = api.y5.DataConverter.b(o4, l5, i7, i8, o9);
        o4 = ((api.android.view.View) arg2).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o4, o2);
        o0 = api.g.TupleDoubleDataUnitExtensions.a(o0, o4);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg2).setEndTitle(o0);
        o0 = ((api.android.view.View) arg2).getContext();
        i2 = api.e.l.yA;
        o0 = ((api.android.content.Context) o0).getString(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg2).setEndSummary(o0);
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).j;
        o4 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).l;
        o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).m;
        o2 = arg2;
        o6 = arg3;
        o7 = arg1;
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.K(o1, o2, o3, o4, o5, o6, o7);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k;
        l1 = ((api.V2.ApplicationStatisticsViewModel$c) arg1).b();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k;
        l3 = ((api.V2.ApplicationStatisticsViewModel$c) arg1).c();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).k;
        l5 = ((api.V2.ApplicationStatisticsViewModel$c) arg1).a();
        o0 = arg2;
        ((api.com.adguard.android.ui.view.ConstructTTTS) o0).A(l1, l3, l5);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.android.ui.view.ConstructTTTS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
