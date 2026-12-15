package lowered.com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) */
public final class AllCompaniesStatisticsFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment; */
    public Object e;
    /** LV2/b$a; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$companyData";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = api.e.f.J;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "company name";
        arg2 = ((api.V2.AllCompaniesStatisticsViewModel$a) arg2).e();
        ((api.android.os.BaseBundle) o0).putString(o1, arg2);
        arg2 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment.H(arg1, iA2, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg1).$init(arg2);
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).e;
        arg3 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment.G(arg3);
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i;
        o1 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a$a) o1).$init(arg1);
        ((api.V2.AllCompaniesStatisticsViewModel) arg3).f(o0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i;
        arg1 = ((api.V2.AllCompaniesStatisticsViewModel$a) arg1).c();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        o0 = ((api.android.view.View) arg2).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).e;
        o1 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment.B(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i;
        l2 = ((api.V2.AllCompaniesStatisticsViewModel$a) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i;
        l4 = ((api.V2.AllCompaniesStatisticsViewModel$a) arg1).b();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i;
        l6 = ((api.V2.AllCompaniesStatisticsViewModel$a) arg1).f();
        arg1 = api.m2.RequestsStatsSummaryExtensions.a(o0, o1, l2, l4, l6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary2(arg1);
        iA1 = api.e.e.j0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).i;
        o0 = api.l2.g.$allocate();
        ((api.l2.g) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
