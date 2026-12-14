package com.adguard.android.ui.fragment;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import P1.B0;
import C4.f;
import C4.b;
import C4.a;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment e;

    public ImportSettingsByLinkFragment$j(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment) {
        super(1);
        this.e = importSettingsByLinkFragment;
    }

    public static void a(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, y4.b item) {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j.c(importSettingsByLinkFragment, item);
    }

    private static final void c(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) importSettingsByLinkFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) importSettingsByLinkFragment);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.z;
        b.E(item, value, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
        d item2 = ((a) item).v();
        int value2 = l.We;
        item2.h(value2);
        f item3 = ((a) item).o();
        int value3 = l.Ve;
        item3.g(value3);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j$a item4 = com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j$a.e;
        item.A((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment = this.e;
        B0 item5 = new B0(importSettingsByLinkFragment);
        ((a) item).w((d$c) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
