package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) */
public final class FirewallNotificationsSettingsFragment$d$a {
    /** LX4/a; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment; */
    public Object i;
    public boolean j;

    /** <init>(LX4/a;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA2 = api.e.f.V5;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).e;
                    api.X4.ViewColorStrategyExtensions.g(arg2, arg3);
                case 2:
                    iA2 = api.e.f.n1;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).i;
                    o0 = api.i2.l.$allocate();
                    ((api.i2.l) o0).$init(arg3);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 4:
                    iA2 = api.e.f.Y6;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).j;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a$a) o1).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(iA2, o1);
                    iA2 = api.e.e.o0;
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.p5.StartImage$a.a(arg1, iA2, i2, i0, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setStartIconTintByColorStrategy(arg3);
                    api.X4.ViewColorStrategyExtensions.h(arg1, arg3);
                case 6:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
