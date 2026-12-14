package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import W1.L;
import I2.k$f;
import E4.i;
import D4.j;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final p i;
    public final int j;

    public AppsManagementFragment$m$c$a$b(kotlin.jvm.internal.G item, p item2, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
    }

    public static void a(kotlin.jvm.internal.G item, p item2, int value, y4.p item3, j item4) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$b.c(item, item2, value, item3, item4);
    }

    public static final void c(kotlin.jvm.internal.G item, p item2, int value, y4.p dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$bundle");
        kotlin.jvm.internal.p.g((Object) item2, "$applyBlockAdsAllowedSync");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        Object object = item.e;
        k$f item3 = (k$f) object;
        boolean flag = item3.d();
        if (flag) {
            dialog.e(value);
            return;
        }
        Object object2 = item.e;
        k$f item4 = (k$f) object2;
        java.util.List list = item4.b();
        int value2 = l.fj;
        Integer integer = Integer.valueOf(value2);
        item2.invoke((Object) dialog, (Object) progress, (Object) list, (Object) integer);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.aj;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        p item4 = this.i;
        int value2 = this.j;
        L item5 = new L(item3, item4, value2);
        item.d((d$b) item5);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
