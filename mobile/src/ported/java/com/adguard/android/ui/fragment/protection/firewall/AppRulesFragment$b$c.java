package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final I2.B$g i;
    public final boolean j;
    public final X4.a k;

    public AppRulesFragment$b$c(String text, I2.B$g item, boolean flag, X4.a item2) {
        super(1);
        this.e = text;
        this.i = item;
        this.j = flag;
        this.k = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.m();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        I2.B$g item = this.i;
        I2.B$g item2 = it.k();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        boolean flag3 = this.j;
        boolean flag4 = it.n();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        X4.a item3 = this.k;
        X4.a item4 = it.j();
        if (item3 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b item = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
