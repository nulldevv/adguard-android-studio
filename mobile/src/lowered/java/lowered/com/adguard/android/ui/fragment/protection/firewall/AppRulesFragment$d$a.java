package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) */
public final class AppRulesFragment$d$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object e;
    public String i;
    /** LX4/a; */
    public Object j;
    public String k;
    public int l;
    /** Ly4/b; */
    public Object m;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;LX4/a;Ljava/lang/String;ILy4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILy4/b;Landroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILy4/b;Landroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.K(arg1, arg2);
        ((api.y4.DialogInterface) arg3).dismiss();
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
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).e;
        arg1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.D(arg1);
        arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).j;
        arg1 = api.X4.ViewColorStrategyExtensions.c(arg1, arg3, o0);
        iA3 = 0;
        arg3 = null;
        i0 = 2;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.b(arg2, arg1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).k;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        iA1 = api.e.e.j0;
        api.p5.EndImage$a.a(arg2, iA1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).e;
        iA3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).l;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).m;
        o1 = api.i2.e.$allocate();
        ((api.i2.e) o1).$init(arg1, iA3, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
