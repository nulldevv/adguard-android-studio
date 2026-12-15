package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) */
public final class AppRulesFragment$j$a {
    public boolean e;
    /** LX4/a; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object j;

    /** <init>(ZLX4/a;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).j = arg3;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.l.V8;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleTitle(iA1);
        iA1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).e;
        arg3 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a$a.$allocate();
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).j;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a$a) arg3).$init(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).w(iA1, arg3);
        iA1 = api.e.e.c0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).i;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setStartIconTintByColorStrategy(arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).i;
        api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
