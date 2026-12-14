package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.D$b e;

    public FirewallNotificationsSettingsFragment$c$c(I2.D$b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.D$b item = this.e;
        String text = item.c();
        I2.D$b item2 = it.i();
        String text2 = item2.c();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c item = (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
