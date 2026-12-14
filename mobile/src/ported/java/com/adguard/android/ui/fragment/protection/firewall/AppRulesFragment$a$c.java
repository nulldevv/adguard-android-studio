package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.B$g e;
    public final X4.a i;

    public AppRulesFragment$a$c(I2.B$g item, X4.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.B$g item = this.e;
        I2.B$g item2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        X4.a item3 = this.i;
        X4.a item4 = it.i();
        if (item3 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a item = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
