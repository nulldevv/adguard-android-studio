package com.adguard.android.ui.fragment;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import P1.H0;
import D4.j;
import D4.e;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$l$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment e;

    public ImportSettingsByLinkFragment$l$a$b(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment) {
        super(1);
        this.e = importSettingsByLinkFragment;
    }

    public static void a(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, b item, j item2) {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$b.c(importSettingsByLinkFragment, item, item2);
    }

    private static final void c(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) importSettingsByLinkFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.R(importSettingsByLinkFragment);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.El;
        item2.h(value);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment = this.e;
        H0 item3 = new H0(importSettingsByLinkFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
