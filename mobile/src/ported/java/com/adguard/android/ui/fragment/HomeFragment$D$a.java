package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$D$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final t7.a i;

    public HomeFragment$D$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, t7.a item) {
        super(1);
        this.e = homeFragment;
        this.i = item;
    }

    public static void a(t7.a item, y4.p item2) {
        com.adguard.android.ui.fragment.HomeFragment$D$a.c(item, item2);
    }

    public static final void c(t7.a item, y4.p it) {
        kotlin.jvm.internal.p.g((Object) item, "$queueElementDoneHandler");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.invoke();
    }

    public final void b(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        com.adguard.android.ui.fragment.HomeFragment$D$a$a item2 = new com.adguard.android.ui.fragment.HomeFragment$D$a$a(homeFragment, value2);
        item.a(value, "HTTPS filtering is disabled", (kotlin.jvm.functions.Function1) item2);
        com.adguard.android.ui.fragment.HomeFragment$D$a$b item3 = com.adguard.android.ui.fragment.HomeFragment$D$a$b.e;
        item.a(value2, "HTTPS filtering is active", (kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.HomeFragment$D$a$c item4 = new com.adguard.android.ui.fragment.HomeFragment$D$a$c(value);
        item.j((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.i;
        P1.a0 item6 = new P1.a0(item5);
        item.g((y4.d$c) item6);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
