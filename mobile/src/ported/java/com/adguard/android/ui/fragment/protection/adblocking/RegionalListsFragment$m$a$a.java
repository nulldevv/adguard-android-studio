package com.adguard.android.ui.fragment.protection.adblocking;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e2.p;
import e.l;
import N4.Q;
import I2.X;
import D4.j;
import D4.e;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$m$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;

    public RegionalListsFragment$m$a$a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment) {
        super(1);
        this.e = regionalListsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, b item, j item2) {
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m$a$a.c(regionalListsFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) regionalListsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        X item2 = com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.G(regionalListsFragment);
        item2.f();
        Q item3 = com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.D(regionalListsFragment);
        if (item3 == null) {
            ((y4.d) dialog).dismiss();
            return;
        }
        item3.a();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.l0;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        p item3 = new p(regionalListsFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
