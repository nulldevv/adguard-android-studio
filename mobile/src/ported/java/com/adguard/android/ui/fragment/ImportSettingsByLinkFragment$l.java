package com.adguard.android.ui.fragment;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import P1.F0;
import C4.f;
import C4.b;
import C4.a;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment e;

    public ImportSettingsByLinkFragment$l(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment) {
        super(1);
        this.e = importSettingsByLinkFragment;
    }

    public static void a(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, y4.b item) {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l.c(importSettingsByLinkFragment, item);
    }

    private static final void c(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) importSettingsByLinkFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.L(importSettingsByLinkFragment, false);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.C;
        b.E(item, value, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
        d item2 = ((a) item).v();
        int value2 = l.Sl;
        item2.h(value2);
        f item3 = ((a) item).o();
        int value3 = l.Rl;
        item3.g(value3);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment = this.e;
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a item4 = new com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a(importSettingsByLinkFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment2 = this.e;
        F0 item5 = new F0(importSettingsByLinkFragment2);
        ((a) item).w((d$c) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
