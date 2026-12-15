package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) */
public final class StatisticsFragment$c$a {
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment; */
    public Object e;
    public double i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V */
    public static void initialize(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) self).i = Double.longBitsToDouble(bits2);
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.x0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.NavigationFragment.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        long l3 = 0L;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.e.m0;
        iA3 = 0;
        arg3 = null;
        i0 = 2;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, iA3, i0, o1);
        iA1 = api.e.l.ZA;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) self).e;
        i2 = api.e.l.aB;
        l3 = Double.doubleToRawLongBits(((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) self).i);
        o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l3));
        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
        arg1 = ((api.androidx.fragment.app.Fragment) arg1).getString(i2, o3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(arg1);
        iA1 = api.e.e.j0;
        api.p5.EndImage$a.a(arg2, iA1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) self).e;
        arg3 = api.l2.y0.$allocate();
        ((api.l2.y0) arg3).$init(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
