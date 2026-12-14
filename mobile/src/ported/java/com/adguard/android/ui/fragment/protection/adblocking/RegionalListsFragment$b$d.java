package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final X4.a i;

    public RegionalListsFragment$b$d(C5.a item, X4.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.a item = it.j();
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        C5.a item3 = this.e;
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = this.i;
        X4.a item6 = it.i();
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b item = (com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
