package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) */
public final class FirewallRuleDetailsFragment$b$a$a {
    /** LC5/a; */
    public Object e;
    /** Landroid/widget/ImageView; */
    public Object i;
    /** Landroid/widget/TextView; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;
    /** LN4/P$b; */
    public Object l;
    /** LN4/e0$a; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;

    /** <init>(LC5/a;Landroid/widget/ImageView;Landroid/widget/TextView;Lkotlin/jvm/functions/Function2;LN4/P$b;LN4/e0$a;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).n = arg7;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).e;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).e;
                    o2 = ((api.C5.Holder) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    i2 = i2 ^ 1;
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.C5.Holder) o1).b(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).i;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = api.e.e.h0;
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).j;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).k;
                    i2 = api.e.l.c9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, o2);
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).m;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).n;
                    i2 = ((api.java.util.List) o2).size();
                    i2 = i2 + 1;
                    ((api.N4.RecyclerAdapter$b) o0).m(o1, i2);
                    block = 11; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).i;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = api.e.e.k0;
                    ((api.android.widget.ImageView) o0).setImageResource(i1);
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).j;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).k;
                    i2 = api.e.l.b9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, o2);
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).m;
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$r.g;
                    o2 = api.f7.q.e(o2);
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a) self).n;
                    o2 = api.f7.q.H0(o2, o3);
                    ((api.N4.RecyclerAdapter$b) o0).d(o1, o2);
                case 11:
                    return;
            }
        }
    }
}
