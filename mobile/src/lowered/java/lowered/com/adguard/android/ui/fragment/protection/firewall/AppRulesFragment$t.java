package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) */
public final class AppRulesFragment$t {
    /** Ljava/util/List; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object i;
    /** LX4/a; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(arg1);
        o0 = api.z.EventRefererPage.AddAppToCustomFirewallRulesDialog;
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).Y();
        ((api.M5.TelemetryViewModel) arg2).b(o0, arg1);
        return;
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.P8;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.C4.AbstractDialogPackager) arg1).o();
        i1 = api.e.l.O8;
        ((api.C4.MessageViewPackager$f) o0).g(i1);
        i0 = api.e.g.p5;
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).j;
        o5 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).k;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a) o1).$init(o2, o3, o4, o5);
        ((api.C4.DefaultDialogPackager$b) arg1).C(i0, o1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).i;
        o1 = api.i2.h.$allocate();
        ((api.i2.h) o1).$init(o0);
        ((api.C4.AbstractDialogPackager) arg1).x(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
