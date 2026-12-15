package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) */
public final class FirewallNotificationsSettingsFragment$g$b {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FirewallNotificationsSettingsViewModel$e.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.C5.OptionalHolder.$allocate();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    ((api.C5.OptionalHolder) o1).$init(o3, i2, o3);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).i;
                    i4 = ((api.I2.FirewallNotificationsSettingsViewModel$e) o0).e();
                    o5 = ((api.I2.FirewallNotificationsSettingsViewModel$e) o0).c();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d) o2).$init(o3, i4, o5);
                    ((api.java.util.List) arg1).add(o2);
                    o2 = ((api.I2.FirewallNotificationsSettingsViewModel$e) o0).a();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).i;
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallNotificationsSettingsViewModel$a.class);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b) o5).$init(o3, o4);
                    ((api.java.util.List) arg1).add(o5);
                    i5 = ((api.I2.FirewallNotificationsSettingsViewModel$a) o4).e();
                    if (i5 == 0) { block = 3; continue; }
                case 5:
                    o4 = ((api.I2.FirewallNotificationsSettingsViewModel$a) o4).a();
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 6:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.I2.FirewallNotificationsSettingsViewModel$b.class);
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c) o7).$init(o3, o6, o1);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 6; continue;
                case 8:
                    ((api.java.util.List) arg1).addAll(o5);
                    block = 3; continue;
                case 9:
                    o0 = ((api.I2.FirewallNotificationsSettingsViewModel$e) o0).b();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I2.FirewallNotificationsSettingsViewModel$c.class);
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a) o3).$init(o1, o2);
                    ((api.java.util.List) arg1).add(o3);
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }
}
