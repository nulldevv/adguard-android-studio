package lowered.com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) */
public final class AllApplicationsStatisticsFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment; */
    public Object e;
    public String i;
    public String j;
    public long k;
    public long l;
    public long m;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5, long arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = api.e.f.K;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "package_name";
        ((api.android.os.BaseBundle) o0).putString(o1, arg2);
        arg2 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment.I(arg1, iA2, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment.B(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).i;
                    arg1 = ((api.x5.MemCache) arg1).i(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E5.Icon) arg1).a();
                    block = 3; continue;
                case 2:
                    arg1 = arg3;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    o2 = ((api.android.view.View) arg2).getContext();
                    arg1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).e;
                    o3 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment.C(arg1);
                    l4 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).k;
                    l6 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).l;
                    l8 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).m;
                    arg1 = api.m2.RequestsStatsSummaryExtensions.a(o2, o3, l4, l6, l8);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary2(arg1);
                    iA1 = api.e.e.j0;
                    api.p5.EndImage$a.a(arg2, iA1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).i;
                    o0 = api.l2.d.$allocate();
                    ((api.l2.d) o0).$init(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
