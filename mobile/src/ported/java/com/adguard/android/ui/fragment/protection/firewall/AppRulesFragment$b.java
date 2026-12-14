package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public class AppRulesFragment$b extends N4.t {
    public final int g;
    public final String h;
    public final I2.B$g i;
    public final java.util.List j;
    public final boolean k;
    public final C5.b l;
    public final X4.a m;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment n;

    public AppRulesFragment$b(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, int value, String text, I2.B$g item, java.util.List list, boolean flag, C5.b item2, X4.a item3) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a(flag, list, item2, appRulesFragment, text, item, item3, value), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$c(text, item, flag, item3), false, 18, (kotlin.jvm.internal.h) null);
        this.n = appRulesFragment;
        this.g = value;
        this.h = text;
        this.i = item;
        this.j = list;
        this.k = flag;
        this.l = item2;
        this.m = item3;
    }

    public AppRulesFragment$b(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, int value, String text, I2.B$g item, java.util.List list, boolean flag, X4.a item2) {
        this(appRulesFragment, value, text, item, list, flag, new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null), item2);
        kotlin.jvm.internal.p.g((Object) text, "label");
        kotlin.jvm.internal.p.g((Object) item, "firewallAppSettings");
        kotlin.jvm.internal.p.g((Object) list, "inGroupApps");
        kotlin.jvm.internal.p.g((Object) item2, "colorStrategy");
    }

    public final void i() {
        boolean flag = this.k;
        if (flag) {
            C5.b item = this.l;
            Object object = item.a();
            t7.a item2 = (t7.a) object;
            if (item2 == null) {
                com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.n;
                I2.B item3 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment);
                int value = this.g;
                item3.j(value);
                return;
            }
            item2.invoke();
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment2 = this.n;
            I2.B item4 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment2);
            int value2 = this.g;
            item4.j(value2);
            return;
        }
    }

    public final X4.a j() {
        return this.m;
    }

    public final I2.B$g k() {
        return this.i;
    }

    public final java.util.List l() {
        return this.j;
    }

    public final String m() {
        return this.h;
    }

    public final boolean n() {
        return this.k;
    }

    public final int o() {
        return this.g;
    }
}
