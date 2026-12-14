package lowered.com.adguard.android.ui.fragment.statistics;

/** com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a */
public final class ApplicationStatisticsFragment$h$a {
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment; */
    public Object e;
    /** Lc1/e; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "$companyStatistic";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        iA2 = api.e.f.f;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        arg2 = ((api.c1.e) arg2).c();
        arg2 = ((api.t1.c) arg2).e();
        o1 = "company name";
        ((api.android.os.BaseBundle) o0).putString(o1, arg2);
        arg2 = api.e7.E.a;
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.I(arg1, iA2, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = "$this$null";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.p.g(arg3, arg1);
        arg1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg1).$init(arg2);
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).e;
        arg3 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.H(arg3);
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i;
        o1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a$a) o1).$init(arg1);
        ((api.V2.e) arg3).l(o0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i;
        arg1 = ((api.c1.e) arg1).c();
        arg1 = ((api.t1.c) arg1).c();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        o0 = ((api.android.view.View) arg2).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).e;
        o1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.D(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i;
        l2 = ((api.c1.e) arg1).a();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i;
        l4 = ((api.c1.e) arg1).b();
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i;
        l6 = ((api.c1.e) arg1).e();
        arg1 = api.m2.c.a(o0, o1, l2, l4, l6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary$2(arg1);
        iA1 = api.e.e.j0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.d$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).i;
        o0 = api.l2.q.$allocate();
        ((api.l2.q) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.e0$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.P$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
