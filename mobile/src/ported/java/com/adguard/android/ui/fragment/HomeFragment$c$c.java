package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J.l e;

    public HomeFragment$c$c(J.l item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.HomeFragment$c other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        J.l item = com.adguard.android.ui.fragment.HomeFragment$c.i(other);
        J.l item2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.HomeFragment$c item = (com.adguard.android.ui.fragment.HomeFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
