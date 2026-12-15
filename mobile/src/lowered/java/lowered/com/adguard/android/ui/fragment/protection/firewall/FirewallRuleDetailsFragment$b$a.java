package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) */
public final class FirewallRuleDetailsFragment$b$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** LC5/a; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/util/List;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.N(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) arg1).invoke();
                case 2:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0;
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
                    i0 = api.e.f.V5;
                    o0 = ((api.N4.UniversalViewHolder$a) arg1).b(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = api.e.e.h0;
                    ((api.android.widget.ImageView) o0).setImageResource(i2);
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = o1;
                case 3:
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$b.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$b) o7).$init(o0);
                    i0 = api.e.f.N8;
                    o0 = ((api.N4.UniversalViewHolder$a) arg1).b(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = api.e.l.c9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function2) o7).invoke(o0, o1);
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = o1;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).j;
                    o10 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).i;
                    o3 = o1;
                    o8 = arg3;
                    o9 = arg1;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) o3).$init(o4, o5, o6, o7, o8, o9, o10);
                    api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.W(o0, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).e;
                    arg3 = api.i2.r.$allocate();
                    ((api.i2.r) arg3).$init(arg1);
                    ((api.android.view.View) arg2).setOnClickListener(arg3);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
