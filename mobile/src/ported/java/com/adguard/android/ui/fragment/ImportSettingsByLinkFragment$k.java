package com.adguard.android.ui.fragment;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import P1.D0;
import C4.f;
import C4.b;
import C4.a;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment e;

    public ImportSettingsByLinkFragment$k(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment) {
        super(1);
        this.e = importSettingsByLinkFragment;
    }

    public static void a(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, y4.b item) {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k.c(importSettingsByLinkFragment, item);
    }

    private static final void c(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) importSettingsByLinkFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) importSettingsByLinkFragment);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.y;
        b.E(item, value, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
        d item2 = ((a) item).v();
        int value2 = l.Ye;
        item2.h(value2);
        f item3 = ((a) item).o();
        int value3 = l.Xe;
        item3.g(value3);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a item4 = com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a.e;
        item.A((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment = this.e;
        D0 item5 = new D0(importSettingsByLinkFragment);
        ((a) item).w((d$c) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
