package com.adguard.android.ui.fragment;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import P1.f0;
import I2.G;
import D4.j;
import D4.e;

/** HomeFragment.kt */
public final class HomeFragment$E$a$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$E$a$b$b(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = homeFragment;
    }

    public static void a(com.adguard.android.ui.fragment.HomeFragment homeFragment, b item, j item2) {
        com.adguard.android.ui.fragment.HomeFragment$E$a$b$b.c(homeFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.HomeFragment homeFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        G item2 = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        com.adguard.android.model.Card card = com.adguard.android.model.Card.HttpsFiltering;
        item2.c0(card);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.Lb;
        item2.h(value);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        f0 item3 = new f0(homeFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
