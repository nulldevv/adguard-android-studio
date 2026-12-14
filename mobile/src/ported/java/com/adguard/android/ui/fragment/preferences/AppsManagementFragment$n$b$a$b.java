package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import W1.Q;
import I2.k$g;
import E4.i;
import D4.j;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$n$b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final p i;
    public final int j;

    public AppsManagementFragment$n$b$a$b(kotlin.jvm.internal.G item, p item2, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
    }

    public static void a(kotlin.jvm.internal.G item, p item2, int value, y4.p item3, j item4) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b$a$b.c(item, item2, value, item3, item4);
    }

    private static final void c(kotlin.jvm.internal.G item, p item2, int value, y4.p dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$bundle");
        kotlin.jvm.internal.p.g((Object) item2, "$applyFilterTrafficAllowedAndNotifySync");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        Object object = item.e;
        k$g item3 = (k$g) object;
        boolean flag = item3.d();
        if (flag) {
            dialog.e(value);
            return;
        }
        Object object2 = item.e;
        k$g item4 = (k$g) object2;
        java.util.List list = item4.b();
        int value2 = l.Ri;
        Integer integer = Integer.valueOf(value2);
        item2.invoke((Object) dialog, (Object) progress, (Object) list, (Object) integer);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.Ki;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        p item4 = this.i;
        int value2 = this.j;
        Q item5 = new Q(item3, item4, value2);
        item.d((d$b) item5);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
