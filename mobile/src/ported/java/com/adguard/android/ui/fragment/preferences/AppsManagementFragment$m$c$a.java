package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.p e;
    public final kotlin.jvm.internal.G i;
    public final int j;

    public AppsManagementFragment$m$c$a(t7.p item, kotlin.jvm.internal.G item2, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        t7.p item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$a item4 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$a(item2, item3);
        item.q((kotlin.jvm.functions.Function1) item4);
        kotlin.jvm.internal.G item5 = this.i;
        t7.p item6 = this.e;
        int value = this.j;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$b item7 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$b(item5, item6, value);
        item.o((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
