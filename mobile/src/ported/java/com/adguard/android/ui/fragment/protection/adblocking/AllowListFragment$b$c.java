package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final X4.a i;

    public AllowListFragment$b$c(C5.a item, X4.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.a item = it.k();
        C5.a item2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        X4.a item3 = it.i();
        X4.a item4 = this.i;
        if (item3 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b item = (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
