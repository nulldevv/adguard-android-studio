package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) */
public final class FirewallNotificationsSettingsFragment$b$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment; */
    public Object e;
    /** LI2/D$a; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;LI2/D$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/D$a;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(LI2/D$a;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "$appGroup";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    iA2 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).e();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.F(arg2);
                    iA0 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).h();
                    ((api.I2.FirewallNotificationsSettingsViewModel) arg2).f(iA0);
                    block = 3; continue;
                case 2:
                    arg2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.F(arg2);
                    iA0 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).h();
                    ((api.I2.FirewallNotificationsSettingsViewModel) arg2).k(iA0);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.B(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    arg3 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg3).f();
                    arg3 = api.f7.q.l0(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    o0 = ((api.I2.FirewallNotificationsSettingsViewModel$a) o0).b();
                    arg1 = api.X4.ViewColorStrategyExtensions.c(arg1, arg3, o0);
                    iA3 = 0;
                    arg3 = null;
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    api.p5.StartImage$a.b(arg2, arg1, iA3, i0, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    arg1 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).setMiddleTitle(arg1);
                    arg1 = ((api.android.view.View) arg2).getContext();
                    i2 = api.e.l.na;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    o3 = ((api.I2.FirewallNotificationsSettingsViewModel$a) o3).a();
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    arg1 = ((api.android.content.Context) arg1).getString(i2, o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).setMiddleSummary(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    iA1 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).g();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).e;
                    i3 = api.e.l.Vf;
                    o4 = new api.java.lang.Object[iA3];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).setMiddleNote(arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).setMiddleNote(o1);
                case 3:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    iA1 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).d();
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).e;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a$a) o2).$init(o3, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).u(iA1, o2);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    arg1 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).b();
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    iA1 = ((api.I2.FirewallNotificationsSettingsViewModel$a) arg1).e();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.k0;
                    block = 6; continue;
                case 5:
                    iA1 = api.e.e.h0;
                case 6:
                    api.p5.MiddleImage$a.a(arg2, iA1, iA3, i0, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).i;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).e;
                    o0 = api.i2.k.$allocate();
                    ((api.i2.k) o0).$init(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
