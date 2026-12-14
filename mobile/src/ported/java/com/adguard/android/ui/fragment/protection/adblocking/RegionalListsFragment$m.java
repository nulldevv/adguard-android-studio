package com.adguard.android.ui.fragment.protection.adblocking;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;

    public RegionalListsFragment$m(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment) {
        super(1);
        this.e = regionalListsFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.n0;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.m0;
        item3.g(value2);
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m$a item4 = new com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m$a(regionalListsFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
