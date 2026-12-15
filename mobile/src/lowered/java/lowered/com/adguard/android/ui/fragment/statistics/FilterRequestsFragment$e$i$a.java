package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) */
public final class FilterRequestsFragment$e$i$a {
    /** Lt1/c; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment; */
    public Object i;

    /** <init>(Lt1/c;Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) self).e;
        arg1 = ((api.t1.Company) arg1).c();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        iA1 = api.e.e.U0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a$a.$allocate();
        arg3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) self).e;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a$a) arg1).$init(arg3, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setEndIconClickListener(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
