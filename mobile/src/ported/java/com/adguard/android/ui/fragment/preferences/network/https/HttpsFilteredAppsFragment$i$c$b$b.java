package com.adguard.android.ui.fragment.preferences.network.https;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import Z1.s;
import E4.i;
import D4.j;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$c$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public HttpsFilteredAppsFragment$i$c$b$b(int value) {
        super(1);
        this.e = value;
    }

    public static void a(int value, p item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$b.c(value, item, item2);
    }

    private static final void c(int value, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.Be;
        item2.h(value);
        int value2 = this.e;
        s item3 = new s(value2);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
