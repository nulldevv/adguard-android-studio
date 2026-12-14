package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$J$a$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment e;
    public final X2.a i;
    public final android.net.Uri j;
    public final y4.p k;
    public final int l;
    public final int m;
    public final int n;

    public UserRulesFragment$J$a$a$a(com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, X2.a item, android.net.Uri uri, y4.p item2, int value, int value2, int value3) {
        super(0);
        this.e = userRulesFragment;
        this.i = item;
        this.j = uri;
        this.k = item2;
        this.l = value;
        this.m = value2;
        this.n = value3;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.e;
        X2.c item = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment);
        X2.a item2 = this.i;
        android.net.Uri uri = this.j;
        X2.c$g item3 = item.L(item2, uri);
        boolean flag = item3 instanceof X2.c$g$a;
        if (!flag) {
            boolean flag2 = item3 instanceof X2.c$g$c;
            if (!flag2) {
                X2.c$g$b item4 = X2.c$g$b.a;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
                if (!flag3) {
                    return;
                }
                y4.p item5 = this.k;
                int value = this.n;
                item5.e(value);
                return;
            }
            y4.p item6 = this.k;
            int value2 = this.m;
            item6.e(value2);
            return;
        }
        y4.p item7 = this.k;
        int value3 = this.l;
        item7.e(value3);
    }
}
