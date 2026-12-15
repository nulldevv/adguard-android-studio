package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) */
public final class AppRulesFragment$o$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment; */
    public Object e;
    /** LC5/a; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.H(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).c();
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).i;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FirewallAppRulesViewModel$f.class);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e;
                    i3 = ((api.I2.FirewallAppRulesViewModel$f) o0).getCustomFirewallRulesEnabled();
                    o4 = ((api.I2.FirewallAppRulesViewModel$f) o0).getColorStrategy();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j) o1).$init(o2, i3, o4);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$i.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$i) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e;
                    o3 = ((api.I2.FirewallAppRulesViewModel$f) o0).getColorStrategy();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$c) o1).$init(o2, o3);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.I2.FirewallAppRulesViewModel$f) o0).getAppGroups();
                    o8 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e;
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = 10;
                    i2 = api.f7.q.x(o1, i10);
                    ((api.java.util.ArrayList) o9).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I2.FirewallAppRulesViewModel$c.class);
                    o2 = ((api.I2.FirewallAppRulesViewModel$f) o0).getColorStrategy();
                    o4 = ((api.I2.FirewallAppRulesViewModel$c) o3).b();
                    i4 = ((api.I2.FirewallAppRulesViewModel$g) o4).f();
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.G(o8, o2, i4);
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o8;
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.n0(o2, o3, o4, o5, i6, o7);
                    ((api.java.util.Collection) o9).add(o2);
                    block = 3; continue;
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a$a) o1).$init();
                    o1 = api.f7.q.S0(o9, o1);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b.class);
                    ((api.java.util.List) arg1).add(o2);
                    i3 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b) o2).n();
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b) o2).l();
                    ((api.java.util.List) arg1).addAll(o2);
                    block = 6; continue;
                case 9:
                    o1 = ((api.I2.FirewallAppRulesViewModel$f) o0).getApps();
                    o9 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a) self).e;
                    o11 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o1, i10);
                    ((api.java.util.ArrayList) o11).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.I2.FirewallAppRulesViewModel$d.class);
                    o10 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a.$allocate();
                    o3 = ((api.I2.FirewallAppRulesViewModel$d) o2).a();
                    i4 = ((api.h.AppsProvider$d) o3).c();
                    o3 = ((api.I2.FirewallAppRulesViewModel$d) o2).a();
                    o5 = ((api.h.AppsProvider$d) o3).a();
                    o3 = ((api.I2.FirewallAppRulesViewModel$d) o2).a();
                    o6 = ((api.h.AppsProvider$d) o3).b();
                    o7 = ((api.I2.FirewallAppRulesViewModel$d) o2).b();
                    o3 = ((api.I2.FirewallAppRulesViewModel$f) o0).getColorStrategy();
                    o2 = ((api.I2.FirewallAppRulesViewModel$d) o2).b();
                    i2 = ((api.I2.FirewallAppRulesViewModel$g) o2).f();
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.G(o9, o3, i2);
                    o2 = o10;
                    o3 = o9;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a) o2).$init(o3, i4, o5, o6, o7, o8);
                    ((api.java.util.Collection) o11).add(o10);
                    block = 10; continue;
                case 12:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a$b) o0).$init();
                    o0 = api.f7.q.S0(o11, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    return;
            }
        }
    }
}
