package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final X4.a i;

    public AdBlockingFragment$d$c(java.util.List list, X4.a item) {
        super(1);
        this.e = list;
        this.i = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.List list = this.e;
        java.util.List list2 = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d.j(it);
        boolean flag = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.i;
        X4.a item2 = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d.i(it);
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d item = (com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
