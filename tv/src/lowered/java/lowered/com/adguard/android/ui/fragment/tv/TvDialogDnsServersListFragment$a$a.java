package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$a) */
public final class TvDialogDnsServersListFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$a) self).e = arg1;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.p;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W3.NavigationFragment.i(arg1, iA1, o0, i1, o0);
        return;
    }

    /** b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
        iA1 = api.e.j.f3;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$a) self).e;
        arg3 = api.G1.t.$allocate();
        ((api.G1.t) arg3).$init(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.L3.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
