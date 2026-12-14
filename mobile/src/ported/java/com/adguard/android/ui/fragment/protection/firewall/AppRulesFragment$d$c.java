package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final X4.a j;

    public AppRulesFragment$d$c(String text, String text2, X4.a item) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = this.i;
        String text4 = it.k();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.j;
        X4.a item2 = it.i();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d item = (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
