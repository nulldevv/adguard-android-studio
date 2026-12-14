package com.adguard.android.ui.fragment.protection.adblocking;
import y4.d$b;
import y4.b;
import t7.a;
import m3.P;
import m3.N;
import i5.d;
import e7.E;
import e2.h;
import e.l;
import D4.j;
import D4.e;

/** AllowListFragment.kt */
public final class AllowListFragment$h$b$a$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;

    public AllowListFragment$h$b$a$a$a$a(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(1);
        this.e = allowListFragment;
    }

    public static void a(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, b item, j item2) {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a$a.c(allowListFragment, item, item2);
    }

    private static final void c(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, b dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) allowListFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        progress.start();
        N item = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.G(allowListFragment);
        P item2 = item.getBackground();
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a$a$a item3 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a$a$a(allowListFragment, progress, dialog);
        item2.d((a) item3);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.r1;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        h item3 = new h(allowListFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
