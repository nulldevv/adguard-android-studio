package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$o$c$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a$c e;

    static {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a$c item = new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a$c();
        e = item;
    }

    public AppRulesFragment$o$c$a$c() {
        super(1);
    }

    public final Boolean a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$swipeIf");
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a;
        if (flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = item instanceof com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
