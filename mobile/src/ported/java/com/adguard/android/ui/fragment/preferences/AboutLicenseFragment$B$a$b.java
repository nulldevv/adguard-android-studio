package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import W1.m;
import D4.j;
import D4.e;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$B$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$b e;

    static {
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$b item = new com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$b();
        e = item;
    }

    public AboutLicenseFragment$B$a$b() {
        super(1);
    }

    public static void a(b item, j item2) {
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$b.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.xf;
        item2.h(value);
        m item3 = new m();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
