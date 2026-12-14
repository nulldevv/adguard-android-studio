package com.adguard.android.ui.fragment;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import P1.h;
import D4.j;
import D4.e;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$m$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.ApplySettingsFragment$m$a$a e;

    static {
        com.adguard.android.ui.fragment.ApplySettingsFragment$m$a$a item = new com.adguard.android.ui.fragment.ApplySettingsFragment$m$a$a();
        e = item;
    }

    public ApplySettingsFragment$m$a$a() {
        super(1);
    }

    public static void a(b item, j item2) {
        com.adguard.android.ui.fragment.ApplySettingsFragment$m$a$a.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.G2;
        item2.h(value);
        h item3 = new h();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
