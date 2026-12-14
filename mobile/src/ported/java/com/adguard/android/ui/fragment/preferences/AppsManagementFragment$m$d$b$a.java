package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import W1.N;
import I2.k$f;
import E4.i;
import D4.j;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$d$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p e;
    public final kotlin.jvm.internal.G i;

    public AppsManagementFragment$m$d$b$a(p item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public static void a(p item, kotlin.jvm.internal.G item2, y4.p item3, j item4) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$b$a.c(item, item2, item3, item4);
    }

    private static final void c(p item, kotlin.jvm.internal.G item2, y4.p dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$applyBlockAdsAllowedSync");
        kotlin.jvm.internal.p.g((Object) item2, "$bundle");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        Object object = item2.e;
        k$f item3 = (k$f) object;
        java.util.List list = item3.a();
        int value = l.fj;
        Integer integer = Integer.valueOf(value);
        item.invoke((Object) dialog, (Object) progress, (Object) list, (Object) integer);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.c();
        int value = l.bj;
        item2.h(value);
        p item3 = this.e;
        kotlin.jvm.internal.G item4 = this.i;
        N item5 = new N(item3, item4);
        item.d((d$b) item5);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
