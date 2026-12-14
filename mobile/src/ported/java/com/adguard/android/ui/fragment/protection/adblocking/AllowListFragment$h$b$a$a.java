package com.adguard.android.ui.fragment.protection.adblocking;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** AllowListFragment.kt */
public final class AllowListFragment$h$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;

    public AllowListFragment$h$b$a$a(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(1);
        this.e = allowListFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.x1;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.u1;
        item3.g(value2);
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a item4 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a(allowListFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
