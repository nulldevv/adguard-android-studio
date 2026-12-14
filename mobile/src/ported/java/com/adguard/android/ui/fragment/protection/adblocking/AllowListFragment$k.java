package com.adguard.android.ui.fragment.protection.adblocking;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** AllowListFragment.kt */
public final class AllowListFragment$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment i;
    public final boolean j;
    public final kotlin.jvm.functions.Function1 k;

    public AllowListFragment$k(String text, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, boolean flag, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = text;
        this.i = allowListFragment;
        this.j = flag;
        this.k = function1;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.p1;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.l1;
        item3.g(value2);
        kotlin.jvm.internal.G item4 = new kotlin.jvm.internal.G();
        int value3 = g.k;
        String text = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.i;
        boolean flag = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a item5 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a(item4, text, allowListFragment, flag, function1);
        item.C(value3, (kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment2 = this.i;
        String text2 = this.e;
        boolean flag2 = this.j;
        kotlin.jvm.functions.Function1 function12 = this.k;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b item6 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b(item4, allowListFragment2, text2, flag2, function12);
        item.A((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
