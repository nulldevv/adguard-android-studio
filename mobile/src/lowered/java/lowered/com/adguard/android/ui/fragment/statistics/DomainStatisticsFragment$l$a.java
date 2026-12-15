package lowered.com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) */
public final class DomainStatisticsFragment$l$a {
    /** Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment; */
    public Object e;
    public String i;
    public String j;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$companyName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$domain";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        iA3 = api.e.f.z4;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "company name";
        ((api.android.os.BaseBundle) o0).putString(o1, arg2);
        arg2 = "domain";
        ((api.android.os.BaseBundle) o0).putString(arg2, arg3);
        arg2 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.E(arg1, iA3, o0);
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
        iA1 = api.e.l.L5;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        iA1 = api.e.e.j0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).j;
        o1 = api.l2.K.$allocate();
        ((api.l2.K) o1).$init(arg1, arg3, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
