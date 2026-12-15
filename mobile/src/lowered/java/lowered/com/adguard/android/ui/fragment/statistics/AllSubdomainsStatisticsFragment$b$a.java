package lowered.com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) */
public final class AllSubdomainsStatisticsFragment$b$a {
    /** Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment; */
    public Object e;
    public String i;
    public String j;
    public long k;
    public long l;
    public long m;
    public String n;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5, long arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).n = arg7;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int iA4 = 0;
        arg5 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
        arg5 = "$subdomain";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
        arg5 = "$domain";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
        arg5 = "$companyName";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
        iA4 = api.e.f.f4;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "subdomain";
        ((api.android.os.BaseBundle) o0).putString(o1, arg2);
        arg2 = "domain";
        ((api.android.os.BaseBundle) o0).putString(arg2, arg3);
        arg2 = "company name";
        ((api.android.os.BaseBundle) o0).putString(arg2, arg4);
        arg2 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.H(arg1, iA4, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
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
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).e;
        arg3 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.G(arg3);
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).i;
        o1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).j;
        o2 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a$a) o2).$init(arg1);
        ((api.V2.AllSubdomainsStatisticsViewModel) arg3).f(o0, o1, o2);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).j;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        o0 = ((api.android.view.View) arg2).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).e;
        o1 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.B(arg1);
        l2 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).k;
        l4 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).l;
        l6 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).m;
        arg1 = api.m2.RequestsStatsSummaryExtensions.a(o0, o1, l2, l4, l6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary2(arg1);
        iA1 = api.e.e.j0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).j;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).n;
        o1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).i;
        o2 = api.l2.m.$allocate();
        ((api.l2.m) o2).$init(arg1, arg3, o0, o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
