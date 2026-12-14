package com.adguard.android.ui.fragment;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import P1.E0;
import D4.j;
import D4.e;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$k$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a$a e;

    static {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a$a item = new com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a$a();
        e = item;
    }

    public ImportSettingsByLinkFragment$k$a$a() {
        super(1);
    }

    public static void a(b item, j item2) {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a$a.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Ue;
        item2.h(value);
        E0 item3 = new E0();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
