package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$j$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment e;

    public AppRulesFragment$j$a$a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment) {
        super(1);
        this.e = appRulesFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.e;
        I2.B item = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment);
        item.z(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
