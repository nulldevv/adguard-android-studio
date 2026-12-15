package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a) */
public final class ApplicationStatisticsFragment$l$a {
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object e;
    public String i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = api.e.f.g;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "search query";
        ((api.android.os.BaseBundle) o0).putString(o1, arg2);
        arg2 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.I(arg1, iA2, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.e.L1;
        iA3 = 0;
        arg3 = null;
        i0 = 2;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, iA3, i0, o1);
        iA1 = api.e.l.OA;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        iA1 = api.e.e.j0;
        api.p5.EndImage$a.a(arg2, iA1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a) self).i;
        o0 = api.l2.s.$allocate();
        ((api.l2.s) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
