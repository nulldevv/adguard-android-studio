package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$i extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public UserRulesFragment$i(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        X2.c$d item2 = (X2.c$d) object;
        boolean flag = item2 instanceof X2.c$d$a;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        X2.c$d$a item3 = (X2.c$d$a) item2;
        boolean flag2 = item3.g();
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
