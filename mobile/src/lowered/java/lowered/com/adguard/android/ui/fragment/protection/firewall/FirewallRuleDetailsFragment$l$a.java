package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) */
public final class FirewallRuleDetailsFragment$l$a {
    public String e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object i;
    public String j;
    /** LX4/a; */
    public Object k;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/lang/String;LX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).k = arg4;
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
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).i;
        arg1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.K(arg1);
        arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).j;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).k;
        arg1 = api.X4.ViewColorStrategyExtensions.c(arg1, arg3, o0);
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.b(arg2, arg1, i1, iA3, o0);
        arg1 = ((api.android.view.View) arg2).getContext();
        arg3 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
        iA3 = api.e.b.g;
        iA1 = api.y3.ColorExtensions.a(arg1, iA3);
        ((api.android.view.View) arg2).setBackgroundColor(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
