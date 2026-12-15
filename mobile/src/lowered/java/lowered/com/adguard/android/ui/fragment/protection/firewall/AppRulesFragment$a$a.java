package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) */
public final class AppRulesFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object e;
    public String i;
    /** LI2/B$g; */
    public Object j;
    public String k;
    /** LX4/a; */
    public Object l;
    public int m;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;LI2/B$g;Ljava/lang/String;LX4/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.K(arg1, arg2);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).j;
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.M(arg1, arg2, arg3, o0);
        iA1 = api.e.e.j0;
        iA3 = 0;
        arg3 = null;
        i0 = 2;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).e;
        arg1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.D(arg1);
        o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).k;
        o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).l;
        arg1 = api.X4.ViewColorStrategyExtensions.c(arg1, o2, o3);
        api.p5.StartImage$a.b(arg2, arg1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).e;
        iA3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).m;
        o0 = api.i2.b.$allocate();
        ((api.i2.b) o0).$init(arg1, iA3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
