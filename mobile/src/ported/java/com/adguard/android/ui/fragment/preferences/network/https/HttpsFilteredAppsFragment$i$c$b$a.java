package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$b;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import Z1.r;
import S2.b$h;
import E4.i;
import D4.j;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p e;
    public final kotlin.jvm.internal.G i;

    public HttpsFilteredAppsFragment$i$c$b$a(p item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public static void a(p item, kotlin.jvm.internal.G item2, y4.p item3, j item4) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$a.c(item, item2, item3, item4);
    }

    private static final void c(p item, kotlin.jvm.internal.G item2, y4.p dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$applyFilterHttpsTrafficAllowedAndNotifySync");
        kotlin.jvm.internal.p.g((Object) item2, "$bundle");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        Object object = item2.e;
        b$h item3 = (b$h) object;
        java.util.List list = item3.a();
        int value = l.Ee;
        Integer integer = Integer.valueOf(value);
        item.invoke((Object) dialog, (Object) progress, (Object) list, (Object) integer);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.c();
        int value = l.Ae;
        item2.h(value);
        p item3 = this.e;
        kotlin.jvm.internal.G item4 = this.i;
        r item5 = new r(item3, item4);
        item.d((d$b) item5);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
