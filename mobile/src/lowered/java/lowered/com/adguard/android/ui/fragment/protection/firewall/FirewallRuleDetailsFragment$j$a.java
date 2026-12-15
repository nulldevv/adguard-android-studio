package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) */
public final class FirewallRuleDetailsFragment$j$a {
    /** Lt7/o; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object i;
    public int j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>(Lt7/o;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a.d(arg1, arg2);
        return;
    }

    /** b(LL4/b;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a.e(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** e(LL4/b;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** c(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i3 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = api.e.f.n1;
                    o0 = ((api.N4.UniversalViewHolder$a) arg1).b(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).i;
                    o2 = api.i2.w.$allocate();
                    ((api.i2.w) o2).$init(o1);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                case 2:
                    i0 = api.e.f.i7;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i7 = api.e.h.i;
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).i;
                    i3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).k;
                    o1 = o8;
                    o5 = arg2;
                    o6 = o0;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a) o1).$init(o2, i3, o4, o5, o6);
                    o1 = api.L4.PopupPackager$f.a(o0, i7, o8);
                    o2 = api.i2.x.$allocate();
                    ((api.i2.x) o2).$init(o1);
                    ((api.android.view.View) o0).setOnClickListener(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).e;
                    ((api.t7.Functions$o) o0).invoke(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a) self).c(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
