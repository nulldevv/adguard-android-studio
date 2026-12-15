package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$a) */
public final class TvDialogDnsServersListFragment$d$a {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$a) self).e = arg1;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.q;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W3.NavigationFragment.i(arg1, iA1, o0, i1, o0);
        return;
    }

    /** b(LL3/v$a;Landroid/view/View;LL3/n$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
        iA1 = api.e.e.o1;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
        arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$a) self).e;
        arg3 = api.G1.v.$allocate();
        ((api.G1.v) arg3).$init(arg2);
        ((api.android.view.View) arg1).setOnClickListener(arg3);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.L3.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
