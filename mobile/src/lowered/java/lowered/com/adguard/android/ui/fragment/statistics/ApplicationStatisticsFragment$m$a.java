package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) */
public final class ApplicationStatisticsFragment$m$a {
    /** LV2/e$f; */
    public Object e;
    /** Lcom/adguard/android/storage/DatePeriod; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object j;
    /** LV2/e$e; */
    public Object k;
    /** LC5/a; */
    public Object l;
    /** LC5/b; */
    public Object m;

    /** <init>(LV2/e$f;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$e;LC5/a;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o16 = null;
        int i2 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l10 = 0L, l12 = 0L;
        o0 = self;
        o8 = arg2;
        o1 = "$this$null";
        o7 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(o7, o1);
        o1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o1);
        o1 = "assistant";
        o6 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o1);
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).e;
        o1 = ((api.V2.ApplicationStatisticsViewModel$f) o1).c();
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).i;
        o3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        o3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.D(o3);
        o1 = api.m2.LongRangeExtensions.b(o1, o2, o3);
        o2 = api.F2.SelectedItem3.Start;
        o3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        i5 = api.e.b.y;
        o9 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).e;
        o9 = ((api.V2.ApplicationStatisticsViewModel$f) o9).a();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d) o3).$init(o4, i5, o9, o1);
        o2 = api.e7.Tuples$t.a(o2, o3);
        o3 = api.F2.SelectedItem3.Middle;
        o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d.$allocate();
        o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        i9 = api.e.b.w;
        o10 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).e;
        o10 = ((api.V2.ApplicationStatisticsViewModel$f) o10).b();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d) o4).$init(o5, i9, o10, o1);
        o3 = api.e7.Tuples$t.a(o3, o4);
        o4 = api.F2.SelectedItem3.End;
        o5 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d.$allocate();
        o9 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        i10 = api.e.b.z;
        o11 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).e;
        o11 = ((api.V2.ApplicationStatisticsViewModel$f) o11).d();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d) o5).$init(o9, i10, o11, o1);
        o1 = api.e7.Tuples$t.a(o4, o5);
        o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o2, (api.e7.Tuples$n) o3, (api.e7.Tuples$n) o1};
        o3 = api.f7.L.k(o1);
        o1 = api.Z2.DataConverters.a;
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.D(o2);
        i4 = 0;
        o4 = null;
        i5 = 2;
        o9 = api.Z2.DataConverters.b(o1, o2, o4, i5, o4);
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).k;
        l10 = ((api.V2.ApplicationStatisticsViewModel$e) o2).a();
        i13 = 2;
        i14 = 0;
        o14 = null;
        i12 = 0;
        o12 = null;
        o2 = api.y5.DataConverter.b(o9, l10, i12, i13, o14);
        o9 = ((api.android.view.View) arg2).getContext();
        o10 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o9, o10);
        o2 = api.g.TupleDoubleDataUnitExtensions.b(o2, o9);
        ((api.com.adguard.android.ui.view.ConstructTTTS) o8).setStartTitle(o2);
        o2 = ((api.android.view.View) arg2).getContext();
        i9 = api.e.l.PA;
        o2 = ((api.android.content.Context) o2).getString(i9);
        o9 = "getString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o9);
        ((api.com.adguard.android.ui.view.ConstructTTTS) o8).setStartSummary(o2);
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.D(o2);
        o11 = api.Z2.DataConverters.b(o1, o2, o4, i5, o4);
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).k;
        l12 = ((api.V2.ApplicationStatisticsViewModel$e) o2).b();
        i15 = 2;
        i16 = 0;
        o16 = null;
        i14 = 0;
        o14 = null;
        o2 = api.y5.DataConverter.b(o11, l12, i14, i15, o16);
        o11 = ((api.android.view.View) arg2).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o11, o10);
        o2 = api.g.TupleDoubleDataUnitExtensions.b(o2, o11);
        ((api.com.adguard.android.ui.view.ConstructTTTS) o8).setMiddleTitle(o2);
        o2 = ((api.android.view.View) arg2).getContext();
        i11 = api.e.l.RA;
        o2 = ((api.android.content.Context) o2).getString(i11);
        api.kotlin.jvm.internal.Intrinsics.f(o2, o9);
        ((api.com.adguard.android.ui.view.ConstructTTTS) o8).setMiddleSummary(o2);
        o2 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.D(o2);
        o11 = api.Z2.DataConverters.b(o1, o2, o4, i5, o4);
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).k;
        l12 = ((api.V2.ApplicationStatisticsViewModel$e) o1).c();
        o1 = api.y5.DataConverter.b(o11, l12, i14, i15, o16);
        o2 = ((api.android.view.View) arg2).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o2, o10);
        o1 = api.g.TupleDoubleDataUnitExtensions.b(o1, o2);
        ((api.com.adguard.android.ui.view.ConstructTTTS) o8).setEndTitle(o1);
        o1 = ((api.android.view.View) arg2).getContext();
        i2 = api.e.l.QA;
        o1 = ((api.android.content.Context) o1).getString(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        ((api.com.adguard.android.ui.view.ConstructTTTS) o8).setEndSummary(o1);
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).j;
        o4 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).l;
        o5 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).m;
        o2 = arg2;
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.K(o1, o2, o3, o4, o5, o6, o7);
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).k;
        l2 = ((api.V2.ApplicationStatisticsViewModel$e) o1).a();
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).k;
        l4 = ((api.V2.ApplicationStatisticsViewModel$e) o1).b();
        o1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) o0).k;
        l6 = ((api.V2.ApplicationStatisticsViewModel$e) o1).c();
        o1 = arg2;
        ((api.com.adguard.android.ui.view.ConstructTTTS) o1).A(l2, l4, l6);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.android.ui.view.ConstructTTTS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
