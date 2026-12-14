package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$o$c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment i;

    public AppRulesFragment$o$c$a$b(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment) {
        super(1);
        this.e = item;
        this.i = appRulesFragment;
    }

    public final void a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$undo");
        kotlin.jvm.internal.G item2 = this.e;
        Object object = item2.e;
        H.u item3 = (H.u) object;
        if (item3 != null) {
            boolean flag = item instanceof com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a;
            if (!flag) {
                boolean flag2 = item instanceof com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b;
                if (!flag2) {
                    return;
                }
                com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.i;
                I2.B item4 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment);
                com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b item5 = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b) item;
                int value = item5.o();
                item4.i(value, item3);
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment2 = this.i;
            I2.B item6 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment2);
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a item7 = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a) item;
            int value2 = item7.l();
            item6.i(value2, item3);
            return;
        }
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
