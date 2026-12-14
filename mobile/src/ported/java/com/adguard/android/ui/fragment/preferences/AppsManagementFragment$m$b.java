package com.adguard.android.ui.fragment.preferences;
import t7.p;
import i5.d;
import e7.E;
import e.l;
import F4.c;
import C4.f;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p e;
    public final kotlin.jvm.internal.G i;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment j;

    public AppsManagementFragment$m$b(p item, kotlin.jvm.internal.G item2, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = appsManagementFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.Yi;
        item2.h(value);
        f item3 = item.h();
        int value2 = l.Wi;
        item3.g(value2);
        p item4 = this.e;
        kotlin.jvm.internal.G item5 = this.i;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.j;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a item6 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a(item4, item5, appsManagementFragment);
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
