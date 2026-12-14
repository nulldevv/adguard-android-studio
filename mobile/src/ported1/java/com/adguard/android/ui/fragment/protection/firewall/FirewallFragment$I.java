package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public final class FirewallFragment$I extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public FirewallFragment$I(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.extension.i.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    public final String a(int value) {
        Object object = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallFragment firewallFragment = (com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) object;
        Object[] array = new Object[0];
        return com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) firewallFragment, value, array, (String) null, 4, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        String text = this.a(value);
        return text;
    }
}
