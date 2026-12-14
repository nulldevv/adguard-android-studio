package com.adguard.android.ui.fragment.preferences;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;
import C4.f;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment i;
    public final p j;
    public final int k;

    public AppsManagementFragment$m$d(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, p item2, int value) {
        super(1);
        this.e = item;
        this.i = appsManagementFragment;
        this.j = item2;
        this.k = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.Ti;
        item2.h(value);
        f item3 = item.h();
        int value2 = l.Ci;
        item3.g(value2);
        int value3 = g.o5;
        kotlin.jvm.internal.G item4 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.i;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a item5 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a(item4, appsManagementFragment);
        item.e(value3, (kotlin.jvm.functions.Function1) item5);
        p item6 = this.j;
        kotlin.jvm.internal.G item7 = this.e;
        int value4 = this.k;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$b item8 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$b(item6, item7, value4);
        item.d((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
