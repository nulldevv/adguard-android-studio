package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$o$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment i;

    public AppRulesFragment$o$c$a$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment) {
        super(1);
        this.e = item;
        this.i = appRulesFragment;
    }

    public final void a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$action");
        kotlin.jvm.internal.G item2 = this.e;
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a;
        if (!flag) {
            boolean flag2 = item instanceof com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b;
            if (!flag2) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.i;
            I2.B item3 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment);
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b item4 = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b) item;
            int value = item4.o();
            H.u item5 = item3.x(value);
            item4.i();
            item2.e = item5;
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment2 = this.i;
        I2.B item6 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment2);
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a item7 = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a) item;
        int value2 = item7.l();
        H.u item8 = item6.x(value2);
        item2.e = item8;
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
