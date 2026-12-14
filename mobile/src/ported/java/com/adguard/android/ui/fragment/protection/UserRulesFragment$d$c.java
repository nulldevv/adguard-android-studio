package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final boolean i;
    public final X2.c$d j;

    public UserRulesFragment$d$c(String text, boolean flag, X2.c$d item) {
        super(1);
        this.e = text;
        this.i = flag;
        this.j = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.UserRulesFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.k();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = it.j();
        boolean flag3 = this.i;
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        X2.c$d item = this.j;
        X4.a item2 = item.b();
        X2.c$d item3 = it.i();
        X4.a item4 = item3.b();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.UserRulesFragment$d item = (com.adguard.android.ui.fragment.protection.UserRulesFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
